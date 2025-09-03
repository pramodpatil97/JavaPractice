package encapsulation;

public class Person {
	private String name;
	private int age;
	private char gender;

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public char getGender() {
		return gender;
	}

	public void setGender(char gender) {
		this.gender = gender;
	}
    
	public void printinfo() {
		System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Gender: " + gender);
		
	}
	public Person (String name,int age,char gender) {
		
	}
	public static void main(String[] args) {
		Person p = new Person("Pramod Patil",28,'M');
		p.setName("Pramod");
		p.setAge(27);
		p.setGender('M');
		p.printinfo();
		

	}

}
