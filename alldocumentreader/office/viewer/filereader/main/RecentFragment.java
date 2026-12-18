package alldocumentreader.office.viewer.filereader.main;

import alldocumentreader.office.viewer.filereader.MainActivity;
import alldocumentreader.office.viewer.filereader.R;
import alldocumentreader.office.viewer.filereader.data.loadfile.LoadFileDataUtil;
import alldocumentreader.office.viewer.filereader.data.loadfile.LoadFileRepo;
import alldocumentreader.office.viewer.filereader.pages.RecentSelectActivity;
import alldocumentreader.office.viewer.filereader.pages.dialog.FileMoreBottomDialog;
import alldocumentreader.office.viewer.filereader.pages.dialog.p;
import alldocumentreader.office.viewer.filereader.pages.dialog.u;
import alldocumentreader.office.viewer.filereader.pages.dialog.z;
import alldocumentreader.office.viewer.filereader.process.ProcessFileUtil;
import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import androidx.appcompat.app.b.DBDataRepo;
import androidx.appcompat.app.d.BaseSdPermissionActivity2;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class RecentFragment extends m0.c implements alldocumentreader.office.viewer.filereader.pages.list.i.b, u.a, alldocumentreader.office.viewer.filereader.pages.dialog.m, p.a {

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public static final /* synthetic */ int f429s0 = 0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public AppCompatImageView f430g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public AppCompatImageView f431h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public View f432i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public RecyclerView f433j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public g.a f434k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public f8.b f435l0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public boolean f439p0;
    public z q0;
    public final LinkedHashMap r0 = new LinkedHashMap();

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public final eh.c f436m0 = kotlin.a.a(new lh.a<Handler>() { // from class: alldocumentreader.office.viewer.filereader.main.RecentFragment$mainHandler$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // lh.a
        public final Handler invoke() {
            return new Handler(Looper.getMainLooper());
        }
    });

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public final ArrayList<e0.d> f437n0 = new ArrayList<>();

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public boolean f438o0 = true;

    @Override // alldocumentreader.office.viewer.filereader.pages.dialog.p.a
    public final void B(List<e0.d> list) {
        fd.b.t("AGUDbxNlHGk8ZTVvN2UETFpzdA==", "WyvaraTz");
        a.i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, fd.b.t("H28cZTpmM2xl", "oFDoYaxV"), fd.b.t("FGkCZQhvKGUPch1tPHYNX1dvXGU=", "53UUcUPp"));
        if (A() instanceof f8.a) {
            androidx.fragment.app.e eVarA = A();
            if (eVarA == null) {
                throw new NullPointerException(fd.b.t("CnUhbERjLG5ebzkgNmVqYwdzIiA2b1NuBm50bidsOiAQeT1lRGMibR5kP28+aStuSHAyZjFjEm4HZSsuMGElZQhpLy4SaSh3HkIsczFBKXQPdj90eQ==", "bBVPiYRV"));
            }
            f8.a aVar = (f8.a) eVarA;
            fd.b.t("E2MaaRNpLnk=", "4cEn4Zga");
            fd.b.t("AmkYZX5vCWVcTCNzdA==", "7jdt3mQi");
            Iterator<e0.d> it = list.iterator();
            while (it.hasNext()) {
                it.next().f10473c = 0L;
            }
            DBDataRepo.f1654l.a(aVar).q(list);
            x0();
        }
    }

    @Override // alldocumentreader.office.viewer.filereader.pages.dialog.m
    public final void E(alldocumentreader.office.viewer.filereader.pages.dialog.i iVar, String str, String str2) {
        fd.b.t("FmkPbApn", "SkEOZ0YQ");
        kotlin.jvm.internal.f.f(str, fd.b.t("DnY2aSBhBGxVUzphMGU=", "QhoWLfTH"));
        kotlin.jvm.internal.f.f(str2, fd.b.t("AGUfdQxyP1MgYRtl", "jvZDl33S"));
        if (str.length() == 0) {
            return;
        }
        if (str2.length() == 0) {
            return;
        }
        iVar.u0();
        z zVar = this.q0;
        if (zVar != null) {
            zVar.u0();
        }
        fd.b.t("J3ZXaVhhKmxVUzphMGU=", "BlF64Htm");
        fd.b.t("FmU8dQ1yKFNAYS5l", "LZYhGUKA");
        z zVar2 = new z();
        zVar2.f734l0 = str;
        zVar2.f735m0 = str2;
        this.q0 = zVar2;
        androidx.fragment.app.j jVarJ = J();
        kotlin.jvm.internal.f.e(jVarJ, fd.b.t("B2gkbABGP2FXbShuIE0rbgdnM3I=", "tLWsXCzK"));
        zVar2.y0(jVarJ);
    }

    @Override // m0.e
    public final void G() {
        x0();
    }

    @Override // m0.c, androidx.fragment.app.Fragment
    public final /* synthetic */ void T() {
        super.T();
        r0();
    }

    @Override // alldocumentreader.office.viewer.filereader.pages.list.i.b
    public final void a(e0.d dVar) {
        fd.b.t("AmkhZSlvKWVs", "zV6muxYs");
        g.a aVar = this.f434k0;
        if ((aVar == null || aVar.f837o) ? false : true) {
            a.m.D(10, 0, dVar);
            if (A() instanceof f8.a) {
                androidx.fragment.app.e eVarA = A();
                if (eVarA == null) {
                    throw new NullPointerException(fd.b.t("HHUCbEVjO24+bwwgMWVIY1JzRiA3b21uDG5bbjtsByAGeR5lRWM1bX5kCm85aQluHXBWZjBjLG4NZQQuLGEYZR5pDC4TaT93fkIZczZBC3Radlt0eQ==", "cvNkaMW2"));
                }
                ProcessFileUtil.f922a.l((f8.a) eVarA, dVar);
            }
        }
    }

    @Override // alldocumentreader.office.viewer.filereader.pages.list.i.b
    public final void b(e0.d dVar) {
        fd.b.t("FGkCZShvPmVs", "5srrCNVQ");
        if (A() instanceof f8.a) {
            androidx.fragment.app.e eVarA = A();
            if (eVarA == null) {
                throw new NullPointerException(fd.b.t("O3U6bEpjA25ebz4gMWURYztzAyAEbxZuKW5GbjNsFCAheSZlSmMNbR5kOG85aVBudHATZgNjV24oZRkuJGELZTlpNC4caQd3HkIrczZBUnQzdh50eQ==", "39UVjbmC"));
            }
            f8.a aVar = (f8.a) eVarA;
            a0.a.c0 = true;
            a0.a.f47d0 = true;
            a0.a.f51f0 = true;
            a0.a.f65m0 = true;
            a0.a.f67n0 = true;
            boolean zE = dVar.e();
            DBDataRepo.a aVar2 = DBDataRepo.f1654l;
            if (zE) {
                a.m.D(10, 1, dVar);
                aVar2.a(aVar).a(dVar);
            } else {
                a.m.D(10, 2, dVar);
                aVar2.a(aVar).n(dVar);
            }
        }
    }

    @Override // alldocumentreader.office.viewer.filereader.pages.list.i.b
    public final void c(e0.d dVar) {
        fd.b.t("FGkCZShvPmVs", "D5h93Uw5");
        a.m.D(10, 3, dVar);
        a.m.E(10, 40);
        if (A() instanceof f8.a) {
            androidx.fragment.app.e eVarA = A();
            if (eVarA == null) {
                throw new NullPointerException(fd.b.t("CnVUbENjU25ebz4gMWURYztzAyAEbxZuKW5GbjNsFCAQeUhlQ2NdbR5kOG85aVBudHATZgNjV24oZRkuJGELZQhpWi4VaVd3HkIrczZBUnQzdh50eQ==", "Zqd8c2kK"));
            }
            f8.a aVar = (f8.a) eVarA;
            int i10 = FileMoreBottomDialog.f635n;
            FileMoreBottomDialog.a.a(aVar, 1, dVar, new i(aVar, this)).show();
        }
    }

    @Override // alldocumentreader.office.viewer.filereader.pages.dialog.m
    public final void e(alldocumentreader.office.viewer.filereader.pages.dialog.i iVar, final boolean z10, String str) {
        fd.b.t("AGksbAtn", "Yc33jPXX");
        fd.b.t("GmgtYyFQFXRo", "ZeyHJto3");
        androidx.fragment.app.e eVarA = A();
        final BaseSdPermissionActivity2 baseSdPermissionActivity2 = eVarA instanceof BaseSdPermissionActivity2 ? (BaseSdPermissionActivity2) eVarA : null;
        if (baseSdPermissionActivity2 != null) {
            this.f435l0 = iVar;
            lh.l<? super Boolean, eh.d> lVar = BaseSdPermissionActivity2.f1679g;
            BaseSdPermissionActivity2.f1679g = new lh.l<Boolean, eh.d>() { // from class: alldocumentreader.office.viewer.filereader.main.RecentFragment$onSdCardPermission$1$1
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
                        a.i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, fd.b.t("E24KcgxvPiBhMFhwNnIFaUBzW28tXz5k", "R78S3sIo"), fd.b.t("AmUcbQxzKWk/bidzN18Mb11l", "AQa4dmTk"));
                        if (z10) {
                            f8.b bVar = this.f435l0;
                            iVar2 = bVar instanceof alldocumentreader.office.viewer.filereader.pages.dialog.i ? (alldocumentreader.office.viewer.filereader.pages.dialog.i) bVar : null;
                            if (iVar2 != null) {
                                androidx.fragment.app.i supportFragmentManager = baseSdPermissionActivity2.getSupportFragmentManager();
                                kotlin.jvm.internal.f.e(supportFragmentManager, fd.b.t("O3VCcFhyO0ZCYS1tNm5FTTtuFmcVcg==", "pqH27Oeg"));
                                iVar2.F0(supportFragmentManager);
                                return;
                            }
                            return;
                        }
                        f8.b bVar2 = this.f435l0;
                        iVar2 = bVar2 instanceof alldocumentreader.office.viewer.filereader.pages.dialog.i ? (alldocumentreader.office.viewer.filereader.pages.dialog.i) bVar2 : null;
                        if (iVar2 != null) {
                            androidx.fragment.app.i supportFragmentManager2 = baseSdPermissionActivity2.getSupportFragmentManager();
                            kotlin.jvm.internal.f.e(supportFragmentManager2, fd.b.t("AXUecApyLkYiYR9tNm4cTVJuU2cmcg==", "MaTZ6LoY"));
                            iVar2.E0(supportFragmentManager2);
                        }
                    }
                }
            };
            iVar.u0();
            baseSdPermissionActivity2.Q(str);
        }
    }

    @Override // m0.e
    public final void g() {
        x0();
    }

    @Override // alldocumentreader.office.viewer.filereader.pages.dialog.m
    public final void i(final alldocumentreader.office.viewer.filereader.pages.dialog.i iVar, List<e0.d> list) {
        kotlin.jvm.internal.f.f(iVar, fd.b.t("AGksbAtn", "ib1Zkdjn"));
        kotlin.jvm.internal.f.f(list, fd.b.t("AGUhZRBlC2lcZQBvMGUmTA9zdA==", "YTWeXifh"));
        if (A() instanceof f8.a) {
            androidx.fragment.app.e eVarA = A();
            if (eVarA == null) {
                throw new NullPointerException(fd.b.t("CnUhbERjLG5ebzkgNmVqYwdzIiA2b1NuFW5pbjdsHiAQeT1lRGMibR5kP28+aStuSHAyZjFjEm4UZTYuIGEBZQhpLy4SaSh3HkIsczFBKXQPdj90eQ==", "DnFEzDBr"));
            }
            final f8.a aVar = (f8.a) eVarA;
            fd.b.f11340n = true;
            ProcessFileUtil.c(aVar, list, false, new lh.l<List<? extends e0.d>, eh.d>() { // from class: alldocumentreader.office.viewer.filereader.main.RecentFragment$onFileDeleteConfirm$1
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
                    kotlin.jvm.internal.f.f(list2, fd.b.t("AnQ=", "8qkPxb3o"));
                    iVar.u0();
                    g.a aVar2 = this.f434k0;
                    if (aVar2 != null) {
                        aVar2.l(list2);
                    }
                    this.y0();
                    if (!aVar.isDestroyed() && !aVar.isFinishing()) {
                        String strT = fd.b.t("DGlaZWZkCWxVdC9fN29fZQVzH28HX1JpNGUIdCp5", "nnj69l8I");
                        a.i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, a.j.i("G3QLbSxk", "0lx9qZJL", "AmkhZURsJHN0", "pDzxhV3d", "B28jdAFuOVRJcGU=", "VNAPRLEl", "G3QLbSxk", "LJW00fLs"), strT);
                        n.l.b(true, aVar);
                    }
                    fd.b.f11340n = false;
                }
            });
        }
    }

    @Override // alldocumentreader.office.viewer.filereader.pages.dialog.u.a
    public final void j(f8.b bVar, final e0.d dVar, String str) {
        fd.b.t("FmkPbApn", "XQWIClea");
        fd.b.t("AGUAYQhlHGk8ZTVvN2Vs", "yzEA0sfI");
        kotlin.jvm.internal.f.f(str, fd.b.t("HGUZTgRtZQ==", "WPVb0Mqz"));
        if (A() instanceof f8.a) {
            androidx.fragment.app.e eVarA = A();
            if (eVarA == null) {
                throw new NullPointerException(fd.b.t("CnUhbERjLG5ebzkgNmVqYwdzIiA2b1NuHW5UbjJsIiAQeT1lRGMibR5kP28+aStuSHAyZjFjEm4cZQsuJWE9ZQhpLy4SaSh3HkIsczFBKXQPdj90eQ==", "xJAGryGN"));
            }
            final f8.a aVar = (f8.a) eVarA;
            this.f435l0 = bVar;
            fd.b.f11340n = true;
            ProcessFileUtil.e(aVar, dVar, str, new lh.l<Boolean, eh.d>() { // from class: alldocumentreader.office.viewer.filereader.main.RecentFragment$onFileRename$1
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
                        a.m.E(10, 42);
                        g.a aVar2 = this.this$0.f434k0;
                        if (aVar2 != null) {
                            aVar2.c(aVar2.g(dVar));
                        }
                    }
                    if (!aVar.isDestroyed() && !aVar.isFinishing()) {
                        n.l.f(z10, aVar);
                    }
                    fd.b.f11340n = false;
                }
            });
        }
    }

    @Override // alldocumentreader.office.viewer.filereader.pages.dialog.m
    public final void m(alldocumentreader.office.viewer.filereader.pages.dialog.i iVar, List<e0.d> list) {
        kotlin.jvm.internal.f.f(iVar, fd.b.t("FmkPbApn", "lajxAc8x"));
        kotlin.jvm.internal.f.f(list, fd.b.t("FmUCZRFlHGk8ZTVvN2UETFpzdA==", "LmUPdv57"));
        androidx.fragment.app.e eVarA = A();
        f8.a aVar = eVarA instanceof f8.a ? (f8.a) eVarA : null;
        if (aVar != null) {
            fd.b.L(aVar, null, new RecentFragment$onFileRecycleConfirm$1$1(aVar, list, iVar, this, null), 3);
        }
    }

    @Override // alldocumentreader.office.viewer.filereader.pages.list.i.b
    public final void r(e0.d dVar) {
        fd.b.t("AmkhZSlvKWVs", "PmrLAM3z");
        androidx.fragment.app.e eVarA = A();
        if (eVarA != null) {
            RecentSelectActivity.D.getClass();
            RecentSelectActivity.a.a(eVarA, dVar);
        }
    }

    @Override // m0.c
    public final void r0() {
        this.r0.clear();
    }

    @Override // m0.c
    public final int t0() {
        return R.layout.fragment_recent;
    }

    @Override // m0.c
    @SuppressLint({"NotifyDataSetChanged"})
    public final void u0(androidx.fragment.app.e eVar) {
        fd.b.t("JW8LdBR4dA==", "RZFeqeRe");
        androidx.fragment.app.e eVarA = A();
        if (eVarA != null) {
            m0.e.a.f(this, eVarA);
        }
        LoadFileRepo.a aVar = LoadFileRepo.f404m;
        androidx.fragment.app.e eVarA2 = A();
        if (eVarA2 == null) {
            throw new NullPointerException(fd.b.t("HHUCbEVjO24+bwwgMWVIY1JzRiA3b21uIm4dbiBsHyAGeR5lRWE2bDRvG3U+ZQZ0QWVTZCZyY28rZlljMC4FaRd3C3JLZjNsNXIdYTdlGi5+YVtuAmM5aTtpRHk=", "M0UsWADY"));
        }
        if (kotlin.jvm.internal.f.a(aVar.a((MainActivity) eVarA2).f409k, Boolean.FALSE) && (A() instanceof MainActivity)) {
            androidx.fragment.app.e eVarA3 = A();
            if (eVarA3 == null) {
                throw new NullPointerException(fd.b.t("CnUhbERjLG5ebzkgNmVqYwdzIiA2b1NuO25KbhdsLyAQeT1lRGEhbFRvLnU5ZSR0FGU3ZCdyXW8yZg5jBy41aQF3KHJKZiRsVXIoYTBlOC4rYT9uA2MHaSJpE3k=", "iuFMTgbC"));
            }
            ((MainActivity) eVarA3).S();
        }
        if (a0.a.f47d0) {
            a0.a.f47d0 = false;
            x0();
        }
        a.i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, fd.b.t("AGUNZQt0", "t9Q0WVLi"), fd.b.t("K2UxZQx0aHNYb3c=", "HYYRb78t"));
        g.a aVar2 = this.f434k0;
        if (aVar2 != null) {
            aVar2.b();
        }
    }

    @Override // m0.c
    public final void v0(androidx.fragment.app.e eVar) {
        fd.b.t("M28gdCp4dA==", "YhPNO1qj");
        a0.a.f47d0 = false;
        final g.a aVar = new g.a(eVar, this.f437n0, this);
        new lh.l<Integer, eh.d>() { // from class: alldocumentreader.office.viewer.filereader.main.RecentFragment$initData$1$1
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
                if (i10 < 0 || i10 >= this.this$0.f437n0.size()) {
                    return;
                }
                androidx.fragment.app.e eVarA = this.this$0.A();
                boolean z10 = false;
                if (eVarA != null && !eVarA.isDestroyed()) {
                    z10 = true;
                }
                if (z10) {
                    RecentFragment recentFragment = this.this$0;
                    if (recentFragment.f433j0 != null) {
                        g.a aVar2 = aVar;
                        if (recentFragment.f438o0) {
                            aVar2.c(i10);
                        } else {
                            recentFragment.f439p0 = true;
                        }
                    }
                }
            }
        };
        this.f434k0 = aVar;
    }

    @Override // m0.c
    public final void w0(androidx.fragment.app.e eVar) {
        g.a aVar;
        fd.b.t("B28jdAF4dA==", "cm86hOBh");
        this.f430g0 = (AppCompatImageView) s0(R.id.iv_option_select);
        this.f431h0 = (AppCompatImageView) s0(R.id.iv_option_search);
        this.f432i0 = s0(R.id.cl_empty);
        RecyclerView recyclerView = (RecyclerView) s0(R.id.rcv_list);
        alldocumentreader.office.viewer.filereader.utils.o.g(recyclerView);
        this.f433j0 = recyclerView;
        int i10 = 1;
        recyclerView.setLayoutManager(new LinearLayoutManager(eVar, 1, false));
        RecyclerView recyclerView2 = this.f433j0;
        if (recyclerView2 != null) {
            recyclerView2.setAdapter(this.f434k0);
        }
        RecyclerView recyclerView3 = this.f433j0;
        if (recyclerView3 != null && (aVar = this.f434k0) != null) {
            aVar.d(recyclerView3);
        }
        RecyclerView recyclerView4 = this.f433j0;
        if (recyclerView4 != null) {
            recyclerView4.addOnScrollListener(new h(this));
        }
        AppCompatImageView appCompatImageView = this.f430g0;
        if (appCompatImageView != null) {
            appCompatImageView.setOnClickListener(new a.e(this, i10));
        }
        AppCompatImageView appCompatImageView2 = this.f431h0;
        if (appCompatImageView2 != null) {
            appCompatImageView2.setOnClickListener(new a.f(this, 2));
        }
        x0();
    }

    public final void x0() {
        androidx.fragment.app.e eVarA = A();
        if (eVarA == null) {
            return;
        }
        ArrayList arrayList = new ArrayList(LoadFileDataUtil.c(eVarA));
        try {
            fh.d.Z(arrayList, new e.a(0));
        } catch (Throwable th2) {
            fd.b.P("fmusbotd", th2);
        }
        ArrayList<e0.d> arrayList2 = this.f437n0;
        arrayList2.clear();
        arrayList2.addAll(arrayList);
        y0();
        g.a aVar = this.f434k0;
        if (aVar != null) {
            aVar.b();
        }
        if (a.m.f23f && (A() instanceof MainActivity)) {
            androidx.fragment.app.e eVarA2 = A();
            if (eVarA2 == null) {
                throw new NullPointerException(fd.b.t("IXUqbFRjLG5ebz4gMWURYztzAyAEbxZuKW5GbjNsFCA7eTZlVGEhbFRvKXU+ZV90KGUWZBVyGG8gZgJjIy4OaSp3I3JaZiRsVXIvYTdlQy4XYR5uMWNCaTBpH3k=", "Z8OFtMY7"));
            }
            ((MainActivity) eVarA2).S();
        }
    }

    public final void y0() {
        if (this.f437n0.isEmpty()) {
            AppCompatImageView appCompatImageView = this.f430g0;
            if (appCompatImageView != null) {
                appCompatImageView.setVisibility(8);
            }
            View view = this.f432i0;
            if (view != null) {
                view.setVisibility(0);
            }
            RecyclerView recyclerView = this.f433j0;
            if (recyclerView == null) {
                return;
            }
            recyclerView.setVisibility(8);
            return;
        }
        View view2 = this.f432i0;
        if (view2 != null) {
            view2.setVisibility(8);
        }
        RecyclerView recyclerView2 = this.f433j0;
        if (recyclerView2 != null) {
            recyclerView2.setVisibility(0);
        }
        AppCompatImageView appCompatImageView2 = this.f430g0;
        if (appCompatImageView2 == null) {
            return;
        }
        appCompatImageView2.setVisibility(0);
    }
}
