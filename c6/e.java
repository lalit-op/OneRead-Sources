package c6;

import android.graphics.Rect;
import com.airbnb.lottie.model.layer.Layer;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Map<String, List<Layer>> f4904c;
    public Map<String, m> d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Map<String, h6.b> f4905e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public List<h6.g> f4906f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public t3.i<h6.c> f4907g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public t3.e<Layer> f4908h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public List<Layer> f4909i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Rect f4910j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f4911k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f4912l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f4913m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f4914n;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final t f4902a = new t();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashSet<String> f4903b = new HashSet<>();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f4915o = 0;

    public final void a(String str) {
        m6.c.b(str);
        this.f4903b.add(str);
    }

    public final float b() {
        return (long) (((this.f4912l - this.f4911k) / this.f4913m) * 1000.0f);
    }

    public final h6.g c(String str) {
        this.f4906f.size();
        for (int i10 = 0; i10 < this.f4906f.size(); i10++) {
            h6.g gVar = this.f4906f.get(i10);
            String str2 = gVar.f11814a;
            boolean z10 = true;
            if (!str2.equalsIgnoreCase(str) && (!str2.endsWith("\r") || !str2.substring(0, str2.length() - 1).equalsIgnoreCase(str))) {
                z10 = false;
            }
            if (z10) {
                return gVar;
            }
        }
        return null;
    }

    public final Layer d(long j10) {
        return (Layer) this.f4908h.e(j10, null);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("LottieComposition:\n");
        Iterator<Layer> it = this.f4909i.iterator();
        while (it.hasNext()) {
            sb2.append(it.next().a("\t"));
        }
        return sb2.toString();
    }
}
