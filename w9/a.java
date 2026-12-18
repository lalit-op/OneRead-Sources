package w9;

/* JADX INFO: loaded from: classes.dex */
public abstract class a implements e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f17621c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f17620b = 0;
    public long d = -1;

    public a(long j10) {
        this.f17621c = j10;
    }

    @Override // w9.e
    public final boolean next() {
        long j10 = this.d + 1;
        this.d = j10;
        return !(j10 > this.f17621c);
    }
}
