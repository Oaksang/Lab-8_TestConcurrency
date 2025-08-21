import java.util.ArrayList;

public class Filetest {
    public static void main(String[] args) {
        final BankAccount bc = new BankAccount();
        final int nt=2;
        final int tt=10000;

        ArrayList<Thread> B1=new ArrayList<>();
        ArrayList<Thread> B2=new ArrayList<>();
        for(int i=0;i<nt;i++){
            Thread t1=new Thread(new Runnable() {
                public void run(){
                    for(int j=0;j<tt;j++){

                        bc.deposit(1);
                    }
                }
            }
        ) ;  
            B1.add(t1);
            t1.start();
        }
        for(int i=0;i<nt;i++){
        Thread t2=new Thread(new Runnable() {
                public void run(){
                    for(int j=0;j<tt;j++){

                        bc.withdraw(1);
                    }
                }
            }
        );
            B2.add(t2);
            t2.start();
        }
        for(Thread t: B1){
            try {
                t.join();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        for(Thread t: B2){
            try {
                t.join();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        System.out.println("Actual value "+bc.getBalance());
    }
}
