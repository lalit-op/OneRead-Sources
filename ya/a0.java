package ya;

import com.google.android.gms.internal.ads.zzaks;
import com.google.android.gms.internal.ads.zzakx;
import com.google.android.gms.internal.ads.zzbza;

/* JADX INFO: loaded from: classes.dex */
public final class a0 implements zzaks {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f19104a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c0 f19105b;

    public a0(String str, c0 c0Var) {
        this.f19104a = str;
        this.f19105b = c0Var;
    }

    @Override // com.google.android.gms.internal.ads.zzaks
    public final void zza(zzakx zzakxVar) {
        zzbza.zzj("Failed to load URL: " + this.f19104a + "\n" + zzakxVar.toString());
        this.f19105b.zza((Object) null);
    }
}
