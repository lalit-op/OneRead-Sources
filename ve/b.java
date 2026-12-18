package ve;

import android.util.Log;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Runtime f17288f = Runtime.getRuntime();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InputStream f17289a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public byte[] f17290b = new byte[262144];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f17291c = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f17292e = true;
    public boolean d = false;

    public b(InputStream inputStream) {
        this.f17289a = inputStream;
    }

    public final int a(int i10) {
        int i11 = this.f17291c;
        int i12 = 0;
        if (i10 <= i11) {
            int i13 = i11 - i10;
            this.f17291c = i13;
            byte[] bArr = this.f17290b;
            System.arraycopy(bArr, i10, bArr, 0, i13);
            return i10;
        }
        this.f17291c = 0;
        while (i12 < i10) {
            InputStream inputStream = this.f17289a;
            int iSkip = (int) inputStream.skip(i10 - i12);
            if (iSkip > 0) {
                i12 += iSkip;
            } else if (iSkip != 0) {
                continue;
            } else {
                if (inputStream.read() == -1) {
                    break;
                }
                i12++;
            }
        }
        return i12;
    }

    public final void b(int i10) throws IOException {
        byte[] bArr = this.f17290b;
        if (i10 > bArr.length) {
            int iMax = Math.max(bArr.length * 2, i10);
            Runtime runtime = f17288f;
            long jMaxMemory = runtime.maxMemory() - (runtime.totalMemory() - runtime.freeMemory());
            if (!this.f17292e || iMax >= jMaxMemory) {
                Log.w("AdaptiveStreamBuffer", "Turning off adaptive buffer resizing to conserve memory.");
            } else {
                try {
                    byte[] bArr2 = new byte[iMax];
                    System.arraycopy(this.f17290b, 0, bArr2, 0, this.f17291c);
                    this.f17290b = bArr2;
                } catch (OutOfMemoryError unused) {
                    Log.w("AdaptiveStreamBuffer", "Turning off adaptive buffer resizing due to low memory.");
                    this.f17292e = false;
                }
            }
            i10 = Math.min(i10, this.f17290b.length);
        }
        while (true) {
            int i11 = this.f17291c;
            if (i11 >= i10) {
                return;
            }
            int i12 = this.f17289a.read(this.f17290b, i11, i10 - i11);
            if (i12 == -1) {
                this.d = true;
                return;
            }
            this.f17291c += i12;
        }
    }
}
