package androidx.appcompat.widget.image.decoder;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapRegionDecoder;
import android.graphics.Point;
import android.graphics.Rect;
import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.Keep;
import androidx.appcompat.widget.image.SubsamplingScaleImageView;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import y0.d;

/* JADX INFO: loaded from: classes.dex */
public class SkiaImageRegionDecoder implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public BitmapRegionDecoder f2419a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ReentrantReadWriteLock f2420b = new ReentrantReadWriteLock(true);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Bitmap.Config f2421c;

    @Keep
    public SkiaImageRegionDecoder() {
        Bitmap.Config preferredBitmapConfig = SubsamplingScaleImageView.getPreferredBitmapConfig();
        this.f2421c = preferredBitmapConfig == null ? Bitmap.Config.RGB_565 : preferredBitmapConfig;
    }

    @Override // y0.d
    public final synchronized boolean a() {
        BitmapRegionDecoder bitmapRegionDecoder;
        bitmapRegionDecoder = this.f2419a;
        return (bitmapRegionDecoder == null || bitmapRegionDecoder.isRecycled()) ? false : true;
    }

    @Override // y0.d
    public final synchronized void b() {
        this.f2420b.writeLock().lock();
        try {
            this.f2419a.recycle();
            this.f2419a = null;
            this.f2420b.writeLock().unlock();
        } catch (Throwable th2) {
            this.f2420b.writeLock().unlock();
            throw th2;
        }
    }

    @Override // y0.d
    public final Point c(Context context, Uri uri) throws IOException {
        BitmapRegionDecoder bitmapRegionDecoderNewInstance;
        InputStream inputStreamOpen;
        int identifier;
        String string = uri.toString();
        if (!string.startsWith("android.resource://")) {
            if (string.startsWith("file:///android_asset/")) {
                inputStreamOpen = context.getAssets().open(string.substring(22), 1);
            } else if (string.startsWith("file://")) {
                bitmapRegionDecoderNewInstance = BitmapRegionDecoder.newInstance(string.substring(7), false);
                this.f2419a = bitmapRegionDecoderNewInstance;
            } else {
                InputStream inputStream = null;
                try {
                    InputStream inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri);
                    if (inputStreamOpenInputStream == null) {
                        throw new Exception("Content resolver returned null stream. Unable to initialise with uri.");
                    }
                    this.f2419a = BitmapRegionDecoder.newInstance(inputStreamOpenInputStream, false);
                    try {
                        inputStreamOpenInputStream.close();
                    } catch (Exception unused) {
                    }
                } catch (Throwable th2) {
                    if (0 != 0) {
                        try {
                            inputStream.close();
                        } catch (Exception unused2) {
                        }
                    }
                    throw th2;
                }
            }
            return new Point(this.f2419a.getWidth(), this.f2419a.getHeight());
        }
        String authority = uri.getAuthority();
        Resources resources = context.getPackageName().equals(authority) ? context.getResources() : context.getPackageManager().getResourcesForApplication(authority);
        List<String> pathSegments = uri.getPathSegments();
        int size = pathSegments.size();
        if (size == 2 && pathSegments.get(0).equals("drawable")) {
            identifier = resources.getIdentifier(pathSegments.get(1), "drawable", authority);
        } else if (size == 1 && TextUtils.isDigitsOnly(pathSegments.get(0))) {
            try {
                identifier = Integer.parseInt(pathSegments.get(0));
            } catch (NumberFormatException unused3) {
                identifier = 0;
            }
        } else {
            identifier = 0;
        }
        inputStreamOpen = context.getResources().openRawResource(identifier);
        bitmapRegionDecoderNewInstance = BitmapRegionDecoder.newInstance(inputStreamOpen, false);
        this.f2419a = bitmapRegionDecoderNewInstance;
        return new Point(this.f2419a.getWidth(), this.f2419a.getHeight());
    }

    @Override // y0.d
    public final Bitmap d(int i10, Rect rect) {
        ReentrantReadWriteLock reentrantReadWriteLock = this.f2420b;
        reentrantReadWriteLock.readLock().lock();
        try {
            BitmapRegionDecoder bitmapRegionDecoder = this.f2419a;
            if (bitmapRegionDecoder == null || bitmapRegionDecoder.isRecycled()) {
                throw new IllegalStateException("Cannot decode region after decoder has been recycled");
            }
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inSampleSize = i10;
            options.inPreferredConfig = this.f2421c;
            Bitmap bitmapDecodeRegion = this.f2419a.decodeRegion(rect, options);
            if (bitmapDecodeRegion == null) {
                throw new RuntimeException("Skia image decoder returned null bitmap - image format may not be supported");
            }
            reentrantReadWriteLock.readLock().unlock();
            return bitmapDecodeRegion;
        } catch (Throwable th2) {
            reentrantReadWriteLock.readLock().unlock();
            throw th2;
        }
    }
}
