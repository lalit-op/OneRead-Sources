package g3;

import java.io.FileInputStream;

/* JADX INFO: loaded from: classes.dex */
public abstract class e extends a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f11441g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int[] f11442h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final h2.c f11443i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public d f11444j;

    public e(FileInputStream fileInputStream, h2.c cVar) {
        super(fileInputStream);
        this.f11442h = new int[8];
        this.f11441g = -1;
        this.f11443i = cVar;
    }

    public final byte[] q() {
        int i10 = this.f11441g;
        if (i10 >= 0) {
            int i11 = this.f11442h[i10];
            if (i11 > 0) {
                return b(i11);
            }
            if (i11 < 0) {
                System.err.println("ByteCountInputStream: Internal Error");
            }
            this.f11441g--;
        }
        return null;
    }

    @Override // g3.b, java.io.InputStream
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public final int read() {
        int i10 = this.f11441g;
        if (i10 != -1) {
            int[] iArr = this.f11442h;
            int i11 = iArr[i10];
            if (i11 <= 0) {
                return -1;
            }
            iArr[i10] = i11 - 1;
        }
        return super.read();
    }
}
