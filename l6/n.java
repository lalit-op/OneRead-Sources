package l6;

import android.graphics.PointF;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import android.view.animation.PathInterpolator;
import com.airbnb.lottie.parser.moshi.JsonReader;
import com.google.ads.ADRequestList;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public final class n {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static t3.i<WeakReference<Interpolator>> f13772b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final LinearInterpolator f13771a = new LinearInterpolator();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final JsonReader.a f13773c = JsonReader.a.a("t", ADRequestList.SELF, "e", "o", "i", ADRequestList.ORDER_H, "to", "ti");

    public static <T> n6.a<T> a(JsonReader jsonReader, c6.e eVar, float f10, d0<T> d0Var, boolean z10) {
        Interpolator pathInterpolator;
        Interpolator interpolator;
        T t;
        WeakReference weakReference;
        if (!z10) {
            return new n6.a<>(d0Var.j(jsonReader, f10));
        }
        jsonReader.b();
        PointF pointFB = null;
        PointF pointFB2 = null;
        T tJ = null;
        T tJ2 = null;
        PointF pointFB3 = null;
        PointF pointFB4 = null;
        boolean z11 = false;
        float fD = 0.0f;
        while (jsonReader.r()) {
            switch (jsonReader.N(f13773c)) {
                case 0:
                    fD = (float) jsonReader.D();
                    break;
                case 1:
                    tJ2 = d0Var.j(jsonReader, f10);
                    break;
                case 2:
                    tJ = d0Var.j(jsonReader, f10);
                    break;
                case 3:
                    pointFB = m.b(jsonReader, f10);
                    break;
                case 4:
                    pointFB2 = m.b(jsonReader, f10);
                    break;
                case 5:
                    z11 = jsonReader.G() == 1;
                    break;
                case 6:
                    pointFB4 = m.b(jsonReader, f10);
                    break;
                case 7:
                    pointFB3 = m.b(jsonReader, f10);
                    break;
                default:
                    jsonReader.R();
                    break;
            }
        }
        jsonReader.m();
        if (z11) {
            interpolator = f13771a;
            t = tJ2;
        } else {
            if (pointFB == null || pointFB2 == null) {
                pathInterpolator = f13771a;
            } else {
                float f11 = -f10;
                pointFB.x = m6.f.b(pointFB.x, f11, f10);
                pointFB.y = m6.f.b(pointFB.y, -100.0f, 100.0f);
                pointFB2.x = m6.f.b(pointFB2.x, f11, f10);
                float fB = m6.f.b(pointFB2.y, -100.0f, 100.0f);
                pointFB2.y = fB;
                float f12 = pointFB.x;
                float f13 = pointFB.y;
                float f14 = pointFB2.x;
                m6.g.a aVar = m6.g.f14383a;
                int i10 = f12 != 0.0f ? (int) (527 * f12) : 17;
                if (f13 != 0.0f) {
                    i10 = (int) (i10 * 31 * f13);
                }
                if (f14 != 0.0f) {
                    i10 = (int) (i10 * 31 * f14);
                }
                if (fB != 0.0f) {
                    i10 = (int) (i10 * 31 * fB);
                }
                synchronized (n.class) {
                    if (f13772b == null) {
                        f13772b = new t3.i<>();
                    }
                    weakReference = (WeakReference) f13772b.d(i10, null);
                }
                pathInterpolator = weakReference != null ? (Interpolator) weakReference.get() : null;
                if (weakReference == null || pathInterpolator == null) {
                    pointFB.x /= f10;
                    pointFB.y /= f10;
                    float f15 = pointFB2.x / f10;
                    pointFB2.x = f15;
                    float f16 = pointFB2.y / f10;
                    pointFB2.y = f16;
                    try {
                        pathInterpolator = new PathInterpolator(pointFB.x, pointFB.y, f15, f16);
                    } catch (IllegalArgumentException e4) {
                        pathInterpolator = e4.getMessage().equals("The Path cannot loop back on itself.") ? new PathInterpolator(Math.min(pointFB.x, 1.0f), pointFB.y, Math.max(pointFB2.x, 0.0f), pointFB2.y) : new LinearInterpolator();
                    }
                    try {
                        b(i10, new WeakReference(pathInterpolator));
                    } catch (ArrayIndexOutOfBoundsException unused) {
                    }
                }
            }
            interpolator = pathInterpolator;
            t = tJ;
        }
        n6.a<T> aVar2 = new n6.a<>(eVar, tJ2, t, interpolator, fD, null);
        aVar2.f14791m = pointFB4;
        aVar2.f14792n = pointFB3;
        return aVar2;
    }

    public static void b(int i10, WeakReference<Interpolator> weakReference) {
        synchronized (n.class) {
            f13772b.e(i10, weakReference);
        }
    }
}
