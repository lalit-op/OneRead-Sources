package androidx.appcompat.widget.wps.thirdpart.achartengine.chart;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.drawable.GradientDrawable;
import androidx.appcompat.widget.wps.thirdpart.achartengine.model.XYMultipleSeriesDataset;
import androidx.appcompat.widget.wps.thirdpart.achartengine.model.XYSeries;
import androidx.appcompat.widget.wps.thirdpart.achartengine.renderers.SimpleSeriesRenderer;
import androidx.appcompat.widget.wps.thirdpart.achartengine.renderers.XYMultipleSeriesRenderer;
import c3.f;

/* JADX INFO: loaded from: classes.dex */
public final class ColumnBarChart extends f {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Type f2872k;

    public enum Type {
        DEFAULT,
        STACKED
    }

    public ColumnBarChart(XYMultipleSeriesDataset xYMultipleSeriesDataset, XYMultipleSeriesRenderer xYMultipleSeriesRenderer, Type type) {
        super(xYMultipleSeriesDataset, xYMultipleSeriesRenderer);
        this.f2872k = Type.DEFAULT;
        this.f2872k = type;
    }

    public static int y(int i10, float f10, int i11) {
        float f11 = 1.0f - f10;
        return Color.argb(Math.round((Color.alpha(i11) * f11) + (Color.alpha(i10) * f10)), Math.round((Color.red(i11) * f11) + (Color.red(i10) * f10)), Math.round((Color.green(i11) * f11) + (Color.green(i10) * f10)), Math.round((f11 * Color.blue(i11)) + (f10 * Color.blue(i10))));
    }

    @Override // c3.a
    public final void e(Canvas canvas, SimpleSeriesRenderer simpleSeriesRenderer, float f10, float f11, int i10, Paint paint) {
        XYMultipleSeriesRenderer xYMultipleSeriesRenderer = this.f4869e;
        float zoomRate = xYMultipleSeriesRenderer.getZoomRate() * xYMultipleSeriesRenderer.getLegendTextSize();
        float f12 = zoomRate / 2.0f;
        float f13 = f10 + f12;
        float f14 = f11 - f12;
        float f15 = zoomRate + f13;
        float f16 = f11 + f12;
        canvas.drawRect(f13, f14, f15, f16, paint);
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(-16777216);
        canvas.drawRect(f13, f14, f15, f16, paint);
        paint.setStyle(Paint.Style.FILL);
    }

    @Override // c3.a
    public final int i() {
        return (int) this.f4869e.getLegendTextSize();
    }

    @Override // c3.f
    public final void m(Canvas canvas, XYSeries xYSeries, Paint paint, float[] fArr, int i10) {
        int seriesCount = this.d.getSeriesCount();
        float fZ = z(fArr, fArr.length, seriesCount);
        for (int i11 = 0; i11 < fArr.length; i11 += 2) {
            float f10 = fArr[i11];
            p(canvas, f.s(xYSeries.getY(i11 / 2)), this.f2872k == Type.DEFAULT ? (((i10 * 2) * fZ) - ((seriesCount - 1.5f) * fZ)) + f10 : f10, fArr[i11 + 1] - 3.5f, paint, 0.0f);
        }
    }

    @Override // c3.f
    public final void n(Canvas canvas, Paint paint, float[] fArr, SimpleSeriesRenderer simpleSeriesRenderer, float f10, int i10) {
        float f11;
        float f12;
        XYMultipleSeriesDataset xYMultipleSeriesDataset;
        int i11;
        int i12;
        float f13;
        int i13;
        int iY;
        int iY2;
        ColumnBarChart columnBarChart = this;
        float[] fArr2 = fArr;
        XYMultipleSeriesDataset xYMultipleSeriesDataset2 = columnBarChart.d;
        int seriesCount = xYMultipleSeriesDataset2.getSeriesCount();
        int length = fArr2.length;
        paint.setColor(simpleSeriesRenderer.getColor());
        paint.setStyle(Paint.Style.FILL);
        float fZ = columnBarChart.z(fArr2, length, seriesCount);
        char c4 = 0;
        int i14 = 0;
        while (i14 < length) {
            float f14 = fArr2[i14];
            float f15 = fArr2[i14 + 1];
            int scaleNumber = xYMultipleSeriesDataset2.getSeriesAt(i10).getScaleNumber();
            if (columnBarChart.f2872k == Type.STACKED) {
                f11 = f14 - fZ;
                f12 = f14 + fZ;
            } else {
                f11 = (i10 * 2 * fZ) + (f14 - (seriesCount * fZ));
                f12 = (2.0f * fZ) + f11;
            }
            float f16 = f12;
            float f17 = f11;
            SimpleSeriesRenderer seriesRendererAt = columnBarChart.f4869e.getSeriesRendererAt(i10);
            if (seriesRendererAt.isGradientEnabled()) {
                double[] dArr = new double[2];
                dArr[c4] = 0.0d;
                dArr[1] = seriesRendererAt.getGradientStopValue();
                xYMultipleSeriesDataset = xYMultipleSeriesDataset2;
                float f18 = (float) columnBarChart.w(dArr, scaleNumber)[1];
                double[] dArr2 = new double[2];
                dArr2[c4] = 0.0d;
                dArr2[1] = seriesRendererAt.getGradientStartValue();
                float f19 = (float) columnBarChart.w(dArr2, scaleNumber)[1];
                float fMax = Math.max(f18, f15);
                float fMin = Math.min(f19, f10);
                int gradientStopColor = seriesRendererAt.getGradientStopColor();
                int gradientStartColor = seriesRendererAt.getGradientStartColor();
                if (f15 < f18) {
                    paint.setColor(gradientStartColor);
                    i11 = gradientStartColor;
                    i12 = gradientStopColor;
                    f13 = f19;
                    i13 = 2;
                    canvas.drawRect(Math.round(f17), Math.round(f15), Math.round(f16), Math.round(fMax), paint);
                    iY = i11;
                } else {
                    i11 = gradientStartColor;
                    i12 = gradientStopColor;
                    f13 = f19;
                    i13 = 2;
                    iY = y(i11, (f13 - fMax) / (f13 - f18), i12);
                }
                if (f10 > f13) {
                    paint.setColor(i12);
                    canvas.drawRect(Math.round(f17), Math.round(fMin), Math.round(f16), Math.round(f10), paint);
                    iY2 = i12;
                } else {
                    iY2 = y(i12, (fMin - f18) / (f13 - f18), i11);
                }
                GradientDrawable.Orientation orientation = GradientDrawable.Orientation.BOTTOM_TOP;
                int[] iArr = new int[i13];
                iArr[0] = iY2;
                iArr[1] = iY;
                GradientDrawable gradientDrawable = new GradientDrawable(orientation, iArr);
                gradientDrawable.setBounds(Math.round(f17), Math.round(fMax), Math.round(f16), Math.round(fMin));
                gradientDrawable.draw(canvas);
            } else {
                i14 = i14;
                xYMultipleSeriesDataset = xYMultipleSeriesDataset2;
                if (Math.abs(f10 - f15) >= 1.0E-7f) {
                    canvas.drawRect(Math.round(f17), Math.round(f15), Math.round(f16), Math.round(f10), paint);
                    int color = paint.getColor();
                    paint.setColor(-16777216);
                    paint.setStyle(Paint.Style.STROKE);
                    canvas.drawRect(Math.round(f17), Math.round(f15), Math.round(f16), Math.round(f10), paint);
                    paint.setStyle(Paint.Style.FILL);
                    paint.setColor(color);
                }
            }
            i14 += 2;
            columnBarChart = this;
            fArr2 = fArr;
            xYMultipleSeriesDataset2 = xYMultipleSeriesDataset;
            c4 = 0;
        }
        paint.setColor(simpleSeriesRenderer.getColor());
    }

    @Override // c3.f
    public final String r() {
        return "Column Bar";
    }

    public final float z(float[] fArr, int i10, int i11) {
        float fWidth = (fArr[i10 - 2] - fArr[0]) / (i10 > 2 ? i10 - 2 : i10);
        if (fWidth == 0.0f) {
            fWidth = this.f4873i.width() / 2;
        }
        if (this.f2872k != Type.STACKED) {
            fWidth /= i11 + 1;
        }
        return (float) (((double) fWidth) / ((this.f4869e.getBarSpacing() + 1.0d) * ((double) 1.0f)));
    }
}
