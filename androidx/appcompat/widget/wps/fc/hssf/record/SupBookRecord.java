package androidx.appcompat.widget.wps.fc.hssf.record;

import a.j;
import androidx.appcompat.widget.wps.fc.util.LittleEndianOutput;
import androidx.appcompat.widget.wps.fc.util.StringUtil;

/* JADX INFO: loaded from: classes.dex */
public final class SupBookRecord extends StandardRecord {
    private static final short SMALL_RECORD_SIZE = 4;
    private static final short TAG_ADD_IN_FUNCTIONS = 14849;
    private static final short TAG_INTERNAL_REFERENCES = 1025;
    public static final short sid = 430;
    private boolean _isAddInFunctions;
    private short field_1_number_of_sheets;
    private String field_2_encoded_url;
    private String[] field_3_sheet_names;

    public SupBookRecord(RecordInputStream recordInputStream) {
        int iRemaining = recordInputStream.remaining();
        this.field_1_number_of_sheets = recordInputStream.readShort();
        if (iRemaining > 4) {
            this._isAddInFunctions = false;
            this.field_2_encoded_url = recordInputStream.readString();
            int i10 = this.field_1_number_of_sheets;
            String[] strArr = new String[i10];
            for (int i11 = 0; i11 < i10; i11++) {
                strArr[i11] = recordInputStream.readString();
            }
            this.field_3_sheet_names = strArr;
            return;
        }
        this.field_2_encoded_url = null;
        this.field_3_sheet_names = null;
        short s10 = recordInputStream.readShort();
        if (s10 == 1025) {
            this._isAddInFunctions = false;
            return;
        }
        if (s10 != 14849) {
            throw new RuntimeException("invalid EXTERNALBOOK code (" + Integer.toHexString(s10) + ")");
        }
        this._isAddInFunctions = true;
        if (this.field_1_number_of_sheets != 1) {
            throw new RuntimeException(j.j(new StringBuilder("Expected 0x0001 for number of sheets field in 'Add-In Functions' but got ("), this.field_1_number_of_sheets, ")"));
        }
    }

    public SupBookRecord(String str, String[] strArr) {
        this.field_1_number_of_sheets = (short) strArr.length;
        this.field_2_encoded_url = str;
        this.field_3_sheet_names = strArr;
        this._isAddInFunctions = false;
    }

    private SupBookRecord(boolean z10, short s10) {
        this.field_1_number_of_sheets = s10;
        this.field_2_encoded_url = null;
        this.field_3_sheet_names = null;
        this._isAddInFunctions = z10;
    }

    public static SupBookRecord createAddInFunctions() {
        return new SupBookRecord(true, (short) 1);
    }

    public static SupBookRecord createExternalReferences(String str, String[] strArr) {
        return new SupBookRecord(str, strArr);
    }

    public static SupBookRecord createInternalReferences(short s10) {
        return new SupBookRecord(false, s10);
    }

    private static String decodeFileName(String str) {
        return str.substring(1);
    }

    @Override // androidx.appcompat.widget.wps.fc.hssf.record.StandardRecord
    public int getDataSize() {
        if (!isExternalReferences()) {
            return 4;
        }
        int encodedSize = StringUtil.getEncodedSize(this.field_2_encoded_url) + 2;
        int i10 = 0;
        while (true) {
            String[] strArr = this.field_3_sheet_names;
            if (i10 >= strArr.length) {
                return encodedSize;
            }
            encodedSize += StringUtil.getEncodedSize(strArr[i10]);
            i10++;
        }
    }

    public short getNumberOfSheets() {
        return this.field_1_number_of_sheets;
    }

    public String[] getSheetNames() {
        return (String[]) this.field_3_sheet_names.clone();
    }

    @Override // androidx.appcompat.widget.wps.fc.hssf.record.Record
    public short getSid() {
        return sid;
    }

    public String getURL() {
        String str = this.field_2_encoded_url;
        char cCharAt = str.charAt(0);
        if (cCharAt == 0) {
            return str.substring(1);
        }
        if (cCharAt != 1) {
            return cCharAt != 2 ? str : str.substring(1);
        }
        return decodeFileName(str);
    }

    public boolean isAddInFunctions() {
        return this.field_3_sheet_names == null && this._isAddInFunctions;
    }

    public boolean isExternalReferences() {
        return this.field_3_sheet_names != null;
    }

    public boolean isInternalReferences() {
        return this.field_3_sheet_names == null && !this._isAddInFunctions;
    }

    @Override // androidx.appcompat.widget.wps.fc.hssf.record.StandardRecord
    public void serialize(LittleEndianOutput littleEndianOutput) {
        littleEndianOutput.writeShort(this.field_1_number_of_sheets);
        if (!isExternalReferences()) {
            littleEndianOutput.writeShort(this._isAddInFunctions ? 14849 : 1025);
            return;
        }
        StringUtil.writeUnicodeString(littleEndianOutput, this.field_2_encoded_url);
        int i10 = 0;
        while (true) {
            String[] strArr = this.field_3_sheet_names;
            if (i10 >= strArr.length) {
                return;
            }
            StringUtil.writeUnicodeString(littleEndianOutput, strArr[i10]);
            i10++;
        }
    }

    public void setNumberOfSheets(short s10) {
        this.field_1_number_of_sheets = s10;
    }

    @Override // androidx.appcompat.widget.wps.fc.hssf.record.Record
    public String toString() {
        String str;
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(SupBookRecord.class.getName());
        stringBuffer.append(" [SUPBOOK ");
        if (!isExternalReferences()) {
            if (this._isAddInFunctions) {
                str = "Add-In Functions";
            } else {
                stringBuffer.append("Internal References  nSheets= ");
                stringBuffer.append((int) this.field_1_number_of_sheets);
            }
            stringBuffer.append("]");
            return stringBuffer.toString();
        }
        stringBuffer.append("External References nSheets=");
        stringBuffer.append((int) this.field_1_number_of_sheets);
        stringBuffer.append(" url=");
        str = this.field_2_encoded_url;
        stringBuffer.append(str);
        stringBuffer.append("]");
        return stringBuffer.toString();
    }
}
