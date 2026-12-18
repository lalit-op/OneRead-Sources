package alldocumentreader.office.viewer.filereader.utils;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f1050a = fd.b.t("MXIkVAtQLHRYVTlpbA==", "Rd61prJT");

    public static String a(Context context, Uri uri) throws Throwable {
        Throwable th2;
        Cursor cursorQuery;
        Exception e4;
        String str;
        String str2 = f1050a;
        Cursor cursor = null;
        strDecode = null;
        strDecode = null;
        strDecode = null;
        String strDecode = null;
        cursor = null;
        try {
            try {
                cursorQuery = context.getContentResolver().query(uri, null, null, null, null);
                try {
                    try {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(fd.b.t("J3IHVApQO3Q4VQxpP2MdckBvQDog", "7qtaYmnd"));
                        sb2.append(cursorQuery != null);
                        a0.a.v(sb2.toString());
                        if (cursorQuery != null && cursorQuery.moveToFirst()) {
                            int columnIndex = cursorQuery.getColumnIndex(fd.b.t("O2QsdGE=", "pPC8kJAT"));
                            Log.i(str2, fd.b.t("G24KZR1EO3QxIFUg", "oFSgr9so") + columnIndex + fd.b.t("Ui0g", "k0lTunCB"));
                            if (columnIndex > -1) {
                                String string = cursorQuery.getString(columnIndex);
                                try {
                                    strDecode = Uri.decode(string);
                                    a0.a.v(fd.b.t("DXIkVB9QVnRYVT5pP2dUdB5hA2Ezb1p1K247YTJoQiAHRAxUMSBZYV1lajo=", "bmXMp7WF") + strDecode);
                                } catch (Exception e10) {
                                    strDecode = string;
                                    e4 = e10;
                                    String str3 = strDecode;
                                    cursor = cursorQuery;
                                    str = str3;
                                    e4.printStackTrace();
                                    a0.a.v(str2 + e4.getMessage());
                                    if (cursor != null) {
                                        cursor.close();
                                    }
                                    return str;
                                }
                            }
                        }
                        if (cursorQuery == null) {
                            return strDecode;
                        }
                        cursorQuery.close();
                        return strDecode;
                    } catch (Throwable th3) {
                        th2 = th3;
                        if (cursorQuery != null) {
                            cursorQuery.close();
                        }
                        throw th2;
                    }
                } catch (Exception e11) {
                    e4 = e11;
                }
            } catch (Throwable th4) {
                th2 = th4;
                cursorQuery = cursor;
            }
        } catch (Exception e12) {
            e4 = e12;
            str = null;
        }
    }
}
