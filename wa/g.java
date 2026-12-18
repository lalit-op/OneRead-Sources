package wa;

import android.content.Context;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.ads.dynamite.ModuleDescriptor;
import com.google.android.gms.internal.ads.zzbnc;
import com.google.android.gms.internal.ads.zzbnf;

/* JADX INFO: loaded from: classes.dex */
public final class g extends r {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f17676b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ e4 f17677c;
    public final /* synthetic */ String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ zzbnf f17678e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ q f17679f;

    public g(q qVar, Context context, e4 e4Var, String str, zzbnc zzbncVar) {
        this.f17679f = qVar;
        this.f17676b = context;
        this.f17677c = e4Var;
        this.d = str;
        this.f17678e = zzbncVar;
    }

    @Override // wa.r
    public final /* bridge */ /* synthetic */ Object a() {
        q.a(this.f17676b, "banner");
        return new g3();
    }

    @Override // wa.r
    public final Object b(x0 x0Var) {
        return x0Var.z(new sb.b(this.f17676b), this.f17677c, this.d, this.f17678e, ModuleDescriptor.MODULE_VERSION);
    }

    @Override // wa.r
    public final /* bridge */ /* synthetic */ Object c() {
        return ((y3) this.f17679f.f17755a).a(this.f17676b, this.f17677c, this.d, this.f17678e, 1);
    }
}
