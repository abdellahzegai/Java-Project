public class Main {

    public static void main(String[] args) {

        Car x = new Car();

        int valeur[] = {1, 30, 45};

        x.printArray(valeur);

        for (int v : valeur) {
            v = 10;
            System.out.println(v);
        }

        System.out.println(valeur[0]);    }
}
