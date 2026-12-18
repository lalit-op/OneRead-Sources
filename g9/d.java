package g9;

import java.io.EOFException;
import ka.q;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f11578a = new e();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final q f11579b = new q(new byte[65025], 0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f11580c = -1;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f11581e;

    public final boolean a(y8.i iVar) {
        boolean z10;
        int i10;
        int i11;
        boolean z11;
        int i12;
        boolean z12 = this.f11581e;
        q qVar = this.f11579b;
        if (z12) {
            this.f11581e = false;
            qVar.y(0);
        }
        while (true) {
            if (this.f11581e) {
                return true;
            }
            int i13 = this.f11580c;
            e eVar = this.f11578a;
            if (i13 < 0) {
                if (!eVar.b(iVar, -1L) || !eVar.a(iVar, true)) {
                    return false;
                }
                int i14 = eVar.d;
                if ((eVar.f11582a & 1) == 1 && qVar.f13438c == 0) {
                    this.d = 0;
                    int i15 = 0;
                    do {
                        int i16 = this.d;
                        int i17 = 0 + i16;
                        if (i17 >= eVar.f11584c) {
                            break;
                        }
                        this.d = i16 + 1;
                        i12 = eVar.f11586f[i17];
                        i15 += i12;
                    } while (i12 == 255);
                    i14 += i15;
                    i11 = this.d + 0;
                } else {
                    i11 = 0;
                }
                try {
                    iVar.j(i14);
                    z11 = true;
                } catch (EOFException unused) {
                    z11 = false;
                }
                if (!z11) {
                    return false;
                }
                this.f11580c = i11;
            }
            int i18 = this.f11580c;
            this.d = 0;
            int i19 = 0;
            do {
                int i20 = this.d;
                int i21 = i18 + i20;
                if (i21 >= eVar.f11584c) {
                    break;
                }
                this.d = i20 + 1;
                i10 = eVar.f11586f[i21];
                i19 += i10;
            } while (i10 == 255);
            int i22 = this.f11580c + this.d;
            if (i19 > 0) {
                qVar.a(qVar.f13438c + i19);
                try {
                    iVar.readFully(qVar.f13436a, qVar.f13438c, i19);
                    z10 = true;
                } catch (EOFException unused2) {
                    z10 = false;
                }
                if (!z10) {
                    return false;
                }
                qVar.A(qVar.f13438c + i19);
                this.f11581e = eVar.f11586f[i22 + (-1)] != 255;
            }
            if (i22 == eVar.f11584c) {
                i22 = -1;
            }
            this.f11580c = i22;
        }
    }
}
