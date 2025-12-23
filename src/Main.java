//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

import java.util.*;
import java.io.*;
public class Main {
    public static void getAcountNumber(BankAccount account){
         account.getAccountBalance();
    }
    public static void main(String[] args) {
        System.out.println("Fintrax Digital Payment Engine");

        BankAccount financeMahima  = new BankAccount(10000,"98765434567890987654");
        System.out.println(BankAccount.getNextAccountCount());
        BankAccount financeMahiru = new BankAccount();
        System.out.println(BankAccount.getNextAccountCount());
        financeMahima.deposit(947494);
        financeMahima.withdraw(938832);
        financeMahima.getAccountBalance();
        financeMahima.withdraw(938832);

        financeMahiru.deposit(1010983);
        financeMahiru.getAccountBalance();

        BankAccount temp = financeMahiru;
        temp.withdraw(929923);
        financeMahiru.getAccountBalance();

        System.out.println("New Updates........");

        // objects passing to methods
        BankAccount financeShalika = new BankAccount(1029202,"939939283");
        getAcountNumber(financeShalika);

        System.out.println("New Server Updates........");

        // Polymorphism
        Employee[] employee = new Employee[2];
        employee[0] = new Engineer("939",100000,"Thushantha",1000);
        employee[1] = new Employee("94",300939,"Mahiru");

        for(Employee emp:employee){
            System.out.println(emp.getBaseSalary());
        }

        System.out.println("New Version Updates........");

        // Advanced Data Structures

        // Arrays
        int[] intArray = new int[7];
        //or
        int[] intArrayA = {10,29,330,39,4049,343};
        int len = intArray.length;
         Customer[] customer = new Customer[2];
         customer[0] = new Kids();  // dummy object not data to initialized for object

        // ArrayList
        ArrayList <String> arrayList = new ArrayList<>();

        //add
        arrayList.add(0,"hellow");

        //set
        arrayList.set(0,"hello");

        System.out.println(arrayList);

        //get
        arrayList.get(0);

        // remove all elements
        arrayList.clear();

        // remove
//        arrayList.remove(0);

        // size
        arrayList.size();

        // indexOf()


        // Set
        Set<String> mySet = new HashSet<>();
        mySet.add("Hello");

        //Map
        Map<String,String> myMap = new HashMap<String,String>();
        myMap.put("a","apple");
        myMap.get("a");

        for(Map.Entry<String,String> map:myMap.entrySet()){
          System.out.println(map.getKey() + map.getValue());
        }



        // Sorting
        Arrays.sort(employee);

        for(Employee e:employee){
            System.out.println(e.name);
        }

        System.out.println();

//        BankGUI ui = new BankGUI();
//        PaymentTable ui2 = new PaymentTable();
//        PaymentGUI ui3 = new PaymentGUI();

        try{
         int a  = 10 / 1;
        }catch(ArithmeticException e ){
         System.out.println("Error" + e);
            try {
                throw new CustomException("Hello bro");
            } catch (CustomException ex) {
                throw new RuntimeException(ex);
            }
        }catch(Exception e){
            System.out.println("Error" + e);
        }finally{
            System.out.println("Finally men");

        }

        // FileWriter

//        try{
//            FileWriter writer = new FileWriter("data.txt",true); // if not true replace old contents
//            writer.write("Hello file writing in java");
//            writer.close();
//        }catch(IOException e){
//
//
//        }

        // Buffer

        try{
            FileWriter writer = new FileWriter("data.txt",true); // if not true replace old contents
            BufferedWriter bw = new BufferedWriter(writer);
            bw.write("Hello file writing in java");
            bw.newLine();
            bw.close();

        }catch(IOException e){

            System.out.println(e);

        }

        try{
            File file = new File("data.txt");
            FileReader reader = new FileReader(file);
            BufferedReader br = new BufferedReader(reader);
            String line;
            while((line = br.readLine()) != null){
                System.out.println(line);
            }
        }catch(Exception e){


        }

        // essay but slower
        try {
            Scanner sc = new Scanner(new File("data.txt"));
            while (sc.hasNextLine()) {
                System.out.println("Heeee");
                System.out.println(sc.nextLine());
            }
        }catch(Exception e){
            System.out.println(e);
        }



        // Thread handling
        Thread t = new Thread(new PaymentThread(),"worker-1");
        Thread t2 = new Thread(new PaymentThread(),"worker-2");

        t.start();
        t2.start();


    }
}