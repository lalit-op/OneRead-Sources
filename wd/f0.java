package wd;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import androidx.appcompat.widget.wps.fc.openxml4j.opc.PackagingURIHelper;
import java.util.Locale;
import java.util.UUID;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes2.dex */
public final class f0 implements g0 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Pattern f18564g = Pattern.compile("[^\\p{Alnum}]");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final String f18565h = Pattern.quote(PackagingURIHelper.FORWARD_SLASH_STRING);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k2.c f18566a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f18567b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f18568c;
    public final ne.d d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a0 f18569e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f18570f;

    public f0(Context context, String str, ne.d dVar, a0 a0Var) {
        if (str == null) {
            throw new IllegalArgumentException("appIdentifier must not be null");
        }
        this.f18567b = context;
        this.f18568c = str;
        this.d = dVar;
        this.f18569e = a0Var;
        this.f18566a = new k2.c();
    }

    public static String b() {
        return "SYN_" + UUID.randomUUID().toString();
    }

    public final synchronized String a(SharedPreferences sharedPreferences, String str) {
        String lowerCase;
        String string = UUID.randomUUID().toString();
        lowerCase = string == null ? null : f18564g.matcher(string).replaceAll("").toLowerCase(Locale.US);
        String str2 = "Created new Crashlytics installation ID: " + lowerCase + " for FID: " + str;
        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", str2, null);
        }
        sharedPreferences.edit().putString("crashlytics.installation.id", lowerCase).putString("firebase.installation.id", str).apply();
        return lowerCase;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00b5 A[Catch: all -> 0x00e5, TryCatch #1 {, blocks: (B:4:0x0007, B:8:0x000d, B:10:0x0019, B:11:0x001e, B:13:0x0041, B:14:0x0046, B:16:0x004e, B:17:0x0054, B:21:0x0064, B:23:0x0078, B:26:0x0081, B:28:0x0087, B:31:0x008f, B:40:0x00b1, B:42:0x00b5, B:43:0x00c6, B:45:0x00dc, B:46:0x00e1, B:32:0x0094, B:20:0x005c, B:34:0x009b, B:39:0x00a9), top: B:54:0x0007, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x00dc A[Catch: all -> 0x00e5, TryCatch #1 {, blocks: (B:4:0x0007, B:8:0x000d, B:10:0x0019, B:11:0x001e, B:13:0x0041, B:14:0x0046, B:16:0x004e, B:17:0x0054, B:21:0x0064, B:23:0x0078, B:26:0x0081, B:28:0x0087, B:31:0x008f, B:40:0x00b1, B:42:0x00b5, B:43:0x00c6, B:45:0x00dc, B:46:0x00e1, B:32:0x0094, B:20:0x005c, B:34:0x009b, B:39:0x00a9), top: B:54:0x0007, inners: #0 }] */
    public final synchronized String c() {
        String strA;
        String str;
        String str2;
        String strB;
        String str3 = this.f18570f;
        if (str3 != null) {
            return str3;
        }
        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", "Determining Crashlytics installation ID...", null);
        }
        boolean z10 = false;
        SharedPreferences sharedPreferences = this.f18567b.getSharedPreferences("com.google.firebase.crashlytics", 0);
        String string = sharedPreferences.getString("firebase.installation.id", null);
        String str4 = "Cached Firebase Installation ID: " + string;
        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", str4, null);
        }
        if (!this.f18569e.b()) {
            if (string != null && string.startsWith("SYN_")) {
                z10 = true;
            }
            if (z10) {
                str = "crashlytics.installation.id";
                strA = sharedPreferences.getString(str, null);
            } else {
                strA = a(sharedPreferences, b());
            }
            this.f18570f = strA;
            if (strA == null) {
                Log.w("FirebaseCrashlytics", "Unable to determine Crashlytics Install Id, creating a new one.", null);
                this.f18570f = a(sharedPreferences, b());
            }
            str2 = "Crashlytics installation ID: " + this.f18570f;
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", str2, null);
            }
            return this.f18570f;
        }
        try {
            strB = (String) j0.a(this.d.getId());
        } catch (Exception e4) {
            Log.w("FirebaseCrashlytics", "Failed to retrieve Firebase Installations ID.", e4);
            strB = null;
        }
        String str5 = "Fetched Firebase Installation ID: " + strB;
        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", str5, null);
        }
        if (strB == null) {
            strB = string == null ? b() : string;
        }
        if (strB.equals(string)) {
            str = "crashlytics.installation.id";
            strA = sharedPreferences.getString(str, null);
        } else {
            strA = a(sharedPreferences, strB);
        }
        this.f18570f = strA;
        if (strA == null) {
            Log.w("FirebaseCrashlytics", "Unable to determine Crashlytics Install Id, creating a new one.", null);
            this.f18570f = a(sharedPreferences, b());
        }
        str2 = "Crashlytics installation ID: " + this.f18570f;
        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", str2, null);
        }
        return this.f18570f;
        throw th;
    }

    public final String d() {
        String str;
        k2.c cVar = this.f18566a;
        Context context = this.f18567b;
        synchronized (cVar) {
            if (((String) cVar.f13208a) == null) {
                String installerPackageName = context.getPackageManager().getInstallerPackageName(context.getPackageName());
                if (installerPackageName == null) {
                    installerPackageName = "";
                }
                cVar.f13208a = installerPackageName;
            }
            str = "".equals((String) cVar.f13208a) ? null : (String) cVar.f13208a;
        }
        return str;
    }
}
