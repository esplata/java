import java.awt.Point;

public class ReferencesTest {
    public static void main(String args[]){
            Point Pt1, Pt2;
            Pt1 = new Point(100,100);
            Pt2 = Pt1;

            Pt1.x = 200;
            Pt2.y = 200;

            System.out.println("Pt1 : " + Pt1.x + "," + Pt1.y);
            System.out.println("Pt2 : " + Pt2.x + "," + Pt2.y);
    }
}
