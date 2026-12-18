package alldocumentreader.office.viewer.filereader.view;

import alldocumentreader.office.viewer.filereader.utils.o;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import fd.b;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.f;

/* JADX INFO: loaded from: classes.dex */
public final class LoadingProgressView extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f1098a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f1099b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Paint f1100c;
    public final RectF d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f1101e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f1102f;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LoadingProgressView(Context context) {
        this(context, null, 6, 0);
        f.f(context, b.t("EW8AdAB4dA==", "QAbGGPSI"));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LoadingProgressView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4, 0);
        f.f(context, b.t("EW8AdAB4dA==", "LP6ZPI5R"));
    }

    public LoadingProgressView(Context context, AttributeSet attributeSet, int i10) {
        f.f(context, b.t("EW8AdAB4dA==", "CFeasyoB"));
        new LinkedHashMap();
        super(context, attributeSet, i10);
        int iE = o.e(context, 3);
        this.f1098a = iE;
        Paint paint = new Paint();
        this.f1100c = paint;
        this.d = new RectF();
        this.f1102f = 16L;
        paint.setColor(-1);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeWidth(iE);
        paint.setDither(true);
    }

    public /* synthetic */ LoadingProgressView(Context context, AttributeSet attributeSet, int i10, int i11) {
        this(context, (i10 & 2) != 0 ? null : attributeSet, 0);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float measuredWidth = getMeasuredWidth() / 2.0f;
        float measuredHeight = getMeasuredHeight() / 2.0f;
        float f10 = this.f1098a / 2.0f;
        RectF rectF = this.d;
        rectF.set(f10, f10, getMeasuredWidth() - f10, getMeasuredHeight() - f10);
        if (canvas != null) {
            canvas.save();
            canvas.rotate(this.f1099b, measuredWidth, measuredHeight);
            canvas.drawArc(rectF, 0.0f, 270.0f, false, this.f1100c);
            canvas.restore();
        }
        if (System.currentTimeMillis() - this.f1101e >= this.f1102f) {
            this.f1101e = System.currentTimeMillis();
            float f11 = this.f1099b + 6.0f;
            this.f1099b = f11;
            if (f11 > 360.0f) {
                this.f1099b = 0.0f;
            }
        }
        postInvalidateOnAnimation();
    }
}
