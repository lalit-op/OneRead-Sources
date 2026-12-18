package f9;

import android.util.Log;
import y8.w;

/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f11218a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f11219b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final w.a f11220c;
    public final int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final byte[] f11221e;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:29:0x0053  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public k(boolean z10, String str, int i10, byte[] bArr, int i11, int i12, byte[] bArr2) {
        byte b10 = 0;
        int i13 = 1;
        ka.a.c((i10 == 0) ^ (bArr2 == null));
        this.f11218a = z10;
        this.f11219b = str;
        this.d = i10;
        this.f11221e = bArr2;
        if (str != null) {
            switch (str.hashCode()) {
                case 3046605:
                    if (!str.equals("cbc1")) {
                        b10 = -1;
                    }
                    break;
                case 3046671:
                    if (!str.equals("cbcs")) {
                        b10 = -1;
                    } else {
                        b10 = 1;
                    }
                    break;
                case 3049879:
                    if (!str.equals("cenc")) {
                        b10 = -1;
                    } else {
                        b10 = 2;
                    }
                    break;
                case 3049895:
                    if (!str.equals("cens")) {
                        b10 = -1;
                    } else {
                        b10 = 3;
                    }
                    break;
                default:
                    b10 = -1;
                    break;
            }
            if (b10 == 0 || b10 == 1) {
                i13 = 2;
            } else if (b10 != 2 && b10 != 3) {
                StringBuilder sb2 = new StringBuilder(str.length() + 68);
                sb2.append("Unsupported protection scheme type '");
                sb2.append(str);
                sb2.append("'. Assuming AES-CTR crypto mode.");
                Log.w("TrackEncryptionBox", sb2.toString());
            }
        }
        this.f11220c = new w.a(i13, bArr, i11, i12);
    }
}
