package qd;

import android.content.Context;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class h implements me.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15606a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f15607b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f15608c;

    public /* synthetic */ h(int i10, Object obj, Object obj2) {
        this.f15606a = i10;
        this.f15607b = obj;
        this.f15608c = obj2;
    }

    @Override // me.b
    public final Object get() {
        int i10 = this.f15606a;
        Object obj = this.f15608c;
        Object obj2 = this.f15607b;
        switch (i10) {
            case 0:
                k kVar = (k) obj2;
                c cVar = (c) obj;
                kVar.getClass();
                return cVar.f15596f.g(new s(cVar, kVar));
            default:
                return new le.i((Context) obj2, (String) obj);
        }
    }
}
