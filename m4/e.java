package m4;

/* JADX INFO: loaded from: classes.dex */
public class e implements d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static e f14365c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f14366a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object[] f14367b;

    public /* synthetic */ e() {
    }

    public /* synthetic */ e(int i10) {
        if (i10 <= 0) {
            throw new IllegalArgumentException("The max pool size must be > 0");
        }
        this.f14367b = new Object[i10];
    }

    @Override // m4.d
    public boolean a(Object obj) {
        int i10;
        Object[] objArr;
        boolean z10;
        int i11 = 0;
        while (true) {
            i10 = this.f14366a;
            objArr = this.f14367b;
            if (i11 >= i10) {
                z10 = false;
                break;
            }
            if (objArr[i11] == obj) {
                z10 = true;
                break;
            }
            i11++;
        }
        if (z10) {
            throw new IllegalStateException("Already in the pool!");
        }
        if (i10 >= objArr.length) {
            return false;
        }
        objArr[i10] = obj;
        this.f14366a = i10 + 1;
        return true;
    }

    @Override // m4.d
    public Object b() {
        int i10 = this.f14366a;
        if (i10 <= 0) {
            return null;
        }
        int i11 = i10 - 1;
        Object[] objArr = this.f14367b;
        Object obj = objArr[i11];
        objArr[i11] = null;
        this.f14366a = i10 - 1;
        return obj;
    }
}
