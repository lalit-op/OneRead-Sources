package wa;

import android.content.Context;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.ads.dynamite.ModuleDescriptor;

/* JADX INFO: loaded from: classes.dex */
public final class i extends r {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f17689b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ e4 f17690c;
    public final /* synthetic */ String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q f17691e;

    public i(q qVar, Context context, e4 e4Var, String str) {
        this.f17691e = qVar;
        this.f17689b = context;
        this.f17690c = e4Var;
        this.d = str;
    }

    @Override // wa.r
    public final /* bridge */ /* synthetic */ Object a() {
        q.a(this.f17689b, "search");
        return new g3();
    }

    @Override // wa.r
    public final Object b(x0 x0Var) {
        return x0Var.t(new sb.b(this.f17689b), this.f17690c, this.d, ModuleDescriptor.MODULE_VERSION);
    }

    @Override // wa.r
    public final /* bridge */ /* synthetic */ Object c() {
        return ((y3) this.f17691e.f17755a).a(this.f17689b, this.f17690c, this.d, null, 3);
    }
}
