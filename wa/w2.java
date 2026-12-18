package wa;

import android.content.Context;
import android.os.RemoteException;
import com.google.android.gms.ads.initialization.AdapterStatus$State;
import com.google.android.gms.internal.ads.zzbjl;
import com.google.android.gms.internal.ads.zzbjt;
import com.google.android.gms.internal.ads.zzbju;
import com.google.android.gms.internal.ads.zzbmy;
import com.google.android.gms.internal.ads.zzbza;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import javax.annotation.concurrent.GuardedBy;

/* JADX INFO: loaded from: classes.dex */
public final class w2 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @GuardedBy("InternalMobileAds.class")
    public static w2 f17809h;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @GuardedBy("settingManagerLock")
    public h1 f17814f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f17810a = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @GuardedBy("stateLock")
    public boolean f17812c = false;

    @GuardedBy("stateLock")
    public boolean d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f17813e = new Object();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public oa.p f17815g = new oa.p(-1, -1, null, new ArrayList());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @GuardedBy("stateLock")
    public final ArrayList f17811b = new ArrayList();

    public static w2 b() {
        w2 w2Var;
        synchronized (w2.class) {
            if (f17809h == null) {
                f17809h = new w2();
            }
            w2Var = f17809h;
        }
        return w2Var;
    }

    public static zzbju c(List list) {
        HashMap map = new HashMap();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            zzbjl zzbjlVar = (zzbjl) it.next();
            map.put(zzbjlVar.zza, new zzbjt(zzbjlVar.zzb ? AdapterStatus$State.READY : AdapterStatus$State.NOT_READY, zzbjlVar.zzd, zzbjlVar.zzc));
        }
        return new zzbju(map);
    }

    public final ua.a a() {
        zzbju zzbjuVarC;
        synchronized (this.f17813e) {
            com.google.android.gms.common.internal.l.j("MobileAds.initialize() must be called prior to getting initialization status.", this.f17814f != null);
            try {
                zzbjuVarC = c(this.f17814f.zzg());
            } catch (RemoteException unused) {
                zzbza.zzg("Unable to get Initialization status.");
                return new c2.a(this);
            }
        }
        return zzbjuVarC;
    }

    @GuardedBy("settingManagerLock")
    public final void d(Context context) {
        try {
            zzbmy.zza().zzb(context, null);
            this.f17814f.zzk();
            this.f17814f.zzl(null, new sb.b(null));
        } catch (RemoteException e4) {
            zzbza.zzk("MobileAdsSettingManager initialization failed", e4);
        }
    }

    @GuardedBy("settingManagerLock")
    public final void e(Context context) {
        if (this.f17814f == null) {
            this.f17814f = (h1) new m(s.f17771f.f17773b, context).d(context, false);
        }
    }
}
