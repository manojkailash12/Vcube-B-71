package Programs;

public class gc {
    public void finalize() {
        System.out.println("Object is garbage collected");
    }

    public static void main(String[] args) {

        gc d1 = new gc();
        d1 = null;

        gc d2 = new gc();
        gc d3 = new gc();
        d2 = d3;

        new gc();

        System.gc();
    }
}