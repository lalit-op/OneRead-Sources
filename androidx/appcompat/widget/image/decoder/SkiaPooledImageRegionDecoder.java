package androidx.appcompat.widget.image.decoder;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapRegionDecoder;
import android.graphics.Point;
import android.graphics.Rect;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.Keep;
import androidx.appcompat.widget.image.SubsamplingScaleImageView;
import com.google.ads.ADRequestList;
import java.io.File;
import java.io.InputStream;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import y0.d;

/* JADX INFO: loaded from: classes.dex */
public class SkiaPooledImageRegionDecoder implements d {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static boolean f2422i = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Bitmap.Config f2425c;
    public Context d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Uri f2426e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public a f2423a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ReentrantReadWriteLock f2424b = new ReentrantReadWriteLock(true);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f2427f = Long.MAX_VALUE;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Point f2428g = new Point(0, 0);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final AtomicBoolean f2429h = new AtomicBoolean(false);

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Semaphore f2430a = new Semaphore(0, true);

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final ConcurrentHashMap f2431b = new ConcurrentHashMap();

        public static void a(a aVar) {
            synchronized (aVar) {
                while (!aVar.f2431b.isEmpty()) {
                    BitmapRegionDecoder bitmapRegionDecoderD = aVar.d();
                    bitmapRegionDecoderD.recycle();
                    aVar.f2431b.remove(bitmapRegionDecoderD);
                }
            }
        }

        public static void b(a aVar, BitmapRegionDecoder bitmapRegionDecoder) {
            boolean z10;
            synchronized (aVar) {
                Iterator it = aVar.f2431b.entrySet().iterator();
                while (true) {
                    if (it.hasNext()) {
                        Map.Entry entry = (Map.Entry) it.next();
                        if (bitmapRegionDecoder == entry.getKey()) {
                            if (((Boolean) entry.getValue()).booleanValue()) {
                                entry.setValue(Boolean.FALSE);
                                z10 = true;
                            }
                        }
                    }
                    z10 = false;
                }
            }
            if (z10) {
                aVar.f2430a.release();
            }
        }

        public static boolean c(a aVar) {
            boolean zIsEmpty;
            synchronized (aVar) {
                zIsEmpty = aVar.f2431b.isEmpty();
            }
            return zIsEmpty;
        }

        public final BitmapRegionDecoder d() {
            this.f2430a.acquireUninterruptibly();
            synchronized (this) {
                for (Map.Entry entry : this.f2431b.entrySet()) {
                    if (!((Boolean) entry.getValue()).booleanValue()) {
                        entry.setValue(Boolean.TRUE);
                        return (BitmapRegionDecoder) entry.getKey();
                    }
                }
                return null;
            }
        }
    }

    @Keep
    public SkiaPooledImageRegionDecoder() {
        Bitmap.Config preferredBitmapConfig = SubsamplingScaleImageView.getPreferredBitmapConfig();
        this.f2425c = preferredBitmapConfig == null ? Bitmap.Config.RGB_565 : preferredBitmapConfig;
    }

    public static void e(String str) {
        if (f2422i) {
            Log.d("SkiaPooledImageRegionDecoder", str);
        }
    }

    @Keep
    public static void setDebug(boolean z10) {
        f2422i = z10;
    }

    @Override // y0.d
    public final synchronized boolean a() {
        a aVar;
        aVar = this.f2423a;
        return (aVar == null || a.c(aVar)) ? false : true;
    }

    @Override // y0.d
    public final synchronized void b() {
        this.f2424b.writeLock().lock();
        try {
            a aVar = this.f2423a;
            if (aVar != null) {
                a.a(aVar);
                this.f2423a = null;
                this.d = null;
                this.f2426e = null;
            }
            this.f2424b.writeLock().unlock();
        } catch (Throwable th2) {
            this.f2424b.writeLock().unlock();
            throw th2;
        }
    }

    @Override // y0.d
    public final Point c(Context context, Uri uri) {
        this.d = context;
        this.f2426e = uri;
        f();
        return this.f2428g;
    }

    @Override // y0.d
    public final Bitmap d(int i10, Rect rect) {
        e("Decode region " + rect + " on thread " + Thread.currentThread().getName());
        int iWidth = rect.width();
        Point point = this.f2428g;
        if ((iWidth < point.x || rect.height() < point.y) && this.f2429h.compareAndSet(false, true) && this.f2427f < Long.MAX_VALUE) {
            e("Starting lazy init of additional decoders");
            new androidx.appcompat.widget.image.decoder.a(this).start();
        }
        ReentrantReadWriteLock reentrantReadWriteLock = this.f2424b;
        reentrantReadWriteLock.readLock().lock();
        try {
            a aVar = this.f2423a;
            if (aVar != null) {
                BitmapRegionDecoder bitmapRegionDecoderD = aVar.d();
                if (bitmapRegionDecoderD != null) {
                    try {
                        if (!bitmapRegionDecoderD.isRecycled()) {
                            BitmapFactory.Options options = new BitmapFactory.Options();
                            options.inSampleSize = i10;
                            options.inPreferredConfig = this.f2425c;
                            Bitmap bitmapDecodeRegion = bitmapRegionDecoderD.decodeRegion(rect, options);
                            if (bitmapDecodeRegion == null) {
                                throw new RuntimeException("Skia image decoder returned null bitmap - image format may not be supported");
                            }
                            a.b(this.f2423a, bitmapRegionDecoderD);
                            reentrantReadWriteLock.readLock().unlock();
                            return bitmapDecodeRegion;
                        }
                    } catch (Throwable th2) {
                        a.b(this.f2423a, bitmapRegionDecoderD);
                        throw th2;
                    }
                }
                if (bitmapRegionDecoderD != null) {
                    a.b(this.f2423a, bitmapRegionDecoderD);
                }
            }
            throw new IllegalStateException("Cannot decode region after decoder has been recycled");
        } catch (Throwable th3) {
            reentrantReadWriteLock.readLock().unlock();
            throw th3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:47:0x0123 A[Catch: all -> 0x013f, TRY_LEAVE, TryCatch #9 {all -> 0x013f, blocks: (B:45:0x011f, B:47:0x0123, B:49:0x0130, B:52:0x0133, B:53:0x0134, B:48:0x0124), top: B:86:0x011f, inners: #4 }] */
    /* JADX WARN: Code duplicated, block: B:77:0x0124 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public final void f() {
        BitmapRegionDecoder bitmapRegionDecoderNewInstance;
        InputStream inputStreamOpen;
        a aVar;
        int identifier;
        String string = this.f2426e.toString();
        long length = Long.MAX_VALUE;
        try {
            if (!string.startsWith("android.resource://")) {
                if (string.startsWith("file:///android_asset/")) {
                    String strSubstring = string.substring(22);
                    try {
                        length = this.d.getAssets().openFd(strSubstring).getLength();
                    } catch (Exception unused) {
                    }
                    inputStreamOpen = this.d.getAssets().open(strSubstring, 1);
                } else if (string.startsWith("file://")) {
                    BitmapRegionDecoder bitmapRegionDecoderNewInstance2 = BitmapRegionDecoder.newInstance(string.substring(7), false);
                    try {
                        File file = new File(string);
                        if (file.exists()) {
                            length = file.length();
                        }
                    } catch (Exception unused2) {
                    }
                    bitmapRegionDecoderNewInstance = bitmapRegionDecoderNewInstance2;
                } else {
                    InputStream inputStreamOpenInputStream = null;
                    try {
                        ContentResolver contentResolver = this.d.getContentResolver();
                        inputStreamOpenInputStream = contentResolver.openInputStream(this.f2426e);
                        BitmapRegionDecoder bitmapRegionDecoderNewInstance3 = BitmapRegionDecoder.newInstance(inputStreamOpenInputStream, false);
                        try {
                            AssetFileDescriptor assetFileDescriptorOpenAssetFileDescriptor = contentResolver.openAssetFileDescriptor(this.f2426e, ADRequestList.ORDER_R);
                            if (assetFileDescriptorOpenAssetFileDescriptor != null) {
                                length = assetFileDescriptorOpenAssetFileDescriptor.getLength();
                            }
                        } catch (Exception unused3) {
                        }
                        if (inputStreamOpenInputStream != null) {
                            try {
                                inputStreamOpenInputStream.close();
                            } catch (Exception unused4) {
                            }
                        }
                        bitmapRegionDecoderNewInstance = bitmapRegionDecoderNewInstance3;
                    } catch (Throwable th2) {
                        if (inputStreamOpenInputStream != null) {
                            try {
                                inputStreamOpenInputStream.close();
                            } catch (Exception unused5) {
                            }
                        }
                        throw th2;
                    }
                }
                this.f2427f = length;
                this.f2428g.set(bitmapRegionDecoderNewInstance.getWidth(), bitmapRegionDecoderNewInstance.getHeight());
                this.f2424b.writeLock().lock();
                aVar = this.f2423a;
                if (aVar != null) {
                    synchronized (aVar) {
                        aVar.f2431b.put(bitmapRegionDecoderNewInstance, Boolean.FALSE);
                        aVar.f2430a.release();
                    }
                }
                this.f2424b.writeLock().unlock();
                return;
            }
            String authority = this.f2426e.getAuthority();
            Resources resources = this.d.getPackageName().equals(authority) ? this.d.getResources() : this.d.getPackageManager().getResourcesForApplication(authority);
            List<String> pathSegments = this.f2426e.getPathSegments();
            int size = pathSegments.size();
            if (size == 2 && pathSegments.get(0).equals("drawable")) {
                identifier = resources.getIdentifier(pathSegments.get(1), "drawable", authority);
            } else if (size == 1 && TextUtils.isDigitsOnly(pathSegments.get(0))) {
                try {
                    identifier = Integer.parseInt(pathSegments.get(0));
                } catch (NumberFormatException unused6) {
                    identifier = 0;
                }
            } else {
                identifier = 0;
            }
            try {
                length = this.d.getResources().openRawResourceFd(identifier).getLength();
            } catch (Exception unused7) {
            }
            inputStreamOpen = this.d.getResources().openRawResource(identifier);
            aVar = this.f2423a;
            if (aVar != null) {
                synchronized (aVar) {
                    aVar.f2431b.put(bitmapRegionDecoderNewInstance, Boolean.FALSE);
                    aVar.f2430a.release();
                }
            }
            this.f2424b.writeLock().unlock();
            return;
        } catch (Throwable th3) {
            this.f2424b.writeLock().unlock();
            throw th3;
        }
        bitmapRegionDecoderNewInstance = BitmapRegionDecoder.newInstance(inputStreamOpen, false);
        this.f2427f = length;
        this.f2428g.set(bitmapRegionDecoderNewInstance.getWidth(), bitmapRegionDecoderNewInstance.getHeight());
        this.f2424b.writeLock().lock();
    }
}
