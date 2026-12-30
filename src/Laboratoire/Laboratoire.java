package Laboratoire;
import java.util.ArrayList;
import java.util.Scanner;
public class Laboratoire {
	static ArrayList<Equipement> Equip = new ArrayList<>();
	static  Equipement find(String Ref) {
		for (Equipement E: Equip) {
			if ( E.Ref.equals(Ref)) {
				return E;
			}
			
		}
		return null;
	}
	
	
	static void filling() {
		Equip.add(new Imprimante_3D("Sam-1","Center"));
		Equip.add(new Imprimante_3D("XM-2","Parc"));
		Equip.add(new Appareil_Photo("Sam-3","bloc5",4000));
		Equip.add(new Appareil_Photo("Iph-4","Directeur",16000));
		Equip.add(new Appareil_Photo("Son-5","Klibiya",20000));
		
		
	}
	static void main (String [] args) {
		filling();
		String C;
		String R;
		String C2;
		String C3;
		String D;
		long C4;
		
		System.out.println("WELCOME TO LAB CHOOSE");
		System.out.println("1- LIST 2-EDIT 3-ADD new item 0-QUITTER");
		try(Scanner sc = new Scanner(System.in)){
			C = sc.nextLine();
			
			
			while(! C.equals("0")) {
				switch(C) {
				case "3":
					System.out.println("------------");
					System.out.println("GIVE REF");
					R = sc.nextLine();
					System.out.println("GIVE Designation");
					D = sc.nextLine();
					System.out.println("Imprimante OR photo I / P");
					C3=sc.nextLine();
					switch (C3) {
					case "I":
						Equip.add(new Imprimante_3D(R,D));
						break;
					case "P":
						System.out.println("GIVE QUALITY");
						C4=sc.nextLong();
						Equip.add(new Appareil_Photo(R,D,C4));
						break;
						
						
					
					
					}
					
					System.out.println("ADDED \n");
					
					for ( Equipement E : Equip) {
						System.out.println(E);
						
					}
					main(args);
					System.out.println("------------");
					break;
				case"0":
					break;
				case "1":
					System.out.println("------------");
					for ( Equipement E : Equip) {
						System.out.println(E);
						
					}
					System.out.println("------------");
					main(args);
				case "2":
					System.out.println("------------");
					System.out.println("Give Ref");
					R=sc.nextLine();
					
					Equipement E = find(R);
					if(R.equals(null)) {
						System.out.println("Item doesn't exist");
					}
					else {
						System.out.println(E);
					}
					
					System.out.println("DO YOU WANT TO EDIT IT Y/N?");
					C2 = sc.nextLine();
					switch(C2) {
					case "Y":
						System.out.println("CHANGE ETAT D/M/U");
						C3 = sc.nextLine();
						switch(C3) {
						case "D":
							E.Retour();
							
						case"M":
							E.Maintenir();
						case"U":
							E.Emprunte();
						break;
					}
						System.out.println("YOUR MACHINE HAS CHANGED STATUS: \n" + E);
					case "N":
						break;
					
					
			}
			
		}
		
			}
	}

}
}
