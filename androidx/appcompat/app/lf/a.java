package androidx.appcompat.app.lf;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C0013a f1703b = new C0013a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static volatile a f1704c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public BaseLoadFileRepo f1705a;

    /* JADX INFO: renamed from: androidx.appcompat.app.lf.a$a, reason: collision with other inner class name */
    public static final class C0013a {
        public final a a() {
            a aVar = a.f1704c;
            if (aVar == null) {
                synchronized (this) {
                    aVar = a.f1704c;
                    if (aVar == null) {
                        aVar = new a();
                        a.f1704c = aVar;
                    }
                }
            }
            return aVar;
        }
    }
}
