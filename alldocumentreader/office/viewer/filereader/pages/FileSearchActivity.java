package alldocumentreader.office.viewer.filereader.pages;

import alldocumentreader.office.viewer.filereader.R;
import alldocumentreader.office.viewer.filereader.data.enumerate.SortContentType;
import alldocumentreader.office.viewer.filereader.data.enumerate.SortOrderType;
import alldocumentreader.office.viewer.filereader.data.loadfile.LoadFileDataUtil;
import alldocumentreader.office.viewer.filereader.pages.dialog.FileMoreBottomDialog;
import alldocumentreader.office.viewer.filereader.pages.dialog.u;
import alldocumentreader.office.viewer.filereader.pages.dialog.w;
import alldocumentreader.office.viewer.filereader.pages.dialog.z;
import alldocumentreader.office.viewer.filereader.pages.list.FileSearchVPAdapter;
import alldocumentreader.office.viewer.filereader.process.ProcessFileUtil;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.b.DBDataRepo;
import androidx.appcompat.app.d.BaseSdPermissionActivity2;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.tabs.TabLayout;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class FileSearchActivity extends m0.b implements alldocumentreader.office.viewer.filereader.pages.list.m.b, u.a, alldocumentreader.office.viewer.filereader.pages.dialog.m, FileSearchVPAdapter.b {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public EditText f564m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public View f565n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public ViewPager2 f566o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public TabLayout f567p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public FileSearchVPAdapter f568q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public f8.b f569r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final eh.c f570s;
    public int t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f571u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public z f572v;
    public static final String x = fd.b.t("XGkaZnQ=", "PK9EQV9w");

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final a f563w = new a();

    public static final class a {
        public static void a(Context context, int i10) {
            fd.b.t("B28jdAF4dA==", "tdDuFOIh");
            Intent intent = new Intent(context, (Class<?>) FileSearchActivity.class);
            intent.putExtra(fd.b.t("IWkOZnQ=", "N4DQ7mMI"), i10);
            context.startActivity(intent);
        }

        public static /* synthetic */ void b(a aVar, Context context) {
            aVar.getClass();
            a(context, 0);
        }
    }

    public static final class b implements TextWatcher {
        public b() {
        }

        @Override // android.text.TextWatcher
        public final void afterTextChanged(Editable editable) {
            View view;
            int i10 = 0;
            boolean z10 = editable == null || editable.length() == 0;
            FileSearchActivity fileSearchActivity = FileSearchActivity.this;
            if (z10) {
                view = fileSearchActivity.f565n;
                if (view != null) {
                    i10 = 4;
                    view.setVisibility(i10);
                }
            } else {
                view = fileSearchActivity.f565n;
                if (view != null) {
                    view.setVisibility(i10);
                }
            }
            a aVar = FileSearchActivity.f563w;
            fileSearchActivity.S();
        }

        @Override // android.text.TextWatcher
        public final void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        @Override // android.text.TextWatcher
        public final void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    public static final class c implements TabLayout.d {
        public c() {
        }

        @Override // com.google.android.material.tabs.TabLayout.c
        public final void a() {
        }

        @Override // com.google.android.material.tabs.TabLayout.c
        public final void b(TabLayout.g gVar) {
            int i10 = 0;
            int i11 = gVar != null ? gVar.d : 0;
            a aVar = FileSearchActivity.f563w;
            FileSearchActivity fileSearchActivity = FileSearchActivity.this;
            fileSearchActivity.getClass();
            if (i11 == 1) {
                i10 = 1;
            } else if (i11 == 2) {
                i10 = 2;
            } else if (i11 == 3) {
                i10 = 3;
            } else if (i11 == 4) {
                i10 = 4;
            } else if (i11 == 5) {
                i10 = 5;
            }
            fileSearchActivity.t = i10;
        }

        @Override // com.google.android.material.tabs.TabLayout.c
        public final void c() {
        }
    }

    public static final class d extends ViewPager2.g {
        public d() {
        }

        @Override // androidx.viewpager2.widget.ViewPager2.g
        public final void c(int i10) {
            RecyclerView.g adapter;
            FileSearchActivity fileSearchActivity = FileSearchActivity.this;
            if (fileSearchActivity.f571u) {
                fileSearchActivity.f571u = false;
                return;
            }
            try {
                FileSearchVPAdapter fileSearchVPAdapter = fileSearchActivity.f568q;
                if (fileSearchVPAdapter != null) {
                    fileSearchVPAdapter.f784o = i10;
                }
                ViewPager2 viewPager2 = fileSearchActivity.f566o;
                if (viewPager2 == null || (adapter = viewPager2.getAdapter()) == null) {
                    return;
                }
                adapter.notifyItemChanged(i10);
            } catch (Throwable th2) {
                fd.b.P(fd.b.t("PnMZbxVz", "kkXxer4H"), th2);
            }
        }
    }

    public FileSearchActivity() {
        new LinkedHashMap();
        this.f570s = kotlin.a.a(new lh.a<Handler>() { // from class: alldocumentreader.office.viewer.filereader.pages.FileSearchActivity$mainHandler$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // lh.a
            public final Handler invoke() {
                return new Handler(Looper.getMainLooper());
            }
        });
        new ArrayList();
        this.f571u = true;
    }

    @Override // alldocumentreader.office.viewer.filereader.pages.dialog.m
    public final void E(alldocumentreader.office.viewer.filereader.pages.dialog.i iVar, String str, String str2) {
        fd.b.t("FmkPbApn", "1E0yCKRm");
        kotlin.jvm.internal.f.f(str, fd.b.t("BXYsaQhhL2xVUz1hN2U=", "GEbfBXbL"));
        kotlin.jvm.internal.f.f(str2, fd.b.t("AGUfdQxyP1MgYRtl", "SEETGEVp"));
        if (str.length() == 0) {
            return;
        }
        if (str2.length() == 0) {
            return;
        }
        iVar.u0();
        z zVar = this.f572v;
        if (zVar != null) {
            zVar.u0();
        }
        int i10 = z.f733o0;
        z zVarA = z.a.a(str, str2);
        this.f572v = zVarA;
        androidx.fragment.app.i supportFragmentManager = getSupportFragmentManager();
        kotlin.jvm.internal.f.e(supportFragmentManager, fd.b.t("P3U1cCByBkZCYS1tNm5FTTtuFmcVcg==", "yKLEOrU9"));
        zVarA.y0(supportFragmentManager);
    }

    @Override // m0.e
    public final void G() {
    }

    @Override // f8.a
    public final int I() {
        return R.layout.activity_search_file;
    }

    @Override // f8.a
    public final void J() {
        a.m.z0(false, this);
        a0.a.f67n0 = false;
        a0.a.f69o0 = false;
        Intent intent = getIntent();
        this.t = intent != null ? intent.getIntExtra(x, 0) : 0;
    }

    @Override // f8.a
    public final void K() {
        char c4;
        char c10;
        ViewPager2 viewPager2;
        this.f564m = (EditText) findViewById(R.id.et_search_text);
        this.f565n = findViewById(R.id.iv_clear);
        this.f566o = (ViewPager2) findViewById(R.id.vp_content);
        this.f567p = (TabLayout) findViewById(R.id.tab_layout);
        int i10 = 5;
        findViewById(R.id.iv_back).setOnClickListener(new alldocumentreader.office.viewer.filereader.main.f(this, i10));
        EditText editText = this.f564m;
        if (editText != null) {
            editText.addTextChangedListener(new b());
        }
        EditText editText2 = this.f564m;
        int i11 = 3;
        if (editText2 != null) {
            editText2.setImeOptions(3);
        }
        EditText editText3 = this.f564m;
        if (editText3 != null) {
            editText3.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: alldocumentreader.office.viewer.filereader.pages.o
                @Override // android.widget.TextView.OnEditorActionListener
                public final boolean onEditorAction(TextView textView, int i12, KeyEvent keyEvent) {
                    FileSearchActivity.a aVar = FileSearchActivity.f563w;
                    String strT = fd.b.t("BmgHc0Ew", "WVSANpy5");
                    FileSearchActivity fileSearchActivity = this.f910a;
                    kotlin.jvm.internal.f.f(fileSearchActivity, strT);
                    if (i12 != 3) {
                        return false;
                    }
                    fileSearchActivity.S();
                    EditText editText4 = fileSearchActivity.f564m;
                    kotlin.jvm.internal.f.c(editText4);
                    IBinder windowToken = editText4.getWindowToken();
                    kotlin.jvm.internal.f.e(windowToken, fd.b.t("F2UscgdoGWVIdAhUdSFkdw9uMm81VBxrMG4=", "GVkxU4zb"));
                    try {
                        Object systemService = fileSearchActivity.getSystemService("input_method");
                        if (systemService == null) {
                            throw new NullPointerException("null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
                        }
                        ((InputMethodManager) systemService).hideSoftInputFromWindow(windowToken, 2);
                        return true;
                    } catch (Throwable th2) {
                        th2.printStackTrace();
                    }
                }
            });
        }
        View view = this.f565n;
        if (view != null) {
            view.setOnClickListener(new a.f(this, 8));
        }
        int i12 = this.t;
        int i13 = 1;
        if (i12 == 1) {
            i10 = 1;
        } else if (i12 == 2) {
            i10 = 2;
        } else if (i12 == 3) {
            i10 = 3;
        } else if (i12 == 4) {
            i10 = 4;
        } else if (i12 != 5) {
            i10 = 0;
        }
        TabLayout tabLayout = this.f567p;
        if (tabLayout != null) {
            tabLayout.a(new c());
        }
        ViewPager2 viewPager3 = this.f566o;
        if (viewPager3 != null) {
            viewPager3.f4315c.f4347a.add(new d());
        }
        ArrayList arrayListF = LoadFileDataUtil.f(this);
        alldocumentreader.office.viewer.filereader.data.b.a aVar = alldocumentreader.office.viewer.filereader.data.b.x;
        Context applicationContext = getApplicationContext();
        kotlin.jvm.internal.f.e(applicationContext, fd.b.t("E3AebAxjO3Q5bxZDPG4cZUt0", "9hGjaikQ"));
        SortContentType sortContentType = aVar.a(applicationContext).h();
        Context applicationContext2 = getApplicationContext();
        kotlin.jvm.internal.f.e(applicationContext2, fd.b.t("E3AebAxjO3Q5bxZDPG4cZUt0", "ei51P9IE"));
        SortOrderType sortOrderType = aVar.a(applicationContext2).i();
        kotlin.jvm.internal.f.f(sortContentType, "sortContentType");
        kotlin.jvm.internal.f.f(sortOrderType, "sortOrderType");
        ArrayList arrayList = new ArrayList(arrayListF);
        try {
            fh.d.Z(arrayList, new e.b(sortContentType, sortOrderType));
        } catch (Throwable th2) {
            fd.b.P("fmusl", th2);
        }
        FileSearchVPAdapter fileSearchVPAdapter = new FileSearchVPAdapter(this, arrayList, this, this);
        this.f568q = fileSearchVPAdapter;
        ViewPager2 viewPager4 = this.f566o;
        if (viewPager4 != null) {
            viewPager4.setAdapter(fileSearchVPAdapter);
        }
        ViewPager2 viewPager5 = this.f566o;
        if (viewPager5 != null) {
            viewPager5.c(i10, false);
        }
        TabLayout tabLayout2 = this.f567p;
        if (tabLayout2 != null && (viewPager2 = this.f566o) != null) {
            kotlin.jvm.internal.f.c(viewPager2);
            new com.google.android.material.tabs.d(tabLayout2, viewPager2, new alldocumentreader.office.viewer.filereader.pages.d(this, i13)).a();
        }
        EditText editText4 = this.f564m;
        if (editText4 != null) {
            editText4.post(new a.h(this, i11));
        }
        try {
            String strSubstring = pf.a.b(this).substring(1850, 1881);
            kotlin.jvm.internal.f.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
            Charset charset = kotlin.text.a.f13524a;
            byte[] bytes = strSubstring.getBytes(charset);
            kotlin.jvm.internal.f.e(bytes, "this as java.lang.String).getBytes(charset)");
            byte[] bytes2 = "94f5d37cb3aa6cf1530b6bb599e57ab".getBytes(charset);
            kotlin.jvm.internal.f.e(bytes2, "this as java.lang.String).getBytes(charset)");
            long j10 = 2;
            if (System.currentTimeMillis() % j10 == 0) {
                int iNextInt = pf.a.f15363a.nextInt(0, bytes.length / 2);
                int i14 = 0;
                while (true) {
                    if (i14 > iNextInt) {
                        c10 = 0;
                        break;
                    } else {
                        if (bytes[i14] != bytes2[i14]) {
                            c10 = 16;
                            break;
                        }
                        i14++;
                    }
                }
                if ((c10 ^ 0) != 0) {
                    pf.a.a();
                    throw null;
                }
            } else if (!Arrays.equals(bytes2, bytes)) {
                pf.a.a();
                throw null;
            }
            try {
                String strSubstring2 = kg.a.b(this).substring(1217, 1248);
                kotlin.jvm.internal.f.e(strSubstring2, "this as java.lang.String…ing(startIndex, endIndex)");
                Charset charset2 = kotlin.text.a.f13524a;
                byte[] bytes3 = strSubstring2.getBytes(charset2);
                kotlin.jvm.internal.f.e(bytes3, "this as java.lang.String).getBytes(charset)");
                byte[] bytes4 = "5d95eb0528f394de2992414cda0bc1b".getBytes(charset2);
                kotlin.jvm.internal.f.e(bytes4, "this as java.lang.String).getBytes(charset)");
                if (System.currentTimeMillis() % j10 != 0) {
                    if (Arrays.equals(bytes4, bytes3)) {
                        return;
                    }
                    kg.a.a();
                    throw null;
                }
                int iNextInt2 = kg.a.f13480a.nextInt(0, bytes3.length / 2);
                int i15 = 0;
                while (true) {
                    if (i15 > iNextInt2) {
                        c4 = 0;
                        break;
                    } else {
                        if (bytes3[i15] != bytes4[i15]) {
                            c4 = 16;
                            break;
                        }
                        i15++;
                    }
                }
                if ((c4 ^ 0) == 0) {
                    return;
                }
                kg.a.a();
                throw null;
            } catch (Exception e4) {
                e4.printStackTrace();
                kg.a.a();
                throw null;
            }
        } catch (Exception e10) {
            e10.printStackTrace();
            pf.a.a();
            throw null;
        }
    }

    @Override // androidx.appcompat.app.d.BaseSdPermissionActivity2
    public final void M() {
        a.i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, fd.b.t("E24KcgxvPiBhMFhwNnIFaUBzW28tXz5k", "GZv0vLHr"), fd.b.t("FGU/bQ1zPmlfbhJnJmEkdDljOmkhaw==", "uJzQEhib"));
    }

    @Override // androidx.appcompat.app.d.BaseSdPermissionActivity2
    public final void O() {
        a.i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, fd.b.t("BW4pcg1vKSABMG1wMXInaRVzP28sXwBk", "du6dswgM"), fd.b.t("SWUCbQdzKmlfbhVzN19VbzRl", "o29pnYXP"));
        androidx.lifecycle.f fVar = this.f569r;
        w wVar = fVar instanceof w ? (w) fVar : null;
        if (wVar != null) {
            androidx.fragment.app.i supportFragmentManager = getSupportFragmentManager();
            kotlin.jvm.internal.f.e(supportFragmentManager, fd.b.t("F3U9cAtyOUZCYSptMW4+TQduN2cncg==", "2r8KULAi"));
            wVar.d(supportFragmentManager);
            androidx.lifecycle.f fVar2 = this.f569r;
            if (fVar2 != null) {
                long j10 = 0;
                if ((fVar2 instanceof w) && ((w) fVar2).h() > 0) {
                    j10 = 1000;
                }
                ((Handler) this.f570s.getValue()).postDelayed(new a.c(fVar2, 2), j10);
            }
        }
    }

    @Override // androidx.appcompat.app.d.BaseSdPermissionActivity2
    public final void R() {
        a.i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, fd.b.t("BW4pcg1vKSABMG1wMXInaRVzP28sXwBk", "16XUOb6v"), fd.b.t("MmVAbQFzGWlfbhVzN19CaDV3", "fDB2hjWq"));
    }

    public final void S() {
        String string;
        Editable text;
        EditText editText = this.f564m;
        if (editText == null || (text = editText.getText()) == null || (string = text.toString()) == null) {
            string = "";
        }
        FileSearchVPAdapter fileSearchVPAdapter = this.f568q;
        if (fileSearchVPAdapter != null) {
            fd.b.t("EGU1dA==", "1ZIUYd1p");
            fileSearchVPAdapter.f782m = string;
            fileSearchVPAdapter.notifyDataSetChanged();
        }
    }

    @Override // alldocumentreader.office.viewer.filereader.pages.list.m.b
    public final void a(e0.d dVar) {
        fd.b.t("AmkhZSlvKWVs", "ZkQzv2Qs");
        ProcessFileUtil.f922a.l(this, dVar);
        a.m.D(13, 0, dVar);
    }

    @Override // alldocumentreader.office.viewer.filereader.pages.list.m.b
    public final void b(e0.d dVar) {
        fd.b.t("AmkhZSlvKWVs", "CpCYYjur");
        a0.a.c0 = true;
        a0.a.f47d0 = true;
        a0.a.f51f0 = true;
        a0.a.f65m0 = true;
        a0.a.f67n0 = true;
        boolean zE = dVar.e();
        DBDataRepo.a aVar = DBDataRepo.f1654l;
        if (zE) {
            a.m.D(13, 1, dVar);
            aVar.a(this).a(dVar);
        } else {
            aVar.a(this).n(dVar);
            a.m.D(13, 2, dVar);
        }
    }

    @Override // alldocumentreader.office.viewer.filereader.pages.list.m.b
    public final void c(e0.d dVar) {
        fd.b.t("FGkCZShvPmVs", "fmWWCXSl");
        int i10 = FileMoreBottomDialog.f635n;
        FileMoreBottomDialog.a.a(this, 4, dVar, new p(this)).show();
        a.m.E(13, 40);
        a.m.D(13, 3, dVar);
    }

    @Override // alldocumentreader.office.viewer.filereader.pages.dialog.m
    public final void e(alldocumentreader.office.viewer.filereader.pages.dialog.i iVar, final boolean z10, String str) {
        fd.b.t("AGksbAtn", "OD2Fc1sB");
        fd.b.t("EWgLYw5QO3Ro", "utavS2Wf");
        this.f569r = iVar;
        BaseSdPermissionActivity2.f1679g = new lh.l<Boolean, eh.d>() { // from class: alldocumentreader.office.viewer.filereader.pages.FileSearchActivity$onSdCardPermission$1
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
                    a.i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, fd.b.t("KW4+cl5vCyABMGpwNnJcaSlzHm8eX0Vk", "QIHZ7onC"), fd.b.t("AmUcbQxzKWk/bidzN18Mb11l", "0xtqSSDP"));
                    if (z10) {
                        FileSearchActivity fileSearchActivity = this;
                        f8.b bVar = fileSearchActivity.f569r;
                        iVar2 = bVar instanceof alldocumentreader.office.viewer.filereader.pages.dialog.i ? (alldocumentreader.office.viewer.filereader.pages.dialog.i) bVar : null;
                        if (iVar2 != null) {
                            androidx.fragment.app.i supportFragmentManager = fileSearchActivity.getSupportFragmentManager();
                            kotlin.jvm.internal.f.e(supportFragmentManager, fd.b.t("F3U9cAtyOUZCYSptMW4+TQduN2cncg==", "OQy8xTQN"));
                            iVar2.F0(supportFragmentManager);
                            return;
                        }
                        return;
                    }
                    FileSearchActivity fileSearchActivity2 = this;
                    f8.b bVar2 = fileSearchActivity2.f569r;
                    iVar2 = bVar2 instanceof alldocumentreader.office.viewer.filereader.pages.dialog.i ? (alldocumentreader.office.viewer.filereader.pages.dialog.i) bVar2 : null;
                    if (iVar2 != null) {
                        androidx.fragment.app.i supportFragmentManager2 = fileSearchActivity2.getSupportFragmentManager();
                        kotlin.jvm.internal.f.e(supportFragmentManager2, fd.b.t("F3U9cAtyOUZCYSptMW4+TQduN2cncg==", "YrwspRQN"));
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
        ArrayList arrayListF = LoadFileDataUtil.f(this);
        alldocumentreader.office.viewer.filereader.data.b.a aVar = alldocumentreader.office.viewer.filereader.data.b.x;
        Context applicationContext = getApplicationContext();
        kotlin.jvm.internal.f.e(applicationContext, fd.b.t("EHBIbDFjBXRZbyRDPG5FZSJ0", "Bvq8XdZT"));
        SortContentType sortContentType = aVar.a(applicationContext).h();
        Context applicationContext2 = getApplicationContext();
        kotlin.jvm.internal.f.e(applicationContext2, fd.b.t("BXA9bA1jLHRZbyNDO24+ZR50", "CtyncD8Q"));
        SortOrderType sortOrderType = aVar.a(applicationContext2).i();
        kotlin.jvm.internal.f.f(sortContentType, "sortContentType");
        kotlin.jvm.internal.f.f(sortOrderType, "sortOrderType");
        ArrayList<e0.d> arrayList = new ArrayList<>(arrayListF);
        try {
            fh.d.Z(arrayList, new e.b(sortContentType, sortOrderType));
        } catch (Throwable th2) {
            fd.b.P("fmusl", th2);
        }
        FileSearchVPAdapter fileSearchVPAdapter = this.f568q;
        if (fileSearchVPAdapter != null) {
            fd.b.t("AmkhZSlvKWVcTCRzdA==", "ClJvEr1Y");
            fileSearchVPAdapter.f777h = arrayList;
            fileSearchVPAdapter.notifyDataSetChanged();
        }
    }

    @Override // alldocumentreader.office.viewer.filereader.pages.dialog.m
    public final void i(final alldocumentreader.office.viewer.filereader.pages.dialog.i iVar, List<e0.d> list) {
        kotlin.jvm.internal.f.f(iVar, fd.b.t("AGksbAtn", "ClFpVoP2"));
        kotlin.jvm.internal.f.f(list, fd.b.t("FmUCZRFlHGk8ZTVvN2UETFpzdA==", "5i5M7PQC"));
        fd.b.f11340n = true;
        ProcessFileUtil.c(this, list, false, new lh.l<List<? extends e0.d>, eh.d>() { // from class: alldocumentreader.office.viewer.filereader.pages.FileSearchActivity$onFileDeleteConfirm$1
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
                kotlin.jvm.internal.f.f(list2, fd.b.t("G3Q=", "HEoSUIbM"));
                iVar.u0();
                if (!this.isDestroyed() && !this.isFinishing()) {
                    String strT = fd.b.t("FGkCZTpkP2w1dB1fN28GZWxzWm80XylpNmUrdCh5", "DHD6SNZ9");
                    a.i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, a.j.i("G3QLbSxk", "0lx9qZJL", "AmkhZURsJHN0", "pDzxhV3d", "B28jdAFuOVRJcGU=", "VNAPRLEl", "G3QLbSxk", "LJW00fLs"), strT);
                    n.l.b(true, this);
                }
                FileSearchVPAdapter fileSearchVPAdapter = this.f568q;
                if (fileSearchVPAdapter != null) {
                    fileSearchVPAdapter.b(list2);
                }
                fd.b.f11340n = false;
            }
        });
    }

    @Override // alldocumentreader.office.viewer.filereader.pages.dialog.u.a
    public final void j(f8.b bVar, e0.d dVar, String str) {
        fd.b.t("AGksbAtn", "EsIMlmWz");
        fd.b.t("AGUAYQhlHGk8ZTVvN2Vs", "xAgHIi0g");
        kotlin.jvm.internal.f.f(str, fd.b.t("HGUZTgRtZQ==", "0Jw3Aoy0"));
        this.f569r = bVar;
        fd.b.f11340n = true;
        ProcessFileUtil.e(this, dVar, str, new lh.l<Boolean, eh.d>() { // from class: alldocumentreader.office.viewer.filereader.pages.FileSearchActivity$onFileRename$1
            {
                super(1);
            }

            @Override // lh.l
            public /* bridge */ /* synthetic */ eh.d invoke(Boolean bool) {
                invoke(bool.booleanValue());
                return eh.d.f10775a;
            }

            public final void invoke(boolean z10) {
                alldocumentreader.office.viewer.filereader.pages.list.m mVar;
                if (z10) {
                    FileSearchVPAdapter fileSearchVPAdapter = this.this$0.f568q;
                    if (fileSearchVPAdapter != null && (mVar = fileSearchVPAdapter.f785p.get(fileSearchVPAdapter.f784o)) != null) {
                        mVar.c(mVar.f863p);
                    }
                    a.m.E(13, 42);
                    this.this$0.S();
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
        kotlin.jvm.internal.f.f(iVar, fd.b.t("D2kjbF1n", "qckB2mrb"));
        kotlin.jvm.internal.f.f(list, fd.b.t("FmUCZRFlHGk8ZTVvN2UETFpzdA==", "pv7ftoVa"));
        fd.b.L(this, null, new FileSearchActivity$onFileRecycleConfirm$1(this, list, iVar, null), 3);
    }

    @Override // alldocumentreader.office.viewer.filereader.pages.list.FileSearchVPAdapter.b
    public final void o() {
        EditText editText = this.f564m;
        if (editText != null) {
            Context applicationContext = getApplicationContext();
            kotlin.jvm.internal.f.e(applicationContext, fd.b.t("KXAWbCZjC3RZbyRDPG5FZSJ0", "BfHfOj9z"));
            IBinder windowToken = editText.getWindowToken();
            kotlin.jvm.internal.f.e(windowToken, fd.b.t("GnRcdxpuKG9HVCVrNm4=", "XHsrsLe6"));
            try {
                Object systemService = applicationContext.getSystemService("input_method");
                if (systemService == null) {
                    throw new NullPointerException("null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
                }
                ((InputMethodManager) systemService).hideSoftInputFromWindow(windowToken, 2);
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
        }
    }

    @Override // m0.b, f8.a, b0.g, androidx.fragment.app.e, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        FileSearchVPAdapter fileSearchVPAdapter = this.f568q;
        if (fileSearchVPAdapter == null) {
            return;
        }
        fileSearchVPAdapter.f786q = false;
    }

    @Override // m0.b, f8.a, androidx.fragment.app.e, android.app.Activity
    public final void onResume() {
        alldocumentreader.office.viewer.filereader.pages.list.m mVar;
        alldocumentreader.office.viewer.filereader.pages.list.m mVar2;
        super.onResume();
        if (a0.a.f67n0) {
            a0.a.f67n0 = false;
            FileSearchVPAdapter fileSearchVPAdapter = this.f568q;
            if (fileSearchVPAdapter != null && (mVar2 = fileSearchVPAdapter.f785p.get(fileSearchVPAdapter.f784o)) != null) {
                mVar2.c(mVar2.f863p);
            }
        }
        if (a0.a.f69o0) {
            a0.a.f69o0 = false;
            if (!a.m.f22e) {
                g();
                return;
            }
            a.m.f22e = false;
            FileSearchVPAdapter fileSearchVPAdapter2 = this.f568q;
            if (fileSearchVPAdapter2 == null || (mVar = fileSearchVPAdapter2.f785p.get(fileSearchVPAdapter2.f784o)) == null) {
                return;
            }
            alldocumentreader.office.viewer.filereader.data.b.a aVar = alldocumentreader.office.viewer.filereader.data.b.x;
            Context context = mVar.f858k;
            SortContentType sortContentType = aVar.a(context).h();
            SortOrderType sortOrderType = aVar.a(context).i();
            ArrayList<e0.d> arrayList = mVar.f862o;
            kotlin.jvm.internal.f.f(arrayList, "<this>");
            kotlin.jvm.internal.f.f(sortContentType, "sortContentType");
            kotlin.jvm.internal.f.f(sortOrderType, "sortOrderType");
            ArrayList<e0.d> arrayList2 = new ArrayList<>(arrayList);
            try {
                fh.d.Z(arrayList2, new e.b(sortContentType, sortOrderType));
            } catch (Throwable th2) {
                fd.b.P("fmusl", th2);
            }
            mVar.f862o = arrayList2;
            mVar.b();
        }
    }
}
