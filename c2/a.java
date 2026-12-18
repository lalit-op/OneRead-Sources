package c2;

import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import com.google.android.gms.ads.nonagon.signalgeneration.v;
import com.google.android.gms.internal.ads.zzaks;
import com.google.android.gms.internal.ads.zzakx;
import com.google.android.gms.internal.ads.zzbza;
import com.google.android.gms.internal.ads.zzbzs;
import com.google.android.gms.internal.ads.zzfuf;
import com.google.android.gms.internal.measurement.zzr;
import com.google.firebase.crashlytics.internal.common.CommonUtils;
import java.io.File;
import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import u9.a0;
import va.q;
import wb.f4;
import wb.g3;
import wb.i3;
import wb.j7;
import wb.l4;
import wb.m5;
import zb.j;

/* JADX INFO: loaded from: classes.dex */
public final class a implements a0, ua.a, zzaks, zzfuf, zzr, j7, zb.a, ud.b, vd.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f4824a;

    public a(int i10) {
        if (i10 != 8) {
            this.f4824a = new ArrayList();
        }
    }

    public static String q(Bundle bundle, String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        for (String str2 : bundle.keySet()) {
            jSONObject2.put(str2, bundle.get(str2));
        }
        jSONObject.put("name", str);
        jSONObject.put("parameters", jSONObject2);
        return jSONObject.toString();
    }

    @Override // u9.a0
    public final long a() {
        long jMin = Long.MAX_VALUE;
        for (a0 a0Var : (a0[]) this.f4824a) {
            long jA = a0Var.a();
            if (jA != Long.MIN_VALUE) {
                jMin = Math.min(jMin, jA);
            }
        }
        if (jMin == Long.MAX_VALUE) {
            return Long.MIN_VALUE;
        }
        return jMin;
    }

    @Override // u9.a0
    public final boolean b(long j10) {
        boolean zB;
        boolean z10 = false;
        do {
            long jA = a();
            if (jA == Long.MIN_VALUE) {
                break;
            }
            zB = false;
            for (a0 a0Var : (a0[]) this.f4824a) {
                long jA2 = a0Var.a();
                boolean z11 = jA2 != Long.MIN_VALUE && jA2 <= j10;
                if (jA2 == jA || z11) {
                    zB |= a0Var.b(j10);
                }
            }
            z10 |= zB;
        } while (zB);
        return z10;
    }

    @Override // u9.a0
    public final boolean c() {
        for (a0 a0Var : (a0[]) this.f4824a) {
            if (a0Var.c()) {
                return true;
            }
        }
        return false;
    }

    @Override // u9.a0
    public final long d() {
        long jMin = Long.MAX_VALUE;
        for (a0 a0Var : (a0[]) this.f4824a) {
            long jD = a0Var.d();
            if (jD != Long.MIN_VALUE) {
                jMin = Math.min(jMin, jD);
            }
        }
        if (jMin == Long.MAX_VALUE) {
            return Long.MIN_VALUE;
        }
        return jMin;
    }

    @Override // u9.a0
    public final void e(long j10) {
        for (a0 a0Var : (a0[]) this.f4824a) {
            a0Var.e(j10);
        }
    }

    @Override // wb.j7
    public final void f(Bundle bundle, String str) {
        if (!TextUtils.isEmpty(str)) {
            ((m5) this.f4824a).getClass();
            throw new IllegalStateException("Unexpected call on client side");
        }
        m5 m5Var = (m5) this.f4824a;
        m5Var.f18367a.f18136n.getClass();
        m5Var.i("auto", "_err", bundle, true, true, System.currentTimeMillis());
    }

    @Override // vd.b
    public final void g(vd.a aVar) {
        this.f4824a = aVar;
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", "Registered Firebase Analytics event receiver for breadcrumbs", null);
        }
    }

    @Override // ud.b
    public final void h(Bundle bundle, String str) {
        vd.a aVar = (vd.a) this.f4824a;
        if (aVar != null) {
            try {
                aVar.a("$A$:" + q(bundle, str));
            } catch (JSONException unused) {
                Log.w("FirebaseCrashlytics", "Unable to serialize Firebase Analytics event to breadcrumb.", null);
            }
        }
    }

    public final JSONObject m() throws Throwable {
        FileInputStream fileInputStream;
        JSONObject jSONObject;
        FileInputStream fileInputStream2 = null;
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", "Checking for cached settings...", null);
        }
        try {
            File file = (File) this.f4824a;
            if (file.exists()) {
                fileInputStream = new FileInputStream(file);
                try {
                    try {
                        jSONObject = new JSONObject(CommonUtils.l(fileInputStream));
                        fileInputStream2 = fileInputStream;
                    } catch (Throwable th2) {
                        th = th2;
                        fileInputStream2 = fileInputStream;
                        CommonUtils.a(fileInputStream2, "Error while closing settings cache file.");
                        throw th;
                    }
                } catch (Exception e4) {
                    e = e4;
                    Log.e("FirebaseCrashlytics", "Failed to fetch cached settings", e);
                    CommonUtils.a(fileInputStream, "Error while closing settings cache file.");
                    return null;
                }
            } else {
                if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                    Log.v("FirebaseCrashlytics", "Settings file does not exist.", null);
                }
                jSONObject = null;
            }
            CommonUtils.a(fileInputStream2, "Error while closing settings cache file.");
            return jSONObject;
        } catch (Exception e10) {
            e = e10;
            fileInputStream = null;
        } catch (Throwable th3) {
            th = th3;
            CommonUtils.a(fileInputStream2, "Error while closing settings cache file.");
            throw th;
        }
    }

    @Override // zb.a
    public final /* bridge */ /* synthetic */ Object then(zb.g gVar) {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll((Collection) this.f4824a);
        return j.e(arrayList);
    }

    @Override // com.google.android.gms.internal.measurement.zzr
    public final void zza(int i10, String str, List list, boolean z10, boolean z11) {
        g3 g3Var;
        int i11 = i10 - 1;
        if (i11 == 0) {
            i3 i3Var = ((f4) this.f4824a).f18367a.f18131i;
            l4.g(i3Var);
            g3Var = i3Var.f18042m;
        } else if (i11 == 1) {
            l4 l4Var = ((f4) this.f4824a).f18367a;
            if (z10) {
                i3 i3Var2 = l4Var.f18131i;
                l4.g(i3Var2);
                g3Var = i3Var2.f18036g;
            } else if (z11) {
                i3 i3Var3 = l4Var.f18131i;
                l4.g(i3Var3);
                g3Var = i3Var3.f18035f;
            } else {
                i3 i3Var4 = l4Var.f18131i;
                l4.g(i3Var4);
                g3Var = i3Var4.f18037h;
            }
        } else if (i11 == 3) {
            i3 i3Var5 = ((f4) this.f4824a).f18367a.f18131i;
            l4.g(i3Var5);
            g3Var = i3Var5.f18043n;
        } else if (i11 != 4) {
            i3 i3Var6 = ((f4) this.f4824a).f18367a.f18131i;
            l4.g(i3Var6);
            g3Var = i3Var6.f18041l;
        } else {
            l4 l4Var2 = ((f4) this.f4824a).f18367a;
            if (z10) {
                i3 i3Var7 = l4Var2.f18131i;
                l4.g(i3Var7);
                g3Var = i3Var7.f18039j;
            } else if (z11) {
                i3 i3Var8 = l4Var2.f18131i;
                l4.g(i3Var8);
                g3Var = i3Var8.f18038i;
            } else {
                i3 i3Var9 = l4Var2.f18131i;
                l4.g(i3Var9);
                g3Var = i3Var9.f18040k;
            }
        }
        int size = list.size();
        if (size == 1) {
            g3Var.b(list.get(0), str);
            return;
        }
        if (size == 2) {
            g3Var.c(list.get(0), str, list.get(1));
        } else if (size != 3) {
            g3Var.a(str);
        } else {
            g3Var.d(str, list.get(0), list.get(1), list.get(2));
        }
    }

    @Override // com.google.android.gms.internal.ads.zzaks
    public final void zza(zzakx zzakxVar) {
        ((zzbzs) this.f4824a).zze(zzakxVar);
    }

    @Override // com.google.android.gms.internal.ads.zzfuf
    public final /* synthetic */ void zzb(Object obj) {
        zzbza.zze("Initialized webview successfully for SDKCore.");
    }

    public a(be.d dVar) {
        this.f4824a = new File(dVar.f4785b, "com.crashlytics.settings.json");
    }

    public /* synthetic */ a(Object obj) {
        this.f4824a = obj;
    }

    @Override // com.google.android.gms.internal.ads.zzfuf
    public final void zza(Throwable th2) {
        q.B.f17163g.zzu(th2, "SignalGeneratorImpl.initializeWebViewForSignalCollection");
        com.google.android.gms.ads.nonagon.signalgeneration.c cVar = (com.google.android.gms.ads.nonagon.signalgeneration.c) this.f4824a;
        v.c(cVar.f7111m, cVar.f7103e, "sgf", new Pair("sgf_reason", th2.getMessage()));
        zzbza.zzh("Failed to initialize webview for loading SDKCore. ", th2);
    }
}
