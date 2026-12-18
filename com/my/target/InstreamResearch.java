package com.my.target;

import android.content.Context;
import android.view.View;
import com.my.target.common.BaseAd;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public class InstreamResearch extends BaseAd {
    private t2 banner;
    private final Context context;
    private final int duration;
    private int lastPosition;
    private InstreamResearchListener listener;
    private x7 researchProgressTracker;
    private b8 researchViewabilityTracker;
    private int state;

    public interface InstreamResearchListener {
        void onLoad(InstreamResearch instreamResearch);

        void onNoData(InstreamResearch instreamResearch, String str);
    }

    private InstreamResearch(int i10, int i11, Context context) {
        super(i10, "instreamresearch");
        this.state = 0;
        this.lastPosition = -1;
        this.duration = i11;
        this.context = context;
        c9.c("Instream research ad created. Version - 5.16.5");
    }

    private String getReadableState(int i10) {
        if (i10 == 0) {
            return "idle";
        }
        if (i10 == 1) {
            return "started";
        }
        if (i10 != 2) {
            return i10 != 3 ? "unknown" : "completed";
        }
        return "paused";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleResult(w2 w2Var, String str) {
        if (w2Var != null) {
            t2 t2VarC = w2Var.c();
            this.banner = t2VarC;
            if (t2VarC != null) {
                this.researchProgressTracker = x7.a(t2VarC.getStatHolder());
                this.researchViewabilityTracker = b8.a(this.banner.getStatHolder());
                InstreamResearchListener instreamResearchListener = this.listener;
                if (instreamResearchListener != null) {
                    instreamResearchListener.onLoad(this);
                    return;
                }
                return;
            }
        }
        InstreamResearchListener instreamResearchListener2 = this.listener;
        if (instreamResearchListener2 != null) {
            instreamResearchListener2.onNoData(this, str);
        }
    }

    public static InstreamResearch newResearch(int i10, int i11, Context context) {
        return new InstreamResearch(i10, i11, context);
    }

    private void trackEvent(String str) {
        t2 t2Var = this.banner;
        if (t2Var != null) {
            ArrayList<w8> arrayListB = t2Var.getStatHolder().b(str);
            if (arrayListB.isEmpty()) {
                return;
            }
            y8.a(arrayListB, this.context);
        }
    }

    public void load() {
        u2.a(this.adConfig, this.metricFactory, this.duration).a(new q8.m(this, 4)).a(this.metricFactory.a(), this.context);
    }

    public void registerPlayerView(View view) {
        b8 b8Var = this.researchViewabilityTracker;
        if (b8Var != null) {
            b8Var.a(view);
        }
    }

    public void setListener(InstreamResearchListener instreamResearchListener) {
        this.listener = instreamResearchListener;
    }

    public void trackFullscreen(boolean z10) {
        trackEvent(z10 ? "fullscreenOn" : "fullscreenOff");
    }

    public void trackMute(boolean z10) {
        trackEvent(z10 ? "volumeOff" : "volumeOn");
    }

    public void trackPause() {
        if (this.state == 1) {
            trackEvent("playbackPaused");
            this.state = 2;
        } else {
            c9.b("InstreamResearch: Unable to track pause, wrong state " + getReadableState(this.state));
        }
    }

    public void trackProgress(float f10) {
        if (this.state < 1) {
            trackEvent("playbackStarted");
            this.state = 1;
        }
        if (this.state > 1) {
            c9.a("InstreamResearch: Unable to track progress while state is - " + getReadableState(this.state));
            return;
        }
        int iRound = Math.round(f10);
        int i10 = this.lastPosition;
        if (iRound < i10) {
            trackEvent("rewind");
        } else if (iRound == i10) {
            return;
        }
        this.lastPosition = iRound;
        b8 b8Var = this.researchViewabilityTracker;
        if (b8Var != null) {
            b8Var.b(iRound);
        }
        x7 x7Var = this.researchProgressTracker;
        if (x7Var != null) {
            x7Var.a(iRound, this.duration, this.context);
        }
    }

    public void trackResume() {
        if (this.state == 2) {
            trackEvent("playbackResumed");
            this.state = 1;
        } else {
            c9.b("InstreamResearch: VideoAdTracker error - unable to track resume, wrong state " + getReadableState(this.state));
        }
    }

    public void unregisterPlayerView() {
        b8 b8Var = this.researchViewabilityTracker;
        if (b8Var != null) {
            b8Var.a((View) null);
        }
    }
}
