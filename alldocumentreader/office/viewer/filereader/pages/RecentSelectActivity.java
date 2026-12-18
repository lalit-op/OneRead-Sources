package alldocumentreader.office.viewer.filereader.pages;

import alldocumentreader.office.viewer.filereader.R;
import alldocumentreader.office.viewer.filereader.pages.dialog.z;
import alldocumentreader.office.viewer.filereader.process.ProcessFileUtil;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import androidx.appcompat.app.b.DBDataRepo;
import androidx.appcompat.app.d.BaseSdPermissionActivity2;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import androidx.recyclerview.widget.RecyclerView;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlinx.coroutines.a0;

/* JADX INFO: loaded from: classes.dex */
public final class RecentSelectActivity extends m0.b implements alldocumentreader.office.viewer.filereader.pages.list.i.b, alldocumentreader.office.viewer.filereader.pages.dialog.p.a, alldocumentreader.office.viewer.filereader.pages.dialog.m {
    public String A;
    public boolean B;
    public boolean C;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public AppCompatImageView f576m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public AppCompatTextView f577n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public AppCompatImageView f578o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public RecyclerView f579p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public View f580q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public View f581r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public View f582s;
    public View t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public View f583u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public g.a f584v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final ArrayList<e0.d> f585w;
    public alldocumentreader.office.viewer.filereader.pages.dialog.i x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public z f586y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final Handler f587z;
    public static final String E = fd.b.t("F3MxZBZmN3A=", "vr3LcStd");
    public static final a D = new a();

    public static final class a {
        public static void a(androidx.fragment.app.e eVar, e0.d dVar) {
            fd.b.t("B28jdAF4dA==", "KeupNOK2");
            Intent intent = new Intent(eVar, (Class<?>) RecentSelectActivity.class);
            if (dVar != null) {
                intent.putExtra(fd.b.t("F3MxZBZmN3A=", "1adZjDgg"), dVar.f10476g);
            }
            eVar.startActivity(intent);
        }
    }

    public RecentSelectActivity() {
        new LinkedHashMap();
        this.f585w = new ArrayList<>();
        this.f587z = new Handler(Looper.getMainLooper());
    }

    @Override // alldocumentreader.office.viewer.filereader.pages.dialog.p.a
    public final void B(List<e0.d> list) {
        fd.b.t("AGUDbxNlHGk8ZTVvN2UETFpzdA==", "OrRWDcla");
        a.i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, fd.b.t("H28cZTpmM2xl", "VDi0E2Vj"), fd.b.t("FGkCZQhvKGUPch1tPHYNX1dvXGU=", "ksO3Z9U5"));
        a0.a.f47d0 = true;
        fd.b.t("E2MaaRNpLnk=", "4cEn4Zga");
        fd.b.t("AmkYZX5vCWVcTCNzdA==", "7jdt3mQi");
        Iterator<e0.d> it = list.iterator();
        while (it.hasNext()) {
            it.next().f10473c = 0L;
        }
        DBDataRepo.f1654l.a(this).q(list);
        finish();
    }

    @Override // alldocumentreader.office.viewer.filereader.pages.dialog.m
    public final void E(alldocumentreader.office.viewer.filereader.pages.dialog.i iVar, String str, String str2) {
        fd.b.t("JWk0bBZn", "77AUyTqM");
        kotlin.jvm.internal.f.f(str, fd.b.t("FHYRaR5hAWxVUzphMGU=", "cIuprcUH"));
        kotlin.jvm.internal.f.f(str2, fd.b.t("AGUfdQxyP1MgYRtl", "lhi40cpU"));
        if (str.length() == 0) {
            return;
        }
        if (str2.length() == 0) {
            return;
        }
        iVar.u0();
        z zVar = this.f586y;
        if (zVar != null) {
            zVar.u0();
        }
        int i10 = z.f733o0;
        z zVarA = z.a.a(str, str2);
        this.f586y = zVarA;
        androidx.fragment.app.i supportFragmentManager = getSupportFragmentManager();
        kotlin.jvm.internal.f.e(supportFragmentManager, fd.b.t("F3U9cAtyOUZCYSptMW4+TQduN2cncg==", "rkgwDVns"));
        zVarA.y0(supportFragmentManager);
    }

    @Override // m0.e
    public final void G() {
    }

    @Override // f8.a
    public final int I() {
        return R.layout.activity_recent_select;
    }

    @Override // f8.a
    public final void J() {
        char c4;
        int i10 = 0;
        a.m.z0(false, this);
        this.A = getIntent().getStringExtra(E);
        qf.a.c(this);
        try {
            String strSubstring = ag.a.b(this).substring(92, ShapeTypes.RIBBON_2);
            kotlin.jvm.internal.f.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
            Charset charset = kotlin.text.a.f13524a;
            byte[] bytes = strSubstring.getBytes(charset);
            kotlin.jvm.internal.f.e(bytes, "this as java.lang.String).getBytes(charset)");
            byte[] bytes2 = "010b05003074310b300906035504061".getBytes(charset);
            kotlin.jvm.internal.f.e(bytes2, "this as java.lang.String).getBytes(charset)");
            if (System.currentTimeMillis() % ((long) 2) == 0) {
                int iNextInt = ag.a.f273a.nextInt(0, bytes.length / 2);
                while (true) {
                    if (i10 > iNextInt) {
                        c4 = 0;
                        break;
                    } else {
                        if (bytes[i10] != bytes2[i10]) {
                            c4 = 16;
                            break;
                        }
                        i10++;
                    }
                }
                if ((c4 ^ 0) != 0) {
                    ag.a.a();
                    throw null;
                }
            } else if (!Arrays.equals(bytes2, bytes)) {
                ag.a.a();
                throw null;
            }
            g.a aVar = new g.a(this, this.f585w, this);
            aVar.f837o = true;
            this.f584v = aVar;
        } catch (Exception e4) {
            e4.printStackTrace();
            ag.a.a();
            throw null;
        }
    }

    @Override // f8.a
    public final void K() {
        this.f576m = (AppCompatImageView) findViewById(R.id.iv_back);
        this.f577n = (AppCompatTextView) findViewById(R.id.tv_name);
        this.f578o = (AppCompatImageView) findViewById(R.id.iv_select);
        this.f579p = (RecyclerView) findViewById(R.id.rcv_list);
        this.f580q = findViewById(R.id.bottom_placeholder);
        this.f581r = findViewById(R.id.bottom_layout);
        this.f582s = findViewById(R.id.ll_share);
        this.t = findViewById(R.id.ll_remove);
        this.f583u = findViewById(R.id.ll_delete);
        AppCompatImageView appCompatImageView = this.f576m;
        if (appCompatImageView != null) {
            appCompatImageView.setOnClickListener(new alldocumentreader.office.viewer.filereader.main.f(this, 6));
        }
        AppCompatTextView appCompatTextView = this.f577n;
        if (appCompatTextView != null) {
            appCompatTextView.setText(getString(R.string.x_selected, fd.b.t("MA==", "gvycwJ94")));
        }
        AppCompatImageView appCompatImageView2 = this.f578o;
        if (appCompatImageView2 != null) {
            appCompatImageView2.setImageResource(R.drawable.ic_select_all);
        }
        View view = this.f580q;
        if (view != null) {
            view.setVisibility(8);
        }
        View view2 = this.f581r;
        if (view2 != null) {
            view2.setVisibility(8);
        }
        RecyclerView recyclerView = this.f579p;
        if (recyclerView != null) {
            recyclerView.setAdapter(this.f584v);
        }
        kotlinx.coroutines.scheduling.b bVar = a0.f13539a;
        fd.b.L(this, kotlinx.coroutines.internal.i.f13595a, new RecentSelectActivity$loadData$1(this, null), 2);
        AppCompatImageView appCompatImageView3 = this.f578o;
        if (appCompatImageView3 != null) {
            appCompatImageView3.setOnClickListener(new a.e(this, 6));
        }
        View view3 = this.f582s;
        if (view3 != null) {
            a.m.r(view3, 2000L, new lh.l<View, eh.d>() { // from class: alldocumentreader.office.viewer.filereader.pages.RecentSelectActivity$initView$3
                {
                    super(1);
                }

                @Override // lh.l
                public /* bridge */ /* synthetic */ eh.d invoke(View view4) {
                    invoke2(view4);
                    return eh.d.f10775a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(View view4) {
                    kotlin.jvm.internal.f.f(view4, fd.b.t("DXQ=", "XtGgjDAX"));
                    a.m.F(10, 23);
                    g.a aVar = this.this$0.f584v;
                    if (aVar != null) {
                        ArrayList<e0.d> arrayListH = aVar.h();
                        RecentSelectActivity recentSelectActivity = this.this$0;
                        String string = recentSelectActivity.getString(R.string.all_reader_share_text_short_1, recentSelectActivity.getString(R.string.one_read), fd.b.t("DHQ5cBc6Yi9DdGNzPW06bANoM2EudBsuK3QPLxlBCGoddQ==", "DD6BGklB"));
                        kotlin.jvm.internal.f.e(string, fd.b.t("A2U5UxByJG5XKB8uJ3Q4aQhneGEubCxyioCQcDxhPmEnbyNzEGEjdB5BHVALRxpfM1IaKQ==", "TwIPh6xJ"));
                        ProcessFileUtil.m(recentSelectActivity, arrayListH, string);
                    }
                }
            });
        }
        View view4 = this.t;
        if (view4 != null) {
            view4.setOnClickListener(new a.f(this, 9));
        }
        View view5 = this.f583u;
        if (view5 != null) {
            view5.setOnClickListener(new a.g(this, 6));
        }
    }

    @Override // androidx.appcompat.app.d.BaseSdPermissionActivity2
    public final void M() {
        a.i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, fd.b.t("BW4pcg1vKSABMG1wMXInaRVzP28sXwBk", "GdrbjNgp"), fd.b.t("OGUCbSNzH2lfbhVnIWFfdAVjG2kTaw==", "1KHpJlP8"));
    }

    @Override // androidx.appcompat.app.d.BaseSdPermissionActivity2
    public final void O() {
        a.i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, fd.b.t("D25dcl9vEyABMGpwNnJcaSlzHm8eX0Vk", "eQn96wVb"), fd.b.t("FGU/bQ1zPmlfbhJzMF8ubwhl", "MMkeUvUd"));
    }

    @Override // androidx.appcompat.app.d.BaseSdPermissionActivity2
    public final void R() {
        a.i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, fd.b.t("BW4pcg1vKSABMG1wMXInaRVzP28sXwBk", "gseZF6PK"), fd.b.t("AmUcbQxzKWk/bidzN18baFx3", "ChLsaEv2"));
    }

    public final void S(boolean z10) {
        View view;
        View view2;
        if (!z10) {
            if (this.C || (view = this.f581r) == null) {
                return;
            }
            fd.b.J(view, new lh.a<eh.d>() { // from class: alldocumentreader.office.viewer.filereader.pages.RecentSelectActivity$showHideBottomWithAnim$2$1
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
                    this.this$0.C = true;
                }
            }, new lh.a<eh.d>() { // from class: alldocumentreader.office.viewer.filereader.pages.RecentSelectActivity$showHideBottomWithAnim$2$2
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
                    this.this$0.C = false;
                }
            });
            return;
        }
        if (this.B || (view2 = this.f581r) == null) {
            return;
        }
        lh.a<eh.d> aVar = new lh.a<eh.d>() { // from class: alldocumentreader.office.viewer.filereader.pages.RecentSelectActivity$showHideBottomWithAnim$1$1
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
                this.this$0.B = true;
            }
        };
        lh.a<eh.d> aVar2 = new lh.a<eh.d>() { // from class: alldocumentreader.office.viewer.filereader.pages.RecentSelectActivity$showHideBottomWithAnim$1$2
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
                this.this$0.B = false;
            }
        };
        fd.b.t("DGkidw==", "OqzGxsB1");
        view2.setVisibility(4);
        view2.post(new r.a(0, view2, aVar2, aVar));
    }

    public final void T() {
        AppCompatImageView appCompatImageView;
        int i10;
        g.a aVar = this.f584v;
        int i11 = aVar != null ? aVar.i() : 0;
        AppCompatTextView appCompatTextView = this.f577n;
        if (appCompatTextView != null) {
            appCompatTextView.setText(getString(R.string.x_selected, String.valueOf(i11)));
        }
        if (i11 == this.f585w.size()) {
            appCompatImageView = this.f578o;
            if (appCompatImageView != null) {
                i10 = R.drawable.ic_unselect_all;
                appCompatImageView.setImageResource(i10);
            }
        } else {
            appCompatImageView = this.f578o;
            if (appCompatImageView != null) {
                i10 = R.drawable.ic_select_all;
                appCompatImageView.setImageResource(i10);
            }
        }
        if (i11 > 0) {
            View view = this.f581r;
            if (view != null && view.getVisibility() == 8) {
                View view2 = this.f580q;
                if (view2 != null) {
                    view2.setVisibility(0);
                }
                S(true);
                return;
            }
            return;
        }
        View view3 = this.f581r;
        if (view3 != null && view3.getVisibility() == 0) {
            View view4 = this.f580q;
            if (view4 != null) {
                view4.setVisibility(8);
            }
            S(false);
        }
    }

    @Override // alldocumentreader.office.viewer.filereader.pages.list.i.b
    public final void a(e0.d dVar) {
        fd.b.t("AmkhZSlvKWVs", "CB2jeUlu");
        T();
    }

    @Override // alldocumentreader.office.viewer.filereader.pages.list.i.b
    public final void b(e0.d dVar) {
        fd.b.t("AmkhZSlvKWVs", "6Q1hyyOw");
    }

    @Override // alldocumentreader.office.viewer.filereader.pages.list.i.b
    public final void c(e0.d dVar) {
        fd.b.t("FGkCZShvPmVs", "O1Wmtahc");
    }

    @Override // alldocumentreader.office.viewer.filereader.pages.dialog.m
    public final void e(alldocumentreader.office.viewer.filereader.pages.dialog.i iVar, final boolean z10, String str) {
        fd.b.t("FmkPbApn", "A4coNs5w");
        fd.b.t("B2goYw9QLHRo", "cDcjQVTn");
        this.x = iVar;
        BaseSdPermissionActivity2.f1679g = new lh.l<Boolean, eh.d>() { // from class: alldocumentreader.office.viewer.filereader.pages.RecentSelectActivity$onSdCardPermission$1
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
                    a.i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, fd.b.t("V24Jch5vMiABMGpwNnJcaSlzHm8eX0Vk", "396mwVIk"), fd.b.t("AmUcbQxzKWk/bidzN18Mb11l", "RsSJQ2nV"));
                    if (z10) {
                        RecentSelectActivity recentSelectActivity = this;
                        alldocumentreader.office.viewer.filereader.pages.dialog.i iVar3 = recentSelectActivity.x;
                        iVar2 = iVar3 instanceof alldocumentreader.office.viewer.filereader.pages.dialog.i ? iVar3 : null;
                        if (iVar2 != null) {
                            androidx.fragment.app.i supportFragmentManager = recentSelectActivity.getSupportFragmentManager();
                            kotlin.jvm.internal.f.e(supportFragmentManager, fd.b.t("RXUYcCdyQEZCYS1tNm5FTTtuFmcVcg==", "rU6hH4DZ"));
                            iVar2.F0(supportFragmentManager);
                            return;
                        }
                        return;
                    }
                    RecentSelectActivity recentSelectActivity2 = this;
                    alldocumentreader.office.viewer.filereader.pages.dialog.i iVar4 = recentSelectActivity2.x;
                    iVar2 = iVar4 instanceof alldocumentreader.office.viewer.filereader.pages.dialog.i ? iVar4 : null;
                    if (iVar2 != null) {
                        androidx.fragment.app.i supportFragmentManager2 = recentSelectActivity2.getSupportFragmentManager();
                        kotlin.jvm.internal.f.e(supportFragmentManager2, fd.b.t("AXUecApyLkYiYR9tNm4cTVJuU2cmcg==", "vDMn2VSQ"));
                        iVar2.E0(supportFragmentManager2);
                    }
                }
            }
        };
        iVar.u0();
        Q(str);
    }

    @Override // m0.e
    public final void g() {
    }

    @Override // alldocumentreader.office.viewer.filereader.pages.dialog.m
    public final void i(final alldocumentreader.office.viewer.filereader.pages.dialog.i iVar, List<e0.d> list) {
        kotlin.jvm.internal.f.f(iVar, fd.b.t("V2kLbDhn", "yL3jWHcc"));
        kotlin.jvm.internal.f.f(list, fd.b.t("V2UuZTBlIWlcZQdvN2VdTDNzdA==", "jH3BDgk6"));
        fd.b.f11340n = true;
        ProcessFileUtil.c(this, list, false, new lh.l<List<? extends e0.d>, eh.d>() { // from class: alldocumentreader.office.viewer.filereader.pages.RecentSelectActivity$onFileDeleteConfirm$1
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
                kotlin.jvm.internal.f.f(list2, fd.b.t("J3Q=", "f9NOBvu3"));
                iVar.u0();
                if (this.isDestroyed() || this.isFinishing()) {
                    fd.b.f11340n = false;
                    return;
                }
                String strT = fd.b.t("F2lUZQpkIWxVdC9fN29fZQVzH28HX1JpNGUIdCp5", "bdq8UDm6");
                a.i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, a.j.i("G3QLbSxk", "0lx9qZJL", "AmkhZURsJHN0", "pDzxhV3d", "B28jdAFuOVRJcGU=", "VNAPRLEl", "G3QLbSxk", "LJW00fLs"), strT);
                this.finish();
                n.l.b(true, this);
                fd.b.f11340n = false;
            }
        });
    }

    @Override // alldocumentreader.office.viewer.filereader.pages.dialog.m
    public final void m(alldocumentreader.office.viewer.filereader.pages.dialog.i iVar, List<e0.d> list) {
        kotlin.jvm.internal.f.f(iVar, fd.b.t("KmlWbCRn", "K9N7K41H"));
        kotlin.jvm.internal.f.f(list, fd.b.t("AGUhZRBlC2lcZQBvMGUmTA9zdA==", "wF4bN44M"));
        fd.b.L(this, null, new RecentSelectActivity$onFileRecycleConfirm$1(this, list, iVar, null), 3);
    }

    @Override // alldocumentreader.office.viewer.filereader.pages.list.i.b
    public final void r(e0.d dVar) {
        fd.b.t("MWkjZQVvNWVs", "qQWOHQBF");
        T();
    }
}
