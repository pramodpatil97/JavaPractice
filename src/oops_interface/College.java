package oops_interface;

public class College extends University implements EnggField,MedicalField,PharmaField{
//	C-C= extends
//	C-I=implements
//	I-I=extends
//	I-C=NA
    int markRequired=70;
	//Grand parent to child override
	@Override
	public void scienceBranch() {
		System.out.println("Education science Branch");
	}

	@Override
	public void physicsBranch() {
		System.out.println("Education physics Branch");
	}

	@Override
	public void mechanicalBranch() {
		System.out.println("Engg mech Branch");
	}

	@Override
	public void computerBranch() {
		System.out.println("Engg computer Branch");
	}

	@Override
	public void electricalBranch() {
		System.out.println("Engg electrical Branch");
		
	}

	@Override
	public void anatomyBranch() {
		System.out.println("Medical Anatomy Branch");
	}

	@Override
	public void medicineBranch() {
		System.out.println("Medical medicine Branch");
		
	}

	@Override
	public void researchBranch() {
		System.out.println("Medical Research Branch");
		
	}

	@Override
	public void ceuticsBranch() {
		System.out.println("Qualified for ceutics exam");
		
	}

	@Override
	public void cologyBranch() {
		System.out.println("Qualified for cology exam");
		
	}

	@Override
	public void chemistryBranch() {
		System.out.println("Qualified for chemistryBranch exam");
		
	}
	
	//@Override static method cant be override and inherited
	//method hiding
	public static void socialScience() {
		System.out.println("I am college student learning social science");
	}
	@Override
	//Default methods can be overridden, but make it public in child class.
	public void socialMedia(){
		System.out.println("social Media subject should be there in mediacl field");
	}

}
