package h1;

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import androidx.appcompat.widget.wps.system.g;
import r1.c;
import w1.e;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Rect f11733a = new Rect();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final RectF f11734b = new RectF();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Path f11735c = new Path();
    public static final a d = new a();

    public static void a(Canvas canvas, g gVar, int i10, e eVar, Rect rect, float f10) {
        int i11 = eVar.f17411k;
        RectF rectF = f11734b;
        Path path = f11735c;
        if (i11 == 176) {
            float fMin = Math.min(rect.width(), rect.height()) * 0.18f;
            path.reset();
            rectF.set(rect.left, rect.top, rect.right, rect.bottom);
            path.addRoundRect(rectF, new float[]{fMin, fMin, fMin, fMin, fMin, fMin, fMin, fMin}, Path.Direction.CW);
            c1.a.f4819c.getClass();
            c1.a.c(canvas, gVar, i10, eVar, path, rect, f10);
        }
        if (i11 == 177) {
            float fHeight = rect.height() * 0.2f;
            path.reset();
            path.moveTo(rect.left, rect.top);
            path.lineTo(rect.right, rect.top);
            path.lineTo(rect.right, rect.bottom - fHeight);
            path.lineTo(rect.exactCenterX(), rect.bottom);
            path.lineTo(rect.left, rect.bottom - fHeight);
            path.close();
            c1.a.f4819c.getClass();
            c1.a.c(canvas, gVar, i10, eVar, path, rect, f10);
            return;
        }
        switch (i11) {
            case 109:
                path.reset();
                path.addRect(rect.left, rect.top, rect.right, rect.bottom, Path.Direction.CW);
                c1.a.f4819c.getClass();
                c1.a.c(canvas, gVar, i10, eVar, path, rect, f10);
                break;
            case 110:
                path.reset();
                path.moveTo(rect.exactCenterX(), rect.top);
                path.lineTo(rect.right, rect.exactCenterY());
                path.lineTo(rect.exactCenterX(), rect.bottom);
                path.lineTo(rect.left, rect.exactCenterY());
                path.close();
                c1.a.f4819c.getClass();
                c1.a.c(canvas, gVar, i10, eVar, path, rect, f10);
                break;
            case 111:
                float fWidth = rect.width() * 0.2f;
                path.reset();
                path.moveTo(rect.left + fWidth, rect.top);
                path.lineTo(rect.right, rect.top);
                path.lineTo(rect.right - fWidth, rect.bottom);
                path.lineTo(rect.left, rect.bottom);
                path.close();
                c1.a.f4819c.getClass();
                c1.a.c(canvas, gVar, i10, eVar, path, rect, f10);
                break;
            case ShapeTypes.BORDER_CALLOUT_2 /* 112 */:
                float fWidth2 = rect.width() * 0.125f;
                path.reset();
                path.addRect(rect.left, rect.top, rect.right, rect.bottom, Path.Direction.CW);
                path.moveTo(rect.left + fWidth2, rect.top);
                path.lineTo(rect.left + fWidth2, rect.bottom);
                path.moveTo(rect.right - fWidth2, rect.top);
                path.lineTo(rect.right - fWidth2, rect.bottom);
                c1.a.f4819c.getClass();
                c1.a.c(canvas, gVar, i10, eVar, path, rect, f10);
                break;
            case ShapeTypes.BORDER_CALLOUT_3 /* 113 */:
                float fWidth3 = rect.width() * 0.125f;
                float fHeight2 = rect.height() * 0.125f;
                path.reset();
                path.addRect(rect.left, rect.top, rect.right, rect.bottom, Path.Direction.CW);
                path.moveTo(rect.left + fWidth3, rect.top);
                path.lineTo(rect.left + fWidth3, rect.bottom);
                path.moveTo(rect.left, rect.top + fHeight2);
                path.lineTo(rect.right, rect.top + fHeight2);
                c1.a.f4819c.getClass();
                c1.a.c(canvas, gVar, i10, eVar, path, rect, f10);
                break;
            case ShapeTypes.ACCENT_BORDER_CALLOUT_1 /* 114 */:
                b(canvas, gVar, i10, eVar, rect, f10);
                break;
            case ShapeTypes.ACCENT_BORDER_CALLOUT_2 /* 115 */:
                int iWidth = (int) (((double) rect.width()) * 0.137d);
                int iHeight = (int) (((double) rect.height()) * 0.167d);
                int i12 = rect.left + iWidth;
                int i13 = rect.top;
                int i14 = rect.right;
                int i15 = rect.bottom - iHeight;
                Rect rect2 = f11733a;
                rect2.set(i12, i13, i14, i15);
                b(canvas, gVar, i10, eVar, rect2, f10);
                int i16 = iWidth / 2;
                int i17 = iHeight / 2;
                rect2.set(rect.left + i16, rect.top + i17, rect.right - i16, rect.bottom - i17);
                b(canvas, gVar, i10, eVar, rect2, f10);
                rect2.set(rect.left, rect.top + iHeight, rect.right - iWidth, rect.bottom);
                b(canvas, gVar, i10, eVar, rect2, f10);
                break;
            case ShapeTypes.ACCENT_BORDER_CALLOUT_3 /* 116 */:
                float fWidth4 = rect.width() * 0.16f;
                float fHeight3 = rect.height() * 0.5f;
                path.reset();
                rectF.set(rect.left, rect.top, rect.right, rect.bottom);
                path.addRoundRect(rectF, new float[]{fWidth4, fHeight3, fWidth4, fHeight3, fWidth4, fHeight3, fWidth4, fHeight3}, Path.Direction.CW);
                c1.a.f4819c.getClass();
                c1.a.c(canvas, gVar, i10, eVar, path, rect, f10);
                break;
            case ShapeTypes.WEDGE_RECT_CALLOUT /* 117 */:
                float fWidth5 = rect.width() * 0.2f;
                path.reset();
                path.moveTo(rect.left + fWidth5, rect.top);
                path.lineTo(rect.right - fWidth5, rect.top);
                path.lineTo(rect.right, rect.exactCenterY());
                path.lineTo(rect.right - fWidth5, rect.bottom);
                path.lineTo(rect.left + fWidth5, rect.bottom);
                path.lineTo(rect.left, rect.exactCenterY());
                path.close();
                c1.a.f4819c.getClass();
                c1.a.c(canvas, gVar, i10, eVar, path, rect, f10);
                break;
            case ShapeTypes.WEDGE_ROUND_RECT_CALLOUT /* 118 */:
                float fHeight4 = rect.height() * 0.2f;
                path.reset();
                path.moveTo(rect.left, rect.top + fHeight4);
                path.lineTo(rect.right, rect.top);
                path.lineTo(rect.right, rect.bottom);
                path.lineTo(rect.left, rect.bottom);
                path.close();
                c1.a.f4819c.getClass();
                c1.a.c(canvas, gVar, i10, eVar, path, rect, f10);
                break;
            case ShapeTypes.WEDGE_ELLIPSE_CALLOUT /* 119 */:
                float fWidth6 = rect.width() * 0.2f;
                path.reset();
                path.moveTo(rect.left, rect.top);
                path.lineTo(rect.right, rect.top);
                path.lineTo(rect.right - fWidth6, rect.bottom);
                path.lineTo(rect.left + fWidth6, rect.bottom);
                path.close();
                c1.a.f4819c.getClass();
                c1.a.c(canvas, gVar, i10, eVar, path, rect, f10);
                break;
            case ShapeTypes.CLOUD_CALLOUT /* 120 */:
                path.reset();
                rectF.set(rect.left, rect.top, rect.right, rect.bottom);
                path.addOval(rectF, Path.Direction.CW);
                c1.a.f4819c.getClass();
                c1.a.c(canvas, gVar, i10, eVar, path, rect, f10);
                break;
            case ShapeTypes.CLOUD /* 121 */:
                float fWidth7 = rect.width() * 0.2f;
                float fHeight5 = rect.height() * 0.2f;
                path.reset();
                path.moveTo(rect.left + fWidth7, rect.top);
                path.lineTo(rect.right, rect.top);
                path.lineTo(rect.right, rect.bottom);
                path.lineTo(rect.left, rect.bottom);
                path.lineTo(rect.left, rect.top + fHeight5);
                path.close();
                c1.a.f4819c.getClass();
                c1.a.c(canvas, gVar, i10, eVar, path, rect, f10);
                break;
            case ShapeTypes.RIBBON /* 122 */:
                float fHeight6 = rect.height() * 0.1f;
                path.reset();
                float f11 = fHeight6 * 2.0f;
                rectF.set(rect.left, rect.top, rect.exactCenterX(), rect.top + f11);
                path.arcTo(rectF, 180.0f, -180.0f);
                float fExactCenterX = rect.exactCenterX();
                float f12 = rect.top;
                rectF.set(fExactCenterX, f12, rect.right, f12 + f11);
                path.arcTo(rectF, 180.0f, 180.0f);
                float fExactCenterX2 = rect.exactCenterX();
                float f13 = rect.bottom;
                rectF.set(fExactCenterX2, f13 - f11, rect.right, f13);
                path.arcTo(rectF, 0.0f, -180.0f);
                rectF.set(rect.left, rect.bottom - f11, rect.exactCenterX(), rect.bottom);
                path.arcTo(rectF, 0.0f, 180.0f);
                path.close();
                c1.a.f4819c.getClass();
                c1.a.c(canvas, gVar, i10, eVar, path, rect, f10);
                break;
            case ShapeTypes.RIBBON_2 /* 123 */:
                float fSqrt = (((float) Math.sqrt(2.0d)) * rect.width()) / 4.0f;
                float fSqrt2 = (((float) Math.sqrt(2.0d)) * rect.height()) / 4.0f;
                float fExactCenterX3 = rect.exactCenterX();
                float fExactCenterY = rect.exactCenterY();
                path.reset();
                rectF.set(rect.left, rect.top, rect.right, rect.bottom);
                path.addOval(rectF, Path.Direction.CW);
                float f14 = fExactCenterX3 - fSqrt;
                float f15 = fExactCenterY - fSqrt2;
                path.moveTo(f14, f15);
                float f16 = fExactCenterX3 + fSqrt;
                float f17 = fExactCenterY + fSqrt2;
                path.lineTo(f16, f17);
                path.moveTo(f16, f15);
                path.lineTo(f14, f17);
                c1.a.f4819c.getClass();
                c1.a.c(canvas, gVar, i10, eVar, path, rect, f10);
                break;
            case ShapeTypes.ELLIPSE_RIBBON /* 124 */:
                path.reset();
                rectF.set(rect.left, rect.top, rect.right, rect.bottom);
                path.addOval(rectF, Path.Direction.CW);
                path.moveTo(rect.exactCenterX(), rect.top);
                path.lineTo(rect.exactCenterX(), rect.bottom);
                path.moveTo(rect.left, rect.exactCenterY());
                path.lineTo(rect.right, rect.exactCenterY());
                c1.a.f4819c.getClass();
                c1.a.c(canvas, gVar, i10, eVar, path, rect, f10);
                break;
            case ShapeTypes.ELLIPSE_RIBBON_2 /* 125 */:
                path.reset();
                path.moveTo(rect.left, rect.top);
                path.lineTo(rect.right, rect.top);
                path.lineTo(rect.exactCenterX(), rect.exactCenterY());
                path.lineTo(rect.right, rect.bottom);
                path.lineTo(rect.left, rect.bottom);
                path.lineTo(rect.exactCenterX(), rect.exactCenterY());
                path.close();
                c1.a.f4819c.getClass();
                c1.a.c(canvas, gVar, i10, eVar, path, rect, f10);
                break;
            case ShapeTypes.LEFT_RIGHT_RIBBON /* 126 */:
                path.reset();
                path.moveTo(rect.exactCenterX(), rect.top);
                path.lineTo(rect.right, rect.exactCenterY());
                path.lineTo(rect.exactCenterX(), rect.bottom);
                path.lineTo(rect.left, rect.exactCenterY());
                path.close();
                path.moveTo(rect.left, rect.exactCenterY());
                path.lineTo(rect.right, rect.exactCenterY());
                c1.a.f4819c.getClass();
                c1.a.c(canvas, gVar, i10, eVar, path, rect, f10);
                break;
            case ShapeTypes.VERTICAL_SCROLL /* 127 */:
                path.reset();
                path.moveTo(rect.exactCenterX(), rect.top);
                path.lineTo(rect.right, rect.bottom);
                path.lineTo(rect.left, rect.bottom);
                path.close();
                c1.a.f4819c.getClass();
                c1.a.c(canvas, gVar, i10, eVar, path, rect, f10);
                break;
            case 128:
                path.reset();
                path.moveTo(rect.left, rect.top);
                path.lineTo(rect.right, rect.top);
                path.lineTo(rect.exactCenterX(), rect.bottom);
                path.close();
                c1.a.f4819c.getClass();
                c1.a.c(canvas, gVar, i10, eVar, path, rect, f10);
                break;
            default:
                switch (i11) {
                    case ShapeTypes.DOUBLE_WAVE /* 130 */:
                        float fWidth8 = rect.width() * 0.16f;
                        path.reset();
                        float f18 = rect.right;
                        rectF.set(f18 - fWidth8, rect.top, f18 + fWidth8, rect.bottom);
                        path.arcTo(rectF, 90.0f, 180.0f);
                        float f19 = rect.left;
                        rectF.set(f19, rect.top, (fWidth8 * 2.0f) + f19, rect.bottom);
                        path.arcTo(rectF, 270.0f, -180.0f);
                        path.close();
                        c1.a.f4819c.getClass();
                        c1.a.c(canvas, gVar, i10, eVar, path, rect, f10);
                        break;
                    case ShapeTypes.PLUS /* 131 */:
                        float fWidth9 = rect.width() * 0.15f;
                        float fHeight7 = rect.height() * 0.15f;
                        path.reset();
                        rectF.set(rect.left, rect.top, rect.right, rect.bottom);
                        path.addOval(rectF, Path.Direction.CW);
                        c1.a.f4819c.getClass();
                        c1.a.c(canvas, gVar, i10, eVar, path, rect, f10);
                        boolean zM = eVar.m();
                        path.reset();
                        path.moveTo(rect.exactCenterX(), rect.bottom - fHeight7);
                        path.lineTo(rect.right, rect.bottom - fHeight7);
                        path.lineTo(rect.right, rect.bottom);
                        path.moveTo(rect.exactCenterX(), rect.bottom);
                        path.close();
                        c1.a.c(canvas, gVar, i10, eVar, path, rect, f10);
                        if (zM && eVar.f17405i == null) {
                            eVar.f17405i = new c();
                        }
                        path.reset();
                        path.moveTo(rect.right - fWidth9, rect.bottom - fHeight7);
                        path.lineTo(rect.right, rect.bottom - fHeight7);
                        path.lineTo(rect.right, rect.bottom);
                        path.lineTo(rect.exactCenterX(), rect.bottom);
                        c1.a.c(canvas, gVar, i10, eVar, path, rect, f10);
                        break;
                    case ShapeTypes.FLOW_CHART_PROCESS /* 132 */:
                        float fHeight8 = rect.height() * 0.32f;
                        path.reset();
                        float f20 = rect.left;
                        float f21 = rect.top;
                        rectF.set(f20, f21, rect.right, f21 + fHeight8);
                        path.addOval(rectF, Path.Direction.CW);
                        float f22 = rect.left;
                        float f23 = rect.bottom;
                        rectF.set(f22, f23 - fHeight8, rect.right, f23);
                        path.arcTo(rectF, 0.0f, 180.0f);
                        float f24 = rect.left;
                        float f25 = rect.top;
                        rectF.set(f24, f25, rect.right, fHeight8 + f25);
                        path.arcTo(rectF, 180.0f, -180.0f);
                        path.close();
                        c1.a.f4819c.getClass();
                        c1.a.c(canvas, gVar, i10, eVar, path, rect, f10);
                        break;
                    case ShapeTypes.FLOW_CHART_DECISION /* 133 */:
                        float fWidth10 = rect.width() * 0.34f;
                        path.reset();
                        float f26 = rect.right;
                        rectF.set(f26 - fWidth10, rect.top, f26, rect.bottom);
                        path.addOval(rectF, Path.Direction.CW);
                        path.moveTo(rect.right - (fWidth10 / 2.0f), rect.bottom);
                        float f27 = rect.right;
                        rectF.set(f27 - fWidth10, rect.top, f27, rect.bottom);
                        path.arcTo(rectF, 90.0f, 180.0f);
                        float f28 = rect.left;
                        rectF.set(f28, rect.top, fWidth10 + f28, rect.bottom);
                        path.arcTo(rectF, 270.0f, -180.0f);
                        path.close();
                        c1.a.f4819c.getClass();
                        c1.a.c(canvas, gVar, i10, eVar, path, rect, f10);
                        break;
                    case ShapeTypes.FLOW_CHART_INPUT_OUTPUT /* 134 */:
                        float fWidth11 = rect.width() * 0.16f;
                        path.reset();
                        path.moveTo(rect.left, rect.exactCenterY());
                        path.lineTo(rect.left + fWidth11, rect.top);
                        float f29 = rect.right;
                        rectF.set(f29 - (2.0f * fWidth11), rect.top, f29, rect.bottom);
                        path.arcTo(rectF, 270.0f, 180.0f);
                        path.lineTo(rect.left + fWidth11, rect.bottom);
                        path.close();
                        c1.a.f4819c.getClass();
                        c1.a.c(canvas, gVar, i10, eVar, path, rect, f10);
                        break;
                    case ShapeTypes.FLOW_CHART_PREDEFINED_PROCESS /* 135 */:
                        path.reset();
                        path.moveTo(rect.left, rect.top);
                        rectF.set(rect.left, rect.top, rect.right, rect.bottom);
                        path.arcTo(rectF, 270.0f, 180.0f);
                        path.lineTo(rect.left, rect.bottom);
                        path.close();
                        c1.a.f4819c.getClass();
                        c1.a.c(canvas, gVar, i10, eVar, path, rect, f10);
                        break;
                }
                break;
        }
    }

    public static void b(Canvas canvas, g gVar, int i10, e eVar, Rect rect, float f10) {
        float fHeight = rect.height() * 0.2f;
        float fHeight2 = rect.height() * 0.07f;
        Path path = f11735c;
        path.reset();
        path.moveTo(rect.left, rect.top);
        path.lineTo(rect.right, rect.top);
        RectF rectF = f11734b;
        float f11 = fHeight2 * 2.0f;
        rectF.set(rect.exactCenterX(), rect.bottom - fHeight, (rect.width() / 2.0f) + rect.right, (rect.bottom + fHeight) - f11);
        path.arcTo(rectF, 270.0f, -90.0f);
        rectF.set(rect.left, rect.bottom - f11, rect.exactCenterX(), rect.bottom);
        path.arcTo(rectF, 0.0f, 180.0f);
        path.close();
        c1.a.f4819c.getClass();
        eVar.getClass();
        c1.a.c(canvas, gVar, i10, eVar, path, rect, f10);
    }
}
