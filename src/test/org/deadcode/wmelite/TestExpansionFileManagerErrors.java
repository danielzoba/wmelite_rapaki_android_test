package test.org.deadcode.wmelite;

import org.deadcode.wmelite.ExpansionFileManager;

import android.os.Handler;
import android.os.Message;
import android.os.storage.StorageManager;

public class TestExpansionFileManagerErrors {

	private ExpansionFileManager e;
	
	public Handler mainThreadRunHandler = new Handler()
	{
		@Override
		public void handleMessage(Message msg) {
			System.out.println(">>>>>>>>> MainThreadRunHandler received new message!");
			
			assert (msg.what == 1);
			
			assert (e != null);
			assert (e.getObbMountPath() != null);
			assert (e.getObbMountPathPatch() != null);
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
	
	public TestExpansionFileManagerErrors(String mainObbFile, String patchObbFile)
	{
		StorageManager stMgr = new StorageManagerImplErrors(mainObbFile, patchObbFile);
		
		e = ExpansionFileManager.getInstance(mainObbFile, patchObbFile, stMgr);
		
		System.out.println("=============================================================");
		
		System.out.println("============= Test case 1 - normal operation ================");
		
		System.out.println("==== Start mount ====");
		
		e.startNewMount(mainThreadRunHandler);
		
		delay(4000);
		
		System.out.println("==== Start umount ====");
		
		e.triggerUnmount();
		
		delay(4000);
		
		System.out.println("=============================================================");
		
		System.out.println("============= Test case 2 - fast re-mount after umount (during patch unmount) ================");
		
		System.out.println("==== Start mount 1 ====");
		
		e.startNewMount(mainThreadRunHandler);
		
		delay(2000);
		
		System.out.println("==== Start umount 1 ====");
		
		e.triggerUnmount();
		
		delay(500);
		
		System.out.println("==== Start mount 2 ====");

		e.startNewMount(mainThreadRunHandler);
		
		delay(2000);
		
		System.out.println("==== Start umount 2 ====");
		
		e.triggerUnmount();
		
		delay(2000);
		
		System.out.println("=============================================================");
		
		System.out.println("============= Test case 3 - fast re-mount after umount (during main unmount) ================");
		
		System.out.println("==== Start mount 1 ====");
		
		e.startNewMount(mainThreadRunHandler);
		
		delay(2000);
		
		System.out.println("==== Start umount 1 ====");
		
		e.triggerUnmount();
		
		delay(900);
		
		System.out.println("==== Start mount 2 ====");

		e.startNewMount(mainThreadRunHandler);
		
		delay(2000);
		
		System.out.println("==== Start umount 2 ====");
		
		e.triggerUnmount();
		
		delay(2000);
		
	}
	
	public static void main(String [] args)
	{
		System.out.println("Hello world - start expansion file manager test.");
		
		new TestExpansionFileManagerErrors("main", "patch");
		
		System.out.println("Expansion file manager test end.");
	}
}
