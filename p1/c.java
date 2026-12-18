package p1;

/* JADX INFO: loaded from: classes.dex */
public abstract class c extends a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int[] f15141c;
    public final float[] d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f15142e = 100;

    public c(float[] fArr, int[] iArr) {
        this.f15141c = null;
        this.d = null;
        if (iArr.length >= 2) {
            this.f15141c = iArr;
        }
        this.d = fArr;
    }
}
