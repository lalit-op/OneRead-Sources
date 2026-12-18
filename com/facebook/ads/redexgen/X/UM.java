package com.facebook.ads.redexgen.X;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class UM implements HQ {
    public final Handler A00;

    public UM(Handler handler) {
        this.A00 = handler;
    }

    @Override // com.facebook.ads.redexgen.X.HQ
    public final Looper A72() {
        return this.A00.getLooper();
    }

    @Override // com.facebook.ads.redexgen.X.HQ
    public final Message A9w(int i10, int i11, int i12) {
        return this.A00.obtainMessage(i10, i11, i12);
    }

    @Override // com.facebook.ads.redexgen.X.HQ
    public final Message A9x(int i10, int i11, int i12, Object obj) {
        return this.A00.obtainMessage(i10, i11, i12, obj);
    }

    @Override // com.facebook.ads.redexgen.X.HQ
    public final Message A9y(int i10, Object obj) {
        return this.A00.obtainMessage(i10, obj);
    }

    @Override // com.facebook.ads.redexgen.X.HQ
    public final void AEE(int i10) {
        this.A00.removeMessages(i10);
    }

    @Override // com.facebook.ads.redexgen.X.HQ
    public final boolean AEi(int i10) {
        return this.A00.sendEmptyMessage(i10);
    }

    @Override // com.facebook.ads.redexgen.X.HQ
    public final boolean AEj(int i10, long j10) {
        return this.A00.sendEmptyMessageAtTime(i10, j10);
    }
}
