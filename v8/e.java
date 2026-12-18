package v8;

import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.AudioTrack;
import com.google.common.collect.ImmutableList;
import com.google.common.primitives.Ints;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final e f17033c = new e(new int[]{2}, 8);
    public static final e d = new e(new int[]{2, 5, 6}, 8);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int[] f17034e = {5, 6, 18, 17, 14, 7, 8};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int[] f17035a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f17036b;

    public static final class a {
        public static int[] a() {
            ImmutableList.a aVarBuilder = ImmutableList.builder();
            for (int i10 : e.f17034e) {
                if (AudioTrack.isDirectPlaybackSupported(new AudioFormat.Builder().setChannelMask(12).setEncoding(i10).setSampleRate(48000).build(), new AudioAttributes.Builder().setUsage(1).setContentType(3).setFlags(0).build())) {
                    aVarBuilder.c(Integer.valueOf(i10));
                }
            }
            aVarBuilder.c(2);
            return Ints.K(aVarBuilder.f());
        }
    }

    public e(int[] iArr, int i10) {
        if (iArr != null) {
            int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length);
            this.f17035a = iArrCopyOf;
            Arrays.sort(iArrCopyOf);
        } else {
            this.f17035a = new int[0];
        }
        this.f17036b = i10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Arrays.equals(this.f17035a, eVar.f17035a) && this.f17036b == eVar.f17036b;
    }

    public final int hashCode() {
        return (Arrays.hashCode(this.f17035a) * 31) + this.f17036b;
    }

    public final String toString() {
        String string = Arrays.toString(this.f17035a);
        StringBuilder sb2 = new StringBuilder(a.j.f(string, 67));
        sb2.append("AudioCapabilities[maxChannelCount=");
        sb2.append(this.f17036b);
        sb2.append(", supportedEncodings=");
        sb2.append(string);
        sb2.append("]");
        return sb2.toString();
    }
}
