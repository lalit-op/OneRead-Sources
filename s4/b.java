package s4;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public final class b {
    public static boolean a(Context context, Uri uri) {
        if (context.checkCallingOrSelfUriPermission(uri, 2) != 0) {
            return false;
        }
        String strD = d(context, uri, "mime_type");
        int iC = (int) c(context, uri, "flags", 0);
        if (TextUtils.isEmpty(strD)) {
            return false;
        }
        if ((iC & 4) != 0) {
            return true;
        }
        if (!"vnd.android.document/directory".equals(strD) || (iC & 8) == 0) {
            return (TextUtils.isEmpty(strD) || (iC & 2) == 0) ? false : true;
        }
        return true;
    }

    public static void b(Cursor cursor) {
        if (cursor != null) {
            try {
                cursor.close();
            } catch (RuntimeException e4) {
                throw e4;
            } catch (Exception unused) {
            }
        }
    }

    public static long c(Context context, Uri uri, String str, long j10) {
        Cursor cursorQuery = null;
        try {
            cursorQuery = context.getContentResolver().query(uri, new String[]{str}, null, null, null);
            return (!cursorQuery.moveToFirst() || cursorQuery.isNull(0)) ? j10 : cursorQuery.getLong(0);
        } catch (Exception e4) {
            Log.w("DocumentFile", "Failed query: " + e4);
            return j10;
        } finally {
            b(cursorQuery);
        }
        b(cursorQuery);
    }

    public static String d(Context context, Uri uri, String str) {
        Cursor cursorQuery;
        Throwable th2;
        try {
            cursorQuery = context.getContentResolver().query(uri, new String[]{str}, null, null, null);
            try {
                try {
                    if (!cursorQuery.moveToFirst() || cursorQuery.isNull(0)) {
                        b(cursorQuery);
                        return null;
                    }
                    String string = cursorQuery.getString(0);
                    b(cursorQuery);
                    return string;
                } catch (Throwable th3) {
                    th2 = th3;
                }
            } catch (Exception e4) {
                e = e4;
                Log.w("DocumentFile", "Failed query: " + e);
                b(cursorQuery);
                return null;
            }
        } catch (Exception e10) {
            e = e10;
            cursorQuery = null;
        } catch (Throwable th4) {
            cursorQuery = null;
            th2 = th4;
        }
        th2 = th3;
        b(cursorQuery);
        throw th2;
    }
}
