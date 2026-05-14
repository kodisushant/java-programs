public class SearchInString {
    public static void main(String[] args) {
        String name = "Sushant";
        char target = 'n';
       System.out.println(String_Search(name,target)); 

    }
    static boolean String_Search(String s,char t){
        if(s.length() == 0)
            return false;
        for(int i=0;i<s.length();i++){
            if(s.charAt(i)==t)
                return true;
        } 
        return false;
    }
}
