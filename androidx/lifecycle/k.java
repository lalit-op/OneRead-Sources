package androidx.lifecycle;

/* JADX INFO: loaded from: classes.dex */
public class k<T> extends LiveData<T> {
    @Override // androidx.lifecycle.LiveData
    public void c(T t) {
        LiveData.a("setValue");
        this.f3856e++;
        this.f3855c = t;
        b(null);
    }
}
