package templates;

public class TemplateImpl extends Template {
    @Override
    public int param() {
        return 5;
    }

    @Override
    public double compute(int a, int b) {
        return Math.sqrt(a*a + b*b);
    }
}
