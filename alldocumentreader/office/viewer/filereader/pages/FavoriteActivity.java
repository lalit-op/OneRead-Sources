package alldocumentreader.office.viewer.filereader.pages;

import alldocumentreader.office.viewer.filereader.R;
import alldocumentreader.office.viewer.filereader.data.enumerate.SortContentType;
import alldocumentreader.office.viewer.filereader.data.enumerate.SortOrderType;
import alldocumentreader.office.viewer.filereader.data.loadfile.LoadFileDataUtil;
import alldocumentreader.office.viewer.filereader.pages.dialog.FileMoreBottomDialog;
import alldocumentreader.office.viewer.filereader.pages.dialog.u;
import alldocumentreader.office.viewer.filereader.pages.dialog.w;
import alldocumentreader.office.viewer.filereader.pages.dialog.z;
import alldocumentreader.office.viewer.filereader.process.ProcessFileUtil;
import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import androidx.appcompat.app.b.DBDataRepo;
import androidx.appcompat.app.d.BaseSdPermissionActivity2;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.io.File;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class FavoriteActivity extends m0.b implements alldocumentreader.office.viewer.filereader.pages.list.i.b, u.a, alldocumentreader.office.viewer.filereader.pages.dialog.m, alldocumentreader.office.viewer.filereader.pages.dialog.o.a {
    public static e0.d G;
    public ArrayList<e0.d> A;
    public boolean B;
    public boolean C;
    public boolean D;
    public boolean E;
    public z F;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public AppCompatTextView f536m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public AppCompatImageView f537n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public AppCompatImageView f538o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public AppCompatImageView f539p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public View f540q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public RecyclerView f541r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public View f542s;
    public View t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public View f543u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public View f544v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public View f545w;
    public alldocumentreader.office.viewer.filereader.pages.list.f x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public f8.b f546y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final eh.c f547z;

    public static final class a extends RecyclerView.t {
        public a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.t
        @SuppressLint({"NotifyDataSetChanged"})
        public final void onScrollStateChanged(RecyclerView recyclerView, int i10) {
            alldocumentreader.office.viewer.filereader.pages.list.f fVar;
            kotlin.jvm.internal.f.f(recyclerView, fd.b.t("AGUNeQZsP3IGaR13", "ZhqVTaJ0"));
            super.onScrollStateChanged(recyclerView, i10);
            boolean z10 = i10 == 0;
            FavoriteActivity favoriteActivity = FavoriteActivity.this;
            favoriteActivity.B = z10;
            if (i10 == 0 && favoriteActivity.C) {
                favoriteActivity.C = false;
                if (favoriteActivity.isDestroyed() || (fVar = favoriteActivity.x) == null) {
                    return;
                }
                fVar.b();
            }
        }
    }

    public FavoriteActivity() {
        new LinkedHashMap();
        this.f547z = kotlin.a.a(new lh.a<Handler>() { // from class: alldocumentreader.office.viewer.filereader.pages.FavoriteActivity$mainHandler$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // lh.a
            public final Handler invoke() {
                return new Handler(Looper.getMainLooper());
            }
        });
        this.A = new ArrayList<>();
        this.B = true;
    }

    @Override // alldocumentreader.office.viewer.filereader.pages.dialog.m
    public final void E(alldocumentreader.office.viewer.filereader.pages.dialog.i iVar, String str, String str2) {
        fd.b.t("EWk1bCdn", "EQuTHZps");
        kotlin.jvm.internal.f.f(str, fd.b.t("BXYsaQhhL2xVUz1hN2U=", "Yt6A6KeA"));
        kotlin.jvm.internal.f.f(str2, fd.b.t("FmU8dQ1yKFNAYS5l", "whxlT1Xm"));
        if (str.length() == 0) {
            return;
        }
        if (str2.length() == 0) {
            return;
        }
        iVar.u0();
        z zVar = this.F;
        if (zVar != null) {
            zVar.u0();
        }
        int i10 = z.f733o0;
        z zVarA = z.a.a(str, str2);
        this.F = zVarA;
        androidx.fragment.app.i supportFragmentManager = getSupportFragmentManager();
        kotlin.jvm.internal.f.e(supportFragmentManager, fd.b.t("MnUzcF1yN0ZCYS1tNm5FTTtuFmcVcg==", "73AC2C4u"));
        zVarA.y0(supportFragmentManager);
    }

    @Override // m0.e
    public final void G() {
    }

    @Override // f8.a
    public final int I() {
        return R.layout.activity_favorite;
    }

    @Override // f8.a
    public final void J() {
        r6.c.a aVar = r6.c.f15755h;
        if (aVar.a().i(this)) {
            a.i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, fd.b.t("E2Rz", "vsguiJ5Y"), a.i.j("E2QxZhBsNl8jaBd3DGYHbFdlcg==", "kSfU1gkF", "B28jdAFuOVRJcGU=", "VNAPRLEl", "G3QLbSxk", "LJW00fLs"));
            aVar.a().j(this);
        }
        a.m.z0(false, this);
        a0.a.f49e0 = false;
        a0.a.f65m0 = false;
        G = null;
        alldocumentreader.office.viewer.filereader.data.b.a aVar2 = alldocumentreader.office.viewer.filereader.data.b.x;
        SortOrderType sortOrderType = aVar2.a(this).i();
        SortContentType sortContentType = aVar2.a(this).h();
        ArrayList arrayListA = LoadFileDataUtil.a(this, true);
        kotlin.jvm.internal.f.f(sortContentType, "sortContentType");
        kotlin.jvm.internal.f.f(sortOrderType, "sortOrderType");
        ArrayList<e0.d> arrayList = new ArrayList<>(arrayListA);
        try {
            fh.d.Z(arrayList, new e.b(sortContentType, sortOrderType));
        } catch (Throwable th2) {
            fd.b.P("fmusl", th2);
        }
        this.A = arrayList;
        final alldocumentreader.office.viewer.filereader.pages.list.f fVar = new alldocumentreader.office.viewer.filereader.pages.list.f(this, arrayList, this);
        new lh.l<Integer, eh.d>() { // from class: alldocumentreader.office.viewer.filereader.pages.FavoriteActivity$initData$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // lh.l
            public /* bridge */ /* synthetic */ eh.d invoke(Integer num) {
                invoke(num.intValue());
                return eh.d.f10775a;
            }

            public final void invoke(int i10) {
                boolean z10 = false;
                if (i10 >= 0 && i10 < fVar.getItemCount()) {
                    z10 = true;
                }
                if (!z10 || this.isDestroyed()) {
                    return;
                }
                FavoriteActivity favoriteActivity = this;
                if (favoriteActivity.f541r != null) {
                    alldocumentreader.office.viewer.filereader.pages.list.f fVar2 = fVar;
                    if (favoriteActivity.B) {
                        fVar2.c(i10);
                    } else {
                        favoriteActivity.C = true;
                    }
                }
            }
        };
        this.x = fVar;
        l.c cVarA = l.c.f13678s.a(this);
        DBDataRepo.a aVar3 = DBDataRepo.f1654l;
        Context context = cVarA.f13684a;
        if (aVar3.a(context).f1662h.size() <= 0 || (cVarA.k() & 8) != 0) {
            return;
        }
        cVarA.t(cVarA.k() | 8);
        alldocumentreader.office.viewer.filereader.utils.debug.j.f998e.a(context);
    }

    @Override // f8.a
    public final void K() {
        char c4;
        char c10;
        alldocumentreader.office.viewer.filereader.pages.list.f fVar;
        this.f536m = (AppCompatTextView) findViewById(R.id.tv_name);
        this.f537n = (AppCompatImageView) findViewById(R.id.iv_option_1);
        this.f538o = (AppCompatImageView) findViewById(R.id.iv_option_2);
        this.f539p = (AppCompatImageView) findViewById(R.id.iv_option_3);
        this.f540q = findViewById(R.id.cl_empty);
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.rcv_list);
        kotlin.jvm.internal.f.e(recyclerView, "");
        alldocumentreader.office.viewer.filereader.utils.o.g(recyclerView);
        this.f541r = recyclerView;
        this.f542s = findViewById(R.id.bottom_layout);
        this.f545w = findViewById(R.id.bottom_placeholder);
        this.t = findViewById(R.id.ll_share);
        View viewFindViewById = findViewById(R.id.ll_remove);
        this.f543u = viewFindViewById;
        if (viewFindViewById != null) {
            viewFindViewById.setVisibility(8);
        }
        this.f544v = findViewById(R.id.ll_delete);
        View view = this.t;
        if (view != null) {
            a.m.r(view, 2000L, new lh.l<View, eh.d>() { // from class: alldocumentreader.office.viewer.filereader.pages.FavoriteActivity$initView$2
                {
                    super(1);
                }

                @Override // lh.l
                public /* bridge */ /* synthetic */ eh.d invoke(View view2) {
                    invoke2(view2);
                    return eh.d.f10775a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(View view2) {
                    kotlin.jvm.internal.f.f(view2, fd.b.t("G3Q=", "a9GLrVfL"));
                    a.m.F(11, 23);
                    alldocumentreader.office.viewer.filereader.pages.list.f fVar2 = this.this$0.x;
                    if (fVar2 != null) {
                        ArrayList<e0.d> arrayListH = fVar2.h();
                        FavoriteActivity favoriteActivity = this.this$0;
                        String string = favoriteActivity.getString(R.string.all_reader_share_text_short_1, favoriteActivity.getString(R.string.one_read), fd.b.t("GnQacBY6dS8jdFZzOm0YbFZoV2EvdCUuO3QcLz9BGmoLdQ==", "WxJPSzbx"));
                        kotlin.jvm.internal.f.e(string, fd.b.t("BWU+UxByIW5XKBguIHRDaTRnWWEcbGlypIDNcAJhDGEhbyRzEGEmdB5BGlAMR2FfD1I7KQ==", "4rbJdHUi"));
                        ProcessFileUtil.m(favoriteActivity, arrayListH, string);
                    }
                }
            });
        }
        View view2 = this.f543u;
        int i10 = 0;
        if (view2 != null) {
            view2.setOnClickListener(new g(this, i10));
        }
        View view3 = this.f544v;
        if (view3 != null) {
            view3.setOnClickListener(new h(this, i10));
        }
        View viewFindViewById2 = findViewById(R.id.iv_close);
        if (viewFindViewById2 != null) {
            viewFindViewById2.setOnClickListener(new alldocumentreader.office.viewer.filereader.main.f(this, 3));
        }
        RecyclerView recyclerView2 = this.f541r;
        if (recyclerView2 != null) {
            recyclerView2.setLayoutManager(new LinearLayoutManager(this, 1, false));
        }
        RecyclerView recyclerView3 = this.f541r;
        if (recyclerView3 != null) {
            recyclerView3.setAdapter(this.x);
        }
        RecyclerView recyclerView4 = this.f541r;
        if (recyclerView4 != null && (fVar = this.x) != null) {
            fVar.d(recyclerView4);
        }
        RecyclerView recyclerView5 = this.f541r;
        if (recyclerView5 != null) {
            recyclerView5.addOnScrollListener(new a());
        }
        S(false);
        try {
            String strSubstring = ff.a.b(this).substring(2073, 2104);
            kotlin.jvm.internal.f.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
            Charset charset = kotlin.text.a.f13524a;
            byte[] bytes = strSubstring.getBytes(charset);
            kotlin.jvm.internal.f.e(bytes, "this as java.lang.String).getBytes(charset)");
            byte[] bytes2 = "eb149be8113e5cfdf412cdbe5a432ac".getBytes(charset);
            kotlin.jvm.internal.f.e(bytes2, "this as java.lang.String).getBytes(charset)");
            long j10 = 2;
            if (System.currentTimeMillis() % j10 == 0) {
                int iNextInt = ff.a.f11368a.nextInt(0, bytes.length / 2);
                int i11 = 0;
                while (true) {
                    if (i11 > iNextInt) {
                        c10 = 0;
                        break;
                    } else {
                        if (bytes[i11] != bytes2[i11]) {
                            c10 = 16;
                            break;
                        }
                        i11++;
                    }
                }
                if ((c10 ^ 0) != 0) {
                    ff.a.a();
                    throw null;
                }
            } else if (!Arrays.equals(bytes2, bytes)) {
                ff.a.a();
                throw null;
            }
            try {
                String strSubstring2 = of.a.b(this).substring(1628, 1659);
                kotlin.jvm.internal.f.e(strSubstring2, "this as java.lang.String…ing(startIndex, endIndex)");
                Charset charset2 = kotlin.text.a.f13524a;
                byte[] bytes3 = strSubstring2.getBytes(charset2);
                kotlin.jvm.internal.f.e(bytes3, "this as java.lang.String).getBytes(charset)");
                byte[] bytes4 = "95ea9afb11110bf9767f1c0657c4721".getBytes(charset2);
                kotlin.jvm.internal.f.e(bytes4, "this as java.lang.String).getBytes(charset)");
                if (System.currentTimeMillis() % j10 != 0) {
                    if (Arrays.equals(bytes4, bytes3)) {
                        return;
                    }
                    of.a.a();
                    throw null;
                }
                int i12 = 0;
                int iNextInt2 = of.a.f15085a.nextInt(0, bytes3.length / 2);
                while (true) {
                    if (i12 > iNextInt2) {
                        c4 = 0;
                        break;
                    } else {
                        if (bytes3[i12] != bytes4[i12]) {
                            c4 = 16;
                            break;
                        }
                        i12++;
                    }
                }
                if ((c4 ^ 0) == 0) {
                    return;
                }
                of.a.a();
                throw null;
            } catch (Exception e4) {
                e4.printStackTrace();
                of.a.a();
                throw null;
            }
        } catch (Exception e10) {
            e10.printStackTrace();
            ff.a.a();
            throw null;
        }
    }

    @Override // androidx.appcompat.app.d.BaseSdPermissionActivity2
    public final void M() {
        a.i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, fd.b.t("BW4pcg1vKSABMG1wMXInaRVzP28sXwBk", "J1yB3kEE"), fd.b.t("FGU/bQ1zPmlfbhJnJmEkdDljOmkhaw==", "IUOnKMud"));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.appcompat.app.d.BaseSdPermissionActivity2
    public final void O() {
        a.i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, fd.b.t("BW4pcg1vKSABMG1wMXInaRVzP28sXwBk", "Tlckbsg8"), fd.b.t("AmUcbQxzKWk/bidzN18Mb11l", "OpgS3juF"));
        androidx.lifecycle.f fVar = this.f546y;
        w wVar = fVar instanceof w ? (w) fVar : null;
        if (wVar != null) {
            androidx.fragment.app.i supportFragmentManager = getSupportFragmentManager();
            kotlin.jvm.internal.f.e(supportFragmentManager, fd.b.t("F3U9cAtyOUZCYSptMW4+TQduN2cncg==", "WBdBnFxW"));
            wVar.d(supportFragmentManager);
            f8.b bVar = this.f546y;
            if (bVar != 0) {
                long j10 = 0;
                if ((bVar instanceof w) && ((w) bVar).h() > 0) {
                    j10 = 1000;
                }
                ((Handler) this.f547z.getValue()).postDelayed(new alldocumentreader.office.viewer.filereader.main.g(bVar, 1), j10);
            }
        }
    }

    @Override // androidx.appcompat.app.d.BaseSdPermissionActivity2
    public final void R() {
        a.i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, fd.b.t("A24Uch9vCSABMGpwNnJcaSlzHm8eX0Vk", "1WbpvmXH"), fd.b.t("R2UXbSdzEGlfbhVzN19CaDV3", "eb7eNcR9"));
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0065  */
    public final void S(boolean z10) {
        boolean z11;
        e0.d dVar = G;
        if (dVar != null) {
            ArrayList<e0.d> arrayList = this.A;
            if (arrayList instanceof mh.a) {
                kotlin.jvm.internal.j.b(arrayList, "kotlin.collections.MutableCollection");
                throw null;
            }
            arrayList.remove(dVar);
            G = null;
        }
        if (z10) {
            alldocumentreader.office.viewer.filereader.data.b.a aVar = alldocumentreader.office.viewer.filereader.data.b.x;
            SortOrderType sortOrderType = aVar.a(this).i();
            SortContentType sortContentType = aVar.a(this).h();
            ArrayList<e0.d> arrayList2 = this.A;
            kotlin.jvm.internal.f.f(arrayList2, "<this>");
            kotlin.jvm.internal.f.f(sortContentType, "sortContentType");
            kotlin.jvm.internal.f.f(sortOrderType, "sortOrderType");
            ArrayList<e0.d> arrayList3 = new ArrayList<>(arrayList2);
            try {
                fh.d.Z(arrayList3, new e.b(sortContentType, sortOrderType));
            } catch (Throwable th2) {
                fd.b.P("fmusl", th2);
            }
            this.A = arrayList3;
        }
        alldocumentreader.office.viewer.filereader.pages.list.f fVar = this.x;
        if (fVar != null) {
            fVar.p(this.A);
        }
        alldocumentreader.office.viewer.filereader.pages.list.f fVar2 = this.x;
        if (fVar2 != null) {
            z11 = fVar2.f837o;
        }
        W(z11);
    }

    public final void T() {
        alldocumentreader.office.viewer.filereader.data.b.a aVar = alldocumentreader.office.viewer.filereader.data.b.x;
        SortOrderType sortOrderType = aVar.a(this).i();
        SortContentType sortContentType = aVar.a(this).h();
        alldocumentreader.office.viewer.filereader.pages.list.f fVar = this.x;
        boolean z10 = false;
        ArrayList arrayListA = LoadFileDataUtil.a(this, !(fVar != null && fVar.f837o));
        kotlin.jvm.internal.f.f(sortContentType, "sortContentType");
        kotlin.jvm.internal.f.f(sortOrderType, "sortOrderType");
        ArrayList<e0.d> arrayList = new ArrayList<>(arrayListA);
        try {
            fh.d.Z(arrayList, new e.b(sortContentType, sortOrderType));
        } catch (Throwable th2) {
            fd.b.P("fmusl", th2);
        }
        this.A = arrayList;
        alldocumentreader.office.viewer.filereader.pages.list.f fVar2 = this.x;
        if (fVar2 != null) {
            fVar2.p(arrayList);
        }
        alldocumentreader.office.viewer.filereader.pages.list.f fVar3 = this.x;
        if (fVar3 != null && fVar3.f837o) {
            z10 = true;
        }
        W(z10);
    }

    public final void U(e0.d dVar) {
        alldocumentreader.office.viewer.filereader.pages.dialog.a aVar = new alldocumentreader.office.viewer.filereader.pages.dialog.a();
        androidx.fragment.app.i supportFragmentManager = getSupportFragmentManager();
        kotlin.jvm.internal.f.e(supportFragmentManager, fd.b.t("AXUecApyLkYiYR9tNm4cTVJuU2cmcg==", "JE8dM0Ir"));
        aVar.y0(supportFragmentManager);
        a0.a.c0 = true;
        a0.a.f47d0 = true;
        a0.a.f51f0 = true;
        a0.a.f65m0 = true;
        a0.a.f67n0 = true;
        DBDataRepo.f1654l.a(this).n(dVar);
        this.A.remove(dVar);
        S(false);
    }

    public final void V(boolean z10) {
        View view;
        View view2;
        if (!z10) {
            if (this.E || (view = this.f542s) == null) {
                return;
            }
            fd.b.J(view, new lh.a<eh.d>() { // from class: alldocumentreader.office.viewer.filereader.pages.FavoriteActivity$showHideBottomWithAnim$2$1
                {
                    super(0);
                }

                @Override // lh.a
                public /* bridge */ /* synthetic */ eh.d invoke() {
                    invoke2();
                    return eh.d.f10775a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    this.this$0.E = true;
                }
            }, new lh.a<eh.d>() { // from class: alldocumentreader.office.viewer.filereader.pages.FavoriteActivity$showHideBottomWithAnim$2$2
                {
                    super(0);
                }

                @Override // lh.a
                public /* bridge */ /* synthetic */ eh.d invoke() {
                    invoke2();
                    return eh.d.f10775a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    this.this$0.E = false;
                }
            });
            return;
        }
        if (this.D || (view2 = this.f542s) == null) {
            return;
        }
        lh.a<eh.d> aVar = new lh.a<eh.d>() { // from class: alldocumentreader.office.viewer.filereader.pages.FavoriteActivity$showHideBottomWithAnim$1$1
            {
                super(0);
            }

            @Override // lh.a
            public /* bridge */ /* synthetic */ eh.d invoke() {
                invoke2();
                return eh.d.f10775a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                this.this$0.D = true;
            }
        };
        lh.a<eh.d> aVar2 = new lh.a<eh.d>() { // from class: alldocumentreader.office.viewer.filereader.pages.FavoriteActivity$showHideBottomWithAnim$1$2
            {
                super(0);
            }

            @Override // lh.a
            public /* bridge */ /* synthetic */ eh.d invoke() {
                invoke2();
                return eh.d.f10775a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                this.this$0.D = false;
            }
        };
        fd.b.t("DGkidw==", "OqzGxsB1");
        view2.setVisibility(4);
        view2.post(new r.a(0, view2, aVar2, aVar));
    }

    /* JADX WARN: Code duplicated, block: B:136:0x016c  */
    public final void W(boolean z10) {
        AppCompatImageView appCompatImageView;
        View.OnClickListener hVar;
        AppCompatImageView appCompatImageView2;
        int i10;
        boolean z11;
        boolean z12;
        int i11 = 1;
        if (this.A.isEmpty()) {
            View view = this.f540q;
            if (view != null) {
                view.setVisibility(0);
            }
            RecyclerView recyclerView = this.f541r;
            if (recyclerView != null) {
                recyclerView.setVisibility(8);
            }
            alldocumentreader.office.viewer.filereader.pages.list.f fVar = this.x;
            if (fVar != null) {
                fVar.f837o = false;
            }
            AppCompatTextView appCompatTextView = this.f536m;
            if (appCompatTextView != null) {
                appCompatTextView.setText(getString(R.string.favorites));
            }
            AppCompatImageView appCompatImageView3 = this.f537n;
            if (appCompatImageView3 != null) {
                appCompatImageView3.setVisibility(8);
            }
            AppCompatImageView appCompatImageView4 = this.f538o;
            if (appCompatImageView4 != null) {
                appCompatImageView4.setVisibility(8);
            }
            AppCompatImageView appCompatImageView5 = this.f537n;
            if (appCompatImageView5 != null) {
                appCompatImageView5.setOnClickListener(null);
            }
            AppCompatImageView appCompatImageView6 = this.f538o;
            if (appCompatImageView6 != null) {
                appCompatImageView6.setOnClickListener(null);
            }
            AppCompatImageView appCompatImageView7 = this.f539p;
            if (appCompatImageView7 != null) {
                appCompatImageView7.setImageResource(R.drawable.ic_search);
            }
            appCompatImageView = this.f539p;
            if (appCompatImageView != null) {
                hVar = new a.e(this, 5);
                appCompatImageView.setOnClickListener(hVar);
            }
        } else {
            View view2 = this.f540q;
            if (view2 != null) {
                view2.setVisibility(8);
            }
            RecyclerView recyclerView2 = this.f541r;
            if (recyclerView2 != null) {
                recyclerView2.setVisibility(0);
            }
            if (z10) {
                alldocumentreader.office.viewer.filereader.pages.list.f fVar2 = this.x;
                int i12 = fVar2 != null ? fVar2.i() : 0;
                AppCompatTextView appCompatTextView2 = this.f536m;
                if (appCompatTextView2 != null) {
                    appCompatTextView2.setText(getString(R.string.x_selected, String.valueOf(i12)));
                }
                AppCompatImageView appCompatImageView8 = this.f537n;
                if (appCompatImageView8 != null) {
                    appCompatImageView8.setVisibility(8);
                }
                AppCompatImageView appCompatImageView9 = this.f538o;
                if (appCompatImageView9 != null) {
                    appCompatImageView9.setVisibility(8);
                }
                alldocumentreader.office.viewer.filereader.pages.list.f fVar3 = this.x;
                if (fVar3 != null && fVar3.j()) {
                    appCompatImageView2 = this.f539p;
                    if (appCompatImageView2 != null) {
                        i10 = R.drawable.ic_unselect_all;
                        appCompatImageView2.setImageResource(i10);
                    }
                } else {
                    appCompatImageView2 = this.f539p;
                    if (appCompatImageView2 != null) {
                        i10 = R.drawable.ic_select_all;
                        appCompatImageView2.setImageResource(i10);
                    }
                }
                AppCompatImageView appCompatImageView10 = this.f537n;
                if (appCompatImageView10 != null) {
                    appCompatImageView10.setOnClickListener(null);
                }
                AppCompatImageView appCompatImageView11 = this.f538o;
                if (appCompatImageView11 != null) {
                    appCompatImageView11.setOnClickListener(null);
                }
                appCompatImageView = this.f539p;
                if (appCompatImageView != null) {
                    hVar = new a.f(this, 7);
                    appCompatImageView.setOnClickListener(hVar);
                }
            } else {
                AppCompatImageView appCompatImageView12 = this.f537n;
                if (appCompatImageView12 != null) {
                    appCompatImageView12.setVisibility(0);
                }
                AppCompatImageView appCompatImageView13 = this.f538o;
                if (appCompatImageView13 != null) {
                    appCompatImageView13.setVisibility(0);
                }
                AppCompatTextView appCompatTextView3 = this.f536m;
                if (appCompatTextView3 != null) {
                    appCompatTextView3.setText(getString(R.string.favorites));
                }
                AppCompatImageView appCompatImageView14 = this.f537n;
                if (appCompatImageView14 != null) {
                    appCompatImageView14.setImageResource(R.drawable.ic_select);
                }
                AppCompatImageView appCompatImageView15 = this.f538o;
                if (appCompatImageView15 != null) {
                    appCompatImageView15.setImageResource(R.drawable.ic_sort);
                }
                AppCompatImageView appCompatImageView16 = this.f539p;
                if (appCompatImageView16 != null) {
                    appCompatImageView16.setImageResource(R.drawable.ic_search);
                }
                AppCompatImageView appCompatImageView17 = this.f537n;
                if (appCompatImageView17 != null) {
                    appCompatImageView17.setOnClickListener(new a.g(this, 4));
                }
                AppCompatImageView appCompatImageView18 = this.f538o;
                if (appCompatImageView18 != null) {
                    appCompatImageView18.setOnClickListener(new g(this, i11));
                }
                appCompatImageView = this.f539p;
                if (appCompatImageView != null) {
                    hVar = new h(this, i11);
                    appCompatImageView.setOnClickListener(hVar);
                }
            }
        }
        alldocumentreader.office.viewer.filereader.pages.list.f fVar4 = this.x;
        if (!(fVar4 != null && fVar4.f837o)) {
            View view3 = this.f542s;
            if (view3 != null) {
                view3.setVisibility(8);
            }
            View view4 = this.f545w;
            if (view4 == null) {
                return;
            }
            view4.setVisibility(8);
            return;
        }
        if (fVar4 != null) {
            Iterator<e0.d> it = fVar4.f834l.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z12 = false;
                    break;
                } else if (it.next().d) {
                    z12 = true;
                    break;
                }
            }
            if (z12) {
                z11 = true;
            } else {
                z11 = false;
            }
        } else {
            z11 = false;
        }
        if (z11) {
            View view5 = this.f542s;
            if (view5 != null && view5.getVisibility() == 8) {
                View view6 = this.f545w;
                if (view6 != null) {
                    view6.setVisibility(0);
                }
                V(true);
                return;
            }
            return;
        }
        View view7 = this.f542s;
        if (((view7 == null || view7.getVisibility() != 0) ? 0 : 1) != 0) {
            View view8 = this.f545w;
            if (view8 != null) {
                view8.setVisibility(8);
            }
            V(false);
        }
    }

    @Override // alldocumentreader.office.viewer.filereader.pages.list.i.b
    public final void a(e0.d dVar) {
        fd.b.t("FGkCZShvPmVs", "9Vuw4xSw");
        boolean z10 = false;
        a.m.D(11, 0, dVar);
        if (!new File(dVar.f10476g).exists()) {
            U(dVar);
            return;
        }
        e0.d dVarB = LoadFileDataUtil.b(this, dVar.f10476g);
        if (dVarB == null) {
            return;
        }
        if (dVarB.f10472b == 0) {
            long j10 = dVar.f10472b;
            if (j10 != 0) {
                dVarB.f10472b = j10;
            }
        }
        alldocumentreader.office.viewer.filereader.pages.list.f fVar = this.x;
        if (fVar != null && fVar.f837o) {
            z10 = true;
        }
        if (z10) {
            W(true);
        } else {
            ProcessFileUtil.f922a.l(this, dVarB);
        }
    }

    @Override // alldocumentreader.office.viewer.filereader.pages.list.i.b
    public final void b(e0.d dVar) {
        fd.b.t("FGkCZShvPmVs", "bj2M5fGz");
        a0.a.c0 = true;
        a0.a.f47d0 = true;
        a0.a.f51f0 = true;
        a0.a.f65m0 = true;
        a0.a.f67n0 = true;
        boolean zE = dVar.e();
        DBDataRepo.a aVar = DBDataRepo.f1654l;
        if (zE) {
            a.m.D(11, 1, dVar);
            aVar.a(this).a(dVar);
        } else {
            a.m.D(11, 2, dVar);
            aVar.a(this).n(dVar);
            this.A.remove(dVar);
            S(false);
        }
    }

    @Override // alldocumentreader.office.viewer.filereader.pages.list.i.b
    public final void c(e0.d dVar) {
        fd.b.t("FGkCZShvPmVs", "nbrZV4x0");
        a.m.D(11, 3, dVar);
        a.m.E(11, 40);
        if (!new File(dVar.f10476g).exists()) {
            U(dVar);
            return;
        }
        e0.d dVarB = LoadFileDataUtil.b(this, dVar.f10476g);
        if (dVarB == null) {
            return;
        }
        int i10 = FileMoreBottomDialog.f635n;
        FileMoreBottomDialog.a.a(this, 2, dVarB, new i(this)).show();
    }

    @Override // alldocumentreader.office.viewer.filereader.pages.dialog.m
    public final void e(alldocumentreader.office.viewer.filereader.pages.dialog.i iVar, final boolean z10, String str) {
        fd.b.t("FmkPbApn", "i9CHka36");
        fd.b.t("CGhSYwlQMXRo", "lJk7bPxi");
        this.f546y = iVar;
        BaseSdPermissionActivity2.f1679g = new lh.l<Boolean, eh.d>() { // from class: alldocumentreader.office.viewer.filereader.pages.FavoriteActivity$onSdCardPermission$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // lh.l
            public /* bridge */ /* synthetic */ eh.d invoke(Boolean bool) {
                invoke(bool.booleanValue());
                return eh.d.f10775a;
            }

            public final void invoke(boolean z11) {
                alldocumentreader.office.viewer.filereader.pages.dialog.i iVar2;
                if (z11) {
                    a.i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, fd.b.t("BW4pcg1vKSABMG1wMXInaRVzP28sXwBk", "1FEwzAO2"), fd.b.t("AmUcbQxzKWk/bidzN18Mb11l", "ncuXBa9L"));
                    if (z10) {
                        FavoriteActivity favoriteActivity = this;
                        f8.b bVar = favoriteActivity.f546y;
                        iVar2 = bVar instanceof alldocumentreader.office.viewer.filereader.pages.dialog.i ? (alldocumentreader.office.viewer.filereader.pages.dialog.i) bVar : null;
                        if (iVar2 != null) {
                            androidx.fragment.app.i supportFragmentManager = favoriteActivity.getSupportFragmentManager();
                            kotlin.jvm.internal.f.e(supportFragmentManager, fd.b.t("AXUecApyLkYiYR9tNm4cTVJuU2cmcg==", "V0EFzshz"));
                            iVar2.F0(supportFragmentManager);
                            return;
                        }
                        return;
                    }
                    FavoriteActivity favoriteActivity2 = this;
                    f8.b bVar2 = favoriteActivity2.f546y;
                    iVar2 = bVar2 instanceof alldocumentreader.office.viewer.filereader.pages.dialog.i ? (alldocumentreader.office.viewer.filereader.pages.dialog.i) bVar2 : null;
                    if (iVar2 != null) {
                        androidx.fragment.app.i supportFragmentManager2 = favoriteActivity2.getSupportFragmentManager();
                        kotlin.jvm.internal.f.e(supportFragmentManager2, fd.b.t("AXU4cAlyI0ZCYS1tNm5FTTtuFmcVcg==", "26rHfWtn"));
                        iVar2.E0(supportFragmentManager2);
                    }
                }
            }
        };
        iVar.u0();
        Q(str);
    }

    @Override // alldocumentreader.office.viewer.filereader.pages.dialog.o.a
    public final void f(List<e0.d> list) {
        fd.b.t("AGUDbxNlHGk8ZTVvN2UETFpzdA==", "xKvpN8St");
        a0.a.c0 = true;
        a0.a.f47d0 = true;
        a0.a.f51f0 = true;
        a0.a.f65m0 = true;
        a0.a.f67n0 = true;
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            e0.d.g((e0.d) it.next(), false);
        }
        DBDataRepo.f1654l.a(this).o(list);
        ArrayList<e0.d> arrayList = this.A;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (!list.contains((e0.d) obj)) {
                arrayList2.add(obj);
            }
        }
        this.A.clear();
        this.A.addAll(arrayList2);
        S(false);
    }

    @Override // m0.e
    public final void g() {
        T();
    }

    @Override // alldocumentreader.office.viewer.filereader.pages.dialog.m
    public final void i(final alldocumentreader.office.viewer.filereader.pages.dialog.i iVar, List<e0.d> list) {
        kotlin.jvm.internal.f.f(iVar, fd.b.t("AGksbAtn", "RYPLZiGA"));
        kotlin.jvm.internal.f.f(list, fd.b.t("FmUCZRFlHGk8ZTVvN2UETFpzdA==", "0z5423LX"));
        fd.b.f11340n = true;
        ProcessFileUtil.c(this, list, false, new lh.l<List<? extends e0.d>, eh.d>() { // from class: alldocumentreader.office.viewer.filereader.pages.FavoriteActivity$onFileDeleteConfirm$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // lh.l
            public /* bridge */ /* synthetic */ eh.d invoke(List<? extends e0.d> list2) {
                invoke2((List<e0.d>) list2);
                return eh.d.f10775a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<e0.d> list2) {
                kotlin.jvm.internal.f.f(list2, fd.b.t("DXQ=", "FhbIBrTL"));
                iVar.u0();
                alldocumentreader.office.viewer.filereader.pages.list.f fVar = this.x;
                if (fVar != null) {
                    fVar.f837o = false;
                }
                if (fVar != null) {
                    fVar.l(list2);
                }
                this.W(false);
                if (!this.isDestroyed() && !this.isFinishing()) {
                    String strT = fd.b.t("FGkCZTpkP2w1dB1fN28GZWxzWm80XylpIWUHdAB5", "SdlglIvM");
                    a.i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, a.j.i("G3QLbSxk", "0lx9qZJL", "AmkhZURsJHN0", "pDzxhV3d", "B28jdAFuOVRJcGU=", "VNAPRLEl", "G3QLbSxk", "LJW00fLs"), strT);
                    n.l.b(true, this);
                }
                fd.b.f11340n = false;
            }
        });
    }

    @Override // alldocumentreader.office.viewer.filereader.pages.dialog.u.a
    public final void j(f8.b bVar, final e0.d dVar, final String str) {
        fd.b.t("L2kHbDln", "TNKfVM7M");
        fd.b.t("FmUjYQllC2lcZQBvMGVs", "gLBlQsuN");
        kotlin.jvm.internal.f.f(str, fd.b.t("CmU6TgVtZQ==", "hem33ONC"));
        this.f546y = bVar;
        fd.b.f11340n = true;
        final String str2 = dVar.f10476g;
        ProcessFileUtil.e(this, dVar, str, new lh.l<Boolean, eh.d>() { // from class: alldocumentreader.office.viewer.filereader.pages.FavoriteActivity$onFileRename$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // lh.l
            public /* bridge */ /* synthetic */ eh.d invoke(Boolean bool) {
                invoke(bool.booleanValue());
                return eh.d.f10775a;
            }

            public final void invoke(boolean z10) {
                if (z10) {
                    a.m.E(11, 42);
                    for (e0.d dVar2 : this.this$0.A) {
                        if (dVar2 != null && kotlin.jvm.internal.f.a(dVar2.f10476g, str2)) {
                            String newName = str;
                            kotlin.jvm.internal.f.f(newName, "newName");
                            File parentFile = dVar2.i().getParentFile();
                            if (parentFile == null) {
                                break;
                            }
                            File file = new File(parentFile, newName);
                            String name = file.getName();
                            kotlin.jvm.internal.f.e(name, "renameFile.name");
                            dVar2.f10475f = name;
                            String path = file.getPath();
                            kotlin.jvm.internal.f.e(path, "renameFile.path");
                            dVar2.f10476g = path;
                            dVar2.f10474e = file.lastModified();
                            break;
                        }
                    }
                    alldocumentreader.office.viewer.filereader.pages.list.f fVar = this.this$0.x;
                    if (fVar != null) {
                        fVar.c(fVar.g(dVar));
                    }
                }
                if (!this.this$0.isDestroyed() && !this.this$0.isFinishing()) {
                    n.l.f(z10, this.this$0);
                }
                fd.b.f11340n = false;
            }
        });
    }

    @Override // alldocumentreader.office.viewer.filereader.pages.dialog.m
    public final void m(alldocumentreader.office.viewer.filereader.pages.dialog.i iVar, List<e0.d> list) {
        kotlin.jvm.internal.f.f(iVar, fd.b.t("FmkPbApn", "oBNtYSU3"));
        kotlin.jvm.internal.f.f(list, fd.b.t("FmUCZRFlHGk8ZTVvN2UETFpzdA==", "AvSnnLG4"));
        fd.b.L(this, null, new FavoriteActivity$onFileRecycleConfirm$1(this, list, iVar, null), 3);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x000b  */
    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        boolean z10;
        alldocumentreader.office.viewer.filereader.pages.list.f fVar = this.x;
        if (fVar != null) {
            z10 = fVar.f837o;
        }
        if (!z10) {
            super.onBackPressed();
            return;
        }
        if (fVar != null) {
            fVar.n(false, null);
        }
        W(false);
    }

    @Override // m0.b, f8.a, androidx.fragment.app.e, android.app.Activity
    @SuppressLint({"MissingSuperCall"})
    public final void onResume() {
        super.onResume();
        if (a0.a.f49e0) {
            a0.a.f49e0 = false;
            S(true);
        }
        if (a0.a.f65m0) {
            a0.a.f65m0 = false;
            T();
        }
    }

    @Override // alldocumentreader.office.viewer.filereader.pages.list.i.b
    public final void r(e0.d dVar) {
        fd.b.t("FGkCZShvPmVs", "EE0HsBZv");
        a(dVar);
    }
}
