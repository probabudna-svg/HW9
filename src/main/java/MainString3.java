public class MainString3 {
    public static void main (String[] args){
        printCharIndex("hello world", 'l');
        System.out.println();
        printCharIndex("fghjk", 'l');

    }

    public static void printCharIndex(String str, char symb){
        int k = 0;
        for (int i = 0; i < str.length(); i++){
            if (str.charAt(i) == symb){
                System.out.print(i + " ");
                k = 1;
            }
        }
        if (k == 0){
            System.out.println("no");
        }

    }


}
