package q8;

/* JADX INFO: loaded from: classes.dex */
public final class h implements l8.b<e> {

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final h f15478a = new h();
    }

    @Override // dh.a
    public final Object get() {
        q8.a aVar = e.f15475a;
        if (aVar != null) {
            return aVar;
        }
        throw new NullPointerException("Cannot return null from a non-@Nullable @Provides method");
    }
}
