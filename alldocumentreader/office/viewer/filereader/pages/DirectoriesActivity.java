package alldocumentreader.office.viewer.filereader.pages;

import alldocumentreader.office.viewer.filereader.R;
import alldocumentreader.office.viewer.filereader.data.loadfile.LoadFileRepo;
import alldocumentreader.office.viewer.filereader.pages.list.DirectoriesAdapter;
import alldocumentreader.office.viewer.filereader.pages.list.DirectoriesVPAdapter;
import alldocumentreader.office.viewer.filereader.process.ProcessFileUtil;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.tabs.TabLayout;
import java.io.File;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlinx.coroutines.a0;
import kotlinx.coroutines.t0;

/* JADX INFO: loaded from: classes.dex */
public final class DirectoriesActivity extends m0.a implements DirectoriesAdapter.b {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ViewPager2 f510h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public TabLayout f511i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public DirectoriesVPAdapter f512j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ArrayList<e0.d> f513k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public ArrayList<e0.d> f514l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f515m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final a.m f516n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Handler f517o;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final String f509q = fd.b.t("HW8RcFNnZQ==", "MHiN21dG");

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final a f508p = new a();

    public static final class a {
        public static void a(Context context, int i10) {
            kotlin.jvm.internal.f.f(context, fd.b.t("B28jdAF4dA==", "bIQN8LJr"));
            Intent intent = new Intent(context, (Class<?>) DirectoriesActivity.class);
            intent.putExtra(fd.b.t("EG8ScAVnZQ==", "DMbj2Ney"), i10);
            context.startActivity(intent);
        }
    }

    public static final class b implements TabLayout.d {
        public b() {
        }

        @Override // com.google.android.material.tabs.TabLayout.c
        public final void a() {
        }

        @Override // com.google.android.material.tabs.TabLayout.c
        public final void b(TabLayout.g gVar) {
            Integer numValueOf = gVar != null ? Integer.valueOf(gVar.d) : null;
            DirectoriesActivity.this.f515m = (numValueOf != null && numValueOf.intValue() == 0) ? 1 : 2;
        }

        @Override // com.google.android.material.tabs.TabLayout.c
        public final void c() {
        }
    }

    public DirectoriesActivity() {
        new LinkedHashMap();
        this.f513k = new ArrayList<>();
        this.f514l = new ArrayList<>();
        this.f515m = 1;
        this.f516n = new a.m();
        this.f517o = new Handler(Looper.getMainLooper());
    }

    public static final void M(DirectoriesActivity directoriesActivity) {
        if (directoriesActivity.isDestroyed()) {
            return;
        }
        if (directoriesActivity.f515m == 1) {
            DirectoriesVPAdapter directoriesVPAdapter = directoriesActivity.f512j;
            if (directoriesVPAdapter != null) {
                ArrayList<e0.d> arrayList = directoriesActivity.f513k;
                kotlin.jvm.internal.f.f(arrayList, fd.b.t("AGE5YShpPnQ=", "IAKRxsKf"));
                directoriesVPAdapter.f767k = arrayList;
            }
            DirectoriesVPAdapter directoriesVPAdapter2 = directoriesActivity.f512j;
            if (directoriesVPAdapter2 != null) {
                directoriesVPAdapter2.a(0);
            }
        }
        if (directoriesActivity.f515m == 2) {
            DirectoriesVPAdapter directoriesVPAdapter3 = directoriesActivity.f512j;
            if (directoriesVPAdapter3 != null) {
                ArrayList<e0.d> arrayList2 = directoriesActivity.f514l;
                kotlin.jvm.internal.f.f(arrayList2, fd.b.t("AGE5YShpPnQ=", "IAKRxsKf"));
                directoriesVPAdapter3.f767k = arrayList2;
            }
            DirectoriesVPAdapter directoriesVPAdapter4 = directoriesActivity.f512j;
            if (directoriesVPAdapter4 != null) {
                directoriesVPAdapter4.a(1);
            }
        }
    }

    @Override // m0.e
    public final void G() {
    }

    @Override // f8.a
    public final int I() {
        return R.layout.activity_directories;
    }

    @Override // f8.a
    public final void J() {
        r6.c.a aVar = r6.c.f15755h;
        if (aVar.a().i(this)) {
            a.i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, fd.b.t("KWRz", "7PH6J8t6"), a.i.j("BWQSZhFsIV9DaCJ3C2YlbAJlcg==", "GvOmFp6Z", "B28jdAFuOVRJcGU=", "VNAPRLEl", "G3QLbSxk", "LJW00fLs"));
            aVar.a().j(this);
        }
        a.m.z0(false, this);
        a0.a.f53g0 = false;
        this.f515m = getIntent().getIntExtra(f509q, 1);
    }

    @Override // f8.a
    public final void K() {
        ViewPager2 viewPager2;
        this.f510h = (ViewPager2) findViewById(R.id.vp_content);
        this.f511i = (TabLayout) findViewById(R.id.tab_layout);
        findViewById(R.id.iv_close).setOnClickListener(new a.e(this, 3));
        findViewById(R.id.iv_search).setOnClickListener(new a.f(this, 6));
        TabLayout tabLayout = this.f511i;
        if (tabLayout != null) {
            tabLayout.a(new b());
        }
        this.f512j = new DirectoriesVPAdapter(this, this.f517o, this);
        ViewPager2 viewPager3 = this.f510h;
        if (viewPager3 != null) {
            viewPager3.setOffscreenPageLimit(1);
        }
        ViewPager2 viewPager4 = this.f510h;
        if (viewPager4 != null) {
            viewPager4.f4315c.f4347a.add(new ViewPager2.g() { // from class: alldocumentreader.office.viewer.filereader.pages.DirectoriesActivity$initView$4
                @Override // androidx.viewpager2.widget.ViewPager2.g
                public final void c(int i10) {
                    kotlinx.coroutines.scheduling.b bVar = a0.f13539a;
                    t0 t0Var = kotlinx.coroutines.internal.i.f13595a;
                    DirectoriesActivity directoriesActivity = this.f519a;
                    fd.b.L(directoriesActivity, t0Var, new DirectoriesActivity$initView$4$onPageSelected$1(directoriesActivity, null), 2);
                }
            });
        }
        ViewPager2 viewPager5 = this.f510h;
        if (viewPager5 != null) {
            viewPager5.setAdapter(this.f512j);
        }
        ViewPager2 viewPager6 = this.f510h;
        if (viewPager6 != null) {
            viewPager6.c(this.f515m != 2 ? 0 : 1, false);
        }
        TabLayout tabLayout2 = this.f511i;
        if (tabLayout2 != null && (viewPager2 = this.f510h) != null) {
            new com.google.android.material.tabs.d(tabLayout2, viewPager2, new d(this, 0)).a();
        }
        wf.a.c(this);
        wf.a.c(this);
    }

    @Override // alldocumentreader.office.viewer.filereader.pages.list.DirectoriesAdapter.b
    public final void a(e0.d dVar) {
        fd.b.t("AmkhZSlvKWVs", "Pycv3VAk");
        ProcessFileUtil processFileUtil = ProcessFileUtil.f922a;
        if (ProcessFileUtil.h(dVar.f10475f)) {
            a.m.D(12, 0, dVar);
            e0.d dVarE = LoadFileRepo.f404m.a(this).E(dVar.f10476g);
            if (dVarE != null) {
                dVar = dVarE;
            }
            processFileUtil.l(this, dVar);
            return;
        }
        if (new File(dVar.f10476g).isFile()) {
            a.i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, fd.b.t("AmkhZURkJHJVYzlvJmkvcw==", "ZKmMIxRw"), fd.b.t("FmkcZQZ0NXI5ZQtfPW8cc0ZwQl8waCJ3", "IApT0U5I"));
            alldocumentreader.office.viewer.filereader.pages.dialog.c cVar = new alldocumentreader.office.viewer.filereader.pages.dialog.c();
            cVar.f648l0 = null;
            androidx.fragment.app.i supportFragmentManager = getSupportFragmentManager();
            kotlin.jvm.internal.f.e(supportFragmentManager, fd.b.t("AXUecApyLkYiYR9tNm4cTVJuU2cmcg==", "A2jAax0g"));
            cVar.y0(supportFragmentManager);
            return;
        }
        StorageActivity.a aVar = StorageActivity.f612w;
        String str = dVar.f10476g;
        aVar.getClass();
        fd.b.t("B28jdAF4dA==", "kEJlrf8P");
        kotlin.jvm.internal.f.f(str, fd.b.t("AGkVZQFhIWg=", "HAfyQUIH"));
        Intent intent = new Intent(this, (Class<?>) StorageActivity.class);
        intent.putExtra(fd.b.t("F3MxZnA=", "aOTNl96u"), str);
        startActivity(intent);
    }

    @Override // m0.e
    public final void g() {
        kotlinx.coroutines.scheduling.b bVar = a0.f13539a;
        fd.b.L(this, kotlinx.coroutines.internal.i.f13595a, new DirectoriesActivity$loadFileNeedUpdate$1(this, null), 2);
    }

    @Override // m0.a, f8.a, b0.g, androidx.fragment.app.e, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        DirectoriesVPAdapter directoriesVPAdapter = this.f512j;
        if (directoriesVPAdapter != null) {
            directoriesVPAdapter.f768l = false;
        }
        this.f517o.removeCallbacksAndMessages(null);
    }

    @Override // m0.a, f8.a, androidx.fragment.app.e, android.app.Activity
    public final void onResume() {
        super.onResume();
        if (a0.a.f53g0) {
            a0.a.f53g0 = false;
            g();
        }
    }

    @Override // f8.a, b0.g, androidx.fragment.app.e, android.app.Activity
    public final void onStart() {
        super.onStart();
        a.i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, fd.b.t("AmkhZURkJHJVYzlvJmkvcw==", "hGhVpXd6"), fd.b.t("Lmk1ZVB0IHJZZTlfIGhedw==", "B7JG3Oq2"));
    }
}
