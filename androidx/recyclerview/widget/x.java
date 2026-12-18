package androidx.recyclerview.widget;

/* JADX INFO: loaded from: classes.dex */
public abstract class x extends RecyclerView.l {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f4154g = true;

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public final boolean a(RecyclerView.d0 d0Var, RecyclerView.d0 d0Var2, RecyclerView.l.c cVar, RecyclerView.l.c cVar2) {
        int i10;
        int i11;
        int i12 = cVar.f3960a;
        int i13 = cVar.f3961b;
        if (d0Var2.shouldIgnore()) {
            int i14 = cVar.f3960a;
            i11 = cVar.f3961b;
            i10 = i14;
        } else {
            i10 = cVar2.f3960a;
            i11 = cVar2.f3961b;
        }
        k kVar = (k) this;
        if (d0Var == d0Var2) {
            return kVar.g(d0Var, i12, i13, i10, i11);
        }
        float translationX = d0Var.itemView.getTranslationX();
        float translationY = d0Var.itemView.getTranslationY();
        float alpha = d0Var.itemView.getAlpha();
        kVar.l(d0Var);
        d0Var.itemView.setTranslationX(translationX);
        d0Var.itemView.setTranslationY(translationY);
        d0Var.itemView.setAlpha(alpha);
        kVar.l(d0Var2);
        d0Var2.itemView.setTranslationX(-((int) ((i10 - i12) - translationX)));
        d0Var2.itemView.setTranslationY(-((int) ((i11 - i13) - translationY)));
        d0Var2.itemView.setAlpha(0.0f);
        kVar.f4080k.add(new k.a(d0Var, d0Var2, i12, i13, i10, i11));
        return true;
    }

    public abstract boolean g(RecyclerView.d0 d0Var, int i10, int i11, int i12, int i13);
}
