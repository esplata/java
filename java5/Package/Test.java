class Test {
  public static void main(String args[]) {
    pac2.Principale pr = new pac2.Principale();
    pac2.IndipendenteNelPackage indpk = new pac2.IndipendenteNelPackage();
    pac1.DerivataEsterna deres = new pac1.DerivataEsterna();
    pac1.IndipendenteEsterna indes = new pac1.IndipendenteEsterna();
    pac2.DerivataNelPackage derpk = new pac2.DerivataNelPackage();

    System.out.println("************************");
    pr.StampaVarIstanza();
    System.out.println("************************");
    derpk.StampaVarIstanza();
    derpk.StampaMembriOggetto();
    System.out.println("************************");
    indpk.StampaMembriOggetto();
    System.out.println("************************");
    deres.StampaVarIstanza();
    deres.StampaMembriOggetto();
    System.out.println("************************");
    indes.StampaMembriOggetto();
  }
}
