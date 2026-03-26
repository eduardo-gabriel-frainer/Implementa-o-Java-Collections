public class App {
    public static void main(String[] args) throws Exception {
        ListaComArray minhaLista = new ListaComArray(10, true);

        minhaLista.add(1);
        minhaLista.add(2);
        minhaLista.add(3);
        minhaLista.add(4);
        minhaLista.add(5);
        minhaLista.add(6);
        minhaLista.add(7);
        minhaLista.add(8);
        minhaLista.add(9);
        minhaLista.add(10);

        minhaLista.toString();

        minhaLista.clear();

        minhaLista.add(1);
        minhaLista.add(2);

        minhaLista.toString();


        
    }
}
