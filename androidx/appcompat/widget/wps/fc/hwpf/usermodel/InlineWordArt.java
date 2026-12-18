package androidx.appcompat.widget.wps.fc.hwpf.usermodel;

import androidx.appcompat.widget.wps.fc.ddf.DefaultEscherRecordFactory;
import androidx.appcompat.widget.wps.fc.ddf.EscherContainerRecord;
import androidx.appcompat.widget.wps.fc.ddf.EscherRecord;
import androidx.appcompat.widget.wps.fc.hwpf.model.PictureDescriptor;
import androidx.appcompat.widget.wps.fc.util.LittleEndian;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class InlineWordArt extends PictureDescriptor {
    private ArrayList<EscherRecord> escherRecords;

    public InlineWordArt(byte[] bArr, int i10) {
        super(bArr, i10);
        int i11 = LittleEndian.getInt(bArr, i10) + i10;
        int i12 = i10 + 4;
        int unsignedByte = LittleEndian.getShort(bArr, i12) + i10 + 4;
        unsignedByte = LittleEndian.getShort(bArr, i12 + 2) == 102 ? unsignedByte + LittleEndian.getUnsignedByte(bArr, unsignedByte) + 1 : unsignedByte;
        int i13 = LittleEndian.getShort(bArr, unsignedByte) + unsignedByte;
        this.escherRecords = fillEscherRecords(bArr, unsignedByte - 4, ((i13 >= i11 ? unsignedByte : i13) - unsignedByte) + 4);
    }

    private ArrayList<EscherRecord> fillEscherRecords(byte[] bArr, int i10, int i11) {
        ArrayList<EscherRecord> arrayList = new ArrayList<>();
        DefaultEscherRecordFactory defaultEscherRecordFactory = new DefaultEscherRecordFactory();
        int iFillFields = i10;
        while (iFillFields < i10 + i11) {
            try {
                EscherRecord escherRecordCreateRecord = defaultEscherRecordFactory.createRecord(bArr, iFillFields);
                arrayList.add(escherRecordCreateRecord);
                iFillFields += escherRecordCreateRecord.fillFields(bArr, iFillFields, defaultEscherRecordFactory);
            } catch (Exception unused) {
                return null;
            }
        }
        return arrayList;
    }

    public int getDxaGoal() {
        return this.dxaGoal;
    }

    public int getDyaGoal() {
        return this.dyaGoal;
    }

    public int getHorizontalScalingFactor() {
        return this.mx;
    }

    public HWPFShape getInlineWordArt() {
        ArrayList<EscherRecord> arrayList = this.escherRecords;
        if (arrayList == null || arrayList.size() <= 0 || !(this.escherRecords.get(0) instanceof EscherContainerRecord)) {
            return null;
        }
        return HWPFShapeFactory.createShape((EscherContainerRecord) this.escherRecords.get(0), null);
    }

    public int getVerticalScalingFactor() {
        return this.my;
    }
}
