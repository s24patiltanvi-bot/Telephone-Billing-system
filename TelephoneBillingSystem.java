import java.util.Scanner; 
public class TelephoneBillingSystem { 
public static void main(String[] args) { 
Scanner sc = new Scanner(System.in); 
int calls; 
int bill; 
System.out.print("Enter total number of calls: "); 
calls = sc.nextInt(); 
if (calls <= 10) { 
bill = 0; 
}  
else if (calls <= 100) { 
bill = calls - 10; 
}  
else { 
bill = 90 + (calls - 100) * 2; 
} 
System.out.println("\n----- TELEPHONE BILL -----"); 
System.out.println("Total Calls   : " + calls); 
System.out.println("Bill Amount  : Rs. " + bill); 
System.out.println("--------------------------"); 
} 
}