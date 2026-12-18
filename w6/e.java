package w6;

import android.content.Context;
import android.view.View;
import b0.p;

/* JADX INFO: loaded from: classes.dex */
public final class e implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ah.a f17527a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f17528b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ bh.a f17529c;
    public final /* synthetic */ g d;

    public e(c cVar, ah.a aVar, Context context, q6.b bVar) {
        this.d = cVar;
        this.f17527a = aVar;
        this.f17528b = context;
        this.f17529c = bVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        g gVar = this.d;
        gVar.f17541l.dismiss();
        int i10 = gVar.f17543n;
        bh.a aVar = this.f17529c;
        if (i10 <= 4) {
            if (aVar != null) {
                aVar.e(i10);
                fd.b.t("M3AeUgR0P18+ZXc=", "064aVv4X");
                fd.b.t("Im4paVJl", "Bzwe9JT8");
                fd.b.t("NmU7aQF3Og==", "PPlhZhKB");
                aVar.c();
                return;
            }
            return;
        }
        ah.a aVar2 = this.f17527a;
        aVar2.getClass();
        h.a(this.f17528b, aVar2);
        if (aVar != null) {
            aVar.a(gVar.f17543n);
            fd.b.t("MnA1Uix0XF9eZXc=", "XfsEM9Am");
            fd.b.t("PmkFZQ==", "JjrIlSAy");
            fd.b.t("NmU7aQF3Og==", "d3LkboMU");
            aVar.c();
        }
        p pVar = gVar.f17541l;
        if (pVar == null || !pVar.isShowing()) {
            return;
        }
        gVar.f17541l.dismiss();
    }
}
