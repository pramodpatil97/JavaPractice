package basics;

public class MultiDimentionalArrays {

	public static void main(String[] args) {
		//2d array
		int a [][]=new int [3] [3];
		a [0][0]=1;
		a [0][1]=2;
		a [0][2]=3;
		a [1][0]=4;
		a [1][1]=5;
		a [1][2]=6;
		a [2][0]=7;
		a [2][1]=8;
		a [2][2]=9;
		//System.out.println(a.length);
		//System.out.println(a.length-1);
		
		for(int i=0;i<a.length;i++) {

			for(int j=0;j<a[i].length;j++) {
			System.out.print(a[i][j] + " ");
		}
			System.out.println();
		
	}
	

	//using array literals
	//int b[][]= {{0,0,0},{0,0,0}};
	
	int b[][] = {{0, 0, 0}, {0, 0, 0},{0,0,0}};{
	
	for(int y=0;y<b.length;y++) {

		for(int z=0;z<b[y].length;z++) {
		System.out.print(b[y][z] + " ");
	}
		System.out.println();
	
}
}
	}
}


