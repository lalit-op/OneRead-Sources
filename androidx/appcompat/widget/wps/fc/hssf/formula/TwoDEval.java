package androidx.appcompat.widget.wps.fc.hssf.formula;

import androidx.appcompat.widget.wps.fc.hssf.formula.eval.ValueEval;

/* JADX INFO: loaded from: classes.dex */
public interface TwoDEval extends ValueEval {
    TwoDEval getColumn(int i10);

    int getHeight();

    TwoDEval getRow(int i10);

    ValueEval getValue(int i10, int i11);

    int getWidth();

    boolean isColumn();

    boolean isRow();

    boolean isSubTotal(int i10, int i11);
}
