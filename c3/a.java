package c3;

import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import androidx.appcompat.widget.wps.java.awt.Rectangle;
import androidx.appcompat.widget.wps.system.g;
import androidx.appcompat.widget.wps.thirdpart.achartengine.renderers.DefaultRenderer;
import androidx.appcompat.widget.wps.thirdpart.achartengine.renderers.SimpleSeriesRenderer;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f4862a = -16777216;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public byte f4863b = 2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Rectangle f4864c = null;

    public static void b(DefaultRenderer defaultRenderer, Canvas canvas, int i10, int i11, int i12, int i13, Paint paint, boolean z10, int i14) {
        if (defaultRenderer.isApplyBackgroundColor() || z10) {
            if (z10) {
                paint.setColor(i14);
            } else {
                paint.setColor(defaultRenderer.getBackgroundColor());
            }
            paint.setStyle(Paint.Style.FILL);
            canvas.drawRect(i10, i11, i10 + i12, i11 + i13, paint);
        }
    }

    public static void c(DefaultRenderer defaultRenderer, Canvas canvas, g gVar, Rect rect, Paint paint) {
        int alpha = paint.getAlpha();
        Path path = new Path();
        path.addRect(rect.left, rect.top, rect.right, rect.bottom, Path.Direction.CCW);
        p1.b backgroundAndFill = defaultRenderer.getBackgroundAndFill();
        if (backgroundAndFill != null) {
            paint.setStyle(Paint.Style.FILL);
            b1.a.e(canvas, gVar, 1, backgroundAndFill, rect, 1.0f, path, paint);
            paint.setAlpha(alpha);
        }
        r1.c chartFrame = defaultRenderer.getChartFrame();
        if (chartFrame != null) {
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(2.0f);
            if (chartFrame.f15683c) {
                paint.setPathEffect(new DashPathEffect(new float[]{5.0f, 5.0f}, 10.0f));
            }
            b1.a.e(canvas, null, 1, chartFrame.f15682b, rect, 1.0f, path, paint);
            paint.setStyle(Paint.Style.FILL);
            paint.setAlpha(alpha);
        }
        paint.reset();
        paint.setAntiAlias(true);
        b1.c.b(paint);
    }

    public static void f(Canvas canvas, float[] fArr, Paint paint, boolean z10) {
        Path path = new Path();
        path.moveTo(fArr[0], fArr[1]);
        for (int i10 = 2; i10 < fArr.length; i10 += 2) {
            path.lineTo(fArr[i10], fArr[i10 + 1]);
        }
        if (z10) {
            path.lineTo(fArr[0], fArr[1]);
        }
        canvas.drawPath(path, paint);
    }

    public static void g(Canvas canvas, String str, float f10, float f11, float f12, float f13, Paint paint, float f14) {
        int i10;
        String strSubstring = str;
        float f15 = f10 * 1.0f;
        float f16 = f11 * 1.0f;
        float f17 = f12 * 1.0f;
        float f18 = 1.0f * f13;
        float f19 = 0.0f;
        if (f14 != 0.0f) {
            canvas.rotate(f14, f15, f16);
        }
        Paint.FontMetrics fontMetrics = paint.getFontMetrics();
        float fCeil = (float) Math.ceil(fontMetrics.descent - fontMetrics.ascent);
        if (paint.measureText(strSubstring) >= f17) {
            float[] fArr = new float[0];
            float f20 = f16;
            while (strSubstring.length() > 0) {
                float f21 = f19 + fCeil;
                if (f21 > f18) {
                    break;
                }
                int i11 = 1;
                int iBreakText = paint.breakText(strSubstring, true, f17, fArr);
                float f22 = f17;
                if (iBreakText == 0) {
                    i10 = 0;
                } else {
                    i11 = iBreakText;
                    i10 = 0;
                }
                String strSubstring2 = strSubstring.substring(i10, i11);
                strSubstring = strSubstring.substring(i11, strSubstring.length());
                if (strSubstring.length() > 0 && (2.0f * fCeil) + f19 > f18) {
                    canvas.drawText(strSubstring2.substring(0, strSubstring2.length() - 1) + "...", f15, f20 + fontMetrics.descent, paint);
                    break;
                }
                canvas.drawText(strSubstring2, f15, fontMetrics.descent + f20, paint);
                f20 += fCeil;
                f17 = f22;
                f19 = f21;
                fArr = fArr;
            }
        } else {
            canvas.drawText(strSubstring, f15, f16, paint);
        }
        if (f14 != 0.0f) {
            canvas.rotate(-f14, f15, f16);
        }
    }

    public static Rectangle j(String str, float f10, float f11, float f12, Paint paint) {
        if (str == null || str.length() <= 0) {
            return null;
        }
        paint.setTextSize(f10);
        Paint.FontMetrics fontMetrics = paint.getFontMetrics();
        float fCeil = (float) Math.ceil(fontMetrics.descent - fontMetrics.ascent);
        float fMeasureText = paint.measureText(str);
        if (fMeasureText < f11) {
            return new Rectangle((int) Math.ceil(fMeasureText), (int) Math.ceil(fCeil));
        }
        float[] fArr = new float[0];
        float f13 = 0.0f;
        while (str.length() > 0) {
            float f14 = f13 + fCeil;
            if (f14 > f12) {
                break;
            }
            int iBreakText = paint.breakText(str, true, f11, fArr);
            int i10 = iBreakText != 0 ? iBreakText : 1;
            str.substring(0, i10);
            str = str.substring(i10, str.length());
            if (str.length() > 0 && (2.0f * fCeil) + f13 > f12) {
                f13 = f14;
                break;
            }
            f13 = f14;
        }
        return new Rectangle((int) Math.ceil(f11), (int) Math.ceil(f13));
    }

    public static Rectangle k(DefaultRenderer defaultRenderer, int i10, int i11, Paint paint) {
        if (!defaultRenderer.isShowChartTitle()) {
            return null;
        }
        return j(defaultRenderer.getChartTitle(), defaultRenderer.getZoomRate() * defaultRenderer.getChartTitleTextSize(), i10 * 0.8f, i11 * 0.5f, paint);
    }

    public abstract void a(Canvas canvas, g gVar, int i10, int i11, int i12, int i13, Paint paint);

    /* JADX WARN: Code duplicated, block: B:22:0x0119  */
    /* JADX WARN: Code duplicated, block: B:24:0x0120  */
    /* JADX WARN: Code duplicated, block: B:26:0x0126  */
    /* JADX WARN: Code duplicated, block: B:28:0x013a  */
    /* JADX WARN: Code duplicated, block: B:29:0x0145  */
    /* JADX WARN: Code duplicated, block: B:31:0x018c  */
    /* JADX WARN: Code duplicated, block: B:33:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:34:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:36:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:38:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:39:0x0209  */
    /* JADX WARN: Code duplicated, block: B:43:0x0233  */
    /* JADX WARN: Code duplicated, block: B:45:0x023a  */
    /* JADX WARN: Code duplicated, block: B:46:0x023c  */
    /* JADX WARN: Code duplicated, block: B:49:0x0268  */
    /* JADX WARN: Code duplicated, block: B:51:0x0280  */
    /* JADX WARN: Code duplicated, block: B:52:0x028b  */
    /* JADX WARN: Code duplicated, block: B:55:0x02ac  */
    /* JADX WARN: Code duplicated, block: B:58:0x02b9  */
    /* JADX WARN: Code duplicated, block: B:60:0x02c0  */
    /* JADX WARN: Code duplicated, block: B:63:0x02ed  */
    /* JADX WARN: Code duplicated, block: B:80:0x02c1 A[SYNTHETIC] */
    public final int d(Canvas canvas, DefaultRenderer defaultRenderer, String[] strArr, int i10, int i11, int i12, Paint paint) {
        String str;
        String str2;
        Rectangle rectangle;
        int i13;
        int i14;
        float f10;
        float f11;
        String str3;
        String str4;
        float f12;
        String strSubstring;
        Paint.FontMetrics fontMetrics;
        Rectangle rectangle2;
        int color;
        float f13;
        int i15;
        float[] fArr;
        float fCeil;
        int iBreakText;
        float f14;
        String strSubstring2;
        int color2;
        float f15;
        int i16;
        float[] fArr2;
        float fCeil2;
        int iBreakText2;
        int i17;
        int color3;
        int color4;
        if (defaultRenderer.isShowLegend()) {
            paint.setTextSize(defaultRenderer.getZoomRate() * defaultRenderer.getLegendTextSize());
            int iMin = Math.min(strArr.length, defaultRenderer.getSeriesRendererCount());
            float fMax = -1.0f;
            float fMax2 = -1.0f;
            int i18 = 0;
            while (true) {
                str = " ";
                str2 = "\n";
                if (i18 >= iMin) {
                    break;
                }
                String strReplace = strArr[i18].replace("\n", " ");
                Paint.FontMetrics fontMetrics2 = paint.getFontMetrics();
                fMax2 = Math.max((float) Math.ceil(fontMetrics2.descent - fontMetrics2.ascent), fMax2);
                fMax = Math.max(paint.measureText(strReplace), fMax);
                i18++;
            }
            float f16 = i12;
            float zoomRate = f16 - ((defaultRenderer.getZoomRate() * i()) * 2.0f);
            if (fMax > zoomRate) {
                rectangle = new Rectangle(i12, ((int) Math.ceil(fMax2)) * ((int) Math.ceil(fMax / zoomRate)));
            } else {
                rectangle = new Rectangle((int) Math.ceil((defaultRenderer.getZoomRate() * i() * 2.0f) + fMax), (int) Math.ceil(fMax2));
            }
            float f17 = i10;
            float f18 = i10 + i12;
            paint.setTextAlign(Paint.Align.LEFT);
            paint.setTextSize(defaultRenderer.getZoomRate() * defaultRenderer.getLegendTextSize());
            Paint.FontMetrics fontMetrics3 = paint.getFontMetrics();
            int iMin2 = Math.min(strArr.length, defaultRenderer.getSeriesRendererCount());
            float f19 = i11;
            float f20 = f17;
            int i19 = 0;
            while (i19 < iMin2) {
                float zoomRate2 = defaultRenderer.getZoomRate() * i();
                String strReplace2 = strArr[i19].replace(str2, str);
                float fMeasureText = paint.measureText(strReplace2);
                float zoomRate3 = defaultRenderer.getZoomRate() * i() * 2;
                float f21 = zoomRate3 + fMeasureText;
                byte b10 = this.f4863b;
                if (b10 == 0) {
                    i13 = iMin2;
                    i14 = i19;
                    f10 = f18;
                    f11 = f17;
                    str3 = str;
                    str4 = str2;
                    f12 = f16;
                    strSubstring = strReplace2;
                    fontMetrics = fontMetrics3;
                    rectangle2 = rectangle;
                    if (strArr.length == defaultRenderer.getSeriesRendererCount()) {
                        color = defaultRenderer.getSeriesRendererAt(i14).getColor();
                    } else {
                        color = -3355444;
                    }
                    paint.setColor(color);
                    e(canvas, defaultRenderer.getSeriesRendererAt(i14), f20, f19, i14, paint);
                    paint.setColor(this.f4862a);
                    if (f21 > f12) {
                        f13 = f12 - zoomRate3;
                        i15 = 0;
                        fArr = new float[0];
                        fCeil = f19;
                        while (strSubstring.length() > 0) {
                            iBreakText = paint.breakText(strSubstring, true, f13, fArr);
                            if (iBreakText == 0) {
                                iBreakText = 1;
                            }
                            String strSubstring3 = strSubstring.substring(i15, iBreakText);
                            strSubstring = strSubstring.substring(iBreakText, strSubstring.length());
                            canvas.drawText(strSubstring3, (zoomRate2 * 2.0f) + f20, fontMetrics.descent + fCeil, paint);
                            fCeil = (float) (Math.ceil(fontMetrics.descent - fontMetrics.ascent) + ((double) fCeil));
                            f13 = f13;
                            i15 = 0;
                        }
                        f19 = fCeil;
                    } else {
                        canvas.drawText(strSubstring, (zoomRate2 * 2.0f) + f20, f19 + fontMetrics.descent, paint);
                        f19 += rectangle2.height;
                    }
                } else if (b10 == 1) {
                    f14 = rectangle.width;
                    if (f21 <= f14) {
                        i13 = iMin2;
                        i14 = i19;
                        f10 = f18;
                        f11 = f17;
                        str3 = str;
                        str4 = str2;
                        f12 = f16;
                        strSubstring2 = strReplace2;
                        fontMetrics = fontMetrics3;
                        rectangle2 = rectangle;
                        float f22 = f19 + rectangle2.height;
                        if (strArr.length == defaultRenderer.getSeriesRendererCount()) {
                            color2 = defaultRenderer.getSeriesRendererAt(i14).getColor();
                        } else {
                            color2 = -3355444;
                        }
                        paint.setColor(color2);
                        e(canvas, defaultRenderer.getSeriesRendererAt(i14), f11, f22, i14, paint);
                        paint.setColor(this.f4862a);
                        f15 = f12 - zoomRate3;
                        i16 = 0;
                        fArr2 = new float[0];
                        fCeil2 = f22;
                        while (strSubstring2.length() > 0) {
                            iBreakText2 = paint.breakText(strSubstring2, true, f15, fArr2);
                            if (iBreakText2 == 0) {
                                i17 = 1;
                            } else {
                                i17 = iBreakText2;
                            }
                            String strSubstring4 = strSubstring2.substring(i16, i17);
                            strSubstring2 = strSubstring2.substring(i17, strSubstring2.length());
                            canvas.drawText(strSubstring4, (zoomRate2 * 2.0f) + f11, fontMetrics.descent + fCeil2, paint);
                            fCeil2 = (float) (Math.ceil(fontMetrics.descent - fontMetrics.ascent) + ((double) fCeil2));
                            i16 = 0;
                        }
                        f19 = fCeil2;
                        f20 = f11;
                    } else if (f20 + f14 > f18) {
                        f19 += rectangle.height;
                        float zoomRate4 = defaultRenderer.getZoomRate() * f17;
                        int i20 = iMin2;
                        if (strArr.length == defaultRenderer.getSeriesRendererCount()) {
                            color4 = defaultRenderer.getSeriesRendererAt(i19).getColor();
                        } else {
                            color4 = -3355444;
                        }
                        paint.setColor(color4);
                        i13 = i20;
                        str3 = str;
                        int i21 = i19;
                        str4 = str2;
                        fontMetrics = fontMetrics3;
                        f10 = f18;
                        f11 = f17;
                        f12 = f16;
                        rectangle2 = rectangle;
                        e(canvas, defaultRenderer.getSeriesRendererAt(i19), zoomRate4, f19, i21, paint);
                        paint.setColor(this.f4862a);
                        canvas.drawText(strReplace2, (zoomRate2 * 2.0f) + zoomRate4, f19 + fontMetrics.descent, paint);
                        f20 = zoomRate4 + rectangle2.width;
                        i14 = i21;
                    } else {
                        i13 = iMin2;
                        f10 = f18;
                        f11 = f17;
                        str3 = str;
                        str4 = str2;
                        f12 = f16;
                        fontMetrics = fontMetrics3;
                        rectangle2 = rectangle;
                        i14 = i19;
                        if (strArr.length == defaultRenderer.getSeriesRendererCount()) {
                            color3 = defaultRenderer.getSeriesRendererAt(i14).getColor();
                        } else {
                            color3 = -3355444;
                        }
                        paint.setColor(color3);
                        e(canvas, defaultRenderer.getSeriesRendererAt(i14), f20, f19, i14, paint);
                        paint.setColor(this.f4862a);
                        canvas.drawText(strReplace2, (zoomRate2 * 2.0f) + f20, f19 + fontMetrics.descent, paint);
                        f20 += rectangle2.width;
                    }
                } else if (b10 == 2) {
                    i13 = iMin2;
                    i14 = i19;
                    f10 = f18;
                    f11 = f17;
                    str3 = str;
                    str4 = str2;
                    f12 = f16;
                    strSubstring = strReplace2;
                    fontMetrics = fontMetrics3;
                    rectangle2 = rectangle;
                    if (strArr.length == defaultRenderer.getSeriesRendererCount()) {
                        color = defaultRenderer.getSeriesRendererAt(i14).getColor();
                    } else {
                        color = -3355444;
                    }
                    paint.setColor(color);
                    e(canvas, defaultRenderer.getSeriesRendererAt(i14), f20, f19, i14, paint);
                    paint.setColor(this.f4862a);
                    if (f21 > f12) {
                        f13 = f12 - zoomRate3;
                        i15 = 0;
                        fArr = new float[0];
                        fCeil = f19;
                        while (strSubstring.length() > 0) {
                            iBreakText = paint.breakText(strSubstring, true, f13, fArr);
                            if (iBreakText == 0) {
                                iBreakText = 1;
                            }
                            String strSubstring5 = strSubstring.substring(i15, iBreakText);
                            strSubstring = strSubstring.substring(iBreakText, strSubstring.length());
                            canvas.drawText(strSubstring5, (zoomRate2 * 2.0f) + f20, fontMetrics.descent + fCeil, paint);
                            fCeil = (float) (Math.ceil(fontMetrics.descent - fontMetrics.ascent) + ((double) fCeil));
                            f13 = f13;
                            i15 = 0;
                        }
                        f19 = fCeil;
                    } else {
                        canvas.drawText(strSubstring, (zoomRate2 * 2.0f) + f20, f19 + fontMetrics.descent, paint);
                        f19 += rectangle2.height;
                    }
                } else if (b10 != 3) {
                    i13 = iMin2;
                    i14 = i19;
                    f10 = f18;
                    f11 = f17;
                    str3 = str;
                    str4 = str2;
                    f12 = f16;
                    fontMetrics = fontMetrics3;
                    rectangle2 = rectangle;
                } else {
                    f14 = rectangle.width;
                    if (f21 <= f14) {
                        i13 = iMin2;
                        i14 = i19;
                        f10 = f18;
                        f11 = f17;
                        str3 = str;
                        str4 = str2;
                        f12 = f16;
                        strSubstring2 = strReplace2;
                        fontMetrics = fontMetrics3;
                        rectangle2 = rectangle;
                        float f23 = f19 + rectangle2.height;
                        if (strArr.length == defaultRenderer.getSeriesRendererCount()) {
                            color2 = defaultRenderer.getSeriesRendererAt(i14).getColor();
                        } else {
                            color2 = -3355444;
                        }
                        paint.setColor(color2);
                        e(canvas, defaultRenderer.getSeriesRendererAt(i14), f11, f23, i14, paint);
                        paint.setColor(this.f4862a);
                        f15 = f12 - zoomRate3;
                        i16 = 0;
                        fArr2 = new float[0];
                        fCeil2 = f23;
                        while (strSubstring2.length() > 0) {
                            iBreakText2 = paint.breakText(strSubstring2, true, f15, fArr2);
                            if (iBreakText2 == 0) {
                                i17 = 1;
                            } else {
                                i17 = iBreakText2;
                            }
                            String strSubstring6 = strSubstring2.substring(i16, i17);
                            strSubstring2 = strSubstring2.substring(i17, strSubstring2.length());
                            canvas.drawText(strSubstring6, (zoomRate2 * 2.0f) + f11, fontMetrics.descent + fCeil2, paint);
                            fCeil2 = (float) (Math.ceil(fontMetrics.descent - fontMetrics.ascent) + ((double) fCeil2));
                            i16 = 0;
                        }
                        f19 = fCeil2;
                        f20 = f11;
                    } else if (f20 + f14 > f18) {
                        f19 += rectangle.height;
                        float zoomRate5 = defaultRenderer.getZoomRate() * f17;
                        int i22 = iMin2;
                        if (strArr.length == defaultRenderer.getSeriesRendererCount()) {
                            color4 = defaultRenderer.getSeriesRendererAt(i19).getColor();
                        } else {
                            color4 = -3355444;
                        }
                        paint.setColor(color4);
                        i13 = i22;
                        str3 = str;
                        int i23 = i19;
                        str4 = str2;
                        fontMetrics = fontMetrics3;
                        f10 = f18;
                        f11 = f17;
                        f12 = f16;
                        rectangle2 = rectangle;
                        e(canvas, defaultRenderer.getSeriesRendererAt(i19), zoomRate5, f19, i23, paint);
                        paint.setColor(this.f4862a);
                        canvas.drawText(strReplace2, (zoomRate2 * 2.0f) + zoomRate5, f19 + fontMetrics.descent, paint);
                        f20 = zoomRate5 + rectangle2.width;
                        i14 = i23;
                    } else {
                        i13 = iMin2;
                        f10 = f18;
                        f11 = f17;
                        str3 = str;
                        str4 = str2;
                        f12 = f16;
                        fontMetrics = fontMetrics3;
                        rectangle2 = rectangle;
                        i14 = i19;
                        if (strArr.length == defaultRenderer.getSeriesRendererCount()) {
                            color3 = defaultRenderer.getSeriesRendererAt(i14).getColor();
                        } else {
                            color3 = -3355444;
                        }
                        paint.setColor(color3);
                        e(canvas, defaultRenderer.getSeriesRendererAt(i14), f20, f19, i14, paint);
                        paint.setColor(this.f4862a);
                        canvas.drawText(strReplace2, (zoomRate2 * 2.0f) + f20, f19 + fontMetrics.descent, paint);
                        f20 += rectangle2.width;
                    }
                }
                i19 = i14 + 1;
                fontMetrics3 = fontMetrics;
                rectangle = rectangle2;
                iMin2 = i13;
                str = str3;
                str2 = str4;
                f18 = f10;
                f17 = f11;
                f16 = f12;
            }
        }
        return Math.round(defaultRenderer.getZoomRate() * defaultRenderer.getLegendTextSize());
    }

    public abstract void e(Canvas canvas, SimpleSeriesRenderer simpleSeriesRenderer, float f10, float f11, int i10, Paint paint);

    /* JADX WARN: Code duplicated, block: B:43:0x0107  */
    public final Rectangle h(DefaultRenderer defaultRenderer, String[] strArr, int i10, int i11, Paint paint) {
        Rectangle rectangle;
        int iCeil;
        if (!defaultRenderer.isShowLegend()) {
            return null;
        }
        paint.setTextSize(defaultRenderer.getZoomRate() * defaultRenderer.getLegendTextSize());
        int iMin = Math.min(strArr.length, defaultRenderer.getSeriesRendererCount());
        float fMax = -1.0f;
        float fMax2 = -1.0f;
        for (int i12 = 0; i12 < iMin; i12++) {
            String strReplace = strArr[i12].replace("\n", " ");
            Paint.FontMetrics fontMetrics = paint.getFontMetrics();
            fMax = Math.max((float) Math.ceil(fontMetrics.descent - fontMetrics.ascent), fMax);
            fMax2 = Math.max(paint.measureText(strReplace), fMax2);
        }
        float zoomRate = defaultRenderer.getZoomRate() * i() * 2.0f;
        float f10 = i11;
        byte b10 = this.f4863b;
        int i13 = 2;
        int iRound = Math.round(f10 * ((b10 == 0 || b10 == 2) ? 0.9f : 0.35f));
        float f11 = i10;
        byte b11 = this.f4863b;
        int iRound2 = Math.round(f11 * ((b11 == 0 || b11 == 2) ? 0.35f : 0.9f));
        float f12 = iRound2;
        float f13 = f12 - zoomRate;
        int iCeil2 = (int) Math.ceil(zoomRate + fMax2);
        int iCeil3 = (int) Math.ceil(fMax);
        if (fMax2 > f13) {
            this.f4864c = new Rectangle(iRound2, Math.min(iCeil3 * ((int) Math.ceil(fMax2 / f13)) * iMin, iRound));
        } else {
            byte b12 = this.f4863b;
            if (b12 == 0) {
                rectangle = new Rectangle(iCeil2, Math.min(iCeil3 * iMin, iRound));
                this.f4864c = rectangle;
            } else {
                if (b12 != 1) {
                    if (b12 == 2) {
                        rectangle = new Rectangle(iCeil2, Math.min(iCeil3 * iMin, iRound));
                    } else if (b12 != 3) {
                        return null;
                    }
                    this.f4864c = rectangle;
                }
                if (iMin > ((int) (f12 / iCeil2))) {
                    float f14 = iMin;
                    while (true) {
                        iCeil = (int) Math.ceil(f14 / i13);
                        if (iCeil * iCeil2 <= iRound2) {
                            break;
                        }
                        i13++;
                    }
                    int i14 = iMin - ((iMin / iCeil) * iCeil);
                    while (true) {
                        int i15 = iCeil - 1;
                        if (i14 >= i15 || ((int) Math.ceil(f14 / i15)) != i13) {
                            break;
                        }
                        i14 = i13 - 1;
                        iCeil = i15;
                    }
                    rectangle = new Rectangle(iCeil2 * iCeil, Math.min(iCeil3 * i13, iRound));
                    this.f4864c = rectangle;
                } else {
                    this.f4864c = new Rectangle(iCeil2 * iMin, iCeil3);
                }
            }
        }
        return this.f4864c;
    }

    public abstract int i();

    public abstract void l(float f10);
}
