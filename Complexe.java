public class Complexe {

    private double re;
    private double im;

    public Complexe(double re, double im) {
        this.re = re;
        this.im = im;
    }

    public String info() {
        return "<re:" + re + ",im:" + im + ">";
    }

    public Complexe produit(Complexe z1) {
        double r = this.re * z1.re - this.im * z1.im;
        double i = this.re * z1.im + this.im * z1.re;
        return new Complexe(r, i);
    }

    public static Complexe produit(Complexe z1, Complexe z2) {
        double r = z1.re * z2.re - z1.im * z2.im;
        double i = z1.re * z2.im + z1.im * z2.re;
        return new Complexe(r, i);
    }
}
