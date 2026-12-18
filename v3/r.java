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
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public u3.b f16986a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f16989e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f16990f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f16993i;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f16987b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int[] f16988c = new int[10];
    public final float[][] d = (float[][]) Array.newInstance((Class<?>) Float.TYPE, 10, 3);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float[] f16991g = new float[3];

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f16992h = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f16994j = Float.NaN;

    public static class a extends r {
        @Override // v3.r
        public final boolean d(float f10, long j10, View view, j3.c cVar) {
            view.setAlpha(b(f10, j10, view, cVar));
            return this.f16992h;
        }
    }

    public static class b extends r {

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final SparseArray<ConstraintAttribute> f16995k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public final SparseArray<float[]> f16996l = new SparseArray<>();

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public float[] f16997m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public float[] f16998n;

        public b(String str, SparseArray<ConstraintAttribute> sparseArray) {
            String str2 = str.split(",")[1];
            this.f16995k = sparseArray;
        }

        @Override // v3.r
        public final void c(float f10, float f11, float f12, int i10, int i11) {
            throw new RuntimeException("don't call for custom attribute call setPoint(pos, ConstraintAttribute,...)");
        }

        @Override // v3.r
        public final boolean d(float f10, long j10, View view, j3.c cVar) {
            this.f16986a.d(f10, this.f16997m);
            float[] fArr = this.f16997m;
            float f11 = fArr[fArr.length - 2];
            float f12 = fArr[fArr.length - 1];
            float f13 = (float) (((((j10 - this.f16993i) * 1.0E-9d) * ((double) f11)) + ((double) this.f16994j)) % 1.0d);
            this.f16994j = f13;
            this.f16993i = j10;
            float fA = a(f13);
            this.f16992h = false;
            int i10 = 0;
            while (true) {
                float[] fArr2 = this.f16998n;
                if (i10 >= fArr2.length) {
                    break;
                }
                boolean z10 = this.f16992h;
                float f14 = this.f16997m[i10];
                this.f16992h = z10 | (((double) f14) != 0.0d);
                fArr2[i10] = (f14 * fA) + f12;
                i10++;
            }
            this.f16995k.valueAt(0).g(view, this.f16998n);
            if (f11 != 0.0f) {
                this.f16992h = true;
            }
            return this.f16992h;
        }

        @Override // v3.r
        public final void e(int i10) {
            SparseArray<ConstraintAttribute> sparseArray = this.f16995k;
            int size = sparseArray.size();
            int iD = sparseArray.valueAt(0).d();
            double[] dArr = new double[size];
            int i11 = iD + 2;
            this.f16997m = new float[i11];
            this.f16998n = new float[iD];
            double[][] dArr2 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, size, i11);
            for (int i12 = 0; i12 < size; i12++) {
                int iKeyAt = sparseArray.keyAt(i12);
                ConstraintAttribute constraintAttributeValueAt = sparseArray.valueAt(i12);
                float[] fArrValueAt = this.f16996l.valueAt(i12);
                dArr[i12] = ((double) iKeyAt) * 0.01d;
                constraintAttributeValueAt.c(this.f16997m);
                int i13 = 0;
                while (true) {
                    float[] fArr = this.f16997m;
                    if (i13 < fArr.length) {
                        dArr2[i12][i13] = fArr[i13];
                        i13++;
                    }
                }
                double[] dArr3 = dArr2[i12];
                dArr3[iD] = fArrValueAt[0];
                dArr3[iD + 1] = fArrValueAt[1];
            }
            this.f16986a = u3.b.a(i10, dArr, dArr2);
        }
    }

    public static class c extends r {
        @Override // v3.r
        public final boolean d(float f10, long j10, View view, j3.c cVar) {
            view.setElevation(b(f10, j10, view, cVar));
            return this.f16992h;
        }
    }

    public static class d extends r {
        @Override // v3.r
        public final boolean d(float f10, long j10, View view, j3.c cVar) {
            return this.f16992h;
        }
    }

    public static class e extends r {

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public boolean f16999k = false;

        @Override // v3.r
        public final boolean d(float f10, long j10, View view, j3.c cVar) {
            Method method;
            if (view instanceof MotionLayout) {
                ((MotionLayout) view).setProgress(b(f10, j10, view, cVar));
            } else {
                if (this.f16999k) {
                    return false;
                }
                try {
                    method = view.getClass().getMethod("setProgress", Float.TYPE);
                } catch (NoSuchMethodException unused) {
                    this.f16999k = true;
                    method = null;
                }
                if (method != null) {
                    try {
                        method.invoke(view, Float.valueOf(b(f10, j10, view, cVar)));
                    } catch (IllegalAccessException | InvocationTargetException e4) {
                        Log.e("SplineSet", "unable to setProgress", e4);
                    }
                }
            }
            return this.f16992h;
        }
    }

    public static class f extends r {
        @Override // v3.r
        public final boolean d(float f10, long j10, View view, j3.c cVar) {
            view.setRotation(b(f10, j10, view, cVar));
            return this.f16992h;
        }
    }

    public static class g extends r {
        @Override // v3.r
        public final boolean d(float f10, long j10, View view, j3.c cVar) {
            view.setRotationX(b(f10, j10, view, cVar));
            return this.f16992h;
        }
    }

    public static class h extends r {
        @Override // v3.r
        public final boolean d(float f10, long j10, View view, j3.c cVar) {
            view.setRotationY(b(f10, j10, view, cVar));
            return this.f16992h;
        }
    }

    public static class i extends r {
        @Override // v3.r
        public final boolean d(float f10, long j10, View view, j3.c cVar) {
            view.setScaleX(b(f10, j10, view, cVar));
            return this.f16992h;
        }
    }

    public static class j extends r {
        @Override // v3.r
        public final boolean d(float f10, long j10, View view, j3.c cVar) {
            view.setScaleY(b(f10, j10, view, cVar));
            return this.f16992h;
        }
    }

    public static class k extends r {
        @Override // v3.r
        public final boolean d(float f10, long j10, View view, j3.c cVar) {
            view.setTranslationX(b(f10, j10, view, cVar));
            return this.f16992h;
        }
    }

    public static class l extends r {
        @Override // v3.r
        public final boolean d(float f10, long j10, View view, j3.c cVar) {
            view.setTranslationY(b(f10, j10, view, cVar));
            return this.f16992h;
        }
    }

    public static class m extends r {
        @Override // v3.r
        public final boolean d(float f10, long j10, View view, j3.c cVar) {
            view.setTranslationZ(b(f10, j10, view, cVar));
            return this.f16992h;
        }
    }

    public final float a(float f10) {
        float fAbs;
        switch (this.f16987b) {
            case 1:
                return Math.signum(f10 * 6.2831855f);
            case 2:
                fAbs = Math.abs(f10);
                break;
            case 3:
                return (((f10 * 2.0f) + 1.0f) % 2.0f) - 1.0f;
            case 4:
                fAbs = ((f10 * 2.0f) + 1.0f) % 2.0f;
                break;
            case 5:
                return (float) Math.cos(f10 * 6.2831855f);
            case 6:
                float fAbs2 = 1.0f - Math.abs(((f10 * 4.0f) % 4.0f) - 2.0f);
                fAbs = fAbs2 * fAbs2;
                break;
            default:
                return (float) Math.sin(f10 * 6.2831855f);
        }
        return 1.0f - fAbs;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0053  */
    public final float b(float f10, long j10, View view, j3.c cVar) {
        HashMap map;
        float f11;
        float f12;
        float[] fArr = this.f16991g;
        this.f16986a.d(f10, fArr);
        boolean z10 = true;
        float f13 = fArr[1];
        if (f13 == 0.0f) {
            this.f16992h = false;
            return fArr[2];
        }
        if (Float.isNaN(this.f16994j)) {
            String str = this.f16990f;
            if (((HashMap) cVar.f12735a).containsKey(view)) {
                HashMap map2 = (HashMap) ((HashMap) cVar.f12735a).get(view);
                if (map2.containsKey(str)) {
                    float[] fArr2 = (float[]) map2.get(str);
                    if (fArr2.length > 0) {
                        f12 = fArr2[0];
                    } else {
                        f12 = Float.NaN;
                    }
                } else {
                    f12 = Float.NaN;
                }
            } else {
                f12 = Float.NaN;
            }
            this.f16994j = f12;
            if (Float.isNaN(f12)) {
                this.f16994j = 0.0f;
            }
        }
        float f14 = (float) (((((j10 - this.f16993i) * 1.0E-9d) * ((double) f13)) + ((double) this.f16994j)) % 1.0d);
        this.f16994j = f14;
        String str2 = this.f16990f;
        if (((HashMap) cVar.f12735a).containsKey(view)) {
            map = (HashMap) ((HashMap) cVar.f12735a).get(view);
            if (map.containsKey(str2)) {
                float[] fArrCopyOf = (float[]) map.get(str2);
                if (fArrCopyOf.length <= 0) {
                    fArrCopyOf = Arrays.copyOf(fArrCopyOf, 1);
                }
                fArrCopyOf[0] = f14;
                map.put(str2, fArrCopyOf);
            } else {
                map.put(str2, new float[]{f14});
            }
            this.f16993i = j10;
            f11 = fArr[0];
            float fA = (a(this.f16994j) * f11) + fArr[2];
            if (f11 == 0.0f && f13 == 0.0f) {
                z10 = false;
            }
            this.f16992h = z10;
            return fA;
        }
        map = new HashMap();
        map.put(str2, new float[]{f14});
        ((HashMap) cVar.f12735a).put(view, map);
        this.f16993i = j10;
        f11 = fArr[0];
        float fA2 = (a(this.f16994j) * f11) + fArr[2];
        if (f11 == 0.0f) {
            z10 = false;
        }
        this.f16992h = z10;
        return fA2;
    }

    public void c(float f10, float f11, float f12, int i10, int i11) {
        int i12 = this.f16989e;
        this.f16988c[i12] = i10;
        float[] fArr = this.d[i12];
        fArr[0] = f10;
        fArr[1] = f11;
        fArr[2] = f12;
        this.f16987b = Math.max(this.f16987b, i11);
        this.f16989e++;
    }

    public abstract boolean d(float f10, long j10, View view, j3.c cVar);

    public void e(int i10) {
        float[][] fArr;
        int i11 = this.f16989e;
        if (i11 == 0) {
            Log.e("SplineSet", "Error no points added to " + this.f16990f);
            return;
        }
        int[] iArr = this.f16988c;
        int[] iArr2 = new int[iArr.length + 10];
        iArr2[0] = i11 - 1;
        iArr2[1] = 0;
        int i12 = 2;
        while (true) {
            fArr = this.d;
            if (i12 <= 0) {
                break;
            }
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
                        float[] fArr2 = fArr[i18];
                        fArr[i18] = fArr[i17];
                        fArr[i17] = fArr2;
                        i18++;
                    }
                    i17++;
                }
                int i21 = iArr[i18];
                iArr[i18] = iArr[i15];
                iArr[i15] = i21;
                float[] fArr3 = fArr[i18];
                fArr[i18] = fArr[i15];
                fArr[i15] = fArr3;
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
        int i25 = 0;
        for (int i26 = 1; i26 < iArr.length; i26++) {
            if (iArr[i26] != iArr[i26 - 1]) {
                i25++;
            }
        }
        if (i25 == 0) {
            i25 = 1;
        }
        double[] dArr = new double[i25];
        double[][] dArr2 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, i25, 3);
        int i27 = 0;
        for (int i28 = 0; i28 < this.f16989e; i28++) {
            if (i28 <= 0 || iArr[i28] != iArr[i28 - 1]) {
                dArr[i27] = ((double) iArr[i28]) * 0.01d;
                double[] dArr3 = dArr2[i27];
                float[] fArr4 = fArr[i28];
                dArr3[0] = fArr4[0];
                dArr3[1] = fArr4[1];
                dArr3[2] = fArr4[2];
                i27++;
            }
        }
        this.f16986a = u3.b.a(i10, dArr, dArr2);
    }

    public final String toString() {
        String string = this.f16990f;
        DecimalFormat decimalFormat = new DecimalFormat("##.##");
        for (int i10 = 0; i10 < this.f16989e; i10++) {
            StringBuilder sbK = a.a.k(string, "[");
            sbK.append(this.f16988c[i10]);
            sbK.append(" , ");
            sbK.append(decimalFormat.format(this.d[i10]));
            sbK.append("] ");
            string = sbK.toString();
        }
        return string;
    }
}
