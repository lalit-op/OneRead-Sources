package alldocumentreader.office.viewer.filereader.utils;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;

/* JADX INFO: loaded from: classes.dex */
public final class t {
    /* JADX WARN: Code duplicated, block: B:18:0x0048 A[DONT_GENERATE, PHI: r8
  0x0048: PHI (r8v3 android.database.Cursor) = (r8v2 android.database.Cursor), (r8v4 android.database.Cursor) binds: [B:17:0x0046, B:12:0x003e] A[DONT_GENERATE, DONT_INLINE]] */
    public static String a(Context context, Uri uri, String str, String[] strArr) {
        Cursor cursorQuery;
        fd.b.t("O2QsdGE=", "swfymyXO");
        try {
            cursorQuery = context.getContentResolver().query(uri, new String[]{fd.b.t("LWQPdGE=", "aIwHrYKi")}, str, strArr, null);
            if (cursorQuery != null) {
                try {
                    if (cursorQuery.moveToFirst()) {
                        String string = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow(fd.b.t("O2QsdGE=", "x8nR6tZJ")));
                        cursorQuery.close();
                        return string;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        th.printStackTrace();
                    } finally {
                        if (cursorQuery != null) {
                            cursorQuery.close();
                        }
                    }
                }
            }
            if (cursorQuery != null) {
            }
        } catch (Throwable th3) {
            th = th3;
            cursorQuery = null;
        }
        return null;
    }
}
