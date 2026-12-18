package w8;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f17580a;

    public final void e(int i10) {
        this.f17580a = i10 | this.f17580a;
    }

    public final boolean f(int i10) {
        return (this.f17580a & i10) == i10;
    }

    public final boolean g() {
        return f(Integer.MIN_VALUE);
    }
}
