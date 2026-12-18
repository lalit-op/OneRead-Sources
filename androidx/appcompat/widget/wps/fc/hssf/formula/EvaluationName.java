package androidx.appcompat.widget.wps.fc.hssf.formula;

import androidx.appcompat.widget.wps.fc.hssf.formula.ptg.NamePtg;
import androidx.appcompat.widget.wps.fc.hssf.formula.ptg.Ptg;

/* JADX INFO: loaded from: classes.dex */
public interface EvaluationName {
    NamePtg createPtg();

    Ptg[] getNameDefinition();

    String getNameText();

    boolean hasFormula();

    boolean isFunctionName();

    boolean isRange();
}
