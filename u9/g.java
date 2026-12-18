package u9;

import android.net.Uri;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.FunctionEval;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class g implements ja.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ja.h f16574a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f16575b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a f16576c;
    public final byte[] d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f16577e;

    public interface a {
    }

    public g(ja.w wVar, int i10, a aVar) {
        ka.a.c(i10 > 0);
        this.f16574a = wVar;
        this.f16575b = i10;
        this.f16576c = aVar;
        this.d = new byte[1];
        this.f16577e = i10;
    }

    @Override // ja.h
    public final void b(ja.x xVar) {
        xVar.getClass();
        this.f16574a.b(xVar);
    }

    @Override // ja.h
    public final void close() {
        throw new UnsupportedOperationException();
    }

    @Override // ja.h
    public final Map<String, List<String>> h() {
        return this.f16574a.h();
    }

    @Override // ja.h
    public final Uri l() {
        return this.f16574a.l();
    }

    @Override // ja.h
    public final long m(ja.j jVar) {
        throw new UnsupportedOperationException();
    }

    /* JADX WARN: Code duplicated, block: B:9:0x001d  */
    @Override // ja.f
    public final int read(byte[] bArr, int i10, int i11) {
        long jMax;
        x xVar;
        int i12 = this.f16577e;
        ja.h hVar = this.f16574a;
        if (i12 == 0) {
            byte[] bArr2 = this.d;
            int i13 = 0;
            if (hVar.read(bArr2, 0, 1) != -1) {
                int i14 = (bArr2[0] & FunctionEval.FunctionID.EXTERNAL_FUNC) << 4;
                if (i14 == 0) {
                    i13 = 1;
                } else {
                    byte[] bArr3 = new byte[i14];
                    int i15 = i14;
                    int i16 = 0;
                    while (true) {
                        if (i15 <= 0) {
                            while (i14 > 0) {
                                int i17 = i14 - 1;
                                if (bArr3[i17] != 0) {
                                    break;
                                }
                                i14 = i17;
                            }
                            if (i14 > 0) {
                                v.a aVar = (v.a) this.f16576c;
                                if (aVar.f16664m) {
                                    Map<String, String> map = v.M;
                                    jMax = Math.max(v.this.x(), aVar.f16660i);
                                } else {
                                    jMax = aVar.f16660i;
                                }
                                long j10 = jMax;
                                int i18 = i14 + 0;
                                y yVar = aVar.f16663l;
                                yVar.getClass();
                                int i19 = i18;
                                while (true) {
                                    xVar = yVar.f16694a;
                                    if (i19 <= 0) {
                                        break;
                                    }
                                    int iC = xVar.c(i19);
                                    x.a aVar2 = xVar.f16689f;
                                    ja.a aVar3 = aVar2.f16693c;
                                    byte[] bArr4 = bArr3;
                                    int i20 = i18;
                                    System.arraycopy(bArr4, i13, aVar3.f13028a, ((int) (xVar.f16690g - aVar2.f16691a)) + aVar3.f13029b, iC);
                                    int i21 = i13 + iC;
                                    i19 -= iC;
                                    long j11 = xVar.f16690g + ((long) iC);
                                    xVar.f16690g = j11;
                                    x.a aVar4 = xVar.f16689f;
                                    if (j11 == aVar4.f16692b) {
                                        xVar.f16689f = aVar4.d;
                                    }
                                    i13 = i21;
                                    bArr3 = bArr4;
                                    i18 = i20;
                                }
                                xVar.getClass();
                                yVar.c(j10, 1, i18, 0, null);
                                aVar.f16664m = true;
                            }
                            i13 = 1;
                        } else {
                            int i22 = hVar.read(bArr3, i16, i15);
                            if (i22 != -1) {
                                i16 += i22;
                                i15 -= i22;
                            }
                        }
                    }
                }
            }
            if (i13 == 0) {
                return -1;
            }
            this.f16577e = this.f16575b;
        }
        int i23 = hVar.read(bArr, i10, Math.min(this.f16577e, i11));
        if (i23 != -1) {
            this.f16577e -= i23;
        }
        return i23;
    }
}
