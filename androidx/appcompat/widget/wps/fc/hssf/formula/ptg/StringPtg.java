package androidx.appcompat.widget.wps.fc.hssf.formula.ptg;

import androidx.appcompat.widget.wps.fc.util.LittleEndianInput;
import androidx.appcompat.widget.wps.fc.util.LittleEndianOutput;
import androidx.appcompat.widget.wps.fc.util.StringUtil;

/* JADX INFO: loaded from: classes.dex */
public final class StringPtg extends ScalarConstantPtg {
    private static final char FORMULA_DELIMITER = '\"';
    public static final byte sid = 23;
    private final boolean _is16bitUnicode;
    private final String field_3_string;

    public StringPtg(LittleEndianInput littleEndianInput) {
        int uByte = littleEndianInput.readUByte();
        boolean z10 = (littleEndianInput.readByte() & 1) != 0;
        this._is16bitUnicode = z10;
        this.field_3_string = z10 ? StringUtil.readUnicodeLE(littleEndianInput, uByte) : StringUtil.readCompressedUnicode(littleEndianInput, uByte);
    }

    public StringPtg(String str) {
        if (str.length() > 255) {
            throw new IllegalArgumentException("String literals in formulas can't be bigger than 255 characters ASCII");
        }
        this._is16bitUnicode = StringUtil.hasMultibyte(str);
        this.field_3_string = str;
    }

    @Override // androidx.appcompat.widget.wps.fc.hssf.formula.ptg.Ptg
    public int getSize() {
        return (this.field_3_string.length() * (this._is16bitUnicode ? 2 : 1)) + 3;
    }

    public String getValue() {
        return this.field_3_string;
    }

    @Override // androidx.appcompat.widget.wps.fc.hssf.formula.ptg.Ptg
    public String toFormulaString() {
        String str = this.field_3_string;
        int length = str.length();
        StringBuffer stringBuffer = new StringBuffer(length + 4);
        stringBuffer.append(FORMULA_DELIMITER);
        for (int i10 = 0; i10 < length; i10++) {
            char cCharAt = str.charAt(i10);
            if (cCharAt == '\"') {
                stringBuffer.append(FORMULA_DELIMITER);
            }
            stringBuffer.append(cCharAt);
        }
        stringBuffer.append(FORMULA_DELIMITER);
        return stringBuffer.toString();
    }

    @Override // androidx.appcompat.widget.wps.fc.hssf.formula.ptg.Ptg
    public void write(LittleEndianOutput littleEndianOutput) {
        littleEndianOutput.writeByte(getPtgClass() + 23);
        littleEndianOutput.writeByte(this.field_3_string.length());
        littleEndianOutput.writeByte(this._is16bitUnicode ? 1 : 0);
        if (this._is16bitUnicode) {
            StringUtil.putUnicodeLE(this.field_3_string, littleEndianOutput);
        } else {
            StringUtil.putCompressedUnicode(this.field_3_string, littleEndianOutput);
        }
    }
}
