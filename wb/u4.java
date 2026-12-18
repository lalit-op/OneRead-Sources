package wb;

import android.content.Context;
import android.os.Binder;
import android.os.Bundle;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
public final class u4 extends y2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d7 f18345a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Boolean f18346b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f18347c;

    public u4(d7 d7Var) {
        com.google.android.gms.common.internal.l.h(d7Var);
        this.f18345a = d7Var;
        this.f18347c = null;
    }

    @Override // wb.z2
    public final List C(String str, String str2, m7 m7Var) {
        I(m7Var);
        String str3 = m7Var.f18187a;
        com.google.android.gms.common.internal.l.h(str3);
        d7 d7Var = this.f18345a;
        try {
            return (List) d7Var.zzaB().i(new p4(this, str3, str, str2)).get();
        } catch (InterruptedException | ExecutionException e4) {
            d7Var.zzaA().f18035f.b(e4, "Failed to get conditional user properties");
            return Collections.emptyList();
        }
    }

    @Override // wb.z2
    public final void D(m7 m7Var) {
        I(m7Var);
        r(new r4(this, m7Var, 1));
    }

    @Override // wb.z2
    public final void E(Bundle bundle, m7 m7Var) {
        I(m7Var);
        String str = m7Var.f18187a;
        com.google.android.gms.common.internal.l.h(str);
        r(new x3(this, str, bundle));
    }

    @Override // wb.z2
    public final byte[] F(s sVar, String str) {
        com.google.android.gms.common.internal.l.e(str);
        com.google.android.gms.common.internal.l.h(sVar);
        J(str, true);
        d7 d7Var = this.f18345a;
        i3 i3VarZzaA = d7Var.zzaA();
        l4 l4Var = d7Var.f17936l;
        d3 d3Var = l4Var.f18135m;
        String str2 = sVar.f18297a;
        i3VarZzaA.f18042m.b(d3Var.d(str2), "Log and bundle. event");
        ((qb.e) d7Var.zzax()).getClass();
        long jNanoTime = System.nanoTime() / 1000000;
        k4 k4VarZzaB = d7Var.zzaB();
        s4 s4Var = new s4(this, sVar, str);
        k4VarZzaB.e();
        i4 i4Var = new i4(k4VarZzaB, s4Var, true);
        if (Thread.currentThread() == k4VarZzaB.f18093c) {
            i4Var.run();
        } else {
            k4VarZzaB.n(i4Var);
        }
        try {
            byte[] bArr = (byte[]) i4Var.get();
            if (bArr == null) {
                d7Var.zzaA().f18035f.b(i3.l(str), "Log and bundle returned null. appId");
                bArr = new byte[0];
            }
            ((qb.e) d7Var.zzax()).getClass();
            d7Var.zzaA().f18042m.d("Log and bundle processed. event, size, time_ms", l4Var.f18135m.d(str2), Integer.valueOf(bArr.length), Long.valueOf((System.nanoTime() / 1000000) - jNanoTime));
            return bArr;
        } catch (InterruptedException | ExecutionException e4) {
            i3 i3VarZzaA2 = d7Var.zzaA();
            i3VarZzaA2.f18035f.d("Failed to log and bundle. appId, event, error", i3.l(str), l4Var.f18135m.d(str2), e4);
            return null;
        }
    }

    public final void I(m7 m7Var) {
        com.google.android.gms.common.internal.l.h(m7Var);
        String str = m7Var.f18187a;
        com.google.android.gms.common.internal.l.e(str);
        J(str, false);
        this.f18345a.L().D(m7Var.f18188b, m7Var.f18202q);
    }

    public final void J(String str, boolean z10) {
        boolean zIsEmpty = TextUtils.isEmpty(str);
        d7 d7Var = this.f18345a;
        if (zIsEmpty) {
            d7Var.zzaA().f18035f.a("Measurement Service called without app package");
            throw new SecurityException("Measurement Service called without app package");
        }
        if (z10) {
            try {
                if (this.f18346b == null) {
                    this.f18346b = Boolean.valueOf("com.google.android.gms".equals(this.f18347c) || qb.l.a(d7Var.f17936l.f18124a, Binder.getCallingUid()) || lb.i.a(d7Var.f17936l.f18124a).b(Binder.getCallingUid()));
                }
                if (this.f18346b.booleanValue()) {
                    return;
                }
            } catch (SecurityException e4) {
                d7Var.zzaA().f18035f.b(i3.l(str), "Measurement Service called with invalid calling package. appId");
                throw e4;
            }
        }
        if (this.f18347c == null) {
            Context context = d7Var.f17936l.f18124a;
            int callingUid = Binder.getCallingUid();
            AtomicBoolean atomicBoolean = lb.h.f13926a;
            if (qb.l.b(callingUid, str, context)) {
                this.f18347c = str;
            }
        }
        if (str.equals(this.f18347c)) {
        } else {
            throw new SecurityException(String.format("Unknown calling package name '%s'.", str));
        }
    }

    @Override // wb.z2
    public final void a(m7 m7Var) {
        I(m7Var);
        r(new wa.t2(3, this, m7Var));
    }

    @Override // wb.z2
    public final List b(String str, String str2, String str3, boolean z10) {
        J(str, true);
        d7 d7Var = this.f18345a;
        try {
            List<i7> list = (List) d7Var.zzaB().i(new o4(this, str, str2, str3)).get();
            ArrayList arrayList = new ArrayList(list.size());
            for (i7 i7Var : list) {
                if (z10 || !k7.P(i7Var.f18057c)) {
                    arrayList.add(new g7(i7Var));
                }
            }
            return arrayList;
        } catch (InterruptedException | ExecutionException e4) {
            i3 i3VarZzaA = d7Var.zzaA();
            i3VarZzaA.f18035f.c(i3.l(str), "Failed to get user properties as. appId", e4);
            return Collections.emptyList();
        }
    }

    @Override // wb.z2
    public final List f(String str, String str2, String str3) {
        J(str, true);
        d7 d7Var = this.f18345a;
        try {
            return (List) d7Var.zzaB().i(new q4(this, str, str2, str3)).get();
        } catch (InterruptedException | ExecutionException e4) {
            d7Var.zzaA().f18035f.b(e4, "Failed to get conditional user properties as");
            return Collections.emptyList();
        }
    }

    @Override // wb.z2
    public final void g(s sVar, m7 m7Var) {
        com.google.android.gms.common.internal.l.h(sVar);
        I(m7Var);
        r(new xa.n(2, this, sVar, m7Var));
    }

    @Override // wb.z2
    public final void h(m7 m7Var) {
        com.google.android.gms.common.internal.l.e(m7Var.f18187a);
        J(m7Var.f18187a, false);
        r(new mb.j0(1, this, m7Var));
    }

    @Override // wb.z2
    public final List j(String str, String str2, boolean z10, m7 m7Var) {
        I(m7Var);
        String str3 = m7Var.f18187a;
        com.google.android.gms.common.internal.l.h(str3);
        d7 d7Var = this.f18345a;
        try {
            List<i7> list = (List) d7Var.zzaB().i(new n4(this, str3, str, str2)).get();
            ArrayList arrayList = new ArrayList(list.size());
            for (i7 i7Var : list) {
                if (z10 || !k7.P(i7Var.f18057c)) {
                    arrayList.add(new g7(i7Var));
                }
            }
            return arrayList;
        } catch (InterruptedException | ExecutionException e4) {
            i3 i3VarZzaA = d7Var.zzaA();
            i3VarZzaA.f18035f.c(i3.l(str3), "Failed to query user properties. appId", e4);
            return Collections.emptyList();
        }
    }

    @Override // wb.z2
    public final String k(m7 m7Var) {
        I(m7Var);
        d7 d7Var = this.f18345a;
        try {
            return (String) d7Var.zzaB().i(new com.google.android.gms.ads.nonagon.signalgeneration.q(d7Var, m7Var)).get(30000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException | ExecutionException | TimeoutException e4) {
            i3 i3VarZzaA = d7Var.zzaA();
            i3VarZzaA.f18035f.c(i3.l(m7Var.f18187a), "Failed to get app instance id. appId", e4);
            return null;
        }
    }

    @Override // wb.z2
    public final void l(g7 g7Var, m7 m7Var) {
        com.google.android.gms.common.internal.l.h(g7Var);
        I(m7Var);
        r(new m4(this, g7Var, m7Var, 1));
    }

    @Override // wb.z2
    public final void p(long j10, String str, String str2, String str3) {
        r(new t4(this, str2, str3, str, j10));
    }

    @Override // wb.z2
    public final void q(c cVar, m7 m7Var) {
        com.google.android.gms.common.internal.l.h(cVar);
        com.google.android.gms.common.internal.l.h(cVar.f17893c);
        I(m7Var);
        c cVar2 = new c(cVar);
        cVar2.f17891a = m7Var.f18187a;
        r(new m4(this, cVar2, m7Var, 0));
    }

    public final void r(Runnable runnable) {
        d7 d7Var = this.f18345a;
        if (d7Var.zzaB().m()) {
            runnable.run();
        } else {
            d7Var.zzaB().k(runnable);
        }
    }

    @Override // wb.z2
    public final void v(m7 m7Var) {
        com.google.android.gms.common.internal.l.e(m7Var.f18187a);
        com.google.android.gms.common.internal.l.h(m7Var.f18206v);
        r4 r4Var = new r4(this, m7Var, 0);
        d7 d7Var = this.f18345a;
        if (d7Var.zzaB().m()) {
            r4Var.run();
        } else {
            d7Var.zzaB().l(r4Var);
        }
    }
}
