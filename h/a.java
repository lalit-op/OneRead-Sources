package h;

import alldocumentreader.office.viewer.filereader.R;
import android.os.SystemClock;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11653a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f11654b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f11655c;
    public final /* synthetic */ Object d;

    public /* synthetic */ a(alldocumentreader.office.viewer.filereader.main.setting.a aVar, int i10, RecyclerView.d0 d0Var) {
        this.f11653a = 0;
        this.f11655c = aVar;
        this.f11654b = i10;
        this.d = d0Var;
    }

    public /* synthetic */ a(Object obj, int i10, int i11, Object obj2) {
        this.f11653a = i11;
        this.f11655c = obj;
        this.d = obj2;
        this.f11654b = i10;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        lh.l<? super Integer, eh.d> lVar;
        int i10 = this.f11653a;
        int i11 = this.f11654b;
        Object obj = this.d;
        Object obj2 = this.f11655c;
        switch (i10) {
            case 0:
                alldocumentreader.office.viewer.filereader.main.setting.a aVar = (alldocumentreader.office.viewer.filereader.main.setting.a) obj2;
                RecyclerView.d0 d0Var = (RecyclerView.d0) obj;
                kotlin.jvm.internal.f.f(aVar, fd.b.t("BmgHc0Ew", "CStgKmnW"));
                kotlin.jvm.internal.f.f(d0Var, fd.b.t("VmgBbAFlcg==", "SqYU4x4t"));
                int i12 = aVar.f498h;
                aVar.f498h = i11;
                int size = aVar.f500j.size();
                for (int i13 = 0; i13 < size; i13++) {
                    if (i13 == i12) {
                        aVar.notifyItemChanged(i13);
                        alldocumentreader.office.viewer.filereader.main.setting.a.C0006a c0006a = (alldocumentreader.office.viewer.filereader.main.setting.a.C0006a) d0Var;
                        c0006a.d.setVisibility(0);
                        c0006a.f503c.setTextColor(aVar.f497g.getResources().getColor(R.color.colorAccent));
                        aVar.f502l.invoke(Integer.valueOf(i12), Integer.valueOf(i11));
                    }
                    break;
                }
                alldocumentreader.office.viewer.filereader.main.setting.a.C0006a c0006a2 = (alldocumentreader.office.viewer.filereader.main.setting.a.C0006a) d0Var;
                c0006a2.d.setVisibility(0);
                c0006a2.f503c.setTextColor(aVar.f497g.getResources().getColor(R.color.colorAccent));
                aVar.f502l.invoke(Integer.valueOf(i12), Integer.valueOf(i11));
                break;
            case 1:
                i.g gVar = (i.g) obj2;
                alldocumentreader.office.viewer.filereader.pages.list.e eVar = (alldocumentreader.office.viewer.filereader.pages.list.e) obj;
                String str = alldocumentreader.office.viewer.filereader.pages.list.e.f806k;
                kotlin.jvm.internal.f.f(gVar, fd.b.t("VmkaZW0=", "baar8dmQ"));
                kotlin.jvm.internal.f.f(eVar, fd.b.t("QmhQc28w", "FC69KwfG"));
                boolean z10 = !gVar.f12255e;
                gVar.f12255e = z10;
                if (z10) {
                    for (Object obj3 : eVar.f807g) {
                        if ((obj3 instanceof i.g) && !kotlin.jvm.internal.f.a(obj3, gVar)) {
                            ((i.g) obj3).f12255e = false;
                        }
                    }
                }
                eVar.notifyDataSetChanged();
                if (gVar.f12255e && (lVar = eVar.f809i) != null) {
                    lVar.invoke(Integer.valueOf(i11));
                    break;
                }
                break;
            default:
                alldocumentreader.office.viewer.filereader.pages.list.i iVar = (alldocumentreader.office.viewer.filereader.pages.list.i) obj2;
                e0.d dVar = (e0.d) obj;
                kotlin.jvm.internal.f.f(iVar, fd.b.t("BmgHc0Ew", "jUSKzqbg"));
                kotlin.jvm.internal.f.f(dVar, fd.b.t("QGQsdGE=", "JOKpWZZB"));
                if (iVar.f837o) {
                    dVar.d = !dVar.d;
                    iVar.c(i11);
                } else {
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    if (jElapsedRealtime - iVar.f838p > iVar.f839q) {
                        iVar.f838p = jElapsedRealtime;
                    }
                }
                iVar.f835m.a(dVar);
                break;
        }
    }
}
