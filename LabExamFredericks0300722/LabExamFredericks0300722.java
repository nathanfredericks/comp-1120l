public class LabExamFredericks0300722 {
    public static void main(String[] args) {
        Alien[] aliens = new Alien[5];
        aliens[0] = new Zork("Frank", 4, 3);
        aliens[1] = new Badorks("Ella", 2, 5, 3);
        aliens[2] = new Quadorks("Jenna", 4, 4, 6);
        aliens[3] = new Veemorks("Talullah", 3);
        aliens[4] = new Bleemorks("Helen", 6, 2);

        for (Alien alien : aliens) {
            System.out.println(alien);
        }
    }
}
