package xa;

import android.content.Context;
import android.text.TextUtils;
import com.google.android.gms.internal.ads.zzbar;
import com.google.android.gms.internal.ads.zzbzn;
import com.google.android.gms.internal.ads.zzcei;
import com.google.android.gms.internal.ads.zzflp;
import com.google.android.gms.internal.ads.zzflq;
import com.google.android.gms.internal.ads.zzflz;
import com.google.android.gms.internal.ads.zzfmd;
import com.google.android.gms.internal.ads.zzfme;
import com.google.android.gms.internal.ads.zzfmy;
import java.util.HashMap;
import wa.u;
import ya.x0;

/* JADX INFO: loaded from: classes.dex */
public final class o {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public f3.p f18766f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public zzcei f18764c = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f18765e = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f18762a = null;
    public zzflp d = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f18763b = null;

    public final void a(String str) {
        zzbzn.zze.execute(new n(this, str, new HashMap()));
    }

    public final void b(String str, String str2) {
        x0.a(str);
        if (this.f18764c != null) {
            HashMap map = new HashMap();
            map.put("message", str);
            map.put("action", str2);
            zzbzn.zze.execute(new n(this, "onError", map));
        }
    }

    public final void c(zzcei zzceiVar, zzflz zzflzVar) {
        String str;
        String str2;
        if (zzceiVar == null) {
            str = "adWebview missing";
            str2 = "onLMDShow";
        } else {
            this.f18764c = zzceiVar;
            if (this.f18765e || d(zzceiVar.getContext())) {
                if (((Boolean) u.d.f17802c.zzb(zzbar.zzjD)).booleanValue()) {
                    this.f18763b = zzflzVar.zzg();
                }
                if (this.f18766f == null) {
                    this.f18766f = new f3.p(this, 3);
                }
                zzflp zzflpVar = this.d;
                if (zzflpVar != null) {
                    zzflpVar.zzd(zzflzVar, this.f18766f);
                    return;
                }
                return;
            }
            str = "LMDOverlay not bound";
            str2 = "on_play_store_bind";
        }
        b(str, str2);
    }

    public final synchronized boolean d(Context context) {
        if (!zzfmy.zza(context)) {
            return false;
        }
        try {
            this.d = zzflq.zza(context);
        } catch (NullPointerException e4) {
            x0.a("Error connecting LMD Overlay service");
            va.q.B.f17163g.zzu(e4, "LastMileDeliveryOverlay.bindLastMileDeliveryService");
        }
        if (this.d == null) {
            this.f18765e = false;
            return false;
        }
        if (this.f18766f == null) {
            this.f18766f = new f3.p(this, 3);
        }
        this.f18765e = true;
        return true;
    }

    public final zzfme e() {
        zzfmd zzfmdVarZzc = zzfme.zzc();
        if (!((Boolean) u.d.f17802c.zzb(zzbar.zzjD)).booleanValue() || TextUtils.isEmpty(this.f18763b)) {
            String str = this.f18762a;
            if (str != null) {
                zzfmdVarZzc.zzb(str);
            } else {
                b("Missing session token and/or appId", "onLMDupdate");
            }
        } else {
            zzfmdVarZzc.zza(this.f18763b);
        }
        return zzfmdVarZzc.zzc();
    }
}
