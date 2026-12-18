package androidx.appcompat.widget.wps.fc.hssf.formula.function;

/* JADX INFO: loaded from: classes.dex */
public final class Sumx2my2 extends XYNumericFunction {
    private static final XYNumericFunction.Accumulator XSquaredMinusYSquaredAccumulator = new XYNumericFunction.Accumulator() { // from class: androidx.appcompat.widget.wps.fc.hssf.formula.function.Sumx2my2.1
        @Override // androidx.appcompat.widget.wps.fc.hssf.formula.function.XYNumericFunction.Accumulator
        public double accumulate(double d, double d10) {
            return (d * d) - (d10 * d10);
        }
    };

    @Override // androidx.appcompat.widget.wps.fc.hssf.formula.function.XYNumericFunction
    public XYNumericFunction.Accumulator createAccumulator() {
        return XSquaredMinusYSquaredAccumulator;
    }
}
