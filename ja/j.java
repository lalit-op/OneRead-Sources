package ja;

import android.net.Uri;
import com.google.android.exoplayer2.i0;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final /* synthetic */ int f13048k = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Uri f13049a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f13050b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f13051c;
    public final byte[] d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Map<String, String> f13052e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f13053f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f13054g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f13055h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f13056i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Object f13057j;

    static {
        i0.a("goog.exo.datasource");
    }

    public j(Uri uri, long j10, int i10, byte[] bArr, Map<String, String> map, long j11, long j12, String str, int i11, Object obj) {
        byte[] bArr2 = bArr;
        boolean z10 = true;
        ka.a.c(j10 + j11 >= 0);
        ka.a.c(j11 >= 0);
        if (j12 <= 0 && j12 != -1) {
            z10 = false;
        }
        ka.a.c(z10);
        this.f13049a = uri;
        this.f13050b = j10;
        this.f13051c = i10;
        this.d = (bArr2 == null || bArr2.length == 0) ? null : bArr2;
        this.f13052e = Collections.unmodifiableMap(new HashMap(map));
        this.f13053f = j11;
        this.f13054g = j12;
        this.f13055h = str;
        this.f13056i = i11;
        this.f13057j = obj;
    }

    public final String toString() {
        String str;
        int i10 = this.f13051c;
        if (i10 == 1) {
            str = "GET";
        } else if (i10 == 2) {
            str = "POST";
        } else {
            if (i10 != 3) {
                throw new IllegalStateException();
            }
            str = "HEAD";
        }
        String strValueOf = String.valueOf(this.f13049a);
        int length = strValueOf.length() + str.length() + 70;
        String str2 = this.f13055h;
        StringBuilder sbF = a.a.f(a.j.f(str2, length), "DataSpec[", str, " ", strValueOf);
        sbF.append(", ");
        sbF.append(this.f13053f);
        sbF.append(", ");
        sbF.append(this.f13054g);
        sbF.append(", ");
        sbF.append(str2);
        sbF.append(", ");
        return a.j.j(sbF, this.f13056i, "]");
    }
}
