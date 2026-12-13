package oopspractice;
import java.util.*;

public class salesEmployee {
	String employeeName;
	int employeeId;
	
	salesEmployee(String name,int id){
		this.employeeName=name;
		this.employeeId=id;
		
	}
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Employee Name:");
		String employeename=sc.nextLine();
		System.out.println("Enter Employee Id:");
		int employeeId=sc.nextInt();
		employeePerformance e=new employeePerformance(employeename,employeeId);
		System.out.println("Performance Profile Created");
		int choice;
		do {
			System.out.println("---Menu ---");
			System.out.println("1.Add Sales");
			System.out.println("2.Recalculate Result");
			System.out.println("3.View Summary");
			System.out.println("4.Exit");
			
			System.out.println("Enter your choice");
			choice=sc.nextInt();
			
			switch(choice) {
			case 1:
				System.out.println("How many sales entries do you want to enter:");
				int n=sc.nextInt();
				for(int i=0;i<n;i++) {
				System.out.println("Enter Sales Amount:");
				double amount=sc.nextDouble();
				e.addSales(amount);
				}
				break;
			case 2:
			
				e.recalculateResult();
				System.out.println("Result Recalculated Successfully");
				break;
			case 3:
				e.viewSummary();
				break;
			case 4:
				System.out.println("Exiting...");
				break;
			default:
				System.out.println("Invalid Choice");
		}
		}
		while(choice != 4);
		sc.close();
			
		}
		
		
	}
	
	class employeePerformance extends salesEmployee{
		ArrayList<Double> salesList=new ArrayList<>();
		double totalSales;
		double avgsales;
		String performanceGrade;
	
		employeePerformance(String name,int id){
			super(name,id);
			this.totalSales=0.0;
			this.avgsales=0.0;
			this.performanceGrade="Not Calculated";
		}
	
		void addSales(double amount) {
			if(amount>0) {
				salesList.add(amount);
				System.out.println("Sales added Successfully");
			}else {
				System.out.println("Invalid Sales amount");
			}
			
		}
		void recalculateResult() {
			totalSales=0;
			for(int i=0;i<salesList.size();i++) {
				totalSales=totalSales+salesList.get(i);
			}
			if(salesList.size()>0) {
				avgsales=totalSales/salesList.size();
				if(avgsales>=15000) {
					performanceGrade="A";
				}else if(avgsales>=10000) {
					performanceGrade="B";
			} else {
				performanceGrade="C";
			}
				
			}
			else {
				avgsales=0;
				performanceGrade="Not Calculated";
			}
		}
		void viewSummary() {
			System.out.println("Performance Summary");
			System.out.println("Employee name : " +employeeName);
			System.out.println("Employee Id : " +employeeId);
			System.out.println("Total Sales :" +totalSales);
			System.out.println("Average Sales :" +avgsales);
			System.out.println("Performance Grade : " +performanceGrade);
		}
	}
		