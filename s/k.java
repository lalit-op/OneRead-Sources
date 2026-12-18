package s;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class k implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15928a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l f15929b;

    public /* synthetic */ k(l lVar, int i10) {
        this.f15928a = i10;
        this.f15929b = lVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i10 = this.f15928a;
        l lVar = this.f15929b;
        switch (i10) {
            case 0:
                kotlin.jvm.internal.f.f(lVar, fd.b.t("PWgkc1Yw", "X9IMrI8i"));
                lVar.f15936q.b(lVar.f15935p);
                lVar.dismiss();
                break;
            default:
                kotlin.jvm.internal.f.f(lVar, fd.b.t("BmgHc0Ew", "t5DbGsUt"));
                lVar.f15936q.e(lVar.f15935p);
                lVar.dismiss();
                break;
        }
    }
}
