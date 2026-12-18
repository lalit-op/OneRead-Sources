package wa;

import android.content.Context;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.ads.dynamite.ModuleDescriptor;
import com.google.android.gms.internal.ads.zzbnc;
import com.google.android.gms.internal.ads.zzbnf;
import com.google.android.gms.internal.ads.zzbvi;

/* JADX INFO: loaded from: classes.dex */
public final class p extends r {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f17750b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f17751c;
    public final /* synthetic */ zzbnf d;

    public p(Context context, String str, zzbnc zzbncVar) {
        this.f17750b = context;
        this.f17751c = str;
        this.d = zzbncVar;
    }

    @Override // wa.r
    public final /* bridge */ /* synthetic */ Object a() {
        q.a(this.f17750b, "rewarded");
        return new l3();
    }

    @Override // wa.r
    public final Object b(x0 x0Var) {
        return x0Var.m(new sb.b(this.f17750b), this.f17751c, this.d, ModuleDescriptor.MODULE_VERSION);
    }

    @Override // wa.r
    public final /* bridge */ /* synthetic */ Object c() {
        return zzbvi.zza(this.f17750b, this.f17751c, this.d);
    }
}
