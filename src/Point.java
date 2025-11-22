public class Point {

    private int x;
    private int y;

    public Point() {
        this.x = 0;
        this.y = 0;
    }

    public Point(int x, int y) {
        setX(x);   // utilise validation
        setY(y);
    }

    // Getters
    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    // Setters avec validation
    public void setX(int x) {
        if (x < 0) {
            System.out.println("Erreur : x ne peut pas être négatif !");
        } else {
            this.x = x;
        }
    }

    public void setY(int y) {
        if (y < 0) {
            System.out.println("Erreur : y ne peut pas être négatif !");
        } else {
            this.y = y;
        }
    }

    // Déplacement en respectant la règle
    public void deplacer(int dx, int dy) {
        if (x + dx >= 0) this.x += dx;
        else System.out.println("Déplacement x invalide (résultat négatif)");

        if (y + dy >= 0) this.y += dy;
        else System.out.println("Déplacement y invalide (résultat négatif)");
    }

    // distance à l'origine
    public double distanceToOrigin() {
        return Math.sqrt(x*x + y*y);
    }

    @Override
    public String toString() {
        return "(" + x + ", " + y + ")";
    }
}
