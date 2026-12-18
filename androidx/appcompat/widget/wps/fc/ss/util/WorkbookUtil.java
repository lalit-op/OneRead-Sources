package androidx.appcompat.widget.wps.fc.ss.util;

import a.j;
import alldocumentreader.office.viewer.filereader.utils.d;
import androidx.appcompat.widget.wps.fc.codec.a;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;

/* JADX INFO: loaded from: classes.dex */
public class WorkbookUtil {
    /* JADX WARN: Code duplicated, block: B:21:0x003f  */
    public static final String createSafeSheetName(String str) {
        if (str == null) {
            return "null";
        }
        if (str.length() < 1) {
            return "empty";
        }
        int iMin = Math.min(31, str.length());
        StringBuilder sb2 = new StringBuilder(str.substring(0, iMin));
        for (int i10 = 0; i10 < iMin; i10++) {
            char cCharAt = sb2.charAt(i10);
            if (cCharAt != '\'') {
                if (cCharAt != '*' && cCharAt != '/' && cCharAt != '?') {
                    switch (cCharAt) {
                        case '[':
                        case '\\':
                        case ShapeTypes.RIGHT_BRACE /* 93 */:
                            sb2.setCharAt(i10, ' ');
                            break;
                    }
                } else {
                    sb2.setCharAt(i10, ' ');
                }
            } else if (i10 == 0 || i10 == iMin - 1) {
                sb2.setCharAt(i10, ' ');
            }
        }
        return sb2.toString();
    }

    public static void validateSheetName(String str) {
        if (str == null) {
            throw new IllegalArgumentException("sheetName must not be null");
        }
        int length = str.length();
        if (length < 1 || length > 31) {
            throw new IllegalArgumentException(a.i("sheetName '", str, "' is invalid - character count MUST be greater than or equal to 1 and less than or equal to 31"));
        }
        for (int i10 = 0; i10 < length; i10++) {
            char cCharAt = str.charAt(i10);
            if (cCharAt != '*' && cCharAt != '/' && cCharAt != ':' && cCharAt != '?') {
                switch (cCharAt) {
                    case '[':
                    case '\\':
                    case ShapeTypes.RIGHT_BRACE /* 93 */:
                        break;
                    default:
                        break;
                }
            }
            StringBuilder sb2 = new StringBuilder("Invalid char (");
            sb2.append(cCharAt);
            sb2.append(") found at index (");
            sb2.append(i10);
            sb2.append(") in sheet name '");
            throw new IllegalArgumentException(d.e(sb2, str, "'"));
        }
        if (str.charAt(0) == '\'' || str.charAt(length - 1) == '\'') {
            throw new IllegalArgumentException(a.i("Invalid sheet name '", str, "'. Sheet names must not begin or end with (')."));
        }
    }

    public static void validateSheetState(int i10) {
        if (i10 != 0 && i10 != 1 && i10 != 2) {
            throw new IllegalArgumentException(j.h("Ivalid sheet state : ", i10, "\nSheet state must beone of the Workbook.SHEET_STATE_* constants"));
        }
    }
}
