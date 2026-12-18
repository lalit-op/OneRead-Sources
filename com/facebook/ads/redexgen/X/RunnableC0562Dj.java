package com.facebook.ads.redexgen.X;

import com.facebook.ads.internal.exoplayer2.thirdparty.offline.DownloadAction;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Dj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class RunnableC0562Dj implements Runnable {
    public final /* synthetic */ RunnableC0563Dk A00;
    public final /* synthetic */ DownloadAction[] A01;

    public RunnableC0562Dj(RunnableC0563Dk runnableC0563Dk, DownloadAction[] downloadActionArr) {
        this.A00 = runnableC0563Dk;
        this.A01 = downloadActionArr;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        if (C0720Jt.A02(this)) {
            return;
        }
        try {
            if (this.A00.A00.A03) {
                return;
            }
            ArrayList arrayList = new ArrayList(this.A00.A00.A0C);
            this.A00.A00.A0C.clear();
            for (DownloadAction downloadAction : this.A01) {
                this.A00.A00.A02(downloadAction);
            }
            this.A00.A00.A02 = true;
            Iterator it = this.A00.A00.A0D.iterator();
            while (it.hasNext()) {
                ((InterfaceC0565Dm) it.next()).ABD(this.A00.A00);
            }
            if (!arrayList.isEmpty()) {
                this.A00.A00.A0C.addAll(arrayList);
                this.A00.A00.A0B();
            }
            this.A00.A00.A0A();
            for (int i10 = 0; i10 < this.A00.A00.A0C.size(); i10++) {
                RunnableC0569Dq runnableC0569Dq = (RunnableC0569Dq) this.A00.A00.A0C.get(i10);
                if (runnableC0569Dq.A06 == 0) {
                    this.A00.A00.A0D(runnableC0569Dq);
                }
            }
        } catch (Throwable th2) {
            C0720Jt.A00(th2, this);
        }
    }
}
