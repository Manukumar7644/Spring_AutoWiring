package in.scalive.beans;

public class Customer {
     private String name;
     private Account acc;
     public Customer(Account accId) {
    	 System.out.println("Customer bean created...");
    	 this.acc=accId;
     }
	
	public void setName(String name) {
		this.name = name;
	}
	
	public void setAcc(Account acc) {
		this.acc = acc;
	}
    public void  display() {
    	System.out.println("Name:"+name);
    	System.out.println("Account id:"+acc.getAcctId());
    	System.out.println("Account balance:"+acc.getBalance());
    }
}
