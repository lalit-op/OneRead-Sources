package mb;

/* JADX INFO: loaded from: classes.dex */
public abstract class n<A, ResultT> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final lb.d[] f14520a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f14521b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f14522c;

    public static class a<A, ResultT> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public l<A, zb.h<ResultT>> f14523a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public lb.d[] f14525c;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f14524b = true;
        public int d = 0;
    }

    public n(lb.d[] dVarArr, boolean z10, int i10) {
        this.f14520a = dVarArr;
        boolean z11 = false;
        if (dVarArr != null && z10) {
            z11 = true;
        }
        this.f14521b = z11;
        this.f14522c = i10;
    }
}
