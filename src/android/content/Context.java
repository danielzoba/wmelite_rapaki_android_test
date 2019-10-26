package android.content;

import android.os.storage.StorageManager;

public class Context {

	public static final String STORAGE_SERVICE = "storage";

	private final StorageManager stMgr;
	
	public Context(StorageManager stMgrImpl)
	{
		stMgr = stMgrImpl;
	}
	
	public Object getSystemService(String service) {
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
