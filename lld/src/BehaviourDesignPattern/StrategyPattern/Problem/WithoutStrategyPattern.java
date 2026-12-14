package BehaviourDesignPattern.StrategyPattern.Problem;

class PaymentService{
    public void processPayment(String paymentMethod){
        if(paymentMethod.equals("Credit Card")){
            System.out.println("Making payment via credit card");
        }
        else if(paymentMethod.equals("Debit Card")){
            System.out.println("Making payment via debit card");
        }
        else if(paymentMethod.equals("UPI")){
            //huge algorithm
            System.out.println("Making payment via UPI");
        }
        else{
            System.out.println("Unsupported Payment method");
        }
    }
}

public class WithoutStrategyPattern {
    public WithoutStrategyPattern(){
        System.out.println("This is WithoutStrategyPattern Constructor");
    }

    public void execute() {
        PaymentService paymentService = new PaymentService();
        paymentService.processPayment("UPI");
    }
}