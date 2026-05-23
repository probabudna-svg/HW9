public class MainString5 {
    public static void main (String[] args){
        PrintSentenceReverse ("Hello course QA");


    }


    public static void PrintSentenceReverse (String sentence){
        String [] words = sentence.split(" ");
        for (int i = 0; i < words.length; i++){
            StringBuilder word = new StringBuilder(words[i]);
            word.reverse();
            words[i] = word.toString();
        }
        for (int i = words.length-1; i >=0; i--){
            System.out.println(words[i]);
        }

    }
}
