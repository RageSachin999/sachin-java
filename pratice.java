public class pratice {
    public static void main(String[] args) {
        String name = "Sachin Kumar Vishwakarma";
        name = name.toUpperCase();
        System.out.println(name);

        // Question 2 
        name = name.replace(" ","_");
        System.out.println(name);

        // Question 3
        String sname = "Dear <|name|> Thanks a lot";
        sname = sname.replace("<|name|>","Sachin");
        System.out.println(sname);

        // Question 4
        String detect = "AI is  the best    tool";
        System.out.println(detect.indexOf("  "));
        System.out.println(detect.indexOf("   "));

    }
}
