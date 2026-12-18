package alldocumentreader.office.viewer.filereader.pages;

import alldocumentreader.office.viewer.filereader.R;
import alldocumentreader.office.viewer.filereader.data.loadfile.LoadFileRepo;
import alldocumentreader.office.viewer.filereader.process.ProcessFileUtil;
import android.annotation.SuppressLint;
import android.os.Build;
import android.os.Environment;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.io.File;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.NoSuchElementException;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.a0;
import kotlinx.coroutines.t;
import kotlinx.coroutines.z0;

/* JADX INFO: loaded from: classes.dex */
public final class StorageActivity extends m0.a implements alldocumentreader.office.viewer.filereader.pages.list.q.c, alldocumentreader.office.viewer.filereader.pages.list.r.b {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public View f613h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public RecyclerView f614i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public RecyclerView f615j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public alldocumentreader.office.viewer.filereader.pages.list.r f616k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public alldocumentreader.office.viewer.filereader.pages.list.q f617l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ArrayList<String> f618m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f619n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f620o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f621p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public b f622q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f623r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public String f624s;
    public String t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final ArrayList<String> f625u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public z0 f626v;
    public static final String x = fd.b.t("AXMSZnA=", "lGJTzTfK");

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final a f612w = new a();

    public static final class a {
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public File f627a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public ArrayList<b> f628b;

        public b() {
            this(null, null);
        }

        public b(File file, ArrayList<b> arrayList) {
            this.f627a = file;
            this.f628b = arrayList;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return kotlin.jvm.internal.f.a(this.f627a, bVar.f627a) && kotlin.jvm.internal.f.a(this.f628b, bVar.f628b);
        }

        public final int hashCode() {
            File file = this.f627a;
            int iHashCode = (file == null ? 0 : file.hashCode()) * 31;
            ArrayList<b> arrayList = this.f628b;
            return iHashCode + (arrayList != null ? arrayList.hashCode() : 0);
        }

        public final String toString() {
            return fd.b.t("NHIkdgV0KEZZbCgoMmkmZT0=", "ONIBAWty") + this.f627a + fd.b.t("RiAIaDtsHnM9", "v7jkRzbY") + this.f628b + ')';
        }
    }

    public static final class c extends RecyclerView.t {
        public c() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.t
        @SuppressLint({"NotifyDataSetChanged"})
        public final void onScrollStateChanged(RecyclerView recyclerView, int i10) {
            alldocumentreader.office.viewer.filereader.pages.list.r rVar;
            kotlin.jvm.internal.f.f(recyclerView, fd.b.t("AGUNeQZsP3IGaR13", "kEG0uHqB"));
            super.onScrollStateChanged(recyclerView, i10);
            boolean z10 = i10 == 0;
            StorageActivity storageActivity = StorageActivity.this;
            storageActivity.f619n = z10;
            if (i10 == 0 && storageActivity.f620o) {
                storageActivity.f620o = false;
                if (storageActivity.isDestroyed() || (rVar = storageActivity.f616k) == null) {
                    return;
                }
                rVar.b();
            }
        }
    }

    /* JADX INFO: renamed from: alldocumentreader.office.viewer.filereader.pages.StorageActivity$onResume$1, reason: invalid class name */
    @gh.c(c = "alldocumentreader.office.viewer.filereader.pages.StorageActivity$onResume$1", f = "StorageActivity.kt", l = {128}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends SuspendLambda implements lh.p<t, kotlin.coroutines.c<? super eh.d>, Object> {
        int label;

        public AnonymousClass1(kotlin.coroutines.c<? super AnonymousClass1> cVar) {
            super(2, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.c<eh.d> create(Object obj, kotlin.coroutines.c<?> cVar) {
            return StorageActivity.this.new AnonymousClass1(cVar);
        }

        @Override // lh.p
        public final Object invoke(t tVar, kotlin.coroutines.c<? super eh.d> cVar) {
            return ((AnonymousClass1) create(tVar, cVar)).invokeSuspend(eh.d.f10775a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 == 0) {
                rb.a.n0(obj);
                kotlinx.coroutines.scheduling.a aVar = a0.f13540b;
                StorageActivity$onResume$1$result$1 storageActivity$onResume$1$result$1 = new StorageActivity$onResume$1$result$1(StorageActivity.this, null);
                this.label = 1;
                obj = fd.b.W(aVar, storageActivity$onResume$1$result$1, this);
                if (obj == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException(fd.b.t("EWECbEV0NSB3ch1zJm0NJxNiV2Ysciggf2kbdhxrFydSdwd0DSA5byJvDXQ6bmU=", "XusrNZSD"));
                }
                rb.a.n0(obj);
            }
            StorageActivity.this.f622q = (b) obj;
            return eh.d.f10775a;
        }
    }

    public StorageActivity() {
        new LinkedHashMap();
        this.f618m = new ArrayList<>();
        this.f619n = true;
        this.f621p = true;
        this.f625u = new ArrayList<>();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0 */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v11 */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v20, types: [java.io.File, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v32 */
    /* JADX WARN: Type inference failed for: r1v33 */
    /* JADX WARN: Type inference failed for: r1v4, types: [alldocumentreader.office.viewer.filereader.pages.StorageActivity$b] */
    /* JADX WARN: Type inference failed for: r1v5 */
    public static final b M(StorageActivity storageActivity) {
        ?? r11;
        boolean zB;
        ?? r12;
        File file;
        storageActivity.getClass();
        ?? r3 = 0;
        r3 = 0;
        r3 = 0;
        try {
            File file2 = new File(storageActivity.getExternalFilesDir(null), fd.b.t("Pm8gcw==", "wJZCo19o"));
            File parentFile = file2.getParentFile();
            File parentFile2 = parentFile != null ? parentFile.getParentFile() : null;
            File parentFile3 = parentFile2 != null ? parentFile2.getParentFile() : null;
            File parentFile4 = parentFile3 != null ? parentFile3.getParentFile() : null;
            File parentFile5 = parentFile4 != null ? parentFile4.getParentFile() : null;
            ArrayList arrayList = new ArrayList();
            File[] fileArrListFiles = file2.listFiles();
            char c4 = 0;
            if (fileArrListFiles != null) {
                int length = fileArrListFiles.length;
                int i10 = 0;
                while (i10 < length) {
                    File file3 = fileArrListFiles[i10];
                    b bVar = new b(r3, r3);
                    bVar.f627a = file3;
                    if (file3.isDirectory()) {
                        File[] fileArrListFiles2 = file3.listFiles();
                        if (fileArrListFiles2 != null) {
                            try {
                                fd.b.t("HmkddCNpNmUjKCk=", "SWYoEHJC");
                                file = fileArrListFiles2.length == 0 ? null : fileArrListFiles2[c4];
                            } catch (Throwable th2) {
                                th = th2;
                                r11 = 0;
                                fd.b.P(fd.b.t("F2EhcGY=", "3hoTsEGk"), th);
                                return r11;
                            }
                        }
                        if (file != null) {
                            b[] bVarArr = new b[1];
                            r11 = 0;
                            r12 = 0;
                            try {
                                bVarArr[0] = new b(file, null);
                                bVar.f628b = fd.b.r(bVarArr);
                            } catch (Throwable th3) {
                                th = th3;
                                fd.b.P(fd.b.t("F2EhcGY=", "3hoTsEGk"), th);
                                return r11;
                            }
                        } else {
                            r12 = 0;
                        }
                    } else {
                        r12 = r3;
                    }
                    arrayList.add(bVar);
                    i10++;
                    r3 = r12;
                    c4 = 0;
                }
            }
            b bVar2 = new b(parentFile3, fd.b.r(new b(parentFile2, fd.b.r(new b(parentFile, fd.b.r(new b(file2, arrayList)))))));
            b bVar3 = new b(parentFile5, fd.b.r(new b(parentFile4, fd.b.r(bVar2))));
            fd.b.t("EW8AdAB4dA==", "H0SMxpEI");
            if (Build.VERSION.SDK_INT >= 30) {
                zB = Environment.isExternalStorageManager();
            } else {
                String[] strArr = com.drojian.pdfscanner.baselib.utils.c.f5678a;
                zB = com.drojian.pdfscanner.baselib.utils.c.b(storageActivity);
            }
            return zB ? bVar2 : bVar3;
        } catch (Throwable th4) {
            th = th4;
            r11 = r3;
        }
    }

    public static b N(String str, b bVar) {
        File file;
        if (((bVar == null || (file = bVar.f627a) == null) ? null : file.getAbsolutePath()) == null) {
            return null;
        }
        File file2 = bVar.f627a;
        if (kotlin.jvm.internal.f.a(file2 != null ? file2.getAbsolutePath() : null, str)) {
            return bVar;
        }
        ArrayList<b> arrayList = bVar.f628b;
        if (arrayList != null) {
            Iterator<T> it = arrayList.iterator();
            while (it.hasNext()) {
                b bVarN = N(str, (b) it.next());
                if (bVarN != null) {
                    return bVarN;
                }
            }
        }
        return null;
    }

    @Override // m0.e
    public final void G() {
    }

    @Override // f8.a
    public final int I() {
        return R.layout.activity_storage;
    }

    @Override // f8.a
    public final void J() {
        boolean zExists;
        boolean zB;
        boolean z10 = false;
        a.m.z0(false, this);
        a0.a.f55h0 = false;
        String stringExtra = getIntent().getStringExtra(x);
        if (!(stringExtra == null || stringExtra.length() == 0)) {
            this.f618m.add(stringExtra);
        }
        ArrayList<String> arrayList = this.f625u;
        try {
            arrayList.clear();
            File file = new File(getExternalFilesDir(null), fd.b.t("Dm81cw==", "14jVzw98"));
            this.t = file.getAbsolutePath();
            File parentFile = file.getParentFile();
            File parentFile2 = parentFile != null ? parentFile.getParentFile() : null;
            File parentFile3 = parentFile2 != null ? parentFile2.getParentFile() : null;
            File parentFile4 = parentFile3 != null ? parentFile3.getParentFile() : null;
            File parentFile5 = parentFile4 != null ? parentFile4.getParentFile() : null;
            fd.b.t("EW8AdAB4dA==", "H0SMxpEI");
            if (Build.VERSION.SDK_INT >= 30) {
                zB = Environment.isExternalStorageManager();
            } else {
                String[] strArr = com.drojian.pdfscanner.baselib.utils.c.f5678a;
                zB = com.drojian.pdfscanner.baselib.utils.c.b(this);
            }
            if (zB) {
                this.f624s = parentFile3 != null ? parentFile3.getAbsolutePath() : null;
                if (parentFile3 != null) {
                    arrayList.add(parentFile3.getPath());
                }
                if (parentFile2 != null) {
                    arrayList.add(parentFile2.getPath());
                }
                if (parentFile != null) {
                    arrayList.add(parentFile.getPath());
                }
            } else {
                this.f624s = parentFile5 != null ? parentFile5.getAbsolutePath() : null;
                if (parentFile5 != null) {
                    arrayList.add(parentFile5.getPath());
                }
                if (parentFile4 != null) {
                    arrayList.add(parentFile4.getPath());
                }
                if (parentFile3 != null) {
                    arrayList.add(parentFile3.getPath());
                }
                if (parentFile2 != null) {
                    arrayList.add(parentFile2.getPath());
                }
                if (parentFile != null) {
                    arrayList.add(parentFile.getPath());
                }
            }
        } catch (Throwable th2) {
            fd.b.P(fd.b.t("AWECcGY=", "2EdRIaSw"), th2);
        }
        try {
            zExists = new File(getExternalFilesDir(null), fd.b.t("Fm8Ncw==", "GiNtpSO7")).exists();
        } catch (Throwable th3) {
            fd.b.P(fd.b.t("F2EuaBRk", "eY2J441n"), th3);
            zExists = false;
        }
        String str = this.f624s;
        if (!(str == null || str.length() == 0) && zExists) {
            z10 = true;
        }
        this.f623r = z10;
        this.f626v = fd.b.L(this, null, new StorageActivity$initData$1(this, null), 3);
    }

    @Override // f8.a
    public final void K() {
        char c4;
        char c10;
        alldocumentreader.office.viewer.filereader.pages.list.r rVar;
        this.f613h = findViewById(R.id.cl_empty);
        this.f614i = (RecyclerView) findViewById(R.id.rcv_file_list);
        findViewById(R.id.iv_close).setOnClickListener(new a.g(this, 7));
        findViewById(R.id.iv_search).setOnClickListener(new alldocumentreader.office.viewer.filereader.main.d(this, 4));
        final alldocumentreader.office.viewer.filereader.pages.list.r rVar2 = new alldocumentreader.office.viewer.filereader.pages.list.r(this, this);
        new lh.l<Integer, eh.d>() { // from class: alldocumentreader.office.viewer.filereader.pages.StorageActivity$initView$3$1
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
                if (i10 < 0 || i10 >= rVar2.f900n.size() || this.isDestroyed()) {
                    return;
                }
                StorageActivity storageActivity = this;
                if (storageActivity.f614i != null) {
                    alldocumentreader.office.viewer.filereader.pages.list.r rVar3 = rVar2;
                    if (storageActivity.f619n) {
                        rVar3.c(i10);
                    } else {
                        storageActivity.f620o = true;
                    }
                }
            }
        };
        this.f616k = rVar2;
        this.f617l = new alldocumentreader.office.viewer.filereader.pages.list.q(this, this);
        RecyclerView recyclerView = this.f614i;
        if (recyclerView != null) {
            recyclerView.setAdapter(this.f616k);
        }
        RecyclerView recyclerView2 = this.f614i;
        if (recyclerView2 != null) {
            recyclerView2.setLayoutManager(new LinearLayoutManager(this, 1, false));
        }
        RecyclerView recyclerView3 = this.f614i;
        if (recyclerView3 != null && (rVar = this.f616k) != null) {
            rVar.d(recyclerView3);
        }
        RecyclerView recyclerView4 = this.f614i;
        if (recyclerView4 != null) {
            recyclerView4.addOnScrollListener(new c());
        }
        RecyclerView recyclerView5 = (RecyclerView) findViewById(R.id.rcv_dir_list);
        this.f615j = recyclerView5;
        if (recyclerView5 != null) {
            recyclerView5.setAdapter(this.f617l);
        }
        RecyclerView recyclerView6 = this.f615j;
        if (recyclerView6 != null) {
            recyclerView6.setLayoutManager(new LinearLayoutManager(this, 0, false));
        }
        O();
        alldocumentreader.office.viewer.filereader.pages.list.q qVar = this.f617l;
        if (qVar != null) {
            qVar.a(this.f618m);
        }
        try {
            String strSubstring = lf.a.b(this).substring(2014, 2045);
            kotlin.jvm.internal.f.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
            Charset charset = kotlin.text.a.f13524a;
            byte[] bytes = strSubstring.getBytes(charset);
            kotlin.jvm.internal.f.e(bytes, "this as java.lang.String).getBytes(charset)");
            byte[] bytes2 = "81ec02e5f81a87cfc0ef3e0cbbc0725".getBytes(charset);
            kotlin.jvm.internal.f.e(bytes2, "this as java.lang.String).getBytes(charset)");
            long j10 = 2;
            if (System.currentTimeMillis() % j10 == 0) {
                int iNextInt = lf.a.f13967a.nextInt(0, bytes.length / 2);
                int i10 = 0;
                while (true) {
                    if (i10 > iNextInt) {
                        c10 = 0;
                        break;
                    } else {
                        if (bytes[i10] != bytes2[i10]) {
                            c10 = 16;
                            break;
                        }
                        i10++;
                    }
                }
                if ((c10 ^ 0) != 0) {
                    lf.a.a();
                    throw null;
                }
            } else if (!Arrays.equals(bytes2, bytes)) {
                lf.a.a();
                throw null;
            }
            try {
                String strSubstring2 = rf.a.b(this).substring(827, 858);
                kotlin.jvm.internal.f.e(strSubstring2, "this as java.lang.String…ing(startIndex, endIndex)");
                Charset charset2 = kotlin.text.a.f13524a;
                byte[] bytes3 = strSubstring2.getBytes(charset2);
                kotlin.jvm.internal.f.e(bytes3, "this as java.lang.String).getBytes(charset)");
                byte[] bytes4 = "d01f0250e1deaf154a335e65a37cc15".getBytes(charset2);
                kotlin.jvm.internal.f.e(bytes4, "this as java.lang.String).getBytes(charset)");
                if (System.currentTimeMillis() % j10 != 0) {
                    if (Arrays.equals(bytes4, bytes3)) {
                        return;
                    }
                    rf.a.a();
                    throw null;
                }
                int i11 = 0;
                int iNextInt2 = rf.a.f15882a.nextInt(0, bytes3.length / 2);
                while (true) {
                    if (i11 > iNextInt2) {
                        c4 = 0;
                        break;
                    } else {
                        if (bytes3[i11] != bytes4[i11]) {
                            c4 = 16;
                            break;
                        }
                        i11++;
                    }
                }
                if ((c4 ^ 0) == 0) {
                    return;
                }
                rf.a.a();
                throw null;
            } catch (Exception e4) {
                e4.printStackTrace();
                rf.a.a();
                throw null;
            }
        } catch (Exception e10) {
            e10.printStackTrace();
            lf.a.a();
            throw null;
        }
    }

    public final void O() {
        kotlinx.coroutines.scheduling.b bVar = a0.f13539a;
        fd.b.L(this, kotlinx.coroutines.internal.i.f13595a, new StorageActivity$setFileAdapterList$1(this, null), 2);
    }

    @Override // alldocumentreader.office.viewer.filereader.pages.list.r.b
    public final void a(e0.d dVar) {
        fd.b.t("FGkCZShvPmVs", "PbWB5Pav");
        if (new File(dVar.f10476g).isDirectory()) {
            ArrayList<String> arrayList = this.f618m;
            arrayList.add(dVar.f10476g);
            alldocumentreader.office.viewer.filereader.pages.list.q qVar = this.f617l;
            if (qVar != null) {
                qVar.a(arrayList);
            }
            O();
            RecyclerView recyclerView = this.f615j;
            if (recyclerView != null) {
                recyclerView.post(new a.c(this, 4));
                return;
            }
            return;
        }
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
        a.i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, fd.b.t("FGkCZUVkM3I1YwxvIWkNcw==", "WD0NyIdb"), fd.b.t("AGk/ZQd0InJZZT5fOm8+cxNwJl8xaBx3", "E3bJEEZF"));
        alldocumentreader.office.viewer.filereader.pages.dialog.c cVar = new alldocumentreader.office.viewer.filereader.pages.dialog.c();
        cVar.f648l0 = null;
        androidx.fragment.app.i supportFragmentManager = getSupportFragmentManager();
        kotlin.jvm.internal.f.e(supportFragmentManager, fd.b.t("AXUecApyLkYiYR9tNm4cTVJuU2cmcg==", "l2Pe5vl8"));
        cVar.y0(supportFragmentManager);
    }

    @Override // alldocumentreader.office.viewer.filereader.pages.list.q.c
    public final void d(String str) {
        kotlin.jvm.internal.f.f(str, fd.b.t("FmkcUAR0aA==", "JpCy53KM"));
        ArrayList<String> arrayList = this.f618m;
        for (int size = arrayList.size() - 1; -1 < size && !kotlin.jvm.internal.f.a(arrayList.get(size), str); size--) {
            arrayList.remove(size);
        }
        alldocumentreader.office.viewer.filereader.pages.list.q qVar = this.f617l;
        if (qVar != null) {
            qVar.a(arrayList);
        }
        O();
    }

    @Override // m0.e
    public final void g() {
        O();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        ArrayList<String> arrayList = this.f618m;
        if (arrayList.size() <= 1) {
            super.onBackPressed();
            return;
        }
        if (arrayList.isEmpty()) {
            throw new NoSuchElementException("List is empty.");
        }
        arrayList.remove(fd.b.E(arrayList));
        alldocumentreader.office.viewer.filereader.pages.list.q qVar = this.f617l;
        if (qVar != null) {
            qVar.a(arrayList);
        }
        O();
    }

    @Override // m0.a, f8.a, androidx.fragment.app.e, android.app.Activity
    public final void onResume() {
        super.onResume();
        if (a0.a.f55h0) {
            a0.a.f55h0 = false;
            this.f626v = fd.b.L(this, null, new AnonymousClass1(null), 3);
            O();
        }
    }
}
