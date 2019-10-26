package test.org.deadcode.wmelite;

import java.util.ArrayList;
import java.util.HashMap;

import android.os.storage.OnObbStateChangeListener;
import android.os.storage.StorageManager;

public class StorageManagerImpl extends StorageManager {

	private final String mainFile;
	
	private final String patchFile;
	
	private final HashMap<String,String> mounts; 
	
	private final ArrayList<Thread> mountThreads;
	
	public StorageManagerImpl(String mainFile, String patchFile)
	{
		this.mainFile = mainFile;
		this.patchFile = patchFile;
		
		mounts = new HashMap<String,String>();
		mountThreads = new ArrayList<Thread>();
	}
	
	public boolean mountObb(String fileName, String key, OnObbStateChangeListener mountListener) {
		System.out.println("mountObb: " + fileName);
		
		assert (key == null);
		assert (mountListener != null);
		
		return true;
	}

	public String getMountedObbPath(String rawPath) {
		System.out.println("getMountedObbPath: " + rawPath);
		
		String val = mounts.get(rawPath);
		
		assert (val != null);
		
		return val;
	}

	public boolean unmountObb(String rawPath, boolean force, OnObbStateChangeListener mountListener) {
		System.out.println("unmountObb: " + rawPath);
		
		assert (force == false);
		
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
				try {
					Thread.sleep(500);
				} catch (InterruptedException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				
				mounts.put(fileName, fileName+".mounted");
				
				mountListener.onObbStateChange(fileName, OnObbStateChangeListener.MOUNTED);
			}
			else
			{
				mountListener.onObbStateChange(fileName, OnObbStateChangeListener.ERROR_ALREADY_MOUNTED);
			}
		}
	}
}
