package ya;

import android.content.Context;
import com.google.android.gms.internal.ads.zzbzf;

/* JADX INFO: loaded from: classes.dex */
public final class l0 extends v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final zzbzf f19178a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f19179b;

    public l0(Context context, String str, String str2) {
        this.f19178a = new zzbzf(va.q.B.f17160c.t(context, str));
        this.f19179b = str2;
    }

    @Override // ya.v
    public final void zza() {
        this.f19178a.zza(this.f19179b);
    }
}
