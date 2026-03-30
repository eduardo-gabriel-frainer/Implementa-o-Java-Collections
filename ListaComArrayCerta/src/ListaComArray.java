
public class ListaComArray {

    private Integer[] array;
    private boolean resizable;
    private int initialCapacity;
    private int counter;
    private final static int x = 10;

    //Primeira onda
    public ListaComArray() {
        this(x);
    }

    public ListaComArray(int initialCapacity) {
        this(initialCapacity, true);
    }

    public ListaComArray(int initialCapacity, boolean resizable) {
        this.initialCapacity = initialCapacity;
        this.resizable = resizable;
        this.counter = 0;
        this.array = new Integer[initialCapacity];
    }

    public boolean add(Integer obj) {

        if (counter == array.length) {
            if (!resizable) {
                return false;
            }
            resizeArrayList();
        }

        array[counter] = obj;
        counter++;

        return true;
    }

    public boolean add(int index, Integer obj) {
      
        if (index < 0 || index > counter) {
            return false;
        }
    
        if (counter == array.length) {
            if (!resizable) {
                return false;
            }
            resizeArrayList();
        }

        for (int i = counter; i > index; i--) {
            array[i] = array[i - 1];
        }
    
        array[index] = obj;
    
        counter++;
    
        return true;
    }

    private void resizeArrayList() {
        Integer[] novoArray = new Integer[array.length + x]; 

        System.arraycopy(array, 0, novoArray, 0, counter);

        array = novoArray;
    }

    public Integer remove(int index) {
        if (index < 0 || index >= counter) {
            return null;
        }

        Integer deletado = array[index];

        for(int i = index; i < counter - 1; i++){
            array[i] = array[i + 1];
        }
        array[counter - 1] = null;
        counter--;
        return deletado;

    }

    public boolean removeFirst(Integer element) {
        for (int i = 0; i < counter; i++) {
            if (array[i] != null && array[i].equals(element)) {
                remove(i); 
                return true;
            }
        }
        return false;
    }

    public Integer get(int index) {
        if (index < 0 || index >= counter) {
            return null;
        }
        return array[index];
    }

    public void clear() {
        if(resizable){
            Integer[] novoArray = new Integer[initialCapacity];
            array = novoArray;
        }
        counter = 0;
    }

    public Integer set(int index, Integer element) {
        if (index < 0 || index >= counter) {
            return null;
        }

        Integer antigo = array[index];

        array[index] = element;

        return antigo;
    }

    public int size() {
        return counter;
    }

    public boolean isEmpty() {
        if(counter == 0){
            return true;
        }
        return false;
    }

    public boolean isFull() {
        if(resizable) {
            return false;
        }
        if(array.length == counter){
            return true;
        }
        return false;
    }

    public boolean contains(Integer element) {
        for (int i = 0; i < counter; i++) {
            if (array[i].equals(element)) {
                return true;
            }
        }
        return false;
    }

    public int indexOf(Integer element) {
        for (int i = 0; i < counter; i++) {
            if (array[i].equals(element)) {
                return i;
            }
        }
        return -1;
    }

    public int lastIndexOf(Integer element) {
        for (int i = counter - 1; i >= 0; i--) {
            if (array[i].equals(element)) {
                return i;
            }
        }
        return -1;
    }

    public Integer[] toArray() {
        Integer[] novoArray = new Integer[counter];
        for (int i = 0; i < counter; i++) {
            novoArray[i] = array[i];
        }
        return novoArray;
    }

    @Override
    public String toString() {
        if(counter == 0){
            return "[]";
        }

        StringBuilder sb = new StringBuilder();
        sb.append("[");
        for(int i = 0; i < counter; i++){
            sb.append(array[i]);
            if(i < counter - 1){ 
                sb.append(", ");
            }
        }
        sb.append("]");
        System.out.println(sb);
        return sb.toString();
    }

}
