package f3;

import android.graphics.BitmapFactory;
import java.io.ByteArrayInputStream;
import java.io.EOFException;

/* JADX INFO: loaded from: classes.dex */
public final class i0 extends e3.e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f10886c;

    public i0() {
        super(70);
        this.f10886c = "";
    }

    @Override // e3.e, f3.j0
    public final void a(e3.d dVar) {
    }

    /* JADX WARN: Code duplicated, block: B:28:0x008e A[PHI: r1
  0x008e: PHI (r1v7 int) = (r1v2 int), (r1v5 int), (r1v8 int) binds: [B:27:0x008c, B:18:0x0058, B:5:0x001b] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // e3.e
    public final e3.e c(e3.c cVar, int i10) throws EOFException {
        int i11;
        i0 i0Var = new i0();
        int iM = (int) cVar.m();
        int iM2 = (int) cVar.m();
        if (iM2 == 726027589) {
            cVar.b(iM - 4);
            i11 = iM % 4;
            if (i11 != 0) {
                cVar.u(4 - i11);
            }
        } else if (iM2 == 2) {
            cVar.M();
            int iM3 = (int) cVar.m();
            if (iM3 > 0) {
                i0Var.f10886c = new String(cVar.b(iM3));
            }
        } else if (iM2 != 3) {
            if (iM2 == 1073741828) {
                cVar.M();
                cVar.m();
                int i12 = (iM - 4) - 8;
                i0Var.f10886c = new String(cVar.u(i12));
                i11 = i12 % 4;
                if (i11 != 0) {
                    cVar.u(4 - i11);
                }
            } else {
                if (iM2 == -2147483647) {
                    cVar.m();
                    cVar.m();
                    cVar.m();
                    BitmapFactory.decodeStream(new ByteArrayInputStream(cVar.b((int) cVar.m())));
                    return this;
                }
                int i13 = iM - 4;
                if (i13 > 0) {
                    i0Var.f10886c = new String(cVar.u(i13));
                    i11 = i13 % 4;
                    if (i11 != 0) {
                        cVar.u(4 - i11);
                    }
                } else {
                    this.f10886c = "";
                }
            }
        }
        return i0Var;
    }

    @Override // e3.e
    public final String toString() {
        return super.toString() + "\n  length: " + this.f10886c.length();
    }
}
