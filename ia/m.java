package ia;

import android.os.SystemClock;

/* JADX INFO: loaded from: classes.dex */
public final class m {
    public static com.google.android.exoplayer2.upstream.b.a a(f fVar) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        int length = fVar.length();
        int i10 = 0;
        for (int i11 = 0; i11 < length; i11++) {
            if (fVar.g(i11, jElapsedRealtime)) {
                i10++;
            }
        }
        return new com.google.android.exoplayer2.upstream.b.a(length, i10);
    }
}
