package Es1;

public class Es1 {
    static boolean stringaPariDispari(String s) {
        int lunghezza = s.length();
        return lunghezza % 2 == 0;
    }

    static boolean annoBisestile(int anno) {
        if (anno % 4 == 0) {
            if (anno % 100 == 0) {
                return anno % 400 == 0;
            } else {
                return true;
            }
        } else {
            return false;
        }
    }

    static void main() {
        System.out.println(stringaPariDispari("ciao"));
        System.out.println(stringaPariDispari("hello"));
        System.out.println(annoBisestile(2000));
        System.out.println(annoBisestile(1900));
        System.out.println(annoBisestile(2024));
    }
}

