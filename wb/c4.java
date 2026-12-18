package wb;

import java.util.HashMap;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class c4 implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17905a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f17906b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f17907c;

    public /* synthetic */ c4(int i10, String str, Object obj) {
        this.f17905a = i10;
        this.f17907c = obj;
        this.f17906b = str;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() throws Throwable {
        int i10 = this.f17905a;
        String str = this.f17906b;
        Object obj = this.f17907c;
        switch (i10) {
            case 0:
                f4 f4Var = (f4) obj;
                j jVar = f4Var.f18495b.f17928c;
                d7.D(jVar);
                y4 y4VarW = jVar.w(str);
                HashMap map = new HashMap();
                map.put("platform", "android");
                map.put("package_name", str);
                f4Var.f18367a.f18129g.g();
                map.put("gmp_version", 77000L);
                if (y4VarW != null) {
                    String strG = y4VarW.G();
                    if (strG != null) {
                        map.put("app_version", strG);
                    }
                    map.put("app_version_int", Long.valueOf(y4VarW.A()));
                    map.put("dynamite_version", Long.valueOf(y4VarW.B()));
                }
                return map;
            default:
                u4 u4Var = (u4) obj;
                u4Var.f18345a.b();
                j jVar2 = u4Var.f18345a.f17928c;
                d7.D(jVar2);
                return jVar2.G(str);
        }
    }
}
