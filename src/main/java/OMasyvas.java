public class OMasyvas<T> {

    private T[] array;

    @SuppressWarnings("unchecked")
    public OMasyvas(int size) {
        array = (T[]) new Object[size];
    }

    public void set(int index, T value) throws Exception {
        if (index < 0 || index >= array.length) {
            throw new Exception("Error description");
        }
        array[index] = value;
    }

    public T get(int index) throws Exception {
        if (index < 0 || index >= array.length) {
            throw new Exception("Error description");
        }
        return array[index];
    }

    @Override
    public String toString() {
        String result = "[";

        for (int i = 0; i < array.length; i++) {
            result += i + "->\"" + array[i] + "\"";

            if (i < array.length - 1) {
                result += ", ";
            }
        }

        return result + "]";
    }
}