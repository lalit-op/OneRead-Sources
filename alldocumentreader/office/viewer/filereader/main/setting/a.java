package alldocumentreader.office.viewer.filereader.main.setting;

import alldocumentreader.office.viewer.filereader.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.e;
import androidx.recyclerview.widget.RecyclerView;
import eh.d;
import java.util.List;
import kotlin.jvm.internal.f;
import lh.p;

/* JADX INFO: loaded from: classes.dex */
public final class a extends RecyclerView.g<RecyclerView.d0> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Context f497g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f498h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final LayoutInflater f499i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final List<String> f500j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final List<Integer> f501k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public p<? super Integer, ? super Integer, d> f502l;

    /* JADX INFO: renamed from: alldocumentreader.office.viewer.filereader.main.setting.a$a, reason: collision with other inner class name */
    public static final class C0006a extends RecyclerView.d0 {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final AppCompatTextView f503c;
        public final AppCompatImageView d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0006a(View view) {
            super(view);
            fd.b.t("G3QLbTNpP3c=", "JwSkwb17");
            View viewFindViewById = view.findViewById(R.id.tv_name);
            f.e(viewFindViewById, fd.b.t("G3QLbTNpP3d+ZhFuN1YBZURCS0knKB8uH2RPdBtfV2EfZSk=", "vam99hmI"));
            this.f503c = (AppCompatTextView) viewFindViewById;
            View viewFindViewById2 = view.findViewById(R.id.iv_selected_state);
            f.e(viewFindViewById2, fd.b.t("G3QLbTNpP3d+ZhFuN1YBZURCS0knKB8uM2R0aTNfQmUeZQ10AGQFcyRhDGUp", "ZZE1f0qc"));
            this.d = (AppCompatImageView) viewFindViewById2;
        }
    }

    public a(e eVar) {
        fd.b.t("EW8AdAB4dA==", "yWx3ae3E");
        this.f497g = eVar;
        this.f498h = k.a.d.a(eVar).a();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(eVar);
        f.e(layoutInflaterFrom, fd.b.t("FHIBbU1jNW4kZQB0KQ==", "c8vYSk8m"));
        this.f499i = layoutInflaterFrom;
        this.f500j = fd.b.N(eVar.getResources().getString(R.string.system_default), eVar.getResources().getString(R.string.mode_light), eVar.getResources().getString(R.string.mode_dark));
        this.f501k = fd.b.N(0, 1, 2);
        this.f502l = new p<Integer, Integer, d>() { // from class: alldocumentreader.office.viewer.filereader.main.setting.AppThemeListAdapter$onItemClick$1
            @Override // lh.p
            public /* bridge */ /* synthetic */ d invoke(Integer num, Integer num2) {
                invoke(num.intValue(), num2.intValue());
                return d.f10775a;
            }

            public final void invoke(int i10, int i11) {
            }
        };
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    public final int getItemCount() {
        return this.f500j.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    public final void onBindViewHolder(RecyclerView.d0 d0Var, @SuppressLint({"RecyclerView"}) int i10) {
        Resources resources;
        int i11;
        f.f(d0Var, fd.b.t("Gm8CZABy", "mSUTSRui"));
        if (d0Var instanceof C0006a) {
            C0006a c0006a = (C0006a) d0Var;
            String str = this.f500j.get(i10);
            AppCompatTextView appCompatTextView = c0006a.f503c;
            appCompatTextView.setText(str);
            c0006a.d.setVisibility(i10 != this.f501k.indexOf(Integer.valueOf(this.f498h)) ? 4 : 0);
            int i12 = this.f498h;
            Context context = this.f497g;
            if (i10 == i12) {
                resources = context.getResources();
                i11 = R.color.colorAccent;
            } else {
                resources = context.getResources();
                i11 = R.color.text_main_color;
            }
            appCompatTextView.setTextColor(resources.getColor(i11));
            d0Var.itemView.setOnClickListener(new h.a(this, i10, d0Var));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    public final RecyclerView.d0 onCreateViewHolder(ViewGroup viewGroup, int i10) {
        f.f(viewGroup, fd.b.t("AmEcZQt0", "dQjybSlX"));
        View viewInflate = this.f499i.inflate(R.layout.item_rcv_select_language_list, viewGroup, false);
        f.e(viewInflate, fd.b.t("CGE0bxF0BG5WbCx0MXJkaQhmOmE2ZVtSmoDIdThnCl8IaT50SCA9YUJlI3R4ICxhCnMzKQ==", "CZtUxnYo"));
        return new C0006a(viewInflate);
    }
}
