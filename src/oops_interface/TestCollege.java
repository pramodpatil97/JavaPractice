package oops_interface;

public class TestCollege {

	public static void main(String[] args) {
		College c = new College();
		System.out.println("----University Class------");
		c.exam();
		System.out.println("----Pharma field------");
		c.ceuticsBranch();
		c.chemistryBranch();
		c.cologyBranch();
		System.out.println("----Medical field------");
		c.anatomyBranch();
		c.researchBranch();
		c.medicineBranch();
		MedicalField.socialScience();//Interface static method can be called by interface.method
		c.socialMedia();
		College.socialScience();//class static method can be called by class.method
		System.out.println("----Engg field------");
		c.electricalBranch();
		c.computerBranch();
		c.mechanicalBranch();
		System.out.println("----Education field------");
		c.scienceBranch();
		c.physicsBranch();
		System.out.println(MedicalField.markRequired);//interface varaible
		System.out.println(c.markRequired);// class interface
		
		//Top Casting is allowed
		System.out.println("-----Top casting----");
		MedicalField mf = new College();
		mf.anatomyBranch();
		mf.socialMedia();
		mf.researchBranch();
		//mf.socialScience cant be called because it is static method
		mf.physicsBranch();// Education interface method
		System.out.println(mf.markRequired);// should be called with interface.varaible name
		//mf.computerBranch(); other interface methos not allowed to call
		
		//down Casting is not allowed in interfaces (not even @compile time) because you can't create an object of an interface.
       //College c2= new MedicalField();
		
	}

}
