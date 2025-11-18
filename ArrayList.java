import java.util.ArrayList;

public class wrapper {

    public static void main(String[] args){
        Integer i = Integer.valueOf(4);
        System.out.println(i);


        ArrayList<Integer> l1 = new ArrayList<>();

        //add new elemnet
        l1.add(5);
        l1.add(6);
        l1.add(7);
        l1.add(8);

        //get elemt at index
        System.out.println(l1.get(1));

        //print with loop
        for (int j = 0; j < l1.size(); j++) {
            System.out.println(l1.get(j));

        }

        //printing the array list directly
        System.out.println(l1);
        
        //adding element at some index i
        l1.add(1,100);
        System.out.println(l1);
    }
}
