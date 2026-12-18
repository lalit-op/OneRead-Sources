package com.google.android.exoplayer2.source.hls;

import com.google.android.exoplayer2.drm.DrmSession;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import u9.z;

/* JADX INFO: loaded from: classes.dex */
public final class l implements z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f6599a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final m f6600b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f6601c = -1;

    public l(m mVar, int i10) {
        this.f6600b = mVar;
        this.f6599a = i10;
    }

    @Override // u9.z
    public final boolean a() {
        int i10 = this.f6601c;
        if (i10 == -3) {
            return true;
        }
        if ((i10 == -1 || i10 == -3 || i10 == -2) ? false : true) {
            m mVar = this.f6600b;
            if (!mVar.C() && mVar.f6626v[i10].s(mVar.f6604a0)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:48:0x00cd, code lost:
    
        if (r8.get(0).K == false) goto L80;
     */
    @Override // u9.z
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int b(t1.b r24, com.google.android.exoplayer2.decoder.DecoderInputBuffer r25, int r26) {
        /*
            Method dump skipped, instruction units count: 321
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.source.hls.l.b(t1.b, com.google.android.exoplayer2.decoder.DecoderInputBuffer, int):int");
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0030  */
    public final void c() {
        ka.a.c(this.f6601c == -1);
        m mVar = this.f6600b;
        mVar.v();
        mVar.K.getClass();
        int[] iArr = mVar.K;
        int i10 = this.f6599a;
        int i11 = iArr[i10];
        if (i11 != -1) {
            boolean[] zArr = mVar.N;
            if (zArr[i11]) {
                i11 = -2;
            } else {
                zArr[i11] = true;
            }
        } else if (mVar.J.contains(mVar.I.a(i10))) {
            i11 = -3;
        } else {
            i11 = -2;
        }
        this.f6601c = i11;
    }

    @Override // u9.z
    public final void d() throws DrmSession.DrmSessionException, SampleQueueMappingException {
        int i10 = this.f6601c;
        m mVar = this.f6600b;
        if (i10 == -2) {
            mVar.v();
            throw new SampleQueueMappingException(mVar.I.a(this.f6599a).f16569c[0].f6183l);
        }
        if (i10 == -1) {
            mVar.E();
            return;
        }
        if (i10 != -3) {
            mVar.E();
            m.c cVar = mVar.f6626v[i10];
            DrmSession drmSession = cVar.f16700h;
            if (drmSession == null || drmSession.getState() != 1) {
                return;
            }
            DrmSession.DrmSessionException drmSessionExceptionA = cVar.f16700h.a();
            drmSessionExceptionA.getClass();
            throw drmSessionExceptionA;
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0053  */
    /* JADX WARN: Code duplicated, block: B:38:0x0077  */
    @Override // u9.z
    public final int e(long j10) {
        i next;
        i iVar;
        int i10 = this.f6601c;
        boolean z10 = true;
        if (!((i10 == -1 || i10 == -3 || i10 == -2) ? false : true)) {
            return 0;
        }
        m mVar = this.f6600b;
        if (mVar.C()) {
            return 0;
        }
        m.c cVar = mVar.f6626v[i10];
        int iQ = cVar.q(j10, mVar.f6604a0);
        ArrayList<i> arrayList = mVar.f6619n;
        if (!(arrayList instanceof Collection)) {
            Iterator<i> it = arrayList.iterator();
            if (it.hasNext()) {
                do {
                    next = it.next();
                } while (it.hasNext());
                iVar = next;
            } else {
                iVar = null;
            }
        } else if (arrayList.isEmpty()) {
            iVar = null;
        } else {
            iVar = arrayList.get(arrayList.size() - 1);
        }
        i iVar2 = iVar;
        if (iVar2 != null && !iVar2.K) {
            iQ = Math.min(iQ, iVar2.d(i10) - (cVar.f16709q + cVar.f16711s));
        }
        synchronized (cVar) {
            if (iQ >= 0) {
                try {
                    if (cVar.f16711s + iQ > cVar.f16708p) {
                        z10 = false;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            } else {
                z10 = false;
            }
            ka.a.c(z10);
            cVar.f16711s += iQ;
        }
        return iQ;
    }
}
