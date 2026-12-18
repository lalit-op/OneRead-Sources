package j9;

/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f13021a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f13022b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f13023c = 0;
    public int[] d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f13024e;

    public i() {
        int[] iArr = new int[16];
        this.d = iArr;
        this.f13024e = iArr.length - 1;
    }

    public final void a(int i10) {
        int i11 = this.f13023c;
        int[] iArr = this.d;
        if (i11 == iArr.length) {
            int length = iArr.length << 1;
            if (length < 0) {
                throw new IllegalStateException();
            }
            int[] iArr2 = new int[length];
            int length2 = iArr.length;
            int i12 = this.f13021a;
            int i13 = length2 - i12;
            System.arraycopy(iArr, i12, iArr2, 0, i13);
            System.arraycopy(this.d, 0, iArr2, i13, i12);
            this.f13021a = 0;
            this.f13022b = this.f13023c - 1;
            this.d = iArr2;
            this.f13024e = length - 1;
        }
        int i14 = (this.f13022b + 1) & this.f13024e;
        this.f13022b = i14;
        this.d[i14] = i10;
        this.f13023c++;
    }
}
