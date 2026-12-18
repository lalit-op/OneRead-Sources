package v8;

import android.media.AudioAttributes;
import android.os.Bundle;
import ka.z;

/* JADX INFO: loaded from: classes.dex */
public final class d implements com.google.android.exoplayer2.h {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final d f17027g = new d(0, 0, 1, 1, 0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f17028a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f17029b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f17030c;
    public final int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f17031e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public AudioAttributes f17032f;

    public static final class a {
        public static void a(AudioAttributes.Builder builder, int i10) {
            builder.setAllowedCapturePolicy(i10);
        }
    }

    public static final class b {
        public static void a(AudioAttributes.Builder builder, int i10) {
            try {
                builder.getClass().getMethod("setSpatializationBehavior", Integer.TYPE).invoke(builder, Integer.valueOf(i10));
            } catch (Exception unused) {
            }
        }
    }

    public d(int i10, int i11, int i12, int i13, int i14) {
        this.f17028a = i10;
        this.f17029b = i11;
        this.f17030c = i12;
        this.d = i13;
        this.f17031e = i14;
    }

    public static String b(int i10) {
        return Integer.toString(i10, 36);
    }

    public final AudioAttributes a() {
        if (this.f17032f == null) {
            AudioAttributes.Builder usage = new AudioAttributes.Builder().setContentType(this.f17028a).setFlags(this.f17029b).setUsage(this.f17030c);
            int i10 = z.f13456a;
            if (i10 >= 29) {
                a.a(usage, this.d);
            }
            if (i10 >= 32) {
                b.a(usage, this.f17031e);
            }
            this.f17032f = usage.build();
        }
        return this.f17032f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || d.class != obj.getClass()) {
            return false;
        }
        d dVar = (d) obj;
        return this.f17028a == dVar.f17028a && this.f17029b == dVar.f17029b && this.f17030c == dVar.f17030c && this.d == dVar.d && this.f17031e == dVar.f17031e;
    }

    public final int hashCode() {
        return ((((((((527 + this.f17028a) * 31) + this.f17029b) * 31) + this.f17030c) * 31) + this.d) * 31) + this.f17031e;
    }

    @Override // com.google.android.exoplayer2.h
    public final Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putInt(b(0), this.f17028a);
        bundle.putInt(b(1), this.f17029b);
        bundle.putInt(b(2), this.f17030c);
        bundle.putInt(b(3), this.d);
        bundle.putInt(b(4), this.f17031e);
        return bundle;
    }
}
