package alldocumentreader.office.viewer.filereader.pages.list;

import alldocumentreader.office.viewer.filereader.R;
import android.annotation.SuppressLint;
import android.text.method.LinkMovementMethod;
import android.text.method.MovementMethod;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class e extends RecyclerView.g<RecyclerView.d0> {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final String f806k = fd.b.t("FGU/bQ1zPmlfbg==", "MijZPOUY");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ArrayList<Object> f807g = new ArrayList<>();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public lh.l<? super String, eh.d> f808h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public lh.l<? super Integer, eh.d> f809i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public lh.l<? super String, eh.d> f810j;

    public static final class a extends RecyclerView.d0 {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final View f811c;
        public final AppCompatImageView d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final AppCompatTextView f812e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final AppCompatImageView f813f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final View f814g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final View f815h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final AppCompatTextView f816i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final AppCompatTextView f817j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final LinearLayout f818k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public final AppCompatTextView f819l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public final AppCompatTextView f820m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public final LinearLayout f821n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(View view) {
            super(view);
            fd.b.t("G3QLbTNpP3c=", "1s71x2Fa");
            View viewFindViewById = view.findViewById(R.id.topArea);
            kotlin.jvm.internal.f.e(viewFindViewById, fd.b.t("WnRRbQ9pFHceZiNuN1ZYZS1CDkkUKGQuL2RFdClwOXJWYSk=", "zw34Yqxq"));
            this.f811c = viewFindViewById;
            View viewFindViewById2 = view.findViewById(R.id.iv_item_icon);
            kotlin.jvm.internal.f.e(viewFindViewById2, fd.b.t("P3QxbRVpUnceZiNuN1ZYZS1CDkkUKGQuL2RFaTBfEXQzbQtpIG9ZKQ==", "C8VTC7zz"));
            this.d = (AppCompatImageView) viewFindViewById2;
            View viewFindViewById3 = view.findViewById(R.id.tv_item_title);
            kotlin.jvm.internal.f.e(viewFindViewById3, fd.b.t("OHQDbWBpLXceZiNuN1ZYZS1CDkkUKGQuL2RFdDBfEXQ0bTl0X3QkZSk=", "RwQf6Hh3"));
            this.f812e = (AppCompatTextView) viewFindViewById3;
            View viewFindViewById4 = view.findViewById(R.id.iv_arrow);
            kotlin.jvm.internal.f.e(viewFindViewById4, fd.b.t("DXQobTJpKHceZiRuMFYjZRFCL0kmKCEuK2RpaSJfDHIWbzop", "MbtgBGTm"));
            this.f813f = (AppCompatImageView) viewFindViewById4;
            View viewFindViewById5 = view.findViewById(R.id.view_line);
            kotlin.jvm.internal.f.e(viewFindViewById5, fd.b.t("DXQobTJpKHceZiRuMFYjZRFCL0kmKCEuOWRIdi9lBV8IaSNlKQ==", "3jowPfFr"));
            this.f814g = viewFindViewById5;
            View viewFindViewById6 = view.findViewById(R.id.expend_layout);
            kotlin.jvm.internal.f.e(viewFindViewById6, fd.b.t("G3QLbTNpP3d+ZhFuN1YBZURCS0knKB8uBmR9ZR9wEW4WXwJhHG8vdCk=", "oSgtgPPg"));
            this.f815h = viewFindViewById6;
            View viewFindViewById7 = view.findViewById(R.id.tv_item_content);
            kotlin.jvm.internal.f.e(viewFindViewById7, fd.b.t("DXQobTJpKHceZiRuMFYjZRFCL0kmKCEuAGQadANfAXQBbRJjC245ZV50KQ==", "8phgi4uh"));
            this.f816i = (AppCompatTextView) viewFindViewById7;
            View viewFindViewById8 = view.findViewById(R.id.tv_item_helpful);
            kotlin.jvm.internal.f.e(viewFindViewById8, fd.b.t("MHQ/bWBpE3ceZiNuN1ZYZS1CDkkUKGQuL2RFdDBfEXQ8bQVoU2wGZkVsKQ==", "67YZ6v2t"));
            this.f817j = (AppCompatTextView) viewFindViewById8;
            View viewFindViewById9 = view.findViewById(R.id.ll_choose);
            kotlin.jvm.internal.f.e(viewFindViewById9, fd.b.t("G3QLbTNpP3d+ZhFuN1YBZURCS0knKB8uBWR/bFtfO2gdbx1lKQ==", "lQ7XxaRQ"));
            this.f818k = (LinearLayout) viewFindViewById9;
            View viewFindViewById10 = view.findViewById(R.id.btn_yes);
            kotlin.jvm.internal.f.e(viewFindViewById10, fd.b.t("G3QLbTNpP3d+ZhFuN1YBZURCS0knKB8uAmR3YjJuGnkXcyk=", "kYFEnHMa"));
            this.f819l = (AppCompatTextView) viewFindViewById10;
            View viewFindViewById11 = view.findViewById(R.id.btn_no);
            kotlin.jvm.internal.f.e(viewFindViewById11, fd.b.t("G3QLbTNpP3d+ZhFuN1YBZURCS0knKB8uM2RtYkJuN24dKQ==", "ZC6hHh5n"));
            this.f820m = (AppCompatTextView) viewFindViewById11;
            View viewFindViewById12 = view.findViewById(R.id.ll_thanks);
            kotlin.jvm.internal.f.e(viewFindViewById12, fd.b.t("G3QLbTNpP3d+ZhFuN1YBZURCS0knKB8uPGRAbARfH2gTbgVzKQ==", "Unhkn0Ak"));
            this.f821n = (LinearLayout) viewFindViewById12;
        }
    }

    public static final class b extends RecyclerView.d0 {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final AppCompatTextView f822c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(View view) {
            super(view);
            fd.b.t("G3QLbTNpP3c=", "1tpTR04B");
            View viewFindViewById = view.findViewById(R.id.faq_header_content);
            kotlin.jvm.internal.f.e(viewFindViewById, fd.b.t("DXQobTJpKHceZiRuMFYjZRFCL0kmKCEuA2RnZitxDmgBYSllFl8ub150KG4gKQ==", "vcKjjIJQ"));
            this.f822c = (AppCompatTextView) viewFindViewById;
        }
    }

    public static final class c extends RecyclerView.d0 {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final AppCompatTextView f823c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(View view) {
            super(view);
            fd.b.t("G3QLbTNpP3c=", "jaWjd38b");
            View viewFindViewById = view.findViewById(R.id.faq_item_title);
            kotlin.jvm.internal.f.e(viewFindViewById, fd.b.t("DXQobTJpKHceZiRuMFYjZRFCL0kmKCEuK2RiZhtxBWkQZSBfEGk5bFUp", "3KksBLzZ"));
            this.f823c = (AppCompatTextView) viewFindViewById;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    public final int getItemCount() {
        return this.f807g.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    public final int getItemViewType(int i10) {
        Object obj = this.f807g.get(i10);
        if (obj instanceof i.f) {
            return 0;
        }
        return obj instanceof i.h ? 1 : 2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    @SuppressLint({"NotifyDataSetChanged"})
    public final void onBindViewHolder(RecyclerView.d0 d0Var, final int i10) {
        AppCompatTextView appCompatTextView;
        String str;
        String str2;
        kotlin.jvm.internal.f.f(d0Var, fd.b.t("Gm8CZABy", "XgbSf9zs"));
        Object obj = this.f807g.get(i10);
        kotlin.jvm.internal.f.e(obj, fd.b.t("AGE5YT9wInNZdCRvOl0=", "yjvfXcAj"));
        String str3 = "";
        if (d0Var instanceof b) {
            b bVar = (b) d0Var;
            i.f fVar = obj instanceof i.f ? (i.f) obj : null;
            if (fVar != null && (str2 = fVar.f12251a) != null) {
                str3 = str2;
            }
            appCompatTextView = bVar.f822c;
        } else {
            if (!(d0Var instanceof c)) {
                if (d0Var instanceof a) {
                    final i.g gVar = obj instanceof i.g ? (i.g) obj : null;
                    if (gVar != null) {
                        a aVar = (a) d0Var;
                        aVar.d.setImageResource(gVar.f12253b);
                        aVar.f812e.setText(gVar.f12252a);
                        aVar.f813f.setImageResource(gVar.f12255e ? R.drawable.ic_expend : R.drawable.ic_unexpend);
                        aVar.f814g.setVisibility(gVar.f12255e ? 0 : 4);
                        aVar.f815h.setVisibility(gVar.f12255e ? 0 : 8);
                        MovementMethod linkMovementMethod = LinkMovementMethod.getInstance();
                        AppCompatTextView appCompatTextView2 = aVar.f816i;
                        appCompatTextView2.setMovementMethod(linkMovementMethod);
                        appCompatTextView2.setText(gVar.f12254c);
                        aVar.f817j.setVisibility(!gVar.f12256f ? 0 : 8);
                        aVar.f818k.setVisibility(!gVar.f12256f ? 0 : 8);
                        aVar.f821n.setVisibility(gVar.f12256f ? 0 : 8);
                        aVar.f811c.setOnClickListener(new h.a(gVar, i10, 1, this));
                        aVar.f819l.setOnClickListener(new View.OnClickListener() { // from class: alldocumentreader.office.viewer.filereader.pages.list.d
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                String strT = fd.b.t("EGgkc0Aw", "imzdYf6F");
                                e eVar = this.f803a;
                                kotlin.jvm.internal.f.f(eVar, strT);
                                String strT2 = fd.b.t("UWkYZW0=", "9CulMckX");
                                i.g gVar2 = gVar;
                                kotlin.jvm.internal.f.f(gVar2, strT2);
                                lh.l<? super String, eh.d> lVar = eVar.f810j;
                                if (lVar != null) {
                                    lVar.invoke(gVar2.d);
                                }
                                gVar2.f12256f = true;
                                eVar.notifyItemChanged(i10);
                            }
                        });
                        aVar.f820m.setOnClickListener(new alldocumentreader.office.viewer.filereader.main.b(1, this, gVar));
                        return;
                    }
                    return;
                }
                return;
            }
            c cVar = (c) d0Var;
            i.h hVar = obj instanceof i.h ? (i.h) obj : null;
            if (hVar != null && (str = hVar.f12257a) != null) {
                str3 = str;
            }
            appCompatTextView = cVar.f823c;
        }
        appCompatTextView.setText(str3);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    public final RecyclerView.d0 onCreateViewHolder(ViewGroup viewGroup, int i10) {
        kotlin.jvm.internal.f.f(viewGroup, fd.b.t("AmEcZQt0", "Zp6uaZ2f"));
        if (i10 == 0) {
            View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_faq_header, viewGroup, false);
            kotlin.jvm.internal.f.e(viewInflate, fd.b.t("FHIBbU1wO3I1bgwuMG8GdFZ4RiltaSNmgYDyYRBfG2UTZAtySSAqYSJlFnR/IA5hX3NXKQ==", "cTasjaep"));
            return new b(viewInflate);
        }
        if (i10 != 1) {
            View viewInflate2 = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_faq_content, viewGroup, false);
            kotlin.jvm.internal.f.e(viewInflate2, fd.b.t("AnIibUxwLHJVbjkuN28kdAN4IilsaR1ms4DOcShjB24QZSN0SCA9YUJlI3R4ICxhCnMzKQ==", "FWVpQhwh"));
            return new a(viewInflate2);
        }
        View viewInflate3 = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_faq_title, viewGroup, false);
        kotlin.jvm.internal.f.e(viewInflate3, fd.b.t("AnIibUxwLHJVbjkuN28kdAN4IilsaR1mjIDPZihxJ3QNdCFlSCA9YUJlI3R4ICxhCnMzKQ==", "iu3sniIx"));
        return new c(viewInflate3);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    public final void onBindViewHolder(RecyclerView.d0 d0Var, int i10, List<Object> list) {
        kotlin.jvm.internal.f.f(d0Var, fd.b.t("DG8LZAhy", "OHdgmIh1"));
        kotlin.jvm.internal.f.f(list, fd.b.t("AmEXbAphPnM=", "e5SrJhN0"));
        super.onBindViewHolder(d0Var, i10, list);
        if ((!list.isEmpty()) && kotlin.jvm.internal.f.a(list.get(0), f806k) && (d0Var instanceof a)) {
            Object obj = this.f807g.get(i10);
            i.g gVar = obj instanceof i.g ? (i.g) obj : null;
            if (gVar != null) {
                ((a) d0Var).f816i.setText(gVar.f12254c);
            }
        }
    }
}
