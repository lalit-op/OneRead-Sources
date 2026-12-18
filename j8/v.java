package j8;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final class v implements u {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static volatile k f12978e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final s8.a f12979a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final s8.a f12980b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final o8.e f12981c;
    public final p8.i d;

    public v(s8.a aVar, s8.a aVar2, o8.e eVar, p8.i iVar, p8.k kVar) {
        this.f12979a = aVar;
        this.f12980b = aVar2;
        this.f12981c = eVar;
        this.d = iVar;
        kVar.getClass();
        kVar.f15290a.execute(new a.d(kVar, 12));
    }

    public static v a() {
        k kVar = f12978e;
        if (kVar != null) {
            return kVar.f12964f.get();
        }
        throw new IllegalStateException("Not initialized!");
    }

    public static void b(Context context) {
        if (f12978e == null) {
            synchronized (v.class) {
                if (f12978e == null) {
                    context.getClass();
                    f12978e = new k(context);
                }
            }
        }
    }
}
