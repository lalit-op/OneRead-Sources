package com.facebook.ads.redexgen.X;

import android.net.Uri;
import android.view.View;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: assets/audience_network.dex */
public interface Q5 {
    void A87();

    boolean A8I();

    boolean A8J();

    boolean A8q();

    void ADO(boolean z10, int i10);

    void AFH(int i10);

    void AFM(PK pk, int i10);

    void AFT(int i10);

    void destroy();

    int getCurrentPosition();

    int getDuration();

    long getInitialBufferTime();

    PK getStartReason();

    Q7 getState();

    int getVideoHeight();

    int getVideoWidth();

    View getView();

    float getVolume();

    void seekTo(int i10);

    void setBackgroundPlaybackEnabled(boolean z10);

    void setControlsAnchorView(View view);

    void setFullScreen(boolean z10);

    void setRequestedVolume(float f10);

    void setVideoMPD(@Nullable String str);

    void setVideoStateChangeListener(@Nullable Q8 q10);

    void setup(Uri uri);
}
