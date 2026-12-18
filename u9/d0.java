package u9;

import android.util.SparseArray;

/* JADX INFO: loaded from: classes.dex */
public final class d0<V> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ka.f<V> f16565c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final SparseArray<V> f16564b = new SparseArray<>();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f16563a = -1;

    public d0(h8.b bVar) {
        this.f16565c = bVar;
    }

    public final V a(int i10) {
        SparseArray<V> sparseArray;
        if (this.f16563a == -1) {
            this.f16563a = 0;
        }
        while (true) {
            int i11 = this.f16563a;
            sparseArray = this.f16564b;
            if (i11 <= 0 || i10 >= sparseArray.keyAt(i11)) {
                break;
            }
            this.f16563a--;
        }
        while (this.f16563a < sparseArray.size() - 1 && i10 >= sparseArray.keyAt(this.f16563a + 1)) {
            this.f16563a++;
        }
        return sparseArray.valueAt(this.f16563a);
    }
}
