package Laboratoire;

public class Appareil_Photo extends Equipement implements travail {
	
	long Quality_Pixel;
	Appareil_Photo(String Ref , String D, long Q){
		super(Ref,D);
		this.Quality_Pixel=Q;
	}
	
	@Override
	public void work() {
		System.out.println("Picture.... :: Quality: " + Quality_Pixel);
	}

	public long getQuality_Pixel() {
		return Quality_Pixel;
	}

	public void setQuality_Pixel(long quality_Pixel) {
		Quality_Pixel = quality_Pixel;
	}

	@Override
	public String toString() {
		return "Appareil_Photo [Quality_Pixel=" + Quality_Pixel + ", Ref=" + Ref + ", Designation=" + Designation
				+ ", Etat=" + Etat + ", getQuality_Pixel()=" + getQuality_Pixel() + ", getRef()=" + getRef()
				+ ", getDesignation()=" + getDesignation() + ", getEtat()=" + getEtat() + ", toString()="
				+ super.toString() + ", getClass()=" + getClass() + ", hashCode()=" + hashCode() + "]";
	}
	
	

}
