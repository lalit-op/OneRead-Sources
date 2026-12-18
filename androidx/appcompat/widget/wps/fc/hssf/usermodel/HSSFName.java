package androidx.appcompat.widget.wps.fc.hssf.usermodel;

import a.j;
import alldocumentreader.office.viewer.filereader.utils.d;
import androidx.appcompat.widget.wps.fc.codec.a;
import androidx.appcompat.widget.wps.fc.hssf.formula.ptg.Ptg;
import androidx.appcompat.widget.wps.fc.hssf.model.InternalWorkbook;
import androidx.appcompat.widget.wps.fc.hssf.record.NameCommentRecord;
import androidx.appcompat.widget.wps.fc.hssf.record.NameRecord;
import androidx.appcompat.widget.wps.fc.ss.usermodel.Name;
import m2.e;

/* JADX INFO: loaded from: classes.dex */
public final class HSSFName implements Name {
    private e _book;
    private NameCommentRecord _commentRec;
    private NameRecord _definedNameRec;

    public HSSFName(e eVar, NameRecord nameRecord) {
        this(eVar, nameRecord, null);
    }

    public HSSFName(e eVar, NameRecord nameRecord, NameCommentRecord nameCommentRecord) {
        this._book = eVar;
        this._definedNameRec = nameRecord;
        this._commentRec = nameCommentRecord;
    }

    private static void validateName(String str) {
        if (str.length() == 0) {
            throw new IllegalArgumentException("Name cannot be blank");
        }
        char cCharAt = str.charAt(0);
        if ((cCharAt != '_' && !Character.isLetter(cCharAt)) || str.indexOf(32) != -1) {
            throw new IllegalArgumentException(a.i("Invalid name: '", str, "'; Names must begin with a letter or underscore and not contain spaces"));
        }
    }

    public void dispose() {
        this._book = null;
        this._definedNameRec = null;
        this._commentRec = null;
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.Name
    public String getComment() {
        NameCommentRecord nameCommentRecord = this._commentRec;
        return (nameCommentRecord == null || nameCommentRecord.getCommentText() == null || this._commentRec.getCommentText().length() <= 0) ? this._definedNameRec.getDescriptionText() : this._commentRec.getCommentText();
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.Name
    public String getNameName() {
        return this._definedNameRec.getNameText();
    }

    public String getReference() {
        return getRefersToFormula();
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.Name
    public String getRefersToFormula() {
        return null;
    }

    public Ptg[] getRefersToFormulaDefinition() {
        if (this._definedNameRec.isFunctionName()) {
            throw new IllegalStateException("Only applicable to named ranges");
        }
        return this._definedNameRec.getNameDefinition();
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.Name
    public int getSheetIndex() {
        return this._definedNameRec.getSheetNumber() - 1;
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.Name
    public String getSheetName() {
        return this._book.f14277n.findSheetNameFromExternSheet(this._definedNameRec.getExternSheetNumber());
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.Name
    public boolean isDeleted() {
        return Ptg.doesFormulaReferToDeletedCell(this._definedNameRec.getNameDefinition());
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.Name
    public boolean isFunctionName() {
        return this._definedNameRec.isFunctionName();
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.Name
    public void setComment(String str) {
        this._definedNameRec.setDescriptionText(str);
        NameCommentRecord nameCommentRecord = this._commentRec;
        if (nameCommentRecord != null) {
            nameCommentRecord.setCommentText(str);
        }
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.Name
    public void setFunction(boolean z10) {
        this._definedNameRec.setFunction(z10);
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.Name
    public void setNameName(String str) {
        validateName(str);
        InternalWorkbook internalWorkbook = this._book.f14277n;
        this._definedNameRec.setNameText(str);
        int sheetNumber = this._definedNameRec.getSheetNumber();
        for (int numNames = internalWorkbook.getNumNames() - 1; numNames >= 0; numNames--) {
            NameRecord nameRecord = internalWorkbook.getNameRecord(numNames);
            if (nameRecord != this._definedNameRec && nameRecord.getNameText().equalsIgnoreCase(str) && sheetNumber == nameRecord.getSheetNumber()) {
                StringBuilder sb2 = new StringBuilder("The ");
                sb2.append(sheetNumber == 0 ? "workbook" : "sheet");
                sb2.append(" already contains this name: ");
                sb2.append(str);
                String string = sb2.toString();
                this._definedNameRec.setNameText(str + "(2)");
                throw new IllegalArgumentException(string);
            }
        }
        NameCommentRecord nameCommentRecord = this._commentRec;
        if (nameCommentRecord != null) {
            nameCommentRecord.getNameText();
            this._commentRec.setNameText(str);
            this._book.f14277n.updateNameCommentRecordCache(this._commentRec);
        }
    }

    public void setReference(String str) {
        setRefersToFormula(str);
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.Name
    public void setRefersToFormula(String str) {
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.Name
    public void setSheetIndex(int i10) {
        int numberOfSheets = this._book.getNumberOfSheets() - 1;
        if (i10 >= -1 && i10 <= numberOfSheets) {
            this._definedNameRec.setSheetNumber(i10 + 1);
        } else {
            StringBuilder sbI = a.a.i("Sheet index (", i10, ") is out of range");
            sbI.append(numberOfSheets == -1 ? "" : j.h(" (0..", numberOfSheets, ")"));
            throw new IllegalArgumentException(sbI.toString());
        }
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer(64);
        d.h(HSSFName.class, stringBuffer, " [");
        stringBuffer.append(this._definedNameRec.getNameText());
        stringBuffer.append("]");
        return stringBuffer.toString();
    }
}
