public class Samochod {
	private String marka;
	private String model;
	private int rokProdukcji;

	public Samochod(String marka, String model, int rokProdukcji) {
		this.marka = marka;
		this.model = model;
		this.rokProdukcji = rokProdukcji;
	}

	public String wyswietlInfo() {
		System.out.println("Marka samochodu: "+ marka", model samochodu " + model", rok produkcji " + rokProdukcji);
	}
}
