package com.facebook.ads.redexgen.X;

import android.media.AudioTrack;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class AY extends Thread {
    public final /* synthetic */ AudioTrack A00;
    public final /* synthetic */ C1044Wn A01;

    public AY(C1044Wn c1044Wn, AudioTrack audioTrack) {
        this.A01 = c1044Wn;
        this.A00 = audioTrack;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() throws Throwable {
        if (C0720Jt.A02(this)) {
            return;
        }
        try {
            try {
                this.A00.flush();
                this.A00.release();
            } finally {
                this.A01.A0f.open();
            }
        } catch (Throwable th2) {
            C0720Jt.A00(th2, this);
        }
    }
}
