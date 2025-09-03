package encapsulation;

public class Browser {

	public void launchBrowser() {
		System.out.println("Launch browser");
		checkBrowserVersion();
		checkRAMSize();
		checkOSCompatiblity();
		checkUpgrade();
		
	}
	private void checkBrowserVersion() {
		System.out.println("checkBrowserVersion");
	}
	private void checkRAMSize() {
		System.out.println("checkRAMSize");
	}
	private void checkOSCompatiblity() {
		System.out.println("checkOSCompatiblity");
	}
	private void checkUpgrade() {
		System.out.println("checkUpgrade");
	}
	
	
	
}
