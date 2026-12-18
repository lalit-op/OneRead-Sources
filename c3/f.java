package c3;

import a.i;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathEffect;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.Typeface;
import androidx.appcompat.widget.wps.java.awt.Rectangle;
import androidx.appcompat.widget.wps.system.g;
import androidx.appcompat.widget.wps.thirdpart.achartengine.model.XYMultipleSeriesDataset;
import androidx.appcompat.widget.wps.thirdpart.achartengine.model.XYSeries;
import androidx.appcompat.widget.wps.thirdpart.achartengine.renderers.BasicStroke;
import androidx.appcompat.widget.wps.thirdpart.achartengine.renderers.SimpleSeriesRenderer;
import androidx.appcompat.widget.wps.thirdpart.achartengine.renderers.XYMultipleSeriesRenderer;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class f extends a {
    public final XYMultipleSeriesDataset d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final XYMultipleSeriesRenderer f4869e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f4870f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f4871g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public PointF f4872h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Rect f4873i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final HashMap f4874j = new HashMap();

    public f() {
    }

    public f(XYMultipleSeriesDataset xYMultipleSeriesDataset, XYMultipleSeriesRenderer xYMultipleSeriesRenderer) {
        this.d = xYMultipleSeriesDataset;
        this.f4869e = xYMultipleSeriesRenderer;
    }

    public static String s(double d) {
        double dRound = Math.round(d);
        StringBuilder sb2 = new StringBuilder();
        if (d == dRound) {
            sb2.append(Math.round(d));
        } else {
            sb2.append(d);
        }
        sb2.append("");
        return sb2.toString();
    }

    public static ArrayList u(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList(arrayList);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Double d = (Double) it.next();
            if (d.isNaN()) {
                arrayList2.remove(d);
            }
        }
        return arrayList2;
    }

    /* JADX WARN: Code duplicated, block: B:170:0x06b1  */
    /* JADX WARN: Code duplicated, block: B:315:0x0d26  */
    /* JADX WARN: Code duplicated, block: B:317:0x0d2c  */
    /* JADX WARN: Code duplicated, block: B:319:0x0d3c  */
    /* JADX WARN: Code duplicated, block: B:321:0x0d3f  */
    /* JADX WARN: Code duplicated, block: B:323:0x0d42  */
    /* JADX WARN: Code duplicated, block: B:325:0x0d45  */
    /* JADX WARN: Code duplicated, block: B:326:0x0d49  */
    /* JADX WARN: Code duplicated, block: B:328:0x0d52  */
    /* JADX WARN: Code duplicated, block: B:330:0x0d64  */
    /* JADX WARN: Code duplicated, block: B:331:0x0d68  */
    /* JADX WARN: Code duplicated, block: B:335:0x0d7e  */
    /* JADX WARN: Code duplicated, block: B:336:0x0d81  */
    /* JADX WARN: Code duplicated, block: B:338:0x0d87  */
    /* JADX WARN: Code duplicated, block: B:342:0x0db4  */
    /* JADX WARN: Code duplicated, block: B:344:0x0dc9  */
    /* JADX WARN: Code duplicated, block: B:347:0x0ded A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:350:0x0df7  */
    /* JADX WARN: Code duplicated, block: B:351:0x0dfa  */
    /* JADX WARN: Code duplicated, block: B:355:0x0e03  */
    /* JADX WARN: Code duplicated, block: B:357:0x0e15  */
    /* JADX WARN: Code duplicated, block: B:358:0x0e1c  */
    /* JADX WARN: Code duplicated, block: B:360:0x0e22  */
    /* JADX WARN: Code duplicated, block: B:363:0x0e36  */
    /* JADX WARN: Code duplicated, block: B:365:0x0e3a  */
    @Override // c3.a
    public final void a(Canvas canvas, g gVar, int i10, int i11, int i12, int i13, Paint paint) {
        Rectangle rectangle;
        double d;
        int i14;
        HashMap map;
        int i15;
        double[] dArr;
        float f10;
        boolean z10;
        ArrayList arrayListU;
        int i16;
        int labelsTextSize;
        double[] dArr2;
        int i17;
        Paint paint2;
        int i18;
        int i19;
        XYMultipleSeriesRenderer.Orientation orientation;
        XYMultipleSeriesRenderer xYMultipleSeriesRenderer;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        Rectangle rectangle2;
        int i25;
        int i26;
        Paint paint3;
        byte b10;
        int i27;
        int i28;
        Double[] dArr3;
        int i29;
        int i30;
        float f11;
        float f12;
        float f13;
        float f14;
        float f15;
        float f16;
        int i31;
        int i32;
        float f17;
        float fRound;
        float fRound2;
        float f18;
        boolean z11;
        XYMultipleSeriesRenderer xYMultipleSeriesRenderer2;
        Canvas canvas2;
        int i33;
        int i34;
        Paint paint4;
        int i35;
        int marginsColor;
        int i36;
        f fVar;
        int i37;
        Canvas canvas3;
        char c4;
        Paint paint5;
        float f19;
        float f20;
        float f21;
        int i38;
        int i39;
        boolean z12;
        int i40;
        float f22;
        float f23;
        float f24;
        float f25;
        int i41;
        int iMin;
        byte b11;
        int zoomRate;
        Rectangle rectangle3;
        int i42;
        int i43;
        int i44;
        int i45;
        int i46;
        XYMultipleSeriesDataset xYMultipleSeriesDataset;
        int i47;
        int i48;
        int i49;
        int i50;
        int i51;
        Paint paint6;
        int i52;
        int i53;
        Paint paint7;
        int i54;
        ArrayList arrayList;
        int i55;
        Paint paint8;
        byte b12;
        f fVar2 = this;
        b1.c.b(paint);
        int i56 = i10 + i12;
        int i57 = i11 + i13;
        Rect rect = new Rect(i10, i11, i56, i57);
        canvas.save();
        canvas.clipRect(rect);
        XYMultipleSeriesRenderer xYMultipleSeriesRenderer3 = fVar2.f4869e;
        paint.setAntiAlias(xYMultipleSeriesRenderer3.isAntialiasing());
        int color = paint.getColor();
        float strokeWidth = paint.getStrokeWidth();
        a.c(xYMultipleSeriesRenderer3, canvas, gVar, rect, paint);
        int legendHeight = xYMultipleSeriesRenderer3.getLegendHeight();
        if (xYMultipleSeriesRenderer3.isShowLegend() && legendHeight == 0) {
            legendHeight = i13 / 5;
        }
        int i58 = legendHeight;
        XYMultipleSeriesDataset xYMultipleSeriesDataset2 = fVar2.d;
        int seriesCount = xYMultipleSeriesDataset2.getSeriesCount();
        String[] strArr = new String[seriesCount];
        for (int i59 = 0; i59 < seriesCount; i59++) {
            strArr[i59] = xYMultipleSeriesDataset2.getSeriesAt(i59).getTitle();
        }
        Rectangle rectangleK = a.k(xYMultipleSeriesRenderer3, i12, i13, paint);
        Rectangle rectangleJ = xYMultipleSeriesRenderer3.getXTitle().length() > 0 ? a.j(xYMultipleSeriesRenderer3.getXTitle(), xYMultipleSeriesRenderer3.getZoomRate() * xYMultipleSeriesRenderer3.getXTitleTextSize(), i12 * 0.8f, i13 * 0.2f, paint) : null;
        if (xYMultipleSeriesRenderer3.getYTitle().length() > 0) {
            Rectangle rectangleJ2 = a.j(xYMultipleSeriesRenderer3.getYTitle(), xYMultipleSeriesRenderer3.getZoomRate() * xYMultipleSeriesRenderer3.getXTitleTextSize(), i13 * 0.8f, i12 * 0.2f, paint);
            int i60 = rectangleJ2.width;
            rectangleJ2.width = rectangleJ2.height;
            rectangleJ2.height = i60;
            rectangle = rectangleJ2;
        } else {
            rectangle = null;
        }
        XYMultipleSeriesDataset xYMultipleSeriesDataset3 = xYMultipleSeriesDataset2;
        Rectangle rectangle4 = rectangle;
        Rectangle rectangleH = h(fVar2.f4869e, strArr, i12, rectangleK != null ? i13 - rectangleK.height : i13, paint);
        double[] margins = xYMultipleSeriesRenderer3.getMargins();
        double d10 = i12;
        XYMultipleSeriesRenderer xYMultipleSeriesRenderer4 = xYMultipleSeriesRenderer3;
        int yTitleTextSize = ((int) ((margins[1] * d10) + ((double) (xYMultipleSeriesRenderer3.getYTitleTextSize() * xYMultipleSeriesRenderer3.getZoomRate())))) + i10;
        if (rectangle4 != null) {
            yTitleTextSize += rectangle4.width;
        }
        double d11 = i13;
        int i61 = ((int) (margins[0] * d11)) + i11;
        if (rectangleK != null) {
            i61 += rectangleK.height;
        }
        int i62 = i61;
        int i63 = i56 - ((int) (margins[3] * d10));
        if (rectangleH != null && ((b12 = fVar2.f4863b) == 0 || b12 == 2)) {
            i63 -= rectangleH.width;
        }
        int i64 = i57 - ((int) (margins[2] * d11));
        if (rectangleH != null) {
            byte b13 = fVar2.f4863b;
            d = d10;
            if (b13 == 1 || b13 == 3) {
                i64 -= rectangleH.height;
            }
        } else {
            d = d10;
        }
        Rectangle rectangle5 = rectangleJ;
        if (rectangleJ != null) {
            i64 -= rectangle5.height;
        }
        paint.setTextSize(xYMultipleSeriesRenderer4.getZoomRate() * xYMultipleSeriesRenderer4.getLabelsTextSize());
        Paint.FontMetrics fontMetrics = paint.getFontMetrics();
        int i65 = (int) (i64 - (fontMetrics.descent - fontMetrics.ascent));
        if (paint.getTypeface() == null || !paint.getTypeface().toString().equals(xYMultipleSeriesRenderer4.getTextTypefaceName()) || paint.getTypeface().getStyle() != xYMultipleSeriesRenderer4.getTextTypefaceStyle()) {
            paint.setTypeface(Typeface.create(xYMultipleSeriesRenderer4.getTextTypefaceName(), xYMultipleSeriesRenderer4.getTextTypefaceStyle()));
        }
        XYMultipleSeriesRenderer.Orientation orientation2 = xYMultipleSeriesRenderer4.getOrientation();
        if (orientation2 == XYMultipleSeriesRenderer.Orientation.VERTICAL) {
            i63 -= i58;
            i65 = (i58 - 20) + i65;
        }
        int i66 = i63;
        int angle = orientation2.getAngle();
        Rectangle rectangle6 = rectangleH;
        boolean z13 = angle == 90;
        float f26 = i13;
        float f27 = i12;
        fVar2.f4870f = f26 / f27;
        float fAbs = Math.abs(i12 - i13) / 2;
        fVar2.f4871g = fAbs;
        if (fVar2.f4870f < 1.0f) {
            fVar2.f4871g = fAbs * (-1.0f);
        }
        fVar2.f4872h = new PointF(i56 / 2, i57 / 2);
        if (z13) {
            fVar2.x(canvas, angle, false);
        }
        int i67 = 0;
        int iMax = -2147483647;
        int i68 = seriesCount;
        while (true) {
            i14 = i68;
            if (i67 >= i68) {
                break;
            }
            XYMultipleSeriesDataset xYMultipleSeriesDataset4 = xYMultipleSeriesDataset3;
            iMax = Math.max(iMax, xYMultipleSeriesDataset4.getSeriesAt(i67).getScaleNumber());
            i67++;
            i68 = i14;
            xYMultipleSeriesDataset3 = xYMultipleSeriesDataset4;
        }
        XYMultipleSeriesDataset xYMultipleSeriesDataset5 = xYMultipleSeriesDataset3;
        int i69 = iMax + 1;
        if (i69 < 0) {
            canvas.restore();
            return;
        }
        double[] dArr4 = new double[i69];
        double[] dArr5 = new double[i69];
        double[] dArr6 = new double[i69];
        XYMultipleSeriesRenderer.Orientation orientation3 = orientation2;
        double[] dArr7 = new double[i69];
        boolean[] zArr = new boolean[i69];
        int i70 = i56;
        boolean[] zArr2 = new boolean[i69];
        boolean[] zArr3 = new boolean[i69];
        boolean[] zArr4 = new boolean[i69];
        int i71 = 0;
        while (true) {
            map = fVar2.f4874j;
            if (i71 >= i69) {
                break;
            }
            XYMultipleSeriesRenderer xYMultipleSeriesRenderer5 = xYMultipleSeriesRenderer4;
            dArr4[i71] = xYMultipleSeriesRenderer5.getXAxisMin(i71);
            dArr5[i71] = xYMultipleSeriesRenderer5.getXAxisMax(i71);
            dArr6[i71] = xYMultipleSeriesRenderer5.getYAxisMin(i71);
            dArr7[i71] = xYMultipleSeriesRenderer5.getYAxisMax(i71);
            zArr[i71] = xYMultipleSeriesRenderer5.isMinXSet(i71);
            zArr2[i71] = xYMultipleSeriesRenderer5.isMaxXSet(i71);
            zArr3[i71] = xYMultipleSeriesRenderer5.isMinYSet(i71);
            zArr4[i71] = xYMultipleSeriesRenderer5.isMaxYSet(i71);
            double[] dArr8 = dArr5;
            if (map.get(Integer.valueOf(i71)) == null) {
                map.put(Integer.valueOf(i71), new double[4]);
            }
            i71++;
            dArr5 = dArr8;
            dArr4 = dArr4;
            xYMultipleSeriesRenderer4 = xYMultipleSeriesRenderer5;
            fVar2 = this;
        }
        double[] dArr9 = dArr4;
        XYMultipleSeriesRenderer xYMultipleSeriesRenderer6 = xYMultipleSeriesRenderer4;
        double[] dArr10 = dArr5;
        HashMap map2 = new HashMap();
        int i72 = 0;
        while (i72 < i69) {
            paint.setTextSize(xYMultipleSeriesRenderer6.getLabelsTextSize() * xYMultipleSeriesRenderer6.getZoomRate());
            Paint.FontMetrics fontMetrics2 = paint.getFontMetrics();
            map2.put(Integer.valueOf(i72), u(d3.a.a(dArr6[i72], dArr7[i72], Math.min(xYMultipleSeriesRenderer6.getYLabels(), ((int) ((i65 - i62) / (fontMetrics2.descent - fontMetrics2.ascent))) / 2))));
            i72++;
            zArr4 = zArr4;
            zArr2 = zArr2;
            zArr3 = zArr3;
            i62 = i62;
            i65 = i65;
        }
        int i73 = i62;
        int i74 = i65;
        boolean[] zArr5 = zArr2;
        boolean[] zArr6 = zArr3;
        boolean[] zArr7 = zArr4;
        for (int i75 = 0; i75 < i69; i75++) {
            if (Math.abs(dArr6[i75]) > 0.001d) {
                List list = (List) map2.get(Integer.valueOf(i75));
                double dDoubleValue = ((Double) list.get(0)).doubleValue() - (((Double) list.get(1)).doubleValue() - ((Double) list.get(0)).doubleValue());
                if (dArr6[i75] > 0.0d && dDoubleValue > 0.0d) {
                    dArr6[i75] = dDoubleValue;
                }
            }
        }
        paint.setTextSize(xYMultipleSeriesRenderer6.getZoomRate() * xYMultipleSeriesRenderer6.getLabelsTextSize());
        float fMax = 0.0f;
        Paint paint9 = paint;
        for (int i76 = 0; i76 < i69; i76++) {
            List list2 = (List) map2.get(Integer.valueOf(i76));
            int size = list2.size();
            int i77 = 0;
            while (i77 < size) {
                int i78 = size;
                double dDoubleValue2 = ((Double) list2.get(i77)).doubleValue();
                dArr6[i76] = Math.min(dArr6[i76], dDoubleValue2);
                dArr7[i76] = Math.max(dArr7[i76], dDoubleValue2);
                fMax = Math.max(fMax, paint.measureText(s(dDoubleValue2)));
                i77++;
                paint9 = paint;
                size = i78;
                xYMultipleSeriesRenderer6 = xYMultipleSeriesRenderer6;
                i69 = i69;
            }
        }
        int i79 = i69;
        XYMultipleSeriesRenderer xYMultipleSeriesRenderer7 = xYMultipleSeriesRenderer6;
        int i80 = (int) (yTitleTextSize + fMax);
        XYMultipleSeriesRenderer xYMultipleSeriesRenderer8 = xYMultipleSeriesRenderer7;
        if (this.f4873i == null) {
            this.f4873i = new Rect();
        }
        int i81 = i66;
        this.f4873i.set(i80, i73, i81, i74);
        Rect rect2 = this.f4873i;
        int alpha = paint.getAlpha();
        Path path = new Path();
        int i82 = i73;
        int i83 = i74;
        path.addRect(rect2.left, rect2.top, rect2.right, rect2.bottom, Path.Direction.CCW);
        p1.b seriesBackgroundColor = xYMultipleSeriesRenderer8.getSeriesBackgroundColor();
        if (seriesBackgroundColor != null) {
            paint9.setStyle(Paint.Style.FILL);
            i15 = alpha;
            dArr = dArr10;
            b1.a.e(canvas, null, 1, seriesBackgroundColor, rect2, 1.0f, path, paint);
            paint9.setAlpha(i15);
        } else {
            i15 = alpha;
            dArr = dArr10;
        }
        r1.c seriesFrame = xYMultipleSeriesRenderer8.getSeriesFrame();
        if (seriesFrame != null) {
            paint9.setStyle(Paint.Style.STROKE);
            paint9.setStrokeWidth(2.0f);
            if (seriesFrame.f15683c) {
                paint9.setPathEffect(new DashPathEffect(new float[]{5.0f, 5.0f}, 10.0f));
            }
            f10 = 2.0f;
            b1.a.e(canvas, null, 1, seriesFrame.f15682b, rect2, 1.0f, path, paint);
            paint9.setStyle(Paint.Style.FILL);
            paint9.setAlpha(i15);
        } else {
            f10 = 2.0f;
        }
        paint.reset();
        paint9.setAntiAlias(true);
        b1.c.b(paint);
        int i84 = i79;
        double[] dArr11 = new double[i84];
        double[] dArr12 = new double[i84];
        int i85 = 0;
        while (i85 < i14) {
            XYSeries seriesAt = xYMultipleSeriesDataset5.getSeriesAt(i85);
            int scaleNumber = seriesAt.getScaleNumber();
            if (seriesAt.getItemCount() == 0) {
                zArr = zArr;
                paint9 = paint9;
            } else {
                if (!zArr[scaleNumber]) {
                    dArr9[scaleNumber] = Math.min(dArr9[scaleNumber], seriesAt.getMinX());
                    ((double[]) map.get(Integer.valueOf(scaleNumber)))[0] = dArr9[scaleNumber];
                }
                if (!zArr5[scaleNumber]) {
                    dArr[scaleNumber] = Math.max(dArr[scaleNumber], seriesAt.getMaxX());
                    ((double[]) map.get(Integer.valueOf(scaleNumber)))[1] = dArr[scaleNumber];
                }
                if (!zArr6[scaleNumber]) {
                    dArr6[scaleNumber] = Math.min(dArr6[scaleNumber], (float) seriesAt.getMinY());
                    ((double[]) map.get(Integer.valueOf(scaleNumber)))[2] = dArr6[scaleNumber];
                }
                if (!zArr7[scaleNumber]) {
                    dArr7[scaleNumber] = Math.max(dArr7[scaleNumber], (float) seriesAt.getMaxY());
                    ((double[]) map.get(Integer.valueOf(scaleNumber)))[3] = dArr7[scaleNumber];
                }
            }
            i85++;
            zArr = zArr;
            paint9 = paint9;
        }
        Paint paint10 = paint9;
        int i86 = 0;
        while (i86 < i84) {
            double d12 = dArr[i86] - dArr9[i86];
            if (d12 != 0.0d) {
                dArr11[i86] = ((double) (i81 - i80)) / d12;
            }
            double d13 = dArr7[i86] - dArr6[i86];
            int i87 = i82;
            int i88 = i83;
            if (d13 != 0.0d) {
                dArr12[i86] = (float) (((double) (i88 - i87)) / d13);
            }
            i86++;
            i83 = i88;
            i82 = i87;
        }
        int i89 = i82;
        int i90 = i83;
        float fMax2 = Math.max(xYMultipleSeriesRenderer8.getZoomRate() / f10, 0.5f);
        int i91 = 0;
        while (true) {
            if (i91 >= i14) {
                z10 = false;
                break;
            } else {
                if (xYMultipleSeriesDataset5.getSeriesAt(i91).getItemCount() > 0) {
                    z10 = true;
                    break;
                }
                i91++;
            }
        }
        boolean z14 = xYMultipleSeriesRenderer8.isShowLabels() && z10;
        boolean zIsShowGridH = xYMultipleSeriesRenderer8.isShowGridH();
        boolean zIsShowCustomTextGrid = xYMultipleSeriesRenderer8.isShowCustomTextGrid();
        if (z14 || zIsShowGridH) {
            if (r().equals("Scatter")) {
                arrayListU = u(d3.a.a(dArr9[0], dArr[0], xYMultipleSeriesRenderer8.getXLabels()));
                dArr9[0] = ((Double) arrayListU.get(0)).doubleValue();
                double dDoubleValue3 = ((Double) arrayListU.get(arrayListU.size() - 1)).doubleValue();
                dArr[0] = dDoubleValue3;
                dArr11[0] = ((double) (i81 - i80)) / (dDoubleValue3 - dArr9[0]);
            } else {
                ArrayList arrayList2 = new ArrayList();
                double d14 = dArr9[0];
                while (true) {
                    d14 += 1.0d;
                    if (d14 > dArr[0]) {
                        break;
                    } else {
                        arrayList2.add(Double.valueOf(Math.floor(d14)));
                    }
                }
                arrayListU = arrayList2;
            }
            if (z14) {
                paint10.setColor(xYMultipleSeriesRenderer8.getLabelsColor());
                paint10.setTextSize(xYMultipleSeriesRenderer8.getZoomRate() * xYMultipleSeriesRenderer8.getLabelsTextSize());
                paint10.setTextAlign(xYMultipleSeriesRenderer8.getXLabelsAlign());
                if (xYMultipleSeriesRenderer8.getXLabelsAlign() == Paint.Align.LEFT) {
                    i16 = i80;
                    labelsTextSize = (int) ((xYMultipleSeriesRenderer8.getLabelsTextSize() / 4.0f) + i16);
                } else {
                    i16 = i80;
                    labelsTextSize = i16;
                }
            } else {
                i16 = i80;
                labelsTextSize = i16;
            }
            float f28 = i90;
            double d15 = dArr6[0];
            int i92 = i16;
            if (d15 < 0.0d) {
                f28 = (float) ((dArr12[0] * d15) + ((double) i90));
            }
            float f29 = f28;
            if (r().equals("Scatter")) {
                dArr2 = dArr11;
                i17 = i90;
                paint2 = paint;
                i18 = 0;
                q(arrayListU, null, canvas, paint, labelsTextSize, i89, f29, dArr2[0], dArr9[0]);
            } else {
                i18 = 0;
                dArr2 = dArr11;
                i17 = i90;
                paint2 = paint;
                q(arrayListU, xYMultipleSeriesRenderer8.getXTextLabelLocations(), canvas, paint, labelsTextSize, i89, f29, dArr11[0], dArr9[0]);
            }
            int i93 = i18;
            int i94 = 0;
            while (i94 < i84) {
                XYMultipleSeriesRenderer xYMultipleSeriesRenderer9 = xYMultipleSeriesRenderer8;
                paint2.setTextAlign(xYMultipleSeriesRenderer9.getYLabelsAlign(i94));
                HashMap map3 = map2;
                List list3 = (List) map3.get(Integer.valueOf(i94));
                if (Math.abs(((Double) list3.get(i93)).doubleValue() - dArr6[i93]) > 9.999999974752427E-7d) {
                    list3.add(Double.valueOf(dArr6[i93]));
                }
                int size2 = list3.size();
                int i95 = 0;
                while (i95 < size2) {
                    double dDoubleValue4 = ((Double) list3.get(i95)).doubleValue();
                    Paint.Align yAxisAlign = xYMultipleSeriesRenderer9.getYAxisAlign(i94);
                    boolean z15 = xYMultipleSeriesRenderer9.getYTextLabel(Double.valueOf(dDoubleValue4), i94) != null;
                    List list4 = list3;
                    int i96 = size2;
                    int i97 = i17;
                    float f30 = (float) (((double) i97) - ((dDoubleValue4 - dArr6[i94]) * dArr12[i94]));
                    XYMultipleSeriesRenderer.Orientation orientation4 = orientation3;
                    if (orientation4 == XYMultipleSeriesRenderer.Orientation.HORIZONTAL) {
                        if (!z14 || z15) {
                            i17 = i97;
                            i31 = i81;
                            i32 = i92;
                        } else {
                            paint2.setColor(xYMultipleSeriesRenderer9.getLabelsColor());
                            if (yAxisAlign == Paint.Align.LEFT) {
                                int i98 = i92;
                                i32 = i98;
                                p(canvas, s(dDoubleValue4), i98 - paint2.measureText(s(dDoubleValue4)), f30, paint, xYMultipleSeriesRenderer9.getYLabelsAngle());
                                i17 = i97;
                                i31 = i81;
                            } else {
                                i32 = i92;
                                int i99 = i81;
                                i17 = i97;
                                i31 = i99;
                                p(canvas, s(dDoubleValue4), i99, f30 - f10, paint, xYMultipleSeriesRenderer9.getYLabelsAngle());
                            }
                        }
                        if (zIsShowGridH) {
                            paint2.setColor(xYMultipleSeriesRenderer9.getGridColor());
                            f17 = i32;
                            fRound = f30 - fMax2;
                            f18 = i31;
                            fRound2 = f30 + fMax2;
                            canvas.drawRect(f17, fRound, f18, fRound2, paint);
                        }
                    } else {
                        i17 = i97;
                        i95 = i95;
                        map3 = map3;
                        i89 = i89;
                        i31 = i81;
                        i32 = i92;
                        if (orientation4 == XYMultipleSeriesRenderer.Orientation.VERTICAL) {
                            if (z14 && !z15) {
                                paint2.setColor(xYMultipleSeriesRenderer9.getLabelsColor());
                                p(canvas, s(dDoubleValue4), i31 + 10, f30 - f10, paint, xYMultipleSeriesRenderer9.getYLabelsAngle());
                            }
                            if (zIsShowGridH) {
                                paint2.setColor(xYMultipleSeriesRenderer9.getGridColor());
                                f17 = i31;
                                fRound = Math.round(f30) - 1;
                                fRound2 = Math.round(f30);
                                f18 = i32;
                                canvas.drawRect(f17, fRound, f18, fRound2, paint);
                            }
                        }
                    }
                    i95++;
                    list3 = list4;
                    i92 = i32;
                    orientation3 = orientation4;
                    i81 = i31;
                    size2 = i96;
                    i89 = i89;
                    map3 = map3;
                }
                map2 = map3;
                i94++;
                i93 = 0;
                xYMultipleSeriesRenderer8 = xYMultipleSeriesRenderer9;
                i89 = i89;
            }
            i19 = i89;
            orientation = orientation3;
            xYMultipleSeriesRenderer = xYMultipleSeriesRenderer8;
            i20 = i81;
            i21 = i92;
            if (z14) {
                paint2.setColor(xYMultipleSeriesRenderer.getLabelsColor());
                int i100 = 0;
                while (i100 < i84) {
                    Paint.Align yAxisAlign2 = xYMultipleSeriesRenderer.getYAxisAlign(i100);
                    Double[] yTextLabelLocations = xYMultipleSeriesRenderer.getYTextLabelLocations(i100);
                    int length = yTextLabelLocations.length;
                    int i101 = 0;
                    while (i101 < length) {
                        Double d16 = yTextLabelLocations[i101];
                        if (dArr6[i100] > d16.doubleValue() || d16.doubleValue() > dArr7[i100]) {
                            i27 = i101;
                            i28 = length;
                            dArr3 = yTextLabelLocations;
                            i29 = i84;
                            i30 = i17;
                        } else {
                            int i102 = i17;
                            float fDoubleValue = (float) (((double) i102) - ((d16.doubleValue() - dArr6[i100]) * dArr12[i100]));
                            String yTextLabel = xYMultipleSeriesRenderer.getYTextLabel(d16, i100);
                            paint2.setColor(xYMultipleSeriesRenderer.getLabelsColor());
                            if (orientation == XYMultipleSeriesRenderer.Orientation.HORIZONTAL) {
                                Paint.Align align = Paint.Align.LEFT;
                                if (yAxisAlign2 == align) {
                                    f15 = i21;
                                    f16 = f15;
                                    f14 = (yAxisAlign2 == align ? -4 : 4) + i21;
                                } else {
                                    f14 = i20;
                                    f15 = (yAxisAlign2 == align ? -4 : 4) + i20;
                                    f16 = f14;
                                }
                                f11 = fDoubleValue;
                                i29 = i84;
                                i30 = i102;
                                float f31 = f15;
                                i27 = i101;
                                i28 = length;
                                canvas.drawLine(f14, fDoubleValue, f31, f11, paint);
                                float f32 = f16;
                                dArr3 = yTextLabelLocations;
                                p(canvas, yTextLabel, f32, f11 - f10, paint, xYMultipleSeriesRenderer.getYLabelsAngle());
                                if (zIsShowCustomTextGrid) {
                                    paint2.setColor(xYMultipleSeriesRenderer.getGridColor());
                                    f12 = i20;
                                    f13 = i21;
                                    canvas.drawLine(f13, f11, f12, f11, paint);
                                }
                            } else {
                                f11 = fDoubleValue;
                                i27 = i101;
                                i28 = length;
                                dArr3 = yTextLabelLocations;
                                i29 = i84;
                                i30 = i102;
                                float f33 = i20;
                                canvas.drawLine(i20 - (yAxisAlign2 == Paint.Align.LEFT ? -4 : 4), f11, f33, f11, paint);
                                p(canvas, yTextLabel, i20 + 10, f11 - f10, paint, xYMultipleSeriesRenderer.getYLabelsAngle());
                                if (zIsShowCustomTextGrid) {
                                    paint2.setColor(xYMultipleSeriesRenderer.getGridColor());
                                    f12 = i21;
                                    f13 = f33;
                                    canvas.drawLine(f13, f11, f12, f11, paint);
                                }
                            }
                        }
                        i101 = i27 + 1;
                        i17 = i30;
                        yTextLabelLocations = dArr3;
                        length = i28;
                        i84 = i29;
                    }
                    i100++;
                    i84 = i84;
                }
            }
            i22 = i84;
            i23 = i17;
            if (z14) {
                paint2.setColor(xYMultipleSeriesRenderer.getLabelsColor());
                paint2.setTextAlign(Paint.Align.CENTER);
                paint2.setFakeBoldText(true);
                if (orientation == XYMultipleSeriesRenderer.Orientation.HORIZONTAL) {
                    if (xYMultipleSeriesRenderer.isShowChartTitle()) {
                        paint2.setTextSize(xYMultipleSeriesRenderer.getZoomRate() * xYMultipleSeriesRenderer.getChartTitleTextSize());
                        i24 = i13;
                        Rectangle rectangle7 = new Rectangle((int) (f27 * 0.8f), i24 / 2);
                        i26 = i10;
                        a.g(canvas, xYMultipleSeriesRenderer.getChartTitle(), (i12 / 2) + i10, i11 + (xYMultipleSeriesRenderer.getZoomRate() * xYMultipleSeriesRenderer.getChartTitleTextSize() * f10), rectangle7.width, rectangle7.height, paint, 0.0f);
                    } else {
                        i24 = i13;
                        i26 = i10;
                    }
                    if (rectangle4 != null) {
                        paint2.setTextSize(xYMultipleSeriesRenderer.getZoomRate() * xYMultipleSeriesRenderer.getYTitleTextSize());
                        float f34 = f26 * 0.8f;
                        rectangle2 = 
                        /*  JADX ERROR: Method code generation error
                            jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0a7c: MOVE (r70v6 'rectangle2' androidx.appcompat.widget.wps.java.awt.Rectangle) = (r74v3 androidx.appcompat.widget.wps.java.awt.Rectangle) in method: c3.f.a(android.graphics.Canvas, androidx.appcompat.widget.wps.system.g, int, int, int, int, android.graphics.Paint):void, file: classes.dex
                            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                            	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                            	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                            	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                            	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                            	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                            	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                            	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                            	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                            	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                            	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:299)
                            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(Unknown Source)
                            	at java.base/java.util.ArrayList.forEach(Unknown Source)
                            	at java.base/java.util.stream.SortedOps$RefSortingSink.end(Unknown Source)
                            	at java.base/java.util.stream.Sink$ChainedReference.end(Unknown Source)
                            	at java.base/java.util.stream.ReferencePipeline$7$1FlatMap.end(Unknown Source)
                            	at java.base/java.util.stream.AbstractPipeline.copyInto(Unknown Source)
                            	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(Unknown Source)
                            	at java.base/java.util.stream.ForEachOps$ForEachOp.evaluateSequential(Unknown Source)
                            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(Unknown Source)
                            	at java.base/java.util.stream.AbstractPipeline.evaluate(Unknown Source)
                            	at java.base/java.util.stream.ReferencePipeline.forEach(Unknown Source)
                            	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:295)
                            	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:284)
                            	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:268)
                            	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:160)
                            	at jadx.core.codegen.ClassGen.makeClass(ClassGen.java:104)
                            	at jadx.core.codegen.CodeGen.wrapCodeGen(CodeGen.java:45)
                            	at jadx.core.codegen.CodeGen.generateJavaCode(CodeGen.java:34)
                            	at jadx.core.codegen.CodeGen.generate(CodeGen.java:22)
                            	at jadx.core.ProcessClass.process(ProcessClass.java:89)
                            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:127)
                            	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:414)
                            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:402)
                            	at jadx.core.dex.nodes.ClassNode.getCode(ClassNode.java:352)
                            Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r74v3 androidx.appcompat.widget.wps.java.awt.Rectangle
                            	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
                            */
                        /*
                            Method dump skipped, instruction units count: 3670
                            To view this dump change 'Code comments level' option to 'DEBUG'
                        */
                        throw new UnsupportedOperationException("Method not decompiled: c3.f.a(android.graphics.Canvas, androidx.appcompat.widget.wps.system.g, int, int, int, int, android.graphics.Paint):void");
                    }

                    @Override // c3.a
                    public final void l(float f10) {
                        this.f4869e.setZoomRate(f10);
                    }

                    public void m(Canvas canvas, XYSeries xYSeries, Paint paint, float[] fArr, int i10) {
                        for (int i11 = 0; i11 < fArr.length; i11 += 2) {
                            p(canvas, s(xYSeries.getY(i11 / 2)), fArr[i11], fArr[i11 + 1] - 3.5f, paint, 0.0f);
                        }
                    }

                    public abstract void n(Canvas canvas, Paint paint, float[] fArr, SimpleSeriesRenderer simpleSeriesRenderer, float f10, int i10);

                    public final void o(XYSeries xYSeries, Canvas canvas, Paint paint, ArrayList arrayList, SimpleSeriesRenderer simpleSeriesRenderer, float f10, int i10, XYMultipleSeriesRenderer.Orientation orientation) {
                        e eVarT;
                        BasicStroke stroke = simpleSeriesRenderer.getStroke();
                        Paint.Cap strokeCap = paint.getStrokeCap();
                        Paint.Join strokeJoin = paint.getStrokeJoin();
                        float strokeMiter = paint.getStrokeMiter();
                        PathEffect pathEffect = paint.getPathEffect();
                        Paint.Style style = paint.getStyle();
                        if (stroke != null) {
                            DashPathEffect dashPathEffect = stroke.getIntervals() != null ? new DashPathEffect(stroke.getIntervals(), stroke.getPhase()) : null;
                            Paint.Cap cap = stroke.getCap();
                            Paint.Join join = stroke.getJoin();
                            float miter = stroke.getMiter();
                            Paint.Style style2 = Paint.Style.FILL_AND_STROKE;
                            paint.setStrokeCap(cap);
                            paint.setStrokeJoin(join);
                            paint.setStrokeMiter(miter);
                            paint.setPathEffect(dashPathEffect);
                            paint.setStyle(style2);
                        }
                        NumberFormat numberFormat = d3.a.f10164a;
                        int size = arrayList.size();
                        float[] fArr = new float[size];
                        for (int i11 = 0; i11 < size; i11++) {
                            fArr[i11] = ((Float) arrayList.get(i11)).floatValue();
                        }
                        n(canvas, paint, fArr, simpleSeriesRenderer, f10, i10);
                        if (v(simpleSeriesRenderer) && (eVarT = t()) != null) {
                            eVarT.n(canvas, paint, fArr, simpleSeriesRenderer, f10, i10);
                        }
                        paint.setTextSize(simpleSeriesRenderer.getChartValuesTextSize());
                        paint.setTextAlign(orientation == XYMultipleSeriesRenderer.Orientation.HORIZONTAL ? Paint.Align.CENTER : Paint.Align.LEFT);
                        if (simpleSeriesRenderer.isDisplayChartValues()) {
                            m(canvas, xYSeries, paint, fArr, i10);
                        }
                        if (stroke != null) {
                            paint.setStrokeCap(strokeCap);
                            paint.setStrokeJoin(strokeJoin);
                            paint.setStrokeMiter(strokeMiter);
                            paint.setPathEffect(pathEffect);
                            paint.setStyle(style);
                        }
                    }

                    public final void p(Canvas canvas, String str, float f10, float f11, Paint paint, float f12) {
                        float f13 = (-this.f4869e.getOrientation().getAngle()) + f12;
                        if (f13 != 0.0f) {
                            canvas.rotate(f13, f10, f11);
                        }
                        canvas.drawText(str, f10, f11, paint);
                        if (f13 != 0.0f) {
                            canvas.rotate(-f13, f10, f11);
                        }
                    }

                    public final void q(ArrayList arrayList, Double[] dArr, Canvas canvas, Paint paint, int i10, int i11, float f10, double d, double d10) {
                        float f11;
                        float zoomRate;
                        float f12;
                        float f13;
                        float zoomRate2;
                        float f14;
                        Double[] dArr2 = dArr;
                        int size = arrayList.size();
                        XYMultipleSeriesRenderer xYMultipleSeriesRenderer = this.f4869e;
                        boolean zIsShowLabels = xYMultipleSeriesRenderer.isShowLabels();
                        boolean zIsShowGridV = xYMultipleSeriesRenderer.isShowGridV();
                        boolean zIsShowCustomTextGrid = xYMultipleSeriesRenderer.isShowCustomTextGrid();
                        float fMax = Math.max(xYMultipleSeriesRenderer.getZoomRate() / 2.0f, 0.5f);
                        if (dArr2 == null || dArr2.length == 0) {
                            int i12 = 0;
                            while (i12 < size) {
                                double dDoubleValue = ((Double) arrayList.get(i12)).doubleValue();
                                int i13 = i12;
                                float fA = (float) i.a(dDoubleValue, d10, d, i10);
                                float f15 = fA - fMax;
                                if (zIsShowGridV) {
                                    zoomRate = (xYMultipleSeriesRenderer.getZoomRate() * 4.0f) + f10;
                                    f11 = fA + fMax;
                                    f12 = i11;
                                } else {
                                    f11 = fA + fMax;
                                    zoomRate = (xYMultipleSeriesRenderer.getZoomRate() * 4.0f) + f10;
                                    f12 = f10;
                                }
                                canvas.drawRect(f15, f12, f11, zoomRate, paint);
                                p(canvas, s(dDoubleValue), fA, (xYMultipleSeriesRenderer.getZoomRate() * ((xYMultipleSeriesRenderer.getLabelsTextSize() * 4.0f) / 3.0f)) + f10, paint, xYMultipleSeriesRenderer.getXLabelsAngle());
                                if (zIsShowCustomTextGrid) {
                                    paint.setColor(xYMultipleSeriesRenderer.getGridColor());
                                    float f16 = (((float) d) / 2.0f) + fA;
                                    canvas.drawRect(f16 - fMax, f10, f16 + fMax, i11, paint);
                                }
                                i12 = i13 + 1;
                            }
                            return;
                        }
                        if (zIsShowLabels) {
                            paint.setColor(xYMultipleSeriesRenderer.getLabelsColor());
                            int length = dArr2.length;
                            int i14 = 0;
                            while (i14 < length) {
                                Double d11 = dArr2[i14];
                                float fDoubleValue = (float) (((d11.doubleValue() - d10) * d) + ((double) i10));
                                paint.setColor(xYMultipleSeriesRenderer.getLabelsColor());
                                float f17 = (((float) d) / 2.0f) + fDoubleValue;
                                float f18 = f17 - fMax;
                                if (zIsShowGridV) {
                                    f14 = i11;
                                    zoomRate2 = (xYMultipleSeriesRenderer.getZoomRate() * 4.0f) + f10;
                                    f13 = f17 + fMax;
                                } else {
                                    f13 = f17 + fMax;
                                    zoomRate2 = (xYMultipleSeriesRenderer.getZoomRate() * 4.0f) + f10;
                                    f14 = f10;
                                }
                                canvas.drawRect(f18, f14, f13, zoomRate2, paint);
                                int i15 = i14;
                                p(canvas, xYMultipleSeriesRenderer.getXTextLabel(d11), fDoubleValue, (xYMultipleSeriesRenderer.getZoomRate() * xYMultipleSeriesRenderer.getLabelsTextSize()) + f10, paint, xYMultipleSeriesRenderer.getXLabelsAngle());
                                if (zIsShowCustomTextGrid) {
                                    paint.setColor(xYMultipleSeriesRenderer.getGridColor());
                                    float f19 = (((float) d) / 2.0f) + fDoubleValue;
                                    canvas.drawRect(f19 - fMax, f10, f19 + fMax, i11, paint);
                                }
                                i14 = i15 + 1;
                                dArr2 = dArr;
                            }
                        }
                    }

                    public abstract String r();

                    public e t() {
                        return null;
                    }

                    public boolean v(SimpleSeriesRenderer simpleSeriesRenderer) {
                        return false;
                    }

                    public final double[] w(double[] dArr, int i10) {
                        XYMultipleSeriesRenderer xYMultipleSeriesRenderer = this.f4869e;
                        double xAxisMin = xYMultipleSeriesRenderer.getXAxisMin(i10);
                        double xAxisMax = xYMultipleSeriesRenderer.getXAxisMax(i10);
                        double yAxisMin = xYMultipleSeriesRenderer.getYAxisMin(i10);
                        double yAxisMax = xYMultipleSeriesRenderer.getYAxisMax(i10);
                        if (!xYMultipleSeriesRenderer.isMinXSet(i10) || !xYMultipleSeriesRenderer.isMaxXSet(i10) || !xYMultipleSeriesRenderer.isMinXSet(i10) || !xYMultipleSeriesRenderer.isMaxYSet(i10)) {
                            double[] dArr2 = (double[]) this.f4874j.get(Integer.valueOf(i10));
                            xAxisMin = dArr2[0];
                            xAxisMax = dArr2[1];
                            yAxisMin = dArr2[2];
                            yAxisMax = dArr2[3];
                        }
                        double dWidth = ((dArr[0] - xAxisMin) * ((double) this.f4873i.width())) / (xAxisMax - xAxisMin);
                        Rect rect = this.f4873i;
                        return new double[]{dWidth + ((double) rect.left), (((yAxisMax - dArr[1]) * ((double) rect.height())) / (yAxisMax - yAxisMin)) + ((double) this.f4873i.top)};
                    }

                    public final void x(Canvas canvas, float f10, boolean z10) {
                        if (z10) {
                            float f11 = this.f4870f;
                            canvas.scale(1.0f / f11, f11);
                            float f12 = this.f4871g;
                            canvas.translate(f12, -f12);
                            PointF pointF = this.f4872h;
                            canvas.rotate(-f10, pointF.x, pointF.y);
                            return;
                        }
                        PointF pointF2 = this.f4872h;
                        canvas.rotate(f10, pointF2.x, pointF2.y);
                        float f13 = this.f4871g;
                        canvas.translate(-f13, f13);
                        float f14 = this.f4870f;
                        canvas.scale(f14, 1.0f / f14);
                    }
                }
