package opps;
public class Mobile {
	//propertiespublic class Account {
	private String accountNo;
	private double balance;
	//constructor
public Account(String accountNo,double balance) {
	this.accountNo=accountNo;
	this.balance=balance;
}
	//creating getter
	public String getaccountNo() {
		return accountNo;
	}
	public double getbalance() {
		return balance;
	}
	// deposite method 
	public void deposite( double amount) {
		if (amount>0) {
			balance=balance+amount;
		}	
	}
// withdaw amount
		public boolean withdraw(double amount) {
			if( amount>0 && balance>=amount) {
				balance=balance-amount;
				return true;}
			else {
				return false;
			}
		}
	// creating sub class
	class SavingsAccount extends Account	{
		private double interestRate ;
	//constructor
		public SavingsAccount(String accountNo,double balance, double interestRate ) {
             super(  accountNo, balance) ;
             this.interestRate=interestRate;
		}
             public double calculatInterestRate () {
            	 return getbalance() *
            	 interestRate/100;	 
             }
	}
    //creating current account subclass
             class CurrrentAccount extends Account{
            	 private double overdraftlimit;
       // creating constructor
           public  	CurrrentAccount (String accountNo,double balance, double overdraftlimit ) {
        	   super( accountNo,balance);
        		   this.overdraftlimit=overdraftlimit;
        	   }
        	   
           public boolean withdraw(double amount) {
   			if( amount<=balance+overdraftlimit) {
   				balance=balance-amount;
   				return true;}
   			else {
   				return false;   	 
		}  
           }     
             }}	
             


	private String brand;
	private int price;
	//getter
	public String getbrand() {
		return brand;
	}
	public int getprice() {
		return price;
	}
	//setter
	public void setbrand( String brand) {
		this.brand=brand;
	}
	public void setprice( int price) {
		this.price=price;
	}
	public class Mobiledriver{
		public static void main (String[]args) {
			Mobile  s=new Mobile ();
			System.out.println(s.getbrand());
			System.out.println(s.getprice());
			s.setbrand("oppo");
			s.setprice(12345);
			System.out.println("tha brand name: "+s.getbrand() );
			System.out.println( "the price:" +s.getprice());
			
		}
		
	}

}
