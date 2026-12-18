package androidx.appcompat.widget.wps.fc.hssf.formula.ptg;

import alldocumentreader.office.viewer.filereader.utils.d;
import androidx.appcompat.widget.wps.fc.util.LittleEndianInput;
import androidx.appcompat.widget.wps.fc.util.LittleEndianOutput;

/* JADX INFO: loaded from: classes.dex */
public final class IntPtg extends ScalarConstantPtg {
    private static final int MAX_VALUE = 65535;
    private static final int MIN_VALUE = 0;
    public static final int SIZE = 3;
    public static final byte sid = 30;
    private final int field_1_value;

    public IntPtg(int i10) {
        if (!isInRange(i10)) {
            throw new IllegalArgumentException(d.b("value is out of range: ", i10));
        }
        this.field_1_value = i10;
    }

    public IntPtg(LittleEndianInput littleEndianInput) {
        this(littleEndianInput.readUShort());
    }

    public static boolean isInRange(int i10) {
        return i10 >= 0 && i10 <= 65535;
    }

    @Override // androidx.appcompat.widget.wps.fc.hssf.formula.ptg.Ptg
    public int getSize() {
        return 3;
    }

    public int getValue() {
        return this.field_1_value;
    }

    @Override // androidx.appcompat.widget.wps.fc.hssf.formula.ptg.Ptg
    public String toFormulaString() {
        return String.valueOf(getValue());
    }

    @Override // androidx.appcompat.widget.wps.fc.hssf.formula.ptg.Ptg
    public void write(LittleEndianOutput littleEndianOutput) {
        littleEndianOutput.writeByte(getPtgClass() + 30);
        littleEndianOutput.writeShort(getValue());
    }
}
