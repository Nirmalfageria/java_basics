import java.util.ArrayList;
public class First {
    public static void main(String[] args) {
        // Scanner sc = new Scanner(System.in); 
        // String name = sc.nextLine();


        // System.out.println(name); 
        // sc.close(); 
        ArrayList<Integer>list = new ArrayList<>();
        list.add(1);
        list.add(2);    
        list.add(3);
        System.out.println(list);
        list.remove(0);
        System.out.println(list.get(1));


        
    }
}