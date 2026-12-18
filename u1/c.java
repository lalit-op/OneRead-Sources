package u1;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.FunctionEval;
import androidx.appcompat.widget.wps.system.g;
import java.io.FileInputStream;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final c f16393c = new c();
    public static final int d = 3;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f16394e = 1048576;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Paint f16395a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f16396b;

    public c() {
        Paint paint = new Paint();
        this.f16395a = paint;
        this.f16396b = true;
        paint.setAntiAlias(true);
    }

    public static void a(Paint paint, v1.b bVar) {
        if (bVar != null) {
            ColorMatrix colorMatrix = new ColorMatrix();
            Float f10 = bVar.f16808c;
            if (f10 != null) {
                float fFloatValue = f10.floatValue() * (-256.0f);
                colorMatrix.set(new float[]{79.0016f, 156.0064f, 20.992f, 0.0f, fFloatValue, 79.0016f, 156.0064f, 20.992f, 0.0f, fFloatValue, 79.0016f, 156.0064f, 20.992f, 0.0f, fFloatValue, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f});
            } else {
                Boolean bool = bVar.f16807b;
                if (bool != null && bool.booleanValue()) {
                    colorMatrix.set(new float[]{0.3086f, 0.6094f, 0.082f, 0.0f, 0.0f, 0.3086f, 0.6094f, 0.082f, 0.0f, 0.0f, 0.3086f, 0.6094f, 0.082f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f});
                }
            }
            Float f11 = bVar.d;
            Float f12 = bVar.f16809e;
            if (f11 != null && f12 != null) {
                ColorMatrix colorMatrix2 = new ColorMatrix();
                float fIntValue = f11.intValue();
                float fFloatValue2 = f12.floatValue();
                colorMatrix2.set(new float[]{fFloatValue2, 0.0f, 0.0f, 0.0f, fIntValue, 0.0f, fFloatValue2, 0.0f, 0.0f, fIntValue, 0.0f, 0.0f, fFloatValue2, 0.0f, fIntValue, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f});
                colorMatrix.preConcat(colorMatrix2);
            } else if (f11 != null) {
                ColorMatrix colorMatrix3 = new ColorMatrix();
                float fIntValue2 = f11.intValue();
                colorMatrix3.set(new float[]{1.0f, 0.0f, 0.0f, 0.0f, fIntValue2, 0.0f, 1.0f, 0.0f, 0.0f, fIntValue2, 0.0f, 0.0f, 1.0f, 0.0f, fIntValue2, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f});
                colorMatrix.preConcat(colorMatrix3);
            } else if (f12 != null) {
                ColorMatrix colorMatrix4 = new ColorMatrix();
                float fFloatValue3 = f12.floatValue();
                float f13 = (1.0f - fFloatValue3) * 128.0f;
                colorMatrix4.set(new float[]{fFloatValue3, 0.0f, 0.0f, 0.0f, f13, 0.0f, fFloatValue3, 0.0f, 0.0f, f13, 0.0f, 0.0f, fFloatValue3, 0.0f, f13, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f});
                colorMatrix.preConcat(colorMatrix4);
            }
            paint.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
        }
    }

    public static Bitmap b(int i10, Bitmap bitmap) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int[] iArr = new int[width * height];
        bitmap.getPixels(iArr, 0, width, 0, 0, width, height);
        for (int i11 = 0; i11 < height; i11++) {
            for (int i12 = 0; i12 < width; i12++) {
                int i13 = (i11 * width) + i12;
                int i14 = iArr[i13];
                int i15 = (i14 >> 16) & FunctionEval.FunctionID.EXTERNAL_FUNC;
                int i16 = (i14 >> 8) & FunctionEval.FunctionID.EXTERNAL_FUNC;
                int i17 = i14 & FunctionEval.FunctionID.EXTERNAL_FUNC;
                int i18 = (i10 >> 16) & FunctionEval.FunctionID.EXTERNAL_FUNC;
                int i19 = (i10 >> 8) & FunctionEval.FunctionID.EXTERNAL_FUNC;
                int i20 = i10 & FunctionEval.FunctionID.EXTERNAL_FUNC;
                if (Math.abs(i18 - i15) <= 10 && Math.abs(i19 - i16) <= 10 && Math.abs(i20 - i17) <= 10) {
                    iArr[i13] = 0;
                }
            }
        }
        return Bitmap.createBitmap(iArr, width, height, Bitmap.Config.ARGB_4444);
    }

    public final void c(Canvas canvas, float f10, float f11, float f12, float f13, Bitmap bitmap, v1.a aVar) {
        if (aVar != null) {
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            float f14 = width;
            int i10 = (int) (aVar.f16803a * f14);
            float f15 = height;
            int i11 = (int) (aVar.f16804b * f15);
            int i12 = (int) ((1.0f - aVar.f16805c) * f14);
            int i13 = (int) ((1.0f - aVar.d) * f15);
            Rect rect = new Rect(i10, i11, i12, i13);
            if (i10 < 0) {
                i10 = 0;
            }
            if (i11 < 0) {
                i11 = 0;
            }
            if (i12 < width) {
                width = i12;
            }
            if (i13 < height) {
                height = i13;
            }
            Rect rect2 = new Rect(i10, i11, width, height);
            canvas.save();
            Matrix matrix = new Matrix();
            float fWidth = f12 / rect.width();
            float fHeight = f13 / rect.height();
            matrix.postScale(fWidth, fHeight);
            float f16 = rect.left * fWidth;
            float f17 = rect.top * fHeight;
            matrix.postTranslate(f10 - f16, f11 - f17);
            if (f16 >= 0.0f) {
                f16 = 0.0f;
            }
            if (f17 >= 0.0f) {
                f17 = 0.0f;
            }
            float f18 = f10 - f16;
            float f19 = f11 - f17;
            canvas.clipRect(f18, f19, (rect2.width() * fWidth) + f18, (rect2.height() * fHeight) + f19);
            canvas.drawBitmap(bitmap, matrix, this.f16395a);
            canvas.restore();
        }
    }

    /* JADX WARN: Code duplicated, block: B:109:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:111:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:113:0x0204 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:114:0x0206  */
    /* JADX WARN: Code duplicated, block: B:115:0x0210  */
    public final String d(Canvas canvas, g gVar, int i10, String str, byte b10, BitmapFactory.Options options, float f10, float f11, float f12, float f13, float f14, v1.b bVar) {
        Bitmap bitmapDecodeStream;
        int iRound;
        int iRound2;
        boolean z10;
        Paint paint;
        Integer num;
        Integer num2;
        Bitmap bitmapB;
        BitmapFactory.Options options2 = options;
        boolean z11 = gVar instanceof j3.b;
        Paint paint2 = this.f16395a;
        if (z11 || (gVar instanceof k2.a)) {
            ColorMatrixColorFilter colorMatrixColorFilter = b1.c.f4682b;
            paint2.setColorFilter(null);
        } else {
            b1.c.b(paint2);
        }
        try {
            try {
                try {
                    synchronized (gVar.c().g()) {
                        try {
                            bitmapDecodeStream = (Bitmap) e.f16400g.get(str);
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                    if (bitmapDecodeStream == null) {
                        try {
                            if (!this.f16396b) {
                                return null;
                            }
                            e eVarG = gVar.c().g();
                            eVarG.f();
                            if (eVarG.f16404e.c(str)) {
                                try {
                                    gVar.c().g().e(i10, str);
                                    return null;
                                } catch (OutOfMemoryError unused) {
                                    gVar.c().g().getClass();
                                    if (e.f16400g.size() > 0) {
                                        gVar.c().g().g();
                                        return d(canvas, gVar, i10, str, b10, options, f10, f11, f12, f13, f14, bVar);
                                    }
                                    if (options2 == null) {
                                        BitmapFactory.Options options3 = new BitmapFactory.Options();
                                        options3.inSampleSize = 2;
                                        options2 = options3;
                                    } else {
                                        options2.inSampleSize *= 2;
                                    }
                                    return d(canvas, gVar, i10, str, b10, options2, f10, f11, f12, f13, f14, bVar);
                                }
                            }
                            if (b10 == 3 || b10 == 2) {
                                if (gVar.o()) {
                                    gVar.c().a().getClass();
                                }
                                int i11 = (int) (f13 / f12);
                                int i12 = (int) (f14 / f12);
                                int i13 = i11 * i12;
                                int i14 = f16394e;
                                if (i13 < i14) {
                                    double dSqrt = Math.sqrt(i14 / i13);
                                    double d10 = d;
                                    if (dSqrt > d10) {
                                        dSqrt = d10;
                                    }
                                    iRound = (int) Math.round(((double) i11) * dSqrt);
                                    iRound2 = (int) Math.round(((double) i12) * dSqrt);
                                } else {
                                    iRound = i11;
                                    iRound2 = i12;
                                }
                                String strH = gVar.c().g().h(i10, b10, str, iRound, iRound2, gVar.o());
                                if (gVar.o()) {
                                    gVar.c().a().getClass();
                                    gVar.h(-268435456, null);
                                }
                                return strH;
                            }
                            try {
                                bitmapDecodeStream = BitmapFactory.decodeStream(new FileInputStream(str), null, options2);
                                if (bitmapDecodeStream == null) {
                                    if (gVar.o()) {
                                        gVar.c().a().getClass();
                                    }
                                    String str2 = (b10 == 5 || b10 == 6) ? "Fail" : null;
                                    if (gVar.o()) {
                                        gVar.c().a().getClass();
                                        gVar.h(-268435456, null);
                                    }
                                    return str2;
                                }
                                gVar.c().g().a(str, bitmapDecodeStream);
                            } catch (Exception unused2) {
                                return "Fail";
                            }
                        } catch (OutOfMemoryError unused3) {
                        }
                    }
                    if (bVar == null || (num2 = bVar.f16810f) == null || (bitmapB = b(num2.intValue(), bitmapDecodeStream)) == null) {
                        z10 = false;
                    } else {
                        bitmapDecodeStream = bitmapB;
                        z10 = true;
                    }
                    if (bVar != null && (num = bVar.f16811g) != null) {
                        paint2.setAlpha(num.intValue());
                    }
                    a(paint2, bVar);
                    paint2.setAntiAlias(true);
                    paint2.setFilterBitmap(true);
                    try {
                        if (bVar == null || bVar.f16806a == null) {
                            paint = paint2;
                            Matrix matrix = new Matrix();
                            matrix.postScale(f13 / bitmapDecodeStream.getWidth(), f14 / bitmapDecodeStream.getHeight());
                            try {
                                matrix.postTranslate(f10, f11);
                                canvas.drawBitmap(bitmapDecodeStream, matrix, paint);
                            } catch (OutOfMemoryError unused4) {
                                gVar.c().g().getClass();
                                if (e.f16400g.size() > 0) {
                                    gVar.c().g().g();
                                    return d(canvas, gVar, i10, str, b10, options, f10, f11, f12, f13, f14, bVar);
                                }
                                if (options2 == null) {
                                    BitmapFactory.Options options4 = new BitmapFactory.Options();
                                    options4.inSampleSize = 2;
                                    options2 = options4;
                                } else {
                                    options2.inSampleSize *= 2;
                                }
                                return d(canvas, gVar, i10, str, b10, options2, f10, f11, f12, f13, f14, bVar);
                            }
                        } else {
                            if ((gVar instanceof j3.b) || (gVar instanceof k2.a)) {
                                paint2.setColorFilter(null);
                            } else {
                                b1.c.b(paint2);
                            }
                            paint = paint2;
                            c(canvas, f10, f11, f13, f14, bitmapDecodeStream, bVar.f16806a);
                        }
                        paint.reset();
                        if (!z10) {
                            return null;
                        }
                        bitmapDecodeStream.recycle();
                        return null;
                    } catch (OutOfMemoryError unused5) {
                        gVar.c().g().getClass();
                        if (e.f16400g.size() > 0) {
                            gVar.c().g().g();
                            return d(canvas, gVar, i10, str, b10, options, f10, f11, f12, f13, f14, bVar);
                        }
                        if (options2 == null) {
                            BitmapFactory.Options options5 = new BitmapFactory.Options();
                            options5.inSampleSize = 2;
                            options2 = options5;
                        } else {
                            options2.inSampleSize *= 2;
                        }
                        return d(canvas, gVar, i10, str, b10, options2, f10, f11, f12, f13, f14, bVar);
                    }
                } catch (OutOfMemoryError unused6) {
                }
            } catch (OutOfMemoryError unused7) {
            }
        } catch (Exception unused8) {
            return "Fail";
        }
    }

    public final synchronized void e(Canvas canvas, g gVar, int i10, a aVar, float f10, float f11, float f12, float f13, float f14, v1.b bVar) {
        f(canvas, gVar, i10, aVar, f10, f11, f12, f13, f14, bVar);
    }

    public final synchronized void f(Canvas canvas, g gVar, int i10, a aVar, float f10, float f11, float f12, float f13, float f14, v1.b bVar) {
        String strD;
        if (aVar != null) {
            String str = aVar.f16388c;
            if (str != null && (strD = d(canvas, gVar, i10, str, aVar.f16386a, null, f10, f11, f12, f13, f14, bVar)) != null) {
                if (strD.equalsIgnoreCase("Fail")) {
                    aVar.f16388c = null;
                } else {
                    aVar.f16386a = (byte) 6;
                    aVar.f16388c = strD;
                }
            }
        }
    }
}
