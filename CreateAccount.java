/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package basicbankingsystem;
import java.util.Scanner;
/**
 *
 * @author yolan
 */
public class CreateAccount extends BankAccount {
    
    private static int accountNumber = 123456;
    private String address;
    private String phoneNumber;
    private String email;
    private String idNum;
    
    //NB, add the other constructors to the parameters
    public CreateAccount (String address, double initialBalance, String phoneNumber, String email, String idNum, String accountHolderName){
    
        super(generateAccountNumber(), accountHolderName, initialBalance);   
        this.address = address;
        this.phoneNumber = phoneNumber;
        this.email = email;
        this.idNum = idNum;
    }
    
     
    //Generate and incrementing the acc num
    private static String generateAccountNumber() {
    
        return String.valueOf(accountNumber++);
    }
    
    public CreateAccount createAccount(){
        
        Scanner sc = new Scanner(System.in);
        
        //System.out.print("Enter account number: ");
        //String accountNumber = sc.nextLine();
        
        System.out.print("Enter account holder name: ");
        String accountHolderName = sc.nextLine();
        
        System.out.print("Enter initial balance: ");
        double initialBalance = sc.nextDouble();
        sc.nextLine();  // Clear the buffer
        
        System.out.print("Enter address: ");
        String address = sc.nextLine();
        
        System.out.print("Enter phone number: ");
        String phoneNumber = sc.nextLine();
        
        System.out.print("Enter email: ");
        String email = sc.nextLine();
        
        System.out.print("Enter ID number: ");
        String idNum = sc.nextLine();
        
    
        return new CreateAccount( accountHolderName, initialBalance, address, phoneNumber, email, idNum);
    }
    
    public void displayAccountInfo (){
    
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Holder: " + super.getAccountHolderName());
        System.out.println("Balance: " + super.getBalance());
        System.out.println("Address: " + address);
        System.out.println("Phone: " + phoneNumber);
        System.out.println("Email: " + email);
        System.out.println("ID Number: " + idNum);
        
        
        
    }
    
}
