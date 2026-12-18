package d1;

import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import androidx.appcompat.widget.wps.fc.dom4j.Element;
import w1.d;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final PointF f10151a = new PointF();

    public static Path a(float f10, float f11, float f12, float f13, float f14, float f15, byte b10) {
        float f16;
        float f17;
        float f18 = f10;
        float f19 = f11;
        if (b10 == 1) {
            Path path = new Path();
            path.moveTo(f12, f13);
            if (f13 == f19) {
                float f20 = f14 / 2.0f;
                path.lineTo(f10, f19 - f20);
                f19 += f20;
            } else if (f12 == f18) {
                float f21 = f14 / 2.0f;
                path.lineTo(f18 - f21, f19);
                f18 += f21;
            } else {
                double dAtan = Math.atan((-1.0f) / ((f13 - f19) / (f12 - f18)));
                double d = f14 / 2.0f;
                float fCos = (float) (Math.cos(dAtan) * d);
                float fSin = (float) (Math.sin(dAtan) * d);
                path.lineTo(f18 + fCos, f19 + fSin);
                f18 -= fCos;
                f19 -= fSin;
            }
            path.lineTo(f18, f19);
            path.close();
            return path;
        }
        if (b10 == 2) {
            Path path2 = new Path();
            path2.moveTo(f12, f13);
            if (f13 == f19) {
                float f22 = f14 / 2.0f;
                path2.lineTo(f10, f19 - f22);
                path2.lineTo(((f12 - f18) / 4.0f) + f18, f13);
                f19 += f22;
            } else if (f12 == f18) {
                float f23 = f14 / 2.0f;
                path2.lineTo(f18 - f23, f19);
                path2.lineTo(f10, ((f13 - f19) / 4.0f) + f19);
                f18 += f23;
            } else {
                float f24 = f13 - f19;
                float f25 = f12 - f18;
                double dAtan2 = Math.atan((-1.0f) / (f24 / f25));
                float fCos2 = (float) (Math.cos(dAtan2) * ((double) (f15 / 2.0f)));
                float fSin2 = (float) (Math.sin(dAtan2) * ((double) (f14 / 2.0f)));
                path2.lineTo(f18 + fCos2, f19 + fSin2);
                path2.lineTo((f25 / 4.0f) + f18, (f24 / 4.0f) + f19);
                f18 -= fCos2;
                f19 -= fSin2;
            }
            path2.lineTo(f18, f19);
            path2.close();
            return path2;
        }
        if (b10 == 3) {
            Path path3 = new Path();
            if (f13 == f19 || f12 == f18) {
                float f26 = f15 / 2.0f;
                path3.moveTo(f12 - f26, f13);
                float f27 = f14 / 2.0f;
                path3.lineTo(f12, f13 - f27);
                path3.lineTo(f26 + f12, f13);
                f16 = f27 + f13;
                f17 = f12;
            } else {
                float f28 = f13 - f19;
                float f29 = f12 - f18;
                double dAtan3 = Math.atan((-1.0f) / (f28 / f29));
                float fCos3 = (float) (Math.cos(dAtan3) * ((double) (f15 / 2.0f)));
                float fSin3 = (float) (Math.sin(dAtan3) * ((double) (f14 / 2.0f)));
                path3.moveTo(f10, f19);
                path3.lineTo(f12 + fCos3, f13 + fSin3);
                path3.lineTo(f29 + f12, f28 + f13);
                f17 = f12 - fCos3;
                f16 = f13 - fSin3;
            }
            path3.lineTo(f17, f16);
            path3.close();
            return path3;
        }
        if (b10 == 4) {
            Path path4 = new Path();
            float f30 = f15 / 2.0f;
            float f31 = f14 / 2.0f;
            path4.addOval(new RectF(f12 - f30, f13 - f31, f12 + f30, f13 + f31), Path.Direction.CCW);
            return path4;
        }
        if (b10 != 5) {
            return new Path();
        }
        Path path5 = new Path();
        if (f13 == f19) {
            float f32 = f14 / 2.0f;
            path5.moveTo(f10, f19 - f32);
            path5.lineTo(f12, f13);
            f19 += f32;
        } else if (f12 == f18) {
            float f33 = f14 / 2.0f;
            path5.moveTo(f18 - f33, f19);
            path5.lineTo(f12, f13);
            f18 += f33;
        } else {
            double dAtan4 = Math.atan((-1.0f) / ((f13 - f19) / (f12 - f18)));
            double d10 = f14 / 2.0f;
            float fCos4 = (float) (Math.cos(dAtan4) * d10);
            float fSin4 = (float) (Math.sin(dAtan4) * d10);
            path5.moveTo(f18 + fCos4, f19 + fSin4);
            path5.lineTo(f12, f13);
            f18 -= fCos4;
            f19 -= fSin4;
        }
        path5.lineTo(f18, f19);
        return path5;
    }

    public static PointF b(float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17, float f18) {
        PointF pointF = new PointF();
        float f19 = 1.0f - f18;
        float f20 = f19 * f19 * f19;
        float f21 = f10 * f20;
        float f22 = f20 * f11;
        float f23 = 3.0f * f18;
        float f24 = f23 * f19 * f19;
        float f25 = f23 * f18 * f19;
        float f26 = (f14 * f25) + (f12 * f24) + f21;
        float f27 = f18 * f18 * f18;
        pointF.x = (f16 * f27) + f26;
        float f28 = f27 * f17;
        pointF.y = f28 + (f25 * f15) + (f24 * f13) + f22;
        return pointF;
    }

    public static int c(int i10) {
        if (i10 < 3) {
            return 9;
        }
        return i10 * 3;
    }

    public static a d(float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17, d dVar, int i10) {
        float f18;
        Boolean bool;
        a aVar = new a();
        int i11 = i10 < 3 ? 9 : i10 * 3;
        int iC = c(i10);
        float f19 = 0.9f;
        PointF pointFB = b(f10, f11, f12, f13, f14, f15, f16, f17, 0.9f);
        int iRound = (int) Math.round(Math.sqrt(Math.pow(pointFB.y - f17, 2.0d) + Math.pow(pointFB.x - f16, 2.0d)));
        float f20 = 0.01f;
        Boolean bool2 = null;
        PointF pointFB2 = pointFB;
        while (true) {
            int i12 = iRound - iC;
            if (Math.abs(i12) <= 1 || f19 >= 1.0f || f19 <= 0.0f) {
                break;
            }
            if (i12 > 1) {
                f18 = f19 + f20;
                if (bool2 != null && !bool2.booleanValue()) {
                    f20 = (float) (((double) f20) * 0.1d);
                    f18 -= f20;
                }
                bool = Boolean.TRUE;
            } else {
                f18 = f19 - f20;
                if (bool2 != null && bool2.booleanValue()) {
                    f20 = (float) (((double) f20) * 0.1d);
                    f18 += f20;
                }
                bool = Boolean.FALSE;
            }
            Boolean bool3 = bool;
            float f21 = f18;
            float f22 = f20;
            pointFB2 = b(f10, f11, f12, f13, f14, f15, f16, f17, f21);
            float f23 = pointFB2.x - f16;
            float f24 = pointFB2.y - f17;
            iRound = (int) Math.round(Math.sqrt((f24 * f24) + (f23 * f23)));
            f20 = f22;
            bool2 = bool3;
            f19 = f21;
        }
        aVar.f10149a = a(pointFB2.x, pointFB2.y, f16, f17, i11, iC, dVar.f17410c);
        aVar.f10150b = new PointF(pointFB2.x, pointFB2.y);
        return aVar;
    }

    public static a e(float f10, float f11, float f12, float f13, d dVar, int i10) {
        return f(f10, f11, f12, f13, dVar, i10, 1.0f);
    }

    public static a f(float f10, float f11, float f12, float f13, d dVar, int i10, float f14) {
        a aVar = new a();
        int i11 = i10 < 3 ? 9 : i10 * 3;
        float fC = c(i10) * f14;
        float f15 = f12 - f10;
        float f16 = f13 - f11;
        float fSqrt = (float) (((double) fC) / Math.sqrt(Math.pow(f16, 2.0d) + Math.pow(f15, 2.0d)));
        float f17 = f13 - (f16 * fSqrt);
        float f18 = f12 - (f15 * fSqrt);
        aVar.f10149a = a(f18, f17, f12, f13, i11 * f14, fC, dVar.f17410c);
        aVar.f10150b = new PointF(f18, f17);
        return aVar;
    }

    public static a g(float f10, float f11, float f12, float f13, float f14, float f15, d dVar, int i10, float f16) {
        PointF pointF;
        float f17;
        Boolean bool;
        a aVar = new a();
        float f18 = (i10 < 3 ? 9 : i10 * 3) * f16;
        float fC = c(i10) * f16;
        PointF pointFJ = j(f10, f11, f12, f13, f14, f15, 0.9f);
        int iRound = (int) Math.round(Math.sqrt(Math.pow(pointFJ.y - f15, 2.0d) + Math.pow(pointFJ.x - f14, 2.0d)));
        float f19 = 0.01f;
        Boolean bool2 = null;
        float f20 = 0.9f;
        while (true) {
            pointF = pointFJ;
            float f21 = iRound - fC;
            if (Math.abs(f21) <= 1.0f || f20 >= 1.0f || f20 <= 0.0f) {
                break;
            }
            if (f21 > 1.0f) {
                f17 = f20 + f19;
                if (bool2 != null && !bool2.booleanValue()) {
                    f19 = (float) (((double) f19) * 0.1d);
                    f17 -= f19;
                }
                bool = Boolean.TRUE;
            } else {
                f17 = f20 - f19;
                if (bool2 != null && bool2.booleanValue()) {
                    f19 = (float) (((double) f19) * 0.1d);
                    f17 += f19;
                }
                bool = Boolean.FALSE;
            }
            Boolean bool3 = bool;
            float f22 = f19;
            float f23 = f17;
            pointFJ = j(f10, f11, f12, f13, f14, f15, f23);
            float f24 = pointFJ.x - f14;
            float f25 = pointFJ.y - f15;
            iRound = (int) Math.round(Math.sqrt((f25 * f25) + (f24 * f24)));
            f19 = f22;
            bool2 = bool3;
            f20 = f23;
        }
        aVar.f10149a = a(pointF.x, pointF.y, f14, f15, f18, fC, dVar.f17410c);
        aVar.f10150b = new PointF(pointF.x, pointF.y);
        return aVar;
    }

    public static PointF h(float f10, float f11, float f12, float f13, byte b10) {
        float f14;
        float f15;
        float f16;
        if (b10 != 1) {
            if (b10 == 2) {
                f14 = 0.3f;
                f15 = f10 * 0.3f;
                f16 = 0.7f;
            }
            return new PointF(f10, f11);
        }
        f14 = 0.2f;
        f15 = f10 * 0.2f;
        f16 = 0.8f;
        f10 = f15 + (f12 * f16);
        f11 = (f11 * f14) + (f13 * f16);
        return new PointF(f10, f11);
    }

    public static PointF i(Element element, PointF pointF, byte b10) {
        float f10;
        float f11;
        float f12;
        float f13;
        float f14 = Integer.parseInt(element.attributeValue("x"));
        boolean z10 = x1.a.f18666a;
        float f15 = (f14 * 96.0f) / 914400.0f;
        float f16 = (Integer.parseInt(element.attributeValue("y")) * 96.0f) / 914400.0f;
        if (b10 != 1) {
            if (b10 == 2) {
                f10 = 0.3f;
                f11 = f15 * 0.3f;
                f12 = pointF.x;
                f13 = 0.7f;
            }
            return new PointF(f15, f16);
        }
        f10 = 0.2f;
        f11 = f15 * 0.2f;
        f12 = pointF.x;
        f13 = 0.8f;
        f15 = f11 + (f12 * f13);
        f16 = (f16 * f10) + (pointF.y * f13);
        return new PointF(f15, f16);
    }

    public static PointF j(float f10, float f11, float f12, float f13, float f14, float f15, float f16) {
        float f17 = 1.0f - f16;
        float f18 = f17 * f17;
        PointF pointF = f10151a;
        float f19 = f10 * f18;
        pointF.x = f19;
        float f20 = f18 * f11;
        float f21 = 2.0f * f16 * f17;
        float f22 = f16 * f16;
        pointF.x = (f14 * f22) + (f12 * f21) + f19;
        pointF.y = (f22 * f15) + (f21 * f13) + f20;
        return pointF;
    }
}
