package Kasse;

public class ReceiptItem {
	public final static int LINE_WIDTH = 30;
	private String artikel;
	private int preis;
	private int anzahl;
	
	public ReceiptItem(String artikel, int anzahl, int preis) {
		this.artikel = artikel;
		this.preis = preis;
		this.anzahl = anzahl;
	}
	
	 @Override
	 public String toString() {
		String a = artikel + '\n'; 
		String b = String.format("%3d%s%d,%02d", anzahl, "x", preis / 100, preis % 100);
		String c = String.format("%d,%02d", (anzahl*preis)/100, (anzahl*preis) % 100);
		String d = String.format("%s%17s", b,c); 
		
		return a + d;
	 }
//	 public static void main (String [] args) {
//		 ReceiptItem a = new ReceiptItem("Test", 5, 2);
//		 System.out.println(a); 
//	 }
}
