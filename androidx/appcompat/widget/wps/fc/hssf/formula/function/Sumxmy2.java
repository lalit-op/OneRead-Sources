package androidx.appcompat.widget.wps.fc.hssf.formula.function;

/* JADX INFO: loaded from: classes.dex */
public final class Sumxmy2 extends XYNumericFunction {
    private static final XYNumericFunction.Accumulator XMinusYSquaredAccumulator = new XYNumericFunction.Accumulator() { // from class: androidx.appcompat.widget.wps.fc.hssf.formula.function.Sumxmy2.1
        @Override // androidx.appcompat.widget.wps.fc.hssf.formula.function.XYNumericFunction.Accumulator
        public double accumulate(double d, double d10) {
            double d11 = d - d10;
            return d11 * d11;
        }
    };

    @Override // androidx.appcompat.widget.wps.fc.hssf.formula.function.XYNumericFunction
    public XYNumericFunction.Accumulator createAccumulator() {
        return XMinusYSquaredAccumulator;
    }
}
