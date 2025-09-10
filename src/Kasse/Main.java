package Kasse;

public class Main {
	public static void main(String[] args) { 
		
		// buy some items and create a receipt for it 
		// erst die Bezeichnung (Produkt) / dann Anzahl / dann preis
//		Receipt Produkt = new Receipt(); 

//		public ReceiptItem(String bezeichnung, int anzahl, int preis) {
		Receipt r = new Receipt(); 
		r.add(new ReceiptItem("15 Fischstaebchen", 3, 179)); 
		r.add(new ReceiptItem("Steaks", 5, 399)); 
		r.add(new ReceiptItem("Naturelle (1l)", 6, 499)); 
		r.add(new ReceiptItem("Magnum Eis Creme", 2, 299));
		
		
//		get ReceiptItem() {
//			return ReceiptItem; 
//		}
		
		
		// output receipt in a linear fashion | To String 
		System.out.println(r);
		
	}
}
