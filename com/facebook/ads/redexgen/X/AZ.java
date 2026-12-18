package com.facebook.ads.redexgen.X;

import android.media.AudioTrack;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class AZ extends Thread {
    public final /* synthetic */ AudioTrack A00;
    public final /* synthetic */ C1044Wn A01;

    public AZ(C1044Wn c1044Wn, AudioTrack audioTrack) {
        this.A01 = c1044Wn;
        this.A00 = audioTrack;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() throws Throwable {
        if (C0720Jt.A02(this)) {
            return;
        }
        try {
            this.A00.release();
        } catch (Throwable th2) {
            C0720Jt.A00(th2, this);
        }
    }
}
