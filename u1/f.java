package u1;

/* JADX INFO: loaded from: classes.dex */
public final class f extends Thread {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f16405a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte f16406b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f16407c;
    public final String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f16408e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f16409f;

    public f(b bVar, byte b10, String str, String str2, int i10, int i11) {
        this.f16405a = bVar;
        this.f16406b = b10;
        this.f16407c = str;
        this.d = str2;
        this.f16408e = i10;
        this.f16409f = i11;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        this.f16405a.a(this.f16406b, this.f16407c, this.d, this.f16408e, this.f16409f, false);
    }
}
