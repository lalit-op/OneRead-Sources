package h;

import alldocumentreader.office.viewer.filereader.R;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class d extends RecyclerView.g<RecyclerView.d0> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Context f11662g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final b f11663h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final LayoutInflater f11664i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ArrayList<e> f11665j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f11666k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int[] f11667l;

    public static final class a extends RecyclerView.d0 {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final View f11668c;
        public final AppCompatImageView d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final AppCompatTextView f11669e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(View view) {
            super(view);
            fd.b.t("DnQubTNpDXc=", "qHgKeh6L");
            View viewFindViewById = view.findViewById(R.id.ll_item);
            kotlin.jvm.internal.f.e(viewFindViewById, fd.b.t("G3QLbTNpP3d+ZhFuN1YBZURCS0knKB8uH2RibBpfBnQXbSk=", "vLvo51Fs"));
            this.f11668c = viewFindViewById;
            View viewFindViewById2 = view.findViewById(R.id.iv_icon);
            kotlin.jvm.internal.f.e(viewFindViewById2, fd.b.t("I3Q9bWFpPXceZiNuN1ZYZS1CDkkUKGQuL2RFaTBfEWMlbik=", "TFJX7Xni"));
            this.d = (AppCompatImageView) viewFindViewById2;
            View viewFindViewById3 = view.findViewById(R.id.tv_name);
            kotlin.jvm.internal.f.e(viewFindViewById3, fd.b.t("G3QLbTNpP3d+ZhFuN1YBZURCS0knKB8uIGRbdAxfBmEfZSk=", "IuzhIAfS"));
            this.f11669e = (AppCompatTextView) viewFindViewById3;
        }
    }

    public interface b {
        void a(int i10, boolean z10);
    }

    public d(Activity activity, b bVar) {
        kotlin.jvm.internal.f.f(activity, fd.b.t("B28jdAF4dA==", "UmewD3fb"));
        this.f11662g = activity;
        this.f11663h = bVar;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(activity);
        kotlin.jvm.internal.f.e(layoutInflaterFrom, fd.b.t("FHIBbU1jNW4kZQB0KQ==", "nAsQQB95"));
        this.f11664i = layoutInflaterFrom;
        this.f11665j = new ArrayList<>();
        this.f11667l = new int[]{0, 0, 0, 0, 0, 0};
    }

    @SuppressLint({"NotifyDataSetChanged"})
    public final void a(ArrayList<e> arrayList) {
        kotlin.jvm.internal.f.f(arrayList, fd.b.t("HGUZRAR0O0w5c3Q=", "QFB0pFSx"));
        ArrayList<e> arrayList2 = this.f11665j;
        arrayList2.clear();
        arrayList2.addAll(arrayList);
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    public final int getItemCount() {
        return this.f11665j.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    public final void onBindViewHolder(RecyclerView.d0 d0Var, final int i10) {
        Resources resources;
        int i11;
        int i12;
        kotlin.jvm.internal.f.f(d0Var, fd.b.t("Gm8CZABy", "UA7uIwSX"));
        if (d0Var instanceof a) {
            e eVar = this.f11665j.get(i10);
            kotlin.jvm.internal.f.e(eVar, fd.b.t("FmEaYSlpKXQLcBdzOnQBb11d", "kJjSKqQ1"));
            final e eVar2 = eVar;
            a aVar = (a) d0Var;
            AppCompatImageView appCompatImageView = aVar.d;
            appCompatImageView.setImageResource(eVar2.f11671b);
            AppCompatTextView appCompatTextView = aVar.f11669e;
            appCompatTextView.setText(eVar2.f11672c);
            appCompatTextView.post(new h.b(this, i10, 0, d0Var));
            boolean z10 = eVar2.d;
            Context context = this.f11662g;
            View view = aVar.f11668c;
            if (z10) {
                if (this.f11666k) {
                    Object obj = androidx.core.content.a.f3557a;
                    i12 = R.drawable.shape_bg_request_selected_other;
                } else {
                    Object obj2 = androidx.core.content.a.f3557a;
                    i12 = R.drawable.shape_bg_request_selected;
                }
                view.setBackground(androidx.core.content.a.c.b(context, i12));
                resources = context.getResources();
                i11 = R.color.tint_settings_icon_selected;
            } else {
                Object obj3 = androidx.core.content.a.f3557a;
                view.setBackground(androidx.core.content.a.c.b(context, R.drawable.shape_bg_request_unselected));
                resources = context.getResources();
                i11 = R.color.tint_settings_icon_unselected;
            }
            appCompatTextView.setTextColor(resources.getColor(i11));
            appCompatImageView.setImageTintList(ColorStateList.valueOf(context.getResources().getColor(i11)));
            d0Var.itemView.setOnClickListener(new View.OnClickListener() { // from class: h.c
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    String strT = fd.b.t("QGQsdGE=", "kFiEnfFz");
                    e eVar3 = eVar2;
                    kotlin.jvm.internal.f.f(eVar3, strT);
                    String strT2 = fd.b.t("EGgkc0Aw", "wWhGxFGy");
                    d dVar = this;
                    kotlin.jvm.internal.f.f(dVar, strT2);
                    boolean z11 = !eVar3.d;
                    eVar3.d = z11;
                    int i13 = i10;
                    d.b bVar = dVar.f11663h;
                    if (bVar != null) {
                        bVar.a(i13, z11);
                    }
                    dVar.notifyItemChanged(i13);
                }
            });
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    public final RecyclerView.d0 onCreateViewHolder(ViewGroup viewGroup, int i10) {
        kotlin.jvm.internal.f.f(viewGroup, fd.b.t("AmEcZQt0", "sqs9GSg8"));
        View viewInflate = this.f11664i.inflate(R.layout.item_rcv_feature, viewGroup, false);
        kotlin.jvm.internal.f.e(viewInflate, fd.b.t("CGE0bxF0BG5WbCx0MXJkaQhmOmE2ZVtSjoD+dhRmPGEQdT9lSCA9YUJlI3R4ICxhCnMzKQ==", "gtWUlXKY"));
        return new a(viewInflate);
    }
}
