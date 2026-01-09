import java.util.Scanner;
import java.util.ArrayList;

class Address{
	private String area;
	private String city;
	private String state;
	 private int pincode;
	Address(String area,String city,String state,int pincode){
		
		this.area=area;
		this.city=city;
		this.state=state;
		this.pincode=pincode;
	}
	public void getAddressInfo(){
		System.out.println("\n Address info");
		System.out.println("Area: "+area);
		System.out.println("City: "+city);
		System.out.println("State: "+state);
		System.out.println("Pincode: "+pincode);
	}
}
class Driver{
	private String name;
	private long contact;
	private String liscence;
  private Address address;

     Driver(String name,long contact,String liscence){
     	super();
     	this.name=name;
     	this.contact=contact;
     	this.liscence=liscence;
     	this.address=new Address("Deccan","Pune","Maharashtra",411025);
     	
     }
     public void getDriverInfo(){
     	System.out.println("\n Driver Info");
     	System.out.println("name: "+name);
     	System.out.println("contact: "+contact);
     	System.out.println("liscence: "+liscence);
     

     }

}
class Manager{
	private String name;
	private  long contact;
	private String pass;

	Manager(String name, long contact,String pass){
		this.name=name;
		this.contact=contact;
		this.pass=pass;
	}
	public void getManagerInfo(){
		System.out.println("\n MANAGER INFO");
		System.out.println("Name :"+name+",contact: "+contact);
	}
	public long getContact(){
		return this.contact;
	}
	public String getPassword(){
		return this.pass;
	}
}



class Passenger{
	private String name;
	private String password;
	private String email;
	private long contact;
	private String gender;
    private int age;
    private Ticket ticket;
    private Address pickup;
   private  Address drop;
   Passenger(String name,String password,String email,long contact,String gender,int age
                       ){
   	
   	this.name=name;
   	this.password=password;
   	this.email=email;
   	this.contact=contact;
   	this.gender=gender;
   	this.age=age;
   }
   public void getPassenger(){
   	System.out.println("\n Passenger Info");
   	System.out.println("Name:"+name);
   	System.out.println("Password:"+password);
   	System.out.println("Email:"+email);
   	System.out.println("Contact:"+contact);
   	System.out.println("Gender:"+gender);
   	System.out.println("Age:"+age);
   }

   public long getContact(){
   	return this.contact;
   }
   public String getPassword(){
   	return this.password;
   }
   public void setSeatNumber(String seatNumber){
   	this.seatNumber=seatNumber;
   }
   public double getTicketPrice(){
   	return this.price();
   }

}
class Bus{
	private static String busNumber="MH-12-AA-1234";
	private static String arrivalTime="7.30pm";
	private static String location="Deccan Pune";

	private Driver driver;
	private Manager manager;
	private final static int CAPACITY=40;
	private int passengerIndex=0;
	private Passenger[] passengerList= new Passenger[CAPACITY];
	private String [][]seats=new String [10][4];
	//non static block to tag seats number in an array
	{
		char ch='A';
		for(int rows =0;rows<10;rows++){
			for(int columns=0;columns<4;columns++){
				seats[rows][columns]=""+ch+(columns+1);
			}
			ch++;
		}
	}
   //non static block is used to add independent Driver object (impli)
   {
   	driver=new Driver("ramesh kumar",6754321987l,"DL-12345432678");
   }
   public void addManager(Manager manager){
   	this.manager=manager;
   }
   public Manager getManager(){
   	return this.manager;
   }
   public String[][] getSeats(){
   	return this.seats;
   }
   public void addPassenger(passenger passenger,String seatNumber ){
   	passengerList[passengerIndex++]=passenger;
   	passenger.setSeatNumber(seatNumber);
   }
   public Drive getDrive(){
   	return this.drive;
   }
   public void getBusInfo(){
   	System.out.println("\n BUS INFO");
   	System.out.println("number:"+busNumber);
   	System.out.println("location: "+location);
   	System.out.println("arrivalTime:"+arrivalTime);
   	}
   	public Passenger[] getPassengerList(){
   		return this.passengerList;
   	}
   }

class Application{
	private Bus bus= new Bus();
	private ArrayList<Passenger>passengerList=new ArrayList<Passenger>();
	public void launch(){
		for(; ;){
			System.out.println("\n *****WELCOME *****\n");
			System.out.println("\n LAL_PARI BOOKING SYSTEM");
			System.out.println("1.Login");
			System.out.println("2.Create Account");
	     System.out.println("3.Exit");
			System.out.println("\n Enter your option : ");
			int option=new Scanner(System.in).nextInt();
		   switch(option){
		   case 1->login();
		   case 2-> createAccount();
		   default->System.out.println("\n INVALID OPTION \n");
		   }
		   }

		}

public void createAccount(){
  System.out.println("\n CREATE ACCOUNT MODULE");
  System.out.println("\n passenger");
  System.out.println("\n manager");
  System.out.println("Enter Your Option");
  int opt=new Scanner(System.in).nextInt();
  switch(opt){
  case 1-> passengerAccountCreation();
  case 2-> managerAccountCreation();
  default->System.out.println("\n INVALID OPTION \n");
  }
}
public void passengerAccountCreation(){
	System.out.println("\n PASSENGER ACCOUNT CREATION MODULE");
	System.out.print("name: ");
	String name=new Scanner(System.in).nextLine();
	System.out.print("password: ");
	String password=new Scanner(System.in).next();
	System.out.print("contact: ");
long conatct=new Scanner(System.in).nextLong();
	System.out.print("email: ");
	String email=new Scanner(System.in).next();
	System.out.print("gender: ");
	String gender=new Scanner(System.in).nextLine();
	System.out.print("age: ");
	String age=new Scanner(System.in).nextInt();
	Passenger passenger=new Passenger(name,password,contact,email,age,gender);
	for(passenger ele: passengerList){
		if(ele.getContact()==contact){
			System.out.println("\n passenger account already exit \n ");
			break;
		}
	}
 passengerList.add(passenger);
}
public void managerAccountCreation(){
	if(bus.getManager()!=null){
		System.out.println("\n MANAGER ACCOUNT ALREADY EXIT \n");
		return;
	}
System.out.println("\n MANAGER ACCOUNT CREATION MODULE");
System.out.print("name: ");
String name=new Scanner(System.in).nextLine();
System.out.print("contact: ");
long contact=new Scanner(System.in).nextLong();
System.out.print("password:");
String password=new Scanner(System.in).next();
Manager manager=new Manager(name,contact,password);
bus.addManager(manager);
}
public void login(){
	System.out.println("\n LOGIN MODULE");
	System.out.print("contact: ");
	long contact=new Scanner(System.in).nextLong();
	System.out.print("password:");
	String password=new Scanner(System.in).next();
	if(bus.getManager()!=null){
		if(contact==bus.getManager().getContact() && password.equals(bus.getManager().getPassword())){
			managerHome();
		}
	
	}
	for(Passenger ele: passengerList){
		if(ele.getContact()==contact && ele.getPassword().equals(password)){
			homePassenger(ele);
			break;
		}
	}
	System.out.println("\n INVALID CRED \n");
}
public void managerHome(){
	for(;;){
		System.out.println("\n MANAGER HOME MODULE ");
		System.out.println("1.viewAllTicket");
		System.out.println("2.Exit");
		System.out.println("Enter your option: ");
		int option=new Scanner(System.in).nextInt();
		switch(option){
		case 1-> viewAllTicket();
		case 2->exit();
			default-> System.out.println("INVALID OPTION \n");

				
		}
	}
}
	public void exit(){
		launch();
	}
	public void homePassenger(Passenger passenger ){
		for(; ;){
			System.out.println("\n PASSENGER HOME MODULE ");
			System.out.println("1.Book seats");
			System.out.println("2.view Ticket");
			System.out.println("3.cancel ticket ");
			System.out.println("4.history");
			System.out.println("5.exit");
			System.out.println("enter your option: ");
			int option=new Scanner(System.in).nextInt();
			switch(option){
			case 1->bookSeats(passenger);
			case 2->viewTicket(passenger);
			case 3-> cancalTicket();
			case 4-> history();
			case 5-> exit();
			default-> System.out.println("\n INVALID OPTION\n ");

			}
		}
	}
	public void bookSeats(Passenger passenger){
		System.out.println("\n BOOKING MODULE");
		viewSeats();
		System.out.println("enter your seat number :");
		String seatNumber=new Scanner(System.in).next();
		boolean flag=checkSeatAvail(seatNumber);
		if(flag){
			System.out.println("\n your seat is confirmed ");
			bus.addPassenger(passenger.seatNumber);
		}
			else{
				System.out.println("\n seat is already booked/invalid \n");

			}
		}
		public boolean checkSeatAvail(String seatNumber){
			String[][]seats= bus.getSeats();
			int i=0;
			for(String []rows:seats){
				int j=0;
				for(String seat :rows){
					if(seats.equals(seatNumber)){
						seats[i][j]="-";
						return true;
					}
					j++;
				}
				i++;
			}
			return false;
		}
		public void viewSeats(){
			System.out.println("\n ****** SEATS ******\n");
			String [][]seats=bus.getSeats();
			for(int i=0;i<10;i++){
				int cnt=1;
				System.out.println("  ");
				for(int j=0;j<4;j++){
					System.out.print(seats[i][j]+" ");

				}
				System.out.println();
			}
		}
		public void viewTicket( Passenger passenger){
			System.out.println("\n VIEW TICKET");
			bus.getBusInfo();
			bus.getDriver().getDriverInfo();
			bus.getManager().getManagerInfo();
			System.out.println("Ticket Price: "+passenger.getTicketPrice());

		}
		public void cancalTicket(){
			System.out.println("\n CANCEL TICKET\n ");

		}
		public void history(){
			System.out.println("\n HISTORY \n");
		}
	}


class LalPariDriver{
  public static void main(String[] args) {
  	Application application=new Application();
  	application.launch();
  }
}