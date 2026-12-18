package p;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Shader;
import c7.l;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes.dex */
public final class a implements a7.h<Bitmap> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d7.c f15116b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f15117c;
    public float d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f15118e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f15119f;

    public a(Context context, float f10, float f11, float f12, float f13) {
        this.f15116b = com.bumptech.glide.b.b(context).f5342a;
        this.f15117c = f10;
        this.d = f11;
        this.f15118e = f12;
        this.f15119f = f13;
    }

    @Override // a7.h
    public final l a(com.bumptech.glide.g gVar, l lVar, int i10, int i11) {
        int height;
        int width;
        Bitmap bitmap = (Bitmap) lVar.get();
        if (i10 > i11) {
            float f10 = i11;
            float f11 = i10;
            height = bitmap.getWidth();
            width = (int) (bitmap.getWidth() * (f10 / f11));
            if (width > bitmap.getHeight()) {
                width = bitmap.getHeight();
                height = (int) (bitmap.getHeight() * (f11 / f10));
            }
        } else if (i10 < i11) {
            float f12 = i10;
            float f13 = i11;
            int height2 = bitmap.getHeight();
            int height3 = (int) (bitmap.getHeight() * (f12 / f13));
            if (height3 > bitmap.getWidth()) {
                height = bitmap.getWidth();
                width = (int) (bitmap.getWidth() * (f13 / f12));
            } else {
                height = height3;
                width = height2;
            }
        } else {
            height = bitmap.getHeight();
            width = height;
        }
        float f14 = width / i11;
        this.f15117c *= f14;
        this.d *= f14;
        this.f15118e *= f14;
        this.f15119f *= f14;
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        d7.c cVar = this.f15116b;
        Bitmap bitmapE = cVar.e(height, width, config);
        if (bitmapE == null) {
            bitmapE = Bitmap.createBitmap(height, width, Bitmap.Config.ARGB_8888);
        }
        Canvas canvas = new Canvas(bitmapE);
        Paint paint = new Paint();
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
        int width2 = (bitmap.getWidth() - height) / 2;
        int height4 = (bitmap.getHeight() - width) / 2;
        if (width2 != 0 || height4 != 0) {
            Matrix matrix = new Matrix();
            matrix.setTranslate(-width2, -height4);
            bitmapShader.setLocalMatrix(matrix);
        }
        paint.setShader(bitmapShader);
        paint.setAntiAlias(true);
        RectF rectF = new RectF(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight());
        float f15 = this.f15117c;
        float f16 = this.f15118e;
        float f17 = this.f15119f;
        float f18 = this.d;
        float[] fArr = {f15, f15, f16, f16, f17, f17, f18, f18};
        Path path = new Path();
        path.addRoundRect(rectF, fArr, Path.Direction.CW);
        canvas.drawPath(path, paint);
        return j7.d.a(bitmapE, cVar);
    }

    @Override // a7.b
    public final void b(MessageDigest messageDigest) {
    }
}
