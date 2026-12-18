package h9;

import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import com.google.android.exoplayer2.j0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class g implements d0.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f11961a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List<j0> f11962b;

    public g(int i10, List<j0> list) {
        this.f11961a = i10;
        this.f11962b = list;
    }

    @Override // h9.d0.c
    public final d0 a(int i10, d0.b bVar) {
        if (i10 != 2) {
            String str = bVar.f11921a;
            if (i10 == 3 || i10 == 4) {
                return new t(new q(str));
            }
            if (i10 == 21) {
                return new t(new o());
            }
            if (i10 == 27) {
                if (c(4)) {
                    return null;
                }
                return new t(new m(new z(b(bVar)), c(1), c(8)));
            }
            if (i10 == 36) {
                return new t(new n(new z(b(bVar))));
            }
            if (i10 == 89) {
                return new t(new i(bVar.f11922b));
            }
            if (i10 != 138) {
                if (i10 == 172) {
                    return new t(new d(str));
                }
                if (i10 == 257) {
                    return new y(new s("application/vnd.dvb.ait"));
                }
                if (i10 == 134) {
                    if (c(16)) {
                        return null;
                    }
                    return new y(new s("application/x-scte35"));
                }
                if (i10 != 135) {
                    switch (i10) {
                        case 15:
                            if (c(2)) {
                                return null;
                            }
                            return new t(new f(false, str));
                        case 16:
                            return new t(new l(new e0(b(bVar))));
                        case 17:
                            if (c(2)) {
                                return null;
                            }
                            return new t(new p(str));
                        default:
                            switch (i10) {
                                case 128:
                                    break;
                                case 129:
                                    break;
                                case ShapeTypes.DOUBLE_WAVE /* 130 */:
                                    if (!c(64)) {
                                        return null;
                                    }
                                    break;
                                default:
                                    return null;
                            }
                            break;
                    }
                }
                return new t(new b(str));
            }
            return new t(new h(str));
        }
        return new t(new k(new e0(b(bVar))));
    }

    public final List<j0> b(d0.b bVar) {
        String str;
        int i10;
        boolean zC = c(32);
        List<j0> list = this.f11962b;
        if (zC) {
            return list;
        }
        ka.q qVar = new ka.q(bVar.f11923c);
        while (qVar.f13438c - qVar.f13437b > 0) {
            int iR = qVar.r();
            int iR2 = qVar.f13437b + qVar.r();
            if (iR == 134) {
                ArrayList arrayList = new ArrayList();
                int iR3 = qVar.r() & 31;
                for (int i11 = 0; i11 < iR3; i11++) {
                    String strO = qVar.o(3);
                    int iR4 = qVar.r();
                    boolean z10 = (iR4 & 128) != 0;
                    if (z10) {
                        i10 = iR4 & 63;
                        str = "application/cea-708";
                    } else {
                        str = "application/cea-608";
                        i10 = 1;
                    }
                    byte bR = (byte) qVar.r();
                    qVar.C(1);
                    List<byte[]> listSingletonList = z10 ? Collections.singletonList((bR & 64) != 0 ? new byte[]{1} : new byte[]{0}) : null;
                    j0.a aVar = new j0.a();
                    aVar.f6205k = str;
                    aVar.f6198c = strO;
                    aVar.C = i10;
                    aVar.f6207m = listSingletonList;
                    arrayList.add(new j0(aVar));
                }
                list = arrayList;
            }
            qVar.B(iR2);
        }
        return list;
    }

    public final boolean c(int i10) {
        return (i10 & this.f11961a) != 0;
    }
}
