package android.os;

public abstract class Handler {

	public boolean sendEmptyMessage(int what)
	{
		new Thread() {
			public void run() {
				try {
					sleep(1);
				} catch (InterruptedException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				Message msg = new Message();
				msg.what = what;
				handleMessage(msg);
			}
		}.start();
		
		return true;
	}
	
	public boolean sendEmptyMessageDelayed(int what, long delayMillis)
	{
		new Thread() {
			public void run() {
				try {
					sleep(delayMillis + 1);
				} catch (InterruptedException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				Message msg = new Message();
				msg.what = what;
				handleMessage(msg);
			}
		}.start();
				
		return true;
	}
	

	public abstract void handleMessage(Message msg);
}
