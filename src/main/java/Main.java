public class Main {
    public static void main(String[] args) {

        OMasyvas<String> names = new OMasyvas<>(3);

        try {
            names.set(0, "value1");
            names.set(1, "value2");
            names.set(2, "value3");

            System.out.println(names);

            System.out.println("Element at index 1: "
                    + names.get(1));

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}