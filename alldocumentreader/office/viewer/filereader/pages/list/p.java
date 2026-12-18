package alldocumentreader.office.viewer.filereader.pages.list;

import alldocumentreader.office.viewer.filereader.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class p extends alldocumentreader.office.viewer.filereader.pages.list.a {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Context f878k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public ArrayList<e0.d> f879l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f880m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public long f881n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final int f882o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f883p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public lh.l<? super e0.d, eh.d> f884q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public lh.l<? super e0.d, eh.d> f885r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public lh.l<? super e0.d, eh.d> f886s;

    public static final class a extends RecyclerView.d0 {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(View view) {
            super(view);
            fd.b.t("G3QLbTNpP3c=", "zKkxYWag");
        }
    }

    public static final class b extends RecyclerView.d0 {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final AppCompatImageView f887c;
        public final AppCompatTextView d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final AppCompatTextView f888e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final AppCompatImageView f889f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final AppCompatImageView f890g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final View f891h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final View f892i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(View view) {
            super(view);
            fd.b.t("G3QLbTNpP3c=", "NhEGXE8a");
            View viewFindViewById = view.findViewById(R.id.iv_icon);
            kotlin.jvm.internal.f.e(viewFindViewById, fd.b.t("DXQobTJpKHceZiRuMFYjZRFCL0kmKCEuW2QYaRRfUWMLbik=", "xLWY26b8"));
            this.f887c = (AppCompatImageView) viewFindViewById;
            View viewFindViewById2 = view.findViewById(R.id.tv_name);
            kotlin.jvm.internal.f.e(viewFindViewById2, fd.b.t("G3QLbTNpP3d+ZhFuN1YBZURCS0knKB8uPWQWdBVfIGEfZSk=", "T8cNgSi4"));
            this.d = (AppCompatTextView) viewFindViewById2;
            View viewFindViewById3 = view.findViewById(R.id.tv_hint);
            kotlin.jvm.internal.f.e(viewFindViewById3, fd.b.t("G3QLbTNpP3d+ZhFuN1YBZURCS0knKB8uDmQYdENfEWkcdCk=", "g65y4Ycp"));
            this.f888e = (AppCompatTextView) viewFindViewById3;
            View viewFindViewById4 = view.findViewById(R.id.iv_select);
            kotlin.jvm.internal.f.e(viewFindViewById4, fd.b.t("DXQobTJpKHceZiRuMFYjZRFCL0kmKCEuGmRWaRJfI2UIZS50KQ==", "FIIesxdP"));
            this.f889f = (AppCompatImageView) viewFindViewById4;
            View viewFindViewById5 = view.findViewById(R.id.iv_lock);
            kotlin.jvm.internal.f.e(viewFindViewById5, fd.b.t("E3RcbRdpXXceZiNuN1ZYZS1CDkkUKGQuL2RFaTBfFG8Zayk=", "jdz9A8ir"));
            this.f890g = (AppCompatImageView) viewFindViewById5;
            View viewFindViewById6 = view.findViewById(R.id.lock_line);
            kotlin.jvm.internal.f.e(viewFindViewById6, fd.b.t("IXQ/bQdpLXceZiNuN1ZYZS1CDkkUKGQuL2RFbCljE18kaTRlKQ==", "33HZQHlx"));
            this.f891h = viewFindViewById6;
            View viewFindViewById7 = view.findViewById(R.id.divider_line);
            kotlin.jvm.internal.f.e(viewFindViewById7, fd.b.t("UHQmbTFpMHceZiNuN1ZYZS1CDkkUKGQuL2RFZC92EWRcchxsDm4wKQ==", "Pe9CgUFJ"));
            this.f892i = viewFindViewById7;
        }
    }

    public p(Context context) {
        kotlin.jvm.internal.f.f(context, fd.b.t("EW8AdAB4dA==", "rr5Z8UJs"));
        this.f878k = context;
        this.f879l = new ArrayList<>();
        this.f882o = 100;
    }

    public final ArrayList<e0.d> e() {
        ArrayList<e0.d> arrayList = new ArrayList<>();
        for (e0.d dVar : this.f879l) {
            if (dVar.d) {
                arrayList.add(dVar);
            }
        }
        return arrayList;
    }

    public final void f(boolean z10, e0.d dVar) {
        this.f880m = z10;
        if (this.f879l.isEmpty()) {
            return;
        }
        Iterator<e0.d> it = this.f879l.iterator();
        while (it.hasNext()) {
            it.next().d = false;
        }
        if (dVar != null) {
            dVar.d = true;
        }
        b();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    public final int getItemCount() {
        return this.f883p ? this.f879l.size() + 1 : this.f879l.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    public final int getItemViewType(int i10) {
        return (this.f883p && i10 == 0) ? 1 : 2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    @SuppressLint({"SetTextI18n"})
    public final void onBindViewHolder(RecyclerView.d0 d0Var, final int i10) {
        int i11;
        int i12;
        kotlin.jvm.internal.f.f(d0Var, fd.b.t("Gm8CZABy", "ht71KQP5"));
        if (d0Var instanceof b) {
            int i13 = this.f883p ? i10 - 1 : i10;
            if (i13 < 0 || i13 >= this.f879l.size()) {
                return;
            }
            e0.d dVar = this.f879l.get(i13);
            kotlin.jvm.internal.f.e(dVar, fd.b.t("LmEsYSVpOHRrci9hP1BeczN0Hm8eXQ==", "JeJXiKqc"));
            final e0.d dVar2 = dVar;
            b bVar = (b) d0Var;
            switch (dVar2.f10471a) {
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
            bVar.f887c.setImageResource(i11);
            bVar.d.setText(dVar2.f10475f);
            int iC = 30 - dVar2.c();
            if (iC < 0) {
                iC = 0;
            }
            Object[] objArr = new Object[1];
            String strValueOf = String.valueOf(iC);
            Context context = this.f878k;
            if (iC > 1) {
                objArr[0] = strValueOf;
                i12 = R.string.x_days;
            } else {
                objArr[0] = strValueOf;
                i12 = R.string.x_day;
            }
            String string = context.getString(i12, objArr);
            kotlin.jvm.internal.f.e(string, fd.b.t("OWZNKENlJGFZbg5hKnMRPnoxXiALChYgpIDNdClTDHI5bgooGClDIBAgaiBzIBEgeiBXfQ==", "zJPm1I7x"));
            AppCompatTextView appCompatTextView = bVar.f888e;
            appCompatTextView.setText(string);
            appCompatTextView.setTextColor(androidx.core.content.a.b(context, iC <= 3 ? R.color.recycle_expired_color : R.color.gray));
            bVar.f890g.setVisibility(dVar2.d() ? 0 : 8);
            bVar.f891h.setVisibility(dVar2.d() ? 0 : 8);
            boolean z10 = this.f880m;
            AppCompatImageView appCompatImageView = bVar.f889f;
            if (z10) {
                appCompatImageView.setVisibility(0);
                appCompatImageView.setImageResource(dVar2.d ? R.drawable.ic_list_select_sel : R.drawable.ic_list_select_no);
            } else {
                appCompatImageView.setVisibility(8);
            }
            bVar.f892i.setVisibility(i13 != this.f879l.size() - 1 ? 0 : 8);
            d0Var.itemView.setOnClickListener(new View.OnClickListener() { // from class: alldocumentreader.office.viewer.filereader.pages.list.n
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    lh.l<? super e0.d, eh.d> lVar;
                    String strT = fd.b.t("EGgkc0Aw", "XwAVppjf");
                    p pVar = this.f872a;
                    kotlin.jvm.internal.f.f(pVar, strT);
                    String strT2 = fd.b.t("R2QNdGE=", "DJcl9CRb");
                    e0.d dVar3 = dVar2;
                    kotlin.jvm.internal.f.f(dVar3, strT2);
                    if (pVar.f880m) {
                        dVar3.d = !dVar3.d;
                        pVar.c(i10);
                        lVar = pVar.f885r;
                        if (lVar == null) {
                            return;
                        }
                    } else {
                        long jElapsedRealtime = SystemClock.elapsedRealtime();
                        if (Math.abs(jElapsedRealtime - pVar.f881n) <= pVar.f882o) {
                            return;
                        }
                        pVar.f881n = jElapsedRealtime;
                        lVar = pVar.f884q;
                        if (lVar == null) {
                            return;
                        }
                    }
                    lVar.invoke(dVar3);
                }
            });
            d0Var.itemView.setOnLongClickListener(new View.OnLongClickListener() { // from class: alldocumentreader.office.viewer.filereader.pages.list.o
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view) {
                    String strT = fd.b.t("EGgkc0Aw", "gubRX16x");
                    p pVar = this.f875a;
                    kotlin.jvm.internal.f.f(pVar, strT);
                    String strT2 = fd.b.t("QGQsdGE=", "nPwmwx8L");
                    e0.d dVar3 = dVar2;
                    kotlin.jvm.internal.f.f(dVar3, strT2);
                    if (pVar.f880m) {
                        dVar3.d = !dVar3.d;
                        pVar.c(i10);
                    } else {
                        pVar.f(true, dVar3);
                        lh.l<? super e0.d, eh.d> lVar = pVar.f886s;
                        if (lVar != null) {
                            lVar.invoke(dVar3);
                        }
                    }
                    return true;
                }
            });
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    public final RecyclerView.d0 onCreateViewHolder(ViewGroup viewGroup, int i10) {
        kotlin.jvm.internal.f.f(viewGroup, fd.b.t("FGE/ZQp0", "NEwYkyIG"));
        if (i10 == 1) {
            View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_recycle_bin_top, viewGroup, false);
            kotlin.jvm.internal.f.e(viewInflate, fd.b.t("FHIBbU1wO3I1bgwuMG8GdFZ4RiltaSNmi4DtZSViG24tdAFwSSAqYSJlFnR/IA5hX3NXKQ==", "iKzr5gdV"));
            return new a(viewInflate);
        }
        View viewInflate2 = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_recycle_bin_list, viewGroup, false);
        kotlin.jvm.internal.f.e(viewInflate2, fd.b.t("AnIibUxwLHJVbjkuN28kdAN4IilsaR1mr4DUXzNpHl8IaT50SCA9YUJlI3R4ICxhCnMzKQ==", "oRkdMrQp"));
        return new b(viewInflate2);
    }
}
