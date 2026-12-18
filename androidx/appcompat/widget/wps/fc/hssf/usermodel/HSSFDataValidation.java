package androidx.appcompat.widget.wps.fc.hssf.usermodel;

import androidx.appcompat.widget.wps.fc.hssf.record.DVRecord;
import androidx.appcompat.widget.wps.fc.ss.usermodel.DataValidation;
import androidx.appcompat.widget.wps.fc.ss.usermodel.DataValidationConstraint;
import androidx.appcompat.widget.wps.fc.ss.util.CellRangeAddressList;

/* JADX INFO: loaded from: classes.dex */
public final class HSSFDataValidation implements DataValidation {
    private DVConstraint _constraint;
    private String _error_text;
    private String _error_title;
    private String _prompt_text;
    private String _prompt_title;
    private CellRangeAddressList _regions;
    private int _errorStyle = 0;
    private boolean _emptyCellAllowed = true;
    private boolean _suppress_dropdown_arrow = false;
    private boolean _showPromptBox = true;
    private boolean _showErrorBox = true;

    public HSSFDataValidation(CellRangeAddressList cellRangeAddressList, DataValidationConstraint dataValidationConstraint) {
        this._regions = cellRangeAddressList;
        this._constraint = (DVConstraint) dataValidationConstraint;
    }

    public DVRecord createDVRecord(HSSFSheet hSSFSheet) {
        DVConstraint.FormulaPair formulaPairCreateFormulas = this._constraint.createFormulas(hSSFSheet);
        return new DVRecord(this._constraint.getValidationType(), this._constraint.getOperator(), this._errorStyle, this._emptyCellAllowed, getSuppressDropDownArrow(), this._constraint.getValidationType() == 3 && this._constraint.getExplicitListValues() != null, this._showPromptBox, this._prompt_title, this._prompt_text, this._showErrorBox, this._error_title, this._error_text, formulaPairCreateFormulas.getFormula1(), formulaPairCreateFormulas.getFormula2(), this._regions);
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.DataValidation
    public void createErrorBox(String str, String str2) {
        this._error_title = str;
        this._error_text = str2;
        setShowErrorBox(true);
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.DataValidation
    public void createPromptBox(String str, String str2) {
        this._prompt_title = str;
        this._prompt_text = str2;
        setShowPromptBox(true);
    }

    public DVConstraint getConstraint() {
        return this._constraint;
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.DataValidation
    public boolean getEmptyCellAllowed() {
        return this._emptyCellAllowed;
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.DataValidation
    public String getErrorBoxText() {
        return this._error_text;
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.DataValidation
    public String getErrorBoxTitle() {
        return this._error_title;
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.DataValidation
    public int getErrorStyle() {
        return this._errorStyle;
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.DataValidation
    public String getPromptBoxText() {
        return this._prompt_text;
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.DataValidation
    public String getPromptBoxTitle() {
        return this._prompt_title;
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.DataValidation
    public CellRangeAddressList getRegions() {
        return this._regions;
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.DataValidation
    public boolean getShowErrorBox() {
        return this._showErrorBox;
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.DataValidation
    public boolean getShowPromptBox() {
        return this._showPromptBox;
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.DataValidation
    public boolean getSuppressDropDownArrow() {
        if (this._constraint.getValidationType() == 3) {
            return this._suppress_dropdown_arrow;
        }
        return false;
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.DataValidation
    public DataValidationConstraint getValidationConstraint() {
        return this._constraint;
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.DataValidation
    public void setEmptyCellAllowed(boolean z10) {
        this._emptyCellAllowed = z10;
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.DataValidation
    public void setErrorStyle(int i10) {
        this._errorStyle = i10;
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.DataValidation
    public void setShowErrorBox(boolean z10) {
        this._showErrorBox = z10;
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.DataValidation
    public void setShowPromptBox(boolean z10) {
        this._showPromptBox = z10;
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.DataValidation
    public void setSuppressDropDownArrow(boolean z10) {
        this._suppress_dropdown_arrow = z10;
    }
}
