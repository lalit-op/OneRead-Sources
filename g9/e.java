package g9;

import androidx.appcompat.widget.wps.fc.hssf.formula.eval.FunctionEval;
import com.google.android.exoplayer2.ParserException;
import java.io.EOFException;
import ka.q;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f11582a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f11583b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f11584c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f11585e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int[] f11586f = new int[FunctionEval.FunctionID.EXTERNAL_FUNC];

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final q f11587g = new q(FunctionEval.FunctionID.EXTERNAL_FUNC);

    public final boolean a(y8.i iVar, boolean z10) throws ParserException, EOFException {
        boolean zE;
        boolean zE2;
        this.f11582a = 0;
        this.f11583b = 0L;
        this.f11584c = 0;
        this.d = 0;
        this.f11585e = 0;
        q qVar = this.f11587g;
        qVar.y(27);
        try {
            zE = iVar.e(qVar.f13436a, 0, 27, z10);
        } catch (EOFException e4) {
            if (!z10) {
                throw e4;
            }
            zE = false;
        }
        if (!zE || qVar.s() != 1332176723) {
            return false;
        }
        if (qVar.r() != 0) {
            if (z10) {
                return false;
            }
            throw ParserException.createForUnsupportedContainerFeature("unsupported bit stream revision");
        }
        this.f11582a = qVar.r();
        this.f11583b = qVar.f();
        qVar.h();
        qVar.h();
        qVar.h();
        int iR = qVar.r();
        this.f11584c = iR;
        this.d = iR + 27;
        qVar.y(iR);
        try {
            zE2 = iVar.e(qVar.f13436a, 0, this.f11584c, z10);
        } catch (EOFException e10) {
            if (!z10) {
                throw e10;
            }
            zE2 = false;
        }
        if (!zE2) {
            return false;
        }
        for (int i10 = 0; i10 < this.f11584c; i10++) {
            int iR2 = qVar.r();
            this.f11586f[i10] = iR2;
            this.f11585e += iR2;
        }
        return true;
    }

    public final boolean b(y8.i iVar, long j10) {
        boolean zE;
        ka.a.c(iVar.getPosition() == iVar.f());
        q qVar = this.f11587g;
        qVar.y(4);
        while (true) {
            if (j10 != -1 && iVar.getPosition() + 4 >= j10) {
                break;
            }
            try {
                zE = iVar.e(qVar.f13436a, 0, 4, true);
            } catch (EOFException unused) {
                zE = false;
            }
            if (!zE) {
                break;
            }
            qVar.B(0);
            if (qVar.s() == 1332176723) {
                iVar.i();
                return true;
            }
            iVar.j(1);
        }
        do {
            if (j10 != -1 && iVar.getPosition() >= j10) {
                break;
            }
        } while (iVar.n() != -1);
        return false;
    }
}
