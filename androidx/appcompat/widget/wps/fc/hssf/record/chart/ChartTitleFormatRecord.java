package androidx.appcompat.widget.wps.fc.hssf.record.chart;

import androidx.appcompat.widget.wps.fc.hssf.record.RecordInputStream;
import androidx.appcompat.widget.wps.fc.hssf.record.StandardRecord;
import androidx.appcompat.widget.wps.fc.util.LittleEndianOutput;

/* JADX INFO: loaded from: classes.dex */
public class ChartTitleFormatRecord extends StandardRecord {
    public static final short sid = 4176;
    private CTFormat[] _formats;

    public static final class CTFormat {
        public static final int ENCODED_SIZE = 4;
        private int _fontIndex;
        private int _offset;

        public CTFormat(RecordInputStream recordInputStream) {
            this._offset = recordInputStream.readShort();
            this._fontIndex = recordInputStream.readShort();
        }

        public CTFormat(short s10, short s11) {
            this._offset = s10;
            this._fontIndex = s11;
        }

        public int getFontIndex() {
            return this._fontIndex;
        }

        public int getOffset() {
            return this._offset;
        }

        public void serialize(LittleEndianOutput littleEndianOutput) {
            littleEndianOutput.writeShort(this._offset);
            littleEndianOutput.writeShort(this._fontIndex);
        }

        public void setOffset(int i10) {
            this._offset = i10;
        }
    }

    public ChartTitleFormatRecord(RecordInputStream recordInputStream) {
        int uShort = recordInputStream.readUShort();
        this._formats = new CTFormat[uShort];
        for (int i10 = 0; i10 < uShort; i10++) {
            this._formats[i10] = new CTFormat(recordInputStream);
        }
    }

    @Override // androidx.appcompat.widget.wps.fc.hssf.record.StandardRecord
    public int getDataSize() {
        return (this._formats.length * 4) + 2;
    }

    public int getFormatCount() {
        return this._formats.length;
    }

    @Override // androidx.appcompat.widget.wps.fc.hssf.record.Record
    public short getSid() {
        return sid;
    }

    public void modifyFormatRun(short s10, short s11) {
        int i10 = 0;
        int offset = 0;
        while (true) {
            CTFormat[] cTFormatArr = this._formats;
            if (i10 >= cTFormatArr.length) {
                return;
            }
            CTFormat cTFormat = cTFormatArr[i10];
            int offset2 = cTFormat.getOffset();
            if (offset != 0) {
                cTFormat.setOffset(offset2 + offset);
            } else if (s10 == offset2) {
                CTFormat[] cTFormatArr2 = this._formats;
                if (i10 < cTFormatArr2.length - 1) {
                    offset = s11 - (cTFormatArr2[i10 + 1].getOffset() - cTFormat.getOffset());
                }
            }
            i10++;
        }
    }

    @Override // androidx.appcompat.widget.wps.fc.hssf.record.StandardRecord
    public void serialize(LittleEndianOutput littleEndianOutput) {
        littleEndianOutput.writeShort(this._formats.length);
        int i10 = 0;
        while (true) {
            CTFormat[] cTFormatArr = this._formats;
            if (i10 >= cTFormatArr.length) {
                return;
            }
            cTFormatArr[i10].serialize(littleEndianOutput);
            i10++;
        }
    }

    @Override // androidx.appcompat.widget.wps.fc.hssf.record.Record
    public String toString() {
        StringBuffer stringBuffer = new StringBuffer("[CHARTTITLEFORMAT]\n    .format_runs       = ");
        stringBuffer.append(this._formats.length);
        stringBuffer.append("\n");
        int i10 = 0;
        while (true) {
            CTFormat[] cTFormatArr = this._formats;
            if (i10 >= cTFormatArr.length) {
                stringBuffer.append("[/CHARTTITLEFORMAT]\n");
                return stringBuffer.toString();
            }
            CTFormat cTFormat = cTFormatArr[i10];
            stringBuffer.append("       .char_offset= ");
            stringBuffer.append(cTFormat.getOffset());
            stringBuffer.append(",.fontidx= ");
            stringBuffer.append(cTFormat.getFontIndex());
            stringBuffer.append("\n");
            i10++;
        }
    }
}
