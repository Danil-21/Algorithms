public class RmsProp implements Optimazer {

    private final double eta;
    private final double rho;
    private final double[] squareAverage;

    RmsProp(double eta, double rho, double eps, int d) {
        this.eta = eta;
        this.rho = rho;
        this.squareAverage = new double[d];
    }

    @Override
    public void step(double[] p, double[] g, GradientAt gradientAt) {
        for (int i = 0; i < 2; i++) {
//            velocity[i] = beta * velocity[i];
            p[i] = p[i] - eta; // .....;
        }
    }
}
