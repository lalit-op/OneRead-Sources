package androidx.appcompat.widget.wps.fc.ss.usermodel;

/* JADX INFO: loaded from: classes.dex */
public interface FormulaEvaluator {
    void clearAllCachedResultValues();

    CellValue evaluate(ICell iCell);

    void evaluateAll();

    int evaluateFormulaCell(ICell iCell);

    ICell evaluateInCell(ICell iCell);

    void notifyDeleteCell(ICell iCell);

    void notifySetFormula(ICell iCell);

    void notifyUpdateCell(ICell iCell);
}
