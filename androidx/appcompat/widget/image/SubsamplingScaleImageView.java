package androidx.appcompat.widget.image;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Handler;
import android.os.Message;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.Log;
import android.util.TypedValue;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import androidx.appcompat.widget.image.decoder.SkiaImageDecoder;
import androidx.appcompat.widget.image.decoder.SkiaImageRegionDecoder;
import androidx.appcompat.widget.wps.fc.openxml4j.opc.PackagingURIHelper;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: loaded from: classes.dex */
public class SubsamplingScaleImageView extends View {
    public static Bitmap.Config E0;
    public PointF A;
    public PointF B;
    public Float C;
    public PointF D;
    public PointF E;
    public int F;
    public int G;
    public int H;
    public boolean I;
    public boolean J;
    public boolean K;
    public int L;
    public GestureDetector M;
    public GestureDetector N;
    public y0.d O;
    public final ReentrantReadWriteLock P;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Bitmap f2329a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public y0.b<? extends y0.c> f2330a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f2331b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public y0.b<? extends y0.d> f2332b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f2333c;
    public PointF c0;
    public Uri d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public float f2334d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f2335e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final float f2336e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public LinkedHashMap f2337f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public float f2338f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f2339g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public boolean f2340g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f2341h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public PointF f2342h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f2343i;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public PointF f2344i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f2345j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public PointF f2346j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f2347k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public d f2348k0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f2349l;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public boolean f2350l0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f2351m;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public boolean f2352m0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f2353n;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public View.OnLongClickListener f2354n0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f2355o;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public final Handler f2356o0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Executor f2357p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public Paint f2358p0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f2359q;
    public Paint q0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f2360r;
    public Paint r0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f2361s;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public Paint f2362s0;
    public boolean t;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public i f2363t0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public float f2364u;
    public Matrix u0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f2365v;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public RectF f2366v0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f2367w;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public final float[] f2368w0;
    public float x;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public final float[] f2369x0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public float f2370y;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public final float f2371y0;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public PointF f2372z;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public static final List<Integer> f2328z0 = Arrays.asList(0, 90, Integer.valueOf(ShapeTypes.MATH_EQUAL), 270, -1);
    public static final List<Integer> A0 = Arrays.asList(1, 2, 3);
    public static final List<Integer> B0 = Arrays.asList(2, 1);
    public static final List<Integer> C0 = Arrays.asList(1, 2, 3);
    public static final List<Integer> D0 = Arrays.asList(2, 1, 3, 4);

    public class a implements Handler.Callback {
        public a() {
        }

        @Override // android.os.Handler.Callback
        public final boolean handleMessage(Message message) {
            SubsamplingScaleImageView subsamplingScaleImageView;
            View.OnLongClickListener onLongClickListener;
            if (message.what == 1 && (onLongClickListener = (subsamplingScaleImageView = SubsamplingScaleImageView.this).f2354n0) != null) {
                subsamplingScaleImageView.L = 0;
                SubsamplingScaleImageView.super.setOnLongClickListener(onLongClickListener);
                subsamplingScaleImageView.performLongClick();
                SubsamplingScaleImageView.super.setOnLongClickListener(null);
            }
            return true;
        }
    }

    public class b extends GestureDetector.SimpleOnGestureListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Context f2374a;

        public b(Context context) {
            this.f2374a = context;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public final boolean onDoubleTap(MotionEvent motionEvent) {
            SubsamplingScaleImageView subsamplingScaleImageView = SubsamplingScaleImageView.this;
            if (!subsamplingScaleImageView.f2361s || !subsamplingScaleImageView.f2350l0 || subsamplingScaleImageView.f2372z == null) {
                return onDoubleTapEvent(motionEvent);
            }
            subsamplingScaleImageView.setGestureDetector(this.f2374a);
            PointF pointF = null;
            if (!subsamplingScaleImageView.t) {
                PointF pointF2 = new PointF(motionEvent.getX(), motionEvent.getY());
                float f10 = pointF2.x;
                float f11 = pointF2.y;
                PointF pointF3 = new PointF();
                PointF pointF4 = subsamplingScaleImageView.f2372z;
                if (pointF4 != null) {
                    float f12 = f10 - pointF4.x;
                    float f13 = subsamplingScaleImageView.x;
                    pointF3.set(f12 / f13, (f11 - pointF4.y) / f13);
                    pointF = pointF3;
                }
                subsamplingScaleImageView.j(pointF, new PointF(motionEvent.getX(), motionEvent.getY()));
                return true;
            }
            subsamplingScaleImageView.c0 = new PointF(motionEvent.getX(), motionEvent.getY());
            PointF pointF5 = subsamplingScaleImageView.f2372z;
            subsamplingScaleImageView.A = new PointF(pointF5.x, pointF5.y);
            subsamplingScaleImageView.f2370y = subsamplingScaleImageView.x;
            subsamplingScaleImageView.K = true;
            subsamplingScaleImageView.I = true;
            subsamplingScaleImageView.f2338f0 = -1.0f;
            PointF pointF6 = subsamplingScaleImageView.c0;
            float f14 = pointF6.x;
            float f15 = pointF6.y;
            PointF pointF7 = new PointF();
            PointF pointF8 = subsamplingScaleImageView.f2372z;
            if (pointF8 != null) {
                float f16 = f14 - pointF8.x;
                float f17 = subsamplingScaleImageView.x;
                pointF7.set(f16 / f17, (f15 - pointF8.y) / f17);
                pointF = pointF7;
            }
            subsamplingScaleImageView.f2344i0 = pointF;
            subsamplingScaleImageView.f2346j0 = new PointF(motionEvent.getX(), motionEvent.getY());
            PointF pointF9 = subsamplingScaleImageView.f2344i0;
            subsamplingScaleImageView.f2342h0 = new PointF(pointF9.x, pointF9.y);
            subsamplingScaleImageView.f2340g0 = false;
            return false;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f10, float f11) {
            SubsamplingScaleImageView subsamplingScaleImageView = SubsamplingScaleImageView.this;
            if (!subsamplingScaleImageView.f2360r || !subsamplingScaleImageView.f2350l0 || subsamplingScaleImageView.f2372z == null || motionEvent == null || motionEvent2 == null || ((Math.abs(motionEvent.getX() - motionEvent2.getX()) <= 50.0f && Math.abs(motionEvent.getY() - motionEvent2.getY()) <= 50.0f) || ((Math.abs(f10) <= 500.0f && Math.abs(f11) <= 500.0f) || subsamplingScaleImageView.I))) {
                return super.onFling(motionEvent, motionEvent2, f10, f11);
            }
            PointF pointF = subsamplingScaleImageView.f2372z;
            PointF pointF2 = new PointF((f10 * 0.25f) + pointF.x, (f11 * 0.25f) + pointF.y);
            e eVar = subsamplingScaleImageView.new e(new PointF(((subsamplingScaleImageView.getWidth() / 2) - pointF2.x) / subsamplingScaleImageView.x, ((subsamplingScaleImageView.getHeight() / 2) - pointF2.y) / subsamplingScaleImageView.x));
            if (!SubsamplingScaleImageView.B0.contains(1)) {
                throw new IllegalArgumentException("Unknown easing type: 1");
            }
            eVar.f2391e = 1;
            eVar.f2394h = false;
            eVar.f2392f = 3;
            eVar.a();
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
            SubsamplingScaleImageView.this.performClick();
            return true;
        }
    }

    public class c extends GestureDetector.SimpleOnGestureListener {
        public c() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
            SubsamplingScaleImageView.this.performClick();
            return true;
        }
    }

    public static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public float f2377a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float f2378b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public PointF f2379c;
        public PointF d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public PointF f2380e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public PointF f2381f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public PointF f2382g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public long f2383h = 500;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public boolean f2384i = true;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f2385j = 2;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public int f2386k = 1;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public long f2387l = System.currentTimeMillis();
    }

    public final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final float f2388a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final PointF f2389b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final PointF f2390c;
        public long d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f2391e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f2392f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public boolean f2393g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public boolean f2394h;

        public e(float f10, PointF pointF) {
            this.d = 500L;
            this.f2391e = 2;
            this.f2392f = 1;
            this.f2393g = true;
            this.f2394h = true;
            this.f2388a = f10;
            this.f2389b = pointF;
            this.f2390c = null;
        }

        public final void a() {
            SubsamplingScaleImageView subsamplingScaleImageView = SubsamplingScaleImageView.this;
            d dVar = subsamplingScaleImageView.f2348k0;
            int width = (((subsamplingScaleImageView.getWidth() - subsamplingScaleImageView.getPaddingRight()) - subsamplingScaleImageView.getPaddingLeft()) / 2) + subsamplingScaleImageView.getPaddingLeft();
            int height = (((subsamplingScaleImageView.getHeight() - subsamplingScaleImageView.getPaddingBottom()) - subsamplingScaleImageView.getPaddingTop()) / 2) + subsamplingScaleImageView.getPaddingTop();
            float fMin = Math.min(subsamplingScaleImageView.f2343i, Math.max(subsamplingScaleImageView.q(), this.f2388a));
            boolean z10 = this.f2394h;
            PointF pointF = this.f2389b;
            if (z10) {
                float f10 = pointF.x;
                float f11 = pointF.y;
                PointF pointF2 = new PointF();
                PointF pointFC = subsamplingScaleImageView.C(f10, f11, fMin);
                pointF2.set((((((subsamplingScaleImageView.getWidth() - subsamplingScaleImageView.getPaddingRight()) - subsamplingScaleImageView.getPaddingLeft()) / 2) + subsamplingScaleImageView.getPaddingLeft()) - pointFC.x) / fMin, (((((subsamplingScaleImageView.getHeight() - subsamplingScaleImageView.getPaddingBottom()) - subsamplingScaleImageView.getPaddingTop()) / 2) + subsamplingScaleImageView.getPaddingTop()) - pointFC.y) / fMin);
                pointF = pointF2;
            }
            d dVar2 = new d();
            subsamplingScaleImageView.f2348k0 = dVar2;
            dVar2.f2377a = subsamplingScaleImageView.x;
            dVar2.f2378b = fMin;
            dVar2.f2387l = System.currentTimeMillis();
            d dVar3 = subsamplingScaleImageView.f2348k0;
            dVar3.f2380e = pointF;
            dVar3.f2379c = subsamplingScaleImageView.getCenter();
            d dVar4 = subsamplingScaleImageView.f2348k0;
            dVar4.d = pointF;
            dVar4.f2381f = subsamplingScaleImageView.z(pointF);
            subsamplingScaleImageView.f2348k0.f2382g = new PointF(width, height);
            d dVar5 = subsamplingScaleImageView.f2348k0;
            dVar5.f2383h = this.d;
            dVar5.f2384i = this.f2393g;
            dVar5.f2385j = this.f2391e;
            dVar5.f2386k = this.f2392f;
            dVar5.f2387l = System.currentTimeMillis();
            subsamplingScaleImageView.f2348k0.getClass();
            PointF pointF3 = this.f2390c;
            if (pointF3 != null) {
                float f12 = pointF3.x;
                PointF pointF4 = subsamplingScaleImageView.f2348k0.f2379c;
                float f13 = f12 - (pointF4.x * fMin);
                float f14 = pointF3.y - (pointF4.y * fMin);
                PointF pointF5 = new PointF(f13, f14);
                subsamplingScaleImageView.m(true, new i(fMin, pointF5));
                subsamplingScaleImageView.f2348k0.f2382g = new PointF((pointF5.x - f13) + pointF3.x, (pointF5.y - f14) + pointF3.y);
            }
            subsamplingScaleImageView.invalidate();
        }

        public e(float f10, PointF pointF, PointF pointF2) {
            this.d = 500L;
            this.f2391e = 2;
            this.f2392f = 1;
            this.f2393g = true;
            this.f2394h = true;
            this.f2388a = f10;
            this.f2389b = pointF;
            this.f2390c = pointF2;
        }

        public e(PointF pointF) {
            this.d = 500L;
            this.f2391e = 2;
            this.f2392f = 1;
            this.f2393g = true;
            this.f2394h = true;
            this.f2388a = SubsamplingScaleImageView.this.x;
            this.f2389b = pointF;
            this.f2390c = null;
        }
    }

    public static class f extends AsyncTask<Void, Void, Integer> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final WeakReference<SubsamplingScaleImageView> f2396a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final WeakReference<Context> f2397b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final WeakReference<y0.b<? extends y0.c>> f2398c;
        public final Uri d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final boolean f2399e = false;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public Bitmap f2400f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public Exception f2401g;

        public f(SubsamplingScaleImageView subsamplingScaleImageView, Context context, y0.b bVar, Uri uri) {
            this.f2396a = new WeakReference<>(subsamplingScaleImageView);
            this.f2397b = new WeakReference<>(context);
            this.f2398c = new WeakReference<>(bVar);
            this.d = uri;
        }

        @Override // android.os.AsyncTask
        public final Integer doInBackground(Void[] voidArr) {
            Uri uri = this.d;
            try {
                String string = uri.toString();
                Context context = this.f2397b.get();
                y0.b<? extends y0.c> bVar = this.f2398c.get();
                SubsamplingScaleImageView subsamplingScaleImageView = this.f2396a.get();
                if (context != null && bVar != null && subsamplingScaleImageView != null) {
                    List<Integer> list = SubsamplingScaleImageView.f2328z0;
                    subsamplingScaleImageView.i("BitmapLoadTask.doInBackground", new Object[0]);
                    this.f2400f = bVar.a().a(context, uri);
                    return Integer.valueOf(SubsamplingScaleImageView.d(subsamplingScaleImageView, context, string));
                }
            } catch (Exception e4) {
                List<Integer> list2 = SubsamplingScaleImageView.f2328z0;
                Log.e("SubsamplingScaleImageView", "Failed to load bitmap", e4);
                this.f2401g = e4;
            } catch (OutOfMemoryError e10) {
                List<Integer> list3 = SubsamplingScaleImageView.f2328z0;
                Log.e("SubsamplingScaleImageView", "Failed to load bitmap - OutOfMemoryError", e10);
                this.f2401g = new RuntimeException(e10);
            }
            return null;
        }

        @Override // android.os.AsyncTask
        public final void onPostExecute(Integer num) {
            Integer num2 = num;
            SubsamplingScaleImageView subsamplingScaleImageView = this.f2396a.get();
            if (subsamplingScaleImageView != null) {
                Bitmap bitmap = this.f2400f;
                if (bitmap == null || num2 == null) {
                    if (this.f2401g != null) {
                        List<Integer> list = SubsamplingScaleImageView.f2328z0;
                        return;
                    }
                    return;
                }
                if (this.f2399e) {
                    List<Integer> list2 = SubsamplingScaleImageView.f2328z0;
                    subsamplingScaleImageView.r(bitmap);
                    return;
                }
                int iIntValue = num2.intValue();
                List<Integer> list3 = SubsamplingScaleImageView.f2328z0;
                synchronized (subsamplingScaleImageView) {
                    subsamplingScaleImageView.i("onImageLoaded", new Object[0]);
                    int i10 = subsamplingScaleImageView.F;
                    if (i10 > 0 && subsamplingScaleImageView.G > 0 && (i10 != bitmap.getWidth() || subsamplingScaleImageView.G != bitmap.getHeight())) {
                        subsamplingScaleImageView.v(false);
                    }
                    Bitmap bitmap2 = subsamplingScaleImageView.f2329a;
                    if (bitmap2 != null && !subsamplingScaleImageView.f2333c) {
                        bitmap2.recycle();
                    }
                    subsamplingScaleImageView.f2331b = false;
                    subsamplingScaleImageView.f2333c = false;
                    subsamplingScaleImageView.f2329a = bitmap;
                    subsamplingScaleImageView.F = bitmap.getWidth();
                    subsamplingScaleImageView.G = bitmap.getHeight();
                    subsamplingScaleImageView.H = iIntValue;
                    boolean zH = subsamplingScaleImageView.h();
                    boolean zG = subsamplingScaleImageView.g();
                    if (zH || zG) {
                        subsamplingScaleImageView.invalidate();
                        subsamplingScaleImageView.requestLayout();
                    }
                }
            }
        }
    }

    public interface g {
    }

    public interface h {
    }

    public static class i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public float f2402a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final PointF f2403b;

        public i(float f10, PointF pointF) {
            this.f2402a = f10;
            this.f2403b = pointF;
        }
    }

    public static class j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Rect f2404a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f2405b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Bitmap f2406c;
        public boolean d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f2407e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public Rect f2408f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public Rect f2409g;
    }

    public static class k extends AsyncTask<Void, Void, Bitmap> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final WeakReference<SubsamplingScaleImageView> f2410a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final WeakReference<y0.d> f2411b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final WeakReference<j> f2412c;
        public Exception d;

        public k(SubsamplingScaleImageView subsamplingScaleImageView, y0.d dVar, j jVar) {
            this.f2410a = new WeakReference<>(subsamplingScaleImageView);
            this.f2411b = new WeakReference<>(dVar);
            this.f2412c = new WeakReference<>(jVar);
            jVar.d = true;
        }

        /* JADX WARN: Code duplicated, block: B:22:0x007f A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:23:0x0081 A[Catch: OutOfMemoryError -> 0x0084, Exception -> 0x0094, TRY_LEAVE, TryCatch #3 {Exception -> 0x0094, OutOfMemoryError -> 0x0084, blocks: (B:3:0x0004, B:7:0x0023, B:9:0x002b, B:11:0x002f, B:15:0x0062, B:18:0x006c, B:20:0x0075, B:21:0x007e, B:23:0x0081, B:12:0x004d, B:14:0x0053, B:17:0x006a), top: B:32:0x0004, inners: #1 }] */
        @Override // android.os.AsyncTask
        public final Bitmap doInBackground(Void[] voidArr) {
            try {
                SubsamplingScaleImageView subsamplingScaleImageView = this.f2410a.get();
                y0.d dVar = this.f2411b.get();
                j jVar = this.f2412c.get();
                if (dVar != null && jVar != null && subsamplingScaleImageView != null) {
                    ReentrantReadWriteLock reentrantReadWriteLock = subsamplingScaleImageView.P;
                    if (dVar.a() && jVar.f2407e) {
                        Object[] objArr = {jVar.f2404a, Integer.valueOf(jVar.f2405b)};
                        List<Integer> list = SubsamplingScaleImageView.f2328z0;
                        subsamplingScaleImageView.i("TileLoadTask.doInBackground, tile.sRect=%s, tile.sampleSize=%d", objArr);
                        reentrantReadWriteLock.readLock().lock();
                        try {
                            if (dVar.a()) {
                                SubsamplingScaleImageView.e(subsamplingScaleImageView, jVar.f2404a, jVar.f2409g);
                                return dVar.d(jVar.f2405b, jVar.f2409g);
                            }
                            jVar.d = false;
                        } finally {
                            subsamplingScaleImageView.P.readLock().unlock();
                        }
                    } else if (jVar != null) {
                        jVar.d = false;
                    }
                } else if (jVar != null) {
                    jVar.d = false;
                }
            } catch (Exception e4) {
                List<Integer> list2 = SubsamplingScaleImageView.f2328z0;
                Log.e("SubsamplingScaleImageView", "Failed to decode tile", e4);
                this.d = e4;
            } catch (OutOfMemoryError e10) {
                List<Integer> list3 = SubsamplingScaleImageView.f2328z0;
                Log.e("SubsamplingScaleImageView", "Failed to decode tile - OutOfMemoryError", e10);
                this.d = new RuntimeException(e10);
            }
            return null;
        }

        @Override // android.os.AsyncTask
        public final void onPostExecute(Bitmap bitmap) {
            Bitmap bitmap2;
            Bitmap bitmap3 = bitmap;
            SubsamplingScaleImageView subsamplingScaleImageView = this.f2410a.get();
            j jVar = this.f2412c.get();
            if (subsamplingScaleImageView == null || jVar == null) {
                return;
            }
            if (bitmap3 == null) {
                if (this.d != null) {
                    List<Integer> list = SubsamplingScaleImageView.f2328z0;
                    return;
                }
                return;
            }
            jVar.f2406c = bitmap3;
            jVar.d = false;
            List<Integer> list2 = SubsamplingScaleImageView.f2328z0;
            synchronized (subsamplingScaleImageView) {
                subsamplingScaleImageView.i("onTileLoaded", new Object[0]);
                subsamplingScaleImageView.h();
                subsamplingScaleImageView.g();
                if (subsamplingScaleImageView.p() && (bitmap2 = subsamplingScaleImageView.f2329a) != null) {
                    if (!subsamplingScaleImageView.f2333c) {
                        bitmap2.recycle();
                    }
                    subsamplingScaleImageView.f2329a = null;
                    subsamplingScaleImageView.f2331b = false;
                    subsamplingScaleImageView.f2333c = false;
                }
                subsamplingScaleImageView.invalidate();
            }
        }
    }

    public static class l extends AsyncTask<Void, Void, int[]> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final WeakReference<SubsamplingScaleImageView> f2413a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final WeakReference<Context> f2414b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final WeakReference<y0.b<? extends y0.d>> f2415c;
        public final Uri d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public y0.d f2416e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public Exception f2417f;

        public l(SubsamplingScaleImageView subsamplingScaleImageView, Context context, y0.b<? extends y0.d> bVar, Uri uri) {
            this.f2413a = new WeakReference<>(subsamplingScaleImageView);
            this.f2414b = new WeakReference<>(context);
            this.f2415c = new WeakReference<>(bVar);
            this.d = uri;
        }

        @Override // android.os.AsyncTask
        public final int[] doInBackground(Void[] voidArr) {
            Uri uri = this.d;
            try {
                String string = uri.toString();
                Context context = this.f2414b.get();
                y0.b<? extends y0.d> bVar = this.f2415c.get();
                SubsamplingScaleImageView subsamplingScaleImageView = this.f2413a.get();
                if (context != null && bVar != null && subsamplingScaleImageView != null) {
                    List<Integer> list = SubsamplingScaleImageView.f2328z0;
                    subsamplingScaleImageView.i("TilesInitTask.doInBackground", new Object[0]);
                    y0.d dVarA = bVar.a();
                    this.f2416e = dVarA;
                    Point pointC = dVarA.c(context, uri);
                    return new int[]{pointC.x, pointC.y, SubsamplingScaleImageView.d(subsamplingScaleImageView, context, string)};
                }
            } catch (Exception e4) {
                List<Integer> list2 = SubsamplingScaleImageView.f2328z0;
                Log.e("SubsamplingScaleImageView", "Failed to initialise bitmap decoder", e4);
                this.f2417f = e4;
            }
            return null;
        }

        @Override // android.os.AsyncTask
        public final void onPostExecute(int[] iArr) {
            int i10;
            int i11;
            int i12;
            int[] iArr2 = iArr;
            SubsamplingScaleImageView subsamplingScaleImageView = this.f2413a.get();
            if (subsamplingScaleImageView != null) {
                y0.d dVar = this.f2416e;
                if (dVar == null || iArr2 == null || iArr2.length != 3) {
                    if (this.f2417f != null) {
                        List<Integer> list = SubsamplingScaleImageView.f2328z0;
                        return;
                    }
                    return;
                }
                int i13 = iArr2[0];
                int i14 = iArr2[1];
                int i15 = iArr2[2];
                List<Integer> list2 = SubsamplingScaleImageView.f2328z0;
                synchronized (subsamplingScaleImageView) {
                    subsamplingScaleImageView.i("onTilesInited sWidth=%d, sHeight=%d, sOrientation=%d", Integer.valueOf(i13), Integer.valueOf(i14), Integer.valueOf(subsamplingScaleImageView.f2341h));
                    int i16 = subsamplingScaleImageView.F;
                    if (i16 > 0 && (i12 = subsamplingScaleImageView.G) > 0 && (i16 != i13 || i12 != i14)) {
                        subsamplingScaleImageView.v(false);
                        Bitmap bitmap = subsamplingScaleImageView.f2329a;
                        if (bitmap != null) {
                            if (!subsamplingScaleImageView.f2333c) {
                                bitmap.recycle();
                            }
                            subsamplingScaleImageView.f2329a = null;
                            subsamplingScaleImageView.f2331b = false;
                            subsamplingScaleImageView.f2333c = false;
                        }
                    }
                    subsamplingScaleImageView.O = dVar;
                    subsamplingScaleImageView.F = i13;
                    subsamplingScaleImageView.G = i14;
                    subsamplingScaleImageView.H = i15;
                    subsamplingScaleImageView.h();
                    if (!subsamplingScaleImageView.g() && (i10 = subsamplingScaleImageView.f2353n) > 0 && i10 != Integer.MAX_VALUE && (i11 = subsamplingScaleImageView.f2355o) > 0 && i11 != Integer.MAX_VALUE && subsamplingScaleImageView.getWidth() > 0 && subsamplingScaleImageView.getHeight() > 0) {
                        subsamplingScaleImageView.n(new Point(subsamplingScaleImageView.f2353n, subsamplingScaleImageView.f2355o));
                    }
                    subsamplingScaleImageView.invalidate();
                    subsamplingScaleImageView.requestLayout();
                }
            }
        }
    }

    public SubsamplingScaleImageView(Context context) {
        this(context, null);
    }

    public SubsamplingScaleImageView(Context context, AttributeSet attributeSet) {
        int resourceId;
        String string;
        super(context, attributeSet);
        this.f2341h = -1;
        this.f2343i = 2.0f;
        this.f2345j = q();
        this.f2347k = -1;
        this.f2349l = 1;
        this.f2351m = 1;
        this.f2353n = com.google.android.gms.common.api.a.d.API_PRIORITY_OTHER;
        this.f2355o = com.google.android.gms.common.api.a.d.API_PRIORITY_OTHER;
        this.f2357p = AsyncTask.THREAD_POOL_EXECUTOR;
        this.f2359q = true;
        this.f2360r = true;
        this.f2361s = true;
        this.t = true;
        this.f2364u = 1.0f;
        this.f2365v = 1;
        this.f2367w = 500;
        this.P = new ReentrantReadWriteLock(true);
        this.f2330a0 = new y0.a(SkiaImageDecoder.class);
        this.f2332b0 = new y0.a(SkiaImageRegionDecoder.class);
        this.f2368w0 = new float[8];
        this.f2369x0 = new float[8];
        this.f2371y0 = getResources().getDisplayMetrics().density;
        setMinimumDpi(160);
        setDoubleTapZoomDpi(160);
        setMinimumTileDpi(320);
        setGestureDetector(context);
        this.f2356o0 = new Handler(new a());
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, wc.a.f18504a);
            if (typedArrayObtainStyledAttributes.hasValue(0) && (string = typedArrayObtainStyledAttributes.getString(0)) != null && string.length() > 0) {
                String strConcat = "file:///android_asset/".concat(string);
                if (strConcat == null) {
                    throw new NullPointerException("Uri must not be null");
                }
                if (!strConcat.contains("://")) {
                    strConcat = a.a.d("file:///", strConcat.startsWith(PackagingURIHelper.FORWARD_SLASH_STRING) ? strConcat.substring(1) : strConcat);
                }
                x0.a aVar = new x0.a(Uri.parse(strConcat));
                aVar.f18665c = true;
                setImage(aVar);
            }
            if (typedArrayObtainStyledAttributes.hasValue(3) && (resourceId = typedArrayObtainStyledAttributes.getResourceId(3, 0)) > 0) {
                x0.a aVar2 = new x0.a(resourceId);
                aVar2.f18665c = true;
                setImage(aVar2);
            }
            if (typedArrayObtainStyledAttributes.hasValue(1)) {
                setPanEnabled(typedArrayObtainStyledAttributes.getBoolean(1, true));
            }
            if (typedArrayObtainStyledAttributes.hasValue(5)) {
                setZoomEnabled(typedArrayObtainStyledAttributes.getBoolean(5, true));
            }
            if (typedArrayObtainStyledAttributes.hasValue(2)) {
                setQuickScaleEnabled(typedArrayObtainStyledAttributes.getBoolean(2, true));
            }
            if (typedArrayObtainStyledAttributes.hasValue(4)) {
                setTileBackgroundColor(typedArrayObtainStyledAttributes.getColor(4, Color.argb(0, 0, 0, 0)));
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        this.f2336e0 = TypedValue.applyDimension(1, 20.0f, context.getResources().getDisplayMetrics());
    }

    public static int d(SubsamplingScaleImageView subsamplingScaleImageView, Context context, String str) {
        int iE;
        if (str.startsWith("content")) {
            InputStream inputStreamOpenInputStream = null;
            try {
                inputStreamOpenInputStream = context.getContentResolver().openInputStream(subsamplingScaleImageView.d);
                iE = new t4.a(inputStreamOpenInputStream).e();
                try {
                    inputStreamOpenInputStream.close();
                } catch (IOException e4) {
                    e4.printStackTrace();
                }
            } catch (Throwable th2) {
                try {
                    th2.printStackTrace();
                    if (inputStreamOpenInputStream != null) {
                        try {
                            inputStreamOpenInputStream.close();
                        } catch (IOException e10) {
                            e10.printStackTrace();
                        }
                    }
                    iE = 1;
                } catch (Throwable th3) {
                    if (inputStreamOpenInputStream != null) {
                        try {
                            inputStreamOpenInputStream.close();
                        } catch (IOException e11) {
                            e11.printStackTrace();
                        }
                    }
                    throw th3;
                }
            }
        } else if (!str.startsWith("file:///") || str.startsWith("file:///android_asset/")) {
            iE = 1;
        } else {
            try {
                iE = new t4.a(str.substring(7)).e();
            } catch (Exception unused) {
                Log.w("SubsamplingScaleImageView", "Could not get EXIF orientation of image");
                iE = 1;
            }
        }
        if (iE != 1 && iE != 0) {
            if (iE == 6) {
                return 90;
            }
            if (iE == 3) {
                return ShapeTypes.MATH_EQUAL;
            }
            if (iE == 8) {
                return 270;
            }
            Log.w("SubsamplingScaleImageView", "Unsupported EXIF orientation: " + iE);
        }
        return 0;
    }

    public static void e(SubsamplingScaleImageView subsamplingScaleImageView, Rect rect, Rect rect2) {
        if (subsamplingScaleImageView.getRequiredRotation() == 0) {
            rect2.set(rect);
            return;
        }
        if (subsamplingScaleImageView.getRequiredRotation() == 90) {
            int i10 = rect.top;
            int i11 = subsamplingScaleImageView.G;
            rect2.set(i10, i11 - rect.right, rect.bottom, i11 - rect.left);
        } else if (subsamplingScaleImageView.getRequiredRotation() != 180) {
            int i12 = subsamplingScaleImageView.F;
            rect2.set(i12 - rect.bottom, rect.left, i12 - rect.top, rect.right);
        } else {
            int i13 = subsamplingScaleImageView.F;
            int i14 = i13 - rect.right;
            int i15 = subsamplingScaleImageView.G;
            rect2.set(i14, i15 - rect.bottom, i13 - rect.left, i15 - rect.top);
        }
    }

    public static Bitmap.Config getPreferredBitmapConfig() {
        return E0;
    }

    private int getRequiredRotation() {
        int i10 = this.f2341h;
        return i10 == -1 ? this.H : i10;
    }

    public static float k(int i10, long j10, float f10, float f11, long j11) {
        float f12;
        if (i10 == 1) {
            float f13 = j10 / j11;
            return a.i.b(f13, 2.0f, (-f11) * f13, f10);
        }
        if (i10 != 2) {
            throw new IllegalStateException(alldocumentreader.office.viewer.filereader.utils.d.b("Unexpected easing type: ", i10));
        }
        float f14 = j10 / (j11 / 2.0f);
        if (f14 < 1.0f) {
            f12 = (f11 / 2.0f) * f14 * f14;
        } else {
            float f15 = f14 - 1.0f;
            f12 = (((f15 - 2.0f) * f15) - 1.0f) * ((-f11) / 2.0f);
        }
        return f12 + f10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setGestureDetector(Context context) {
        this.M = new GestureDetector(context, new b(context));
        this.N = new GestureDetector(context, new c());
    }

    public static void setPreferredBitmapConfig(Bitmap.Config config) {
        E0 = config;
    }

    public static void y(float[] fArr, float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17) {
        fArr[0] = f10;
        fArr[1] = f11;
        fArr[2] = f12;
        fArr[3] = f13;
        fArr[4] = f14;
        fArr[5] = f15;
        fArr[6] = f16;
        fArr[7] = f17;
    }

    public final float A(float f10) {
        PointF pointF = this.f2372z;
        if (pointF == null) {
            return Float.NaN;
        }
        return (f10 * this.x) + pointF.x;
    }

    public final float B(float f10) {
        PointF pointF = this.f2372z;
        if (pointF == null) {
            return Float.NaN;
        }
        return (f10 * this.x) + pointF.y;
    }

    public final PointF C(float f10, float f11, float f12) {
        int width = (((getWidth() - getPaddingRight()) - getPaddingLeft()) / 2) + getPaddingLeft();
        int height = (((getHeight() - getPaddingBottom()) - getPaddingTop()) / 2) + getPaddingTop();
        if (this.f2363t0 == null) {
            this.f2363t0 = new i(0.0f, new PointF(0.0f, 0.0f));
        }
        i iVar = this.f2363t0;
        iVar.f2402a = f12;
        iVar.f2403b.set(width - (f10 * f12), height - (f11 * f12));
        m(true, this.f2363t0);
        return this.f2363t0.f2403b;
    }

    public final int f(float f10) {
        int iRound;
        if (this.f2347k > 0) {
            DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
            f10 *= this.f2347k / ((displayMetrics.xdpi + displayMetrics.ydpi) / 2.0f);
        }
        int iX = (int) (x() * f10);
        int iW = (int) (w() * f10);
        if (iX == 0 || iW == 0) {
            return 32;
        }
        int i10 = 1;
        if (w() > iW || x() > iX) {
            iRound = Math.round(w() / iW);
            int iRound2 = Math.round(x() / iX);
            if (iRound >= iRound2) {
                iRound = iRound2;
            }
        } else {
            iRound = 1;
        }
        while (true) {
            int i11 = i10 * 2;
            if (i11 >= iRound) {
                return i10;
            }
            i10 = i11;
        }
    }

    public final boolean g() {
        boolean zP = p();
        if (!this.f2352m0 && zP) {
            s();
            this.f2352m0 = true;
        }
        return zP;
    }

    public final int getAppliedOrientation() {
        return getRequiredRotation();
    }

    public final PointF getCenter() {
        float width = getWidth() / 2;
        float height = getHeight() / 2;
        PointF pointF = new PointF();
        PointF pointF2 = this.f2372z;
        if (pointF2 == null) {
            return null;
        }
        float f10 = width - pointF2.x;
        float f11 = this.x;
        pointF.set(f10 / f11, (height - pointF2.y) / f11);
        return pointF;
    }

    public float getMaxScale() {
        return this.f2343i;
    }

    public final float getMinScale() {
        return q();
    }

    public final int getOrientation() {
        return this.f2341h;
    }

    public final int getSHeight() {
        return this.G;
    }

    public final int getSWidth() {
        return this.F;
    }

    public final float getScale() {
        return this.x;
    }

    public final ImageViewState getState() {
        if (this.f2372z == null || this.F <= 0 || this.G <= 0) {
            return null;
        }
        return new ImageViewState(getScale(), getCenter(), getOrientation());
    }

    public final boolean h() {
        boolean z10 = getWidth() > 0 && getHeight() > 0 && this.F > 0 && this.G > 0 && (this.f2329a != null || p());
        if (!this.f2350l0 && z10) {
            s();
            this.f2350l0 = true;
        }
        return z10;
    }

    public final void i(String str, Object... objArr) {
        if (this.f2339g) {
            Log.d("SubsamplingScaleImageView", String.format(str, objArr));
        }
    }

    public final void j(PointF pointF, PointF pointF2) {
        float fW;
        if (!this.f2360r) {
            PointF pointF3 = this.E;
            if (pointF3 != null) {
                pointF.x = pointF3.x;
                fW = pointF3.y;
            } else {
                pointF.x = x() / 2;
                fW = w() / 2;
            }
            pointF.y = fW;
        }
        float fMin = Math.min(this.f2343i, this.f2364u);
        float f10 = this.x;
        boolean z10 = ((double) f10) <= ((double) fMin) * 0.9d || f10 == this.f2345j;
        if (!z10) {
            fMin = q();
        }
        int i10 = this.f2365v;
        if (i10 == 3) {
            this.f2348k0 = null;
            this.C = Float.valueOf(fMin);
            this.D = pointF;
            this.E = pointF;
            invalidate();
        } else if (i10 == 2 || !z10 || !this.f2360r) {
            e eVar = new e(fMin, pointF);
            eVar.f2393g = false;
            eVar.d = this.f2367w;
            eVar.f2392f = 4;
            eVar.a();
        } else if (i10 == 1) {
            e eVar2 = new e(fMin, pointF, pointF2);
            eVar2.f2393g = false;
            eVar2.d = this.f2367w;
            eVar2.f2392f = 4;
            eVar2.a();
        }
        invalidate();
    }

    public final void l(boolean z10) {
        boolean z11;
        if (this.f2372z == null) {
            this.f2372z = new PointF(0.0f, 0.0f);
            z11 = true;
        } else {
            z11 = false;
        }
        if (this.f2363t0 == null) {
            this.f2363t0 = new i(0.0f, new PointF(0.0f, 0.0f));
        }
        i iVar = this.f2363t0;
        iVar.f2402a = this.x;
        iVar.f2403b.set(this.f2372z);
        m(z10, this.f2363t0);
        i iVar2 = this.f2363t0;
        this.x = iVar2.f2402a;
        this.f2372z.set(iVar2.f2403b);
        if (!z11 || this.f2351m == 4) {
            return;
        }
        this.f2372z.set(C(x() / 2, w() / 2, this.x));
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0086  */
    /* JADX WARN: Code duplicated, block: B:28:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:34:0x00ce A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:36:0x00ea  */
    public final void m(boolean z10, i iVar) {
        float f10;
        float f11;
        int height;
        float paddingTop;
        float paddingLeft;
        float fMax;
        int iMax;
        float fMax2;
        if (this.f2349l == 2 && this.f2350l0) {
            z10 = false;
        }
        PointF pointF = iVar.f2403b;
        float fMin = Math.min(this.f2343i, Math.max(q(), iVar.f2402a));
        float fX = x() * fMin;
        float fW = w() * fMin;
        if (this.f2349l != 3 || !this.f2350l0) {
            float f12 = pointF.x;
            if (z10) {
                pointF.x = Math.max(f12, getWidth() - fX);
                f10 = pointF.y;
                height = getHeight();
            } else {
                pointF.x = Math.max(f12, -fX);
                f10 = pointF.y;
                f11 = -fW;
            }
            pointF.y = Math.max(f10, f11);
            paddingTop = 0.5f;
            if (getPaddingLeft() <= 0 || getPaddingRight() > 0) {
                paddingLeft = getPaddingLeft() / (getPaddingRight() + getPaddingLeft());
            } else {
                paddingLeft = 0.5f;
            }
            if (getPaddingTop() <= 0 || getPaddingBottom() > 0) {
                paddingTop = getPaddingTop() / (getPaddingBottom() + getPaddingTop());
            }
            if (this.f2349l == 3 || !this.f2350l0) {
                if (z10) {
                    fMax = Math.max(0.0f, (getWidth() - fX) * paddingLeft);
                    fMax2 = Math.max(0.0f, (getHeight() - fW) * paddingTop);
                } else {
                    fMax = Math.max(0, getWidth());
                    iMax = Math.max(0, getHeight());
                }
                pointF.x = Math.min(pointF.x, fMax);
                pointF.y = Math.min(pointF.y, fMax2);
                iVar.f2402a = fMin;
            }
            fMax = Math.max(0, getWidth() / 2);
            iMax = Math.max(0, getHeight() / 2);
            fMax2 = iMax;
            pointF.x = Math.min(pointF.x, fMax);
            pointF.y = Math.min(pointF.y, fMax2);
            iVar.f2402a = fMin;
        }
        pointF.x = Math.max(pointF.x, (getWidth() / 2) - fX);
        f10 = pointF.y;
        height = getHeight() / 2;
        f11 = height - fW;
        pointF.y = Math.max(f10, f11);
        paddingTop = 0.5f;
        if (getPaddingLeft() <= 0) {
            paddingLeft = getPaddingLeft() / (getPaddingRight() + getPaddingLeft());
        } else {
            paddingLeft = getPaddingLeft() / (getPaddingRight() + getPaddingLeft());
        }
        if (getPaddingTop() <= 0) {
            paddingTop = getPaddingTop() / (getPaddingBottom() + getPaddingTop());
        } else {
            paddingTop = getPaddingTop() / (getPaddingBottom() + getPaddingTop());
        }
        if (this.f2349l == 3) {
            if (z10) {
                fMax = Math.max(0.0f, (getWidth() - fX) * paddingLeft);
                fMax2 = Math.max(0.0f, (getHeight() - fW) * paddingTop);
            } else {
                fMax = Math.max(0, getWidth());
                iMax = Math.max(0, getHeight());
                fMax2 = iMax;
            }
        } else if (z10) {
            fMax = Math.max(0.0f, (getWidth() - fX) * paddingLeft);
            fMax2 = Math.max(0.0f, (getHeight() - fW) * paddingTop);
        } else {
            fMax = Math.max(0, getWidth());
            iMax = Math.max(0, getHeight());
            fMax2 = iMax;
        }
        pointF.x = Math.min(pointF.x, fMax);
        pointF.y = Math.min(pointF.y, fMax2);
        iVar.f2402a = fMin;
    }

    public final synchronized void n(Point point) {
        i("initialiseBaseLayer maxTileDimensions=%dx%d", Integer.valueOf(point.x), Integer.valueOf(point.y));
        i iVar = new i(0.0f, new PointF(0.0f, 0.0f));
        this.f2363t0 = iVar;
        m(true, iVar);
        int iF = f(this.f2363t0.f2402a);
        this.f2335e = iF;
        if (iF > 1) {
            this.f2335e = iF / 2;
        }
        if (this.f2335e != 1 || x() >= point.x || w() >= point.y) {
            o(point);
            Iterator it = ((List) this.f2337f.get(Integer.valueOf(this.f2335e))).iterator();
            while (it.hasNext()) {
                new k(this, this.O, (j) it.next()).executeOnExecutor(this.f2357p, new Void[0]);
            }
            u(true);
        } else {
            this.O.b();
            this.O = null;
            new f(this, getContext(), this.f2330a0, this.d).executeOnExecutor(this.f2357p, new Void[0]);
        }
    }

    public final void o(Point point) {
        int i10 = 1;
        i("initialiseTileMap maxTileDimensions=%dx%d", Integer.valueOf(point.x), Integer.valueOf(point.y));
        this.f2337f = new LinkedHashMap();
        int i11 = this.f2335e;
        int i12 = 1;
        int i13 = 1;
        while (true) {
            int iX = x() / i12;
            int iW = w() / i13;
            int i14 = iX / i11;
            int i15 = iW / i11;
            while (true) {
                if (i14 + i12 + i10 <= point.x && (i14 <= ((double) getWidth()) * 1.25d || i11 >= this.f2335e)) {
                    break;
                }
                i12++;
                iX = x() / i12;
                i14 = iX / i11;
                i10 = 1;
            }
            while (true) {
                if (i15 + i13 + i10 <= point.y && (i15 <= ((double) getHeight()) * 1.25d || i11 >= this.f2335e)) {
                    break;
                }
                i13++;
                iW = w() / i13;
                i15 = iW / i11;
                i10 = 1;
            }
            ArrayList arrayList = new ArrayList(i12 * i13);
            int i16 = 0;
            while (i16 < i12) {
                int i17 = 0;
                while (i17 < i13) {
                    j jVar = new j();
                    jVar.f2405b = i11;
                    jVar.f2407e = i11 == this.f2335e;
                    jVar.f2404a = new Rect(i16 * iX, i17 * iW, i16 == i12 + (-1) ? x() : (i16 + 1) * iX, i17 == i13 + (-1) ? w() : (i17 + 1) * iW);
                    jVar.f2408f = new Rect(0, 0, 0, 0);
                    jVar.f2409g = new Rect(jVar.f2404a);
                    arrayList.add(jVar);
                    i17++;
                }
                i16++;
            }
            this.f2337f.put(Integer.valueOf(i11), arrayList);
            if (i11 == 1) {
                return;
            }
            i11 /= 2;
            i10 = 1;
        }
    }

    /* JADX WARN: Code duplicated, block: B:46:0x0151  */
    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float height;
        boolean z10;
        super.onDraw(canvas);
        if (this.f2358p0 == null) {
            Paint paint = new Paint();
            this.f2358p0 = paint;
            paint.setAntiAlias(true);
            this.f2358p0.setFilterBitmap(true);
            this.f2358p0.setDither(true);
        }
        if ((this.q0 == null || this.r0 == null) && this.f2339g) {
            Paint paint2 = new Paint();
            this.q0 = paint2;
            paint2.setTextSize(t(12));
            this.q0.setColor(-65281);
            this.q0.setStyle(Paint.Style.FILL);
            Paint paint3 = new Paint();
            this.r0 = paint3;
            paint3.setColor(-65281);
            this.r0.setStyle(Paint.Style.STROKE);
            this.r0.setStrokeWidth(t(1));
        }
        if (this.F == 0 || this.G == 0 || getWidth() == 0 || getHeight() == 0) {
            return;
        }
        if (this.f2337f == null && this.O != null) {
            n(new Point(Math.min(canvas.getMaximumBitmapWidth(), this.f2353n), Math.min(canvas.getMaximumBitmapHeight(), this.f2355o)));
        }
        if (h()) {
            s();
            d dVar = this.f2348k0;
            if (dVar != null && dVar.f2381f != null) {
                if (this.B == null) {
                    this.B = new PointF(0.0f, 0.0f);
                }
                this.B.set(this.f2372z);
                long jCurrentTimeMillis = System.currentTimeMillis();
                d dVar2 = this.f2348k0;
                long j10 = jCurrentTimeMillis - dVar2.f2387l;
                long j11 = dVar2.f2383h;
                boolean z11 = j10 > j11;
                long jMin = Math.min(j10, j11);
                d dVar3 = this.f2348k0;
                int i10 = dVar3.f2385j;
                float f10 = dVar3.f2377a;
                this.x = k(i10, jMin, f10, dVar3.f2378b - f10, dVar3.f2383h);
                d dVar4 = this.f2348k0;
                int i11 = dVar4.f2385j;
                float f11 = dVar4.f2381f.x;
                float fK = k(i11, jMin, f11, dVar4.f2382g.x - f11, dVar4.f2383h);
                d dVar5 = this.f2348k0;
                int i12 = dVar5.f2385j;
                float f12 = dVar5.f2381f.y;
                float fK2 = k(i12, jMin, f12, dVar5.f2382g.y - f12, dVar5.f2383h);
                this.f2372z.x -= A(this.f2348k0.d.x) - fK;
                this.f2372z.y -= B(this.f2348k0.d.y) - fK2;
                if (z11) {
                    z10 = true;
                } else {
                    d dVar6 = this.f2348k0;
                    if (dVar6.f2377a == dVar6.f2378b) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                }
                l(z10);
                int i13 = this.f2348k0.f2386k;
                u(z11);
                if (z11) {
                    this.f2348k0.getClass();
                    this.f2348k0 = null;
                }
                invalidate();
            }
            if (this.f2337f == null || !p()) {
                Bitmap bitmap = this.f2329a;
                if (bitmap != null && !bitmap.isRecycled()) {
                    float width = this.x;
                    if (this.f2331b) {
                        width *= this.F / this.f2329a.getWidth();
                        height = this.x * (this.G / this.f2329a.getHeight());
                    } else {
                        height = width;
                    }
                    if (this.u0 == null) {
                        this.u0 = new Matrix();
                    }
                    this.u0.reset();
                    this.u0.postScale(width, height);
                    this.u0.postRotate(getRequiredRotation());
                    Matrix matrix = this.u0;
                    PointF pointF = this.f2372z;
                    matrix.postTranslate(pointF.x, pointF.y);
                    if (getRequiredRotation() == 180) {
                        Matrix matrix2 = this.u0;
                        float f13 = this.x;
                        matrix2.postTranslate(this.F * f13, f13 * this.G);
                    } else if (getRequiredRotation() == 90) {
                        this.u0.postTranslate(this.x * this.G, 0.0f);
                    } else if (getRequiredRotation() == 270) {
                        this.u0.postTranslate(0.0f, this.x * this.F);
                    }
                    if (this.f2362s0 != null) {
                        if (this.f2366v0 == null) {
                            this.f2366v0 = new RectF();
                        }
                        this.f2366v0.set(0.0f, 0.0f, this.f2331b ? this.f2329a.getWidth() : this.F, this.f2331b ? this.f2329a.getHeight() : this.G);
                        this.u0.mapRect(this.f2366v0);
                        canvas.drawRect(this.f2366v0, this.f2362s0);
                    }
                    canvas.drawBitmap(this.f2329a, this.u0, this.f2358p0);
                }
            } else {
                int iMin = Math.min(this.f2335e, f(this.x));
                boolean z12 = false;
                for (Map.Entry entry : this.f2337f.entrySet()) {
                    if (((Integer) entry.getKey()).intValue() == iMin) {
                        for (j jVar : (List) entry.getValue()) {
                            if (jVar.f2407e && (jVar.d || jVar.f2406c == null)) {
                                z12 = true;
                            }
                        }
                    }
                }
                for (Map.Entry entry2 : this.f2337f.entrySet()) {
                    if (((Integer) entry2.getKey()).intValue() == iMin || z12) {
                        for (j jVar2 : (List) entry2.getValue()) {
                            Rect rect = jVar2.f2404a;
                            jVar2.f2408f.set((int) A(rect.left), (int) B(rect.top), (int) A(rect.right), (int) B(rect.bottom));
                            boolean z13 = jVar2.d;
                            if (!z13 && jVar2.f2406c != null) {
                                Paint paint4 = this.f2362s0;
                                if (paint4 != null) {
                                    canvas.drawRect(jVar2.f2408f, paint4);
                                }
                                if (this.u0 == null) {
                                    this.u0 = new Matrix();
                                }
                                this.u0.reset();
                                y(this.f2368w0, 0.0f, 0.0f, jVar2.f2406c.getWidth(), 0.0f, jVar2.f2406c.getWidth(), jVar2.f2406c.getHeight(), 0.0f, jVar2.f2406c.getHeight());
                                if (getRequiredRotation() == 0) {
                                    float[] fArr = this.f2369x0;
                                    Rect rect2 = jVar2.f2408f;
                                    float f14 = rect2.left;
                                    float f15 = rect2.top;
                                    float f16 = rect2.right;
                                    float f17 = rect2.bottom;
                                    y(fArr, f14, f15, f16, f15, f16, f17, f14, f17);
                                } else if (getRequiredRotation() == 90) {
                                    float[] fArr2 = this.f2369x0;
                                    Rect rect3 = jVar2.f2408f;
                                    float f18 = rect3.right;
                                    float f19 = rect3.top;
                                    float f20 = rect3.bottom;
                                    float f21 = rect3.left;
                                    y(fArr2, f18, f19, f18, f20, f21, f20, f21, f19);
                                } else if (getRequiredRotation() == 180) {
                                    float[] fArr3 = this.f2369x0;
                                    Rect rect4 = jVar2.f2408f;
                                    float f22 = rect4.right;
                                    float f23 = rect4.bottom;
                                    float f24 = rect4.left;
                                    float f25 = rect4.top;
                                    y(fArr3, f22, f23, f24, f23, f24, f25, f22, f25);
                                } else if (getRequiredRotation() == 270) {
                                    float[] fArr4 = this.f2369x0;
                                    Rect rect5 = jVar2.f2408f;
                                    float f26 = rect5.left;
                                    float f27 = rect5.bottom;
                                    float f28 = rect5.top;
                                    float f29 = rect5.right;
                                    y(fArr4, f26, f27, f26, f28, f29, f28, f29, f27);
                                }
                                this.u0.setPolyToPoly(this.f2368w0, 0, this.f2369x0, 0, 4);
                                canvas.drawBitmap(jVar2.f2406c, this.u0, this.f2358p0);
                                if (this.f2339g) {
                                    canvas.drawRect(jVar2.f2408f, this.r0);
                                }
                            } else if (z13 && this.f2339g) {
                                canvas.drawText("LOADING", t(5) + jVar2.f2408f.left, t(35) + jVar2.f2408f.top, this.q0);
                            }
                            if (jVar2.f2407e && this.f2339g) {
                                canvas.drawText("ISS " + jVar2.f2405b + " RECT " + jVar2.f2404a.top + "," + jVar2.f2404a.left + "," + jVar2.f2404a.bottom + "," + jVar2.f2404a.right, t(5) + jVar2.f2408f.left, t(15) + jVar2.f2408f.top, this.q0);
                            }
                        }
                    }
                }
            }
            if (this.f2339g) {
                StringBuilder sb2 = new StringBuilder("Scale: ");
                Locale locale = Locale.ENGLISH;
                sb2.append(String.format(locale, "%.2f", Float.valueOf(this.x)));
                sb2.append(" (");
                sb2.append(String.format(locale, "%.2f", Float.valueOf(q())));
                sb2.append(" - ");
                sb2.append(String.format(locale, "%.2f", Float.valueOf(this.f2343i)));
                sb2.append(")");
                canvas.drawText(sb2.toString(), t(5), t(15), this.q0);
                canvas.drawText("Translate: " + String.format(locale, "%.2f", Float.valueOf(this.f2372z.x)) + ":" + String.format(locale, "%.2f", Float.valueOf(this.f2372z.y)), t(5), t(30), this.q0);
                PointF center = getCenter();
                canvas.drawText("Source center: " + String.format(locale, "%.2f", Float.valueOf(center.x)) + ":" + String.format(locale, "%.2f", Float.valueOf(center.y)), t(5), t(45), this.q0);
                d dVar7 = this.f2348k0;
                if (dVar7 != null) {
                    PointF pointFZ = z(dVar7.f2379c);
                    PointF pointFZ2 = z(this.f2348k0.f2380e);
                    PointF pointFZ3 = z(this.f2348k0.d);
                    canvas.drawCircle(pointFZ.x, pointFZ.y, t(10), this.r0);
                    this.r0.setColor(-65536);
                    canvas.drawCircle(pointFZ2.x, pointFZ2.y, t(20), this.r0);
                    this.r0.setColor(-16776961);
                    canvas.drawCircle(pointFZ3.x, pointFZ3.y, t(25), this.r0);
                    this.r0.setColor(-16711681);
                    canvas.drawCircle(getWidth() / 2, getHeight() / 2, t(30), this.r0);
                }
                if (this.c0 != null) {
                    this.r0.setColor(-65536);
                    PointF pointF2 = this.c0;
                    canvas.drawCircle(pointF2.x, pointF2.y, t(20), this.r0);
                }
                if (this.f2344i0 != null) {
                    this.r0.setColor(-16776961);
                    canvas.drawCircle(A(this.f2344i0.x), B(this.f2344i0.y), t(35), this.r0);
                }
                if (this.f2346j0 != null && this.K) {
                    this.r0.setColor(-16711681);
                    PointF pointF3 = this.f2346j0;
                    canvas.drawCircle(pointF3.x, pointF3.y, t(30), this.r0);
                }
                this.r0.setColor(-65281);
            }
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i10, int i11) {
        int mode = View.MeasureSpec.getMode(i10);
        int mode2 = View.MeasureSpec.getMode(i11);
        int size = View.MeasureSpec.getSize(i10);
        int size2 = View.MeasureSpec.getSize(i11);
        boolean z10 = mode != 1073741824;
        boolean z11 = mode2 != 1073741824;
        if (this.F > 0 && this.G > 0) {
            if (z10 && z11) {
                size = x();
                size2 = w();
            } else if (z11) {
                size2 = (int) ((((double) w()) / ((double) x())) * ((double) size));
            } else if (z10) {
                size = (int) ((((double) x()) / ((double) w())) * ((double) size2));
            }
        }
        setMeasuredDimension(Math.max(size, getSuggestedMinimumWidth()), Math.max(size2, getSuggestedMinimumHeight()));
    }

    @Override // android.view.View
    public final void onSizeChanged(int i10, int i11, int i12, int i13) {
        i("onSizeChanged %dx%d -> %dx%d", Integer.valueOf(i12), Integer.valueOf(i13), Integer.valueOf(i10), Integer.valueOf(i11));
        PointF center = getCenter();
        if (!this.f2350l0 || center == null) {
            return;
        }
        this.f2348k0 = null;
        this.C = Float.valueOf(this.x);
        this.D = center;
    }

    /* JADX WARN: Code duplicated, block: B:175:0x042d  */
    /* JADX WARN: Code duplicated, block: B:177:0x0433  */
    /* JADX WARN: Code duplicated, block: B:197:0x0485 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:198:0x0487  */
    /* JADX WARN: Code duplicated, block: B:201:0x0497  */
    /* JADX WARN: Code duplicated, block: B:204:0x04a4  */
    /* JADX WARN: Code duplicated, block: B:206:0x04a8  */
    /* JADX WARN: Code duplicated, block: B:207:0x04f0  */
    /* JADX WARN: Code duplicated, block: B:209:0x04f6  */
    /* JADX WARN: Code duplicated, block: B:211:0x04fa  */
    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ViewParent parent;
        boolean z10;
        boolean z11;
        PointF pointF;
        float x;
        float y7;
        boolean z12;
        PointF pointF2;
        float height;
        float f10;
        float fW;
        PointF pointF3;
        float height2;
        float f11;
        float fW2;
        GestureDetector gestureDetector;
        d dVar = this.f2348k0;
        if (dVar != null && !dVar.f2384i) {
            ViewParent parent2 = getParent();
            if (parent2 != null) {
                parent2.requestDisallowInterceptTouchEvent(true);
            }
            return true;
        }
        this.f2348k0 = null;
        if (this.f2372z == null) {
            GestureDetector gestureDetector2 = this.N;
            if (gestureDetector2 != null) {
                gestureDetector2.onTouchEvent(motionEvent);
            }
            return true;
        }
        if (!this.K && ((gestureDetector = this.M) == null || gestureDetector.onTouchEvent(motionEvent))) {
            this.I = false;
            this.J = false;
            this.L = 0;
            return true;
        }
        float f12 = 0.0f;
        if (this.A == null) {
            this.A = new PointF(0.0f, 0.0f);
        }
        if (this.B == null) {
            this.B = new PointF(0.0f, 0.0f);
        }
        if (this.c0 == null) {
            this.c0 = new PointF(0.0f, 0.0f);
        }
        this.B.set(this.f2372z);
        int pointerCount = motionEvent.getPointerCount();
        int action = motionEvent.getAction();
        Handler handler = this.f2356o0;
        if (action == 0) {
            this.f2348k0 = null;
            parent = getParent();
            if (parent != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
            this.L = Math.max(this.L, pointerCount);
            if (pointerCount >= 2) {
                if (this.f2361s) {
                    float x6 = motionEvent.getX(0) - motionEvent.getX(1);
                    float y10 = motionEvent.getY(0) - motionEvent.getY(1);
                    float fSqrt = (float) Math.sqrt((y10 * y10) + (x6 * x6));
                    this.f2370y = this.x;
                    this.f2334d0 = fSqrt;
                    PointF pointF4 = this.A;
                    PointF pointF5 = this.f2372z;
                    pointF4.set(pointF5.x, pointF5.y);
                    this.c0.set((motionEvent.getX(1) + motionEvent.getX(0)) / 2.0f, (motionEvent.getY(1) + motionEvent.getY(0)) / 2.0f);
                } else {
                    this.L = 0;
                }
                handler.removeMessages(1);
            } else if (!this.K) {
                PointF pointF6 = this.A;
                PointF pointF7 = this.f2372z;
                pointF6.set(pointF7.x, pointF7.y);
                this.c0.set(motionEvent.getX(), motionEvent.getY());
                handler.sendEmptyMessageDelayed(1, 600L);
            }
            z10 = true;
        } else if (action == 1) {
            handler.removeMessages(1);
            if (this.K) {
                this.K = false;
                if (!this.f2340g0) {
                    j(this.f2344i0, this.c0);
                }
            }
            if (this.L <= 0 && ((z11 = this.I) || this.J)) {
                if (z11 && pointerCount == 2) {
                    this.J = true;
                    PointF pointF8 = this.A;
                    PointF pointF9 = this.f2372z;
                    pointF8.set(pointF9.x, pointF9.y);
                    if (motionEvent.getActionIndex() == 1) {
                        pointF = this.c0;
                        x = motionEvent.getX(0);
                        y7 = motionEvent.getY(0);
                    } else {
                        pointF = this.c0;
                        x = motionEvent.getX(1);
                        y7 = motionEvent.getY(1);
                    }
                    pointF.set(x, y7);
                }
                if (pointerCount < 3) {
                    this.I = false;
                }
                if (pointerCount < 2) {
                    this.J = false;
                    this.L = 0;
                }
                u(true);
            } else if (pointerCount == 1) {
                this.I = false;
                this.J = false;
                this.L = 0;
            }
            z10 = true;
        } else {
            if (action != 2) {
                if (action != 5) {
                    if (action != 6) {
                        if (action != 261) {
                            if (action != 262) {
                            }
                        }
                        z10 = true;
                    }
                    handler.removeMessages(1);
                    if (this.K) {
                        this.K = false;
                        if (!this.f2340g0) {
                            j(this.f2344i0, this.c0);
                        }
                    }
                    if (this.L <= 0) {
                        if (pointerCount == 1) {
                            this.I = false;
                            this.J = false;
                            this.L = 0;
                        }
                    } else if (pointerCount == 1) {
                        this.I = false;
                        this.J = false;
                        this.L = 0;
                    }
                    z10 = true;
                }
                this.f2348k0 = null;
                parent = getParent();
                if (parent != null) {
                    parent.requestDisallowInterceptTouchEvent(true);
                }
                this.L = Math.max(this.L, pointerCount);
                if (pointerCount >= 2) {
                    if (this.f2361s) {
                        float x10 = motionEvent.getX(0) - motionEvent.getX(1);
                        float y11 = motionEvent.getY(0) - motionEvent.getY(1);
                        float fSqrt2 = (float) Math.sqrt((y11 * y11) + (x10 * x10));
                        this.f2370y = this.x;
                        this.f2334d0 = fSqrt2;
                        PointF pointF10 = this.A;
                        PointF pointF11 = this.f2372z;
                        pointF10.set(pointF11.x, pointF11.y);
                        this.c0.set((motionEvent.getX(1) + motionEvent.getX(0)) / 2.0f, (motionEvent.getY(1) + motionEvent.getY(0)) / 2.0f);
                    } else {
                        this.L = 0;
                    }
                    handler.removeMessages(1);
                } else if (!this.K) {
                    PointF pointF12 = this.A;
                    PointF pointF13 = this.f2372z;
                    pointF12.set(pointF13.x, pointF13.y);
                    this.c0.set(motionEvent.getX(), motionEvent.getY());
                    handler.sendEmptyMessageDelayed(1, 600L);
                }
                z10 = true;
            } else {
                if (this.L <= 0) {
                    z12 = false;
                } else if (pointerCount >= 2) {
                    float x11 = motionEvent.getX(0) - motionEvent.getX(1);
                    float y12 = motionEvent.getY(0) - motionEvent.getY(1);
                    float fSqrt3 = (float) Math.sqrt((y12 * y12) + (x11 * x11));
                    float x12 = (motionEvent.getX(1) + motionEvent.getX(0)) / 2.0f;
                    float y13 = (motionEvent.getY(1) + motionEvent.getY(0)) / 2.0f;
                    if (this.f2361s) {
                        PointF pointF14 = this.c0;
                        float f13 = pointF14.x - x12;
                        float f14 = pointF14.y - y13;
                        if (((float) Math.sqrt((f14 * f14) + (f13 * f13))) > 5.0f || Math.abs(fSqrt3 - this.f2334d0) > 5.0f || this.J) {
                            this.I = true;
                            this.J = true;
                            double d10 = this.x;
                            float fMin = Math.min(this.f2343i, (fSqrt3 / this.f2334d0) * this.f2370y);
                            this.x = fMin;
                            if (fMin <= q()) {
                                this.f2334d0 = fSqrt3;
                                this.f2370y = q();
                                this.c0.set(x12, y13);
                                this.A.set(this.f2372z);
                            } else if (this.f2360r) {
                                PointF pointF15 = this.c0;
                                float f15 = pointF15.x;
                                PointF pointF16 = this.A;
                                float f16 = f15 - pointF16.x;
                                float f17 = pointF15.y - pointF16.y;
                                float f18 = this.x / this.f2370y;
                                float f19 = f16 * f18;
                                float f20 = f18 * f17;
                                PointF pointF17 = this.f2372z;
                                pointF17.x = x12 - f19;
                                pointF17.y = y13 - f20;
                                if ((((double) w()) * d10 < getHeight() && this.x * w() >= getHeight()) || (d10 * ((double) x()) < getWidth() && this.x * x() >= getWidth())) {
                                    l(true);
                                    this.c0.set(x12, y13);
                                    this.A.set(this.f2372z);
                                    this.f2370y = this.x;
                                    this.f2334d0 = fSqrt3;
                                }
                            } else {
                                if (this.E != null) {
                                    this.f2372z.x = (getWidth() / 2) - (this.x * this.E.x);
                                    pointF3 = this.f2372z;
                                    height2 = getHeight() / 2;
                                    f11 = this.x;
                                    fW2 = this.E.y;
                                } else {
                                    this.f2372z.x = (getWidth() / 2) - (this.x * (x() / 2));
                                    pointF3 = this.f2372z;
                                    height2 = getHeight() / 2;
                                    f11 = this.x;
                                    fW2 = w() / 2;
                                }
                                pointF3.y = height2 - (f11 * fW2);
                            }
                            l(true);
                            u(this.f2359q);
                            z12 = true;
                        }
                    }
                    z12 = false;
                } else {
                    if (this.K) {
                        float fAbs = (Math.abs(this.f2346j0.y - motionEvent.getY()) * 2.0f) + this.f2336e0;
                        if (this.f2338f0 == -1.0f) {
                            this.f2338f0 = fAbs;
                        }
                        float y14 = motionEvent.getY();
                        PointF pointF18 = this.f2342h0;
                        boolean z13 = y14 > pointF18.y;
                        pointF18.set(0.0f, motionEvent.getY());
                        float f21 = 1.0f;
                        float fAbs2 = Math.abs(1.0f - (fAbs / this.f2338f0)) * 0.5f;
                        if (fAbs2 > 0.03f || this.f2340g0) {
                            this.f2340g0 = true;
                            if (this.f2338f0 > 0.0f) {
                                f21 = z13 ? 1.0f + fAbs2 : 1.0f - fAbs2;
                            }
                            double d11 = this.x;
                            float fMax = Math.max(q(), Math.min(this.f2343i, this.x * f21));
                            this.x = fMax;
                            if (this.f2360r) {
                                PointF pointF19 = this.c0;
                                float f22 = pointF19.x;
                                PointF pointF20 = this.A;
                                float f23 = f22 - pointF20.x;
                                float f24 = pointF19.y;
                                float f25 = f24 - pointF20.y;
                                float f26 = fMax / this.f2370y;
                                float f27 = f23 * f26;
                                float f28 = f26 * f25;
                                PointF pointF21 = this.f2372z;
                                pointF21.x = f22 - f27;
                                pointF21.y = f24 - f28;
                                if ((((double) w()) * d11 < getHeight() && this.x * w() >= getHeight()) || (d11 * ((double) x()) < getWidth() && this.x * x() >= getWidth())) {
                                    l(true);
                                    this.c0.set(z(this.f2344i0));
                                    this.A.set(this.f2372z);
                                    this.f2370y = this.x;
                                }
                            } else {
                                if (this.E != null) {
                                    this.f2372z.x = (getWidth() / 2) - (this.x * this.E.x);
                                    pointF2 = this.f2372z;
                                    height = getHeight() / 2;
                                    f10 = this.x;
                                    fW = this.E.y;
                                } else {
                                    this.f2372z.x = (getWidth() / 2) - (this.x * (x() / 2));
                                    pointF2 = this.f2372z;
                                    height = getHeight() / 2;
                                    f10 = this.x;
                                    fW = w() / 2;
                                }
                                pointF2.y = height - (f10 * fW);
                            }
                            f12 = fAbs;
                        } else {
                            f12 = fAbs;
                        }
                        this.f2338f0 = f12;
                        l(true);
                    } else {
                        if (!this.I) {
                            float fAbs3 = Math.abs(motionEvent.getX() - this.c0.x);
                            float fAbs4 = Math.abs(motionEvent.getY() - this.c0.y);
                            float f29 = this.f2371y0 * 5.0f;
                            if (fAbs3 > f29 || fAbs4 > f29 || this.J) {
                                this.f2372z.x = (motionEvent.getX() - this.c0.x) + this.A.x;
                                this.f2372z.y = (motionEvent.getY() - this.c0.y) + this.A.y;
                                PointF pointF22 = this.f2372z;
                                float f30 = pointF22.x;
                                float f31 = pointF22.y;
                                l(true);
                                PointF pointF23 = this.f2372z;
                                boolean z14 = f30 != pointF23.x;
                                float f32 = pointF23.y;
                                boolean z15 = f31 != f32;
                                boolean z16 = z14 && fAbs3 > fAbs4 && !this.J;
                                boolean z17 = z15 && fAbs4 > fAbs3 && !this.J;
                                boolean z18 = f31 == f32 && fAbs4 > 3.0f * f29;
                                if (!z16 && !z17 && (!z14 || !z15 || z18 || this.J)) {
                                    this.J = true;
                                } else if (fAbs3 > f29 || fAbs4 > f29) {
                                    this.L = 0;
                                    handler.removeMessages(1);
                                    ViewParent parent3 = getParent();
                                    if (parent3 != null) {
                                        parent3.requestDisallowInterceptTouchEvent(false);
                                    }
                                }
                                if (!this.f2360r) {
                                    PointF pointF24 = this.f2372z;
                                    PointF pointF25 = this.A;
                                    pointF24.x = pointF25.x;
                                    pointF24.y = pointF25.y;
                                    ViewParent parent4 = getParent();
                                    if (parent4 != null) {
                                        parent4.requestDisallowInterceptTouchEvent(false);
                                    }
                                }
                            }
                        }
                        z12 = false;
                    }
                    u(this.f2359q);
                    z12 = true;
                }
                if (z12) {
                    handler.removeMessages(1);
                    invalidate();
                    z10 = true;
                }
            }
            z10 = false;
        }
        return z10 || super.onTouchEvent(motionEvent);
    }

    public final boolean p() {
        boolean z10 = true;
        if (this.f2329a != null && !this.f2331b) {
            return true;
        }
        LinkedHashMap linkedHashMap = this.f2337f;
        if (linkedHashMap == null) {
            return false;
        }
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            if (((Integer) entry.getKey()).intValue() == this.f2335e) {
                for (j jVar : (List) entry.getValue()) {
                    if (jVar.d || jVar.f2406c == null) {
                        z10 = false;
                    }
                }
            }
        }
        return z10;
    }

    public final float q() {
        int paddingTop = getPaddingTop() + getPaddingBottom();
        int paddingRight = getPaddingRight() + getPaddingLeft();
        int i10 = this.f2351m;
        if (i10 == 2 || i10 == 4) {
            return Math.max((getWidth() - paddingRight) / x(), (getHeight() - paddingTop) / w());
        }
        if (i10 == 3) {
            float f10 = this.f2345j;
            if (f10 > 0.0f) {
                return f10;
            }
        }
        return Math.min((getWidth() - paddingRight) / x(), (getHeight() - paddingTop) / w());
    }

    public final synchronized void r(Bitmap bitmap) {
        i("onPreviewLoaded", new Object[0]);
        if (this.f2329a == null && !this.f2352m0) {
            this.f2329a = bitmap;
            this.f2331b = true;
            if (h()) {
                invalidate();
                requestLayout();
            }
            return;
        }
        bitmap.recycle();
    }

    public final void s() {
        Float f10;
        if (getWidth() == 0 || getHeight() == 0 || this.F <= 0 || this.G <= 0) {
            return;
        }
        if (this.D != null && (f10 = this.C) != null) {
            this.x = f10.floatValue();
            if (this.f2372z == null) {
                this.f2372z = new PointF();
            }
            this.f2372z.x = (getWidth() / 2) - (this.x * this.D.x);
            this.f2372z.y = (getHeight() / 2) - (this.x * this.D.y);
            this.D = null;
            this.C = null;
            l(true);
            u(true);
        }
        l(false);
    }

    public final void setBitmapDecoderClass(Class<? extends y0.c> cls) {
        if (cls == null) {
            throw new IllegalArgumentException("Decoder class cannot be set to null");
        }
        this.f2330a0 = new y0.a(cls);
    }

    public final void setBitmapDecoderFactory(y0.b<? extends y0.c> bVar) {
        if (bVar == null) {
            throw new IllegalArgumentException("Decoder factory cannot be set to null");
        }
        this.f2330a0 = bVar;
    }

    public final void setDebug(boolean z10) {
        this.f2339g = z10;
    }

    public final void setDoubleTapZoomDpi(int i10) {
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        setDoubleTapZoomScale(((displayMetrics.xdpi + displayMetrics.ydpi) / 2.0f) / i10);
    }

    public final void setDoubleTapZoomDuration(int i10) {
        this.f2367w = Math.max(0, i10);
    }

    public final void setDoubleTapZoomScale(float f10) {
        this.f2364u = f10;
    }

    public final void setDoubleTapZoomStyle(int i10) {
        if (!A0.contains(Integer.valueOf(i10))) {
            throw new IllegalArgumentException(alldocumentreader.office.viewer.filereader.utils.d.b("Invalid zoom style: ", i10));
        }
        this.f2365v = i10;
    }

    public void setEagerLoadingEnabled(boolean z10) {
        this.f2359q = z10;
    }

    public void setExecutor(Executor executor) {
        if (executor == null) {
            throw new NullPointerException("Executor must not be null");
        }
        this.f2357p = executor;
    }

    public final void setImage(x0.a aVar) {
        Integer num;
        if (aVar == null) {
            throw new NullPointerException("imageSource must not be null");
        }
        v(true);
        Uri uri = aVar.f18663a;
        this.d = uri;
        if (uri == null && (num = aVar.f18664b) != null) {
            this.d = Uri.parse("android.resource://" + getContext().getPackageName() + PackagingURIHelper.FORWARD_SLASH_STRING + num);
        }
        if (aVar.f18665c) {
            new l(this, getContext(), this.f2332b0, this.d).executeOnExecutor(this.f2357p, new Void[0]);
        } else {
            new f(this, getContext(), this.f2330a0, this.d).executeOnExecutor(this.f2357p, new Void[0]);
        }
    }

    public final void setMaxScale(float f10) {
        this.f2343i = f10;
    }

    public void setMaxTileSize(int i10) {
        this.f2353n = i10;
        this.f2355o = i10;
    }

    public final void setMaximumDpi(int i10) {
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        setMinScale(((displayMetrics.xdpi + displayMetrics.ydpi) / 2.0f) / i10);
    }

    public final void setMinScale(float f10) {
        this.f2345j = f10;
    }

    public final void setMinimumDpi(int i10) {
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        setMaxScale(((displayMetrics.xdpi + displayMetrics.ydpi) / 2.0f) / i10);
    }

    public final void setMinimumScaleType(int i10) {
        if (!D0.contains(Integer.valueOf(i10))) {
            throw new IllegalArgumentException(alldocumentreader.office.viewer.filereader.utils.d.b("Invalid scale type: ", i10));
        }
        this.f2351m = i10;
        if (this.f2350l0) {
            l(true);
            invalidate();
        }
    }

    public void setMinimumTileDpi(int i10) {
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        this.f2347k = (int) Math.min((displayMetrics.xdpi + displayMetrics.ydpi) / 2.0f, i10);
        if (this.f2350l0) {
            v(false);
            invalidate();
        }
    }

    public void setOnImageEventListener(g gVar) {
    }

    @Override // android.view.View
    public void setOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.f2354n0 = onLongClickListener;
    }

    public void setOnStateChangedListener(h hVar) {
    }

    public final void setOrientation(int i10) {
        if (!f2328z0.contains(Integer.valueOf(i10))) {
            throw new IllegalArgumentException(alldocumentreader.office.viewer.filereader.utils.d.b("Invalid orientation: ", i10));
        }
        this.f2341h = i10;
        v(false);
        invalidate();
        requestLayout();
    }

    public final void setPanEnabled(boolean z10) {
        PointF pointF;
        this.f2360r = z10;
        if (z10 || (pointF = this.f2372z) == null) {
            return;
        }
        pointF.x = (getWidth() / 2) - (this.x * (x() / 2));
        this.f2372z.y = (getHeight() / 2) - (this.x * (w() / 2));
        if (this.f2350l0) {
            u(true);
            invalidate();
        }
    }

    public final void setPanLimit(int i10) {
        if (!C0.contains(Integer.valueOf(i10))) {
            throw new IllegalArgumentException(alldocumentreader.office.viewer.filereader.utils.d.b("Invalid pan limit: ", i10));
        }
        this.f2349l = i10;
        if (this.f2350l0) {
            l(true);
            invalidate();
        }
    }

    public final void setQuickScaleEnabled(boolean z10) {
        this.t = z10;
    }

    public final void setRegionDecoderClass(Class<? extends y0.d> cls) {
        if (cls == null) {
            throw new IllegalArgumentException("Decoder class cannot be set to null");
        }
        this.f2332b0 = new y0.a(cls);
    }

    public final void setRegionDecoderFactory(y0.b<? extends y0.d> bVar) {
        if (bVar == null) {
            throw new IllegalArgumentException("Decoder factory cannot be set to null");
        }
        this.f2332b0 = bVar;
    }

    public final void setTileBackgroundColor(int i10) {
        if (Color.alpha(i10) == 0) {
            this.f2362s0 = null;
        } else {
            Paint paint = new Paint();
            this.f2362s0 = paint;
            paint.setStyle(Paint.Style.FILL);
            this.f2362s0.setColor(i10);
        }
        invalidate();
    }

    public final void setZoomEnabled(boolean z10) {
        this.f2361s = z10;
    }

    public final int t(int i10) {
        return (int) (this.f2371y0 * i10);
    }

    public final void u(boolean z10) {
        if (this.O == null || this.f2337f == null) {
            return;
        }
        int iMin = Math.min(this.f2335e, f(this.x));
        Iterator it = this.f2337f.entrySet().iterator();
        while (it.hasNext()) {
            for (j jVar : (List) ((Map.Entry) it.next()).getValue()) {
                int i10 = jVar.f2405b;
                if (i10 < iMin || (i10 > iMin && i10 != this.f2335e)) {
                    jVar.f2407e = false;
                    Bitmap bitmap = jVar.f2406c;
                    if (bitmap != null) {
                        bitmap.recycle();
                        jVar.f2406c = null;
                    }
                }
                int i11 = jVar.f2405b;
                if (i11 == iMin) {
                    PointF pointF = this.f2372z;
                    float f10 = pointF == null ? Float.NaN : (0.0f - pointF.x) / this.x;
                    float width = getWidth();
                    PointF pointF2 = this.f2372z;
                    float f11 = pointF2 == null ? Float.NaN : (width - pointF2.x) / this.x;
                    float f12 = pointF2 == null ? Float.NaN : (0.0f - pointF2.y) / this.x;
                    float height = getHeight();
                    PointF pointF3 = this.f2372z;
                    float f13 = pointF3 != null ? (height - pointF3.y) / this.x : Float.NaN;
                    Rect rect = jVar.f2404a;
                    if (f10 <= ((float) rect.right) && ((float) rect.left) <= f11 && f12 <= ((float) rect.bottom) && ((float) rect.top) <= f13) {
                        jVar.f2407e = true;
                        if (!jVar.d && jVar.f2406c == null && z10) {
                            new k(this, this.O, jVar).executeOnExecutor(this.f2357p, new Void[0]);
                        }
                    } else if (jVar.f2405b != this.f2335e) {
                        jVar.f2407e = false;
                        Bitmap bitmap2 = jVar.f2406c;
                        if (bitmap2 != null) {
                            bitmap2.recycle();
                            jVar.f2406c = null;
                        }
                    }
                } else if (i11 == this.f2335e) {
                    jVar.f2407e = true;
                }
            }
        }
    }

    public final void v(boolean z10) {
        i("reset newImage=" + z10, new Object[0]);
        this.x = 0.0f;
        this.f2370y = 0.0f;
        this.f2372z = null;
        this.A = null;
        this.B = null;
        this.C = Float.valueOf(0.0f);
        this.D = null;
        this.E = null;
        this.I = false;
        this.J = false;
        this.K = false;
        this.L = 0;
        this.f2335e = 0;
        this.c0 = null;
        this.f2334d0 = 0.0f;
        this.f2338f0 = 0.0f;
        this.f2340g0 = false;
        this.f2344i0 = null;
        this.f2342h0 = null;
        this.f2346j0 = null;
        this.f2348k0 = null;
        this.f2363t0 = null;
        this.u0 = null;
        this.f2366v0 = null;
        if (z10) {
            this.d = null;
            ReentrantReadWriteLock reentrantReadWriteLock = this.P;
            reentrantReadWriteLock.writeLock().lock();
            try {
                y0.d dVar = this.O;
                if (dVar != null) {
                    dVar.b();
                    this.O = null;
                }
                reentrantReadWriteLock.writeLock().unlock();
                Bitmap bitmap = this.f2329a;
                if (bitmap != null && !this.f2333c) {
                    bitmap.recycle();
                }
                this.F = 0;
                this.G = 0;
                this.H = 0;
                this.f2350l0 = false;
                this.f2352m0 = false;
                this.f2329a = null;
                this.f2331b = false;
                this.f2333c = false;
            } catch (Throwable th2) {
                reentrantReadWriteLock.writeLock().unlock();
                throw th2;
            }
        }
        LinkedHashMap linkedHashMap = this.f2337f;
        if (linkedHashMap != null) {
            Iterator it = linkedHashMap.entrySet().iterator();
            while (it.hasNext()) {
                for (j jVar : (List) ((Map.Entry) it.next()).getValue()) {
                    jVar.f2407e = false;
                    Bitmap bitmap2 = jVar.f2406c;
                    if (bitmap2 != null) {
                        bitmap2.recycle();
                        jVar.f2406c = null;
                    }
                }
            }
            this.f2337f = null;
        }
        setGestureDetector(getContext());
    }

    public final int w() {
        int requiredRotation = getRequiredRotation();
        return (requiredRotation == 90 || requiredRotation == 270) ? this.F : this.G;
    }

    public final int x() {
        int requiredRotation = getRequiredRotation();
        return (requiredRotation == 90 || requiredRotation == 270) ? this.G : this.F;
    }

    public final PointF z(PointF pointF) {
        float f10 = pointF.x;
        float f11 = pointF.y;
        PointF pointF2 = new PointF();
        if (this.f2372z == null) {
            return null;
        }
        pointF2.set(A(f10), B(f11));
        return pointF2;
    }
}
