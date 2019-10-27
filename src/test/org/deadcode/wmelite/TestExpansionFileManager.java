package test.org.deadcode.wmelite;

import org.deadcode.wmelite.ExpansionFileManager;

import android.content.Context;
import android.os.Handler;
import android.os.storage.StorageManager;
import android.util.Log;

public class TestExpansionFileManager {

	public Handler mainThreadRunHandler = new Handler()
	{
		@Override
		public void sendEmptyMessage(int i) {
			System.out.println("MainThreadRunHandler received new message!");
		}
	};
	
	private void delay(int milliSeconds)
	{
		try {
			Thread.sleep(milliSeconds);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	public TestExpansionFileManager(String mainObbFile, String patchObbFile)
	{
		ExpansionFileManager e = new ExpansionFileManager();
		
		StorageManager stMgr = new StorageManagerImpl(mainObbFile, patchObbFile);
		
		System.out.println("=============================================================");
		
		System.out.println("============= Test case 1 - normal operation ================");
		
		System.out.println("==== Start mount ====");
		
		e.startNewMount(new Context(stMgr), mainObbFile, patchObbFile, mainThreadRunHandler);
		
		delay(2000);
		
		System.out.println("==== Start umount ====");
		
		e.triggerUnmount();
		
		delay(2000);
		
		System.out.println("=============================================================");
		
		System.out.println("============= Test case 2 - fast re-mount after umount ================");
		
		System.out.println("==== Start mount 1 ====");
		
		e.startNewMount(new Context(stMgr), mainObbFile, patchObbFile, mainThreadRunHandler);
		
		delay(2000);
		
		System.out.println("==== Start umount 1 ====");
		
		e.triggerUnmount();
		
		delay(500);
		
		System.out.println("==== Start mount 2 ====");

		e.startNewMount(new Context(stMgr), mainObbFile, patchObbFile, mainThreadRunHandler);
		
		delay(2000);
		
		System.out.println("==== Start umount 2 ====");
		
		e.triggerUnmount();
		
		delay(2000);
		
	}
	
	public static void main(String [] args)
	{
		System.out.println("Hello world - start expansion file manager test.");
		
		new TestExpansionFileManager("main", "patch");
		
		System.out.println("Expansion file manager test end.");
	}
}
