package androidx.appcompat.widget.wps.fc.hslf.record;

import androidx.appcompat.widget.wps.fc.hslf.model.textproperties.AutoNumberTextProp;
import androidx.appcompat.widget.wps.fc.hslf.model.textproperties.TextProp;
import androidx.appcompat.widget.wps.fc.util.LittleEndian;
import java.util.Iterator;
import java.util.LinkedList;

/* JADX INFO: loaded from: classes.dex */
public final class ExtendedParagraphAtom extends RecordAtom {
    private static long _type = 4012;
    public static TextProp[] extendedParagraphPropTypes = {new TextProp(2, 16777216, "NumberingType"), new TextProp(2, 8388608, "Start")};
    private byte[] _header;
    private LinkedList<AutoNumberTextProp> autoNumberList = new LinkedList<>();

    public ExtendedParagraphAtom() {
    }

    public ExtendedParagraphAtom(byte[] bArr, int i10, int i11) {
        i11 = i11 < 8 ? 8 : i11;
        byte[] bArr2 = new byte[8];
        this._header = bArr2;
        System.arraycopy(bArr, i10, bArr2, 0, 8);
        int i12 = i10 + 8;
        while (i12 < i10 + i11 && i11 >= 28 && i11 - i12 >= 4) {
            AutoNumberTextProp autoNumberTextProp = new AutoNumberTextProp();
            int i13 = LittleEndian.getInt(bArr, i12);
            i13 = i13 == 50331648 ? i13 >> 1 : i13;
            int size = i12 + 4;
            if (i13 != 0) {
                size = i13 == 25165824 ? size + 2 : size + 4;
                int i14 = 0;
                while (true) {
                    TextProp[] textPropArr = extendedParagraphPropTypes;
                    if (i14 >= textPropArr.length || (textPropArr[i14].getMask() & i13) == 0) {
                        break;
                    }
                    short s10 = LittleEndian.getShort(bArr, size);
                    if ("NumberingType".equals(extendedParagraphPropTypes[i14].getName())) {
                        autoNumberTextProp.setNumberingType(s10);
                    } else if ("Start".equals(extendedParagraphPropTypes[i14].getName())) {
                        autoNumberTextProp.setStart(s10);
                    }
                    size += extendedParagraphPropTypes[i14].getSize();
                    i14++;
                }
                if (i13 == 25165824) {
                    size += 2;
                }
            }
            this.autoNumberList.add(autoNumberTextProp);
            i12 = size + 8;
        }
    }

    @Override // androidx.appcompat.widget.wps.fc.hslf.record.Record
    public void dispose() {
        this._header = null;
        LinkedList<AutoNumberTextProp> linkedList = this.autoNumberList;
        if (linkedList != null) {
            Iterator<AutoNumberTextProp> it = linkedList.iterator();
            while (it.hasNext()) {
                it.next().dispose();
            }
            this.autoNumberList.clear();
            this.autoNumberList = null;
        }
    }

    @Override // androidx.appcompat.widget.wps.fc.hslf.record.RecordAtom
    public LinkedList<AutoNumberTextProp> getExtendedParagraphPropList() {
        return this.autoNumberList;
    }

    @Override // androidx.appcompat.widget.wps.fc.hslf.record.Record
    public long getRecordType() {
        return _type;
    }
}
