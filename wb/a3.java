package wb;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextUtils;
import com.google.android.gms.measurement.internal.zzah;
import java.math.BigInteger;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;

/* JADX INFO: loaded from: classes2.dex */
public final class a3 extends n3 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f17851c;
    public String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f17852e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f17853f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f17854g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f17855h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public List f17856i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f17857j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f17858k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f17859l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public String f17860m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public String f17861n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public long f17862o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public String f17863p;

    public a3(l4 l4Var, long j10) {
        super(l4Var);
        this.f17862o = 0L;
        this.f17863p = null;
        this.f17855h = j10;
    }

    @Override // wb.n3
    public final boolean f() {
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x01de  */
    /* JADX WARN: Code duplicated, block: B:104:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:106:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:117:0x0189 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:121:0x01de A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:86:0x0199  */
    /* JADX WARN: Code duplicated, block: B:87:0x019a A[Catch: NotFoundException -> 0x019f, TRY_LEAVE, TryCatch #4 {NotFoundException -> 0x019f, blocks: (B:84:0x0189, B:87:0x019a), top: B:117:0x0189 }] */
    /* JADX WARN: Code duplicated, block: B:93:0x01af  */
    /* JADX WARN: Code duplicated, block: B:95:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:96:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:99:0x01ca  */
    @EnsuresNonNull({"appId", "appStore", "appName", "gmpAppId", "gaAppId"})
    public final void g() {
        String str;
        String str2;
        g3 g3Var;
        Integer numValueOf;
        String[] stringArray;
        Iterator it;
        String str3;
        k7 k7Var;
        String string;
        l4 l4Var = this.f18367a;
        Context context = l4Var.f18124a;
        String strA = l4Var.f18141s;
        String packageName = context.getPackageName();
        Context context2 = l4Var.f18124a;
        PackageManager packageManager = context2.getPackageManager();
        i3 i3Var = l4Var.f18131i;
        String str4 = "Unknown";
        int i10 = Integer.MIN_VALUE;
        String str5 = "";
        String installerPackageName = "unknown";
        if (packageManager == null) {
            l4.g(i3Var);
            i3Var.f18035f.b(i3.l(packageName), "PackageManager is null, app identity information might be inaccurate. appId");
        } else {
            try {
                installerPackageName = packageManager.getInstallerPackageName(packageName);
            } catch (IllegalArgumentException unused) {
                l4.g(i3Var);
                i3Var.f18035f.b(i3.l(packageName), "Error retrieving app installer package name. appId");
            }
            if (installerPackageName == null) {
                installerPackageName = "manual_install";
            } else if ("com.android.vending".equals(installerPackageName)) {
                installerPackageName = "";
            }
            try {
                PackageInfo packageInfo = packageManager.getPackageInfo(context2.getPackageName(), 0);
                if (packageInfo != null) {
                    CharSequence applicationLabel = packageManager.getApplicationLabel(packageInfo.applicationInfo);
                    String string2 = !TextUtils.isEmpty(applicationLabel) ? applicationLabel.toString() : "Unknown";
                    try {
                        str4 = packageInfo.versionName;
                        i10 = packageInfo.versionCode;
                    } catch (PackageManager.NameNotFoundException unused2) {
                        str = str4;
                        str4 = string2;
                        l4.g(i3Var);
                        i3Var.f18035f.c(i3.l(packageName), "Error retrieving package info. appId, appName", str4);
                        str4 = str;
                    }
                }
            } catch (PackageManager.NameNotFoundException unused3) {
                str = "Unknown";
            }
        }
        this.f17851c = packageName;
        this.f17853f = installerPackageName;
        this.d = str4;
        this.f17852e = i10;
        this.f17854g = 0L;
        String str6 = l4Var.f18125b;
        boolean z10 = !TextUtils.isEmpty(str6) && "am".equals(l4Var.f18126c);
        int iH = l4Var.h();
        switch (iH) {
            case 0:
                l4.g(i3Var);
                str2 = "App measurement collection enabled";
                g3Var = i3Var.f18043n;
                break;
            case 1:
                l4.g(i3Var);
                str2 = "App measurement deactivated via the manifest";
                g3Var = i3Var.f18041l;
                break;
            case 2:
                l4.g(i3Var);
                str2 = "App measurement deactivated via the init parameters";
                g3Var = i3Var.f18043n;
                break;
            case 3:
                l4.g(i3Var);
                str2 = "App measurement disabled by setAnalyticsCollectionEnabled(false)";
                g3Var = i3Var.f18041l;
                break;
            case 4:
                l4.g(i3Var);
                str2 = "App measurement disabled via the manifest";
                g3Var = i3Var.f18041l;
                break;
            case 5:
                l4.g(i3Var);
                str2 = "App measurement disabled via the init parameters";
                g3Var = i3Var.f18043n;
                break;
            case 6:
                l4.g(i3Var);
                str2 = "App measurement deactivated via resources. This method is being deprecated. Please refer to https://firebase.google.com/support/guides/disable-analytics";
                g3Var = i3Var.f18040k;
                break;
            case 7:
                l4.g(i3Var);
                str2 = "App measurement disabled via the global data collection setting";
                g3Var = i3Var.f18041l;
                break;
            default:
                l4.g(i3Var);
                str2 = "App measurement disabled due to denied storage consent";
                g3Var = i3Var.f18041l;
                break;
        }
        g3Var.a(str2);
        this.f17859l = "";
        this.f17860m = "";
        if (z10) {
            this.f17860m = str6;
        }
        List listAsList = null;
        try {
            String strU0 = a.m.U0(context2, strA);
            if (!TextUtils.isEmpty(strU0)) {
                str5 = strU0;
            }
            this.f17859l = str5;
            if (!TextUtils.isEmpty(strU0)) {
                com.google.android.gms.common.internal.l.h(context2);
                Resources resources = context2.getResources();
                if (TextUtils.isEmpty(strA)) {
                    strA = g4.a(context2);
                }
                int identifier = resources.getIdentifier("admob_app_id", "string", strA);
                if (identifier == 0) {
                    string = null;
                } else {
                    try {
                        string = resources.getString(identifier);
                    } catch (Resources.NotFoundException unused4) {
                        string = null;
                    }
                }
                this.f17860m = string;
            }
            if (iH == 0) {
                l4.g(i3Var);
                i3Var.f18043n.c(this.f17851c, "App measurement enabled for app package, google app id", TextUtils.isEmpty(this.f17859l) ? this.f17860m : this.f17859l);
            }
        } catch (IllegalStateException e4) {
            l4.g(i3Var);
            i3Var.f18035f.c(i3.l(packageName), "Fetching Google App Id failed with exception. appId", e4);
        }
        this.f17856i = null;
        f fVar = l4Var.f18129g;
        fVar.getClass();
        com.google.android.gms.common.internal.l.e("analytics.safelisted_events");
        Bundle bundleI = fVar.i();
        l4 l4Var2 = fVar.f18367a;
        if (bundleI != null) {
            if (bundleI.containsKey("analytics.safelisted_events")) {
                numValueOf = Integer.valueOf(bundleI.getInt("analytics.safelisted_events"));
            }
            if (numValueOf != null) {
                try {
                    stringArray = l4Var2.f18124a.getResources().getStringArray(numValueOf.intValue());
                    if (stringArray == null) {
                        listAsList = Arrays.asList(stringArray);
                    }
                } catch (Resources.NotFoundException e10) {
                    i3 i3Var2 = l4Var2.f18131i;
                    l4.g(i3Var2);
                    i3Var2.f18035f.b(e10, "Failed to load string array from metadata: resource not found");
                }
            }
            if (listAsList != null) {
                this.f17856i = listAsList;
            } else if (listAsList.isEmpty()) {
                l4.g(i3Var);
                i3Var.f18040k.a("Safelisted event list is empty. Ignoring");
            } else {
                it = listAsList.iterator();
                do {
                    if (it.hasNext()) {
                        str3 = (String) it.next();
                        k7Var = l4Var.f18134l;
                        l4.e(k7Var);
                    } else {
                        this.f17856i = listAsList;
                    }
                } while (k7Var.J("safelisted event", str3));
            }
            if (packageManager != null) {
                this.f17858k = rb.a.M(context2) ? 1 : 0;
            } else {
                this.f17858k = 0;
            }
        }
        i3 i3Var3 = l4Var2.f18131i;
        l4.g(i3Var3);
        i3Var3.f18035f.a("Failed to load metadata: Metadata bundle is null");
        numValueOf = null;
        if (numValueOf != null) {
            stringArray = l4Var2.f18124a.getResources().getStringArray(numValueOf.intValue());
            if (stringArray == null) {
                listAsList = Arrays.asList(stringArray);
            }
        }
        if (listAsList != null) {
            this.f17856i = listAsList;
        } else if (listAsList.isEmpty()) {
            l4.g(i3Var);
            i3Var.f18040k.a("Safelisted event list is empty. Ignoring");
        } else {
            it = listAsList.iterator();
            do {
                if (it.hasNext()) {
                    str3 = (String) it.next();
                    k7Var = l4Var.f18134l;
                    l4.e(k7Var);
                } else {
                    this.f17856i = listAsList;
                }
            } while (k7Var.J("safelisted event", str3));
        }
        if (packageManager != null) {
            this.f17858k = rb.a.M(context2) ? 1 : 0;
        } else {
            this.f17858k = 0;
        }
    }

    public final String h() {
        c();
        com.google.android.gms.common.internal.l.h(this.f17851c);
        return this.f17851c;
    }

    public final String i() {
        b();
        c();
        com.google.android.gms.common.internal.l.h(this.f17859l);
        return this.f17859l;
    }

    public final void j() {
        String str;
        b();
        l4 l4Var = this.f18367a;
        w3 w3Var = l4Var.f18130h;
        l4.e(w3Var);
        boolean zF = w3Var.i().f(zzah.ANALYTICS_STORAGE);
        i3 i3Var = l4Var.f18131i;
        if (zF) {
            byte[] bArr = new byte[16];
            k7 k7Var = l4Var.f18134l;
            l4.e(k7Var);
            k7Var.l().nextBytes(bArr);
            str = String.format(Locale.US, "%032x", new BigInteger(1, bArr));
        } else {
            l4.g(i3Var);
            i3Var.f18042m.a("Analytics Storage consent is not granted");
            str = null;
        }
        l4.g(i3Var);
        Object[] objArr = new Object[1];
        objArr[0] = str == null ? "null" : "not null";
        i3Var.f18042m.a(String.format("Resetting session stitching token to %s", objArr));
        this.f17861n = str;
        l4Var.f18136n.getClass();
        this.f17862o = System.currentTimeMillis();
    }
}
