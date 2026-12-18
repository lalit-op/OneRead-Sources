package c3;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import androidx.appcompat.widget.wps.java.awt.Rectangle;
import androidx.appcompat.widget.wps.system.g;
import androidx.appcompat.widget.wps.thirdpart.achartengine.model.CategorySeries;
import androidx.appcompat.widget.wps.thirdpart.achartengine.renderers.DefaultRenderer;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class c extends d {
    public c(CategorySeries categorySeries, DefaultRenderer defaultRenderer) {
        super(categorySeries, defaultRenderer);
    }

    /* JADX WARN: Code duplicated, block: B:41:0x0241  */
    /* JADX WARN: Code duplicated, block: B:43:0x0250  */
    /* JADX WARN: Code duplicated, block: B:44:0x0254  */
    @Override // c3.d, c3.a
    public final void a(Canvas canvas, g gVar, int i10, int i11, int i12, int i13, Paint paint) {
        Rectangle rectangle;
        int i14;
        Rectangle rectangle2;
        int zoomRate;
        int i15;
        int i16;
        int i17;
        int i18;
        byte b10;
        canvas.save();
        int i19 = i10 + i12;
        int i20 = i11 + i13;
        canvas.clipRect(i10, i11, i19, i20);
        DefaultRenderer defaultRenderer = this.f4866e;
        paint.setAntiAlias(defaultRenderer.isAntialiasing());
        paint.setStyle(Paint.Style.FILL);
        paint.setTextSize(defaultRenderer.getLabelsTextSize());
        b1.c.b(paint);
        a.c(defaultRenderer, canvas, gVar, new Rect(i10, i11, i19, i20), paint);
        int legendHeight = defaultRenderer.getLegendHeight();
        if (defaultRenderer.isShowLegend() && legendHeight == 0) {
            legendHeight = i13 / 5;
        }
        int i21 = legendHeight;
        CategorySeries categorySeries = this.d;
        int itemCount = categorySeries.getItemCount();
        String[] strArr = new String[itemCount];
        double value = 0.0d;
        for (int i22 = 0; i22 < itemCount; i22++) {
            value = categorySeries.getValue(i22) + value;
            strArr[i22] = categorySeries.getCategory(i22);
        }
        Rectangle rectangleK = a.k(defaultRenderer, i12, i13, paint);
        CategorySeries categorySeries2 = categorySeries;
        Rectangle rectangleH = h(this.f4866e, strArr, i12, rectangleK != null ? i13 - rectangleK.height : i13, paint);
        double[] margins = defaultRenderer.getMargins();
        double d = i12;
        int i23 = i10 + ((int) (margins[1] * d));
        double d10 = i13;
        int i24 = ((int) (margins[0] * d10)) + i11;
        if (rectangleK != null) {
            i24 += rectangleK.height;
        }
        int i25 = i24;
        int i26 = i19 - ((int) (margins[3] * d));
        if (rectangleH == null || !((b10 = this.f4863b) == 0 || b10 == 2)) {
            rectangle = rectangleH;
        } else {
            rectangle = rectangleH;
            i26 -= rectangle.width;
        }
        int i27 = i26;
        double d11 = margins[2];
        paint.setTextSize(defaultRenderer.getLegendTextSize() * defaultRenderer.getZoomRate());
        paint.setTextAlign(Paint.Align.CENTER);
        paint.setFakeBoldText(true);
        if (defaultRenderer.isShowChartTitle()) {
            paint.setTextSize(defaultRenderer.getZoomRate() * defaultRenderer.getChartTitleTextSize());
            Rectangle rectangle3 = new Rectangle((int) (i12 * 0.8f), i13 / 2);
            i14 = i23;
            rectangle2 = rectangle;
            a.g(canvas, defaultRenderer.getChartTitle(), (i12 / 2) + i10, (defaultRenderer.getZoomRate() * defaultRenderer.getChartTitleTextSize() * 2.0f) + i11, rectangle3.width, rectangle3.height, paint, 0.0f);
        } else {
            i14 = i23;
            rectangle2 = rectangle;
        }
        paint.setFakeBoldText(false);
        int i28 = i20 - i21;
        int i29 = i14;
        int iMin = (int) (((double) Math.min(Math.abs(i27 - i29), Math.abs(i28 - i25))) * 0.35d * ((double) defaultRenderer.getScale()));
        int i30 = ((int) ((((margins[1] * d) + ((double) i29)) + ((double) i27)) - (margins[3] * d))) / 2;
        int i31 = ((int) ((margins[0] * d10) + ((((double) i28) - (margins[2] * d10)) + ((double) i25)))) / 2;
        RectF rectF = new RectF(i30 - iMin, i31 - iMin, i30 + iMin, i31 + iMin);
        ArrayList arrayList = new ArrayList();
        float f10 = 0.0f;
        int i32 = 0;
        while (i32 < itemCount) {
            DefaultRenderer defaultRenderer2 = defaultRenderer;
            paint.setColor(defaultRenderer2.getSeriesRendererAt(i32).getColor());
            CategorySeries categorySeries3 = categorySeries2;
            float value2 = (float) ((((double) ((float) categorySeries3.getValue(i32))) / value) * 360.0d);
            canvas.drawArc(rectF, f10 - 90.0f, value2, true, paint);
            f10 += value2;
            i32++;
            rectF = rectF;
            defaultRenderer = defaultRenderer2;
            categorySeries2 = categorySeries3;
        }
        DefaultRenderer defaultRenderer3 = defaultRenderer;
        arrayList.clear();
        if (defaultRenderer3.isShowLegend()) {
            Rectangle rectangle4 = rectangle2;
            int i33 = rectangle4.width;
            int iMin2 = Math.min(i13, rectangle4.height);
            byte b11 = this.f4863b;
            if (b11 == 0) {
                zoomRate = (i19 - i33) - ((int) (defaultRenderer3.getZoomRate() * defaultRenderer3.getLegendTextSize()));
                if (rectangleK != null) {
                    i15 = rectangleK.height + i13;
                } else {
                    i15 = i13 - iMin2;
                }
                i16 = (i15 / 2) + i11;
                i17 = i16;
                i18 = zoomRate;
            } else {
                if (b11 != 1) {
                    if (b11 == 2) {
                        zoomRate = (i19 - i33) - ((int) (defaultRenderer3.getZoomRate() * defaultRenderer3.getLegendTextSize()));
                        if (rectangleK != null) {
                            i15 = rectangleK.height + i13;
                        } else {
                            i15 = i13 - iMin2;
                        }
                        i16 = (i15 / 2) + i11;
                        i17 = i16;
                        i18 = zoomRate;
                    } else if (b11 != 3) {
                        i18 = i10;
                        i17 = i11;
                    }
                }
                zoomRate = ((i12 - i33) / 2) + i10;
                i16 = i20 - iMin2;
                i17 = i16;
                i18 = zoomRate;
            }
            d(canvas, this.f4866e, strArr, i18, i17, i33, paint);
        }
        canvas.restore();
    }
}
