package z6;

import android.util.Log;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ByteBuffer f19786b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public c f19787c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f19785a = new byte[256];
    public int d = 0;

    public final boolean a() {
        return this.f19787c.f19776b != 0;
    }

    public final c b() {
        byte[] bArr;
        if (this.f19786b == null) {
            throw new IllegalStateException("You must call setData() before parseHeader()");
        }
        if (a()) {
            return this.f19787c;
        }
        StringBuilder sb2 = new StringBuilder();
        for (int i10 = 0; i10 < 6; i10++) {
            sb2.append((char) c());
        }
        if (sb2.toString().startsWith("GIF")) {
            this.f19787c.f19779f = f();
            this.f19787c.f19780g = f();
            int iC = c();
            c cVar = this.f19787c;
            cVar.f19781h = (iC & 128) != 0;
            cVar.f19782i = (int) Math.pow(2.0d, (iC & 7) + 1);
            this.f19787c.f19783j = c();
            c cVar2 = this.f19787c;
            c();
            cVar2.getClass();
            if (this.f19787c.f19781h && !a()) {
                c cVar3 = this.f19787c;
                cVar3.f19775a = e(cVar3.f19782i);
                c cVar4 = this.f19787c;
                cVar4.f19784k = cVar4.f19775a[cVar4.f19783j];
            }
        } else {
            this.f19787c.f19776b = 1;
        }
        if (!a()) {
            boolean z10 = false;
            while (!z10 && !a() && this.f19787c.f19777c <= Integer.MAX_VALUE) {
                int iC2 = c();
                if (iC2 == 33) {
                    int iC3 = c();
                    if (iC3 != 1) {
                        if (iC3 == 249) {
                            this.f19787c.d = new b();
                            c();
                            int iC4 = c();
                            b bVar = this.f19787c.d;
                            int i11 = (iC4 & 28) >> 2;
                            bVar.f19770g = i11;
                            if (i11 == 0) {
                                bVar.f19770g = 1;
                            }
                            bVar.f19769f = (iC4 & 1) != 0;
                            int iF = f();
                            if (iF < 2) {
                                iF = 10;
                            }
                            b bVar2 = this.f19787c.d;
                            bVar2.f19772i = iF * 10;
                            bVar2.f19771h = c();
                            c();
                        } else if (iC3 != 254 && iC3 == 255) {
                            d();
                            StringBuilder sb3 = new StringBuilder();
                            int i12 = 0;
                            while (true) {
                                bArr = this.f19785a;
                                if (i12 >= 11) {
                                    break;
                                }
                                sb3.append((char) bArr[i12]);
                                i12++;
                            }
                            if (sb3.toString().equals("NETSCAPE2.0")) {
                                do {
                                    d();
                                    if (bArr[0] == 1) {
                                        byte b10 = bArr[1];
                                        byte b11 = bArr[2];
                                        this.f19787c.getClass();
                                    }
                                    if (this.d <= 0) {
                                        break;
                                    }
                                } while (!a());
                            }
                        }
                    }
                    g();
                } else if (iC2 == 44) {
                    c cVar5 = this.f19787c;
                    if (cVar5.d == null) {
                        cVar5.d = new b();
                    }
                    this.f19787c.d.f19765a = f();
                    this.f19787c.d.f19766b = f();
                    this.f19787c.d.f19767c = f();
                    this.f19787c.d.d = f();
                    int iC5 = c();
                    boolean z11 = (iC5 & 128) != 0;
                    int iPow = (int) Math.pow(2.0d, (iC5 & 7) + 1);
                    b bVar3 = this.f19787c.d;
                    bVar3.f19768e = (iC5 & 64) != 0;
                    if (z11) {
                        bVar3.f19774k = e(iPow);
                    } else {
                        bVar3.f19774k = null;
                    }
                    this.f19787c.d.f19773j = this.f19786b.position();
                    c();
                    g();
                    if (!a()) {
                        c cVar6 = this.f19787c;
                        cVar6.f19777c++;
                        cVar6.f19778e.add(cVar6.d);
                    }
                } else if (iC2 != 59) {
                    this.f19787c.f19776b = 1;
                } else {
                    z10 = true;
                }
            }
            c cVar7 = this.f19787c;
            if (cVar7.f19777c < 0) {
                cVar7.f19776b = 1;
            }
        }
        return this.f19787c;
    }

    public final int c() {
        try {
            return this.f19786b.get() & 255;
        } catch (Exception unused) {
            this.f19787c.f19776b = 1;
            return 0;
        }
    }

    public final void d() {
        int iC = c();
        this.d = iC;
        if (iC <= 0) {
            return;
        }
        int i10 = 0;
        int i11 = 0;
        while (true) {
            try {
                int i12 = this.d;
                if (i10 >= i12) {
                    return;
                }
                i11 = i12 - i10;
                this.f19786b.get(this.f19785a, i10, i11);
                i10 += i11;
            } catch (Exception e4) {
                if (Log.isLoggable("GifHeaderParser", 3)) {
                    StringBuilder sbJ = a.a.j("Error Reading Block n: ", i10, " count: ", i11, " blockSize: ");
                    sbJ.append(this.d);
                    Log.d("GifHeaderParser", sbJ.toString(), e4);
                }
                this.f19787c.f19776b = 1;
                return;
            }
        }
    }

    public final int[] e(int i10) {
        byte[] bArr = new byte[i10 * 3];
        int[] iArr = null;
        try {
            this.f19786b.get(bArr);
            iArr = new int[256];
            int i11 = 0;
            int i12 = 0;
            while (i11 < i10) {
                int i13 = i12 + 1;
                int i14 = i13 + 1;
                int i15 = i14 + 1;
                int i16 = i11 + 1;
                iArr[i11] = ((bArr[i12] & 255) << 16) | (-16777216) | ((bArr[i13] & 255) << 8) | (bArr[i14] & 255);
                i12 = i15;
                i11 = i16;
            }
        } catch (BufferUnderflowException e4) {
            if (Log.isLoggable("GifHeaderParser", 3)) {
                Log.d("GifHeaderParser", "Format Error Reading Color Table", e4);
            }
            this.f19787c.f19776b = 1;
        }
        return iArr;
    }

    public final int f() {
        return this.f19786b.getShort();
    }

    public final void g() {
        int iC;
        do {
            iC = c();
            this.f19786b.position(Math.min(this.f19786b.position() + iC, this.f19786b.limit()));
        } while (iC > 0);
    }
}
