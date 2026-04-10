// import java.io.File;
// import java.io.IOException;
package src.finance;
public class bank {
    private String bankName;
    protected String area;
    String phoneNo;
    public int noOfEmployees;
    bank(String bankname, String area, String phoneno, int noofemployees){
        this.bankName = bankname;
        this.area = area;
        this.phoneNo = phoneno;
        this.noOfEmployees = noofemployees;
    }
    public void displayDetails(){
        System.out.println("bankname is "+ bankName);
        System.out.println("bankarea is "+ area);
        System.out.println("bank phone no. "+ phoneNo);
        System.out.println("no. of employees is "+ noOfEmployees);
    }
}
