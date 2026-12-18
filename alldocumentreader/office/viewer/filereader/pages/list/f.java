package alldocumentreader.office.viewer.filereader.pages.list;

import alldocumentreader.office.viewer.filereader.R;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class f extends i {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final Context f824r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public ArrayList<e0.d> f825s;
    public boolean t;

    public static final class a extends RecyclerView.d0 {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final AppCompatImageView f826c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(View view) {
            super(view);
            fd.b.t("IXQxbRNpA3c=", "tlHTEfc2");
            View viewFindViewById = view.findViewById(R.id.iv_close);
            kotlin.jvm.internal.f.e(viewFindViewById, fd.b.t("DXQobTJpKHceZiRuMFYjZRFCL0kmKCEuImRsaTJfKWwLcygp", "Ixz2KBDJ"));
            this.f826c = (AppCompatImageView) viewFindViewById;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(Context context, ArrayList<e0.d> arrayList, i.b bVar) {
        super(context, arrayList, bVar);
        kotlin.jvm.internal.f.f(context, fd.b.t("Cm8idC94dA==", "pyiLJn7z"));
        fd.b.t("AGE5YShpPnQ=", "YTrIXrBh");
        kotlin.jvm.internal.f.f(bVar, fd.b.t("Bmk7dABuCHI=", "4cjHemO9"));
        this.f824r = context;
        this.f825s = arrayList;
        this.t = com.drojian.pdfscanner.baselib.utils.d.f5680b.a(alldocumentreader.office.viewer.filereader.data.b.x.a(context).f380a).c(0L, alldocumentreader.office.viewer.filereader.data.b.D) <= 0;
    }

    @Override // alldocumentreader.office.viewer.filereader.pages.list.i
    public final String f(e0.d dVar) {
        fd.b.t("FGkCZShvPmVs", "nab3QeHq");
        StringBuilder sb2 = new StringBuilder();
        long j10 = dVar.f10474e;
        Context context = this.f824r;
        sb2.append(rb.a.D(context, j10));
        sb2.append(' ');
        sb2.append(a.m.U(context, dVar.f10477h));
        return sb2.toString();
    }

    @Override // alldocumentreader.office.viewer.filereader.pages.list.i
    public final int g(e0.d dVar) {
        kotlin.jvm.internal.f.f(dVar, fd.b.t("E2kLZRlvFGVs", "EWugTpM7"));
        boolean z10 = this.t;
        int iG = super.g(dVar);
        return z10 ? iG + 1 : iG;
    }

    @Override // alldocumentreader.office.viewer.filereader.pages.list.i, androidx.recyclerview.widget.RecyclerView.g
    public final int getItemCount() {
        return this.t ? this.f825s.size() + 1 : this.f825s.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    public final int getItemViewType(int i10) {
        return (i10 == 0 && this.t) ? 1 : 2;
    }

    @Override // alldocumentreader.office.viewer.filereader.pages.list.i, androidx.recyclerview.widget.RecyclerView.g
    public final void onBindViewHolder(RecyclerView.d0 d0Var, int i10) {
        kotlin.jvm.internal.f.f(d0Var, fd.b.t("D28aZCBy", "mRgvEUG9"));
        if (d0Var instanceof a) {
            ((a) d0Var).f826c.setOnClickListener(new a.f(this, 14));
        } else if (d0Var instanceof i.a) {
            e0.d dVar = this.t ? this.f825s.get(i10 - 1) : this.f825s.get(i10);
            kotlin.jvm.internal.f.e(dVar, fd.b.t("PGZUKC5zImFGZQt0J2VfdDNvGUgVYVJlpIDNXWZlFHMwIBBhM2EmaUN0EXA8c1h0M28ZXQ==", "EHUtGjNW"));
            o((i.a) d0Var, dVar, i10);
        }
    }

    @Override // alldocumentreader.office.viewer.filereader.pages.list.i, androidx.recyclerview.widget.RecyclerView.g
    public final void onBindViewHolder(RecyclerView.d0 d0Var, int i10, List<Object> list) {
        ArrayList<e0.d> arrayList;
        kotlin.jvm.internal.f.f(d0Var, fd.b.t("Im8qZFdy", "hqJF2j7i"));
        kotlin.jvm.internal.f.f(list, fd.b.t("FGE0bAthKXM=", "yOEVIXzx"));
        if (list.isEmpty()) {
            super.onBindViewHolder(d0Var, i10, list);
            return;
        }
        if (d0Var instanceof i.a) {
            if (this.t) {
                arrayList = this.f825s;
                i10--;
            } else {
                arrayList = this.f825s;
            }
            e0.d dVar = arrayList.get(i10);
            kotlin.jvm.internal.f.e(dVar, fd.b.t("G2ZOKAxzEmEmZTl0J2UGdFpvXEgmYSllsYDqXVhlVHMXIAphEWEWaSN0I3A8cwF0Wm9cXQ==", "SLx88cWa"));
            i.a aVar = (i.a) d0Var;
            aVar.f846j.setVisibility(dVar.d() ? 0 : 8);
            aVar.f847k.setVisibility(dVar.d() ? 0 : 8);
        }
    }

    @Override // alldocumentreader.office.viewer.filereader.pages.list.i, androidx.recyclerview.widget.RecyclerView.g
    public final RecyclerView.d0 onCreateViewHolder(ViewGroup viewGroup, int i10) {
        kotlin.jvm.internal.f.f(viewGroup, fd.b.t("AmEcZQt0", "BfGdt70u"));
        if (i10 != 1) {
            return super.onCreateViewHolder(viewGroup, i10);
        }
        View viewInflate = this.f836n.inflate(R.layout.item_rcv_support_file_list_attention, viewGroup, false);
        kotlin.jvm.internal.f.e(viewInflate, fd.b.t("CGE0bxF0BG5WbCx0MXJkaQhmOmE2ZVtSh4DiYSx0MW4QaSJuSCA9YUJlI3R4ICxhCnMzKQ==", "u3E3eDXT"));
        return new a(viewInflate);
    }

    @Override // alldocumentreader.office.viewer.filereader.pages.list.i
    public final void p(ArrayList<e0.d> arrayList) {
        kotlin.jvm.internal.f.f(arrayList, fd.b.t("XWFNYT5pH3Q=", "AX99rlv7"));
        this.f825s = arrayList;
        super.p(arrayList);
    }
}
