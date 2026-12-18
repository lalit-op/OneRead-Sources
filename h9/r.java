package h9;

import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f12127a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f12128b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f12129c;
    public byte[] d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f12130e;

    public r(int i10) {
        this.f12127a = i10;
        byte[] bArr = new byte[ShapeTypes.PLUS];
        this.d = bArr;
        bArr[2] = 1;
    }

    public final void a(int i10, int i11, byte[] bArr) {
        if (this.f12128b) {
            int i12 = i11 - i10;
            byte[] bArr2 = this.d;
            int length = bArr2.length;
            int i13 = this.f12130e;
            if (length < i13 + i12) {
                this.d = Arrays.copyOf(bArr2, (i13 + i12) * 2);
            }
            System.arraycopy(bArr, i10, this.d, this.f12130e, i12);
            this.f12130e += i12;
        }
    }

    public final boolean b(int i10) {
        if (!this.f12128b) {
            return false;
        }
        this.f12130e -= i10;
        this.f12128b = false;
        this.f12129c = true;
        return true;
    }

    public final void c() {
        this.f12128b = false;
        this.f12129c = false;
    }

    public final void d(int i10) {
        ka.a.e(!this.f12128b);
        boolean z10 = i10 == this.f12127a;
        this.f12128b = z10;
        if (z10) {
            this.f12130e = 3;
            this.f12129c = false;
        }
    }
}
