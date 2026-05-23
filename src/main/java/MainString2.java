public class MainString2 {
    public static void main (String[] args){
        System.out.println(substringIndex("abcdefgh", "def"));
        System.out.println(substringIndex("abcdegh", "def"));

    }


    public static int substringIndex(String str, String sub){
        int ind = -1;
        if (str.contains(sub)){
            ind = str.indexOf(sub);
        }
        return ind;

    }

}
