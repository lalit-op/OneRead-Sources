package androidx.appcompat.widget.wps.fc.hssf.record.aggregates;

import androidx.appcompat.widget.wps.fc.hssf.formula.Formula;
import androidx.appcompat.widget.wps.fc.hssf.formula.ptg.ExpPtg;
import androidx.appcompat.widget.wps.fc.hssf.formula.ptg.Ptg;
import androidx.appcompat.widget.wps.fc.hssf.record.ArrayRecord;
import androidx.appcompat.widget.wps.fc.hssf.record.CellValueRecordInterface;
import androidx.appcompat.widget.wps.fc.hssf.record.FormulaRecord;
import androidx.appcompat.widget.wps.fc.hssf.record.RecordFormatException;
import androidx.appcompat.widget.wps.fc.hssf.record.SharedFormulaRecord;
import androidx.appcompat.widget.wps.fc.hssf.record.SharedValueRecordBase;
import androidx.appcompat.widget.wps.fc.hssf.record.StringRecord;
import androidx.appcompat.widget.wps.fc.hssf.util.CellRangeAddress8Bit;
import androidx.appcompat.widget.wps.fc.ss.util.CellReference;
import androidx.appcompat.widget.wps.fc.ss.util.HSSFCellRangeAddress;

/* JADX INFO: loaded from: classes.dex */
public final class FormulaRecordAggregate extends RecordAggregate implements CellValueRecordInterface {
    private final FormulaRecord _formulaRecord;
    private SharedFormulaRecord _sharedFormulaRecord;
    private SharedValueManager _sharedValueManager;
    private StringRecord _stringRecord;

    public FormulaRecordAggregate(FormulaRecord formulaRecord, StringRecord stringRecord, SharedValueManager sharedValueManager) {
        if (sharedValueManager == null) {
            throw new IllegalArgumentException("sfm must not be null");
        }
        if (!formulaRecord.hasCachedResultString()) {
            stringRecord = null;
        } else if (stringRecord == null) {
            throw new RecordFormatException("Formula record flag is set but String record was not found");
        }
        this._stringRecord = stringRecord;
        this._formulaRecord = formulaRecord;
        this._sharedValueManager = sharedValueManager;
        if (formulaRecord.isSharedFormula()) {
            CellReference expReference = formulaRecord.getFormula().getExpReference();
            if (expReference == null) {
                handleMissingSharedFormulaRecord(formulaRecord);
            } else {
                this._sharedFormulaRecord = sharedValueManager.linkSharedFormulaRecord(expReference, this);
            }
        }
    }

    private static void handleMissingSharedFormulaRecord(FormulaRecord formulaRecord) {
        if (formulaRecord.getParsedExpression()[0] instanceof ExpPtg) {
            throw new RecordFormatException("SharedFormulaRecord not found for FormulaRecord with (isSharedFormula=true)");
        }
        formulaRecord.setSharedFormula(false);
    }

    public HSSFCellRangeAddress getArrayFormulaRange() {
        if (this._sharedFormulaRecord != null) {
            throw new IllegalStateException("not an array formula cell.");
        }
        CellReference expReference = this._formulaRecord.getFormula().getExpReference();
        if (expReference == null) {
            throw new IllegalStateException("not an array formula cell.");
        }
        ArrayRecord arrayRecord = this._sharedValueManager.getArrayRecord(expReference.getRow(), expReference.getCol());
        if (arrayRecord != null) {
            CellRangeAddress8Bit range = arrayRecord.getRange();
            return new HSSFCellRangeAddress(range.getFirstRow(), range.getLastRow(), range.getFirstColumn(), range.getLastColumn());
        }
        throw new IllegalStateException("ArrayRecord was not found for the locator " + expReference.formatAsString());
    }

    @Override // androidx.appcompat.widget.wps.fc.hssf.record.CellValueRecordInterface
    public short getColumn() {
        return this._formulaRecord.getColumn();
    }

    public FormulaRecord getFormulaRecord() {
        return this._formulaRecord;
    }

    public Ptg[] getFormulaTokens() {
        SharedFormulaRecord sharedFormulaRecord = this._sharedFormulaRecord;
        if (sharedFormulaRecord != null) {
            return sharedFormulaRecord.getFormulaTokens(this._formulaRecord);
        }
        CellReference expReference = this._formulaRecord.getFormula().getExpReference();
        return expReference != null ? this._sharedValueManager.getArrayRecord(expReference.getRow(), expReference.getCol()).getFormulaTokens() : this._formulaRecord.getParsedExpression();
    }

    @Override // androidx.appcompat.widget.wps.fc.hssf.record.CellValueRecordInterface
    public int getRow() {
        return this._formulaRecord.getRow();
    }

    public StringRecord getStringRecord() {
        return this._stringRecord;
    }

    public String getStringValue() {
        StringRecord stringRecord = this._stringRecord;
        if (stringRecord == null) {
            return null;
        }
        return stringRecord.getString();
    }

    @Override // androidx.appcompat.widget.wps.fc.hssf.record.CellValueRecordInterface
    public short getXFIndex() {
        return this._formulaRecord.getXFIndex();
    }

    public boolean isPartOfArrayFormula() {
        if (this._sharedFormulaRecord != null) {
            return false;
        }
        CellReference expReference = this._formulaRecord.getFormula().getExpReference();
        return (expReference == null ? null : this._sharedValueManager.getArrayRecord(expReference.getRow(), expReference.getCol())) != null;
    }

    public void notifyFormulaChanging() {
        SharedFormulaRecord sharedFormulaRecord = this._sharedFormulaRecord;
        if (sharedFormulaRecord != null) {
            this._sharedValueManager.unlink(sharedFormulaRecord);
        }
    }

    public HSSFCellRangeAddress removeArrayFormula(int i10, int i11) {
        CellRangeAddress8Bit cellRangeAddress8BitRemoveArrayFormula = this._sharedValueManager.removeArrayFormula(i10, i11);
        this._formulaRecord.setParsedExpression(null);
        return new HSSFCellRangeAddress(cellRangeAddress8BitRemoveArrayFormula.getFirstRow(), cellRangeAddress8BitRemoveArrayFormula.getLastRow(), cellRangeAddress8BitRemoveArrayFormula.getFirstColumn(), cellRangeAddress8BitRemoveArrayFormula.getLastColumn());
    }

    public void setArrayFormula(HSSFCellRangeAddress hSSFCellRangeAddress, Ptg[] ptgArr) {
        this._sharedValueManager.addArrayRecord(new ArrayRecord(Formula.create(ptgArr), new CellRangeAddress8Bit(hSSFCellRangeAddress.getFirstRow(), hSSFCellRangeAddress.getLastRow(), hSSFCellRangeAddress.getFirstColumn(), hSSFCellRangeAddress.getLastColumn())));
    }

    public void setCachedBooleanResult(boolean z10) {
        this._stringRecord = null;
        this._formulaRecord.setCachedResultBoolean(z10);
    }

    public void setCachedDoubleResult(double d) {
        this._stringRecord = null;
        this._formulaRecord.setValue(d);
    }

    public void setCachedErrorResult(int i10) {
        this._stringRecord = null;
        this._formulaRecord.setCachedResultErrorCode(i10);
    }

    public void setCachedStringResult(String str) {
        if (this._stringRecord == null) {
            this._stringRecord = new StringRecord();
        }
        this._stringRecord.setString(str);
        if (str.length() < 1) {
            this._formulaRecord.setCachedResultTypeEmptyString();
        } else {
            this._formulaRecord.setCachedResultTypeString();
        }
    }

    @Override // androidx.appcompat.widget.wps.fc.hssf.record.CellValueRecordInterface
    public void setColumn(short s10) {
        this._formulaRecord.setColumn(s10);
    }

    public void setParsedExpression(Ptg[] ptgArr) {
        notifyFormulaChanging();
        this._formulaRecord.setParsedExpression(ptgArr);
    }

    @Override // androidx.appcompat.widget.wps.fc.hssf.record.CellValueRecordInterface
    public void setRow(int i10) {
        this._formulaRecord.setRow(i10);
    }

    @Override // androidx.appcompat.widget.wps.fc.hssf.record.CellValueRecordInterface
    public void setXFIndex(short s10) {
        this._formulaRecord.setXFIndex(s10);
    }

    public String toString() {
        return this._formulaRecord.toString();
    }

    public void unlinkSharedFormula() {
        SharedFormulaRecord sharedFormulaRecord = this._sharedFormulaRecord;
        if (sharedFormulaRecord == null) {
            throw new IllegalStateException("Formula not linked to shared formula");
        }
        this._formulaRecord.setParsedExpression(sharedFormulaRecord.getFormulaTokens(this._formulaRecord));
        this._formulaRecord.setSharedFormula(false);
        this._sharedFormulaRecord = null;
    }

    @Override // androidx.appcompat.widget.wps.fc.hssf.record.aggregates.RecordAggregate
    public void visitContainedRecords(RecordAggregate.RecordVisitor recordVisitor) {
        StringRecord stringRecord;
        recordVisitor.visitRecord(this._formulaRecord);
        SharedValueRecordBase recordForFirstCell = this._sharedValueManager.getRecordForFirstCell(this);
        if (recordForFirstCell != null) {
            recordVisitor.visitRecord(recordForFirstCell);
        }
        if (!this._formulaRecord.hasCachedResultString() || (stringRecord = this._stringRecord) == null) {
            return;
        }
        recordVisitor.visitRecord(stringRecord);
    }
}
