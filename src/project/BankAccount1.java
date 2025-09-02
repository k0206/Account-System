package project;

import java.util.Scanner;
public class BankAccount1
{
    int acc_no;
    String name;
    float amount;
    void insert(int a,String b,float amt)
    {
        acc_no = a;
        name = b;
        amount = amt;
    }
    void deposit(float amt)
    {
        amount = amount+amt;
        System.out.println("Deposit: "+amt);
    }
    void withdraw(float amt)
    {
        if(amount<amt)
        {
            System.out.println("Amount ");
        }
        else
            amount = amount - amt;
        System.out.println("withdraw: "+amt);
    }
    void checkBalance()
    {
        System.out.println("Balance is: "+amount);
    }
    void display()
    {
        System.out.println("\n" +"Account Details: "+"\n" +"Account no: "+ acc_no + "\n" + "Account Name: " +name +"\n" +"Amount: " +amount);
    }
}
class testAmount
{
    public static void main (String args[])
    {
        Scanner sc = new Scanner(System.in);
        BankAccount1 ba = new BankAccount1();
        System.out.println();
        System.out.println("____________________________");
        System.out.println("Enter account_no:,Name and Amount");
        int a = sc.nextInt();
        String b = sc.next();
        float amt = sc.nextFloat();

        ba.insert(a,b,amt);
    }
}
