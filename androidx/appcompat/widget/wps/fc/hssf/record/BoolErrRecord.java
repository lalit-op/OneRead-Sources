package androidx.appcompat.widget.wps.fc.hssf.record;

import a.j;
import alldocumentreader.office.viewer.filereader.utils.d;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ErrorConstants;
import androidx.appcompat.widget.wps.fc.util.HexDump;
import androidx.appcompat.widget.wps.fc.util.LittleEndianOutput;

/* JADX INFO: loaded from: classes.dex */
public final class BoolErrRecord extends CellRecord {
    public static final short sid = 517;
    private boolean _isError;
    private int _value;

    public BoolErrRecord() {
    }

    public BoolErrRecord(RecordInputStream recordInputStream) {
        int uShort;
        super(recordInputStream);
        int iRemaining = recordInputStream.remaining();
        if (iRemaining == 2) {
            uShort = recordInputStream.readByte();
        } else {
            if (iRemaining != 3) {
                throw new RecordFormatException("Unexpected size (" + recordInputStream.remaining() + ") for BOOLERR record.");
            }
            uShort = recordInputStream.readUShort();
        }
        this._value = uShort;
        int uByte = recordInputStream.readUByte();
        if (uByte == 0) {
            this._isError = false;
        } else {
            if (uByte != 1) {
                throw new RecordFormatException(j.h("Unexpected isError flag (", uByte, ") for BOOLERR record."));
            }
            this._isError = true;
        }
    }

    @Override // androidx.appcompat.widget.wps.fc.hssf.record.CellRecord
    public void appendValueText(StringBuilder sb2) {
        if (isBoolean()) {
            sb2.append("  .boolVal = ");
            sb2.append(getBooleanValue());
            return;
        }
        sb2.append("  .errCode = ");
        sb2.append(ErrorConstants.getText(getErrorValue()));
        sb2.append(" (");
        sb2.append(HexDump.byteToHex(getErrorValue()));
        sb2.append(")");
    }

    @Override // androidx.appcompat.widget.wps.fc.hssf.record.Record
    public Object clone() {
        BoolErrRecord boolErrRecord = new BoolErrRecord();
        copyBaseFields(boolErrRecord);
        boolErrRecord._value = this._value;
        boolErrRecord._isError = this._isError;
        return boolErrRecord;
    }

    public boolean getBooleanValue() {
        return this._value != 0;
    }

    public byte getErrorValue() {
        return (byte) this._value;
    }

    @Override // androidx.appcompat.widget.wps.fc.hssf.record.CellRecord
    public String getRecordName() {
        return "BOOLERR";
    }

    @Override // androidx.appcompat.widget.wps.fc.hssf.record.Record
    public short getSid() {
        return (short) 517;
    }

    @Override // androidx.appcompat.widget.wps.fc.hssf.record.CellRecord
    public int getValueDataSize() {
        return 2;
    }

    public boolean isBoolean() {
        return !this._isError;
    }

    public boolean isError() {
        return this._isError;
    }

    @Override // androidx.appcompat.widget.wps.fc.hssf.record.CellRecord
    public void serializeValue(LittleEndianOutput littleEndianOutput) {
        littleEndianOutput.writeByte(this._value);
        littleEndianOutput.writeByte(this._isError ? 1 : 0);
    }

    public void setValue(byte b10) {
        if (b10 != 0 && b10 != 7 && b10 != 15 && b10 != 23 && b10 != 29 && b10 != 36 && b10 != 42) {
            throw new IllegalArgumentException(d.b("Error Value can only be 0,7,15,23,29,36 or 42. It cannot be ", b10));
        }
        this._value = b10;
        this._isError = true;
    }

    public void setValue(boolean z10) {
        this._value = z10 ? 1 : 0;
        this._isError = false;
    }
}
