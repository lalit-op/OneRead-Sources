package androidx.appcompat.widget.wps.fc.ss.usermodel;

import a.j;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.ErrorEval;

/* JADX INFO: loaded from: classes.dex */
public final class CellValue {
    private final boolean _booleanValue;
    private final int _cellType;
    private final int _errorCode;
    private final double _numberValue;
    private final String _textValue;
    public static final CellValue TRUE = new CellValue(4, 0.0d, true, null, 0);
    public static final CellValue FALSE = new CellValue(4, 0.0d, false, null, 0);

    public CellValue(double d) {
        this(0, d, false, null, 0);
    }

    private CellValue(int i10, double d, boolean z10, String str, int i11) {
        this._cellType = i10;
        this._numberValue = d;
        this._booleanValue = z10;
        this._textValue = str;
        this._errorCode = i11;
    }

    public CellValue(String str) {
        this(1, 0.0d, false, str, 0);
    }

    public static CellValue getError(int i10) {
        return new CellValue(5, 0.0d, false, null, i10);
    }

    public static CellValue valueOf(boolean z10) {
        return z10 ? TRUE : FALSE;
    }

    public String formatAsString() {
        int i10 = this._cellType;
        if (i10 == 0) {
            return String.valueOf(this._numberValue);
        }
        if (i10 != 1) {
            if (i10 != 4) {
                return i10 != 5 ? j.j(new StringBuilder("<error unexpected cell type "), this._cellType, ">") : ErrorEval.getText(this._errorCode);
            }
            return this._booleanValue ? "TRUE" : "FALSE";
        }
        return "\"" + this._textValue + '\"';
    }

    public boolean getBooleanValue() {
        return this._booleanValue;
    }

    public int getCellType() {
        return this._cellType;
    }

    public byte getErrorValue() {
        return (byte) this._errorCode;
    }

    public double getNumberValue() {
        return this._numberValue;
    }

    public String getStringValue() {
        return this._textValue;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer(64);
        stringBuffer.append(CellValue.class.getName());
        stringBuffer.append(" [");
        stringBuffer.append(formatAsString());
        stringBuffer.append("]");
        return stringBuffer.toString();
    }
}
