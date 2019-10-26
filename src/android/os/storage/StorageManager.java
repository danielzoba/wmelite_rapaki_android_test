package android.os.storage;

public abstract class StorageManager {

	public abstract boolean mountObb(String mainObbFile, String key, OnObbStateChangeListener mountListener);

	public abstract String getMountedObbPath(String path);

	public abstract boolean unmountObb(String rawPath, boolean force, OnObbStateChangeListener mountListener);
	
}
