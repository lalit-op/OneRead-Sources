package kotlin.jvm.internal;

/* JADX INFO: loaded from: classes2.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final i f13515a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final qh.c[] f13516b;

    static {
        i iVar = null;
        try {
            iVar = (i) Class.forName("kotlin.reflect.jvm.internal.ReflectionFactoryImpl").newInstance();
        } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | InstantiationException unused) {
        }
        if (iVar == null) {
            iVar = new i();
        }
        f13515a = iVar;
        f13516b = new qh.c[0];
    }
}
