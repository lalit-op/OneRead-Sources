package y8;

/* JADX INFO: loaded from: classes.dex */
public interface i extends ja.f {
    void a(int i10, int i11, byte[] bArr);

    boolean c(byte[] bArr, int i10, int i11, boolean z10);

    int d(int i10, int i11, byte[] bArr);

    boolean e(byte[] bArr, int i10, int i11, boolean z10);

    long f();

    void g(int i10);

    long getLength();

    long getPosition();

    void i();

    void j(int i10);

    boolean k(int i10, boolean z10);

    int n();

    @Override // ja.f
    int read(byte[] bArr, int i10, int i11);

    void readFully(byte[] bArr, int i10, int i11);
}
