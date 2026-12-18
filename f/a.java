package f;

import alldocumentreader.office.viewer.filereader.utils.d;
import alldocumentreader.office.viewer.filereader.viewer.pdf.PdfEditActivity;
import android.content.ContentValues;
import android.content.Context;
import android.media.MediaScannerConnection;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.util.Log;
import fd.b;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f10830a = b.t("BWwhcgFhKWVy", "lEJIlE6f");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f10831b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f10832c;
    public static a d;

    static {
        b.t("MW8WeQ==", "b6RffJH8");
        b.t("Fm8Ncw==", "FeJrSJE7");
        f10832c = b.t("BXA9bA1jLHRZbyMvJGRm", "YmiV1Fwt");
        b.t("N28BdBZuODofLw==", "7OTosLWu");
        f10831b = Environment.DIRECTORY_DOCUMENTS;
    }

    public static boolean a(Context context, String str, String str2) {
        try {
            File file = new File(str);
            if (!file.exists()) {
                Log.e(b.t("B289eSJpIWU=", "NPEFiBVJ"), b.t("EW8eeSNpNmVqIFhvP2QuaV9lEm4sdG1lGWkBdC4=", "arCnglXs"));
                return false;
            }
            if (!file.isFile()) {
                Log.e(b.t("B289eSJpIWU=", "zbrBvVXv"), b.t("B289eSJpIWUKIG1vOGQMaQpldm4tdFNmAWwzLg==", "v4dnhVAc"));
                return false;
            }
            if (!file.canRead()) {
                Log.e(b.t("B289eSJpIWU=", "nx3NddAB"), b.t("EW8eeSNpNmVqIFhvP2QuaV9lEmMibiNvFiABZQBkLg==", "bsa9js4K"));
                return false;
            }
            InputStream inputStreamA = alldocumentreader.office.viewer.filereader.utils.a.a(context, new File(str));
            OutputStream outputStreamB = alldocumentreader.office.viewer.filereader.utils.a.b(context, new File(str2));
            byte[] bArr = new byte[1024];
            while (true) {
                int i10 = inputStreamA.read(bArr);
                if (-1 == i10) {
                    inputStreamA.close();
                    outputStreamB.flush();
                    outputStreamB.close();
                    return true;
                }
                outputStreamB.write(bArr, 0, i10);
            }
        } catch (Exception e4) {
            e4.printStackTrace();
            return false;
        }
    }

    public static String b(Context context) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(context.getFilesDir());
        String str = File.separator;
        sb2.append(str);
        return d.e(sb2, f10830a, str);
    }

    public static String c() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(Environment.getExternalStoragePublicDirectory(f10831b).toString());
        String str = File.separator;
        sb2.append(str);
        return d.e(sb2, f10830a, str);
    }

    public static synchronized a d() {
        if (d == null) {
            d = new a();
        }
        return d;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:104:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:106:0x01d9 A[LOOP:0: B:105:0x01d7->B:106:0x01d9, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:114:0x01f2 A[Catch: Exception -> 0x01ee, TRY_LEAVE, TryCatch #1 {Exception -> 0x01ee, blocks: (B:110:0x01ea, B:114:0x01f2), top: B:120:0x01ea }] */
    /* JADX WARN: Code duplicated, block: B:118:0x01a0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:88:0x01ab A[Catch: all -> 0x018f, Exception -> 0x01af, TRY_LEAVE, TryCatch #0 {Exception -> 0x01af, blocks: (B:86:0x01a0, B:88:0x01ab), top: B:118:0x01a0, outer: #7 }] */
    /* JADX WARN: Code duplicated, block: B:93:0x01b5 A[Catch: Exception -> 0x018a, TRY_ENTER, TryCatch #3 {Exception -> 0x018a, blocks: (B:66:0x0178, B:95:0x01ba, B:73:0x0186, B:93:0x01b5), top: B:123:0x0027 }] */
    /* JADX WARN: Code duplicated, block: B:95:0x01ba A[Catch: Exception -> 0x018a, PHI: r13
  0x01ba: PHI (r13v11 ??) = (r13v8 ??), (r13v9 ??), (r13v10 ??), (r13v17 ??) binds: [B:67:0x017b, B:77:0x018c, B:94:0x01b8, B:54:0x0164] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #3 {Exception -> 0x018a, blocks: (B:66:0x0178, B:95:0x01ba, B:73:0x0186, B:93:0x01b5), top: B:123:0x0027 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v1, types: [java.lang.CharSequence, java.lang.String] */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v11, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r13v12 */
    /* JADX WARN: Type inference failed for: r13v13 */
    /* JADX WARN: Type inference failed for: r13v17, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r13v2, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r13v22 */
    /* JADX WARN: Type inference failed for: r13v27 */
    /* JADX WARN: Type inference failed for: r13v28 */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r13v7 */
    /* JADX WARN: Type inference failed for: r13v8 */
    /* JADX WARN: Type inference failed for: r13v9 */
    /* JADX WARN: Type inference failed for: r1v16, types: [android.content.ContentResolver] */
    /* JADX WARN: Type inference failed for: r1v20, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r1v23 */
    /* JADX WARN: Type inference failed for: r1v24 */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v10, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15, types: [java.io.FileInputStream, java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r2v16, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r2v9, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r4v2, types: [android.content.ContentValues] */
    public static String e(PdfEditActivity pdfEditActivity, File file, String str) {
        String absolutePath;
        int size;
        String[] strArr;
        File file2;
        ?? name;
        ?? r3;
        ArrayList arrayList = new ArrayList();
        Context applicationContext = pdfEditActivity.getApplicationContext();
        boolean zIsEmpty = TextUtils.isEmpty(str);
        String strE = f10830a;
        if (!zIsEmpty) {
            strE = d.e(a.a.h(strE), File.separator, str);
        }
        ?? r13 = f10832c;
        ?? name2 = file.getName();
        try {
            try {
                if (file.exists()) {
                    try {
                        int i10 = Build.VERSION.SDK_INT;
                        String str2 = f10831b;
                        try {
                            try {
                                if (i10 > 29) {
                                    ?? contentResolver = applicationContext.getContentResolver();
                                    ?? contentValues = new ContentValues();
                                    contentValues.put(b.t("LWQHcxVsO3kPbhltZQ==", "0ENApudv"), name2);
                                    contentValues.put(b.t("VGk8ZQd0EnBl", "6N9QXkZB"), r13);
                                    String strT = b.t("ImUdYR5pR2VvcCt0aA==", "miPqj17H");
                                    StringBuilder sb2 = new StringBuilder();
                                    sb2.append(str2);
                                    String str3 = File.separator;
                                    sb2.append(str3);
                                    sb2.append(strE);
                                    contentValues.put(strT, sb2.toString());
                                    Uri uriInsert = contentResolver.insert(TextUtils.equals(r13, r13) ? MediaStore.Files.getContentUri(b.t("Cng8ZR9uC2w=", "KNoHmjnv")) : MediaStore.Images.Media.EXTERNAL_CONTENT_URI, contentValues);
                                    if (uriInsert != null) {
                                        OutputStream outputStreamOpenOutputStream = contentResolver.openOutputStream(uriInsert);
                                        if (name2.isEmpty()) {
                                            StringBuilder sb3 = new StringBuilder();
                                            sb3.append(Environment.getExternalStoragePublicDirectory(str2).toString() + str3);
                                            sb3.append(strE);
                                            sb3.append(str3);
                                            r3 = sb3;
                                            name = file.getName();
                                        } else {
                                            StringBuilder sb4 = new StringBuilder();
                                            sb4.append(Environment.getExternalStoragePublicDirectory(str2).toString() + str3);
                                            sb4.append(strE);
                                            sb4.append(str3);
                                            r3 = sb4;
                                            name = name2;
                                        }
                                        r3.append(name);
                                        absolutePath = r3.toString();
                                        r13 = outputStreamOpenOutputStream;
                                    } else {
                                        r13 = 0;
                                        absolutePath = null;
                                    }
                                } else {
                                    String str4 = Environment.getExternalStoragePublicDirectory(str2).toString() + File.separator + strE;
                                    File file3 = new File(str4);
                                    if (!file3.exists()) {
                                        file3.mkdirs();
                                    }
                                    File file4 = name2.isEmpty() ? new File(str4, file.getName()) : new File(str4, (String) name2);
                                    FileOutputStream fileOutputStream = new FileOutputStream(file4);
                                    absolutePath = file4.getAbsolutePath();
                                    r13 = fileOutputStream;
                                }
                                if (r13 != 0) {
                                    try {
                                        name2 = new FileInputStream(file);
                                        try {
                                            byte[] bArr = new byte[8192];
                                            while (true) {
                                                int i11 = name2.read(bArr);
                                                if (i11 > 0) {
                                                    r13.write(bArr, 0, i11);
                                                } else {
                                                    try {
                                                        break;
                                                    } catch (Exception e4) {
                                                        e4.printStackTrace();
                                                    }
                                                }
                                            }
                                            name2.close();
                                            r13.close();
                                        } catch (Exception e10) {
                                            e = e10;
                                            e.printStackTrace();
                                            if (e.getClass() == IOException.class) {
                                                try {
                                                    file2 = new File(absolutePath);
                                                    if (file2.exists()) {
                                                        file2.delete();
                                                    }
                                                } catch (Exception e11) {
                                                    e11.printStackTrace();
                                                }
                                            }
                                            if (name2 != 0) {
                                                name2.close();
                                            }
                                            if (r13 != 0) {
                                                r13.close();
                                            }
                                            absolutePath = null;
                                        } catch (OutOfMemoryError e12) {
                                            e = e12;
                                            e.printStackTrace();
                                            if (name2 != 0) {
                                                name2.close();
                                            }
                                            if (r13 != 0) {
                                                r13.close();
                                            }
                                            absolutePath = null;
                                        } catch (Throwable th2) {
                                            th = th2;
                                            th.printStackTrace();
                                            if (name2 != 0) {
                                                name2.close();
                                            }
                                            if (r13 != 0) {
                                                r13.close();
                                            }
                                            absolutePath = null;
                                        }
                                    } catch (Exception e13) {
                                        e = e13;
                                        name2 = 0;
                                    }
                                } else {
                                    if (r13 != 0) {
                                        r13.close();
                                    }
                                    absolutePath = null;
                                }
                            } catch (OutOfMemoryError e14) {
                                e = e14;
                                name2 = 0;
                            } catch (Throwable th3) {
                                th = th3;
                                name2 = 0;
                            }
                        } catch (Exception e15) {
                            e = e15;
                            absolutePath = null;
                            name2 = 0;
                            e.printStackTrace();
                            if (e.getClass() == IOException.class) {
                                file2 = new File(absolutePath);
                                if (file2.exists()) {
                                    file2.delete();
                                }
                            }
                            if (name2 != 0) {
                                name2.close();
                            }
                            if (r13 != 0) {
                                r13.close();
                            }
                            absolutePath = null;
                            if (!TextUtils.isEmpty(absolutePath)) {
                                arrayList.add(absolutePath);
                            }
                            if (!arrayList.isEmpty()) {
                                size = arrayList.size();
                                strArr = new String[size];
                                for (int i12 = 0; i12 < size; i12++) {
                                    strArr[i12] = (String) arrayList.get(i12);
                                }
                                MediaScannerConnection.scanFile(pdfEditActivity, strArr, null, null);
                            }
                            return absolutePath;
                        }
                    } catch (Exception e16) {
                        e = e16;
                        r13 = 0;
                    } catch (OutOfMemoryError e17) {
                        e = e17;
                        r13 = 0;
                        name2 = 0;
                    } catch (Throwable th4) {
                        th = th4;
                        r13 = 0;
                        name2 = 0;
                    }
                } else {
                    absolutePath = null;
                }
            } catch (Throwable th5) {
                if (name2 != 0) {
                    try {
                        name2.close();
                        if (r13 != 0) {
                            r13.close();
                        }
                    } catch (Exception e18) {
                        e18.printStackTrace();
                        throw th5;
                    }
                } else if (r13 != 0) {
                    r13.close();
                }
                throw th5;
            }
        } catch (Exception e19) {
            e19.printStackTrace();
        }
        if (!TextUtils.isEmpty(absolutePath)) {
            arrayList.add(absolutePath);
        }
        if (!arrayList.isEmpty()) {
            size = arrayList.size();
            strArr = new String[size];
            while (i12 < size) {
                strArr[i12] = (String) arrayList.get(i12);
            }
            MediaScannerConnection.scanFile(pdfEditActivity, strArr, null, null);
        }
        return absolutePath;
    }
}
