package u8;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.Ordering;
import u9.e0;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e implements ka.l.a, ia.d.g.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16494a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f16495b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f16496c;

    public /* synthetic */ e(int i10, Object obj, boolean z10) {
        this.f16494a = i10;
        this.f16495b = obj;
        this.f16496c = z10;
    }

    @Override // ia.d.g.a
    public final ImmutableList a(int i10, e0 e0Var, int[] iArr) {
        ia.d.c cVar = (ia.d.c) this.f16495b;
        boolean z10 = this.f16496c;
        Ordering<Integer> ordering = ia.d.d;
        ImmutableList.a aVarBuilder = ImmutableList.builder();
        for (int i11 = 0; i11 < e0Var.f16567a; i11++) {
            aVarBuilder.c(new ia.d.a(i10, e0Var, i11, cVar, iArr[i11], z10));
        }
        return aVarBuilder.f();
    }

    @Override // ka.l.a
    public final void invoke(Object obj) {
        switch (this.f16494a) {
            case 0:
                ((b) obj).C();
                break;
            default:
                ((b) obj).n();
                break;
        }
    }
}
