package wa;

import android.content.Context;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.ads.dynamite.ModuleDescriptor;
import com.google.android.gms.internal.ads.zzbnc;
import com.google.android.gms.internal.ads.zzbnf;

/* JADX INFO: loaded from: classes.dex */
public final class h extends r {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f17684b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ e4 f17685c;
    public final /* synthetic */ String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ zzbnf f17686e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ q f17687f;

    public h(q qVar, Context context, e4 e4Var, String str, zzbnc zzbncVar) {
        this.f17687f = qVar;
        this.f17684b = context;
        this.f17685c = e4Var;
        this.d = str;
        this.f17686e = zzbncVar;
    }

    @Override // wa.r
    public final /* bridge */ /* synthetic */ Object a() {
        q.a(this.f17684b, "app_open");
        return new g3();
    }

    @Override // wa.r
    public final Object b(x0 x0Var) {
        return x0Var.e(new sb.b(this.f17684b), this.f17685c, this.d, this.f17686e, ModuleDescriptor.MODULE_VERSION);
    }

    @Override // wa.r
    public final /* bridge */ /* synthetic */ Object c() {
        return ((y3) this.f17687f.f17755a).a(this.f17684b, this.f17685c, this.d, this.f17686e, 4);
    }
}
