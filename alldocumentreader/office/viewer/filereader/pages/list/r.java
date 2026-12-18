package alldocumentreader.office.viewer.filereader.pages.list;

import alldocumentreader.office.viewer.filereader.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.RecyclerView;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class r extends alldocumentreader.office.viewer.filereader.pages.list.a {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Context f897k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final b f898l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final LayoutInflater f899m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public ArrayList<e0.d> f900n;

    public static final class a extends RecyclerView.d0 {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final AppCompatImageView f901c;
        public final AppCompatTextView d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final AppCompatTextView f902e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final AppCompatImageView f903f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final AppCompatImageView f904g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final View f905h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final View f906i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(View view) {
            super(view);
            fd.b.t("I3Q/bRNpUnc=", "8zJZE7mm");
            View viewFindViewById = view.findViewById(R.id.iv_icon);
            kotlin.jvm.internal.f.e(viewFindViewById, fd.b.t("G3QLbTNpP3d+ZhFuN1YBZURCS0knKB8uHWRbaTlfWGMdbik=", "tuO14a35"));
            this.f901c = (AppCompatImageView) viewFindViewById;
            View viewFindViewById2 = view.findViewById(R.id.tv_name);
            kotlin.jvm.internal.f.e(viewFindViewById2, fd.b.t("JnQBbTBpAXceZiNuN1ZYZS1CDkkUKGQuL2RFdDBfFmEiZSk=", "9hOdfdbr"));
            this.d = (AppCompatTextView) viewFindViewById2;
            View viewFindViewById3 = view.findViewById(R.id.tv_hint);
            kotlin.jvm.internal.f.e(viewFindViewById3, fd.b.t("DXQobTJpKHceZiRuMFYjZRFCL0kmKCEuXWRcdDVfBWkKdCk=", "6P3x4rCm"));
            this.f902e = (AppCompatTextView) viewFindViewById3;
            View viewFindViewById4 = view.findViewById(R.id.iv_unfold);
            kotlin.jvm.internal.f.e(viewFindViewById4, fd.b.t("G3QLbTNpP3d+ZhFuN1YBZURCS0knKB8uLmRaaTVfLW4UbwJkKQ==", "GtCX5p2N"));
            this.f903f = (AppCompatImageView) viewFindViewById4;
            View viewFindViewById5 = view.findViewById(R.id.iv_lock);
            kotlin.jvm.internal.f.e(viewFindViewById5, fd.b.t("HHQrbWJpFnceZiNuN1ZYZS1CDkkUKGQuL2RFaTBfFG8Wayk=", "fquN4s6G"));
            this.f904g = (AppCompatImageView) viewFindViewById5;
            View viewFindViewById6 = view.findViewById(R.id.lock_line);
            kotlin.jvm.internal.f.e(viewFindViewById6, fd.b.t("I3QmbTFpV3ceZiNuN1ZYZS1CDkkUKGQuL2RFbCljE18maS1lKQ==", "9zJCg2fm"));
            this.f905h = viewFindViewById6;
            View viewFindViewById7 = view.findViewById(R.id.divider_line);
            kotlin.jvm.internal.f.e(viewFindViewById7, fd.b.t("BnQNbR5pE3ceZiNuN1ZYZS1CDkkUKGQuL2RFZC92EWQKcjdsIW4TKQ==", "yxohHvr4"));
            this.f906i = viewFindViewById7;
        }
    }

    public interface b {
        void a(e0.d dVar);
    }

    public r(Context context, b bVar) {
        kotlin.jvm.internal.f.f(context, fd.b.t("Km9ddFJ4dA==", "MiI37yNf"));
        kotlin.jvm.internal.f.f(bVar, fd.b.t("HmkddABuP3I=", "Y9NC5pKd"));
        this.f897k = context;
        this.f898l = bVar;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        kotlin.jvm.internal.f.e(layoutInflaterFrom, fd.b.t("FHIBbU1jNW4kZQB0KQ==", "M4I4r5w2"));
        this.f899m = layoutInflaterFrom;
        this.f900n = new ArrayList<>();
    }

    public final void e(ArrayList<e0.d> arrayList) {
        kotlin.jvm.internal.f.f(arrayList, fd.b.t("AGE5YShpPnQ=", "Nte1eBd8"));
        this.f900n = arrayList;
        b();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    public final int getItemCount() {
        return this.f900n.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    @SuppressLint({"SetTextI18n"})
    public final void onBindViewHolder(RecyclerView.d0 d0Var, int i10) {
        int i11;
        kotlin.jvm.internal.f.f(d0Var, fd.b.t("HG9bZA5y", "cit7kIZJ"));
        if (d0Var instanceof a) {
            e0.d dVar = this.f900n.get(i10);
            kotlin.jvm.internal.f.e(dVar, fd.b.t("AGE5YShpPnRrcCJzPXQjbwhd", "miDXpNgW"));
            e0.d dVar2 = dVar;
            boolean zIsFile = new File(dVar2.f10476g).isFile();
            Context context = this.f897k;
            if (zIsFile) {
                a aVar = (a) d0Var;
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
                aVar.f901c.setImageResource(i11);
                aVar.f902e.setText(rb.a.D(context, dVar2.f10474e) + ' ' + a.m.U(context, dVar2.f10477h));
                aVar.d.setText(dVar2.f10475f);
                aVar.f903f.setVisibility(8);
                aVar.f904g.setVisibility(dVar2.d() ? 0 : 8);
                aVar.f905h.setVisibility(dVar2.d() ? 0 : 8);
                if (dVar2.f10471a == 1 && dVar2.f()) {
                    f8.a aVar2 = context instanceof f8.a ? (f8.a) context : null;
                    if (aVar2 != null) {
                        fd.b.L(aVar2, null, new StorageFileAdapter$checkPwdUnSync$1(this, i10, dVar2, null), 3);
                    }
                }
            } else {
                a aVar3 = (a) d0Var;
                aVar3.f901c.setImageResource(R.drawable.ic_folder);
                long j10 = dVar2.f10477h;
                aVar3.f902e.setText(j10 == 1 ? context.getString(R.string.total_x_file, fd.b.t("MQ==", "OtZ0PmVE")) : context.getString(R.string.total_x_files, String.valueOf(j10)));
                aVar3.d.setText(dVar2.f10475f);
                aVar3.f903f.setVisibility(0);
                aVar3.f904g.setVisibility(8);
                aVar3.f905h.setVisibility(8);
            }
            ((a) d0Var).f906i.setVisibility(i10 != getItemCount() - 1 ? 0 : 8);
            d0Var.itemView.setOnClickListener(new alldocumentreader.office.viewer.filereader.main.b(2, this, dVar2));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    public final void onBindViewHolder(RecyclerView.d0 d0Var, int i10, List<Object> list) {
        kotlin.jvm.internal.f.f(d0Var, fd.b.t("DG8hZAFy", "RM6ZpiRN"));
        kotlin.jvm.internal.f.f(list, fd.b.t("AWE/bARhXHM=", "qDqFk8gm"));
        if (list.isEmpty()) {
            super.onBindViewHolder(d0Var, i10, list);
            return;
        }
        if (d0Var instanceof a) {
            e0.d dVar = this.f900n.get(i10);
            kotlin.jvm.internal.f.e(dVar, fd.b.t("AGE5YShpPnRrcCJzPXQjbwhd", "Yv8AzQA8"));
            e0.d dVar2 = dVar;
            int i11 = 8;
            a aVar = (a) d0Var;
            if (dVar2.i().isFile()) {
                aVar.f904g.setVisibility(dVar2.d() ? 0 : 8);
                if (dVar2.d()) {
                    i11 = 0;
                }
            } else {
                aVar.f904g.setVisibility(8);
            }
            aVar.f905h.setVisibility(i11);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    public final RecyclerView.d0 onCreateViewHolder(ViewGroup viewGroup, int i10) {
        kotlin.jvm.internal.f.f(viewGroup, fd.b.t("FGE/ZQp0", "KQNPg2IU"));
        View viewInflate = this.f899m.inflate(R.layout.item_rcv_directories_file_list, viewGroup, false);
        kotlin.jvm.internal.f.e(viewInflate, fd.b.t("CGE0bxF0BG5WbCx0MXJkaQhmOmE2ZVtSoYDfZg1sP18IaT50SCA9YUJlI3R4ICxhCnMzKQ==", "c4doCydZ"));
        return new a(viewInflate);
    }
}
