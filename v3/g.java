package v3;

import android.annotation.TargetApi;
import android.util.Log;
import android.view.View;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.constraintlayout.widget.ConstraintAttribute;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public c f16860a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ConstraintAttribute f16861b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f16862c;
    public int d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f16863e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList<o> f16864f = new ArrayList<>();

    public static class a extends g {
        @Override // v3.g
        public final void c(View view, float f10) {
            view.setAlpha(a(f10));
        }
    }

    public static class b extends g {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final float[] f16865g = new float[1];

        @Override // v3.g
        public final void c(View view, float f10) {
            float fA = a(f10);
            float[] fArr = this.f16865g;
            fArr[0] = fA;
            this.f16861b.g(view, fArr);
        }
    }

    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final u3.f f16866a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final float[] f16867b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final double[] f16868c;
        public final float[] d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final float[] f16869e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public u3.b f16870f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public double[] f16871g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public double[] f16872h;

        public c(int i10, int i11) {
            u3.f fVar = new u3.f();
            this.f16866a = fVar;
            new HashMap();
            fVar.d = i10;
            this.f16867b = new float[i11];
            this.f16868c = new double[i11];
            this.d = new float[i11];
            this.f16869e = new float[i11];
            float[] fArr = new float[i11];
        }
    }

    public static class d extends g {
        @Override // v3.g
        public final void c(View view, float f10) {
            view.setElevation(a(f10));
        }
    }

    public static class e extends g {
        @Override // v3.g
        public final void c(View view, float f10) {
        }
    }

    public static class f extends g {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public boolean f16873g = false;

        @Override // v3.g
        public final void c(View view, float f10) {
            Method method;
            if (view instanceof MotionLayout) {
                ((MotionLayout) view).setProgress(a(f10));
                return;
            }
            if (this.f16873g) {
                return;
            }
            try {
                method = view.getClass().getMethod("setProgress", Float.TYPE);
            } catch (NoSuchMethodException unused) {
                this.f16873g = true;
                method = null;
            }
            if (method != null) {
                try {
                    method.invoke(view, Float.valueOf(a(f10)));
                } catch (IllegalAccessException | InvocationTargetException e4) {
                    Log.e("KeyCycleOscillator", "unable to setProgress", e4);
                }
            }
        }
    }

    /* JADX INFO: renamed from: v3.g$g, reason: collision with other inner class name */
    public static class C0209g extends g {
        @Override // v3.g
        public final void c(View view, float f10) {
            view.setRotation(a(f10));
        }
    }

    public static class h extends g {
        @Override // v3.g
        public final void c(View view, float f10) {
            view.setRotationX(a(f10));
        }
    }

    public static class i extends g {
        @Override // v3.g
        public final void c(View view, float f10) {
            view.setRotationY(a(f10));
        }
    }

    public static class j extends g {
        @Override // v3.g
        public final void c(View view, float f10) {
            view.setScaleX(a(f10));
        }
    }

    public static class k extends g {
        @Override // v3.g
        public final void c(View view, float f10) {
            view.setScaleY(a(f10));
        }
    }

    public static class l extends g {
        @Override // v3.g
        public final void c(View view, float f10) {
            view.setTranslationX(a(f10));
        }
    }

    public static class m extends g {
        @Override // v3.g
        public final void c(View view, float f10) {
            view.setTranslationY(a(f10));
        }
    }

    public static class n extends g {
        @Override // v3.g
        public final void c(View view, float f10) {
            view.setTranslationZ(a(f10));
        }
    }

    public static class o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f16874a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final float f16875b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final float f16876c;
        public final float d;

        public o(float f10, float f11, float f12, int i10) {
            this.f16874a = i10;
            this.f16875b = f12;
            this.f16876c = f11;
            this.d = f10;
        }
    }

    public final float a(float f10) {
        c cVar = this.f16860a;
        u3.b bVar = cVar.f16870f;
        if (bVar != null) {
            bVar.c(f10, cVar.f16871g);
        } else {
            double[] dArr = cVar.f16871g;
            dArr[0] = cVar.f16869e[0];
            dArr[1] = cVar.f16867b[0];
        }
        return (float) ((cVar.f16866a.d(f10) * cVar.f16871g[1]) + cVar.f16871g[0]);
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:7:0x0034. Please report as an issue. */
    public final float b(float f10) {
        double dB;
        double dSignum;
        double dB2;
        c cVar = this.f16860a;
        u3.b bVar = cVar.f16870f;
        double d10 = 0.0d;
        if (bVar != null) {
            double d11 = f10;
            bVar.f(d11, cVar.f16872h);
            cVar.f16870f.c(d11, cVar.f16871g);
        } else {
            double[] dArr = cVar.f16872h;
            dArr[0] = 0.0d;
            dArr[1] = 0.0d;
        }
        double d12 = f10;
        u3.f fVar = cVar.f16866a;
        double d13 = fVar.d(d12);
        double dB3 = 2.0d;
        switch (fVar.d) {
            case 1:
                break;
            case 2:
                dB = fVar.b(d12) * 4.0d;
                dSignum = Math.signum((((fVar.c(d12) * 4.0d) + 3.0d) % 4.0d) - 2.0d);
                d10 = dB * dSignum;
                break;
            case 3:
                dB2 = fVar.b(d12);
                d10 = dB2 * dB3;
                break;
            case 4:
                dB2 = -fVar.b(d12);
                d10 = dB2 * dB3;
                break;
            case 5:
                dB3 = fVar.b(d12) * (-6.283185307179586d);
                dB2 = Math.sin(fVar.c(d12) * 6.283185307179586d);
                d10 = dB2 * dB3;
                break;
            case 6:
                dB = fVar.b(d12) * 4.0d;
                dSignum = (((fVar.c(d12) * 4.0d) + 2.0d) % 4.0d) - 2.0d;
                d10 = dB * dSignum;
                break;
            default:
                dB = fVar.b(d12) * 6.283185307179586d;
                dSignum = Math.cos(fVar.c(d12) * 6.283185307179586d);
                d10 = dB * dSignum;
                break;
        }
        double[] dArr2 = cVar.f16872h;
        return (float) ((d10 * cVar.f16871g[1]) + (d13 * dArr2[1]) + dArr2[0]);
    }

    public abstract void c(View view, float f10);

    @TargetApi(19)
    public final void d() {
        int i10;
        u3.b bVarA;
        ArrayList<o> arrayList = this.f16864f;
        int size = arrayList.size();
        if (size == 0) {
            return;
        }
        Collections.sort(arrayList, new v3.f());
        double[] dArr = new double[size];
        char c4 = 0;
        double[][] dArr2 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, size, 2);
        this.f16860a = new c(this.d, size);
        int i11 = 0;
        for (o oVar : arrayList) {
            float f10 = oVar.d;
            dArr[i11] = ((double) f10) * 0.01d;
            double[] dArr3 = dArr2[i11];
            float f11 = oVar.f16875b;
            dArr3[0] = f11;
            float f12 = oVar.f16876c;
            dArr3[1] = f12;
            c cVar = this.f16860a;
            cVar.f16868c[i11] = ((double) oVar.f16874a) / 100.0d;
            cVar.d[i11] = f10;
            cVar.f16869e[i11] = f12;
            cVar.f16867b[i11] = f11;
            i11++;
        }
        c cVar2 = this.f16860a;
        double[] dArr4 = cVar2.f16868c;
        double[][] dArr5 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, dArr4.length, 2);
        float[] fArr = cVar2.f16867b;
        cVar2.f16871g = new double[fArr.length + 1];
        cVar2.f16872h = new double[fArr.length + 1];
        double d10 = dArr4[0];
        float[] fArr2 = cVar2.d;
        u3.f fVar = cVar2.f16866a;
        if (d10 > 0.0d) {
            fVar.a(0.0d, fArr2[0]);
        }
        int length = dArr4.length - 1;
        if (dArr4[length] < 1.0d) {
            fVar.a(1.0d, fArr2[length]);
        }
        int i12 = 0;
        while (i12 < dArr5.length) {
            dArr5[i12][c4] = cVar2.f16869e[i12];
            int i13 = 0;
            while (i13 < fArr.length) {
                dArr5[i13][1] = fArr[i13];
                i13++;
                fArr = fArr;
            }
            fVar.a(dArr4[i12], fArr2[i12]);
            i12++;
            fArr = fArr;
            c4 = 0;
        }
        int i14 = 0;
        double d11 = 0.0d;
        while (true) {
            float[] fArr3 = fVar.f16449a;
            if (i14 >= fArr3.length) {
                break;
            }
            d11 += (double) fArr3[i14];
            i14++;
        }
        int i15 = 1;
        double d12 = 0.0d;
        while (true) {
            float[] fArr4 = fVar.f16449a;
            if (i15 >= fArr4.length) {
                break;
            }
            int i16 = i15 - 1;
            float f13 = (fArr4[i16] + fArr4[i15]) / 2.0f;
            double[] dArr6 = fVar.f16450b;
            d12 = ((dArr6[i15] - dArr6[i16]) * ((double) f13)) + d12;
            i15++;
        }
        int i17 = 0;
        while (true) {
            float[] fArr5 = fVar.f16449a;
            if (i17 >= fArr5.length) {
                break;
            }
            fArr5[i17] = (float) (((double) fArr5[i17]) * (d11 / d12));
            i17++;
        }
        fVar.f16451c[0] = 0.0d;
        int i18 = 1;
        while (true) {
            float[] fArr6 = fVar.f16449a;
            if (i18 >= fArr6.length) {
                break;
            }
            int i19 = i18 - 1;
            float f14 = (fArr6[i19] + fArr6[i18]) / 2.0f;
            double[] dArr7 = fVar.f16450b;
            double d13 = dArr7[i18] - dArr7[i19];
            double[] dArr8 = fVar.f16451c;
            dArr8[i18] = (d13 * ((double) f14)) + dArr8[i19];
            i18++;
        }
        if (dArr4.length > 1) {
            i10 = 0;
            bVarA = u3.b.a(0, dArr4, dArr5);
        } else {
            i10 = 0;
            bVarA = null;
        }
        cVar2.f16870f = bVarA;
        u3.b.a(i10, dArr, dArr2);
    }

    public final String toString() {
        String string = this.f16862c;
        DecimalFormat decimalFormat = new DecimalFormat("##.##");
        for (o oVar : this.f16864f) {
            StringBuilder sbK = a.a.k(string, "[");
            sbK.append(oVar.f16874a);
            sbK.append(" , ");
            sbK.append(decimalFormat.format(oVar.f16875b));
            sbK.append("] ");
            string = sbK.toString();
        }
        return string;
    }
}
