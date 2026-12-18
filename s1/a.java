package s1;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f15949a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public short f15950b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public b[] f15951c;
    public byte d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public byte f15952e;

    public final b a(int i10) {
        b[] bVarArr = this.f15951c;
        if (i10 < bVarArr.length) {
            return bVarArr[i10];
        }
        return null;
    }
}
