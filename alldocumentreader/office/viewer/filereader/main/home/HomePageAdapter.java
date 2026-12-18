package alldocumentreader.office.viewer.filereader.main.home;

import a.m;
import alldocumentreader.office.viewer.filereader.R;
import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.e;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.f;
import lh.l;

/* JADX INFO: loaded from: classes.dex */
public final class HomePageAdapter extends RecyclerView.g<RecyclerView.d0> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Activity f458g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ArrayList<alldocumentreader.office.viewer.filereader.main.home.a> f459h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final d f460i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final LayoutInflater f461j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public HomePageLayoutType f462k;

    public static final class a extends b {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(View view) {
            super(view);
            fd.b.t("UHRTbR5pJHc=", "Ib96HA9t");
        }
    }

    public static class b extends RecyclerView.d0 {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final AppCompatImageView f463c;
        public final AppCompatTextView d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final AppCompatTextView f464e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(View view) {
            super(view);
            fd.b.t("DXQobTJpKHc=", "uzmYVVjB");
            View viewFindViewById = view.findViewById(R.id.iv_icon);
            f.e(viewFindViewById, fd.b.t("DXQobTJpKHceZiRuMFYjZRFCL0kmKCEuImRsaTpfAmMLbik=", "1ll3KBLk"));
            this.f463c = (AppCompatImageView) viewFindViewById;
            View viewFindViewById2 = view.findViewById(R.id.tv_name);
            f.e(viewFindViewById2, fd.b.t("DXQobTJpKHceZiRuMFYjZRFCL0kmKCEuPWRedANfKmEJZSk=", "goe3TpuD"));
            this.d = (AppCompatTextView) viewFindViewById2;
            View viewFindViewById3 = view.findViewById(R.id.tv_hint);
            f.e(viewFindViewById3, fd.b.t("WnRcbSxpIHceZiNuN1ZYZS1CDkkUKGQuL2RFdDBfEGlddCk=", "Fy39zEXX"));
            this.f464e = (AppCompatTextView) viewFindViewById3;
        }
    }

    public static final class c extends b {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(View view) {
            super(view);
            fd.b.t("DXQobTJpKHc=", "EFAt6Qrl");
        }
    }

    public interface d {
        void o(HomePageItemType homePageItemType);
    }

    public HomePageAdapter(e eVar, ArrayList arrayList, d dVar) {
        fd.b.t("B28jdAF4dA==", "3t8g6R4t");
        f.f(arrayList, fd.b.t("AGE5YShpPnQ=", "NYxypTEy"));
        f.f(dVar, fd.b.t("HmkddABuP3I=", "W5bwOgTI"));
        this.f458g = eVar;
        this.f459h = arrayList;
        this.f460i = dVar;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(eVar);
        f.e(layoutInflaterFrom, fd.b.t("AnIibUxjIm5EZTV0KQ==", "mttevNxk"));
        this.f461j = layoutInflaterFrom;
        this.f462k = HomePageLayoutType.GRID;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    public final int getItemCount() {
        return this.f459h.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    public final int getItemViewType(int i10) {
        return this.f462k.getType();
    }

    /* JADX WARN: Code duplicated, block: B:54:0x0135  */
    /* JADX WARN: Code duplicated, block: B:57:0x013a  */
    /* JADX WARN: Code duplicated, block: B:58:0x0140  */
    @Override // androidx.recyclerview.widget.RecyclerView.g
    public final void onBindViewHolder(RecyclerView.d0 d0Var, int i10) {
        int i11;
        int i12;
        String str;
        String str2;
        String strT;
        boolean z10;
        AppCompatTextView appCompatTextView;
        f.f(d0Var, fd.b.t("GW8DZFZy", "8tqo3KHl"));
        if (d0Var instanceof b) {
            alldocumentreader.office.viewer.filereader.main.home.a aVar = this.f459h.get(i10);
            f.e(aVar, fd.b.t("AGE5YShpPnRrcCJzPXQjbwhd", "mkKDrGhZ"));
            final alldocumentreader.office.viewer.filereader.main.home.a aVar2 = aVar;
            b bVar = (b) d0Var;
            HomePageLayoutType homePageLayoutType = this.f462k;
            f.f(homePageLayoutType, fd.b.t("O2EdbxN0PXlAZQ==", "PzWdfi97"));
            fd.b.t("GW9eZRZhEGV5dC9tHm9VZWw=", "HCq3FwmR");
            if (alldocumentreader.office.viewer.filereader.main.home.b.f470b[homePageLayoutType.ordinal()] == 1) {
                switch (alldocumentreader.office.viewer.filereader.main.home.b.f469a[aVar2.f467a.ordinal()]) {
                    case 1:
                        i11 = R.drawable.ic_all_files;
                        break;
                    case 2:
                        i11 = R.drawable.ic_pdf_files;
                        break;
                    case 3:
                        i11 = R.drawable.ic_word_files;
                        break;
                    case 4:
                        i11 = R.drawable.ic_excel_files;
                        break;
                    case 5:
                        i11 = R.drawable.ic_ppt_files;
                        break;
                    case 6:
                        i11 = R.drawable.ic_txt_files;
                        break;
                    case 7:
                        i11 = R.drawable.ic_directories_files;
                        break;
                    case 8:
                        i11 = R.drawable.ic_favorites_files;
                        break;
                    case 9:
                        i11 = R.drawable.ic_more_feedback;
                        break;
                    case 10:
                        i11 = R.drawable.ic_home_recycle_bin;
                        break;
                    default:
                        throw new NoWhenBranchMatchedException();
                }
            } else {
                switch (alldocumentreader.office.viewer.filereader.main.home.b.f469a[aVar2.f467a.ordinal()]) {
                    case 1:
                        i11 = R.drawable.ic_cover_all;
                        break;
                    case 2:
                        i11 = R.drawable.ic_cover_pdf;
                        break;
                    case 3:
                        i11 = R.drawable.ic_cover_doc;
                        break;
                    case 4:
                        i11 = R.drawable.ic_cover_xlx;
                        break;
                    case 5:
                        i11 = R.drawable.ic_cover_ppt;
                        break;
                    case 6:
                        i11 = R.drawable.ic_cover_txt;
                        break;
                    case 7:
                        i11 = R.drawable.ic_cover_directories;
                        break;
                    case 8:
                        i11 = R.drawable.ic_cover_favorites;
                        break;
                    case 9:
                        i11 = R.drawable.ic_cover_feedback;
                        break;
                    case 10:
                        i11 = R.drawable.ic_cover_recycle_bin;
                        break;
                    default:
                        throw new NoWhenBranchMatchedException();
                }
            }
            bVar.f463c.setImageResource(i11);
            String strT2 = fd.b.t("EW8AdAB4dA==", "daiMpifJ");
            Activity activity = this.f458g;
            f.f(activity, strT2);
            fd.b.t("JW8bZRhhC2V5dC9tHm9VZWw=", "yvMvHlu8");
            switch (alldocumentreader.office.viewer.filereader.main.home.b.f469a[aVar2.f467a.ordinal()]) {
                case 1:
                    i12 = R.string.exe_all;
                    strT = activity.getString(i12);
                    f.e(strT, fd.b.t("BWgLbkUoMm89ZShhNGUhdFZtf28nZSEut4CWc0NyD24VLhxlBnk5bDVfGmk9KWIgEyASfQ==", "U07fpP0d"));
                    bVar.d.setText(strT);
                    z10 = aVar2.f468b.length() == 0;
                    appCompatTextView = bVar.f464e;
                    if (z10) {
                        appCompatTextView.setVisibility(8);
                    } else {
                        appCompatTextView.setVisibility(0);
                        appCompatTextView.setText(aVar2.f468b);
                    }
                    m.r(d0Var.itemView, 600L, new l<View, eh.d>() { // from class: alldocumentreader.office.viewer.filereader.main.home.HomePageAdapter.onBindViewHolder.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // lh.l
                        public /* bridge */ /* synthetic */ eh.d invoke(View view) {
                            invoke2(view);
                            return eh.d.f10775a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(View view) {
                            f.f(view, fd.b.t("DXQ=", "YvFPYzxf"));
                            HomePageAdapter.this.f460i.o(aVar2.f467a);
                        }
                    });
                    return;
                case 2:
                    str = "IkRG";
                    str2 = "IH6sJ5Wu";
                    strT = fd.b.t(str, str2);
                    f.e(strT, fd.b.t("BWgLbkUoMm89ZShhNGUhdFZtf28nZSEut4CWc0NyD24VLhxlBnk5bDVfGmk9KWIgEyASfQ==", "U07fpP0d"));
                    bVar.d.setText(strT);
                    if (aVar2.f468b.length() == 0) {
                    }
                    appCompatTextView = bVar.f464e;
                    if (z10) {
                        appCompatTextView.setVisibility(8);
                    } else {
                        appCompatTextView.setVisibility(0);
                        appCompatTextView.setText(aVar2.f468b);
                    }
                    m.r(d0Var.itemView, 600L, new l<View, eh.d>() { // from class: alldocumentreader.office.viewer.filereader.main.home.HomePageAdapter.onBindViewHolder.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // lh.l
                        public /* bridge */ /* synthetic */ eh.d invoke(View view) {
                            invoke2(view);
                            return eh.d.f10775a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(View view) {
                            f.f(view, fd.b.t("DXQ=", "YvFPYzxf"));
                            HomePageAdapter.this.f460i.o(aVar2.f467a);
                        }
                    });
                    return;
                case 3:
                    str = "b28VZA==";
                    str2 = "RP8gqd2n";
                    strT = fd.b.t(str, str2);
                    f.e(strT, fd.b.t("BWgLbkUoMm89ZShhNGUhdFZtf28nZSEut4CWc0NyD24VLhxlBnk5bDVfGmk9KWIgEyASfQ==", "U07fpP0d"));
                    bVar.d.setText(strT);
                    if (aVar2.f468b.length() == 0) {
                    }
                    appCompatTextView = bVar.f464e;
                    if (z10) {
                        appCompatTextView.setVisibility(8);
                    } else {
                        appCompatTextView.setVisibility(0);
                        appCompatTextView.setText(aVar2.f468b);
                    }
                    m.r(d0Var.itemView, 600L, new l<View, eh.d>() { // from class: alldocumentreader.office.viewer.filereader.main.home.HomePageAdapter.onBindViewHolder.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // lh.l
                        public /* bridge */ /* synthetic */ eh.d invoke(View view) {
                            invoke2(view);
                            return eh.d.f10775a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(View view) {
                            f.f(view, fd.b.t("DXQ=", "YvFPYzxf"));
                            HomePageAdapter.this.f460i.o(aVar2.f467a);
                        }
                    });
                    return;
                case 4:
                    str = "N3gNZWw=";
                    str2 = "56H9ryCC";
                    strT = fd.b.t(str, str2);
                    f.e(strT, fd.b.t("BWgLbkUoMm89ZShhNGUhdFZtf28nZSEut4CWc0NyD24VLhxlBnk5bDVfGmk9KWIgEyASfQ==", "U07fpP0d"));
                    bVar.d.setText(strT);
                    if (aVar2.f468b.length() == 0) {
                    }
                    appCompatTextView = bVar.f464e;
                    if (z10) {
                        appCompatTextView.setVisibility(8);
                    } else {
                        appCompatTextView.setVisibility(0);
                        appCompatTextView.setText(aVar2.f468b);
                    }
                    m.r(d0Var.itemView, 600L, new l<View, eh.d>() { // from class: alldocumentreader.office.viewer.filereader.main.home.HomePageAdapter.onBindViewHolder.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // lh.l
                        public /* bridge */ /* synthetic */ eh.d invoke(View view) {
                            invoke2(view);
                            return eh.d.f10775a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(View view) {
                            f.f(view, fd.b.t("DXQ=", "YvFPYzxf"));
                            HomePageAdapter.this.f460i.o(aVar2.f467a);
                        }
                    });
                    return;
                case 5:
                    str = "NFBU";
                    str2 = "uXc11CpM";
                    strT = fd.b.t(str, str2);
                    f.e(strT, fd.b.t("BWgLbkUoMm89ZShhNGUhdFZtf28nZSEut4CWc0NyD24VLhxlBnk5bDVfGmk9KWIgEyASfQ==", "U07fpP0d"));
                    bVar.d.setText(strT);
                    if (aVar2.f468b.length() == 0) {
                    }
                    appCompatTextView = bVar.f464e;
                    if (z10) {
                        appCompatTextView.setVisibility(8);
                    } else {
                        appCompatTextView.setVisibility(0);
                        appCompatTextView.setText(aVar2.f468b);
                    }
                    m.r(d0Var.itemView, 600L, new l<View, eh.d>() { // from class: alldocumentreader.office.viewer.filereader.main.home.HomePageAdapter.onBindViewHolder.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // lh.l
                        public /* bridge */ /* synthetic */ eh.d invoke(View view) {
                            invoke2(view);
                            return eh.d.f10775a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(View view) {
                            f.f(view, fd.b.t("DXQ=", "YvFPYzxf"));
                            HomePageAdapter.this.f460i.o(aVar2.f467a);
                        }
                    });
                    return;
                case 6:
                    str = "JlhU";
                    str2 = "VP2QBd0C";
                    strT = fd.b.t(str, str2);
                    f.e(strT, fd.b.t("BWgLbkUoMm89ZShhNGUhdFZtf28nZSEut4CWc0NyD24VLhxlBnk5bDVfGmk9KWIgEyASfQ==", "U07fpP0d"));
                    bVar.d.setText(strT);
                    if (aVar2.f468b.length() == 0) {
                    }
                    appCompatTextView = bVar.f464e;
                    if (z10) {
                        appCompatTextView.setVisibility(8);
                    } else {
                        appCompatTextView.setVisibility(0);
                        appCompatTextView.setText(aVar2.f468b);
                    }
                    m.r(d0Var.itemView, 600L, new l<View, eh.d>() { // from class: alldocumentreader.office.viewer.filereader.main.home.HomePageAdapter.onBindViewHolder.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // lh.l
                        public /* bridge */ /* synthetic */ eh.d invoke(View view) {
                            invoke2(view);
                            return eh.d.f10775a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(View view) {
                            f.f(view, fd.b.t("DXQ=", "YvFPYzxf"));
                            HomePageAdapter.this.f460i.o(aVar2.f467a);
                        }
                    });
                    return;
                case 7:
                    i12 = R.string.directories;
                    strT = activity.getString(i12);
                    f.e(strT, fd.b.t("BWgLbkUoMm89ZShhNGUhdFZtf28nZSEut4CWc0NyD24VLhxlBnk5bDVfGmk9KWIgEyASfQ==", "U07fpP0d"));
                    bVar.d.setText(strT);
                    if (aVar2.f468b.length() == 0) {
                    }
                    appCompatTextView = bVar.f464e;
                    if (z10) {
                        appCompatTextView.setVisibility(8);
                    } else {
                        appCompatTextView.setVisibility(0);
                        appCompatTextView.setText(aVar2.f468b);
                    }
                    m.r(d0Var.itemView, 600L, new l<View, eh.d>() { // from class: alldocumentreader.office.viewer.filereader.main.home.HomePageAdapter.onBindViewHolder.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // lh.l
                        public /* bridge */ /* synthetic */ eh.d invoke(View view) {
                            invoke2(view);
                            return eh.d.f10775a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(View view) {
                            f.f(view, fd.b.t("DXQ=", "YvFPYzxf"));
                            HomePageAdapter.this.f460i.o(aVar2.f467a);
                        }
                    });
                    return;
                case 8:
                    i12 = R.string.favorites;
                    strT = activity.getString(i12);
                    f.e(strT, fd.b.t("BWgLbkUoMm89ZShhNGUhdFZtf28nZSEut4CWc0NyD24VLhxlBnk5bDVfGmk9KWIgEyASfQ==", "U07fpP0d"));
                    bVar.d.setText(strT);
                    if (aVar2.f468b.length() == 0) {
                    }
                    appCompatTextView = bVar.f464e;
                    if (z10) {
                        appCompatTextView.setVisibility(8);
                    } else {
                        appCompatTextView.setVisibility(0);
                        appCompatTextView.setText(aVar2.f468b);
                    }
                    m.r(d0Var.itemView, 600L, new l<View, eh.d>() { // from class: alldocumentreader.office.viewer.filereader.main.home.HomePageAdapter.onBindViewHolder.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // lh.l
                        public /* bridge */ /* synthetic */ eh.d invoke(View view) {
                            invoke2(view);
                            return eh.d.f10775a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(View view) {
                            f.f(view, fd.b.t("DXQ=", "YvFPYzxf"));
                            HomePageAdapter.this.f460i.o(aVar2.f467a);
                        }
                    });
                    return;
                case 9:
                    i12 = R.string.feedback;
                    strT = activity.getString(i12);
                    f.e(strT, fd.b.t("BWgLbkUoMm89ZShhNGUhdFZtf28nZSEut4CWc0NyD24VLhxlBnk5bDVfGmk9KWIgEyASfQ==", "U07fpP0d"));
                    bVar.d.setText(strT);
                    if (aVar2.f468b.length() == 0) {
                    }
                    appCompatTextView = bVar.f464e;
                    if (z10) {
                        appCompatTextView.setVisibility(8);
                    } else {
                        appCompatTextView.setVisibility(0);
                        appCompatTextView.setText(aVar2.f468b);
                    }
                    m.r(d0Var.itemView, 600L, new l<View, eh.d>() { // from class: alldocumentreader.office.viewer.filereader.main.home.HomePageAdapter.onBindViewHolder.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // lh.l
                        public /* bridge */ /* synthetic */ eh.d invoke(View view) {
                            invoke2(view);
                            return eh.d.f10775a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(View view) {
                            f.f(view, fd.b.t("DXQ=", "YvFPYzxf"));
                            HomePageAdapter.this.f460i.o(aVar2.f467a);
                        }
                    });
                    return;
                case 10:
                    i12 = R.string.recycle_bin;
                    strT = activity.getString(i12);
                    f.e(strT, fd.b.t("BWgLbkUoMm89ZShhNGUhdFZtf28nZSEut4CWc0NyD24VLhxlBnk5bDVfGmk9KWIgEyASfQ==", "U07fpP0d"));
                    bVar.d.setText(strT);
                    if (aVar2.f468b.length() == 0) {
                    }
                    appCompatTextView = bVar.f464e;
                    if (z10) {
                        appCompatTextView.setVisibility(8);
                    } else {
                        appCompatTextView.setVisibility(0);
                        appCompatTextView.setText(aVar2.f468b);
                    }
                    m.r(d0Var.itemView, 600L, new l<View, eh.d>() { // from class: alldocumentreader.office.viewer.filereader.main.home.HomePageAdapter.onBindViewHolder.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // lh.l
                        public /* bridge */ /* synthetic */ eh.d invoke(View view) {
                            invoke2(view);
                            return eh.d.f10775a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(View view) {
                            f.f(view, fd.b.t("DXQ=", "YvFPYzxf"));
                            HomePageAdapter.this.f460i.o(aVar2.f467a);
                        }
                    });
                    return;
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    public final RecyclerView.d0 onCreateViewHolder(ViewGroup viewGroup, int i10) {
        f.f(viewGroup, fd.b.t("FWErZSJ0", "67eYLugU"));
        int type = HomePageLayoutType.LINEAR.getType();
        LayoutInflater layoutInflater = this.f461j;
        if (i10 == type) {
            View viewInflate = layoutInflater.inflate(R.layout.item_rcv_home_page_linear, viewGroup, false);
            f.e(viewInflate, fd.b.t("CGE0bxF0BG5WbCx0MXJkaQhmOmE2ZVtSm4DNZ1NfGWkKZSxySCA9YUJlI3R4ICxhCnMzKQ==", "1mCCyk6u"));
            return new c(viewInflate);
        }
        View viewInflate2 = layoutInflater.inflate(R.layout.item_rcv_home_page_grid, viewGroup, false);
        f.e(viewInflate2, fd.b.t("CGE0bxF0BG5WbCx0MXJkaQhmOmE2ZVtSrIDocDdnJl8DciRkSCA9YUJlI3R4ICxhCnMzKQ==", "oeNeNNVC"));
        return new a(viewInflate2);
    }
}
