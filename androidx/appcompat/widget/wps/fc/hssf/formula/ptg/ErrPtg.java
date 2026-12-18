package androidx.appcompat.widget.wps.fc.hssf.formula.ptg;

import a.j;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ErrorConstants;
import androidx.appcompat.widget.wps.fc.util.LittleEndianInput;
import androidx.appcompat.widget.wps.fc.util.LittleEndianOutput;

/* JADX INFO: loaded from: classes.dex */
public final class ErrPtg extends ScalarConstantPtg {
    private static final ErrorConstants EC = null;
    private static final int SIZE = 2;
    public static final short sid = 28;
    private final int field_1_error_code;
    public static final ErrPtg NULL_INTERSECTION = new ErrPtg(0);
    public static final ErrPtg DIV_ZERO = new ErrPtg(7);
    public static final ErrPtg VALUE_INVALID = new ErrPtg(15);
    public static final ErrPtg REF_INVALID = new ErrPtg(23);
    public static final ErrPtg NAME_INVALID = new ErrPtg(29);
    public static final ErrPtg NUM_ERROR = new ErrPtg(36);
    public static final ErrPtg N_A = new ErrPtg(42);

    private ErrPtg(int i10) {
        if (!ErrorConstants.isValidCode(i10)) {
            throw new IllegalArgumentException(j.h("Invalid error code (", i10, ")"));
        }
        this.field_1_error_code = i10;
    }

    public static ErrPtg read(LittleEndianInput littleEndianInput) {
        return valueOf(littleEndianInput.readByte());
    }

    public static ErrPtg valueOf(int i10) {
        if (i10 == 0) {
            return NULL_INTERSECTION;
        }
        if (i10 == 7) {
            return DIV_ZERO;
        }
        if (i10 == 15) {
            return VALUE_INVALID;
        }
        if (i10 == 23) {
            return REF_INVALID;
        }
        if (i10 == 29) {
            return NAME_INVALID;
        }
        if (i10 == 36) {
            return NUM_ERROR;
        }
        if (i10 == 42) {
            return N_A;
        }
        throw new RuntimeException(j.h("Unexpected error code (", i10, ")"));
    }

    public int getErrorCode() {
        return this.field_1_error_code;
    }

    @Override // androidx.appcompat.widget.wps.fc.hssf.formula.ptg.Ptg
    public int getSize() {
        return 2;
    }

    @Override // androidx.appcompat.widget.wps.fc.hssf.formula.ptg.Ptg
    public String toFormulaString() {
        return ErrorConstants.getText(this.field_1_error_code);
    }

    @Override // androidx.appcompat.widget.wps.fc.hssf.formula.ptg.Ptg
    public void write(LittleEndianOutput littleEndianOutput) {
        littleEndianOutput.writeByte(getPtgClass() + Field.NUMCHARS);
        littleEndianOutput.writeByte(this.field_1_error_code);
    }
}
