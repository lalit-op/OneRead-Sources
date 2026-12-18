package ya;

import android.content.Context;
import android.os.Looper;
import android.os.Message;
import com.google.android.gms.internal.ads.zzbct;
import com.google.android.gms.internal.ads.zzfkr;

/* JADX INFO: loaded from: classes.dex */
public final class y0 extends zzfkr {
    public y0(Looper looper) {
        super(looper);
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        try {
            super.handleMessage(message);
        } catch (Exception e4) {
            va.q.B.f17163g.zzu(e4, "AdMobHandler.handleMessage");
        }
    }

    @Override // com.google.android.gms.internal.ads.zzfkr
    public final void zza(Message message) {
        try {
            super.zza(message);
        } catch (Throwable th2) {
            h1 h1Var = va.q.B.f17160c;
            Context contextZzc = va.q.B.f17163g.zzc();
            if (contextZzc != null) {
                try {
                    if (((Boolean) zzbct.zzb.zze()).booleanValue()) {
                        qb.d.a(contextZzc, th2);
                    }
                } catch (IllegalStateException unused) {
                }
            }
            throw th2;
        }
    }
}
