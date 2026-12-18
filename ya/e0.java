package ya;

import android.content.Context;
import com.google.android.gms.internal.ads.zzajw;
import com.google.android.gms.internal.ads.zzakr;
import com.google.android.gms.internal.ads.zzalk;
import com.google.android.gms.internal.ads.zzalp;
import com.google.android.gms.internal.ads.zzalv;
import com.google.android.gms.internal.ads.zzbar;
import com.google.android.gms.internal.ads.zzbyz;
import com.google.android.gms.internal.ads.zzbza;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import javax.annotation.ParametersAreNonnullByDefault;

/* JADX INFO: loaded from: classes.dex */
@ParametersAreNonnullByDefault
public final class e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static zzakr f19147a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Object f19148b = new Object();

    public e0(Context context) {
        zzakr zzakrVarZza;
        context = context.getApplicationContext() != null ? context.getApplicationContext() : context;
        synchronized (f19148b) {
            try {
                if (f19147a == null) {
                    zzbar.zzc(context);
                    if (((Boolean) wa.u.d.f17802c.zzb(zzbar.zzdY)).booleanValue()) {
                        zzakrVarZza = new zzakr(new zzalk(new File(context.getCacheDir(), "admob_volley"), 20971520), new t(context, new zzalp(null, null)), 4);
                        zzakrVarZza.zzd();
                    } else {
                        zzakrVarZza = zzalv.zza(context, null);
                    }
                    f19147a = zzakrVarZza;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static c0 a(int i10, String str, HashMap map, byte[] bArr) {
        c0 c0Var = new c0();
        a0 a0Var = new a0(str, c0Var);
        zzbyz zzbyzVar = new zzbyz(null);
        b0 b0Var = new b0(i10, str, c0Var, a0Var, bArr, map, zzbyzVar);
        if (zzbyz.zzl()) {
            try {
                Map mapZzl = b0Var.zzl();
                if (bArr == null) {
                    bArr = null;
                }
                zzbyzVar.zzd(str, "GET", mapZzl, bArr);
            } catch (zzajw e4) {
                zzbza.zzj(e4.getMessage());
            }
        }
        f19147a.zza(b0Var);
        return c0Var;
    }
}
