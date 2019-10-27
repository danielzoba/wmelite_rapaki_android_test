package android.os.storage;

public abstract class OnObbStateChangeListener {

	public static final int ERROR_ALREADY_MOUNTED = 0x00000018;
	
	public static final int MOUNTED               = 0x00000001;

	public static final int ERROR_NOT_MOUNTED     = 0x00000017;
	
	public static final int UNMOUNTED             = 0x00000002;
	
	public static final int ERROR_INTERNAL        = 0x00000014;
	
	abstract public void onObbStateChange (String path, 
            int state);
}
