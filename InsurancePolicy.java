package oopspractice;
import java.util.*;

public class InsurancePolicy {
	private String customerName;
	private String policyType;
	private double policyAmount;
	private String policyStatus;
	private double approvedAmount;
	
	public String getCustomerName() {
		return customerName;
	}
	public String getpolicyType() {
		return policyType;
	}
	public double getpolicyAmount() {
		return policyAmount;
	}
	public String getpolicyStatus() {
		return policyStatus;
	}
	public double getapprovedAmount() {	
		return approvedAmount;
	
	}
		InsurancePolicy(String customerName,String policyType,double policyAmount){
	
		this.customerName=customerName;
		this.policyType=policyType;
		this.policyAmount=policyAmount;
	}
	InsurancePolicy(){
		approvedAmount=0;
		policyStatus="Pending";
	}
	InsurancePolicy(String customerName,String policyType){
		this.customerName=customerName;
		this.policyType=policyType;
		this.policyAmount=0;
		this.policyStatus="Pending";
		this.approvedAmount=0;
	}
	public void displaySummary() {
		System.out.println("Policy Summary");
		System.out.println("Customer : " +getCustomerName());
		System.out.println("Policy Type : " +getpolicyType());
		System.out.println("Policy Amount : " +getpolicyAmount());
		System.out.println("Approved Amount : " +getapprovedAmount());
		System.out.println("Policy Status : " +getpolicyStatus());
	}
	public void setApprovedAmount(double amount) {
		if(amount > 0 && amount <= policyAmount) {
			approvedAmount=amount;
			System.out.println("Approved Amount successfully");
		}else {
			System.out.println("Invalid Aproved Amount");
		}
	}
	public void setPolicyStatus(String status) {
		if(status.equalsIgnoreCase("Approved") || status.equalsIgnoreCase("Rejected") || status.equalsIgnoreCase("Pending")) {
			policyStatus=status;
		}else {
			System.out.println("Invalid Status Message");
		}
	}
	
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the customer name");
		String customerName=sc.nextLine();
		System.out.println("Enter the Policy Type:");
		String policyType=sc.nextLine();
		System.out.println("Enter policy Amount: ");
		double policyAmount=sc.nextDouble();

		InsurancePolicy p=new InsurancePolicy(customerName,policyType,policyAmount);
		System.out.println("Policy Profile Created");
		while(true) {
			System.out.println("---Menu---");
			System.out.println("1.Update Approved Amount:");
			System.out.println("2.Change Policy Status");
			System.out.println("3.View Summary");
			System.out.println("4. Exit");
			System.out.println("Enter your choice:");
			int choice=sc.nextInt();
			switch(choice) {
			case 1:
				System.out.println("Enter Approved Amount:");
				double amount=sc.nextDouble();
				p.setApprovedAmount(amount);
				break;
			case 2:
				System.out.println("Enter policy Status:");
				String status=sc.next();
				p.setPolicyStatus(status);
				break;
			case 3:
				p.displaySummary();
				break;
			case 4:
				System.out.println("Exiting..");
				System.exit(0);
				break;
				
			}
		}
		
	}

}
