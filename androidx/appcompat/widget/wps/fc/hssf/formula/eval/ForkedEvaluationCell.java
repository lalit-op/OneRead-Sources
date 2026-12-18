package androidx.appcompat.widget.wps.fc.hssf.formula.eval;

import a.j;
import androidx.appcompat.widget.wps.fc.hssf.formula.EvaluationCell;
import androidx.appcompat.widget.wps.fc.hssf.formula.EvaluationSheet;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ICell;

/* JADX INFO: loaded from: classes.dex */
final class ForkedEvaluationCell implements EvaluationCell {
    private boolean _booleanValue;
    private int _cellType;
    private int _errorValue;
    private final EvaluationCell _masterCell;
    private double _numberValue;
    private final EvaluationSheet _sheet;
    private String _stringValue;

    public ForkedEvaluationCell(ForkedEvaluationSheet forkedEvaluationSheet, EvaluationCell evaluationCell) {
        this._sheet = forkedEvaluationSheet;
        this._masterCell = evaluationCell;
        setValue(BlankEval.instance);
    }

    private void checkCellType(int i10) {
        if (this._cellType != i10) {
            throw new RuntimeException(j.j(new StringBuilder("Wrong data type ("), this._cellType, ")"));
        }
    }

    public void copyValue(ICell iCell) {
        int i10 = this._cellType;
        if (i10 == 0) {
            iCell.setCellValue(this._numberValue);
            return;
        }
        if (i10 == 1) {
            iCell.setCellValue(this._stringValue);
            return;
        }
        if (i10 == 3) {
            iCell.setCellType(3);
        } else if (i10 == 4) {
            iCell.setCellValue(this._booleanValue);
        } else {
            if (i10 != 5) {
                throw new IllegalStateException(j.j(new StringBuilder("Unexpected data type ("), this._cellType, ")"));
            }
            iCell.setCellErrorValue((byte) this._errorValue);
        }
    }

    @Override // androidx.appcompat.widget.wps.fc.hssf.formula.EvaluationCell
    public boolean getBooleanCellValue() {
        checkCellType(4);
        return this._booleanValue;
    }

    @Override // androidx.appcompat.widget.wps.fc.hssf.formula.EvaluationCell
    public int getCellType() {
        return this._cellType;
    }

    @Override // androidx.appcompat.widget.wps.fc.hssf.formula.EvaluationCell
    public int getColumnIndex() {
        return this._masterCell.getColumnIndex();
    }

    @Override // androidx.appcompat.widget.wps.fc.hssf.formula.EvaluationCell
    public int getErrorCellValue() {
        checkCellType(5);
        return this._errorValue;
    }

    @Override // androidx.appcompat.widget.wps.fc.hssf.formula.EvaluationCell
    public Object getIdentityKey() {
        return this._masterCell.getIdentityKey();
    }

    @Override // androidx.appcompat.widget.wps.fc.hssf.formula.EvaluationCell
    public double getNumericCellValue() {
        checkCellType(0);
        return this._numberValue;
    }

    @Override // androidx.appcompat.widget.wps.fc.hssf.formula.EvaluationCell
    public int getRowIndex() {
        return this._masterCell.getRowIndex();
    }

    @Override // androidx.appcompat.widget.wps.fc.hssf.formula.EvaluationCell
    public EvaluationSheet getSheet() {
        return this._sheet;
    }

    @Override // androidx.appcompat.widget.wps.fc.hssf.formula.EvaluationCell
    public String getStringCellValue() {
        checkCellType(1);
        return this._stringValue;
    }

    public void setValue(ValueEval valueEval) {
        Class<?> cls = valueEval.getClass();
        if (cls == NumberEval.class) {
            this._cellType = 0;
            this._numberValue = ((NumberEval) valueEval).getNumberValue();
            return;
        }
        if (cls == StringEval.class) {
            this._cellType = 1;
            this._stringValue = ((StringEval) valueEval).getStringValue();
            return;
        }
        if (cls == BoolEval.class) {
            this._cellType = 4;
            this._booleanValue = ((BoolEval) valueEval).getBooleanValue();
        } else if (cls == ErrorEval.class) {
            this._cellType = 5;
            this._errorValue = ((ErrorEval) valueEval).getErrorCode();
        } else {
            if (cls == BlankEval.class) {
                this._cellType = 3;
                return;
            }
            throw new IllegalArgumentException("Unexpected value class (" + cls.getName() + ")");
        }
    }
}
