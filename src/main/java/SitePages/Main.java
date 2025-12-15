package SitePages;

import java.util.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        String s ="abcbdbabccbbc";
        int left=0, right, maxlen=0;

//        Set<Character> chars = new HashSet<>();
//        Set<Character> chars2 = new HashSet<>();
//
//        chars.add('a');
//        chars.add('b');
//        System.out.println("---> "+chars.add('a'));
//        chars2.add('c');
//        chars2.add('d');
//        System.out.println("---> "+chars.remove('a'));
//        System.out.println("---> "+chars.contains('a') + " --->" + chars.addAll(chars2));
//
//        chars.addAll(chars2);
//        System.out.println(chars.contains('c'));
//        System.out.println(">> "+chars2 + " >>"+ chars);
//        chars.removeAll(chars2);
//        System.out.println(">>-- "+chars2 + " >>"+ chars);
        List<String> list = new ArrayList<>();
        list.add("Perry");
        list.add("Bob");
        list.add("John");
        list.add("David");
        list.add("Tommy");
        list.add("Perry");

        System.out.println(list.size());
        System.out.println(list.remove("Perry"));
        System.out.println(list.contains("David")+", index:"+ list.indexOf("David"));

        Object[] names = list.toArray();
        System.out.println(">> "+ Arrays.toString(names));



//        HashMap<String, Integer> map = new HashMap<>();
//        map.put("Perry",1);
//        map.put("Sherry",2);
//        map.put("Harry",3);
//        map.put("Jerry",4);
//        System.out.println("---> "+map.get("Perry"));
//        System.out.println("---> "+map.put("Perry",6));



//        for( right=0; right<s.length(); right++ ) {
//            if(!chars.contains(s.charAt(right))) {
//                System.out.println("+++++++++++++++++++++++++++++++++++++++++");
//                System.out.println("right ="+right);
//                chars.add(s.charAt(right));
//
//                maxlen= right-left+1;
//                System.out.println("left="+left+" chars:"+ chars);
//                System.out.println("maxlen="+maxlen);
//                System.out.println("+++++++++++++++++++++++++++++++++++++++++");
//            }
//            else {
//                System.out.println("=================================");
//                chars.remove(s.charAt(left));
//                left++;
//                maxlen= right-left+1;
//                System.out.println("charAT="+s.charAt(left) +" ,left=" + left + " ,right=" + right +" ,maxlen="+maxlen +" ,chars="+chars);
//                System.out.println("======================");
//            }
//        }
//
//        System.out.println("===================================================================================================================" );
//        otherApproach(s);
    }

    public static int otherApproach(String s ) {
            Set<Character> seen = new HashSet<>();
            int left = 0, maxLength = 0;

            for (int right = 0; right < s.length(); right++) {
                while (seen.contains(s.charAt(right))) {
                    System.out.println("======================");
                    seen.remove(s.charAt(left));
                    left++;
                    System.out.println("max length="+maxLength + " ,left"+left +" ,right="+ right + " ,charAT"+s.charAt(left) + " ,seen="+ seen);
                    System.out.println("======================");
                }
                seen.add(s.charAt(right));
                maxLength = Math.max(maxLength, right - left + 1);
                System.out.println("max length="+maxLength + " ,left"+left +" ,right="+ right + " ,charAT"+s.charAt(left) + " ,seen="+ seen);
            }
    System.out.println("maxLength: "+maxLength);
            return maxLength;
    }
}
