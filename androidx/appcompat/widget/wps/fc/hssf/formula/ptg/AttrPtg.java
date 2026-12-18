package androidx.appcompat.widget.wps.fc.hssf.formula.ptg;

import androidx.appcompat.widget.wps.fc.hpsf.Variant;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.FunctionEval;
import androidx.appcompat.widget.wps.fc.util.BitField;
import androidx.appcompat.widget.wps.fc.util.BitFieldFactory;
import androidx.appcompat.widget.wps.fc.util.LittleEndianInput;
import androidx.appcompat.widget.wps.fc.util.LittleEndianOutput;

/* JADX INFO: loaded from: classes.dex */
public final class AttrPtg extends ControlPtg {
    private static final int SIZE = 4;
    public static final byte sid = 25;
    private final int _chooseFuncOffset;
    private final short _data;
    private final int[] _jumpTable;
    private final byte _options;
    private static final BitField semiVolatile = BitFieldFactory.getInstance(1);
    private static final BitField optiIf = BitFieldFactory.getInstance(2);
    private static final BitField optiChoose = BitFieldFactory.getInstance(4);
    private static final BitField optiSkip = BitFieldFactory.getInstance(8);
    private static final BitField optiSum = BitFieldFactory.getInstance(16);
    private static final BitField baxcel = BitFieldFactory.getInstance(32);
    private static final BitField space = BitFieldFactory.getInstance(64);
    public static final AttrPtg SUM = new AttrPtg(16, 0, null, -1);

    public static final class SpaceType {
        public static final int CR_BEFORE = 1;
        public static final int CR_BEFORE_CLOSE_PAREN = 5;
        public static final int CR_BEFORE_OPEN_PAREN = 3;
        public static final int SPACE_AFTER_EQUALITY = 6;
        public static final int SPACE_BEFORE = 0;
        public static final int SPACE_BEFORE_CLOSE_PAREN = 4;
        public static final int SPACE_BEFORE_OPEN_PAREN = 2;

        private SpaceType() {
        }
    }

    private AttrPtg(int i10, int i11, int[] iArr, int i12) {
        this._options = (byte) i10;
        this._data = (short) i11;
        this._jumpTable = iArr;
        this._chooseFuncOffset = i12;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AttrPtg(LittleEndianInput littleEndianInput) {
        int uShort;
        this._options = littleEndianInput.readByte();
        int i10 = littleEndianInput.readShort();
        this._data = i10;
        if (isOptimizedChoose()) {
            int[] iArr = new int[i10];
            for (int i11 = 0; i11 < i10; i11++) {
                iArr[i11] = littleEndianInput.readUShort();
            }
            this._jumpTable = iArr;
            uShort = littleEndianInput.readUShort();
        } else {
            this._jumpTable = null;
            uShort = -1;
        }
        this._chooseFuncOffset = uShort;
    }

    public static AttrPtg createIf(int i10) {
        return new AttrPtg(optiIf.set(0), i10, null, -1);
    }

    public static AttrPtg createSkip(int i10) {
        return new AttrPtg(optiSkip.set(0), i10, null, -1);
    }

    public static AttrPtg createSpace(int i10, int i11) {
        return new AttrPtg(space.set(0), (i10 & FunctionEval.FunctionID.EXTERNAL_FUNC) | ((i11 << 8) & Variant.VT_ILLEGAL), null, -1);
    }

    public static AttrPtg getSumSingle() {
        return new AttrPtg(optiSum.set(0), 0, null, -1);
    }

    private boolean isBaxcel() {
        return baxcel.isSet(this._options);
    }

    public int getChooseFuncOffset() {
        if (this._jumpTable != null) {
            return this._chooseFuncOffset;
        }
        throw new IllegalStateException("Not tAttrChoose");
    }

    public short getData() {
        return this._data;
    }

    public int[] getJumpTable() {
        return (int[]) this._jumpTable.clone();
    }

    public int getNumberOfOperands() {
        return 1;
    }

    @Override // androidx.appcompat.widget.wps.fc.hssf.formula.ptg.Ptg
    public int getSize() {
        int[] iArr = this._jumpTable;
        if (iArr != null) {
            return ((iArr.length + 1) * 2) + 4;
        }
        return 4;
    }

    public int getType() {
        return -1;
    }

    public boolean isOptimizedChoose() {
        return optiChoose.isSet(this._options);
    }

    public boolean isOptimizedIf() {
        return optiIf.isSet(this._options);
    }

    public boolean isSemiVolatile() {
        return semiVolatile.isSet(this._options);
    }

    public boolean isSkip() {
        return optiSkip.isSet(this._options);
    }

    public boolean isSpace() {
        return space.isSet(this._options);
    }

    public boolean isSum() {
        return optiSum.isSet(this._options);
    }

    @Override // androidx.appcompat.widget.wps.fc.hssf.formula.ptg.Ptg
    public String toFormulaString() {
        if (semiVolatile.isSet(this._options)) {
            return "ATTR(semiVolatile)";
        }
        if (optiIf.isSet(this._options)) {
            return "IF";
        }
        if (optiChoose.isSet(this._options)) {
            return "CHOOSE";
        }
        if (optiSkip.isSet(this._options)) {
            return "";
        }
        if (optiSum.isSet(this._options)) {
            return "SUM";
        }
        if (baxcel.isSet(this._options)) {
            return "ATTR(baxcel)";
        }
        return space.isSet(this._options) ? "" : "UNKNOWN ATTRIBUTE";
    }

    public String toFormulaString(String[] strArr) {
        StringBuilder sb2;
        String str;
        if (space.isSet(this._options)) {
            return strArr[0];
        }
        if (!optiIf.isSet(this._options)) {
            if (optiSkip.isSet(this._options)) {
                sb2 = new StringBuilder();
                sb2.append(toFormulaString());
                sb2.append(strArr[0]);
            } else {
                sb2 = new StringBuilder();
                sb2.append(toFormulaString());
                sb2.append("(");
                str = strArr[0];
            }
            return sb2.toString();
        }
        sb2 = new StringBuilder();
        sb2.append(toFormulaString());
        sb2.append("(");
        str = strArr[0];
        sb2.append(str);
        sb2.append(")");
        return sb2.toString();
    }

    @Override // androidx.appcompat.widget.wps.fc.hssf.formula.ptg.Ptg
    public String toString() {
        String str;
        String str2;
        StringBuffer stringBuffer = new StringBuffer(64);
        stringBuffer.append(AttrPtg.class.getName());
        stringBuffer.append(" [");
        if (isSemiVolatile()) {
            stringBuffer.append("volatile ");
        }
        if (isSpace()) {
            stringBuffer.append("space count=");
            stringBuffer.append((this._data >> 8) & FunctionEval.FunctionID.EXTERNAL_FUNC);
            stringBuffer.append(" type=");
            stringBuffer.append(this._data & 255);
            stringBuffer.append(" ");
        }
        if (isOptimizedIf()) {
            str2 = "if dist=";
        } else {
            if (!isOptimizedChoose()) {
                if (isSkip()) {
                    str2 = "skip dist=";
                } else {
                    if (!isSum()) {
                        str = isBaxcel() ? "assign " : "sum ";
                    }
                    stringBuffer.append(str);
                }
                stringBuffer.append("]");
                return stringBuffer.toString();
            }
            str2 = "choose nCases=";
        }
        stringBuffer.append(str2);
        stringBuffer.append((int) this._data);
        stringBuffer.append("]");
        return stringBuffer.toString();
    }

    @Override // androidx.appcompat.widget.wps.fc.hssf.formula.ptg.Ptg
    public void write(LittleEndianOutput littleEndianOutput) {
        littleEndianOutput.writeByte(getPtgClass() + 25);
        littleEndianOutput.writeByte(this._options);
        littleEndianOutput.writeShort(this._data);
        int[] iArr = this._jumpTable;
        if (iArr != null) {
            for (int i10 : iArr) {
                littleEndianOutput.writeShort(i10);
            }
            littleEndianOutput.writeShort(this._chooseFuncOffset);
        }
    }
}
