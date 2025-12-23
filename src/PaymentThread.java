//public class PaymentThread extends Thread{
//    public void run(){
//        System.out.println("running......");
//    }
//
//}


public class PaymentThread implements Runnable{
    public void run(){
        for(int i = 0; i <= 5;i++){
            System.out.println("running......" + " " + i);

        }
    }

}
