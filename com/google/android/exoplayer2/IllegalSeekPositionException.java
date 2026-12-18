package com.google.android.exoplayer2;

/* JADX INFO: loaded from: classes.dex */
public final class IllegalSeekPositionException extends IllegalStateException {
    public final long positionMs;
    public final l1 timeline;
    public final int windowIndex;

    public IllegalSeekPositionException(l1 l1Var, int i10, long j10) {
        this.timeline = l1Var;
        this.windowIndex = i10;
        this.positionMs = j10;
    }
}
