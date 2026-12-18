package j7;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import java.security.MessageDigest;
import java.util.concurrent.locks.Lock;

/* JADX INFO: loaded from: classes.dex */
public final class h extends e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final byte[] f12895b = "com.bumptech.glide.load.resource.bitmap.CenterCrop".getBytes(a7.b.f167a);

    @Override // a7.b
    public final void b(MessageDigest messageDigest) {
        messageDigest.update(f12895b);
    }

    @Override // j7.e
    public final Bitmap c(d7.c cVar, Bitmap bitmap, int i10, int i11) {
        float width;
        float height;
        Paint paint = r.f12917a;
        if (bitmap.getWidth() == i10 && bitmap.getHeight() == i11) {
            return bitmap;
        }
        Matrix matrix = new Matrix();
        float width2 = 0.0f;
        if (bitmap.getWidth() * i11 > bitmap.getHeight() * i10) {
            width = i11 / bitmap.getHeight();
            width2 = (i10 - (bitmap.getWidth() * width)) * 0.5f;
            height = 0.0f;
        } else {
            width = i10 / bitmap.getWidth();
            height = (i11 - (bitmap.getHeight() * width)) * 0.5f;
        }
        matrix.setScale(width, width);
        matrix.postTranslate((int) (width2 + 0.5f), (int) (height + 0.5f));
        Bitmap bitmapE = cVar.e(i10, i11, bitmap.getConfig() != null ? bitmap.getConfig() : Bitmap.Config.ARGB_8888);
        bitmapE.setHasAlpha(bitmap.hasAlpha());
        Lock lock = r.f12918b;
        lock.lock();
        try {
            Canvas canvas = new Canvas(bitmapE);
            canvas.drawBitmap(bitmap, matrix, r.f12917a);
            canvas.setBitmap(null);
            return bitmapE;
        } finally {
            lock.unlock();
        }
    }

    @Override // a7.b
    public final boolean equals(Object obj) {
        return obj instanceof h;
    }

    @Override // a7.b
    public final int hashCode() {
        return -599754482;
    }
}
