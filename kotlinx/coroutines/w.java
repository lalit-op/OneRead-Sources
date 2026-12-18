package kotlinx.coroutines;

/* JADX INFO: loaded from: classes2.dex */
public final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final x f13668a;

    /* JADX WARN: Code duplicated, block: B:13:0x0020  */
    /* JADX WARN: Multi-variable type inference failed */
    static {
        String property;
        x xVar;
        int i10 = kotlinx.coroutines.internal.n.f13598a;
        try {
            property = System.getProperty("kotlinx.coroutines.main.delay");
        } catch (SecurityException unused) {
            property = null;
        }
        if (property != null ? Boolean.parseBoolean(property) : false) {
            kotlinx.coroutines.scheduling.b bVar = a0.f13539a;
            t0 t0Var = kotlinx.coroutines.internal.i.f13595a;
            t0Var.Y();
            if (t0Var instanceof x) {
                xVar = (x) t0Var;
            } else {
                xVar = v.f13665h;
            }
        } else {
            xVar = v.f13665h;
        }
        f13668a = xVar;
    }
}
