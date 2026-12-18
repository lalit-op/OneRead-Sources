package com.my.target.instreamads;

import android.net.Uri;
import android.view.View;

/* JADX INFO: loaded from: classes2.dex */
public interface InstreamAdPlayer {

    public interface AdPlayerListener {
        void onAdVideoCompleted();

        void onAdVideoError(String str);

        void onAdVideoPaused();

        void onAdVideoResumed();

        void onAdVideoStarted();

        void onAdVideoStopped();

        void onVolumeChanged(float f10);
    }

    void destroy();

    AdPlayerListener getAdPlayerListener();

    float getAdVideoDuration();

    float getAdVideoPosition();

    View getView();

    void pauseAdVideo();

    void playAdVideo(Uri uri, int i10, int i11);

    void playAdVideo(Uri uri, int i10, int i11, float f10);

    void resumeAdVideo();

    void setAdPlayerListener(AdPlayerListener adPlayerListener);

    void setVolume(float f10);

    void stopAdVideo();
}
