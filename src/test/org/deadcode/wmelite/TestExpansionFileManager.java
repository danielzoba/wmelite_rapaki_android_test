package test.org.deadcode.wmelite;

import org.deadcode.wmelite.ExpansionFileManager;

import android.content.Context;
import android.os.Handler;
import android.os.storage.StorageManager;

public class TestExpansionFileManager {

	public Handler mainThreadRunHandler = new Handler()
	{
		@Override
		public void sendEmptyMessage(int i) {
			System.out.println("MainThreadRunHandler received new message!");
		}
	};
	
	public TestExpansionFileManager(String mainObbFile, String patchObbFile)
	{
		ExpansionFileManager e = new ExpansionFileManager();
		
		StorageManager stMgr = new StorageManagerImpl(mainObbFile, patchObbFile);
		
		e.startNewMount(new Context(stMgr), mainObbFile, patchObbFile, mainThreadRunHandler);
		
	}
	
	public static void main(String [] args)
	{
		System.out.println("Hello world - start expansion file manager test.");
		
		new TestExpansionFileManager("main", "patch");
		
		System.out.println("Expansion file manager test end.");
	}
}
