package testjava;


public class checkreference {
    public static void testfunction(){
        System.out.println("hello from test function");
    }
    public static void main(String[] arg){
        String str = "welcome elsayed at home";
        for (String letter: str.split(" ")){
            System.out.println(letter);
        }
        for(int it=str.length()-1;it>0; it--){
            System.out.print(str.charAt(it));
        }
        System.out.print("\n************************\n");
        testfunction();
        System.out.println("************************");
        methoddemo test = new methoddemo();
        System.out.println(test.getdatafromMethodDemo());
    }
    
}
