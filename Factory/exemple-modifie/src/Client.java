public class Client {
    public static void main(String[] args) {
        ProduitFactory[] fabriques = {new ProduitFactoryA(), new ProduitFactoryB(), new ProduitFactoryC(), new ProduitFactoryD()};
        for (ProduitFactory f : fabriques) f.getProduit().methodeproduit();
    }
}
