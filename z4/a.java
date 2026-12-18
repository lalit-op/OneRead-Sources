package z4;

import a.j;
import android.R;
import androidx.appcompat.widget.wps.fc.util.LittleEndianInput;
import androidx.appcompat.widget.wps.fc.util.LittleEndianOutput;
import androidx.appcompat.widget.wps.fc.util.StringUtil;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int[] f19707a = {R.attr.orientation, R.attr.clipToPadding, R.attr.descendantFocusability, alldocumentreader.office.viewer.filereader.R.attr.fastScrollEnabled, alldocumentreader.office.viewer.filereader.R.attr.fastScrollHorizontalThumbDrawable, alldocumentreader.office.viewer.filereader.R.attr.fastScrollHorizontalTrackDrawable, alldocumentreader.office.viewer.filereader.R.attr.fastScrollVerticalThumbDrawable, alldocumentreader.office.viewer.filereader.R.attr.fastScrollVerticalTrackDrawable, alldocumentreader.office.viewer.filereader.R.attr.layoutManager, alldocumentreader.office.viewer.filereader.R.attr.reverseLayout, alldocumentreader.office.viewer.filereader.R.attr.spanCount, alldocumentreader.office.viewer.filereader.R.attr.stackFromEnd};

    public static void a(LittleEndianOutput littleEndianOutput, Object[] objArr) {
        for (Object obj : objArr) {
            long j10 = 0;
            if (obj == null) {
                littleEndianOutput.writeByte(0);
            } else {
                if (obj instanceof Boolean) {
                    littleEndianOutput.writeByte(4);
                    if (((Boolean) obj).booleanValue()) {
                        j10 = 1;
                    }
                } else if (obj instanceof Double) {
                    littleEndianOutput.writeByte(1);
                    littleEndianOutput.writeDouble(((Double) obj).doubleValue());
                } else if (obj instanceof String) {
                    littleEndianOutput.writeByte(2);
                    StringUtil.writeUnicodeString(littleEndianOutput, (String) obj);
                } else {
                    if (!(obj instanceof y1.a)) {
                        throw new IllegalStateException("Unexpected value type (" + obj.getClass().getName() + "'");
                    }
                    littleEndianOutput.writeByte(16);
                    littleEndianOutput.writeLong(((y1.a) obj).f18836a);
                }
            }
            littleEndianOutput.writeLong(j10);
        }
    }

    public static int b(Object[] objArr) {
        Class<?> cls;
        int length = objArr.length * 1;
        for (Object obj : objArr) {
            int encodedSize = 8;
            if (obj != null && (cls = obj.getClass()) != Boolean.class && cls != Double.class && cls != y1.a.class) {
                encodedSize = StringUtil.getEncodedSize((String) obj);
            }
            length += encodedSize;
        }
        return length;
    }

    public static Object[] c(LittleEndianInput littleEndianInput, int i10) {
        Object d;
        Object[] objArr = new Object[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            byte b10 = littleEndianInput.readByte();
            if (b10 == 0) {
                littleEndianInput.readLong();
                d = null;
            } else if (b10 == 1) {
                d = new Double(littleEndianInput.readDouble());
            } else if (b10 == 2) {
                d = StringUtil.readUnicodeString(littleEndianInput);
            } else if (b10 == 4) {
                byte b11 = (byte) littleEndianInput.readLong();
                if (b11 == 0) {
                    d = Boolean.FALSE;
                } else {
                    if (b11 != 1) {
                        throw new RuntimeException(j.h("unexpected boolean encoding (", b11, ")"));
                    }
                    d = Boolean.TRUE;
                }
            } else {
                if (b10 != 16) {
                    throw new RuntimeException(j.h("Unknown grbit value (", b10, ")"));
                }
                int uShort = littleEndianInput.readUShort();
                littleEndianInput.readUShort();
                littleEndianInput.readInt();
                d = y1.a.b(uShort);
            }
            objArr[i11] = d;
        }
        return objArr;
    }
}
