class Customer {
    String name;
    int accountnum;
    int balance;
    Customer(String name,int accountnum,int balance){
        this.name=name;
        this.accountnum=accountnum;
        this.balance=balance;
    }
    void deposit(int amount){
        balance += amount;
        System.out.println("Deposited Sucessfully");
    }
    void withdraw(int amount){
        if(amount >= balance){
             System.out.println("insufficient funds");
        }
        else balance-=amount;
    }
    void checkbalance(){
        System.out.println(balance);
    }
}
