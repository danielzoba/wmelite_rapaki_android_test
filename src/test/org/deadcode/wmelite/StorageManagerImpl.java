package test.org.deadcode.wmelite;

import android.os.storage.OnObbStateChangeListener;
import android.os.storage.StorageManager;

public class StorageManagerImpl extends StorageManager {

	public boolean mountObb(String mainObbFile, String key, OnObbStateChangeListener mountListener) {
		System.out.println("mountObb: " + mainObbFile);
		
		return true;
	}

	public String getMountedObbPath(String path) {
		System.out.println("getMountedObbPath: " + path);
		

		return null;
	}

	public boolean unmountObb(String rawPath, boolean force, OnObbStateChangeListener mountListener) {
		System.out.println("unmountObb: " + rawPath);
		
		
		return true;
	}


}
