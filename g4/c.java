package g4;

import android.graphics.Path;
import android.util.Log;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public char f11450a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final float[] f11451b;

        public a(char c4, float[] fArr) {
            this.f11450a = c4;
            this.f11451b = fArr;
        }

        public a(a aVar) {
            this.f11450a = aVar.f11450a;
            float[] fArr = aVar.f11451b;
            this.f11451b = c.b(fArr, fArr.length);
        }

        public static void a(Path path, float f10, float f11, float f12, float f13, float f14, float f15, float f16, boolean z10, boolean z11) {
            double d;
            double d10;
            double radians = Math.toRadians(f16);
            double dCos = Math.cos(radians);
            double dSin = Math.sin(radians);
            double d11 = f10;
            double d12 = f11;
            double d13 = (d12 * dSin) + (d11 * dCos);
            double d14 = d11;
            double d15 = f14;
            double d16 = d13 / d15;
            double d17 = f15;
            double d18 = ((d12 * dCos) + (((double) (-f10)) * dSin)) / d17;
            double d19 = d12;
            double d20 = f13;
            double d21 = ((d20 * dSin) + (((double) f12) * dCos)) / d15;
            double d22 = ((d20 * dCos) + (((double) (-f12)) * dSin)) / d17;
            double d23 = d16 - d21;
            double d24 = d18 - d22;
            double d25 = (d16 + d21) / 2.0d;
            double d26 = (d18 + d22) / 2.0d;
            double d27 = (d24 * d24) + (d23 * d23);
            if (d27 == 0.0d) {
                Log.w("PathParser", " Points are coincident");
                return;
            }
            double d28 = (1.0d / d27) - 0.25d;
            if (d28 < 0.0d) {
                Log.w("PathParser", "Points are too far apart " + d27);
                float fSqrt = (float) (Math.sqrt(d27) / 1.99999d);
                a(path, f10, f11, f12, f13, f14 * fSqrt, f15 * fSqrt, f16, z10, z11);
                return;
            }
            double dSqrt = Math.sqrt(d28);
            double d29 = d23 * dSqrt;
            double d30 = dSqrt * d24;
            if (z10 == z11) {
                d = d25 - d30;
                d10 = d26 + d29;
            } else {
                d = d25 + d30;
                d10 = d26 - d29;
            }
            double dAtan2 = Math.atan2(d18 - d10, d16 - d);
            double dAtan3 = Math.atan2(d22 - d10, d21 - d) - dAtan2;
            int i10 = 0;
            if (z11 != (dAtan3 >= 0.0d)) {
                dAtan3 = dAtan3 > 0.0d ? dAtan3 - 6.283185307179586d : dAtan3 + 6.283185307179586d;
            }
            double d31 = d * d15;
            double d32 = d10 * d17;
            double d33 = (d31 * dCos) - (d32 * dSin);
            double d34 = (d32 * dCos) + (d31 * dSin);
            int iCeil = (int) Math.ceil(Math.abs((dAtan3 * 4.0d) / 3.141592653589793d));
            double dCos2 = Math.cos(radians);
            double dSin2 = Math.sin(radians);
            double dCos3 = Math.cos(dAtan2);
            double dSin3 = Math.sin(dAtan2);
            double d35 = -d15;
            double d36 = d35 * dCos2;
            double d37 = d17 * dSin2;
            double d38 = (d36 * dSin3) - (d37 * dCos3);
            double d39 = d35 * dSin2;
            double d40 = d17 * dCos2;
            double d41 = (dCos3 * d40) + (dSin3 * d39);
            double d42 = dAtan3 / ((double) iCeil);
            double d43 = dAtan2;
            while (i10 < iCeil) {
                double d44 = d43 + d42;
                double dSin4 = Math.sin(d44);
                double dCos4 = Math.cos(d44);
                double d45 = d42;
                double d46 = (((d15 * dCos2) * dCos4) + d33) - (d37 * dSin4);
                double d47 = d33;
                double d48 = (d40 * dSin4) + (d15 * dSin2 * dCos4) + d34;
                double d49 = (d36 * dSin4) - (d37 * dCos4);
                double d50 = (dCos4 * d40) + (dSin4 * d39);
                double d51 = d44 - d43;
                double dTan = Math.tan(d51 / 2.0d);
                double dSqrt2 = ((Math.sqrt(((dTan * 3.0d) * dTan) + 4.0d) - 1.0d) * Math.sin(d51)) / 3.0d;
                path.rLineTo(0.0f, 0.0f);
                path.cubicTo((float) ((d38 * dSqrt2) + d14), (float) ((d41 * dSqrt2) + d19), (float) (d46 - (dSqrt2 * d49)), (float) (d48 - (dSqrt2 * d50)), (float) d46, (float) d48);
                i10++;
                d40 = d40;
                d39 = d39;
                iCeil = iCeil;
                dCos2 = dCos2;
                d43 = d44;
                d15 = d15;
                d41 = d50;
                d38 = d49;
                d14 = d46;
                d19 = d48;
                d42 = d45;
                d33 = d47;
            }
        }

        public static void b(a[] aVarArr, Path path) {
            int i10;
            int i11;
            float f10;
            float f11;
            float f12;
            float f13;
            float f14;
            float f15;
            float f16;
            float f17;
            float f18;
            float f19;
            float f20;
            float f21;
            float f22;
            float f23;
            float f24;
            float f25;
            float f26;
            float f27;
            float f28;
            float f29;
            float[] fArr = new float[6];
            char c4 = 'm';
            char c10 = 0;
            char c11 = 'm';
            int i12 = 0;
            while (i12 < aVarArr.length) {
                a aVar = aVarArr[i12];
                char c12 = aVar.f11450a;
                float f30 = fArr[c10];
                float f31 = fArr[1];
                float f32 = fArr[2];
                float f33 = fArr[3];
                float f34 = fArr[4];
                float f35 = fArr[5];
                switch (c12) {
                    case 'A':
                    case ShapeTypes.BENT_CONNECTOR_2 /* 97 */:
                        i10 = 7;
                        break;
                    case 'C':
                    case ShapeTypes.BENT_CONNECTOR_4 /* 99 */:
                        i10 = 6;
                        break;
                    case 'H':
                    case 'V':
                    case 'h':
                    case ShapeTypes.WEDGE_ROUND_RECT_CALLOUT /* 118 */:
                        i10 = 1;
                        break;
                    case 'Q':
                    case 'S':
                    case ShapeTypes.BORDER_CALLOUT_3 /* 113 */:
                    case ShapeTypes.ACCENT_BORDER_CALLOUT_2 /* 115 */:
                        i10 = 4;
                        break;
                    case 'Z':
                    case ShapeTypes.RIBBON /* 122 */:
                        path.close();
                        path.moveTo(f34, f35);
                        f30 = f34;
                        f32 = f30;
                        f31 = f35;
                        f33 = f31;
                    default:
                        i10 = 2;
                        break;
                }
                float f36 = f34;
                float f37 = f35;
                float f38 = f30;
                float f39 = f31;
                int i13 = 0;
                while (true) {
                    float[] fArr2 = aVar.f11451b;
                    if (i13 < fArr2.length) {
                        if (c12 != 'A') {
                            if (c12 != 'C') {
                                if (c12 == 'H') {
                                    i11 = i13;
                                    c12 = c12;
                                    aVar = aVar;
                                    i12 = i12;
                                    int i14 = i11 + 0;
                                    path.lineTo(fArr2[i14], f39);
                                    f38 = fArr2[i14];
                                } else if (c12 == 'Q') {
                                    i11 = i13;
                                    int i15 = i11 + 0;
                                    int i16 = i11 + 1;
                                    int i17 = i11 + 2;
                                    int i18 = i11 + 3;
                                    path.quadTo(fArr2[i15], fArr2[i16], fArr2[i17], fArr2[i18]);
                                    f10 = fArr2[i15];
                                    f11 = fArr2[i16];
                                    f38 = fArr2[i17];
                                    f39 = fArr2[i18];
                                } else if (c12 == 'V') {
                                    i11 = i13;
                                    c12 = c12;
                                    aVar = aVar;
                                    i12 = i12;
                                    int i19 = i11 + 0;
                                    path.lineTo(f38, fArr2[i19]);
                                    f39 = fArr2[i19];
                                } else if (c12 != 'a') {
                                    if (c12 != 'c') {
                                        if (c12 == 'h') {
                                            i11 = i13;
                                            int i20 = i11 + 0;
                                            path.rLineTo(fArr2[i20], 0.0f);
                                            f38 += fArr2[i20];
                                        } else if (c12 != 'q') {
                                            if (c12 != 'v') {
                                                if (c12 != 'L') {
                                                    if (c12 == 'M') {
                                                        i11 = i13;
                                                        f20 = fArr2[i11 + 0];
                                                        f21 = fArr2[i11 + 1];
                                                        if (i11 > 0) {
                                                            path.lineTo(f20, f21);
                                                        } else {
                                                            path.moveTo(f20, f21);
                                                            f36 = f20;
                                                            f37 = f21;
                                                        }
                                                    } else if (c12 == 'S') {
                                                        i11 = i13;
                                                        float f40 = f39;
                                                        float f41 = f38;
                                                        if (c11 == 'c' || c11 == 's' || c11 == 'C' || c11 == 'S') {
                                                            f22 = (f40 * 2.0f) - f33;
                                                            f23 = (f41 * 2.0f) - f32;
                                                        } else {
                                                            f23 = f41;
                                                            f22 = f40;
                                                        }
                                                        int i21 = i11 + 0;
                                                        int i22 = i11 + 1;
                                                        int i23 = i11 + 2;
                                                        int i24 = i11 + 3;
                                                        path.cubicTo(f23, f22, fArr2[i21], fArr2[i22], fArr2[i23], fArr2[i24]);
                                                        float f42 = fArr2[i21];
                                                        float f43 = fArr2[i22];
                                                        f18 = fArr2[i23];
                                                        f17 = fArr2[i24];
                                                        f32 = f42;
                                                        f33 = f43;
                                                        f38 = f18;
                                                        f39 = f17;
                                                    } else if (c12 == 'T') {
                                                        i11 = i13;
                                                        float f44 = f39;
                                                        float f45 = f38;
                                                        if (c11 == 'q' || c11 == 't' || c11 == 'Q' || c11 == 'T') {
                                                            f24 = (f45 * 2.0f) - f32;
                                                            f25 = (f44 * 2.0f) - f33;
                                                        } else {
                                                            f24 = f45;
                                                            f25 = f44;
                                                        }
                                                        int i25 = i11 + 0;
                                                        int i26 = i11 + 1;
                                                        path.quadTo(f24, f25, fArr2[i25], fArr2[i26]);
                                                        f33 = f25;
                                                        f32 = f24;
                                                        c12 = c12;
                                                        aVar = aVar;
                                                        i12 = i12;
                                                        f38 = fArr2[i25];
                                                        f39 = fArr2[i26];
                                                    } else if (c12 == 'l') {
                                                        i11 = i13;
                                                        int i27 = i11 + 0;
                                                        float f46 = fArr2[i27];
                                                        int i28 = i11 + 1;
                                                        path.rLineTo(f46, fArr2[i28]);
                                                        f38 += fArr2[i27];
                                                        f19 = fArr2[i28];
                                                    } else if (c12 == c4) {
                                                        i11 = i13;
                                                        float f47 = fArr2[i11 + 0];
                                                        f38 += f47;
                                                        float f48 = fArr2[i11 + 1];
                                                        f39 += f48;
                                                        if (i11 > 0) {
                                                            path.rLineTo(f47, f48);
                                                        } else {
                                                            path.rMoveTo(f47, f48);
                                                            f37 = f39;
                                                            f36 = f38;
                                                        }
                                                    } else if (c12 != 's') {
                                                        if (c12 == 't') {
                                                            if (c11 == 'q' || c11 == 't' || c11 == 'Q' || c11 == 'T') {
                                                                f28 = f38 - f32;
                                                                f29 = f39 - f33;
                                                            } else {
                                                                f29 = 0.0f;
                                                                f28 = 0.0f;
                                                            }
                                                            int i29 = i13 + 0;
                                                            int i30 = i13 + 1;
                                                            path.rQuadTo(f28, f29, fArr2[i29], fArr2[i30]);
                                                            float f49 = f28 + f38;
                                                            float f50 = f29 + f39;
                                                            f38 += fArr2[i29];
                                                            f39 += fArr2[i30];
                                                            f33 = f50;
                                                            f32 = f49;
                                                        }
                                                        i11 = i13;
                                                    } else {
                                                        if (c11 == 'c' || c11 == 's' || c11 == 'C' || c11 == 'S') {
                                                            float f51 = f38 - f32;
                                                            f26 = f39 - f33;
                                                            f27 = f51;
                                                        } else {
                                                            f26 = 0.0f;
                                                            f27 = 0.0f;
                                                        }
                                                        int i31 = i13 + 0;
                                                        int i32 = i13 + 1;
                                                        int i33 = i13 + 2;
                                                        int i34 = i13 + 3;
                                                        i11 = i13;
                                                        f12 = f39;
                                                        float f52 = f38;
                                                        path.rCubicTo(f27, f26, fArr2[i31], fArr2[i32], fArr2[i33], fArr2[i34]);
                                                        f13 = fArr2[i31] + f52;
                                                        f14 = fArr2[i32] + f12;
                                                        f15 = f52 + fArr2[i33];
                                                        f16 = fArr2[i34];
                                                    }
                                                    f38 = f36;
                                                    f39 = f37;
                                                } else {
                                                    i11 = i13;
                                                    int i35 = i11 + 0;
                                                    int i36 = i11 + 1;
                                                    path.lineTo(fArr2[i35], fArr2[i36]);
                                                    f20 = fArr2[i35];
                                                    f21 = fArr2[i36];
                                                }
                                                f38 = f20;
                                                f39 = f21;
                                            } else {
                                                i11 = i13;
                                                int i37 = i11 + 0;
                                                path.rLineTo(0.0f, fArr2[i37]);
                                                f19 = fArr2[i37];
                                            }
                                            f39 += f19;
                                        } else {
                                            i11 = i13;
                                            f12 = f39;
                                            float f53 = f38;
                                            int i38 = i11 + 0;
                                            float f54 = fArr2[i38];
                                            int i39 = i11 + 1;
                                            int i40 = i11 + 2;
                                            int i41 = i11 + 3;
                                            path.rQuadTo(f54, fArr2[i39], fArr2[i40], fArr2[i41]);
                                            f13 = fArr2[i38] + f53;
                                            f14 = fArr2[i39] + f12;
                                            float f55 = f53 + fArr2[i40];
                                            float f56 = fArr2[i41];
                                            f15 = f55;
                                            f16 = f56;
                                        }
                                        c12 = c12;
                                        aVar = aVar;
                                        i12 = i12;
                                    } else {
                                        i11 = i13;
                                        f12 = f39;
                                        float f57 = f38;
                                        int i42 = i11 + 2;
                                        int i43 = i11 + 3;
                                        int i44 = i11 + 4;
                                        int i45 = i11 + 5;
                                        path.rCubicTo(fArr2[i11 + 0], fArr2[i11 + 1], fArr2[i42], fArr2[i43], fArr2[i44], fArr2[i45]);
                                        f13 = fArr2[i42] + f57;
                                        f14 = fArr2[i43] + f12;
                                        f15 = f57 + fArr2[i44];
                                        f16 = fArr2[i45];
                                    }
                                    f17 = f12 + f16;
                                    f32 = f13;
                                    f33 = f14;
                                    f18 = f15;
                                    f38 = f18;
                                    f39 = f17;
                                    c12 = c12;
                                    aVar = aVar;
                                    i12 = i12;
                                } else {
                                    i11 = i13;
                                    float f58 = f39;
                                    float f59 = f38;
                                    int i46 = i11 + 5;
                                    int i47 = i11 + 6;
                                    a(path, f59, f58, fArr2[i46] + f59, fArr2[i47] + f58, fArr2[i11 + 0], fArr2[i11 + 1], fArr2[i11 + 2], fArr2[i11 + 3] != 0.0f, fArr2[i11 + 4] != 0.0f);
                                    f38 = f59 + fArr2[i46];
                                    f39 = f58 + fArr2[i47];
                                }
                                i13 = i11 + i10;
                                aVar = aVar;
                                c11 = c12;
                                c12 = c11;
                                i12 = i12;
                                c4 = 'm';
                            } else {
                                i11 = i13;
                                int i48 = i11 + 2;
                                int i49 = i11 + 3;
                                int i50 = i11 + 4;
                                int i51 = i11 + 5;
                                path.cubicTo(fArr2[i11 + 0], fArr2[i11 + 1], fArr2[i48], fArr2[i49], fArr2[i50], fArr2[i51]);
                                float f60 = fArr2[i50];
                                float f61 = fArr2[i51];
                                f10 = fArr2[i48];
                                f38 = f60;
                                f39 = f61;
                                f11 = fArr2[i49];
                            }
                            f32 = f10;
                            f33 = f11;
                            i13 = i11 + i10;
                            aVar = aVar;
                            c11 = c12;
                            c12 = c11;
                            i12 = i12;
                            c4 = 'm';
                        } else {
                            i11 = i13;
                            int i52 = i11 + 5;
                            int i53 = i11 + 6;
                            a(path, f38, f39, fArr2[i52], fArr2[i53], fArr2[i11 + 0], fArr2[i11 + 1], fArr2[i11 + 2], fArr2[i11 + 3] != 0.0f, fArr2[i11 + 4] != 0.0f);
                            f38 = fArr2[i52];
                            f39 = fArr2[i53];
                        }
                        f33 = f39;
                        f32 = f38;
                        i13 = i11 + i10;
                        aVar = aVar;
                        c11 = c12;
                        c12 = c11;
                        i12 = i12;
                        c4 = 'm';
                    }
                }
                int i54 = i12;
                fArr[0] = f38;
                fArr[1] = f39;
                fArr[2] = f32;
                fArr[3] = f33;
                fArr[4] = f36;
                fArr[5] = f37;
                i12 = i54 + 1;
                c11 = aVarArr[i54].f11450a;
                c4 = 'm';
                c10 = 0;
            }
        }
    }

    public static boolean a(a[] aVarArr, a[] aVarArr2) {
        if (aVarArr == null || aVarArr2 == null || aVarArr.length != aVarArr2.length) {
            return false;
        }
        for (int i10 = 0; i10 < aVarArr.length; i10++) {
            a aVar = aVarArr[i10];
            char c4 = aVar.f11450a;
            a aVar2 = aVarArr2[i10];
            if (c4 != aVar2.f11450a || aVar.f11451b.length != aVar2.f11451b.length) {
                return false;
            }
        }
        return true;
    }

    public static float[] b(float[] fArr, int i10) {
        if (i10 < 0) {
            throw new IllegalArgumentException();
        }
        int length = fArr.length;
        if (length < 0) {
            throw new ArrayIndexOutOfBoundsException();
        }
        int i11 = i10 - 0;
        int iMin = Math.min(i11, length - 0);
        float[] fArr2 = new float[i11];
        System.arraycopy(fArr, 0, fArr2, 0, iMin);
        return fArr2;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0032  */
    /* JADX WARN: Code duplicated, block: B:21:0x0048  */
    /* JADX WARN: Code duplicated, block: B:49:0x0098 A[Catch: NumberFormatException -> 0x00b9, LOOP:3: B:29:0x006d->B:49:0x0098, LOOP_END, TryCatch #0 {NumberFormatException -> 0x00b9, blocks: (B:26:0x005a, B:29:0x006d, B:31:0x0073, B:36:0x0081, B:49:0x0098, B:51:0x009d, B:54:0x00ad, B:56:0x00b1), top: B:71:0x005a }] */
    /* JADX WARN: Code duplicated, block: B:51:0x009d A[Catch: NumberFormatException -> 0x00b9, TryCatch #0 {NumberFormatException -> 0x00b9, blocks: (B:26:0x005a, B:29:0x006d, B:31:0x0073, B:36:0x0081, B:49:0x0098, B:51:0x009d, B:54:0x00ad, B:56:0x00b1), top: B:71:0x005a }] */
    /* JADX WARN: Code duplicated, block: B:53:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:54:0x00ad A[Catch: NumberFormatException -> 0x00b9, TryCatch #0 {NumberFormatException -> 0x00b9, blocks: (B:26:0x005a, B:29:0x006d, B:31:0x0073, B:36:0x0081, B:49:0x0098, B:51:0x009d, B:54:0x00ad, B:56:0x00b1), top: B:71:0x005a }] */
    /* JADX WARN: Code duplicated, block: B:61:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:75:0x00d6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:84:0x0097 A[SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x008b, code lost:
    
        if (r13 == false) goto L42;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static g4.c.a[] c(java.lang.String r16) {
        /*
            Method dump skipped, instruction units count: 270
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: g4.c.c(java.lang.String):g4.c$a[]");
    }

    public static Path d(String str) {
        Path path = new Path();
        a[] aVarArrC = c(str);
        if (aVarArrC == null) {
            return null;
        }
        try {
            a.b(aVarArrC, path);
            return path;
        } catch (RuntimeException e4) {
            throw new RuntimeException(a.a.d("Error in parsing ", str), e4);
        }
    }

    public static a[] e(a[] aVarArr) {
        if (aVarArr == null) {
            return null;
        }
        a[] aVarArr2 = new a[aVarArr.length];
        for (int i10 = 0; i10 < aVarArr.length; i10++) {
            aVarArr2[i10] = new a(aVarArr[i10]);
        }
        return aVarArr2;
    }
}
