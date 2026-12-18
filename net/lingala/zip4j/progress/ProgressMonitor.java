package net.lingala.zip4j.progress;

/* JADX INFO: loaded from: classes2.dex */
public final class ProgressMonitor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public State f14917a = State.READY;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f14918b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f14919c;

    public enum State {
        READY,
        BUSY
    }

    public enum Task {
        NONE,
        ADD_ENTRY,
        REMOVE_ENTRY,
        CALCULATE_CRC,
        EXTRACT_ENTRY,
        MERGE_ZIP_FILES,
        SET_COMMENT,
        RENAME_FILE
    }

    public final void a(long j10) {
        long j11 = this.f14919c + j10;
        this.f14919c = j11;
        long j12 = this.f14918b;
        if (j12 > 0) {
            long j13 = (j11 * 100) / j12;
        }
    }
}
