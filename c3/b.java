package c3;

import android.graphics.Canvas;
import android.graphics.Paint;
import androidx.appcompat.widget.wps.thirdpart.achartengine.chart.PointStyle;
import androidx.appcompat.widget.wps.thirdpart.achartengine.model.XYMultipleSeriesDataset;
import androidx.appcompat.widget.wps.thirdpart.achartengine.renderers.SimpleSeriesRenderer;
import androidx.appcompat.widget.wps.thirdpart.achartengine.renderers.XYMultipleSeriesRenderer;
import androidx.appcompat.widget.wps.thirdpart.achartengine.renderers.XYSeriesRenderer;

/* JADX INFO: loaded from: classes.dex */
public final class b extends f {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final e f4865k;

    public b(XYMultipleSeriesDataset xYMultipleSeriesDataset, XYMultipleSeriesRenderer xYMultipleSeriesRenderer) {
        super(xYMultipleSeriesDataset, xYMultipleSeriesRenderer);
        this.f4865k = new e(xYMultipleSeriesDataset, xYMultipleSeriesRenderer);
    }

    @Override // c3.a
    public final void e(Canvas canvas, SimpleSeriesRenderer simpleSeriesRenderer, float f10, float f11, int i10, Paint paint) {
        if (v(simpleSeriesRenderer)) {
            this.f4865k.getClass();
            this.f4865k.e(canvas, simpleSeriesRenderer, f10, f11, i10, paint);
        }
    }

    @Override // c3.a
    public final int i() {
        return (int) this.f4869e.getLegendTextSize();
    }

    @Override // c3.f
    public final void n(Canvas canvas, Paint paint, float[] fArr, SimpleSeriesRenderer simpleSeriesRenderer, float f10, int i10) {
        int length = fArr.length;
        XYSeriesRenderer xYSeriesRenderer = (XYSeriesRenderer) simpleSeriesRenderer;
        float strokeWidth = paint.getStrokeWidth();
        paint.setStrokeWidth(Math.max(this.f4869e.getZoomRate() * xYSeriesRenderer.getLineWidth(), 1.0f));
        if (xYSeriesRenderer.isFillBelowLine()) {
            paint.setColor(xYSeriesRenderer.getFillBelowLineColor());
            float[] fArr2 = new float[fArr.length + 4];
            System.arraycopy(fArr, 0, fArr2, 0, length);
            fArr2[0] = fArr[0] + 1.0f;
            fArr2[length] = fArr2[length - 2];
            int i11 = length + 1;
            fArr2[i11] = f10;
            fArr2[length + 2] = fArr2[0];
            fArr2[length + 3] = fArr2[i11];
            paint.setStyle(Paint.Style.FILL);
            a.f(canvas, fArr2, paint, true);
        }
        paint.setColor(simpleSeriesRenderer.getColor());
        paint.setStyle(Paint.Style.STROKE);
        a.f(canvas, fArr, paint, false);
        paint.setStyle(Paint.Style.FILL);
        paint.setStrokeWidth(strokeWidth);
    }

    @Override // c3.f
    public final String r() {
        return "Line";
    }

    @Override // c3.f
    public final e t() {
        return this.f4865k;
    }

    @Override // c3.f
    public final boolean v(SimpleSeriesRenderer simpleSeriesRenderer) {
        return ((XYSeriesRenderer) simpleSeriesRenderer).getPointStyle() != PointStyle.POINT;
    }
}
