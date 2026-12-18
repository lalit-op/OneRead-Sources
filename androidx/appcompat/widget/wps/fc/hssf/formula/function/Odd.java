package androidx.appcompat.widget.wps.fc.hssf.formula.function;

/* JADX INFO: loaded from: classes.dex */
public final class Odd extends NumericFunction.OneArg {
    private static final long PARITY_MASK = -2;

    private static long calcOdd(double d) {
        double d10 = d + 1.0d;
        long j10 = ((long) d10) & PARITY_MASK;
        return ((double) j10) == d10 ? j10 - 1 : j10 + 1;
    }

    @Override // androidx.appcompat.widget.wps.fc.hssf.formula.function.NumericFunction.OneArg
    public double evaluate(double d) {
        if (d == 0.0d) {
            return 1.0d;
        }
        return d > 0.0d ? calcOdd(d) : -calcOdd(-d);
    }
}
