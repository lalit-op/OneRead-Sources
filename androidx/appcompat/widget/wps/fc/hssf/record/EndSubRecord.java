package androidx.appcompat.widget.wps.fc.hssf.record;

import a.j;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.FunctionEval;
import androidx.appcompat.widget.wps.fc.util.LittleEndianInput;
import androidx.appcompat.widget.wps.fc.util.LittleEndianOutput;

/* JADX INFO: loaded from: classes.dex */
public final class EndSubRecord extends SubRecord {
    private static final int ENCODED_SIZE = 0;
    public static final short sid = 0;

    public EndSubRecord() {
    }

    public EndSubRecord(LittleEndianInput littleEndianInput, int i10) {
        if ((i10 & FunctionEval.FunctionID.EXTERNAL_FUNC) != 0) {
            throw new RecordFormatException(j.h("Unexpected size (", i10, ")"));
        }
    }

    @Override // androidx.appcompat.widget.wps.fc.hssf.record.SubRecord
    public Object clone() {
        return new EndSubRecord();
    }

    @Override // androidx.appcompat.widget.wps.fc.hssf.record.SubRecord
    public int getDataSize() {
        return 0;
    }

    public short getSid() {
        return (short) 0;
    }

    @Override // androidx.appcompat.widget.wps.fc.hssf.record.SubRecord
    public boolean isTerminating() {
        return true;
    }

    @Override // androidx.appcompat.widget.wps.fc.hssf.record.SubRecord
    public void serialize(LittleEndianOutput littleEndianOutput) {
        littleEndianOutput.writeShort(0);
        littleEndianOutput.writeShort(0);
    }

    public String toString() {
        return "[ftEnd]\n[/ftEnd]\n";
    }
}
