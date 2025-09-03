package oops_interface;

public interface MedicalField extends Education {
	int markRequired=90;//by default static and final in nature
	public void anatomyBranch();
	public void medicineBranch();
	public void researchBranch();
	
	public static void socialScience() {
		System.out.println("I am mediacal student learning social science");
	}
	//Default methods can be overridden, but make it public in child class.
	default void socialMedia() {
		
	}
//Abstract method can't be static,private, final in nature.
//public static void physiology();
//public final physiology() 
//private void physiology();
	
	//@Override
//public void scienceBranch();
//	@Override
//	public void physicsBranch();

}
