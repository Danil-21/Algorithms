public interface Optimazer {

    void step(double[] parameters, double[] gradient, GradientAt gradientAt);
}
