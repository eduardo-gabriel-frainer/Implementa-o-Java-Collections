public class App {
    public static void main(String[] args) {
        ListaComArray lista = new ListaComArray(10, true);

        lista.add(1);
        lista.add(2);
        lista.add(3);
        lista.add(4);
        lista.add(5);
        lista.add(6);
        lista.add(7);
        lista.add(8);
        lista.add(9);
        lista.add(10);
        System.out.println(lista);

        lista.add(2, 111);
        System.out.println(lista);

        System.out.println(lista.get(3));

        System.out.println(lista.set(4, 9999));
        System.out.println(lista);

        System.out.println(lista.remove(2));
        System.out.println(lista);

        System.out.println(lista.removeFirst(9999));
        System.out.println(lista);

        System.out.println(lista.contains(5));
        System.out.println(lista.contains(9999));

        lista.add(5);
        System.out.println(lista);
        System.out.println(lista.indexOf(5));
        System.out.println(lista.lastIndexOf(5));

        System.out.println(lista.size());
        System.out.println(lista.isEmpty());
        System.out.println(lista.isFull());

        System.out.println(lista.toString());

        lista.clear();
        System.out.println(lista);
        System.out.println(lista.isEmpty());
    }
}