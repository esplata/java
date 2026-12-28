package pac2;

public class Principale {
  String noAccess = "senza specificatore di accesso";
  public String pub = "public";
  private String pri = "private";
  protected String pro = " protected";

  public void StampaVarIstanza() {
    System.out.println("StampaVarIstanza di Principale");
    System.out.println("noAccess" + noAccess);
    System.out.println("pub " + pub);
    System.out.println("pri " + pri);
    System.out.println("pro " + pro);
  }
}
