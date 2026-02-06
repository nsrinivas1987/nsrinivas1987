package org.interview;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        System.out.printf("Hello and welcome!");
        Main main = new Main();
        List<String> inputlist = Arrays.asList("eat", "tea", "tan", "ate", "nat", "bat");
        boolean flag = main.validate(inputlist);
        if(flag){
            main.anogramGroupby(inputlist);
        }


//Input: [“eat”, “tea”, “tan”, “ate”, “nat”, “bat”]
//Output: [ [“bat”], [“nat”, “tan”], [“ate”, “eat”, “tea”] ]

    }
    public void anogramGroupby(List<String> inputlist) {
        System.out.println("inputs are::");
        System.out.println(inputlist);
        List<String> groupbylist = new ArrayList<>();
        for(String s : inputlist){
            //System.out.println(s);//eat
            char[] chars1 = s.toCharArray();//[e,a,t]
            //check s anogram given strings
            for(int i = 0; i < chars1.length; i++){//e,a,t
                for(int j = 0; j < chars1.length; j++){//e,a,t
                    String temp = String.valueOf(chars1[i]);
                    if(s.contains(temp)) {
                        if (chars1[i] == chars1[j]) {
                            System.out.print(chars1[j] + "");
                        }
                    }

                    //System.out.print("groupbyList:"+groupbylist);
                }
                groupbylist.add(chars1 + "");


            }

        }



    }
    public boolean validate(List<String> inputlist) {
        for (int i = 0; i < inputlist.size(); i++) {
            if (inputlist.get(i).length() < 2) {
                System.out.println("Invalid input");
            }
        }
        return true;
    }


}