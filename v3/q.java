package v3;

import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.constraintlayout.widget.ConstraintAttribute;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.text.DecimalFormat;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public abstract class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public u3.b f16979a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int[] f16980b = new int[10];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float[] f16981c = new float[10];
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f16982e;

    public static class a extends q {
        @Override // v3.q
        public final void c(View view, float f10) {
            view.setAlpha(a(f10));
        }
    }

    public static class b extends q {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final SparseArray<ConstraintAttribute> f16983f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public float[] f16984g;

        public b(String str, SparseArray<ConstraintAttribute> sparseArray) {
            String str2 = str.split(",")[1];
            this.f16983f = sparseArray;
        }

        @Override // v3.q
        public final void b(float f10, int i10) {
            throw new RuntimeException("don't call for custom attribute call setPoint(pos, ConstraintAttribute)");
        }

        @Override // v3.q
        public final void c(View view, float f10) {
            this.f16979a.d(f10, this.f16984g);
            this.f16983f.valueAt(0).g(view, this.f16984g);
        }

        @Override // v3.q
        public final void d(int i10) {
            SparseArray<ConstraintAttribute> sparseArray = this.f16983f;
            int size = sparseArray.size();
            int iD = sparseArray.valueAt(0).d();
            double[] dArr = new double[size];
            this.f16984g = new float[iD];
            double[][] dArr2 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, size, iD);
            for (int i11 = 0; i11 < size; i11++) {
                int iKeyAt = sparseArray.keyAt(i11);
                ConstraintAttribute constraintAttributeValueAt = sparseArray.valueAt(i11);
                dArr[i11] = ((double) iKeyAt) * 0.01d;
                constraintAttributeValueAt.c(this.f16984g);
                int i12 = 0;
                while (true) {
                    float[] fArr = this.f16984g;
                    if (i12 < fArr.length) {
                        dArr2[i11][i12] = fArr[i12];
                        i12++;
                    }
                }
            }
            this.f16979a = u3.b.a(i10, dArr, dArr2);
        }
    }

    public static class c extends q {
        @Override // v3.q
        public final void c(View view, float f10) {
            view.setElevation(a(f10));
        }
    }

    public static class d extends q {
        @Override // v3.q
        public final void c(View view, float f10) {
        }
    }

    public static class e extends q {
        @Override // v3.q
        public final void c(View view, float f10) {
            view.setPivotX(a(f10));
        }
    }

    public static class f extends q {
        @Override // v3.q
        public final void c(View view, float f10) {
            view.setPivotY(a(f10));
        }
    }

    public static class g extends q {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f16985f = false;

        @Override // v3.q
        public final void c(View view, float f10) {
            Method method;
            if (view instanceof MotionLayout) {
                ((MotionLayout) view).setProgress(a(f10));
                return;
            }
            if (this.f16985f) {
                return;
            }
            try {
                method = view.getClass().getMethod("setProgress", Float.TYPE);
            } catch (NoSuchMethodException unused) {
                this.f16985f = true;
                method = null;
            }
            if (method != null) {
                try {
                    method.invoke(view, Float.valueOf(a(f10)));
                } catch (IllegalAccessException | InvocationTargetException e4) {
                    Log.e("SplineSet", "unable to setProgress", e4);
                }
            }
        }
    }

    public static class h extends q {
        @Override // v3.q
        public final void c(View view, float f10) {
            view.setRotation(a(f10));
        }
    }

    public static class i extends q {
        @Override // v3.q
        public final void c(View view, float f10) {
            view.setRotationX(a(f10));
        }
    }

    public static class j extends q {
        @Override // v3.q
        public final void c(View view, float f10) {
            view.setRotationY(a(f10));
        }
    }

    public static class k extends q {
        @Override // v3.q
        public final void c(View view, float f10) {
            view.setScaleX(a(f10));
        }
    }

    public static class l extends q {
        @Override // v3.q
        public final void c(View view, float f10) {
            view.setScaleY(a(f10));
        }
    }

    public static class m extends q {
        @Override // v3.q
        public final void c(View view, float f10) {
            view.setTranslationX(a(f10));
        }
    }

    public static class n extends q {
        @Override // v3.q
        public final void c(View view, float f10) {
            view.setTranslationY(a(f10));
        }
    }

    public static class o extends q {
        @Override // v3.q
        public final void c(View view, float f10) {
            view.setTranslationZ(a(f10));
        }
    }

    public final float a(float f10) {
        return (float) this.f16979a.b(f10);
    }

    public void b(float f10, int i10) {
        int[] iArr = this.f16980b;
        if (iArr.length < this.d + 1) {
            this.f16980b = Arrays.copyOf(iArr, iArr.length * 2);
            float[] fArr = this.f16981c;
            this.f16981c = Arrays.copyOf(fArr, fArr.length * 2);
        }
        int[] iArr2 = this.f16980b;
        int i11 = this.d;
        iArr2[i11] = i10;
        this.f16981c[i11] = f10;
        this.d = i11 + 1;
    }

    public abstract void c(View view, float f10);

    /* JADX WARN: Code duplicated, block: B:30:0x009d  */
    public void d(int i10) {
        int i11 = this.d;
        if (i11 == 0) {
            return;
        }
        int[] iArr = this.f16980b;
        float[] fArr = this.f16981c;
        int[] iArr2 = new int[iArr.length + 10];
        iArr2[0] = i11 - 1;
        iArr2[1] = 0;
        int i12 = 2;
        while (i12 > 0) {
            int i13 = i12 - 1;
            int i14 = iArr2[i13];
            i12 = i13 - 1;
            int i15 = iArr2[i12];
            if (i14 < i15) {
                int i16 = iArr[i15];
                int i17 = i14;
                int i18 = i17;
                while (i17 < i15) {
                    int i19 = iArr[i17];
                    if (i19 <= i16) {
                        int i20 = iArr[i18];
                        iArr[i18] = i19;
                        iArr[i17] = i20;
                        float f10 = fArr[i18];
                        fArr[i18] = fArr[i17];
                        fArr[i17] = f10;
                        i18++;
                    }
                    i17++;
                }
                int i21 = iArr[i18];
                iArr[i18] = iArr[i15];
                iArr[i15] = i21;
                float f11 = fArr[i18];
                fArr[i18] = fArr[i15];
                fArr[i15] = f11;
                int i22 = i12 + 1;
                iArr2[i12] = i18 - 1;
                int i23 = i22 + 1;
                iArr2[i22] = i14;
                int i24 = i23 + 1;
                iArr2[i23] = i15;
                i12 = i24 + 1;
                iArr2[i24] = i18 + 1;
            }
        }
        int i25 = 1;
        for (int i26 = 1; i26 < this.d; i26++) {
            int[] iArr3 = this.f16980b;
            if (iArr3[i26 - 1] != iArr3[i26]) {
                i25++;
            }
        }
        double[] dArr = new double[i25];
        double[][] dArr2 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, i25, 1);
        int i27 = 0;
        for (int i28 = 0; i28 < this.d; i28++) {
            if (i28 > 0) {
                int[] iArr4 = this.f16980b;
                if (iArr4[i28] != iArr4[i28 - 1]) {
                    dArr[i27] = ((double) this.f16980b[i28]) * 0.01d;
                    dArr2[i27][0] = this.f16981c[i28];
                    i27++;
                }
            } else {
                dArr[i27] = ((double) this.f16980b[i28]) * 0.01d;
                dArr2[i27][0] = this.f16981c[i28];
                i27++;
            }
        }
        this.f16979a = u3.b.a(i10, dArr, dArr2);
    }

    public final String toString() {
        String string = this.f16982e;
        DecimalFormat decimalFormat = new DecimalFormat("##.##");
        for (int i10 = 0; i10 < this.d; i10++) {
            StringBuilder sbK = a.a.k(string, "[");
            sbK.append(this.f16980b[i10]);
            sbK.append(" , ");
            sbK.append(decimalFormat.format(this.f16981c[i10]));
            sbK.append("] ");
            string = sbK.toString();
        }
        return string;
    }
}
