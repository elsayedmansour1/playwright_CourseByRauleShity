package testjava;
import java.util.ArrayList;

class test1{
    int x =10;
    public test1(){
        System.out.println("i'm the constructor without paramters of the test1 class");
        this(10);
    }
    public test1(int x){
        System.out.println("i'm the constructor with paramters of the test1 class");
        x++;
        this.x = x;
    }
}

public class test {
    public static void main(String[] args) {
        test1 myobj = new test1();
        test1 myobj2 = new test1(15);
        System.out.println(myobj.x);
        System.out.println(myobj2.x);

        System.out.println("Hello, Java!");
        System.out.println("Welcome elsayed");
        int x =5;
        String str = "welcome elsayed";
        System.out.println(str + " " + x);
        int[] arr = {1,2,4,5,6,7,8,9,10}; //array of intgers
        int[] arr2 = new int[5];
        ArrayList<Integer> arrList = new ArrayList<>();
        arrList.add(5);
        arrList.add(5);
        arrList.add(5);
        arrList.add(5);
        arrList.add(4);
        arrList.remove(2);
        System.out.println("test");
        for(var it:arrList){
            System.out.println(it);
        }
        System.out.println(arr[0]);
        System.out.println(arr2[0]);
        for(int it=0 ; it < arr.length ; it+=2){
            System.out.println(arr[it]);
        }
        String[] str2 = {"elsayed", "mansour", "elsayed"};
        String txt = "We are the so-called \'Vikings\' from the north.";
        System.out.println(txt);
        for(var num:str2){
            System.out.println("the num: " + num);
        }

    }
}
