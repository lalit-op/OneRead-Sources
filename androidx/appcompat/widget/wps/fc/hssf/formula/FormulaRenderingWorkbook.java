package androidx.appcompat.widget.wps.fc.hssf.formula;

import androidx.appcompat.widget.wps.fc.hssf.formula.ptg.NamePtg;
import androidx.appcompat.widget.wps.fc.hssf.formula.ptg.NameXPtg;

/* JADX INFO: loaded from: classes.dex */
public interface FormulaRenderingWorkbook {
    EvaluationWorkbook.ExternalSheet getExternalSheet(int i10);

    String getNameText(NamePtg namePtg);

    String getSheetNameByExternSheet(int i10);

    String resolveNameXText(NameXPtg nameXPtg);
}
