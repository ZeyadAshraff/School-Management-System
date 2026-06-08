package main;

class Payment {
    private static int counter = 1;
    private int paymentID; 
    private int studentID;
    private double amount;
    private String paymentDate;

    public Payment(int studentID, double amount, String paymentDate) {
        this.paymentID = counter++;
        this.studentID = studentID;
        this.amount = amount;
        this.paymentDate = paymentDate;
    }

    public void processPayment() {
        System.out.println("Payment of " + amount + " processed on " + paymentDate);
        
    }
//New getters from the feedback
public int getPaymentID() { return paymentID; }
public int getStudentID() { return studentID; }
public double getAmount() { return amount; }
public String getPaymentDate() { return paymentDate; }
}