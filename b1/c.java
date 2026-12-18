package b1;

import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Paint;
import android.graphics.Typeface;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static ColorMatrixColorFilter f4682b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final c f4683c = new c();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Paint f4684a;

    public c() {
        this.f4684a = null;
        Paint paint = new Paint();
        this.f4684a = paint;
        paint.setTextSize(16.0f);
        paint.setTypeface(Typeface.SERIF);
        paint.setFlags(1);
        paint.setStrokeCap(Paint.Cap.ROUND);
    }

    public static void b(Paint paint) {
        ColorMatrixColorFilter colorMatrixColorFilter;
        if (z0.c.f19624f) {
            if (f4682b == null) {
                f4682b = new ColorMatrixColorFilter(new ColorMatrix(new float[]{-1.0f, 0.0f, 0.0f, 0.0f, 255.0f, 0.0f, -1.0f, 0.0f, 0.0f, 255.0f, 0.0f, 0.0f, -1.0f, 0.0f, 255.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f}));
            }
            colorMatrixColorFilter = f4682b;
        } else {
            colorMatrixColorFilter = null;
        }
        paint.setColorFilter(colorMatrixColorFilter);
    }

    public final Paint a() {
        Paint paint = this.f4684a;
        paint.reset();
        paint.setAntiAlias(true);
        b(paint);
        return paint;
    }
}
