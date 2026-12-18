package c3;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import androidx.appcompat.widget.wps.system.g;
import androidx.appcompat.widget.wps.thirdpart.achartengine.model.CategorySeries;
import androidx.appcompat.widget.wps.thirdpart.achartengine.renderers.DefaultRenderer;
import androidx.appcompat.widget.wps.thirdpart.achartengine.renderers.SimpleSeriesRenderer;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public abstract class d extends a {
    public final CategorySeries d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final DefaultRenderer f4866e;

    public d(CategorySeries categorySeries, DefaultRenderer defaultRenderer) {
        this.d = categorySeries;
        this.f4866e = defaultRenderer;
    }

    @Override // c3.a
    public void a(Canvas canvas, g gVar, int i10, int i11, int i12, int i13, Paint paint) {
        Canvas canvas2;
        CategorySeries categorySeries;
        float f10;
        float f11;
        Paint paint2;
        ArrayList arrayList;
        String str;
        int i14 = i10 + i12;
        int i15 = i11 + i13;
        Rect rect = new Rect(i10, i11, i14, i15);
        canvas.save();
        canvas.clipRect(rect);
        DefaultRenderer defaultRenderer = this.f4866e;
        paint.setAntiAlias(defaultRenderer.isAntialiasing());
        paint.setStyle(Paint.Style.FILL);
        paint.setTextSize(defaultRenderer.getLabelsTextSize());
        b1.c.b(paint);
        int legendHeight = defaultRenderer.getLegendHeight();
        if (defaultRenderer.isShowLegend() && legendHeight == 0) {
            legendHeight = i13 / 5;
        }
        CategorySeries categorySeries2 = this.d;
        int itemCount = categorySeries2.getItemCount();
        String[] strArr = new String[itemCount];
        double value = 0.0d;
        for (int i16 = 0; i16 < itemCount; i16++) {
            value = categorySeries2.getValue(i16) + value;
            strArr[i16] = categorySeries2.getCategory(i16);
        }
        if (defaultRenderer.isFitLegend()) {
            legendHeight = d(canvas, this.f4866e, strArr, i10, i11, i12, paint);
        }
        int i17 = i15 - legendHeight;
        DefaultRenderer defaultRenderer2 = defaultRenderer;
        int i18 = i14;
        Paint paint3 = paint;
        Canvas canvas3 = canvas;
        a.b(this.f4866e, canvas, i10, i11, i12, i13, paint, false, 0);
        int iMin = (int) (((double) Math.min(Math.abs(i18 - i10), Math.abs(i17 - i11))) * 0.35d * ((double) defaultRenderer2.getScale()));
        int i19 = (i10 + i18) / 2;
        int i20 = (i17 + i11) / 2;
        float f12 = iMin;
        float f13 = f12 * 0.9f;
        float f14 = f12 * 1.1f;
        RectF rectF = new RectF(i19 - iMin, i20 - iMin, i19 + iMin, iMin + i20);
        ArrayList arrayList2 = new ArrayList();
        int i21 = itemCount;
        int i22 = 0;
        float f15 = 0.0f;
        while (i22 < i21) {
            paint3.setColor(defaultRenderer2.getSeriesRendererAt(i22).getColor());
            CategorySeries categorySeries3 = categorySeries2;
            float value2 = (float) ((((double) ((float) categorySeries3.getValue(i22))) / value) * 360.0d);
            int i23 = i21;
            RectF rectF2 = rectF;
            RectF rectF3 = rectF;
            int i24 = i22;
            ArrayList arrayList3 = arrayList2;
            Paint paint4 = paint3;
            canvas.drawArc(rectF2, f15, value2, true, paint);
            String category = categorySeries3.getCategory(i24);
            if (defaultRenderer2.isShowLabels()) {
                paint4.setColor(defaultRenderer2.getLabelsColor());
                double radians = Math.toRadians(90.0f - ((value2 / 2.0f) + f15));
                double dSin = Math.sin(radians);
                double dCos = Math.cos(radians);
                float f16 = i19;
                double d = f13;
                int iRound = Math.round(((float) (d * dSin)) + f16);
                float f17 = i20;
                int iRound2 = Math.round(((float) (d * dCos)) + f17);
                double d10 = f14;
                int iRound3 = Math.round(f16 + ((float) (dSin * d10)));
                int iRound4 = Math.round(f17 + ((float) (d10 * dCos)));
                float labelsTextSize = defaultRenderer2.getLabelsTextSize();
                float f18 = labelsTextSize / 2.0f;
                float fMax = Math.max(f18, 10.0f);
                paint.setTextAlign(Paint.Align.LEFT);
                if (iRound > iRound3) {
                    fMax = -fMax;
                    paint.setTextAlign(Paint.Align.RIGHT);
                }
                float f19 = iRound3;
                float f20 = fMax + f19;
                float f21 = iRound4;
                float f22 = i18 - f20;
                if (iRound > iRound3) {
                    f22 = f20 - i10;
                }
                int length = category.length();
                int i25 = 0;
                String str2 = category;
                while (true) {
                    str = str2;
                    if (
                    /*  JADX ERROR: Method code generation error
                        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r10v5 ??
                        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
                        */
                    /*
                        Method dump skipped, instruction units count: 697
                        To view this dump change 'Code comments level' option to 'DEBUG'
                    */
                    throw new UnsupportedOperationException("Method not decompiled: c3.d.a(android.graphics.Canvas, androidx.appcompat.widget.wps.system.g, int, int, int, int, android.graphics.Paint):void");
                }

                @Override // c3.a
                public final void e(Canvas canvas, SimpleSeriesRenderer simpleSeriesRenderer, float f10, float f11, int i10, Paint paint) {
                    float zoomRate = this.f4866e.getZoomRate() * i();
                    float f12 = zoomRate / 2.0f;
                    float f13 = f10 + f12;
                    float f14 = f11 - f12;
                    float f15 = zoomRate + f13;
                    float f16 = f12 + f11;
                    canvas.drawRect(f13, f14, f15, f16, paint);
                    paint.setStyle(Paint.Style.STROKE);
                    paint.setColor(-16777216);
                    canvas.drawRect(Math.round(f13), f14, f15, f16, paint);
                    paint.setStyle(Paint.Style.FILL);
                }

                @Override // c3.a
                public final int i() {
                    return (int) this.f4866e.getLegendTextSize();
                }

                @Override // c3.a
                public final void l(float f10) {
                    this.f4866e.setZoomRate(f10);
                }
            }
