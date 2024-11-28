public class investor extends GeneralAccount {
    
    private wallet wallet;
    private Portofolio portofolio;

    public investor(String username,String password,String Tyrpe,int id,String mail){
        super(username,password,Tyrpe,id,mail);
        this.portofolio=new Portofolio();
        this.wallet= new Wallet();
    }

    public void transactionn(Tranasaction tx){
        wallet.withdraw(tx.getAmount());
        portofolio.upadateportofolio(tx);
    }

    public addmoney(double amount){
        wallet.deposit(amount);
    }

    public String toString(){
        return super.toString();
    }


}
