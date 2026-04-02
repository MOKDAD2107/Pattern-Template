package templates;

public class TemplateImpl2 extends Template {
    @Override
    protected int param() {
        return 6;
    }

    @Override
    protected double compute(int a, int b) {
        return Math.sqrt(a*a + b*b);
    }
}
