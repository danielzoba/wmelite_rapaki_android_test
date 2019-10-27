package test.org.deadcode.wmelite;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

import android.os.storage.OnObbStateChangeListener;
import android.os.storage.StorageManager;

public class StorageManagerImplErrors extends StorageManager {

	private final String mainFile;
	
	private final String patchFile;
	
	private final HashMap<String,String> mounts; 
	
	private final ArrayList<MountThread> mountThreads;
	
	private final ArrayList<UmountThread> umountThreads;
	
	private int errorIndicator;
	
	public StorageManagerImplErrors(String mainFile, String patchFile)
	{
		this.mainFile = mainFile;
		this.patchFile = patchFile;
		
		mounts = new HashMap<String,String>();
		mountThreads = new ArrayList<MountThread>();
		umountThreads = new ArrayList<UmountThread>();
		
		errorIndicator = 0;
	}
	
	public boolean mountObb(String fileName, String key, OnObbStateChangeListener mountListener) {
		System.out.println("mountObb: " + fileName);
		
		assert (key == null);
		assert (mountListener != null);
		
		errorIndicator++;
		
		for (Iterator<MountThread> iter = mountThreads.iterator() ; iter.hasNext(); )
		{
			MountThread t = iter.next();
			
			if (t.getThreadIdentifier().equals(fileName))
			{
				if (t.isAlive())
				{
					System.out.println("Not starting another mount thread while one is in progress!");
					return false;
				}
				else
				{
					iter.remove();
				}
			}
		}
		
		MountThread t = new MountThread(fileName, mountListener);
		mountThreads.add(t);
		t.start();
		
		return true;
	}

	public String getMountedObbPath(String fileName) {
		System.out.println("getMountedObbPath: " + fileName);
		
		String val = mounts.get(fileName);

		if (val == null)
		{
			throw new NullPointerException("Unexpected NULL path for mounted OBB!");
		}

		return val;
	}

	public boolean unmountObb(String fileName, boolean force, OnObbStateChangeListener umountListener) {
		System.out.println("unmountObb: " + fileName);
		
		assert (force == false);
		assert(umountListener != null);
		
		errorIndicator++;
		
		for (Iterator<UmountThread> iter = umountThreads.iterator() ; iter.hasNext(); )
		{
			UmountThread t = iter.next();
			
			if (t.getThreadIdentifier().equals(fileName))
			{
				if (t.isAlive())
				{
					System.out.println("Not starting another umount thread while one is in progress!");
					return false;
				}
				else
				{
					iter.remove();
				}
			}
		}
		
		UmountThread t = new UmountThread(fileName, umountListener);
		umountThreads.add(t);
		t.start();

		return true;
	}

	public class MountThread extends Thread
	{
		private final String fileName;
		
		private final OnObbStateChangeListener mountListener;
		
		public MountThread(String fileName, OnObbStateChangeListener mountListener)
		{
			this.fileName = fileName;
			this.mountListener = mountListener;
		}
		
		public String getThreadIdentifier()
		{
			return fileName;
		}
		
		public void run()
		{
			String val = mounts.get(fileName);
			
			if (val == null)
			{
				// simulate mounting after 500ms delay
				
				try {
					Thread.sleep(500);
				} catch (InterruptedException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				
				if ((errorIndicator % 2) == 0)
				{
					mountListener.onObbStateChange(fileName, OnObbStateChangeListener.ERROR_INTERNAL);
				}
				else
				{
					// only add to list after mount time has passed
					mounts.put(fileName, fileName+".mounted");
				
					mountListener.onObbStateChange(fileName, OnObbStateChangeListener.MOUNTED);
				}
			}
			else
			{
				// find out the mount already exists after 50ms
				
				try {
					Thread.sleep(50);
				} catch (InterruptedException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				
				mountListener.onObbStateChange(fileName, OnObbStateChangeListener.ERROR_ALREADY_MOUNTED);
			}
		}
	}
	
	public class UmountThread extends Thread
	{
		private final String fileName;
		
		private final OnObbStateChangeListener umountListener;
		
		public UmountThread(String fileName, OnObbStateChangeListener umountListener)
		{
			this.fileName = fileName;
			this.umountListener = umountListener;
		}
		
		public String getThreadIdentifier()
		{
			return fileName;
		}
		
		public void run()
		{
			String val = mounts.get(fileName);
			
			if (val != null)
			{
				// simulate unmounting after 600ms delay

				try {
					Thread.sleep(600);
				} catch (InterruptedException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				
				if ((errorIndicator % 2) == 0)
				{
					umountListener.onObbStateChange(fileName, OnObbStateChangeListener.ERROR_INTERNAL);
				}
				else
				{
					// only remove from list when umount wait time passed
					mounts.remove(fileName);
				
					umountListener.onObbStateChange(fileName, OnObbStateChangeListener.UNMOUNTED);
				}
			}
			else
			{
				// find out the mount does not exist after 40ms
				
				try {
					Thread.sleep(40);
				} catch (InterruptedException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				
				umountListener.onObbStateChange(fileName, OnObbStateChangeListener.ERROR_NOT_MOUNTED);
			}
		}
	}
}
