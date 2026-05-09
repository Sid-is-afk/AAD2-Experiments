import java.util.HashSet; 
public class HashSetDemo { 
      public static void main(String[] args) { 
            
            HashSet<String> hs = new HashSet<String>(); 
             
            hs.add("Odisha"); 
            System.out.println("Hash Table after adding 1st element : " + hs);
            hs.add("Delhi"); 
            System.out.println("Hash Table after adding 2nd element : " + hs);
            hs.add("Assam"); 
            System.out.println("Hash Table after adding 3 elements : " + hs);       
            System.out.println("Hash Table contains Delhi : " + hs.contains("Delhi")); 
            System.out.println("Hash Table contains Mumbai : " + hs.contains("Mumbai")); 
            hs.remove("Delhi"); 
            System.out.println("Hash Table after removing Delhi : " + hs); 
            System.out.println("Hash Table contains Delhi : " + hs.contains("Delhi")); 
      } 
} 