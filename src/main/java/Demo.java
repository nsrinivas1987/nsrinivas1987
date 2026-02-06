import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Demo {
    //Input: [“eat”, “tea”, “tan”, “ate”, “nat”, “bat”]
//Output: [ [“bat”], [“nat”, “tan”], [“ate”, “eat”, “tea”] ]
    public static void main(String[] args) {
        String[] arr = {"eat", "tea", "tan", "ate", "nat", "bat"};

        for(int i =0;i<arr.length;i++){
            System.out.println(arr[i]);

           System.out.println();
            Map<String,Long> map = (Arrays.stream(arr[i].split(""))
                    .collect(Collectors.groupingBy(s->s,Collectors.counting())));
            List<List<String>> li= new ArrayList<>();
           for(int j=i+1;j<arr.length;j++){

               Map<String,Long> map1 = (Arrays.stream(arr[i].split(""))
                       .collect(Collectors.groupingBy(s->s,Collectors.counting())));
                for(Map.Entry<String,Long> entry:map.entrySet()){
                    List<String> list1 = new ArrayList<>();
                    for(Map.Entry<String,Long> entry1:map1.entrySet()){

                        if(entry.getKey()==entry1.getKey()){
                            if(entry.getValue()==entry1.getValue()){
                                list1.add(arr[i]);
                                //li.add(arr[i]);
                            }
                        }

                    }

                }
           }
        }
    }
}
