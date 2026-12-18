package androidx.appcompat.widget.wps.fc.hssf.formula;

import androidx.appcompat.widget.wps.fc.hssf.formula.ptg.NameXPtg;
import androidx.appcompat.widget.wps.fc.ss.SpreadsheetVersion;

/* JADX INFO: loaded from: classes.dex */
public interface FormulaParsingWorkbook {
    int getExternalSheetIndex(String str);

    int getExternalSheetIndex(String str, String str2);

    EvaluationName getName(String str, int i10);

    NameXPtg getNameXPtg(String str);

    SpreadsheetVersion getSpreadsheetVersion();
}
