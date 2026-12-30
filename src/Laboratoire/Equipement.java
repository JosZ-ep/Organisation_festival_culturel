package Laboratoire;

abstract class Equipement {
	static int count = 0;
	String Ref;
	String Designation;
	Etat Etat;
	
	Equipement(String R,String Des){
		this.Ref=R;
		this.Designation=Des;
		Etat = Etat.Disponibles;
	}
	
	
	void Emprunte(){
		this.Etat = Etat.Utilise;
	}
	
	void Maintenir() {
		this.Etat = Etat.En_Maintenance;
	}
	
	void Retour() {
		this.Etat = Etat.Disponibles;
	}

	public String getRef() {
		return Ref;
	}

	public void setRef(String ref) {
		Ref = ref;
	}

	public String getDesignation() {
		return Designation;
	}

	public void setDesignation(String designation) {
		Designation = designation;
	}

	public Etat getEtat() {
		return Etat;
	}

	public void setEtat(Etat etat) {
		Etat = etat;
	}
	
	

	@Override
	public String toString() {
		return "Equipement [Ref=" + Ref + ", Designation=" + Designation + ", Etat=" + Etat + "]";
	}


	
	
	
}
