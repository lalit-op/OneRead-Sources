package mb;

import android.os.SystemClock;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.base.zaq;

/* JADX INFO: loaded from: classes.dex */
public final class h0<T> implements zb.c<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f14507a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f14508b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a<?> f14509c;
    public final long d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f14510e;

    public h0(d dVar, int i10, a aVar, long j10, long j11) {
        this.f14507a = dVar;
        this.f14508b = i10;
        this.f14509c = aVar;
        this.d = j10;
        this.f14510e = j11;
    }

    public static com.google.android.gms.common.internal.d a(a0<?> a0Var, com.google.android.gms.common.internal.b<?> bVar, int i10) {
        com.google.android.gms.common.internal.d telemetryConfiguration = bVar.getTelemetryConfiguration();
        if (telemetryConfiguration == null || !telemetryConfiguration.f7271b) {
            return null;
        }
        boolean z10 = true;
        int[] iArr = telemetryConfiguration.d;
        if (iArr == null) {
            int[] iArr2 = telemetryConfiguration.f7274f;
            if (iArr2 != null) {
                int length = iArr2.length;
                int i11 = 0;
                while (true) {
                    if (i11 >= length) {
                        z10 = false;
                        break;
                    }
                    if (iArr2[i11] == i10) {
                        break;
                    }
                    i11++;
                }
                if (z10) {
                    return null;
                }
            }
        } else {
            int length2 = iArr.length;
            int i12 = 0;
            while (true) {
                if (i12 >= length2) {
                    z10 = false;
                    break;
                }
                if (iArr[i12] == i10) {
                    break;
                }
                i12++;
            }
            if (!z10) {
                return null;
            }
        }
        if (a0Var.f14465l < telemetryConfiguration.f7273e) {
            return telemetryConfiguration;
        }
        return null;
    }

    @Override // zb.c
    public final void onComplete(zb.g<T> gVar) {
        a0 a0Var;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        long j10;
        long j11;
        int iElapsedRealtime;
        d dVar = this.f14507a;
        if (dVar.b()) {
            com.google.android.gms.common.internal.n nVar = com.google.android.gms.common.internal.m.a().f7327a;
            if ((nVar == null || nVar.f7330b) && (a0Var = (a0) dVar.f14492j.get(this.f14509c)) != null) {
                Object obj = a0Var.f14456b;
                if (obj instanceof com.google.android.gms.common.internal.b) {
                    com.google.android.gms.common.internal.b bVar = (com.google.android.gms.common.internal.b) obj;
                    long j12 = this.d;
                    boolean z10 = j12 > 0;
                    int gCoreServiceId = bVar.getGCoreServiceId();
                    if (nVar != null) {
                        z10 &= nVar.f7331c;
                        if (!bVar.hasConnectionInfo() || bVar.isConnecting()) {
                            i12 = nVar.f7332e;
                        } else {
                            com.google.android.gms.common.internal.d dVarA = a(a0Var, bVar, this.f14508b);
                            if (dVarA == null) {
                                return;
                            }
                            boolean z11 = dVarA.f7272c && j12 > 0;
                            i12 = dVarA.f7273e;
                            z10 = z11;
                        }
                        i10 = nVar.d;
                        i11 = nVar.f7329a;
                    } else {
                        i10 = 5000;
                        i11 = 0;
                        i12 = 100;
                    }
                    if (gVar.o()) {
                        i15 = 0;
                        i14 = 0;
                    } else {
                        if (gVar.m()) {
                            i13 = 100;
                        } else {
                            Exception excK = gVar.k();
                            if (excK instanceof ApiException) {
                                Status status = ((ApiException) excK).getStatus();
                                int i16 = status.f7228b;
                                lb.b bVar2 = status.f7230e;
                                i14 = bVar2 == null ? -1 : bVar2.f13907b;
                                i15 = i16;
                            } else {
                                i13 = 101;
                            }
                        }
                        i15 = i13;
                        i14 = -1;
                    }
                    if (z10) {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        iElapsedRealtime = (int) (SystemClock.elapsedRealtime() - this.f14510e);
                        j10 = j12;
                        j11 = jCurrentTimeMillis;
                    } else {
                        j10 = 0;
                        j11 = 0;
                        iElapsedRealtime = -1;
                    }
                    zaq zaqVar = dVar.f14496n;
                    zaqVar.sendMessage(zaqVar.obtainMessage(18, new i0(new com.google.android.gms.common.internal.j(this.f14508b, i15, i14, j10, j11, null, null, gCoreServiceId, iElapsedRealtime), i11, i10, i12)));
                }
            }
        }
    }
}
