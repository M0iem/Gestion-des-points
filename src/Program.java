import java.util.ArrayList;

public class Program {

    public static void main(String[] args) {

        ArrayList<Point> points = new ArrayList<>();

        // 1. Ajouter plusieurs points
        points.add(new Point(3, 4));
        points.add(new Point(1, 1));
        points.add(new Point(5, 2));
        points.add(new Point(0, 7));

        // 2. Afficher tous les points
        System.out.println("Liste des points :");
        for (Point p : points) {
            System.out.println(p);
        }

        // 3. Trouver le point le plus proche de l'origine
        Point proche = trouverPointLePlusProche(points);
        System.out.println("\nPoint le plus proche de l'origine : " + proche);
    }

    // Méthode pour trouver le point le plus proche de l'origine
    public static Point trouverPointLePlusProche(ArrayList<Point> liste) {

        if (liste.isEmpty()) return null;

        Point minPoint = liste.get(0);
        double minDistance = minPoint.distanceToOrigin();

        for (Point p : liste) {
            double d = p.distanceToOrigin();
            if (d < minDistance) {
                minDistance = d;
                minPoint = p;
            }
        }

        return minPoint;
    }
}
