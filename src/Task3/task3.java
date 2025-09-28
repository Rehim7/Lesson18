package Task3;

public class task3 {
    public static void main(String[] args) throws InterruptedException {
        StringBuilder sb = new StringBuilder();
        StringBuffer sbf = new StringBuffer();

        Runnable runnable = new Runnable() {
            @Override
            public void run() {
                for (int i = 0; i < 1000;i++){
                    sb.append("a");


                }
            }
        };
        Runnable runnable2 = new Runnable() {
            @Override
            public void run() {
                for (int i = 0; i < 1000;i++){
                    sbf.append("b");


                }
            }
        };
        Thread thread1 = new Thread(runnable);
        Thread thread2 = new Thread(runnable2);

        thread1.start();
        thread1.join();
        thread2.start();
        thread2.join();

        System.out.println(sb.length() + sbf.length());



    }


}
