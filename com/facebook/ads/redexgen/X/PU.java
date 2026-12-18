package com.facebook.ads.redexgen.X;

import android.media.AudioManager;
import android.os.Handler;
import android.os.Looper;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class PU implements AudioManager.OnAudioFocusChangeListener {
    public final /* synthetic */ C04106q A00;

    public PU(C04106q c04106q) {
        this.A00 = c04106q;
    }

    @Override // android.media.AudioManager.OnAudioFocusChangeListener
    public final void onAudioFocusChange(int i10) {
        new Handler(Looper.getMainLooper()).post(new C0722Jw(this, i10));
    }
}
