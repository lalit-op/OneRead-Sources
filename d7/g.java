package d7;

/* JADX INFO: loaded from: classes.dex */
public final class g implements a<int[]> {
    @Override // d7.a
    public final int a() {
        return 4;
    }

    @Override // d7.a
    public final String b() {
        return "IntegerArrayPool";
    }

    @Override // d7.a
    public final int c(int[] iArr) {
        return iArr.length;
    }

    @Override // d7.a
    public final int[] newArray(int i10) {
        return new int[i10];
    }
}
