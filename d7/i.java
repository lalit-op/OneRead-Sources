package d7;

import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.os.Build;
import android.util.Log;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class i implements c {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final Bitmap.Config f10237j = Bitmap.Config.ARGB_8888;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j f10238a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Set<Bitmap.Config> f10239b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a f10240c;
    public final long d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f10241e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f10242f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f10243g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f10244h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f10245i;

    public static final class a {
    }

    public i(long j10) {
        l lVar = new l();
        HashSet hashSet = new HashSet(Arrays.asList(Bitmap.Config.values()));
        int i10 = Build.VERSION.SDK_INT;
        hashSet.add(null);
        if (i10 >= 26) {
            hashSet.remove(Bitmap.Config.HARDWARE);
        }
        Set<Bitmap.Config> setUnmodifiableSet = Collections.unmodifiableSet(hashSet);
        this.d = j10;
        this.f10238a = lVar;
        this.f10239b = setUnmodifiableSet;
        this.f10240c = new a();
    }

    @Override // d7.c
    @SuppressLint({"InlinedApi"})
    public final void a(int i10) {
        if (Log.isLoggable("LruBitmapPool", 3)) {
            Log.d("LruBitmapPool", "trimMemory, level=" + i10);
        }
        if (i10 >= 40 || (Build.VERSION.SDK_INT >= 23 && i10 >= 20)) {
            b();
        } else if (i10 >= 20 || i10 == 15) {
            h(this.d / 2);
        }
    }

    @Override // d7.c
    public final void b() {
        if (Log.isLoggable("LruBitmapPool", 3)) {
            Log.d("LruBitmapPool", "clearMemory");
        }
        h(0L);
    }

    @Override // d7.c
    public final Bitmap c(int i10, int i11, Bitmap.Config config) {
        Bitmap bitmapG = g(i10, i11, config);
        if (bitmapG != null) {
            return bitmapG;
        }
        if (config == null) {
            config = f10237j;
        }
        return Bitmap.createBitmap(i10, i11, config);
    }

    @Override // d7.c
    public final synchronized void d(Bitmap bitmap) {
        try {
            if (bitmap == null) {
                throw new NullPointerException("Bitmap must not be null");
            }
            if (bitmap.isRecycled()) {
                throw new IllegalStateException("Cannot pool recycled bitmap");
            }
            if (bitmap.isMutable()) {
                ((l) this.f10238a).getClass();
                if (w7.j.c(bitmap) <= this.d && this.f10239b.contains(bitmap.getConfig())) {
                    ((l) this.f10238a).getClass();
                    int iC = w7.j.c(bitmap);
                    ((l) this.f10238a).f(bitmap);
                    this.f10240c.getClass();
                    this.f10244h++;
                    this.f10241e += (long) iC;
                    if (Log.isLoggable("LruBitmapPool", 2)) {
                        Log.v("LruBitmapPool", "Put bitmap in pool=" + ((l) this.f10238a).e(bitmap));
                    }
                    if (Log.isLoggable("LruBitmapPool", 2)) {
                        f();
                    }
                    h(this.d);
                    return;
                }
            }
            if (Log.isLoggable("LruBitmapPool", 2)) {
                Log.v("LruBitmapPool", "Reject bitmap from pool, bitmap: " + ((l) this.f10238a).e(bitmap) + ", is mutable: " + bitmap.isMutable() + ", is allowed config: " + this.f10239b.contains(bitmap.getConfig()));
            }
            bitmap.recycle();
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // d7.c
    public final Bitmap e(int i10, int i11, Bitmap.Config config) {
        Bitmap bitmapG = g(i10, i11, config);
        if (bitmapG != null) {
            bitmapG.eraseColor(0);
            return bitmapG;
        }
        if (config == null) {
            config = f10237j;
        }
        return Bitmap.createBitmap(i10, i11, config);
    }

    public final void f() {
        Log.v("LruBitmapPool", "Hits=" + this.f10242f + ", misses=" + this.f10243g + ", puts=" + this.f10244h + ", evictions=" + this.f10245i + ", currentSize=" + this.f10241e + ", maxSize=" + this.d + "\nStrategy=" + this.f10238a);
    }

    public final synchronized Bitmap g(int i10, int i11, Bitmap.Config config) {
        Bitmap bitmapB;
        try {
            if (Build.VERSION.SDK_INT >= 26 && config == Bitmap.Config.HARDWARE) {
                throw new IllegalArgumentException("Cannot create a mutable Bitmap with config: " + config + ". Consider setting Downsampler#ALLOW_HARDWARE_CONFIG to false in your RequestOptions and/or in GlideBuilder.setDefaultRequestOptions");
            }
            bitmapB = ((l) this.f10238a).b(i10, i11, config != null ? config : f10237j);
            if (bitmapB == null) {
                if (Log.isLoggable("LruBitmapPool", 3)) {
                    StringBuilder sb2 = new StringBuilder("Missing bitmap=");
                    ((l) this.f10238a).getClass();
                    sb2.append(l.c(w7.j.b(i10, i11, config), config));
                    Log.d("LruBitmapPool", sb2.toString());
                }
                this.f10243g++;
            } else {
                this.f10242f++;
                long j10 = this.f10241e;
                ((l) this.f10238a).getClass();
                this.f10241e = j10 - ((long) w7.j.c(bitmapB));
                this.f10240c.getClass();
                bitmapB.setHasAlpha(true);
                bitmapB.setPremultiplied(true);
            }
            if (Log.isLoggable("LruBitmapPool", 2)) {
                StringBuilder sb3 = new StringBuilder("Get bitmap=");
                ((l) this.f10238a).getClass();
                sb3.append(l.c(w7.j.b(i10, i11, config), config));
                Log.v("LruBitmapPool", sb3.toString());
            }
            if (Log.isLoggable("LruBitmapPool", 2)) {
                f();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return bitmapB;
    }

    public final synchronized void h(long j10) {
        while (this.f10241e > j10) {
            l lVar = (l) this.f10238a;
            Bitmap bitmapC = lVar.f10251b.c();
            if (bitmapC != null) {
                lVar.a(Integer.valueOf(w7.j.c(bitmapC)), bitmapC);
            }
            if (bitmapC == null) {
                if (Log.isLoggable("LruBitmapPool", 5)) {
                    Log.w("LruBitmapPool", "Size mismatch, resetting");
                    f();
                }
                this.f10241e = 0L;
                return;
            }
            this.f10240c.getClass();
            long j11 = this.f10241e;
            ((l) this.f10238a).getClass();
            this.f10241e = j11 - ((long) w7.j.c(bitmapC));
            this.f10245i++;
            if (Log.isLoggable("LruBitmapPool", 3)) {
                Log.d("LruBitmapPool", "Evicting bitmap=" + ((l) this.f10238a).e(bitmapC));
            }
            if (Log.isLoggable("LruBitmapPool", 2)) {
                f();
            }
            bitmapC.recycle();
        }
    }
}
