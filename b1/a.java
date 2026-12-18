package b1;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.Shader;
import androidx.appcompat.widget.wps.java.awt.Dimension;
import androidx.appcompat.widget.wps.pg.control.Presentation;
import androidx.appcompat.widget.wps.system.g;
import p1.d;
import p1.e;

/* JADX INFO: loaded from: classes.dex */
public final class a {
    public static boolean a(Canvas canvas, g gVar, int i10, p1.b bVar, Rect rect, float f10) {
        return b(canvas, gVar, i10, bVar, rect, f10, c.f4683c.a());
    }

    public static boolean b(Canvas canvas, g gVar, int i10, p1.b bVar, Rect rect, float f10, Paint paint) {
        float f11;
        float f12;
        float f13;
        float f14;
        if (bVar == null) {
            return false;
        }
        canvas.save();
        if (bVar.f15136a && gVar != null && (gVar.getView() instanceof Presentation)) {
            canvas.clipRect(rect);
            canvas.rotate(0.0f);
            Dimension dimension = ((Presentation) gVar.getView()).getPGModel().f4841c;
            rect.set(0, 0, (int) (dimension.width * f10), (int) (dimension.height * f10));
        }
        switch (bVar.f15138c) {
            case 0:
                int color = paint.getColor();
                paint.setColor(bVar.d);
                canvas.drawRect(rect, paint);
                paint.setColor(color);
                break;
            case 1:
            case 2:
            case 4:
            case 5:
            case 6:
            case 7:
                c(canvas, gVar, i10, bVar, rect, f10, null, paint);
                break;
            case 3:
                float f15 = rect.left;
                float f16 = rect.top;
                float fWidth = rect.width();
                float fHeight = rect.height();
                v1.c cVar = bVar.f15137b;
                if (cVar != null) {
                    float f17 = cVar.f16812a;
                    float f18 = (f17 * fWidth) + f15;
                    float f19 = cVar.f16814c;
                    float f20 = (f19 * fHeight) + f16;
                    float f21 = ((1.0f - f17) - cVar.f16813b) * fWidth;
                    float f22 = ((1.0f - f19) - cVar.d) * fHeight;
                    f14 = f18;
                    f11 = f20;
                    f12 = f22;
                    f13 = f21;
                } else {
                    f11 = f16;
                    f12 = fHeight;
                    f13 = fWidth;
                    f14 = f15;
                }
                u1.c.f16393c.f(canvas, gVar, i10, bVar.a(gVar), f14, f11, f10, f13, f12, null);
                break;
            default:
                canvas.restore();
                return false;
        }
        canvas.restore();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0108  */
    /* JADX WARN: Code duplicated, block: B:39:0x010b  */
    /* JADX WARN: Code duplicated, block: B:41:0x0115  */
    public static void c(Canvas canvas, g gVar, int i10, p1.b bVar, Rect rect, float f10, Path path, Paint paint) {
        float f11;
        p1.a aVar = bVar.f15140f;
        if (aVar != null) {
            boolean z10 = aVar instanceof d;
            if (z10) {
                float strokeWidth = paint.getStrokeWidth();
                if (Math.abs(rect.left - rect.right) <= strokeWidth) {
                    float f12 = strokeWidth / 2.0f;
                    rect.set(Math.round(rect.left - f12), Math.round(rect.top), Math.round(rect.right + f12), Math.round(rect.bottom));
                } else if (Math.abs(rect.top - rect.bottom) <= strokeWidth) {
                    float f13 = strokeWidth / 2.0f;
                    rect.set(Math.round(rect.left), Math.round(rect.top - f13), Math.round(rect.right), Math.round(rect.bottom + f13));
                }
            }
            Shader shaderA = aVar.f15135b;
            if (shaderA == null) {
                float f14 = 1.0f / f10;
                shaderA = aVar.a(gVar, i10, new Rect(Math.round(rect.left * f14), Math.round(rect.top * f14), Math.round(rect.right * f14), Math.round(rect.bottom * f14)));
                if (shaderA == null) {
                    return;
                }
            }
            Matrix matrix = new Matrix();
            float fWidth = rect.left;
            float fHeight = rect.top;
            if (aVar instanceof p1.g) {
                p1.g gVar2 = (p1.g) aVar;
                fWidth += gVar2.f15150g * f10;
                fHeight += gVar2.f15151h * f10;
                matrix.postScale(f10, f10);
            } else if (!(aVar instanceof e)) {
                if (z10) {
                    d dVar = (d) aVar;
                    float f15 = -0.5f;
                    if (((int) dVar.f15143f) == 90) {
                        int i11 = dVar.f15142e;
                        if (i11 != -50) {
                            if (i11 != 0) {
                                if (i11 == 50) {
                                    f11 = -0.5f;
                                } else if (i11 == 100) {
                                    f11 = 0.0f;
                                    f15 = 0.0f;
                                }
                            }
                            f11 = 1.0f;
                            f15 = 1.0f;
                        } else {
                            f11 = 0.5f;
                            f15 = 0.5f;
                        }
                    } else {
                        int i12 = dVar.f15142e;
                        if (i12 != -50) {
                            if (i12 != 0) {
                                if (i12 == 50) {
                                    f11 = 0.5f;
                                    f15 = 0.5f;
                                } else if (i12 == 100) {
                                    f11 = 0.0f;
                                    f15 = 0.0f;
                                }
                            }
                            f11 = 1.0f;
                            f15 = 1.0f;
                        } else {
                            f11 = -0.5f;
                        }
                    }
                    fWidth = (f11 * rect.width()) + fWidth;
                    fHeight = (f15 * rect.height()) + fHeight;
                }
                matrix.postScale(rect.width() / 100.0f, rect.height() / 100.0f);
            }
            matrix.postTranslate(fWidth, fHeight);
            shaderA.setLocalMatrix(matrix);
            paint.setShader(shaderA);
            paint.setAlpha(aVar.f15134a);
            if (path != null) {
                canvas.drawPath(path, paint);
            } else {
                canvas.drawRect(rect, paint);
            }
            paint.setShader(null);
        }
    }

    public static void d(Canvas canvas, g gVar, int i10, w1.b bVar, Rect rect, float f10) {
        try {
            if (bVar.m()) {
                Paint paintA = c.f4683c.a();
                paintA.setStyle(Paint.Style.STROKE);
                paintA.setStrokeWidth(bVar.f17405i.f15680a * f10);
                b(canvas, gVar, i10, bVar.f17405i.f15682b, rect, f10, paintA);
            }
            p1.b bVar2 = bVar.f17400c;
            if (bVar2 != null) {
                a(canvas, gVar, i10, bVar2, rect, f10);
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    public static void e(Canvas canvas, g gVar, int i10, p1.b bVar, Rect rect, float f10, Path path, Paint paint) {
        float f11;
        float f12;
        float f13;
        float f14;
        if (bVar == null) {
            return;
        }
        canvas.save();
        if (bVar.f15136a && gVar != null && (gVar.getView() instanceof Presentation)) {
            canvas.clipRect(rect);
            canvas.rotate(0.0f);
            Dimension dimension = ((Presentation) gVar.getView()).getPGModel().f4841c;
            rect.set(0, 0, (int) (dimension.width * f10), (int) (dimension.height * f10));
        }
        switch (bVar.f15138c) {
            case 0:
                paint.setColor(bVar.d);
                canvas.drawPath(path, paint);
                break;
            case 1:
            case 2:
            case 4:
            case 5:
            case 6:
            case 7:
                c(canvas, gVar, i10, bVar, rect, f10, path, paint);
                break;
            case 3:
                canvas.clipPath(path);
                float f15 = rect.left;
                float f16 = rect.top;
                float fWidth = rect.width();
                float fHeight = rect.height();
                v1.c cVar = bVar.f15137b;
                if (cVar != null) {
                    float f17 = cVar.f16812a;
                    float f18 = (f17 * fWidth) + f15;
                    float f19 = cVar.f16814c;
                    float f20 = (f19 * fHeight) + f16;
                    float f21 = ((1.0f - f17) - cVar.f16813b) * fWidth;
                    float f22 = ((1.0f - f19) - cVar.d) * fHeight;
                    f14 = f18;
                    f12 = f20;
                    f11 = f22;
                    f13 = f21;
                } else {
                    f11 = fHeight;
                    f12 = f16;
                    f13 = fWidth;
                    f14 = f15;
                }
                u1.c.f16393c.f(canvas, gVar, i10, bVar.a(gVar), f14, f12, f10, f13, f11, null);
                break;
        }
        canvas.restore();
    }
}
