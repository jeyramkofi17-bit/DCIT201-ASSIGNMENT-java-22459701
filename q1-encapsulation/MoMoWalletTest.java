public class MoMoWalletTest{
    public static void main(String[] args){
        MoMoWallet wallet1 = new MoMoWallet("John Doe", "0241234567", "1234");
    MoMoWallet wallet2 = new MoMoWallet("Jane Smith", "0247654321", "5678");
        //first deposit to wallet1.  
        wallet1.deposit(1000);
        //attempting to deposit a negative amount to wallet2.  
        wallet2.deposit(-200);
        //first withdrawal from wallet1 with incorrect pin.
          wallet1.withdraw(500, "1235");
        //first withdrawal from wallet1 with correct pin.
          wallet1.withdraw(300, "1234");
          //attempting to transfer to wallet2.
          wallet1.transfer(wallet2, 200, "1234");  
          //attempting to withdraw more than current balance.
          wallet1.withdraw(600,"1234");

          //adding more money to wallet1 and attempting to withdraw more than daily limit.
          wallet1.deposit(5000);
          wallet1.withdraw(4600, "1234");

          //attemping to change pin
          wallet1.changePin("1234", "4321");
          // attemping to use new pin in a transction.
          wallet1.withdraw(100, "4321");

          //attemping to change pin with incorrect pin.
          wallet2.changePin("1236", "8765");
          //attemping to use old pin to withdraw from wallet1.
            wallet1.withdraw(100, "1234");
        
        // transfering money from wallet1 into a null wallet.
        wallet1.transfer(null, 100, "4321");
        // transfering money from wallet1 into itself.
        wallet1.transfer(wallet1, 100, "4321");

        // changing pin for wallet2 with an invalid new pin.
        wallet2.changePin("5678", "124");

        //deposting zero into wallet2.
        wallet2.deposit(0);

        // negative withdrawal from wallet2.
        wallet2.withdraw(-100, "5678");

        //withdrawing zero from wallet2.
        wallet2.withdraw(0, "5678");

        //Using try-catch block for exception handling in varrying scenarios.
          //creaing a new wallet with an invalid pin to test the exception handling.
          try{
          MoMoWallet wallet4 = new MoMoWallet("Adams Hayford ", "0241234567", "223");
        }catch(IllegalArgumentException e){
              System.out.println("Invalid pin: " + e.getMessage());
            }
            //creating a new wallet with an invalid number.   
        try{
             MoMoWallet wallet3 = new MoMoWallet("invalidUser", "241234567","1111");
        }catch(IllegalArgumentException e){
            System.out.println("Invalid phone number: " + e.getMessage());
        }

       System.out.println(wallet1);
       System.out.println(wallet2);

        // testing getters.
        System.out.println("Wallet1 Owner: " + wallet1.getOwnerName());
        System.out.println("Wallet1 Balance: " + wallet1.getBalance());
        System.out.println("Wallet2 Owner: " + wallet2.getOwnerName());
        System.out.println("Wallet2 Balance: " + wallet2.getBalance());
        System.out.println("Wallet1 Phone Number: " + wallet1.getPhoneNumber());
        System.out.println("Wallet2 Phone Number: " + wallet2.getPhoneNumber());   
        System.out.println("Wallet1 Transaction Count: " + wallet1.getTransactionCount());
        System.out.println("Wallet2 Transaction Count: " + wallet2.getTransactionCount());
        System.out.println("Wallet1 Masked Phone Number: " + wallet1.getMaskedPhone());
        System.out.println("Wallet2 Masked Phone Number: " + wallet2.getMaskedPhone());
        
    }
  
}
