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
public final class DirectoriesAdapter extends alldocumentreader.office.viewer.filereader.pages.list.a {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Context f752k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final b f753l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final LayoutInflater f754m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public ArrayList<e0.d> f755n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f756o;

    public static final class a extends RecyclerView.d0 {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final AppCompatImageView f757c;
        public final AppCompatTextView d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final AppCompatTextView f758e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final AppCompatImageView f759f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final AppCompatImageView f760g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final View f761h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final View f762i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(View view) {
            super(view);
            fd.b.t("G3QLbTNpP3c=", "15D1Hm9V");
            View viewFindViewById = view.findViewById(R.id.iv_icon);
            kotlin.jvm.internal.f.e(viewFindViewById, fd.b.t("DXQobTJpKHceZiRuMFYjZRFCL0kmKCEuCmQaaTdfIGMLbik=", "fEycc4AI"));
            this.f757c = (AppCompatImageView) viewFindViewById;
            View viewFindViewById2 = view.findViewById(R.id.tv_name);
            kotlin.jvm.internal.f.e(viewFindViewById2, fd.b.t("G3QLbTNpP3d+ZhFuN1YBZURCS0knKB8uCmQadBNfWmEfZSk=", "c4e4az0s"));
            this.d = (AppCompatTextView) viewFindViewById2;
            View viewFindViewById3 = view.findViewById(R.id.tv_hint);
            kotlin.jvm.internal.f.e(viewFindViewById3, fd.b.t("DXQobTJpKHceZiRuMFYjZRFCL0kmKCEuBGRqdDhfIWkKdCk=", "BdAUmDNI"));
            this.f758e = (AppCompatTextView) viewFindViewById3;
            View viewFindViewById4 = view.findViewById(R.id.iv_unfold);
            kotlin.jvm.internal.f.e(viewFindViewById4, fd.b.t("DXQobTJpKHceZiRuMFYjZRFCL0kmKCEuDmRKaQNfM24CbyFkKQ==", "xwXOgduF"));
            this.f759f = (AppCompatImageView) viewFindViewById4;
            View viewFindViewById5 = view.findViewById(R.id.iv_lock);
            kotlin.jvm.internal.f.e(viewFindViewById5, fd.b.t("G3QLbTNpP3d+ZhFuN1YBZURCS0knKB8uOmRJaTlfKW8Rayk=", "SgOEnS3S"));
            this.f760g = (AppCompatImageView) viewFindViewById5;
            View viewFindViewById6 = view.findViewById(R.id.lock_line);
            kotlin.jvm.internal.f.e(viewFindViewById6, fd.b.t("DXQobTJpKHceZiRuMFYjZRFCL0kmKCEuWGRgbDZjAV8IaSNlKQ==", "IVxT1NYj"));
            this.f761h = viewFindViewById6;
            View viewFindViewById7 = view.findViewById(R.id.divider_line);
            kotlin.jvm.internal.f.e(viewFindViewById7, fd.b.t("DXQobTJpKHceZiRuMFYjZRFCL0kmKCEuJ2RjZFF2IGQBchJsDW4oKQ==", "oO1rNM8I"));
            this.f762i = viewFindViewById7;
        }
    }

    public interface b {
        void a(e0.d dVar);
    }

    public DirectoriesAdapter(Context context, b bVar) {
        kotlin.jvm.internal.f.f(context, fd.b.t("G28vdBB4dA==", "i8xAuA7d"));
        kotlin.jvm.internal.f.f(bVar, fd.b.t("CGk+dAFuKHI=", "XcffLdpv"));
        this.f752k = context;
        this.f753l = bVar;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        kotlin.jvm.internal.f.e(layoutInflaterFrom, fd.b.t("FHIBbU1jNW4kZQB0KQ==", "k7pUr9aA"));
        this.f754m = layoutInflaterFrom;
        this.f755n = new ArrayList<>();
        this.f756o = 1;
    }

    public final void e(int i10, e0.d dVar) {
        Context context = this.f752k;
        f8.a aVar = context instanceof f8.a ? (f8.a) context : null;
        if (aVar != null) {
            fd.b.L(aVar, null, new DirectoriesAdapter$checkPwdUnSync$1(this, i10, dVar, null), 3);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    public final int getItemCount() {
        return this.f755n.size();
    }

    /* JADX WARN: Code duplicated, block: B:52:0x0155  */
    @Override // androidx.recyclerview.widget.RecyclerView.g
    @SuppressLint({"SetTextI18n"})
    public final void onBindViewHolder(RecyclerView.d0 d0Var, int i10) {
        kotlin.jvm.internal.f.f(d0Var, fd.b.t("Gm8CZABy", "3scp0Zha"));
        if (d0Var instanceof a) {
            e0.d dVar = this.f755n.get(i10);
            kotlin.jvm.internal.f.e(dVar, fd.b.t("FmEaYSlpKXQLcBdzOnQBb11d", "H3kSFqOM"));
            e0.d dVar2 = dVar;
            int i11 = this.f756o;
            int i12 = R.drawable.ic_cover_pic;
            Context context = this.f752k;
            if (i11 == 2) {
                a aVar = (a) d0Var;
                switch (dVar2.f10471a) {
                    case 1:
                        i12 = R.drawable.ic_cover_pdf;
                        break;
                    case 2:
                        i12 = R.drawable.ic_cover_doc;
                        break;
                    case 3:
                        i12 = R.drawable.ic_cover_xlx;
                        break;
                    case 4:
                        i12 = R.drawable.ic_cover_ppt;
                        break;
                    case 5:
                        i12 = R.drawable.ic_cover_txt;
                        break;
                    case 6:
                        break;
                    case 7:
                        i12 = R.drawable.ic_cover_rtf;
                        break;
                    default:
                        i12 = R.drawable.ic_cover_notsupport;
                        break;
                }
                aVar.f757c.setImageResource(i12);
                aVar.f758e.setText(rb.a.D(context, dVar2.f10474e) + ' ' + a.m.U(context, dVar2.f10477h));
                aVar.d.setText(dVar2.f10475f);
                aVar.f759f.setVisibility(8);
                aVar.f760g.setVisibility(dVar2.d() ? 0 : 8);
                aVar.f761h.setVisibility(dVar2.d() ? 0 : 8);
                if (dVar2.f10471a == 1 && dVar2.f()) {
                    e(i10, dVar2);
                }
            } else if (new File(dVar2.f10476g).isFile()) {
                a aVar2 = (a) d0Var;
                switch (dVar2.f10471a) {
                    case 1:
                        i12 = R.drawable.ic_cover_pdf;
                        break;
                    case 2:
                        i12 = R.drawable.ic_cover_doc;
                        break;
                    case 3:
                        i12 = R.drawable.ic_cover_xlx;
                        break;
                    case 4:
                        i12 = R.drawable.ic_cover_ppt;
                        break;
                    case 5:
                        i12 = R.drawable.ic_cover_txt;
                        break;
                    case 6:
                        break;
                    case 7:
                        i12 = R.drawable.ic_cover_rtf;
                        break;
                    default:
                        i12 = R.drawable.ic_cover_notsupport;
                        break;
                }
                aVar2.f757c.setImageResource(i12);
                aVar2.f758e.setText(rb.a.D(context, dVar2.f10474e) + ' ' + a.m.U(context, dVar2.f10477h));
                aVar2.d.setText(dVar2.f10475f);
                aVar2.f759f.setVisibility(8);
                aVar2.f760g.setVisibility(dVar2.d() ? 0 : 8);
                aVar2.f761h.setVisibility(dVar2.d() ? 0 : 8);
                if (dVar2.f10471a == 1 && dVar2.f()) {
                    e(i10, dVar2);
                }
            } else {
                a aVar3 = (a) d0Var;
                aVar3.f757c.setImageResource(R.drawable.ic_folder);
                long j10 = dVar2.f10477h;
                aVar3.f758e.setText(j10 == 1 ? context.getString(R.string.total_x_file, fd.b.t("MQ==", "PmufCOCp")) : context.getString(R.string.total_x_files, String.valueOf(j10)));
                aVar3.d.setText(dVar2.f10475f);
                aVar3.f759f.setVisibility(0);
                aVar3.f760g.setVisibility(8);
                aVar3.f761h.setVisibility(8);
            }
            ((a) d0Var).f762i.setVisibility(i10 != getItemCount() - 1 ? 0 : 8);
            d0Var.itemView.setOnClickListener(new alldocumentreader.office.viewer.filereader.pages.list.b(0, this, dVar2));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    public final void onBindViewHolder(RecyclerView.d0 d0Var, int i10, List<Object> list) {
        a aVar;
        kotlin.jvm.internal.f.f(d0Var, fd.b.t("Gm8CZABy", "Fl5Aq6iW"));
        kotlin.jvm.internal.f.f(list, fd.b.t("AmEXbAphPnM=", "IzJa2r9Y"));
        if (list.isEmpty()) {
            super.onBindViewHolder(d0Var, i10, list);
            return;
        }
        if (d0Var instanceof a) {
            e0.d dVar = this.f755n.get(i10);
            kotlin.jvm.internal.f.e(dVar, fd.b.t("VmFDYS9pNnRrcCVzOnRYbzRd", "4227cEvh"));
            e0.d dVar2 = dVar;
            int i11 = 8;
            if (this.f756o == 2 || dVar2.i().isFile()) {
                aVar = (a) d0Var;
                aVar.f760g.setVisibility(dVar2.d() ? 0 : 8);
                if (dVar2.d()) {
                    i11 = 0;
                }
            } else {
                aVar = (a) d0Var;
                aVar.f760g.setVisibility(8);
            }
            aVar.f761h.setVisibility(i11);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    public final RecyclerView.d0 onCreateViewHolder(ViewGroup viewGroup, int i10) {
        kotlin.jvm.internal.f.f(viewGroup, fd.b.t("FGE/ZQp0", "ybhYYGes"));
        View viewInflate = this.f754m.inflate(R.layout.item_rcv_directories_file_list, viewGroup, false);
        kotlin.jvm.internal.f.e(viewInflate, fd.b.t("W2EgbxN0OG5WbCt0NnIfaTRmG2EEZR5SpIDNZi9sHV9baSp0SiABYUJlJHR/IFdhNnMSKQ==", "Bp7YfqzF"));
        return new a(viewInflate);
    }
}
