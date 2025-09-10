package Kasse;
import java.util.LinkedList; 

public class Receipt {

	LinkedList<ReceiptItem> artikel = new LinkedList<ReceiptItem>(); 
	
	public boolean add(ReceiptItem item) {
		artikel.add(item);
		return true; 
	}
 
 @Override
 public String toString() {
	 String s = "";
	 String ende = "";
	 for (ReceiptItem r : artikel) {
		 s += r;
		 s += '\n';
	 }
	 s += '\n';
	 
	 
	 return s;
 	}
	
}
