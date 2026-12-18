package com.drojian.pdfscanner.baselib.utils;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import java.io.File;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.List;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.internal.f;
import kotlin.text.i;
import kotlin.text.j;
import kotlinx.coroutines.a0;

/* JADX INFO: loaded from: classes.dex */
public final class a {
    /* JADX WARN: Code duplicated, block: B:25:0x004d A[Catch: all -> 0x0052, TryCatch #0 {all -> 0x0052, blocks: (B:19:0x0041, B:25:0x004d, B:29:0x0056, B:33:0x005f, B:35:0x0067, B:42:0x0079, B:38:0x0070), top: B:78:0x0041 }] */
    /* JADX WARN: Code duplicated, block: B:31:0x005c  */
    /* JADX WARN: Code duplicated, block: B:33:0x005f A[Catch: all -> 0x0052, TryCatch #0 {all -> 0x0052, blocks: (B:19:0x0041, B:25:0x004d, B:29:0x0056, B:33:0x005f, B:35:0x0067, B:42:0x0079, B:38:0x0070), top: B:78:0x0041 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x0067 A[Catch: all -> 0x0052, TryCatch #0 {all -> 0x0052, blocks: (B:19:0x0041, B:25:0x004d, B:29:0x0056, B:33:0x005f, B:35:0x0067, B:42:0x0079, B:38:0x0070), top: B:78:0x0041 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x006e  */
    /* JADX WARN: Code duplicated, block: B:38:0x0070 A[Catch: all -> 0x0052, TryCatch #0 {all -> 0x0052, blocks: (B:19:0x0041, B:25:0x004d, B:29:0x0056, B:33:0x005f, B:35:0x0067, B:42:0x0079, B:38:0x0070), top: B:78:0x0041 }] */
    /* JADX WARN: Code duplicated, block: B:40:0x0076 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:41:0x0078  */
    /* JADX WARN: Code duplicated, block: B:42:0x0079 A[Catch: all -> 0x0052, TRY_LEAVE, TryCatch #0 {all -> 0x0052, blocks: (B:19:0x0041, B:25:0x004d, B:29:0x0056, B:33:0x005f, B:35:0x0067, B:42:0x0079, B:38:0x0070), top: B:78:0x0041 }] */
    /* JADX WARN: Code duplicated, block: B:46:0x0086  */
    /* JADX WARN: Code duplicated, block: B:84:0x0093 A[EXC_TOP_SPLITTER, PHI: r1 r7
  0x0093: PHI (r1v5 android.database.Cursor) = (r1v4 android.database.Cursor), (r1v6 android.database.Cursor) binds: [B:52:0x0090, B:47:0x0087] A[DONT_GENERATE, DONT_INLINE]
  0x0093: PHI (r7v2 java.lang.String) = (r7v1 java.lang.String), (r7v16 java.lang.String) binds: [B:52:0x0090, B:47:0x0087] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    public static String a(Context context, Uri uri) {
        Cursor cursorQuery;
        String string;
        boolean z10;
        int columnIndex;
        int iI0;
        f.f(context, "context");
        if (uri == null) {
            return "";
        }
        String strSubstring = null;
        if (i.W(uri.getScheme(), "content", false)) {
            try {
                cursorQuery = context.getContentResolver().query(uri, null, null, null, null);
                if (cursorQuery != null) {
                    try {
                        if (cursorQuery.moveToFirst()) {
                            int columnIndex2 = cursorQuery.getColumnIndex("_display_name");
                            string = columnIndex2 != -1 ? cursorQuery.getString(columnIndex2) : null;
                            if (string != null) {
                                try {
                                    z10 = string.length() == 0;
                                    if (z10) {
                                        string = s4.b.d(context, uri, "_display_name");
                                    }
                                    if (string != null || string.length() == 0) {
                                        columnIndex = cursorQuery.getColumnIndex("_data");
                                        if (columnIndex != -1) {
                                            string = cursorQuery.getString(columnIndex);
                                        }
                                        if (string == null) {
                                            iI0 = -1;
                                        } else {
                                            iI0 = j.i0(string, '/');
                                        }
                                        if (iI0 != -1) {
                                            if (string == null) {
                                                string = null;
                                            } else {
                                                String strSubstring2 = string.substring(iI0 + 1);
                                                f.e(strSubstring2, "(this as java.lang.String).substring(startIndex)");
                                                string = strSubstring2;
                                            }
                                        }
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    try {
                                        th.printStackTrace();
                                        if (cursorQuery != null) {
                                            try {
                                                cursorQuery.close();
                                            } catch (Throwable th3) {
                                                th3.printStackTrace();
                                            }
                                        }
                                    } catch (Throwable th4) {
                                        if (cursorQuery != null) {
                                            try {
                                                cursorQuery.close();
                                            } catch (Throwable th5) {
                                                th5.printStackTrace();
                                            }
                                        }
                                        throw th4;
                                    }
                                }
                            } else {
                                if (z10) {
                                    string = s4.b.d(context, uri, "_display_name");
                                }
                                if (string != null || string.length() == 0) {
                                    columnIndex = cursorQuery.getColumnIndex("_data");
                                    if (columnIndex != -1) {
                                        string = cursorQuery.getString(columnIndex);
                                    }
                                    if (string == null) {
                                        iI0 = -1;
                                    } else {
                                        iI0 = j.i0(string, '/');
                                    }
                                    if (iI0 != -1) {
                                        if (string == null) {
                                            string = null;
                                        } else {
                                            String strSubstring3 = string.substring(iI0 + 1);
                                            f.e(strSubstring3, "(this as java.lang.String).substring(startIndex)");
                                            string = strSubstring3;
                                        }
                                    }
                                }
                            }
                        } else {
                            string = null;
                        }
                    } catch (Throwable th6) {
                        th = th6;
                        string = null;
                    }
                } else {
                    string = null;
                }
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
            } catch (Throwable th7) {
                th = th7;
                cursorQuery = null;
                string = null;
            }
        } else {
            string = null;
        }
        if (string != null) {
            return string;
        }
        String path = uri.getPath();
        int iI1 = path == null ? -1 : j.i0(path, '/');
        if (iI1 == -1) {
            return path;
        }
        if (path != null) {
            strSubstring = path.substring(iI1 + 1);
            f.e(strSubstring, "(this as java.lang.String).substring(startIndex)");
        }
        return strSubstring;
    }

    public static int b(String fileName) {
        f.f(fileName, "fileName");
        if (i.Y(fileName)) {
            return -1;
        }
        if (f.a(fileName, ".") || f.a(fileName, "..")) {
            return -2;
        }
        int i10 = 0;
        List listN = fd.b.N('\"', '*', '/', ':', '<', '>', '?', '\\', '|', (char) 127);
        char[] charArray = fileName.toCharArray();
        f.e(charArray, "(this as java.lang.String).toCharArray()");
        int length = charArray.length;
        while (i10 < length) {
            char c4 = charArray[i10];
            i10++;
            if (listN.contains(Character.valueOf(c4))) {
                return -4;
            }
        }
        Charset UTF_8 = StandardCharsets.UTF_8;
        f.e(UTF_8, "UTF_8");
        byte[] bytes = fileName.getBytes(UTF_8);
        f.e(bytes, "(this as java.lang.String).getBytes(charset)");
        return bytes.length > 255 ? -3 : 1;
    }

    public static boolean c(File file, String newName) {
        File parentFile;
        f.f(newName, "newName");
        return file.exists() && (parentFile = file.getParentFile()) != null && new File(parentFile, newName).exists();
    }

    public static boolean d(Uri uri) {
        return uri != null && i.W(uri.getScheme(), "content", false);
    }

    public static Object e(File file, String str, kotlin.coroutines.c cVar) {
        Object objW = fd.b.W(a0.f13540b, new FileUtil$writeStringToFile$2(file, str, null), cVar);
        return objW == CoroutineSingletons.COROUTINE_SUSPENDED ? objW : eh.d.f10775a;
    }
}
