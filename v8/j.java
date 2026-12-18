package v8;

import android.media.AudioTimestamp;
import android.media.AudioTrack;
import ka.z;

/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f17047a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f17048b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f17049c;
    public long d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f17050e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f17051f;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final AudioTrack f17052a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final AudioTimestamp f17053b = new AudioTimestamp();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public long f17054c;
        public long d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public long f17055e;

        public a(AudioTrack audioTrack) {
            this.f17052a = audioTrack;
        }
    }

    public j(AudioTrack audioTrack) {
        if (z.f13456a >= 19) {
            this.f17047a = new a(audioTrack);
            a();
        } else {
            this.f17047a = null;
            b(3);
        }
    }

    public final void a() {
        if (this.f17047a != null) {
            b(0);
        }
    }

    public final void b(int i10) {
        this.f17048b = i10;
        long j10 = 10000;
        if (i10 == 0) {
            this.f17050e = 0L;
            this.f17051f = -1L;
            this.f17049c = System.nanoTime() / 1000;
        } else if (i10 != 1) {
            if (i10 == 2 || i10 == 3) {
                j10 = 10000000;
            } else {
                if (i10 != 4) {
                    throw new IllegalStateException();
                }
                j10 = 500000;
            }
        }
        this.d = j10;
    }
}
