package android.content;

import android.os.storage.StorageManager;

public class Context {

	public static final int STORAGE_SERVICE = 5;

	private static final StorageManager stMgr = new StorageManager();
	
	public Object getSystemService(int service) {
		switch (service)
		{
		case STORAGE_SERVICE:
			return stMgr;
		default:
			assert false;
			return null;
		}
	}

}
