package Task2;

import java.util.*;

public class task2 {
    public ArrayList<List<String>> groupAnagrams(String[] strs) {
        HashMap<String , List<String>> hashMap = new HashMap<>();
        for (String myString : strs){
            char[] charArray = myString.toCharArray();
            Arrays.sort(charArray);
            String sorted = new String(charArray);
            if (!hashMap.containsKey(sorted)) {
                hashMap.put(sorted, new ArrayList<>());
            }
            hashMap.get(sorted).add(myString);
        }
        return new ArrayList<>(hashMap.values());
        }
}



//        StringBuilder sb = new StringBuilder("\"Java çox güclüdür\"");
//        sb.insert(0,"Başlanğıc: ");
//        sb.append(" :Son" );
//        System.out.println(sb);
//
//
//        StringBuilder sb2 = new StringBuilder("\"StringBuilder çox faydalıdır!!!\"");
//        sb2.delete(0,5);
//        sb2.delete(24,27);
//        System.out.println(sb2);


//        String sb3 = new String("Java ilə StringBuildfyfyfyfyfyfyfyer öyrənmək çox maraqlıdır");
//        String[] yenicumle = sb3.split(" ");
//        StringBuilder sb = new StringBuilder();
//        for(var soz : yenicumle){
//            if(soz.length() > sb.length() ){
//                sb.setLength(0);
//                sb.append(soz);
//            }
//
//
//        }
//        System.out.println(sb);


//        String[] sozler = {"Level", "Java", "Anna", "Palindrome", "civic"};
//        for (String soz : sozler){
//            String orginalsoz = soz.toLowerCase();
//            StringBuilder sb4 = new StringBuilder(orginalsoz);
//            String reversed = String.valueOf(sb4.reverse());
//
//            boolean cavab = orginalsoz.equals(reversed);
//            System.out.println(cavab);
//        }






