package f4;

import android.graphics.Color;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f11008a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f11009b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f11010c;
    public final float d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f11011e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f11012f;

    public a(float f10, float f11, float f12, float f13, float f14, float f15) {
        this.f11008a = f10;
        this.f11009b = f11;
        this.f11010c = f12;
        this.d = f13;
        this.f11011e = f14;
        this.f11012f = f15;
    }

    public static a a(int i10) {
        k kVar = k.f11042k;
        float fO = a0.b.o(Color.red(i10));
        float fO2 = a0.b.o(Color.green(i10));
        float fO3 = a0.b.o(Color.blue(i10));
        float[][] fArr = a0.b.H;
        float[] fArr2 = fArr[0];
        float f10 = (fArr2[2] * fO3) + (fArr2[1] * fO2) + (fArr2[0] * fO);
        float[] fArr3 = fArr[1];
        float f11 = (fArr3[2] * fO3) + (fArr3[1] * fO2) + (fArr3[0] * fO);
        float[] fArr4 = fArr[2];
        float f12 = (fO3 * fArr4[2]) + (fO2 * fArr4[1]) + (fO * fArr4[0]);
        float[][] fArr5 = a0.b.E;
        float[] fArr6 = fArr5[0];
        float f13 = (fArr6[2] * f12) + (fArr6[1] * f11) + (fArr6[0] * f10);
        float[] fArr7 = fArr5[1];
        float f14 = (fArr7[2] * f12) + (fArr7[1] * f11) + (fArr7[0] * f10);
        float[] fArr8 = fArr5[2];
        float f15 = (f12 * fArr8[2]) + (f11 * fArr8[1]) + (f10 * fArr8[0]);
        float[] fArr9 = kVar.f11048g;
        float f16 = fArr9[0] * f13;
        float f17 = fArr9[1] * f14;
        float f18 = fArr9[2] * f15;
        float fAbs = Math.abs(f16);
        float f19 = kVar.f11049h;
        float fPow = (float) Math.pow(((double) (fAbs * f19)) / 100.0d, 0.42d);
        float fPow2 = (float) Math.pow(((double) (Math.abs(f17) * f19)) / 100.0d, 0.42d);
        float fPow3 = (float) Math.pow(((double) (Math.abs(f18) * f19)) / 100.0d, 0.42d);
        float fSignum = ((Math.signum(f16) * 400.0f) * fPow) / (fPow + 27.13f);
        float fSignum2 = ((Math.signum(f17) * 400.0f) * fPow2) / (fPow2 + 27.13f);
        float fSignum3 = ((Math.signum(f18) * 400.0f) * fPow3) / (fPow3 + 27.13f);
        double d = fSignum3;
        float f20 = ((float) (((((double) fSignum2) * (-12.0d)) + (((double) fSignum) * 11.0d)) + d)) / 11.0f;
        float f21 = ((float) (((double) (fSignum + fSignum2)) - (d * 2.0d))) / 9.0f;
        float f22 = fSignum2 * 20.0f;
        float f23 = ((21.0f * fSignum3) + ((fSignum * 20.0f) + f22)) / 20.0f;
        float f24 = (((fSignum * 40.0f) + f22) + fSignum3) / 20.0f;
        float fAtan2 = (((float) Math.atan2(f21, f20)) * 180.0f) / 3.1415927f;
        if (fAtan2 < 0.0f) {
            fAtan2 += 360.0f;
        } else if (fAtan2 >= 360.0f) {
            fAtan2 -= 360.0f;
        }
        float f25 = fAtan2;
        float f26 = (3.1415927f * f25) / 180.0f;
        float f27 = f24 * kVar.f11044b;
        float f28 = kVar.f11043a;
        double d10 = f27 / f28;
        float f29 = kVar.f11051j;
        float f30 = kVar.d;
        float fPow4 = ((float) Math.pow(d10, f29 * f30)) * 100.0f;
        Math.sqrt(fPow4 / 100.0f);
        float f31 = f28 + 4.0f;
        float fPow5 = ((float) Math.pow(1.64d - Math.pow(0.29d, kVar.f11047f), 0.73d)) * ((float) Math.pow((((((((float) (Math.cos(((((double) (((double) f25) < 20.14d ? 360.0f + f25 : f25)) * 3.141592653589793d) / 180.0d) + 2.0d) + 3.8d)) * 0.25f) * 3846.1538f) * kVar.f11046e) * kVar.f11045c) * ((float) Math.sqrt((f21 * f21) + (f20 * f20)))) / (f23 + 0.305f), 0.9d));
        float fSqrt = fPow5 * ((float) Math.sqrt(((double) fPow4) / 100.0d));
        float f32 = kVar.f11050i * fSqrt;
        Math.sqrt((fPow5 * f30) / f31);
        float f33 = (1.7f * fPow4) / ((0.007f * fPow4) + 1.0f);
        float fLog = ((float) Math.log((f32 * 0.0228f) + 1.0f)) * 43.85965f;
        double d11 = f26;
        return new a(f25, fSqrt, fPow4, f33, fLog * ((float) Math.cos(d11)), fLog * ((float) Math.sin(d11)));
    }

    public static a b(float f10, float f11, float f12) {
        k kVar = k.f11042k;
        float f13 = kVar.d;
        double d = ((double) f10) / 100.0d;
        Math.sqrt(d);
        float f14 = kVar.f11043a + 4.0f;
        float f15 = kVar.f11050i * f11;
        Math.sqrt(((f11 / ((float) Math.sqrt(d))) * kVar.d) / f14);
        float f16 = (1.7f * f10) / ((0.007f * f10) + 1.0f);
        float fLog = ((float) Math.log((((double) f15) * 0.0228d) + 1.0d)) * 43.85965f;
        double d10 = (3.1415927f * f12) / 180.0f;
        return new a(f12, f11, f10, f16, fLog * ((float) Math.cos(d10)), fLog * ((float) Math.sin(d10)));
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001f  */
    public final int c(k kVar) {
        float fSqrt;
        float f10 = this.f11009b;
        double d = f10;
        float f11 = this.f11010c;
        if (d != 0.0d) {
            double d10 = f11;
            if (d10 == 0.0d) {
                fSqrt = 0.0f;
            } else {
                fSqrt = f10 / ((float) Math.sqrt(d10 / 100.0d));
            }
        } else {
            fSqrt = 0.0f;
        }
        float fPow = (float) Math.pow(((double) fSqrt) / Math.pow(1.64d - Math.pow(0.29d, kVar.f11047f), 0.73d), 1.1111111111111112d);
        double d11 = (this.f11008a * 3.1415927f) / 180.0f;
        float fCos = ((float) (Math.cos(2.0d + d11) + 3.8d)) * 0.25f;
        float fPow2 = kVar.f11043a * ((float) Math.pow(((double) f11) / 100.0d, (1.0d / ((double) kVar.d)) / ((double) kVar.f11051j)));
        float f12 = fCos * 3846.1538f * kVar.f11046e * kVar.f11045c;
        float f13 = fPow2 / kVar.f11044b;
        float fSin = (float) Math.sin(d11);
        float fCos2 = (float) Math.cos(d11);
        float f14 = (((0.305f + f13) * 23.0f) * fPow) / (((fPow * 108.0f) * fSin) + (((11.0f * fPow) * fCos2) + (f12 * 23.0f)));
        float f15 = fCos2 * f14;
        float f16 = f14 * fSin;
        float f17 = f13 * 460.0f;
        float f18 = ((288.0f * f16) + ((451.0f * f15) + f17)) / 1403.0f;
        float f19 = ((f17 - (891.0f * f15)) - (261.0f * f16)) / 1403.0f;
        float f20 = ((f17 - (f15 * 220.0f)) - (f16 * 6300.0f)) / 1403.0f;
        float fMax = (float) Math.max(0.0d, (((double) Math.abs(f18)) * 27.13d) / (400.0d - ((double) Math.abs(f18))));
        float fSignum = Math.signum(f18);
        float f21 = 100.0f / kVar.f11049h;
        float fPow3 = fSignum * f21 * ((float) Math.pow(fMax, 2.380952380952381d));
        float fSignum2 = Math.signum(f19) * f21 * ((float) Math.pow((float) Math.max(0.0d, (((double) Math.abs(f19)) * 27.13d) / (400.0d - ((double) Math.abs(f19)))), 2.380952380952381d));
        float fSignum3 = Math.signum(f20) * f21 * ((float) Math.pow((float) Math.max(0.0d, (((double) Math.abs(f20)) * 27.13d) / (400.0d - ((double) Math.abs(f20)))), 2.380952380952381d));
        float[] fArr = kVar.f11048g;
        float f22 = fPow3 / fArr[0];
        float f23 = fSignum2 / fArr[1];
        float f24 = fSignum3 / fArr[2];
        float[][] fArr2 = a0.b.F;
        float[] fArr3 = fArr2[0];
        float f25 = (fArr3[2] * f24) + (fArr3[1] * f23) + (fArr3[0] * f22);
        float[] fArr4 = fArr2[1];
        float f26 = (fArr4[2] * f24) + (fArr4[1] * f23) + (fArr4[0] * f22);
        float[] fArr5 = fArr2[2];
        return g4.a.a(f25, f26, (f24 * fArr5[2]) + (f23 * fArr5[1]) + (f22 * fArr5[0]));
    }
}
