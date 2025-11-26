package courier;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

enum Status{
	searching,booked,rejected
}
class Booking{
	private int bk_id;
	private double km;

	private double price;
	private String src;
	private String dest;
	private  Status Status;
	public int getBk_id() {
		return bk_id;
	}
	public void setBk_id(int bk_id) {
		this.bk_id = bk_id;
	}
	public double getKm() {
		return km;
	}
	public void setKm(double km) {
		this.km = km;
	}
	public double getPrice() {
		return price;
	}
	public void setPrice(double price) {
		this.price = price;
	}
	public String getSrc() {
		return src;
	}
	public void setSrc(String src) {
		this.src = src;
	}
	public String getDest() {
		return dest;
	}
	public void setDest(String dest) {
		this.dest = dest;
	}
	public Status getStatus() {
		return Status;
	}
	public void setStatus(Status status) {
		Status = status;
	}
	public Booking(int bk_id, double km, double price, String src, String dest, courier.Status status) {
		
		this.bk_id = bk_id;
		this.km = km;
		this.price = price;
		this.src = src;
		this.dest = dest;
		Status = status;
	}
	@Override
	public String toString() {
		return "Booking [bk_id=" + bk_id + ", km=" + km + ", price=" + price + ", src=" + src + ", dest=" + dest
				+ ", Status=" + Status + "]";
	}
	public Booking() {
		
	}
}



public class TaxiBooking {
	static Scanner sc= new Scanner(System.in);
	static Map<String,String> captain=new HashMap();
	static Map<String,String> clnt=new HashMap();
	static List<Booking> rides= new ArrayList();
	static int cid=1;
	private double km_prc;

	


	
	public double getKm_prc() {
		return km_prc;
	}

	public void setKm_prc(double km_prc) {
		this.km_prc = km_prc;
	}

	
	public  static void main_Looping() {

		  boolean signal=true;
			while(signal) {
				try {
				System.out.println("Enter your choice : ");
				System.out.println("1.Register as Captain \n2.Register as Client \n3.Login as Captain \n4.Login as Cleint\n5.Exit");
	
				int choice =sc.nextInt();
			
				switch(choice) {
				case 1://---------------------Register as Admin 
					 cap_reg();
					 break ;
				case 2://----------------------Register as Client
					clnt_reg();
					break;
				case 3://----------------------Login as Admin 
					cap_login();
					break;
				
				case 4:
					clnt_login();
				
				case 5:
					System.out.println("Thanks For Your Vist....");
				}
			}catch(InputMismatchException ex) {
				System.err.println("Invalid Input");
				sc.nextLine();
				System.out.println("Do you want to continue  yes ->y or No ->n ");
				String c = sc.next().toLowerCase();
				boolean flag=c.equals("y")?true:false;
				if(flag) {
					sc.nextLine();
				}else {
					System.out.println("Thank You for your Visit");
				}

			}
		
			}
				
			
			
	
	}

	private static void clnt_login() {

		System.out.println("Enter Your Name: ");
		String name=sc.next();
		System.out.println("Enter Your Password: ");
		String pass=sc.next();
		if(clnt.containsKey(name)&&clnt.containsValue(pass)) {
			clnt_works();
		}else {
			System.err.println("Incorrect Validation...");
		}
			}

	private static void clnt_works() {

		boolean signal=true;
		while(signal) {
		System.out.println("Enter Your choice from below: ");
		System.out.println("1.Book a Ride \n2.Check the Detiles of Your Ride \n3.History  of your Rides \n4.Exit");
		int choice=sc.nextInt();
		
			switch(choice) {
			case 1://Book  a Courier
				
				int basefare=10;
				TaxiBooking tb= new TaxiBooking();

				System.out.println("Enter Your Km in Decimal : ");
				double km=sc.nextDouble();
				System.out.println("Enter Your Source: ");
				String src=sc.next();
				System.out.println("Enter Your Dest: ");
				String dest=sc.next();
				km_calc(km,tb);
				double prc=basefare+tb.getKm_prc();
				Status status=Status.searching;
				Booking c =new Booking(cid,km, prc, src, dest, status);
				rides.add(c);
				cid++;
				break; 
				
			case 2://Check the detilas Of Your Couriers
				System.out.println("Enter Your Ride_id : ");
				int cr_id=sc.nextInt();
				List<Booking> isavail=rides.stream().filter(e->e.getBk_id()==cr_id).toList();
				System.out.println(isavail);
				break;
				
			case 3:
				System.out.println("HISTORY OF YOUR Rides: ");
				System.out.println(rides);
				break;
				
			case 4:
				System.out.println("Thanks for your visit");
				signal=false;
				main_Looping();
				break;
			
			}
		}
		
	}

	public static void km_calc(double km,TaxiBooking tb ) {
		if(km<2&&km>0) {
			tb.setKm_prc(10.78);
			
		}else if(km>2&&km<8) {
			tb.setKm_prc(15.44);
		}else if(km>8&&km<10) {
			tb.setKm_prc(18.14);
		}else if(km>10&&km<15) {
			tb.setKm_prc(20.90);
		}else if(km>15&&km<20) {
			tb.setKm_prc(24.74);
		}else {
			tb.setKm_prc(28.30);
		}
	
			
		
	}

	private static void cap_login() {
		System.out.println("Enter Your Name: ");
		String name=sc.next();
		System.out.println("Enter Your Password: ");
		String pass=sc.next();
		if(captain.containsKey(name)&&captain.containsValue(pass)) {
			cap_works();
		}else {
			System.err.println("Username or Password is incorrect");
			main_Looping();
		}
		
	}

	private static void cap_works() {
		
		boolean signal=true;
			while(signal) {
				System.out.println("ENTER YOUR CHOICEs GIVEN BELW");
				System.out.println("1.Accept or Reject a Ride \n2.Rejected Rides \n3.accepted rides \n4.Exit");
				int choice =sc.nextInt();
				switch(choice) {
				case 1:
					try {
					List<Booking>pndg_rides=rides.stream().filter(e->e.getStatus()==Status.searching).toList();
					if(pndg_rides.size()==0) {
						System.out.println("No Rides are in  searching ");
						cap_works();
					}		
					System.out.println(pndg_rides);
					System.out.println("Enter a Ride_id   for Accept or reject : ");
					int cid= sc.nextInt();
					List<Booking>slctdcr=rides.stream().filter(e->e.getBk_id()==cid).toList();
					System.out.println("1.Accept --> a\n2.Reject --> r");
					String  decision=sc.next().toLowerCase();
					Booking rds= slctdcr.get(0);
					if(decision.equals("a")) {
						rds.setStatus(Status.booked);
				
					}else if(decision.equals("r")) {
						
						rds.setStatus(Status.rejected);
					}else {
						System.out.println("Please Eneter a Valid  Choice..");
						
					}
					
					}catch(ArrayIndexOutOfBoundsException ex) {
						System.err.println("Please Enter a valid Ride id");
						sc.nextLine();
						
					}
					break;
					
					
				case 2:
					System.out.println("-----------------------Rejected Couriers --------------------------");
					List<Booking>rjctdcrs=rides.stream().filter(e->e.getStatus()==Status.rejected).toList();
					System.out.println(rjctdcrs);
					break;
				case 3:
					System.out.println("-------------------------Accepted Couriers---------------------------");
					List<Booking>acptd_rds=rides.stream().filter(e->e.getStatus()==Status.booked).toList();
					System.out.println(acptd_rds);
					break;
					
				case 4:
					System.out.println(" Come Again  ");
					signal=false;
					main_Looping();
				
				}

				
			}
		
	}

	private static void clnt_reg() {
		System.out.println("Enter Your Name: ");
		String name=sc.next();
		System.out.println("Enter Your Password: ");
		String pass=sc.next();
		clnt.put(name, pass);
		main_Looping();
		
	}

	public static void main(String[] args) {

		
		
		System.out.println("*****************************Welcome to Our Couriers*****************************************");
		main_Looping();
		
		
	}

	private static void cap_reg() {
		System.out.println("Enter Your Name: ");
		String name=sc.next();
		System.out.println("Enter Your Password: ");
		String pass=sc.next();
		captain.put(name, pass);
		main_Looping();
		
		
		
	}
}
