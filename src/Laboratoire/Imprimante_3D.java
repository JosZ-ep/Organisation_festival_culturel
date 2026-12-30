package Laboratoire;

public class Imprimante_3D extends Equipement implements travail{
	
	Imprimante_3D(String Ref , String D){
		super(Ref,D);
	}
	
	@Override
	public void work() {
		System.out.println("Impression..");
	}

	
	
	@Override
	public String toString() {
		return "Imprimante_3D [Ref=" + Ref + ", Designation=" + Designation + ", Etat=" + Etat + ", getRef()="
				+ getRef() + ", getDesignation()=" + getDesignation() + ", getEtat()=" + getEtat() + ", toString()="
				+ super.toString() + ", getClass()=" + getClass() + ", hashCode()=" + hashCode() + "]";
	}
	
	
	

}
