package u3;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {

    public static class a extends b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final double f16436a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final double[] f16437b;

        public a(double d, double[] dArr) {
            this.f16436a = d;
            this.f16437b = dArr;
        }

        @Override // u3.b
        public final double b(double d) {
            return this.f16437b[0];
        }

        @Override // u3.b
        public final void c(double d, double[] dArr) {
            double[] dArr2 = this.f16437b;
            System.arraycopy(dArr2, 0, dArr, 0, dArr2.length);
        }

        @Override // u3.b
        public final void d(double d, float[] fArr) {
            int i10 = 0;
            while (true) {
                double[] dArr = this.f16437b;
                if (i10 >= dArr.length) {
                    return;
                }
                fArr[i10] = (float) dArr[i10];
                i10++;
            }
        }

        @Override // u3.b
        public final double e(double d) {
            return 0.0d;
        }

        @Override // u3.b
        public final void f(double d, double[] dArr) {
            for (int i10 = 0; i10 < this.f16437b.length; i10++) {
                dArr[i10] = 0.0d;
            }
        }

        @Override // u3.b
        public final double[] g() {
            return new double[]{this.f16436a};
        }
    }

    public static b a(int i10, double[] dArr, double[][] dArr2) {
        if (dArr.length == 1) {
            i10 = 2;
        }
        if (i10 != 0) {
            return i10 != 2 ? new d(dArr, dArr2) : new a(dArr[0], dArr2[0]);
        }
        return new e(dArr, dArr2);
    }

    public abstract double b(double d);

    public abstract void c(double d, double[] dArr);

    public abstract void d(double d, float[] fArr);

    public abstract double e(double d);

    public abstract void f(double d, double[] dArr);

    public abstract double[] g();
}
