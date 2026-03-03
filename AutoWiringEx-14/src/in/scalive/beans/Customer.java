package in.scalive.beans;

public class Customer {
	 private int age;
     private String name;
     private Account acc;
     private Address addr;
     
	
	public Customer(int age, String name, Account acc, Address addr) {
		System.out.println("4 param constructor called...");
		this.age = age;
		this.name = name;
		this.acc = acc;
		this.addr = addr;
	}
    
	public Customer(Account acc, Address addr) {
		System.out.println("acc-addr constructor called...");
		this.acc = acc;
		this.addr = addr;
	}
	public Customer( Address addr,Account acc) {
		System.out.println("addr-acc constructor called...");
		this.acc = acc;
		this.addr = addr;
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
    	System.out.println("HouseNo:"+addr.getHouseNo());
    	System.out.println("City:"+addr.getCity());
    }
}
