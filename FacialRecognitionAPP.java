package FacialRecognitionAPP;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.io.FileNotFoundException;
import java.util.*;

public class FacialRecognitionAPP {
	static Scanner userinput = new Scanner(System.in);
	public static void main(String[] args) throws FileNotFoundException {
		// get the right file and read it
		File text=new File("/Users/bpaulson/OneDrive - Accruent LLC/Home/"
						+ "Documents/Documents/face.txt");
		Scanner in=new Scanner(text);
		//create lists for data
		List<Integer> Face1=new ArrayList<>();
		List<Integer> Face2=new ArrayList<>();
		List<Integer> Face3=new ArrayList<>();
		List<Integer> Face4=new ArrayList<>();
		List<Integer> Face5=new ArrayList<>();
		
		// create a separate string for each line of face data and parse 
		//for integers that are the measurements
		String one=in.nextLine();
		String two=in.nextLine();
		String three=in.nextLine();
		String four=in.nextLine();
		String five=in.nextLine();
		for (int u=17;u<80;u+=12) {
			Face1.add(Integer.parseInt(one.substring(u,u+2)));
			Face2.add(Integer.parseInt(two.substring(u,u+2)));
			Face3.add(Integer.parseInt(three.substring(u-1,u+1)));
			Face4.add(Integer.parseInt(four.substring(u-1,u+1)));
			Face5.add(Integer.parseInt(five.substring(u-1,u+1)));
		}
	
		double [][] measure=new double[6][6];
		System.out.print("Enter the six measurements for another face (A,B,C,D,E,F):");
		for (int e=0;e<6;e++) {measure[5][e]=userinput.nextDouble();}
		
		// the six measurements for the 6 people (5 should eventually be read from a file)
		for (int i=0;i<6;i++){measure[0][i]=Face1.get(i);}
		for (int j=0;j<6;j++){measure[1][j]=Face2.get(j);}
		for (int k=0;k<6;k++){measure[2][k]=Face3.get(k);}
		for (int l=0;l<6;l++){measure[3][l]=Face4.get(l);}
		for (int m=0;m<6;m++){measure[4][m]=Face5.get(m);}
		
		
		// the fifteen ratios for the 6 people
		double [][] ratio= new double [6][15];
		for (int x=0;x<6;x++) {
			ratio[x][0]=measure[x][0]/measure[x][1];// A/B
			ratio[x][1]=measure[x][0]/measure[x][2];// A/C
			ratio[x][2]=measure[x][0]/measure[x][3];// A/D
			ratio[x][3]=measure[x][0]/measure[x][4];// A/E
			ratio[x][4]=measure[x][0]/measure[x][5];// A/F
			ratio[x][5]=measure[x][1]/measure[x][2];// B/C
			ratio[x][6]=measure[x][1]/measure[x][3];// B/D
			ratio[x][7]=measure[x][1]/measure[x][4];// B/E
			ratio[x][8]=measure[x][1]/measure[x][5];// B/F
			ratio[x][9]=measure[x][2]/measure[x][3];// C/D
			ratio[x][10]=measure[x][2]/measure[x][4];// C/E
			ratio[x][11]=measure[x][2]/measure[x][5];// C/F
			ratio[x][12]=measure[x][3]/measure[x][4];// D/E
			ratio[x][13]=measure[x][3]/measure[x][5];// D/F
			ratio[x][14]=measure[x][4]/measure[x][5];// E/F
		}
		
		// calculate the sum of squares for all original faces
		ArrayList<Double> Facesq=new ArrayList<>();
		double Facessq=0;
			for (int h=0;h<5;h++) {
				for (int d=0;d<15;d++) {Facessq=Facessq+Math.pow((ratio[5][d]-ratio[h][d])/ratio[h][d],2);}
				Facesq.add(Facessq);
				Facessq=0;
			}
		for (int s=0;s<5;s++) {System.out.printf("Face "+(s+1)+": %.2f%n", Facesq.get(s));}
		double min= Collections.min(Facesq);
		String name="";
		// figure out what the name of the face with the smallest sum of squares- most similar and display
		if (min==Facesq.get(0)) {name=one.substring(0,6);}
		else if (min==Facesq.get(1)) {name=two.substring(0,6);}
		else if (min==Facesq.get(2)) {name=three.substring(0,5);}
		else if (min==Facesq.get(3)) {name=four.substring(0,5);}
		else if (min==Facesq.get(4)) {name=five.substring(0,5);}
		System.out.println("The face is most similar to "+name+"'s face.");
		in.close();
	}
}
