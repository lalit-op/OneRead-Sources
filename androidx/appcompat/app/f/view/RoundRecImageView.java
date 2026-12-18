package androidx.appcompat.app.f.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import fd.b;

/* JADX INFO: loaded from: classes.dex */
public class RoundRecImageView extends AppCompatImageView {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f1692c;
    public final int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Paint f1693e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Paint f1694f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f1695g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f1696h;

    public RoundRecImageView(Context context) {
        this(context, null);
    }

    public RoundRecImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public RoundRecImageView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        setScaleType(ImageView.ScaleType.FIT_XY);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, b.f11339m, i10, 0);
        this.f1695g = typedArrayObtainStyledAttributes.getDimensionPixelSize(3, 0);
        this.f1696h = typedArrayObtainStyledAttributes.getBoolean(2, false);
        this.f1692c = typedArrayObtainStyledAttributes.getColor(0, -1);
        this.d = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, 0);
        typedArrayObtainStyledAttributes.recycle();
        Paint paint = new Paint();
        this.f1693e = paint;
        paint.setAntiAlias(true);
        Paint paint2 = new Paint();
        this.f1694f = paint2;
        paint2.setAntiAlias(true);
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDraw(Canvas canvas) {
        Bitmap bitmap;
        int i10;
        int width = (canvas.getWidth() - getPaddingLeft()) - getPaddingRight();
        int height = (canvas.getHeight() - getPaddingTop()) - getPaddingBottom();
        Drawable drawable = getDrawable();
        int i11 = 0;
        if (drawable == null) {
            bitmap = null;
        } else if (drawable instanceof BitmapDrawable) {
            bitmap = ((BitmapDrawable) drawable).getBitmap();
        } else {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(drawable.getIntrinsicHeight(), drawable.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
            Canvas canvas2 = new Canvas(bitmapCreateBitmap);
            drawable.setBounds(0, 0, canvas2.getWidth(), canvas2.getHeight());
            drawable.draw(canvas2);
            bitmap = bitmapCreateBitmap;
        }
        if (bitmap == null) {
            return;
        }
        int width2 = bitmap.getWidth();
        int height2 = bitmap.getHeight();
        int iMin = Math.min(width2, height2);
        if (width2 > height2) {
            i11 = (width2 - height2) / 2;
            i10 = 0;
        } else {
            i10 = (height2 - width2) / 2;
        }
        Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(bitmap, i11, i10, iMin, iMin);
        int width3 = bitmapCreateBitmap2.getWidth();
        int height3 = bitmapCreateBitmap2.getHeight();
        int i12 = this.d;
        int i13 = i12 * 2;
        Matrix matrix = new Matrix();
        matrix.postScale((width - i13) / width3, (height - i13) / height3);
        Bitmap bitmapCreateBitmap3 = Bitmap.createBitmap(bitmapCreateBitmap2, 0, 0, width3, height3, matrix, true);
        int width4 = bitmapCreateBitmap3.getWidth();
        int height4 = bitmapCreateBitmap3.getHeight();
        Paint paint = this.f1694f;
        paint.setColor(this.f1692c);
        paint.setStrokeWidth(i12);
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        boolean z10 = this.f1696h;
        Paint paint2 = this.f1693e;
        if (z10) {
            canvas.drawCircle(width / 2, height / 2, (Math.min(width, height) / 2) - (i12 / 2), paint);
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            paint2.setShader(new BitmapShader(bitmapCreateBitmap3, tileMode, tileMode));
            canvas.translate(i12, i12);
            canvas.drawCircle(width4 / 2, height4 / 2, Math.min(width4, height4) / 2, paint2);
            return;
        }
        RectF rectF = new RectF(i12 / 2, i12 / 2, width - (i12 / 2), height - (i12 / 2));
        float f10 = this.f1695g;
        canvas.drawRoundRect(rectF, f10, f10, paint);
        Shader.TileMode tileMode2 = Shader.TileMode.CLAMP;
        paint2.setShader(new BitmapShader(bitmapCreateBitmap3, tileMode2, tileMode2));
        RectF rectF2 = new RectF(0.0f, 0.0f, width4, height4);
        canvas.translate(i12, i12);
        canvas.drawRoundRect(rectF2, f10, f10, paint2);
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onMeasure(int i10, int i11) {
        setMeasuredDimension(View.MeasureSpec.getSize(i10), View.MeasureSpec.getSize(i11));
    }
}
