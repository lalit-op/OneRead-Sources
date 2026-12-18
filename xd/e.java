package xd;

import android.util.Log;
import com.google.firebase.crashlytics.internal.common.CommonUtils;
import java.io.File;
import java.io.FileInputStream;
import java.nio.charset.Charset;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Charset f18779b = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final be.d f18780a;

    public e(be.d dVar) {
        this.f18780a = dVar;
    }

    public static HashMap a(String str) {
        JSONObject jSONObject = new JSONObject(str);
        HashMap map = new HashMap();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            String strOptString = null;
            if (!jSONObject.isNull(next)) {
                strOptString = jSONObject.optString(next, null);
            }
            map.put(next, strOptString);
        }
        return map;
    }

    public static void d(File file) {
        if (file.exists() && file.delete()) {
            Log.i("FirebaseCrashlytics", "Deleted corrupt file: " + file.getAbsolutePath(), null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0058  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [long] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v6, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r8v7 */
    public final Map<String, String> b(String str, boolean z10) throws Throwable {
        FileInputStream fileInputStream;
        Exception e4;
        be.d dVar = this.f18780a;
        File fileC = z10 ? dVar.c(str, "internal-keys") : dVar.c(str, "keys");
        if (fileC.exists()) {
            ?? length = fileC.length();
            if (length == 0) {
                d(fileC);
            } else {
                ?? r10 = 0;
                try {
                    try {
                        fileInputStream = new FileInputStream(fileC);
                        try {
                            HashMap mapA = a(CommonUtils.l(fileInputStream));
                            CommonUtils.a(fileInputStream, "Failed to close user metadata file.");
                            return mapA;
                        } catch (Exception e10) {
                            e4 = e10;
                            Log.w("FirebaseCrashlytics", "Error deserializing user metadata.", e4);
                            d(fileC);
                            CommonUtils.a(fileInputStream, "Failed to close user metadata file.");
                            return Collections.emptyMap();
                        }
                    } catch (Exception e11) {
                        fileInputStream = null;
                        e4 = e11;
                    } catch (Throwable th2) {
                        th = th2;
                        CommonUtils.a(r10, "Failed to close user metadata file.");
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    r10 = length;
                    CommonUtils.a(r10, "Failed to close user metadata file.");
                    throw th;
                }
            }
        } else {
            d(fileC);
        }
        return Collections.emptyMap();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v2, types: [int] */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.io.Closeable] */
    public final String c(String str) {
        FileInputStream fileInputStream;
        File fileC = this.f18780a.c(str, "user-data");
        ?? r10 = 0;
        if (fileC.exists()) {
            ?? r3 = (fileC.length() > 0L ? 1 : (fileC.length() == 0L ? 0 : -1));
            try {
                if (r3 != 0) {
                    try {
                        fileInputStream = new FileInputStream(fileC);
                        try {
                            JSONObject jSONObject = new JSONObject(CommonUtils.l(fileInputStream));
                            String strOptString = !jSONObject.isNull("userId") ? jSONObject.optString("userId", null) : null;
                            String str2 = "Loaded userId " + strOptString + " for session " + str;
                            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                                Log.d("FirebaseCrashlytics", str2, null);
                            }
                            CommonUtils.a(fileInputStream, "Failed to close user metadata file.");
                            return strOptString;
                        } catch (Exception e4) {
                            e = e4;
                            Log.w("FirebaseCrashlytics", "Error deserializing user metadata.", e);
                            d(fileC);
                            CommonUtils.a(fileInputStream, "Failed to close user metadata file.");
                            return null;
                        }
                    } catch (Exception e10) {
                        e = e10;
                        fileInputStream = null;
                    } catch (Throwable th2) {
                        th = th2;
                        CommonUtils.a(r10, "Failed to close user metadata file.");
                        throw th;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                r10 = r3;
            }
        }
        String strD = a.a.d("No userId set for session ", str);
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", strD, null);
        }
        d(fileC);
        return null;
    }
}
