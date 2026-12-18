package com.google.android.exoplayer2;

import android.media.AudioManager;
import com.my.target.z3;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5943a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f5944b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ AudioManager.OnAudioFocusChangeListener f5945c;

    public /* synthetic */ c(AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener, int i10, int i11) {
        this.f5943a = i11;
        this.f5945c = onAudioFocusChangeListener;
        this.f5944b = i10;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0047  */
    @Override // java.lang.Runnable
    public final void run() {
        int i10;
        int i11 = this.f5943a;
        int i12 = this.f5944b;
        AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener = this.f5945c;
        switch (i11) {
            case 0:
                d dVar = ((d.a) onAudioFocusChangeListener).f5955b;
                dVar.getClass();
                if (i12 == -3 || i12 == -2) {
                    if (i12 == -2) {
                        dVar.b(0);
                        i10 = 2;
                    } else {
                        v8.d dVar2 = dVar.d;
                        if (dVar2 != null && dVar2.f17028a == 1) {
                            dVar.b(0);
                            i10 = 2;
                        } else {
                            i10 = 3;
                        }
                    }
                    dVar.d(i10);
                } else if (i12 == -1) {
                    dVar.b(-1);
                    dVar.a();
                } else if (i12 == 1) {
                    dVar.d(1);
                    dVar.b(1);
                } else {
                    a.a.m(38, "Unknown focus change type: ", i12, "AudioFocusManager");
                }
                break;
            default:
                ((z3) onAudioFocusChangeListener).b(i12);
                break;
        }
    }
}
