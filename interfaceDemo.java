interface dataProvider{
  float totalMaximumMarks = 8000;
  void calculatePercentage();
}
class intern implements dataProvider{
  private float markSecured;
  private float graceMarks;
  intern(float mark, float graceMarks){
    this.markSecured = mark; 
    this.graceMarks= graceMarks;
  }
  @Override
  public void calculatePercentage(){
    if(markSecured+graceMarks > totalMaximumMarks){
      System.out.println("you entered invalid marks");
    }
    else {
      Float newmarks = ((markSecured+graceMarks)*100)/totalMaximumMarks;
       System.out.println(((markSecured+graceMarks)*100)/totalMaximumMarks);
    }
  }
  
}
class Trainee implements dataProvider{
  private float markSecured;
  Trainee(float marks){
    markSecured=marks;
  }
  public void calculatePercentage(){
    if(markSecured >totalMaximumMarks){ 
      System.out.println("you entered invalid marks");
  }
    else {System.out.println((markSecured*100)/totalMaximumMarks);
    }
  }
}
public class interfaceDemo{
  public static void main(String[] args) {
    intern data1 = new intern(8000, 500);
    data1.calculatePercentage();
    Trainee data2 = new Trainee(6000);
    data2.calculatePercentage();
  }
}





// interface program_to_give_loan_from_a_bank{
// 	void withdraw();
// 	void deposit();
// }
// abstract class Office implements program_to_give_loan_from_a_bank{

// 	public void withdraw() {
// 		System.out.println("Amount withdrawal");
// 	}
// }
// class DelhiOffice extends Office{
// 	public void deposit() {
// 		System.out.println("Amount deposit");
		
// 	}
//   public static void main(String[] args) {
// 	program_to_give_loan_from_a_bank bank=new DelhiOffice();
// 	bank.deposit();
// }	
// }



// public interface program_to_give_loan_from_a_bank {
//       int CAUTION_MONEY = 2000;
//       String createAccount(Customer customer);
//       double issueVehicleLoan(String vehicletype, Customer customer);
//       double issueHouseLoan(Customer customer);
//       double issueGoldLoan(Customer customer);
// }
                  
//                     public class Customer {
//                       private String name;
//                       private String customerId;
        
//                       public String getName() {
//                         return name;
//                       }
        
//                       public void setName(String name) {
//                         this.name=name;
//                       }
//                       public String getCustomerId() {
//                         return customerId;
//                       }
//                       public void setCustomerId(String customerId) {
//                         this.customerId= customerId;
//                       }
//                     }
                   

                    
//                         class MumbaiOffice implements program_to_give_loan_from_a_bank {
//                             public String createAccount(Customer customer){
//                             return "Acc12345";
//                             }
//                             public double issueVehicleLoan(String vehicleType,Customer customer) {
//                               if(vehicleType.equals("bike")) {
//                                 return 100000;
//                               }
//                               else {
//                                 return 500000;
//                               }
//                             }
//                             public double issueHouseLoan(Customer customer){
//                               return 200000;
//                             }
//                           public double issueGoldLoan(Customer customer){
//                             return 500000;
//                           }
                            
//                         }
                      
                    
          
//               class Execute{
//                 public static void main(String[] args){
//                     program_to_give_loan_from_a_bank bank=new MumbaiOffice();  
//                     Customer customer = new Customer();
//                     customer.setCustomerId("cust1001");
//                     customer.setName("Ajay");
//                     String accountNumber = bank.createAccount(customer);
//                     System.out.println("Account number is..." +accountNumber);
//                     double gloan = bank.issueGoldLoan(customer);
//                     System.out.println("Gold loan amount is..." +gloan);
//                     double hloan = bank.issueHouseLoan(customer);
//                     System.out.println("House loan amount is..." +hloan);
//                     double vloan = bank.issueVehicleLoan("bike",customer);
//                     System.out.println("Vehicle loan amount is..." +vloan);
//                     System.out.println("Caution money is..." +program_to_give_loan_from_a_bank.CAUTION_MONEY);
//                 }
//             }
                                           
          
           

                

              
            
