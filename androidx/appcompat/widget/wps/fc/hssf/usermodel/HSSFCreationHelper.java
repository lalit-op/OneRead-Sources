package androidx.appcompat.widget.wps.fc.hssf.usermodel;

import androidx.appcompat.widget.wps.fc.ss.usermodel.CreationHelper;

/* JADX INFO: loaded from: classes.dex */
public class HSSFCreationHelper implements CreationHelper {
    private HSSFDataFormat dataFormat;
    private HSSFWorkbook workbook;

    public HSSFCreationHelper(HSSFWorkbook hSSFWorkbook) {
        this.workbook = hSSFWorkbook;
        this.dataFormat = new HSSFDataFormat(this.workbook.getWorkbook());
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.CreationHelper
    public HSSFClientAnchor createClientAnchor() {
        return new HSSFClientAnchor();
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.CreationHelper
    public HSSFDataFormat createDataFormat() {
        return this.dataFormat;
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.CreationHelper
    public HSSFFormulaEvaluator createFormulaEvaluator() {
        return null;
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.CreationHelper
    public HSSFHyperlink createHyperlink(int i10) {
        return new HSSFHyperlink(i10);
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.CreationHelper
    public HSSFRichTextString createRichTextString(String str) {
        return new HSSFRichTextString(str);
    }
}
