package androidx.appcompat.widget.wps.fc.hssf.usermodel;

import androidx.appcompat.widget.wps.fc.hssf.model.InternalWorkbook;
import androidx.appcompat.widget.wps.fc.hssf.record.FormatRecord;
import androidx.appcompat.widget.wps.fc.ss.usermodel.BuiltinFormats;
import androidx.appcompat.widget.wps.fc.ss.usermodel.DataFormat;
import java.util.Arrays;
import java.util.List;
import java.util.Vector;

/* JADX INFO: loaded from: classes.dex */
public final class HSSFDataFormat implements DataFormat {
    private static final String[] _builtinFormats = BuiltinFormats.getAll();
    private final Vector<String> _formats = new Vector<>();
    private boolean _movedBuiltins = false;
    private final InternalWorkbook _workbook;

    public HSSFDataFormat(InternalWorkbook internalWorkbook) {
        this._workbook = internalWorkbook;
        for (FormatRecord formatRecord : internalWorkbook.getFormats()) {
            ensureFormatsSize(formatRecord.getIndexCode());
            this._formats.set(formatRecord.getIndexCode(), formatRecord.getFormatString());
        }
    }

    private void ensureFormatsSize(int i10) {
        if (this._formats.size() <= i10) {
            this._formats.setSize(i10 + 1);
        }
    }

    public static String getBuiltinFormat(short s10) {
        return BuiltinFormats.getBuiltinFormat(s10);
    }

    public static short getBuiltinFormat(String str) {
        return (short) BuiltinFormats.getBuiltinFormat(str);
    }

    public static List<String> getBuiltinFormats() {
        return Arrays.asList(_builtinFormats);
    }

    public static String getFormatCode(InternalWorkbook internalWorkbook, short s10) {
        String str;
        if (s10 == -1) {
            return null;
        }
        for (FormatRecord formatRecord : internalWorkbook.getFormats()) {
            if (s10 == formatRecord.getIndexCode()) {
                return formatRecord.getFormatString();
            }
        }
        String[] strArr = _builtinFormats;
        if (strArr.length <= s10 || (str = strArr[s10]) == null) {
            return null;
        }
        return str;
    }

    public static int getNumberOfBuiltinBuiltinFormats() {
        return _builtinFormats.length;
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.DataFormat
    public String getFormat(short s10) {
        String str;
        if (this._movedBuiltins) {
            return this._formats.get(s10);
        }
        if (s10 == -1) {
            return null;
        }
        String str2 = this._formats.size() > s10 ? this._formats.get(s10) : null;
        String[] strArr = _builtinFormats;
        return (strArr.length <= s10 || (str = strArr[s10]) == null || str2 != null) ? str2 : str;
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.usermodel.DataFormat
    public short getFormat(String str) {
        if (str.toUpperCase().equals("TEXT")) {
            str = "@";
        }
        if (!this._movedBuiltins) {
            int i10 = 0;
            while (true) {
                String[] strArr = _builtinFormats;
                if (i10 >= strArr.length) {
                    break;
                }
                ensureFormatsSize(i10);
                if (this._formats.get(i10) == null) {
                    this._formats.set(i10, strArr[i10]);
                }
                i10++;
            }
            this._movedBuiltins = true;
        }
        for (int i11 = 0; i11 < this._formats.size(); i11++) {
            if (str.equals(this._formats.get(i11))) {
                return (short) i11;
            }
        }
        short format = this._workbook.getFormat(str, true);
        ensureFormatsSize(format);
        this._formats.set(format, str);
        return format;
    }
}
