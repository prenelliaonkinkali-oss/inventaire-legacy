public class StockTest {
    public static void main(String[] args) {
        Stock stock = new Stock();

        stock.entrer(10);
        if (stock.quantite() != 10) {
            throw new AssertionError("Erreur après entrée en stock");
        }

        stock.sortir(3);
        if (stock.quantite() != 7) {
            throw new AssertionError("Erreur après sortie de stock");
        }

        try {
            stock.sortir(8);
            throw new AssertionError("Le stock insuffisant aurait dû être refusé");
        } catch (IllegalArgumentException e) {
            System.out.println("Test stock insuffisant : OK");
        }

        try {
            stock.entrer(-2);
            throw new AssertionError("Une quantité négative aurait dû être refusée");
        } catch (IllegalArgumentException e) {
            System.out.println("Test quantité négative : OK");
        }

        System.out.println("Tous les tests Stock sont réussis.");
    }
}