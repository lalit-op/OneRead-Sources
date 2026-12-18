package alldocumentreader.office.viewer.filereader.pages.list;

import alldocumentreader.office.viewer.filereader.R;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlinx.coroutines.a0;

/* JADX INFO: loaded from: classes.dex */
public class i extends alldocumentreader.office.viewer.filereader.pages.list.a {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Context f833k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public ArrayList<e0.d> f834l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final b f835m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final LayoutInflater f836n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f837o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public long f838p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final int f839q;

    public static final class a extends RecyclerView.d0 {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final AppCompatImageView f840c;
        public final AppCompatTextView d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final AppCompatTextView f841e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final LottieAnimationView f842f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final LinearLayout f843g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final AppCompatImageView f844h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final AppCompatImageView f845i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final AppCompatImageView f846j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final View f847k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public final View f848l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(View view) {
            super(view);
            fd.b.t("G3QLbTNpP3c=", "Va3M1Ucd");
            View viewFindViewById = view.findViewById(R.id.iv_icon);
            kotlin.jvm.internal.f.e(viewFindViewById, fd.b.t("UHQnbR5pA3ceZiNuN1ZYZS1CDkkUKGQuL2RFaTBfEWNWbik=", "pW9BHfKs"));
            this.f840c = (AppCompatImageView) viewFindViewById;
            View viewFindViewById2 = view.findViewById(R.id.tv_name);
            kotlin.jvm.internal.f.e(viewFindViewById2, fd.b.t("DHQ3bRNpIXceZiNuN1ZYZS1CDkkUKGQuL2RFdDBfFmEIZSk=", "qreRED7g"));
            this.d = (AppCompatTextView) viewFindViewById2;
            View viewFindViewById3 = view.findViewById(R.id.tv_hint);
            kotlin.jvm.internal.f.e(viewFindViewById3, fd.b.t("DXQobTJpKHceZiRuMFYjZRFCL0kmKCEuO2RgdEBfGGkKdCk=", "p6MiRN6p"));
            this.f841e = (AppCompatTextView) viewFindViewById3;
            View viewFindViewById4 = view.findViewById(R.id.lt_favorite);
            kotlin.jvm.internal.f.e(viewFindViewById4, fd.b.t("DXQobTJpKHceZiRuMFYjZRFCL0kmKCEuO2RabExfPmESbz9pEGUp", "zDOTRt8X"));
            this.f842f = (LottieAnimationView) viewFindViewById4;
            View viewFindViewById5 = view.findViewById(R.id.ll_favorite);
            kotlin.jvm.internal.f.e(viewFindViewById5, fd.b.t("G3QLbTNpP3d+ZhFuN1YBZURCS0knKB8uPGRPbDxfFmEEbxxpEWUp", "UaPpLxYe"));
            this.f843g = (LinearLayout) viewFindViewById5;
            View viewFindViewById6 = view.findViewById(R.id.iv_more);
            kotlin.jvm.internal.f.e(viewFindViewById6, fd.b.t("I3RRbR5pBnceZiNuN1ZYZS1CDkkUKGQuL2RFaTBfFW84ZSk=", "hnJ4HcHn"));
            this.f844h = (AppCompatImageView) viewFindViewById6;
            View viewFindViewById7 = view.findViewById(R.id.iv_select);
            kotlin.jvm.internal.f.e(viewFindViewById7, fd.b.t("G3QLbTNpP3d+ZhFuN1YBZURCS0knKB8uG2RWaTFfQGUeZQ10KQ==", "rxG3Hh5e"));
            this.f845i = (AppCompatImageView) viewFindViewById7;
            View viewFindViewById8 = view.findViewById(R.id.iv_lock);
            kotlin.jvm.internal.f.e(viewFindViewById8, fd.b.t("G3QLbTNpP3d+ZhFuN1YBZURCS0knKB8uHGRWaRtfDm8Rayk=", "uxmbeMxa"));
            this.f846j = (AppCompatImageView) viewFindViewById8;
            View viewFindViewById9 = view.findViewById(R.id.lock_line);
            kotlin.jvm.internal.f.e(viewFindViewById9, fd.b.t("G3QLbTNpP3d+ZhFuN1YBZURCS0knKB8uIGRhbA5jKl8eaQBlKQ==", "IOaA8Ry5"));
            this.f847k = viewFindViewById9;
            View viewFindViewById10 = view.findViewById(R.id.divider_line);
            kotlin.jvm.internal.f.e(viewFindViewById10, fd.b.t("G3QLbTNpP3d+ZhFuN1YBZURCS0knKB8uLWR2ZFx2AGQXcjFsDG4/KQ==", "DX5iOoNE"));
            this.f848l = viewFindViewById10;
        }
    }

    public interface b {
        void a(e0.d dVar);

        void b(e0.d dVar);

        void c(e0.d dVar);

        void r(e0.d dVar);
    }

    public i(Context context, ArrayList<e0.d> arrayList, b bVar) {
        kotlin.jvm.internal.f.f(context, fd.b.t("EW8AdAB4dA==", "2MaFbROB"));
        kotlin.jvm.internal.f.f(arrayList, fd.b.t("VWEHYQppA3Q=", "Hq1sFpNf"));
        kotlin.jvm.internal.f.f(bVar, fd.b.t("HmkddABuP3I=", "gX0VU8wT"));
        this.f833k = context;
        this.f834l = arrayList;
        this.f835m = bVar;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        kotlin.jvm.internal.f.e(layoutInflaterFrom, fd.b.t("FHIBbU1jNW4kZQB0KQ==", "M5upx7TF"));
        this.f836n = layoutInflaterFrom;
        this.f839q = 100;
    }

    public final void e() {
        Iterator<e0.d> it = this.f834l.iterator();
        while (it.hasNext()) {
            it.next().d = false;
        }
        b();
    }

    public String f(e0.d dVar) {
        fd.b.t("AmkhZSlvKWVs", "zuJxTEPj");
        StringBuilder sb2 = new StringBuilder();
        long j10 = dVar.f10474e;
        Context context = this.f833k;
        sb2.append(rb.a.D(context, j10));
        sb2.append(' ');
        sb2.append(a.m.U(context, dVar.f10477h));
        return sb2.toString();
    }

    public int g(e0.d dVar) {
        kotlin.jvm.internal.f.f(dVar, fd.b.t("FGkCZShvPmVs", "avprEO3X"));
        int size = this.f834l.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (kotlin.jvm.internal.f.a(this.f834l.get(i10), dVar)) {
                return i10;
            }
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    public int getItemCount() {
        return this.f834l.size();
    }

    public final ArrayList<e0.d> h() {
        ArrayList<e0.d> arrayList = new ArrayList<>();
        int size = this.f834l.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (this.f834l.get(i10).d) {
                arrayList.add(this.f834l.get(i10));
            }
        }
        return arrayList;
    }

    public final int i() {
        Iterator<e0.d> it = this.f834l.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            if (it.next().d) {
                i10++;
            }
        }
        return i10;
    }

    public final boolean j() {
        Iterator<e0.d> it = this.f834l.iterator();
        while (it.hasNext()) {
            if (!it.next().d) {
                return false;
            }
        }
        return true;
    }

    public void k(e0.d dVar) {
        fd.b.t("MmlVZTtvDmVs", "DFT9vjWl");
        n(true, dVar);
    }

    public final void l(List<e0.d> list) {
        boolean z10;
        kotlin.jvm.internal.f.f(list, fd.b.t("HGULZCFlNkY5bB1NPGQNbH9pQXQ=", "CMWAXS2D"));
        try {
            ArrayList arrayList = new ArrayList();
            int size = this.f834l.size();
            for (int i10 = 0; i10 < size; i10++) {
                if (i10 < this.f834l.size()) {
                    e0.d dVar = this.f834l.get(i10);
                    Iterator<e0.d> it = list.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            z10 = false;
                            break;
                        }
                        if (kotlin.jvm.internal.f.a(dVar.f10476g, it.next().f10476g)) {
                            z10 = true;
                            break;
                        }
                    }
                    if (!z10) {
                        arrayList.add(dVar);
                    }
                }
            }
            this.f834l.clear();
            this.f834l.addAll(arrayList);
            b();
        } catch (Throwable th2) {
            fd.b.P(fd.b.t("FGwPZANtbA==", "CIqtOBY5"), th2);
        }
    }

    public final void m() {
        boolean zJ = j();
        Iterator<e0.d> it = this.f834l.iterator();
        while (it.hasNext()) {
            it.next().d = !zJ;
        }
        b();
    }

    public final void n(boolean z10, e0.d dVar) {
        this.f837o = z10;
        if (this.f834l.isEmpty()) {
            return;
        }
        Iterator<e0.d> it = this.f834l.iterator();
        while (it.hasNext()) {
            it.next().d = false;
        }
        if (dVar != null) {
            dVar.d = true;
        }
        b();
    }

    public final void o(final a aVar, final e0.d dVar, final int i10) {
        int i11;
        kotlin.jvm.internal.f.f(aVar, fd.b.t("Gm8CZABy", "R516dPRW"));
        fd.b.t("AGE5YQ==", "WQBAmxPb");
        switch (dVar.f10471a) {
            case 1:
                i11 = R.drawable.ic_cover_pdf;
                break;
            case 2:
                i11 = R.drawable.ic_cover_doc;
                break;
            case 3:
                i11 = R.drawable.ic_cover_xlx;
                break;
            case 4:
                i11 = R.drawable.ic_cover_ppt;
                break;
            case 5:
                i11 = R.drawable.ic_cover_txt;
                break;
            case 6:
                i11 = R.drawable.ic_cover_pic;
                break;
            case 7:
                i11 = R.drawable.ic_cover_rtf;
                break;
            default:
                i11 = R.drawable.ic_cover_notsupport;
                break;
        }
        aVar.f840c.setImageResource(i11);
        aVar.d.setText(dVar.f10475f);
        aVar.f841e.setText(f(dVar));
        aVar.f846j.setVisibility(dVar.d() ? 0 : 8);
        aVar.f847k.setVisibility(dVar.d() ? 0 : 8);
        int i12 = 1;
        aVar.f848l.setVisibility(i10 != getItemCount() - 1 ? 0 : 8);
        int i13 = 2;
        if (dVar.f10471a == 1 && dVar.f()) {
            Context context = this.f833k;
            f8.a aVar2 = context instanceof f8.a ? (f8.a) context : null;
            if (aVar2 != null) {
                kotlinx.coroutines.scheduling.b bVar = a0.f13539a;
                fd.b.L(aVar2, kotlinx.coroutines.internal.i.f13595a, new FileListAdapter$checkPwdUnSync$1(this, i10, dVar, null), 2);
            }
        }
        boolean z10 = this.f837o;
        AppCompatImageView appCompatImageView = aVar.f845i;
        AppCompatImageView appCompatImageView2 = aVar.f844h;
        LinearLayout linearLayout = aVar.f843g;
        if (z10) {
            linearLayout.setVisibility(8);
            appCompatImageView2.setVisibility(8);
            appCompatImageView.setVisibility(0);
            appCompatImageView.setImageResource(dVar.d ? R.drawable.ic_list_select_sel : R.drawable.ic_list_select_no);
            linearLayout.setOnClickListener(null);
            appCompatImageView2.setOnClickListener(null);
        } else {
            linearLayout.setVisibility(0);
            appCompatImageView2.setVisibility(0);
            appCompatImageView.setVisibility(8);
            aVar.f842f.setImageResource(dVar.e() ? R.drawable.ic_list_favorite_sel : R.drawable.ic_list_favorite);
            linearLayout.setOnClickListener(new View.OnClickListener() { // from class: alldocumentreader.office.viewer.filereader.pages.list.g
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    String strT = fd.b.t("TWQOdGE=", "VXioWZ9h");
                    e0.d dVar2 = dVar;
                    kotlin.jvm.internal.f.f(dVar2, strT);
                    String strT2 = fd.b.t("EGgkc0Aw", "E3YTZuo2");
                    i iVar = this;
                    kotlin.jvm.internal.f.f(iVar, strT2);
                    String strT3 = fd.b.t("VmgBbAFlcg==", "aVVbS7FQ");
                    i.a aVar3 = aVar;
                    kotlin.jvm.internal.f.f(aVar3, strT3);
                    boolean zE = dVar2.e();
                    LottieAnimationView lottieAnimationView = aVar3.f842f;
                    if (zE) {
                        e0.d.g(dVar2, false);
                        try {
                            lottieAnimationView.setAnimation(fd.b.t("B24IYRNvKGkkZVZqIG9u", "0SOyDOjj"));
                            lottieAnimationView.f();
                        } catch (Throwable unused) {
                            lottieAnimationView.setImageResource(R.drawable.ic_list_favorite);
                        }
                    } else {
                        e0.d.g(dVar2, true);
                        try {
                            lottieAnimationView.setAnimation(fd.b.t("IGFBb0BpBWUeajlvbg==", "noF72qMc"));
                            lottieAnimationView.f();
                        } catch (Throwable unused2) {
                            lottieAnimationView.setImageResource(R.drawable.ic_list_favorite_sel);
                        }
                    }
                    iVar.f835m.b(dVar2);
                }
            });
            appCompatImageView2.setOnClickListener(new alldocumentreader.office.viewer.filereader.pages.dialog.j(i12, this, dVar));
        }
        aVar.itemView.setOnClickListener(new h.a(this, i10, i13, dVar));
        aVar.itemView.setOnLongClickListener(new View.OnLongClickListener() { // from class: alldocumentreader.office.viewer.filereader.pages.list.h
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                String strT = fd.b.t("Fmg4cxMw", "c1bQ7RYn");
                i iVar = this.f830a;
                kotlin.jvm.internal.f.f(iVar, strT);
                String strT2 = fd.b.t("VmQPdGE=", "RKTSxLed");
                e0.d dVar2 = dVar;
                kotlin.jvm.internal.f.f(dVar2, strT2);
                if (iVar.f837o) {
                    dVar2.d = !dVar2.d;
                    iVar.c(i10);
                } else {
                    iVar.k(dVar2);
                }
                iVar.f835m.r(dVar2);
                return true;
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    public void onBindViewHolder(RecyclerView.d0 d0Var, int i10) {
        kotlin.jvm.internal.f.f(d0Var, fd.b.t("Gm8CZABy", "KpMM7xe5"));
        if (d0Var instanceof a) {
            e0.d dVar = this.f834l.get(i10);
            kotlin.jvm.internal.f.e(dVar, fd.b.t("AGE5YShpPnRrcCJzPXQjbwhd", "J1LkAjUM"));
            o((a) d0Var, dVar, i10);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    public void onBindViewHolder(RecyclerView.d0 d0Var, int i10, List<Object> list) {
        kotlin.jvm.internal.f.f(d0Var, fd.b.t("Gm8CZABy", "92URzacw"));
        kotlin.jvm.internal.f.f(list, fd.b.t("FGE0bAthKXM=", "xXd6FhRN"));
        if (list.isEmpty()) {
            super.onBindViewHolder(d0Var, i10, list);
            return;
        }
        if (d0Var instanceof a) {
            e0.d dVar = this.f834l.get(i10);
            kotlin.jvm.internal.f.e(dVar, fd.b.t("LGEEYXRpEHRrcCVzOnRYbzRd", "3lHp8chn"));
            e0.d dVar2 = dVar;
            a aVar = (a) d0Var;
            aVar.f846j.setVisibility(dVar2.d() ? 0 : 8);
            aVar.f847k.setVisibility(dVar2.d() ? 0 : 8);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    public RecyclerView.d0 onCreateViewHolder(ViewGroup viewGroup, int i10) {
        kotlin.jvm.internal.f.f(viewGroup, fd.b.t("AmEcZQt0", "SPh1h1dx"));
        View viewInflate = this.f836n.inflate(R.layout.item_rcv_support_file_list, viewGroup, false);
        kotlin.jvm.internal.f.e(viewInflate, fd.b.t("G2EMbx50MW5WbCt0NnIfaTRmG2EEZR5SpIDNZi9sHV8baQZ0RyAIYUJlJHR/IFdhNnMSKQ==", "X9wukxch"));
        return new a(viewInflate);
    }

    public void p(ArrayList<e0.d> arrayList) {
        kotlin.jvm.internal.f.f(arrayList, fd.b.t("FmEaYSlpKXQ=", "HiUSL7Co"));
        this.f834l = arrayList;
        b();
    }
}
