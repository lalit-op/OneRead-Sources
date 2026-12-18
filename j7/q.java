package j7;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.Build;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import java.util.concurrent.locks.Lock;

/* JADX INFO: loaded from: classes.dex */
public final class q extends e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final byte[] f12915c = "com.bumptech.glide.load.resource.bitmap.RoundedCorners".getBytes(a7.b.f167a);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f12916b;

    public q(int i10) {
        a.m.p("roundingRadius must be greater than 0.", i10 > 0);
        this.f12916b = i10;
    }

    @Override // a7.b
    public final void b(MessageDigest messageDigest) {
        messageDigest.update(f12915c);
        messageDigest.update(ByteBuffer.allocate(4).putInt(this.f12916b).array());
    }

    @Override // j7.e
    public final Bitmap c(d7.c cVar, Bitmap bitmap, int i10, int i11) {
        Bitmap bitmapE;
        Paint paint = r.f12917a;
        int i12 = this.f12916b;
        a.m.p("roundingRadius must be greater than 0.", i12 > 0);
        int i13 = Build.VERSION.SDK_INT;
        Bitmap.Config config = (i13 < 26 || !Bitmap.Config.RGBA_F16.equals(bitmap.getConfig())) ? Bitmap.Config.ARGB_8888 : Bitmap.Config.RGBA_F16;
        Bitmap.Config config2 = (i13 < 26 || !Bitmap.Config.RGBA_F16.equals(bitmap.getConfig())) ? Bitmap.Config.ARGB_8888 : Bitmap.Config.RGBA_F16;
        if (config2.equals(bitmap.getConfig())) {
            bitmapE = bitmap;
        } else {
            bitmapE = cVar.e(bitmap.getWidth(), bitmap.getHeight(), config2);
            new Canvas(bitmapE).drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
        }
        Bitmap bitmapE2 = cVar.e(bitmapE.getWidth(), bitmapE.getHeight(), config);
        bitmapE2.setHasAlpha(true);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        BitmapShader bitmapShader = new BitmapShader(bitmapE, tileMode, tileMode);
        Paint paint2 = new Paint();
        paint2.setAntiAlias(true);
        paint2.setShader(bitmapShader);
        RectF rectF = new RectF(0.0f, 0.0f, bitmapE2.getWidth(), bitmapE2.getHeight());
        Lock lock = r.f12918b;
        lock.lock();
        try {
            Canvas canvas = new Canvas(bitmapE2);
            canvas.drawColor(0, PorterDuff.Mode.CLEAR);
            float f10 = i12;
            canvas.drawRoundRect(rectF, f10, f10, paint2);
            canvas.setBitmap(null);
            lock.unlock();
            if (!bitmapE.equals(bitmap)) {
                cVar.d(bitmapE);
            }
            return bitmapE2;
        } catch (Throwable th2) {
            lock.unlock();
            throw th2;
        }
    }

    @Override // a7.b
    public final boolean equals(Object obj) {
        return (obj instanceof q) && this.f12916b == ((q) obj).f12916b;
    }

    @Override // a7.b
    public final int hashCode() {
        char[] cArr = w7.j.f17576a;
        return ((this.f12916b + 527) * 31) - 569625254;
    }
}
