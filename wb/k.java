package wb;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.text.TextUtils;
import java.io.File;
import java.util.Collections;
import java.util.HashSet;

/* JADX INFO: loaded from: classes2.dex */
public final class k {
    /* JADX WARN: Code duplicated, block: B:24:0x0047  */
    /* JADX WARN: Code duplicated, block: B:30:0x007f A[Catch: SQLiteException -> 0x00d8, TryCatch #0 {SQLiteException -> 0x00d8, blocks: (B:26:0x004f, B:28:0x0070, B:30:0x007f, B:32:0x0087, B:33:0x008a, B:34:0x00a8, B:37:0x00ac, B:39:0x00af, B:41:0x00b7, B:42:0x00be, B:43:0x00c1, B:45:0x00c7, B:48:0x00d4, B:49:0x00d7, B:27:0x0069), top: B:57:0x004f, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x0087 A[Catch: SQLiteException -> 0x00d8, LOOP:0: B:29:0x007d->B:32:0x0087, LOOP_END, TryCatch #0 {SQLiteException -> 0x00d8, blocks: (B:26:0x004f, B:28:0x0070, B:30:0x007f, B:32:0x0087, B:33:0x008a, B:34:0x00a8, B:37:0x00ac, B:39:0x00af, B:41:0x00b7, B:42:0x00be, B:43:0x00c1, B:45:0x00c7, B:48:0x00d4, B:49:0x00d7, B:27:0x0069), top: B:57:0x004f, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:36:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:39:0x00af A[Catch: SQLiteException -> 0x00d8, TryCatch #0 {SQLiteException -> 0x00d8, blocks: (B:26:0x004f, B:28:0x0070, B:30:0x007f, B:32:0x0087, B:33:0x008a, B:34:0x00a8, B:37:0x00ac, B:39:0x00af, B:41:0x00b7, B:42:0x00be, B:43:0x00c1, B:45:0x00c7, B:48:0x00d4, B:49:0x00d7, B:27:0x0069), top: B:57:0x004f, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x00b7 A[Catch: SQLiteException -> 0x00d8, TryCatch #0 {SQLiteException -> 0x00d8, blocks: (B:26:0x004f, B:28:0x0070, B:30:0x007f, B:32:0x0087, B:33:0x008a, B:34:0x00a8, B:37:0x00ac, B:39:0x00af, B:41:0x00b7, B:42:0x00be, B:43:0x00c1, B:45:0x00c7, B:48:0x00d4, B:49:0x00d7, B:27:0x0069), top: B:57:0x004f, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x00c7 A[Catch: SQLiteException -> 0x00d8, TryCatch #0 {SQLiteException -> 0x00d8, blocks: (B:26:0x004f, B:28:0x0070, B:30:0x007f, B:32:0x0087, B:33:0x008a, B:34:0x00a8, B:37:0x00ac, B:39:0x00af, B:41:0x00b7, B:42:0x00be, B:43:0x00c1, B:45:0x00c7, B:48:0x00d4, B:49:0x00d7, B:27:0x0069), top: B:57:0x004f, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:55:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:68:0x008a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x00be A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:72:? A[RETURN, SYNTHETIC] */
    public static void a(i3 i3Var, SQLiteDatabase sQLiteDatabase, String str, String str2, String str3, String[] strArr) throws Throwable {
        String[] strArr2;
        HashSet hashSet;
        Cursor cursorRawQuery;
        int i10;
        int i11;
        g3 g3Var = i3Var.f18038i;
        Cursor cursorQuery = null;
        try {
            try {
                strArr2 = null;
                try {
                    cursorQuery = sQLiteDatabase.query("SQLITE_MASTER", new String[]{"name"}, "name=?", new String[]{str}, null, null, null);
                    try {
                        boolean zMoveToFirst = cursorQuery.moveToFirst();
                        cursorQuery.close();
                        if (!zMoveToFirst) {
                            sQLiteDatabase.execSQL(str2);
                        }
                    } catch (SQLiteException e4) {
                        e = e4;
                        g3Var.c(str, "Error querying for table", e);
                        if (cursorQuery != null) {
                            cursorQuery.close();
                        }
                    }
                } catch (SQLiteException e10) {
                    e = e10;
                    cursorQuery = strArr2;
                    g3Var.c(str, "Error querying for table", e);
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    sQLiteDatabase.execSQL(str2);
                    hashSet = new HashSet();
                    cursorRawQuery = sQLiteDatabase.rawQuery("SELECT * FROM " + str + " LIMIT 0", strArr2);
                    try {
                        Collections.addAll(hashSet, cursorRawQuery.getColumnNames());
                        cursorRawQuery.close();
                        for (String str4 : str3.split(",")) {
                            if (hashSet.remove(str4)) {
                                throw new SQLiteException("Table " + str + " is missing required column: " + str4);
                            }
                        }
                        if (strArr != null) {
                            for (i11 = 0; i11 < strArr.length; i11 += 2) {
                                if (!hashSet.remove(strArr[i11])) {
                                    sQLiteDatabase.execSQL(strArr[i11 + 1]);
                                }
                            }
                        }
                        if (hashSet.isEmpty()) {
                        }
                        g3Var.c(str, "Table has extra columns. table, columns", TextUtils.join(", ", hashSet));
                    } catch (Throwable th2) {
                        cursorRawQuery.close();
                        throw th2;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    cursorQuery = strArr2;
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    throw th;
                }
            } catch (SQLiteException e11) {
                e = e11;
                strArr2 = null;
            } catch (Throwable th4) {
                th = th4;
                strArr2 = null;
            }
            try {
                hashSet = new HashSet();
                cursorRawQuery = sQLiteDatabase.rawQuery("SELECT * FROM " + str + " LIMIT 0", strArr2);
                Collections.addAll(hashSet, cursorRawQuery.getColumnNames());
                cursorRawQuery.close();
                while (i10 < r3) {
                    if (hashSet.remove(str4)) {
                        throw new SQLiteException("Table " + str + " is missing required column: " + str4);
                    }
                }
                if (strArr != null) {
                    while (i11 < strArr.length) {
                        if (!hashSet.remove(strArr[i11])) {
                            sQLiteDatabase.execSQL(strArr[i11 + 1]);
                        }
                    }
                }
                if (hashSet.isEmpty()) {
                    g3Var.c(str, "Table has extra columns. table, columns", TextUtils.join(", ", hashSet));
                }
            } catch (SQLiteException e12) {
                i3Var.f18035f.b(str, "Failed to verify columns on table that was just created");
                throw e12;
            }
        } catch (Throwable th5) {
            th = th5;
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            throw th;
        }
    }

    public static void b(i3 i3Var, SQLiteDatabase sQLiteDatabase) {
        File file = new File(sQLiteDatabase.getPath());
        boolean readable = file.setReadable(false, false);
        g3 g3Var = i3Var.f18038i;
        if (!readable) {
            g3Var.a("Failed to turn off database read permission");
        }
        if (!file.setWritable(false, false)) {
            g3Var.a("Failed to turn off database write permission");
        }
        if (!file.setReadable(true, true)) {
            g3Var.a("Failed to turn on database read permission for owner");
        }
        if (file.setWritable(true, true)) {
            return;
        }
        g3Var.a("Failed to turn on database write permission for owner");
    }
}
