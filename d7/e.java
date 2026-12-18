package d7;

/* JADX INFO: loaded from: classes.dex */
public final class e implements a<byte[]> {
    @Override // d7.a
    public final int a() {
        return 1;
    }

    @Override // d7.a
    public final String b() {
        return "ByteArrayPool";
    }

    @Override // d7.a
    public final int c(byte[] bArr) {
        return bArr.length;
    }

    @Override // d7.a
    public final byte[] newArray(int i10) {
        return new byte[i10];
    }
}
