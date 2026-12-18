package c3;

import android.graphics.Canvas;
import android.graphics.Paint;
import androidx.appcompat.widget.wps.thirdpart.achartengine.chart.PointStyle;
import androidx.appcompat.widget.wps.thirdpart.achartengine.model.XYMultipleSeriesDataset;
import androidx.appcompat.widget.wps.thirdpart.achartengine.renderers.SimpleSeriesRenderer;
import androidx.appcompat.widget.wps.thirdpart.achartengine.renderers.XYMultipleSeriesRenderer;
import androidx.appcompat.widget.wps.thirdpart.achartengine.renderers.XYSeriesRenderer;

/* JADX INFO: loaded from: classes.dex */
public final class e extends f {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final float f4867k;

    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f4868a;

        static {
            int[] iArr = new int[PointStyle.values().length];
            f4868a = iArr;
            try {
                iArr[PointStyle.X.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f4868a[PointStyle.CIRCLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f4868a[PointStyle.TRIANGLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f4868a[PointStyle.SQUARE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f4868a[PointStyle.DIAMOND.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f4868a[PointStyle.POINT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public e(XYMultipleSeriesDataset xYMultipleSeriesDataset, XYMultipleSeriesRenderer xYMultipleSeriesRenderer) {
        super(xYMultipleSeriesDataset, xYMultipleSeriesRenderer);
        this.f4867k = 3.0f;
        this.f4867k = xYMultipleSeriesRenderer.getPointSize();
    }

    public final void A(float f10, float f11, Canvas canvas, Paint paint) {
        float zoomRate = this.f4869e.getZoomRate() * this.f4867k;
        float f12 = f10 - zoomRate;
        float f13 = f11 - zoomRate;
        float f14 = f10 + zoomRate;
        float f15 = f11 + zoomRate;
        canvas.drawLine(f12, f13, f14, f15, paint);
        canvas.drawLine(f14, f13, f12, f15, paint);
    }

    @Override // c3.a
    public final void e(Canvas canvas, SimpleSeriesRenderer simpleSeriesRenderer, float f10, float f11, int i10, Paint paint) {
        XYSeriesRenderer xYSeriesRenderer = (XYSeriesRenderer) simpleSeriesRenderer;
        paint.setStyle(xYSeriesRenderer.isFillPoints() ? Paint.Style.FILL : Paint.Style.STROKE);
        XYMultipleSeriesRenderer xYMultipleSeriesRenderer = this.f4869e;
        float zoomRate = ((xYMultipleSeriesRenderer.getZoomRate() * ((int) xYMultipleSeriesRenderer.getLegendTextSize())) / 2.0f) + f10;
        int i11 = a.f4868a[xYSeriesRenderer.getPointStyle().ordinal()];
        float f12 = this.f4867k;
        switch (i11) {
            case 1:
                A(zoomRate, f11, canvas, paint);
                break;
            case 2:
                canvas.drawCircle(zoomRate, f11, xYMultipleSeriesRenderer.getZoomRate() * f12, paint);
                break;
            case 3:
                z(canvas, paint, new float[6], zoomRate, f11);
                break;
            case 4:
                float zoomRate2 = xYMultipleSeriesRenderer.getZoomRate() * f12;
                canvas.drawRect(zoomRate - zoomRate2, f11 - zoomRate2, zoomRate + zoomRate2, f11 + zoomRate2, paint);
                break;
            case 5:
                y(canvas, paint, new float[8], zoomRate, f11);
                break;
            case 6:
                canvas.drawPoint(zoomRate, f11, paint);
                break;
        }
    }

    @Override // c3.a
    public final int i() {
        return (int) this.f4869e.getLegendTextSize();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // c3.f
    public final void n(Canvas canvas, Paint paint, float[] fArr, SimpleSeriesRenderer simpleSeriesRenderer, float f10, int i10) {
        XYSeriesRenderer xYSeriesRenderer = (XYSeriesRenderer) simpleSeriesRenderer;
        paint.setColor(xYSeriesRenderer.getColor());
        paint.setStyle(xYSeriesRenderer.isFillPoints() ? Paint.Style.FILL : Paint.Style.STROKE);
        int length = fArr.length;
        int i11 = a.f4868a[xYSeriesRenderer.getPointStyle().ordinal()];
        float f11 = this.f4867k;
        XYMultipleSeriesRenderer xYMultipleSeriesRenderer = this.f4869e;
        int i12 = 0;
        switch (i11) {
            case 1:
                while (i12 < length) {
                    A(fArr[i12], fArr[i12 + 1], canvas, paint);
                    i12 += 2;
                }
                break;
            case 2:
                while (i12 < length) {
                    canvas.drawCircle(fArr[i12], fArr[i12 + 1], xYMultipleSeriesRenderer.getZoomRate() * f11, paint);
                    i12 += 2;
                }
                break;
            case 3:
                float[] fArr2 = new float[6];
                for (int i13 = 0; i13 < length; i13 += 2) {
                    z(canvas, paint, fArr2, fArr[i13], fArr[i13 + 1]);
                }
                break;
            case 4:
                for (int i14 = 0; i14 < length; i14 += 2) {
                    float f12 = fArr[i14];
                    float f13 = fArr[i14 + 1];
                    float zoomRate = xYMultipleSeriesRenderer.getZoomRate() * f11;
                    canvas.drawRect(f12 - zoomRate, f13 - zoomRate, f12 + zoomRate, f13 + zoomRate, paint);
                }
                break;
            case 5:
                float[] fArr3 = new float[8];
                for (int i15 = 0; i15 < length; i15 += 2) {
                    y(canvas, paint, fArr3, fArr[i15], fArr[i15 + 1]);
                }
                break;
            case 6:
                canvas.drawPoints(fArr, paint);
                break;
        }
    }

    @Override // c3.f
    public final String r() {
        return "Scatter";
    }

    public final void y(Canvas canvas, Paint paint, float[] fArr, float f10, float f11) {
        float zoomRate = this.f4869e.getZoomRate() * this.f4867k;
        fArr[0] = f10;
        fArr[1] = f11 - zoomRate;
        fArr[2] = f10 - zoomRate;
        fArr[3] = f11;
        fArr[4] = f10;
        fArr[5] = f11 + zoomRate;
        fArr[6] = f10 + zoomRate;
        fArr[7] = f11;
        c3.a.f(canvas, fArr, paint, true);
    }

    public final void z(Canvas canvas, Paint paint, float[] fArr, float f10, float f11) {
        float zoomRate = this.f4869e.getZoomRate() * this.f4867k;
        fArr[0] = f10;
        fArr[1] = (f11 - zoomRate) - (zoomRate / 2.0f);
        fArr[2] = f10 - zoomRate;
        float f12 = f11 + zoomRate;
        fArr[3] = f12;
        fArr[4] = f10 + zoomRate;
        fArr[5] = f12;
        c3.a.f(canvas, fArr, paint, true);
    }
}
