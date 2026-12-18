package androidx.appcompat.widget.wps.fc.hssf.formula.function;

/* JADX INFO: loaded from: classes.dex */
public final class Sumx2py2 extends XYNumericFunction {
    private static final XYNumericFunction.Accumulator XSquaredPlusYSquaredAccumulator = new XYNumericFunction.Accumulator() { // from class: androidx.appcompat.widget.wps.fc.hssf.formula.function.Sumx2py2.1
        @Override // androidx.appcompat.widget.wps.fc.hssf.formula.function.XYNumericFunction.Accumulator
        public double accumulate(double d, double d10) {
            return (d10 * d10) + (d * d);
        }
    };

    @Override // androidx.appcompat.widget.wps.fc.hssf.formula.function.XYNumericFunction
    public XYNumericFunction.Accumulator createAccumulator() {
        return XSquaredPlusYSquaredAccumulator;
    }
}
