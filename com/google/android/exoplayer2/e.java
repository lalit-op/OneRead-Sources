package com.google.android.exoplayer2;

import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public abstract class e implements z0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l1.c f6079a = new l1.c();

    @Override // com.google.android.exoplayer2.z0
    public final boolean d() {
        int iK;
        d0 d0Var = (d0) this;
        l1 l1VarL = d0Var.l();
        if (l1VarL.p()) {
            iK = -1;
        } else {
            int iJ = d0Var.j();
            d0Var.R();
            d0Var.R();
            iK = l1VarL.k(iJ, 0, false);
        }
        return iK != -1;
    }

    @Override // com.google.android.exoplayer2.z0
    public final boolean g() {
        d0 d0Var = (d0) this;
        l1 l1VarL = d0Var.l();
        return !l1VarL.p() && l1VarL.m(d0Var.j(), this.f6079a).f6260h;
    }

    @Override // com.google.android.exoplayer2.z0
    public final boolean h() {
        int iE;
        d0 d0Var = (d0) this;
        l1 l1VarL = d0Var.l();
        if (l1VarL.p()) {
            iE = -1;
        } else {
            int iJ = d0Var.j();
            d0Var.R();
            d0Var.R();
            iE = l1VarL.e(iJ, 0, false);
        }
        return iE != -1;
    }

    @Override // com.google.android.exoplayer2.z0
    public final boolean k() {
        d0 d0Var = (d0) this;
        l1 l1VarL = d0Var.l();
        return !l1VarL.p() && l1VarL.m(d0Var.j(), this.f6079a).f6261i;
    }

    @Override // com.google.android.exoplayer2.z0
    public final boolean n() {
        d0 d0Var = (d0) this;
        l1 l1VarL = d0Var.l();
        return !l1VarL.p() && l1VarL.m(d0Var.j(), this.f6079a).a();
    }

    public final void o() {
        d0 d0Var = (d0) this;
        d0Var.R();
        x0 x0VarD = d0Var.D(Math.min(com.google.android.gms.common.api.a.d.API_PRIORITY_OTHER, d0Var.f5974o.size()));
        d0Var.P(x0VarD, 0, 1, false, !x0VarD.f6904b.f16603a.equals(d0Var.f5961d0.f6904b.f16603a), 4, d0Var.t(x0VarD), -1);
    }

    public final void p(long j10) {
        d0 d0Var = (d0) this;
        int iJ = d0Var.j();
        d0Var.R();
        d0Var.f5977r.v();
        l1 l1Var = d0Var.f5961d0.f6903a;
        if (iJ < 0 || (!l1Var.p() && iJ >= l1Var.o())) {
            throw new IllegalSeekPositionException(l1Var, iJ, j10);
        }
        int i10 = 1;
        d0Var.D++;
        if (d0Var.a()) {
            Log.w("ExoPlayerImpl", "seekTo ignored because an ad is playing");
            h0.d dVar = new h0.d(d0Var.f5961d0);
            dVar.a(1);
            d0 d0Var2 = (d0) d0Var.f5969j.f16017b;
            int i11 = d0.f5956g0;
            d0Var2.getClass();
            d0Var2.f5968i.d(new alldocumentreader.office.viewer.filereader.viewer.pdf.h0(i10, d0Var2, dVar));
            return;
        }
        d0Var.R();
        i10 = d0Var.f5961d0.f6906e != 1 ? 2 : 1;
        int iJ2 = d0Var.j();
        x0 x0VarY = d0Var.y(d0Var.f5961d0.f(i10), l1Var, d0Var.z(l1Var, iJ, j10));
        long jA = ka.z.A(j10);
        h0 h0Var = d0Var.f5970k;
        h0Var.getClass();
        h0Var.f6114h.k(3, new h0.g(l1Var, iJ, jA)).a();
        d0Var.P(x0VarY, 0, 1, true, true, 1, d0Var.t(x0VarY), iJ2);
    }
}
