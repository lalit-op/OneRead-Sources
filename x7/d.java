package x7;

/* JADX INFO: loaded from: classes.dex */
public abstract class d {

    public static class a extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public volatile boolean f18731a;

        public final void a() {
            if (this.f18731a) {
                throw new IllegalStateException("Already released");
            }
        }
    }
}
