package androidx.appcompat.widget.wps.fc.hssf.formula.function;

/* JADX INFO: loaded from: classes.dex */
public abstract class MinaMaxa extends MultiOperandNumericFunction {
    public static final Function MAXA = new MinaMaxa() { // from class: androidx.appcompat.widget.wps.fc.hssf.formula.function.MinaMaxa.1
        @Override // androidx.appcompat.widget.wps.fc.hssf.formula.function.MultiOperandNumericFunction
        public double evaluate(double[] dArr) {
            if (dArr.length > 0) {
                return MathX.max(dArr);
            }
            return 0.0d;
        }
    };
    public static final Function MINA = new MinaMaxa() { // from class: androidx.appcompat.widget.wps.fc.hssf.formula.function.MinaMaxa.2
        @Override // androidx.appcompat.widget.wps.fc.hssf.formula.function.MultiOperandNumericFunction
        public double evaluate(double[] dArr) {
            if (dArr.length > 0) {
                return MathX.min(dArr);
            }
            return 0.0d;
        }
    };

    public MinaMaxa() {
        super(true, true);
    }
}
