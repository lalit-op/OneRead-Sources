package alldocumentreader.office.viewer.filereader.pages;

import alldocumentreader.office.viewer.filereader.R;
import alldocumentreader.office.viewer.filereader.pages.dialog.FileRecycleOperateBottomDialog;
import alldocumentreader.office.viewer.filereader.view.CountDownProgressView;
import android.app.Activity;
import android.content.Intent;
import android.graphics.Color;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlinx.coroutines.a0;

/* JADX INFO: loaded from: classes.dex */
public final class RecycleBinActivity extends f8.a {

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final /* synthetic */ int f588z = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public AppCompatTextView f589c;
    public AppCompatImageView d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public RecyclerView f590e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public View f591f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public View f592g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public View f593h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public View f594i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public View f595j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public SwipeRefreshLayout f596k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public View f597l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public View f598m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public AppCompatTextView f599n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public CountDownProgressView f600o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public AppCompatImageView f601p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public AppCompatTextView f602q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public View f603r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public View f604s;
    public AppCompatTextView t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final ArrayList<e0.d> f605u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public alldocumentreader.office.viewer.filereader.pages.list.p f606v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f607w;
    public boolean x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f608y;

    public static final class a {
        public static void a(Activity activity, int i10) {
            String str;
            String str2;
            kotlin.jvm.internal.f.f(activity, fd.b.t("Nm8XdAx4dA==", "D9UyiAl7"));
            String strT = fd.b.t("EGkAXxZoNXdf", "5tGYBASD");
            if (i10 == 1) {
                str = "Gm8DZQ==";
                str2 = "cMRd0GYo";
            } else {
                str = "BW8jc3Q=";
                str2 = "mtqBGpWk";
            }
            String strConcat = strT.concat(fd.b.t(str, str2));
            a.i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, a.a.e("DXQobS1k", "iF6WQeUe", strConcat, "AGUNeQZsPyAyaW4=", "b5xU59li", "B28jdAFuOVRJcGU=", "VNAPRLEl", "G3QLbSxk", "LJW00fLs"), strConcat);
            activity.startActivity(new Intent(activity, (Class<?>) RecycleBinActivity.class));
        }
    }

    public RecycleBinActivity() {
        new LinkedHashMap();
        this.f605u = new ArrayList<>();
    }

    public static final void M(RecycleBinActivity recycleBinActivity) {
        View view = recycleBinActivity.f597l;
        if (view != null) {
            view.setVisibility(8);
        }
        View view2 = recycleBinActivity.f597l;
        if (view2 != null) {
            view2.setClickable(false);
        }
        View view3 = recycleBinActivity.f598m;
        if (view3 == null) {
            return;
        }
        view3.setVisibility(8);
    }

    @Override // f8.a
    public final int I() {
        return R.layout.activity_recycle_bin;
    }

    @Override // f8.a
    public final void J() {
        char c4;
        int i10 = 0;
        a.m.z0(false, this);
        sf.a.c(this);
        try {
            String strSubstring = tf.a.b(this).substring(45, 76);
            kotlin.jvm.internal.f.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
            Charset charset = kotlin.text.a.f13524a;
            byte[] bytes = strSubstring.getBytes(charset);
            kotlin.jvm.internal.f.e(bytes, "this as java.lang.String).getBytes(charset)");
            byte[] bytes2 = "755ea6a5bece6e86af04b1f18300d06".getBytes(charset);
            kotlin.jvm.internal.f.e(bytes2, "this as java.lang.String).getBytes(charset)");
            if (System.currentTimeMillis() % ((long) 2) != 0) {
                if (Arrays.equals(bytes2, bytes)) {
                    return;
                }
                tf.a.a();
                throw null;
            }
            int iNextInt = tf.a.f16335a.nextInt(0, bytes.length / 2);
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
            if ((c4 ^ 0) == 0) {
                return;
            }
            tf.a.a();
            throw null;
        } catch (Exception e4) {
            e4.printStackTrace();
            tf.a.a();
            throw null;
        }
    }

    @Override // f8.a
    public final void K() {
        View viewFindViewById = findViewById(R.id.iv_close);
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(new alldocumentreader.office.viewer.filereader.main.l(this, 3));
        }
        this.f589c = (AppCompatTextView) findViewById(R.id.tv_name);
        this.d = (AppCompatImageView) findViewById(R.id.iv_option_select);
        this.f590e = (RecyclerView) findViewById(R.id.recycle_list);
        this.f591f = findViewById(R.id.bottom_layout);
        this.f592g = findViewById(R.id.ll_recover);
        this.f593h = findViewById(R.id.ll_delete);
        this.f594i = findViewById(R.id.bottom_placeholder);
        this.f595j = findViewById(R.id.cl_empty);
        this.f596k = (SwipeRefreshLayout) findViewById(R.id.refresh_view);
        this.f597l = findViewById(R.id.recoverStateContainer);
        this.f598m = findViewById(R.id.recover_success_layout);
        this.f599n = (AppCompatTextView) findViewById(R.id.tv_recover_content);
        this.f600o = (CountDownProgressView) findViewById(R.id.count_down_progress_view);
        this.f601p = (AppCompatImageView) findViewById(R.id.iv_recover_close);
        this.f602q = (AppCompatTextView) findViewById(R.id.tv_show);
        this.f603r = findViewById(R.id.recover_state_layout);
        this.f604s = findViewById(R.id.progress_view);
        this.t = (AppCompatTextView) findViewById(R.id.tv_recover_state);
        alldocumentreader.office.viewer.filereader.pages.list.p pVar = new alldocumentreader.office.viewer.filereader.pages.list.p(this);
        RecyclerView recyclerView = this.f590e;
        if (recyclerView != null) {
            recyclerView.setAdapter(pVar);
        }
        pVar.f885r = new lh.l<e0.d, eh.d>() { // from class: alldocumentreader.office.viewer.filereader.pages.RecycleBinActivity$initView$2$1
            {
                super(1);
            }

            @Override // lh.l
            public /* bridge */ /* synthetic */ eh.d invoke(e0.d dVar) {
                invoke2(dVar);
                return eh.d.f10775a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(e0.d dVar) {
                kotlin.jvm.internal.f.f(dVar, fd.b.t("M3Q=", "JvZqmbuV"));
                RecycleBinActivity recycleBinActivity = this.this$0;
                int i10 = RecycleBinActivity.f588z;
                recycleBinActivity.Q();
                this.this$0.O();
            }
        };
        pVar.f886s = new lh.l<e0.d, eh.d>() { // from class: alldocumentreader.office.viewer.filereader.pages.RecycleBinActivity$initView$2$2
            {
                super(1);
            }

            @Override // lh.l
            public /* bridge */ /* synthetic */ eh.d invoke(e0.d dVar) {
                invoke2(dVar);
                return eh.d.f10775a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(e0.d dVar) {
                kotlin.jvm.internal.f.f(dVar, fd.b.t("BXQ=", "A7lW6nJu"));
                SwipeRefreshLayout swipeRefreshLayout = this.this$0.f596k;
                if (swipeRefreshLayout != null) {
                    swipeRefreshLayout.setEnabled(false);
                }
                this.this$0.Q();
                this.this$0.O();
                String strT = fd.b.t("EGkAXwZoNW8jZSdzO293", "pu0qH0Ej");
                fd.b.t("DXQobS1k", "iF6WQeUe");
                a.i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, a.i.j("AGUNeQZsPyAyaW4=", "b5xU59li", "B28jdAFuOVRJcGU=", "VNAPRLEl", "G3QLbSxk", "LJW00fLs"), strT);
            }
        };
        pVar.f884q = new lh.l<e0.d, eh.d>() { // from class: alldocumentreader.office.viewer.filereader.pages.RecycleBinActivity$initView$2$3

            public static final class a implements alldocumentreader.office.viewer.filereader.pages.dialog.n {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ RecycleBinActivity f609a;

                /* JADX INFO: renamed from: alldocumentreader.office.viewer.filereader.pages.RecycleBinActivity$initView$2$3$a$a, reason: collision with other inner class name */
                public static final class C0008a implements alldocumentreader.office.viewer.filereader.pages.dialog.l {

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    public final /* synthetic */ RecycleBinActivity f610a;

                    public C0008a(RecycleBinActivity recycleBinActivity) {
                        this.f610a = recycleBinActivity;
                    }

                    @Override // alldocumentreader.office.viewer.filereader.pages.dialog.l
                    public final void a() {
                    }

                    @Override // alldocumentreader.office.viewer.filereader.pages.dialog.l
                    public final void b(boolean z10) {
                        RecycleBinActivity recycleBinActivity = this.f610a;
                        if (!recycleBinActivity.isDestroyed() && !recycleBinActivity.isFinishing()) {
                            if (z10) {
                                n.l.b(true, recycleBinActivity);
                                recycleBinActivity.P();
                            } else {
                                n.l.b(false, recycleBinActivity);
                            }
                        }
                        String strT = fd.b.t("EGkAXwFlNmUkZSdkPG5l", "QJHu5SlZ");
                        a.i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, a.j.i("DXQobS1k", "iF6WQeUe", "AGUNeQZsPyAyaW4=", "b5xU59li", "B28jdAFuOVRJcGU=", "VNAPRLEl", "G3QLbSxk", "LJW00fLs"), strT);
                    }
                }

                public a(RecycleBinActivity recycleBinActivity) {
                    this.f609a = recycleBinActivity;
                }

                @Override // alldocumentreader.office.viewer.filereader.pages.dialog.n
                public final void a(e0.d dVar) {
                    kotlin.jvm.internal.f.f(dVar, fd.b.t("PmlfZRlvHGVs", "j9X3Txnd"));
                    List listM = fd.b.M(dVar);
                    int i10 = RecycleBinActivity.f588z;
                    RecycleBinActivity recycleBinActivity = this.f609a;
                    recycleBinActivity.getClass();
                    kotlinx.coroutines.scheduling.b bVar = a0.f13539a;
                    fd.b.L(recycleBinActivity, kotlinx.coroutines.internal.i.f13595a, new RecycleBinActivity$recoverFiles$1(listM, recycleBinActivity, null), 2);
                    String strT = fd.b.t("BmkjXxZlLm9GZT9fN2wjYw1fP3QnbQ==", "ymO2VX6V");
                    fd.b.t("DXQobS1k", "iF6WQeUe");
                    a.i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, a.i.j("AGUNeQZsPyAyaW4=", "b5xU59li", "B28jdAFuOVRJcGU=", "VNAPRLEl", "G3QLbSxk", "LJW00fLs"), strT);
                }

                @Override // alldocumentreader.office.viewer.filereader.pages.dialog.n
                public final void b(e0.d dVar) {
                    kotlin.jvm.internal.f.f(dVar, fd.b.t("FGkCZShvPmVs", "eGmaU3iF"));
                    rb.a.S(fd.b.t("BmkjXwBlIWVEZRJjOGkpazlpImVt", "UXsLC6Bx"));
                    int i10 = alldocumentreader.office.viewer.filereader.pages.dialog.k.r0;
                    List listM = fd.b.M(dVar);
                    RecycleBinActivity recycleBinActivity = this.f609a;
                    alldocumentreader.office.viewer.filereader.pages.dialog.k kVarA = alldocumentreader.office.viewer.filereader.pages.dialog.k.a.a(listM, recycleBinActivity, new C0008a(recycleBinActivity));
                    androidx.fragment.app.i supportFragmentManager = recycleBinActivity.getSupportFragmentManager();
                    kotlin.jvm.internal.f.e(supportFragmentManager, fd.b.t("F3U9cAtyOUZCYSptMW4+TQduN2cncg==", "YIYPWgcR"));
                    kVarA.y0(supportFragmentManager);
                    rb.a.S(fd.b.t("EGkAXwFlNmUkZSdzO28fX1p0V20=", "IOz0ExCt"));
                }
            }

            {
                super(1);
            }

            @Override // lh.l
            public /* bridge */ /* synthetic */ eh.d invoke(e0.d dVar) {
                invoke2(dVar);
                return eh.d.f10775a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(e0.d dVar) {
                kotlin.jvm.internal.f.f(dVar, fd.b.t("DHQ=", "3Ge6qXon"));
                int i10 = FileRecycleOperateBottomDialog.f639m;
                RecycleBinActivity recycleBinActivity = this.this$0;
                a aVar = new a(recycleBinActivity);
                kotlin.jvm.internal.f.f(recycleBinActivity, fd.b.t("BWM5aRJpOXk=", "fyAdlAzK"));
                fd.b.t("AmkhZSlvKWVs", "yiFn4NWO");
                fd.b.t("HmkddABuP3I=", "q4MkiSIz");
                FileRecycleOperateBottomDialog fileRecycleOperateBottomDialog = new FileRecycleOperateBottomDialog(recycleBinActivity, dVar, aVar);
                fileRecycleOperateBottomDialog.k();
                fileRecycleOperateBottomDialog.show();
                String strT = fd.b.t("KmkYX1VpOGVZdC9tDHNZb3c=", "wlHv3THy");
                fd.b.t("DXQobS1k", "iF6WQeUe");
                a.i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, a.i.j("AGUNeQZsPyAyaW4=", "b5xU59li", "B28jdAFuOVRJcGU=", "VNAPRLEl", "G3QLbSxk", "LJW00fLs"), strT);
            }
        };
        this.f606v = pVar;
        AppCompatImageView appCompatImageView = this.d;
        if (appCompatImageView != null) {
            appCompatImageView.setOnClickListener(new alldocumentreader.office.viewer.filereader.main.f(this, 7));
        }
        SwipeRefreshLayout swipeRefreshLayout = this.f596k;
        if (swipeRefreshLayout != null) {
            swipeRefreshLayout.setColorSchemeColors(Color.parseColor(fd.b.t("QEYGNEkzMQ==", "Eqc2qr8Q")));
        }
        SwipeRefreshLayout swipeRefreshLayout2 = this.f596k;
        if (swipeRefreshLayout2 != null) {
            swipeRefreshLayout2.setOnRefreshListener(new SwipeRefreshLayout.f() { // from class: alldocumentreader.office.viewer.filereader.pages.r
                @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.f
                public final void x() {
                    int i10 = RecycleBinActivity.f588z;
                    String strT = fd.b.t("BmgHc0Ew", "0hF0cTk2");
                    RecycleBinActivity recycleBinActivity = this.f912a;
                    kotlin.jvm.internal.f.f(recycleBinActivity, strT);
                    recycleBinActivity.P();
                }
            });
        }
        View view = this.f592g;
        if (view != null) {
            a.m.r(view, 600L, new lh.l<View, eh.d>() { // from class: alldocumentreader.office.viewer.filereader.pages.RecycleBinActivity$initView$5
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
                    kotlin.jvm.internal.f.f(view2, fd.b.t("AnQ=", "pikXPqLo"));
                    alldocumentreader.office.viewer.filereader.pages.list.p pVar2 = this.this$0.f606v;
                    if (pVar2 != null) {
                        ArrayList<e0.d> arrayListE = pVar2.e();
                        RecycleBinActivity recycleBinActivity = this.this$0;
                        if (arrayListE.isEmpty()) {
                            return;
                        }
                        recycleBinActivity.R(false);
                        kotlinx.coroutines.scheduling.b bVar = a0.f13539a;
                        fd.b.L(recycleBinActivity, kotlinx.coroutines.internal.i.f13595a, new RecycleBinActivity$recoverFiles$1(arrayListE, recycleBinActivity, null), 2);
                    }
                    String strT = fd.b.t("DWk6XzxlIG9GZThfMGxYYzFfFGgfb0Vl", "q8oTNCbm");
                    a.i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, a.j.i("DXQobS1k", "iF6WQeUe", "AGUNeQZsPyAyaW4=", "b5xU59li", "B28jdAFuOVRJcGU=", "VNAPRLEl", "G3QLbSxk", "LJW00fLs"), strT);
                }
            });
        }
        View view2 = this.f593h;
        if (view2 != null) {
            a.m.r(view2, 600L, new lh.l<View, eh.d>() { // from class: alldocumentreader.office.viewer.filereader.pages.RecycleBinActivity$initView$6

                public static final class a implements alldocumentreader.office.viewer.filereader.pages.dialog.l {

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    public final /* synthetic */ RecycleBinActivity f611a;

                    public a(RecycleBinActivity recycleBinActivity) {
                        this.f611a = recycleBinActivity;
                    }

                    @Override // alldocumentreader.office.viewer.filereader.pages.dialog.l
                    public final void a() {
                    }

                    @Override // alldocumentreader.office.viewer.filereader.pages.dialog.l
                    public final void b(boolean z10) {
                        RecycleBinActivity recycleBinActivity = this.f611a;
                        if (!recycleBinActivity.isDestroyed() && !recycleBinActivity.isFinishing()) {
                            if (z10) {
                                n.l.b(true, recycleBinActivity);
                                recycleBinActivity.P();
                            } else {
                                n.l.b(false, recycleBinActivity);
                            }
                        }
                        String strT = fd.b.t("F2kfXxdlB2VEZRVkPG5l", "GhuqskrC");
                        a.i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, a.j.i("DXQobS1k", "iF6WQeUe", "AGUNeQZsPyAyaW4=", "b5xU59li", "B28jdAFuOVRJcGU=", "VNAPRLEl", "G3QLbSxk", "LJW00fLs"), strT);
                    }
                }

                {
                    super(1);
                }

                @Override // lh.l
                public /* bridge */ /* synthetic */ eh.d invoke(View view3) {
                    invoke2(view3);
                    return eh.d.f10775a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(View view3) {
                    kotlin.jvm.internal.f.f(view3, fd.b.t("DXQ=", "uQkoAMrs"));
                    rb.a.S(fd.b.t("IGk0X1NlImVEZRVjP2lSawVjH28fc2U=", "nNBZ7NP6"));
                    alldocumentreader.office.viewer.filereader.pages.list.p pVar2 = this.this$0.f606v;
                    if (pVar2 != null) {
                        ArrayList<e0.d> arrayListE = pVar2.e();
                        RecycleBinActivity recycleBinActivity = this.this$0;
                        if (arrayListE.isEmpty()) {
                            return;
                        }
                        int i10 = alldocumentreader.office.viewer.filereader.pages.dialog.k.r0;
                        alldocumentreader.office.viewer.filereader.pages.dialog.k kVarA = alldocumentreader.office.viewer.filereader.pages.dialog.k.a.a(arrayListE, recycleBinActivity, new a(recycleBinActivity));
                        androidx.fragment.app.i supportFragmentManager = recycleBinActivity.getSupportFragmentManager();
                        kotlin.jvm.internal.f.e(supportFragmentManager, fd.b.t("AXUecApyLkYiYR9tNm4cTVJuU2cmcg==", "U5NlU8qZ"));
                        kVarA.y0(supportFragmentManager);
                        rb.a.S(fd.b.t("EGkAXwFlNmUkZSdzO28fX1BoXW8wZQ==", "0Ezn7rmL"));
                    }
                }
            });
        }
        P();
    }

    public final void N(boolean z10) {
        if (z10) {
            SwipeRefreshLayout swipeRefreshLayout = this.f596k;
            if (swipeRefreshLayout != null) {
                swipeRefreshLayout.setEnabled(false);
            }
            AppCompatTextView appCompatTextView = this.f589c;
            if (appCompatTextView != null) {
                appCompatTextView.setText(getString(R.string.x_selected, fd.b.t("MA==", "v8k8gOWv")));
            }
            AppCompatImageView appCompatImageView = this.d;
            if (appCompatImageView != null) {
                appCompatImageView.setImageResource(R.drawable.ic_select_all);
            }
            alldocumentreader.office.viewer.filereader.pages.list.p pVar = this.f606v;
            if (pVar != null) {
                pVar.f(true, null);
                return;
            }
            return;
        }
        SwipeRefreshLayout swipeRefreshLayout2 = this.f596k;
        if (swipeRefreshLayout2 != null) {
            swipeRefreshLayout2.setEnabled(true);
        }
        AppCompatTextView appCompatTextView2 = this.f589c;
        if (appCompatTextView2 != null) {
            appCompatTextView2.setText(getString(R.string.recycle_bin));
        }
        AppCompatImageView appCompatImageView2 = this.d;
        if (appCompatImageView2 != null) {
            appCompatImageView2.setImageResource(R.drawable.ic_select);
        }
        alldocumentreader.office.viewer.filereader.pages.list.p pVar2 = this.f606v;
        if (pVar2 != null) {
            pVar2.f(false, null);
        }
    }

    public final void O() {
        boolean z10;
        alldocumentreader.office.viewer.filereader.pages.list.p pVar = this.f606v;
        boolean z11 = false;
        if (pVar != null) {
            Iterator<e0.d> it = pVar.f879l.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z10 = false;
                    break;
                } else if (it.next().d) {
                    z10 = true;
                    break;
                }
            }
            if (z10) {
                z11 = true;
            }
        }
        R(z11);
    }

    public final void P() {
        kotlinx.coroutines.scheduling.b bVar = a0.f13539a;
        fd.b.L(this, kotlinx.coroutines.internal.i.f13595a, new RecycleBinActivity$loadData$1(this, null), 2);
    }

    public final void Q() {
        int i10;
        AppCompatImageView appCompatImageView;
        int i11;
        alldocumentreader.office.viewer.filereader.pages.list.p pVar = this.f606v;
        if (pVar != null) {
            Iterator<e0.d> it = pVar.f879l.iterator();
            i10 = 0;
            while (it.hasNext()) {
                if (it.next().d) {
                    i10++;
                }
            }
        } else {
            i10 = 0;
        }
        AppCompatTextView appCompatTextView = this.f589c;
        if (appCompatTextView != null) {
            appCompatTextView.setText(getString(R.string.x_selected, String.valueOf(i10)));
        }
        if (i10 == this.f605u.size()) {
            appCompatImageView = this.d;
            if (appCompatImageView == null) {
                return;
            } else {
                i11 = R.drawable.ic_unselect_all;
            }
        } else {
            appCompatImageView = this.d;
            if (appCompatImageView == null) {
                return;
            } else {
                i11 = R.drawable.ic_select_all;
            }
        }
        appCompatImageView.setImageResource(i11);
    }

    public final void R(boolean z10) {
        if (z10) {
            View view = this.f591f;
            if (view != null && view.getVisibility() == 8) {
                View view2 = this.f594i;
                if (view2 != null) {
                    view2.setVisibility(0);
                }
                S(true);
                return;
            }
            return;
        }
        View view3 = this.f591f;
        if (view3 != null && view3.getVisibility() == 0) {
            View view4 = this.f594i;
            if (view4 != null) {
                view4.setVisibility(8);
            }
            S(false);
        }
    }

    public final void S(boolean z10) {
        View view;
        View view2;
        if (!z10) {
            if (this.f608y || (view = this.f591f) == null) {
                return;
            }
            fd.b.J(view, new lh.a<eh.d>() { // from class: alldocumentreader.office.viewer.filereader.pages.RecycleBinActivity$showHideBottomWithAnim$2$1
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
                    this.this$0.f608y = true;
                }
            }, new lh.a<eh.d>() { // from class: alldocumentreader.office.viewer.filereader.pages.RecycleBinActivity$showHideBottomWithAnim$2$2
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
                    this.this$0.f608y = false;
                }
            });
            return;
        }
        if (this.x || (view2 = this.f591f) == null) {
            return;
        }
        lh.a<eh.d> aVar = new lh.a<eh.d>() { // from class: alldocumentreader.office.viewer.filereader.pages.RecycleBinActivity$showHideBottomWithAnim$1$1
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
                this.this$0.x = true;
            }
        };
        lh.a<eh.d> aVar2 = new lh.a<eh.d>() { // from class: alldocumentreader.office.viewer.filereader.pages.RecycleBinActivity$showHideBottomWithAnim$1$2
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
                this.this$0.x = false;
            }
        };
        fd.b.t("DGkidw==", "OqzGxsB1");
        view2.setVisibility(4);
        view2.post(new r.a(0, view2, aVar2, aVar));
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0010  */
    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        boolean z10;
        if (this.f607w) {
            return;
        }
        alldocumentreader.office.viewer.filereader.pages.list.p pVar = this.f606v;
        if (pVar != null) {
            z10 = pVar.f880m;
        }
        if (!z10) {
            super.onBackPressed();
        } else {
            N(false);
            R(false);
        }
    }
}
