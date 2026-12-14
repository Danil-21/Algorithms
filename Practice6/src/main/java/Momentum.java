public class Momentum implements Optimazer {

    private final double eta;
    private final double beta;
    private final double[] velocity;

    public Momentum(double eta, double beta, int d) {
        this.eta = eta;
        this.beta = beta;
        this.velocity = new double[d];
    }

    @Override
    public void step(double[] p, double[] g, GradientAt gradientAt) {
        for (int i = 0; i < 2; i++) {
            velocity[i] = beta * velocity[i] + g[i];
            p[i] = p[i] - eta * velocity[i]; // .....;
        }
    }

    static void main(String[] args) {
//        Ex2.rollFrom()
    }
}
