package ma;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f14419a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f14420b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f14421c;
    public final boolean d;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final b[] f14422a;

        public a(b... bVarArr) {
            this.f14422a = bVarArr;
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f14423a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f14424b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final float[] f14425c;
        public final float[] d;

        public b(int i10, float[] fArr, float[] fArr2, int i11) {
            this.f14423a = i10;
            ka.a.c(((long) fArr.length) * 2 == ((long) fArr2.length) * 3);
            this.f14425c = fArr;
            this.d = fArr2;
            this.f14424b = i11;
        }
    }

    public d() {
        throw null;
    }

    public d(a aVar, a aVar2, int i10) {
        this.f14419a = aVar;
        this.f14420b = aVar2;
        this.f14421c = i10;
        this.d = aVar == aVar2;
    }
}
