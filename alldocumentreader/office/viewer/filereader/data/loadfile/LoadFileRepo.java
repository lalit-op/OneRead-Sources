package alldocumentreader.office.viewer.filereader.data.loadfile;

import a.m;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Environment;
import android.provider.MediaStore;
import androidx.appcompat.app.b.DBDataRepo;
import androidx.appcompat.app.lf.BaseLoadFileRepo;
import e0.d;
import fd.b;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Stack;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.c;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.internal.f;
import kotlin.text.i;
import kotlin.text.j;
import kotlinx.coroutines.CoroutineContextKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.a0;
import kotlinx.coroutines.s0;
import kotlinx.coroutines.t0;
import kotlinx.coroutines.z0;
import lh.l;

/* JADX INFO: loaded from: classes.dex */
public final class LoadFileRepo extends BaseLoadFileRepo {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final a f404m = new a();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static volatile LoadFileRepo f405n;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Context f406h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final List<d> f407i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final List<d> f408j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Boolean f409k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public z0 f410l;

    public static final class a {
        public final LoadFileRepo a(Context context) {
            f.f(context, b.t("F28MdDd4dA==", "OstbR9wc"));
            LoadFileRepo loadFileRepo = LoadFileRepo.f405n;
            if (loadFileRepo == null) {
                synchronized (this) {
                    loadFileRepo = LoadFileRepo.f405n;
                    if (loadFileRepo == null) {
                        Context applicationContext = context.getApplicationContext();
                        f.e(applicationContext, b.t("EW8AdAB4Li4xcAhsOmMJdFpvXEMsbjllK3Q=", "SM73bHiE"));
                        loadFileRepo = new LoadFileRepo(applicationContext);
                        LoadFileRepo.f405n = loadFileRepo;
                    }
                }
            }
            return loadFileRepo;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoadFileRepo(Context context) {
        super(context);
        b.t("E3AebAxjO3Q5bxZDPG4cZUt0", "l0PLdvPj");
        this.f406h = context;
        this.f407i = Collections.synchronizedList(new ArrayList());
        this.f408j = Collections.synchronizedList(new ArrayList());
    }

    /* JADX WARN: Code duplicated, block: B:21:0x003d A[Catch: all -> 0x00a3, TryCatch #0 {all -> 0x00a3, blocks: (B:11:0x0013, B:14:0x001b, B:16:0x001e, B:19:0x0028, B:21:0x003d, B:22:0x004b, B:23:0x004e, B:24:0x0056, B:26:0x005d, B:29:0x006a, B:31:0x006e, B:33:0x0072, B:36:0x007a, B:38:0x008f, B:39:0x0097, B:41:0x009d), top: B:46:0x0011 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x008f A[Catch: all -> 0x00a3, TryCatch #0 {all -> 0x00a3, blocks: (B:11:0x0013, B:14:0x001b, B:16:0x001e, B:19:0x0028, B:21:0x003d, B:22:0x004b, B:23:0x004e, B:24:0x0056, B:26:0x005d, B:29:0x006a, B:31:0x006e, B:33:0x0072, B:36:0x007a, B:38:0x008f, B:39:0x0097, B:41:0x009d), top: B:46:0x0011 }] */
    public static void F(LoadFileRepo loadFileRepo, File file, ArrayList arrayList, String str, int i10) {
        boolean z10 = (i10 & 4) != 0;
        if ((i10 & 8) != 0) {
            str = null;
        }
        loadFileRepo.getClass();
        try {
            if (!z10) {
                File[] fileArrListFiles = file.listFiles();
                if (fileArrListFiles == null) {
                    return;
                }
                for (File file2 : fileArrListFiles) {
                    if (file2.isFile()) {
                        if (str != null) {
                            String path = file2.getPath();
                            f.e(path, b.t("AmkhZUpwLHRo", "zzkrxtLy"));
                            if (!j.c0(path, str)) {
                                b.t("NmlbZQ==", "UZP767OX");
                                arrayList.add(d.a.a(file2));
                            }
                        } else {
                            b.t("NmlbZQ==", "UZP767OX");
                            arrayList.add(d.a.a(file2));
                        }
                    }
                }
                return;
            }
            Stack stack = new Stack();
            stack.push(file);
            while (!stack.isEmpty()) {
                File[] fileArrListFiles2 = ((File) stack.pop()).listFiles();
                if (fileArrListFiles2 != null) {
                    for (File file3 : fileArrListFiles2) {
                        if (file3 != null) {
                            if (file3.isFile()) {
                                if (str != null) {
                                    String path2 = file3.getPath();
                                    f.e(path2, b.t("FGkCZUtwO3Ro", "lR2gTh5m"));
                                    if (!j.c0(path2, str)) {
                                        arrayList.add(d.a.a(file3));
                                    }
                                } else {
                                    arrayList.add(d.a.a(file3));
                                }
                            } else if (file3.isDirectory()) {
                                stack.push(file3);
                            }
                        }
                    }
                }
            }
        } catch (Throwable th2) {
            b.P(b.t("FWYcbGY=", "4xynb9iD"), th2);
        }
    }

    public final void A(List<d> list) {
        f.f(list, b.t("CmUoZCBlIWVEZQtpOGUHbwJlOkwrc3Q=", "cFtE22ye"));
        try {
            z0 z0Var = this.f410l;
            kotlinx.coroutines.scheduling.a aVar = a0.f13540b;
            LoadFileRepo$deleteFileList$1 loadFileRepo$deleteFileList$1 = new LoadFileRepo$deleteFileList$1(z0Var, this, list, null);
            CoroutineStart coroutineStart = CoroutineStart.DEFAULT;
            CoroutineContext coroutineContextA = CoroutineContextKt.a(EmptyCoroutineContext.INSTANCE, aVar, true);
            kotlinx.coroutines.scheduling.b bVar = a0.f13539a;
            if (coroutineContextA != bVar && coroutineContextA.get(kotlin.coroutines.d.a.f13502a) == null) {
                coroutineContextA = coroutineContextA.plus(bVar);
            }
            z0 s0Var = coroutineStart.isLazy() ? new s0(coroutineContextA, loadFileRepo$deleteFileList$1) : new z0(coroutineContextA, true);
            coroutineStart.invoke(loadFileRepo$deleteFileList$1, s0Var, s0Var);
            this.f410l = s0Var;
        } catch (Throwable th2) {
            b.P(b.t("XWY7ZBVs", "oH1IsipC"), th2);
        }
    }

    public final d B(String str) {
        d dVarRemove;
        f.f(str, b.t("CmlbZRdhN2g=", "4Vl7GCqR"));
        File file = new File(str);
        List<d> list = this.f407i;
        f.e(list, b.t("AmkhZSlvKWVcTCRzdA==", "pxQG63dh"));
        synchronized (list) {
            int size = this.f407i.size();
            int i10 = 0;
            while (true) {
                if (i10 >= size) {
                    dVarRemove = null;
                    break;
                }
                if (i10 < this.f407i.size() && this.f407i.get(i10) != null && f.a(this.f407i.get(i10).f10476g, file.getPath())) {
                    dVarRemove = this.f407i.remove(i10);
                    a0.a.v(b.t("FmUCIA==", "XHnKKiSR") + dVarRemove);
                    break;
                }
                i10++;
            }
            eh.d dVar = eh.d.f10775a;
        }
        return dVarRemove;
    }

    public final ArrayList<d> C() {
        ArrayList<d> arrayList;
        List<d> list = this.f407i;
        f.e(list, b.t("FGkCZShvPmU8TBFzdA==", "8tomc25h"));
        synchronized (list) {
            arrayList = new ArrayList<>(this.f407i.size());
            arrayList.addAll(this.f407i);
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:104:0x009a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:107:0x0041 A[SYNTHETIC] */
    public final d D(Context context, String str, Uri uri) {
        boolean z10;
        String absolutePath;
        f.f(context, b.t("EW8AdAB4dA==", "ZNAEJr5W"));
        b.t("P2leZWxyaQ==", "XyY29ApZ");
        String strD = s4.b.d(context, uri, "_display_name");
        if (strD == null || strD.length() == 0) {
            return E(str);
        }
        ArrayList<d> arrayListC = C();
        ArrayList<d> arrayList = new ArrayList();
        for (d dVar : arrayListC) {
            if (f.a(dVar.f10475f, strD)) {
                if (f.a(dVar.f10476g, str)) {
                    return dVar;
                }
                String filePath = dVar.f10476g;
                f.f(filePath, "filePath");
                try {
                    String absolutePath2 = context.getFilesDir().getAbsolutePath();
                    f.e(absolutePath2, "context.filesDir.absolutePath");
                    if (!i.b0(filePath, absolutePath2)) {
                        File externalFilesDir = context.getExternalFilesDir(null);
                        if (!((externalFilesDir == null || (absolutePath = externalFilesDir.getAbsolutePath()) == null || !i.b0(filePath, absolutePath)) ? false : true)) {
                            z10 = false;
                        }
                        if (!z10) {
                            arrayList.add(dVar);
                        }
                    }
                    z10 = true;
                } catch (Throwable th2) {
                    th2.printStackTrace();
                }
                if (!z10) {
                    arrayList.add(dVar);
                }
            }
        }
        long jC = s4.b.c(context, uri, "last_modified", 0L);
        long jC2 = s4.b.c(context, uri, "_size", 0L);
        for (d dVar2 : arrayList) {
            if (dVar2.f10474e == jC && dVar2.f10477h == jC2) {
                return dVar2;
            }
        }
        if (arrayList.size() == 1 && ((d) fh.f.a0(arrayList)).f10477h == jC2) {
            return (d) fh.f.a0(arrayList);
        }
        String string = uri.toString();
        f.e(string, b.t("FGkCZTByMy4kbyt0IWkGZxsp", "avJSJxqH"));
        if (i.b0(string, b.t("O29adCNuBTofLylvPi5GaDt0BGEAcBhwNG8daSJlcg==", "z8X4Fqwd"))) {
            String strT = b.t("EW8DLhJoO3QjYQhw", "gcjm5ALA");
            for (d dVar3 : arrayList) {
                if (dVar3.f10477h == jC2 && j.c0(dVar3.f10476g, strT)) {
                    return dVar3;
                }
            }
            String strT2 = b.t("QldaYRJzA3BALw==", "9bm2fBov");
            for (d dVar4 : arrayList) {
                if (dVar4.f10477h == jC2 && j.c0(dVar4.f10476g, strT2)) {
                    return dVar4;
                }
            }
        } else {
            String string2 = uri.toString();
            f.e(string2, b.t("FGkCZTByMy4kbyt0IWkGZxsp", "iqD5O3oJ"));
            if (i.b0(string2, b.t("EW8AdABuLjp/LxdyNC4cZV9lVXIibWNtM3MgZR9nFXJccBxvE2k+ZXI=", "VSqpNvXs"))) {
                String strT3 = b.t("XVQLbABnKGE9Lw==", "jdaSdFeW");
                for (d dVar5 : arrayList) {
                    if (dVar5.f10477h == jC2 && j.c0(dVar5.f10476g, strT3)) {
                        return dVar5;
                    }
                }
            }
        }
        if (!(str == null || str.length() == 0)) {
            String parent = new File(str).getParent();
            if (parent == null) {
                parent = "";
            }
            String path = new File(parent, strD).getPath();
            for (d dVar6 : arrayList) {
                if (f.a(dVar6.f10476g, path)) {
                    return dVar6;
                }
            }
        }
        return null;
    }

    public final d E(String str) {
        if (str == null) {
            return null;
        }
        for (d dVar : C()) {
            if (f.a(dVar.f10476g, str)) {
                return dVar;
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object G(ArrayList<d> arrayList, c<? super eh.d> cVar) {
        LoadFileRepo$saveCacheFolderList$1 loadFileRepo$saveCacheFolderList$1;
        ArrayList arrayList2;
        int iIntValue;
        String parent;
        int i10;
        if (cVar instanceof LoadFileRepo$saveCacheFolderList$1) {
            loadFileRepo$saveCacheFolderList$1 = (LoadFileRepo$saveCacheFolderList$1) cVar;
            int i11 = loadFileRepo$saveCacheFolderList$1.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                loadFileRepo$saveCacheFolderList$1.label = i11 - Integer.MIN_VALUE;
            } else {
                loadFileRepo$saveCacheFolderList$1 = new LoadFileRepo$saveCacheFolderList$1(this, cVar);
            }
        } else {
            loadFileRepo$saveCacheFolderList$1 = new LoadFileRepo$saveCacheFolderList$1(this, cVar);
        }
        Object obj = loadFileRepo$saveCacheFolderList$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i12 = loadFileRepo$saveCacheFolderList$1.label;
        if (i12 == 0) {
            rb.a.n0(obj);
            HashMap map = new HashMap();
            Iterator<d> it = arrayList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                d next = it.next();
                if ((next != null && ((i10 = next.f10471a) == 1 || i10 == 2 || i10 == 3 || i10 == 4 || i10 == 5 || i10 == 7)) && (parent = next.i().getParent()) != null) {
                    Integer num = (Integer) map.get(parent);
                    map.put(parent, new Integer((num != null ? num.intValue() : 0) + 1));
                }
            }
            ArrayList<String> arrayList3 = new ArrayList(map.keySet());
            ArrayList arrayList4 = new ArrayList(arrayList3.size());
            for (String str : arrayList3) {
                e0.b bVar = new e0.b(0);
                if (str != null) {
                    bVar.f10456b = str;
                    Integer num2 = (Integer) map.get(str);
                    if (num2 == null) {
                        iIntValue = 0;
                    } else {
                        b.t("AGk/SAVzJU1RcBZwNXIvbhJQN3QqXVM/eSAw", "IfxhCMnB");
                        iIntValue = num2.intValue();
                    }
                    bVar.f10457c = iIntValue;
                }
                arrayList4.add(bVar);
            }
            DBDataRepo dBDataRepoA = DBDataRepo.f1654l.a(this.f406h);
            loadFileRepo$saveCacheFolderList$1.L$0 = arrayList4;
            loadFileRepo$saveCacheFolderList$1.label = 1;
            if (dBDataRepoA.u(arrayList4, loadFileRepo$saveCacheFolderList$1) == coroutineSingletons) {
                return coroutineSingletons;
            }
            arrayList2 = arrayList4;
        } else {
            if (i12 != 1) {
                throw new IllegalStateException(b.t("EWECbEV0NSB3ch1zJm0NJxNiV2YsciggEmkHdgBrECdSdwd0DSA5byJvDXQ6bmU=", "5iouh2xf"));
            }
            arrayList2 = (ArrayList) loadFileRepo$saveCacheFolderList$1.L$0;
            rb.a.n0(obj);
        }
        a0.a.v(b.t("AGE2aDwgIWlCIClvJm5FIGcg", "u3cUYEc9") + arrayList2.size());
        return eh.d.f10775a;
    }

    @Override // n0.b
    public final void a(String str) {
        b.t("FGkCZTVhLmg=", "BLwLQ72a");
        a0.a.v(b.t("BWEaYw1pNGdwbxZGOmwNRFZsV3QmIA==", "Z9I6HSfx").concat(str));
        try {
            z0 z0Var = this.f410l;
            kotlinx.coroutines.scheduling.a aVar = a0.f13540b;
            LoadFileRepo$onFileDelete$1 loadFileRepo$onFileDelete$1 = new LoadFileRepo$onFileDelete$1(z0Var, this, str, null);
            CoroutineStart coroutineStart = CoroutineStart.DEFAULT;
            CoroutineContext coroutineContextA = CoroutineContextKt.a(EmptyCoroutineContext.INSTANCE, aVar, true);
            kotlinx.coroutines.scheduling.b bVar = a0.f13539a;
            if (coroutineContextA != bVar && coroutineContextA.get(kotlin.coroutines.d.a.f13502a) == null) {
                coroutineContextA = coroutineContextA.plus(bVar);
            }
            z0 s0Var = coroutineStart.isLazy() ? new s0(coroutineContextA, loadFileRepo$onFileDelete$1) : new z0(coroutineContextA, true);
            coroutineStart.invoke(loadFileRepo$onFileDelete$1, s0Var, s0Var);
            this.f410l = s0Var;
        } catch (Throwable th2) {
            b.P(b.t("CGY/bwJk", "3nJfyMOQ"), th2);
        }
    }

    @Override // n0.b
    public final void b(File file) {
        b.t("FGkCZSFpcg==", "CAVVaCaB");
    }

    @Override // n0.b
    public final void c(String str) {
        b.t("FGkCZTVhLmg=", "TacdiJXl");
        a0.a.v(b.t("E2E5YwxpI2cQbyNGPWwvQxRlN3QnIA==", "GdBYldf3").concat(str));
        try {
            z0 z0Var = this.f410l;
            kotlinx.coroutines.scheduling.a aVar = a0.f13540b;
            LoadFileRepo$onFileCreate$1 loadFileRepo$onFileCreate$1 = new LoadFileRepo$onFileCreate$1(z0Var, str, this, null);
            CoroutineStart coroutineStart = CoroutineStart.DEFAULT;
            CoroutineContext coroutineContextA = CoroutineContextKt.a(EmptyCoroutineContext.INSTANCE, aVar, true);
            kotlinx.coroutines.scheduling.b bVar = a0.f13539a;
            if (coroutineContextA != bVar && coroutineContextA.get(kotlin.coroutines.d.a.f13502a) == null) {
                coroutineContextA = coroutineContextA.plus(bVar);
            }
            z0 s0Var = coroutineStart.isLazy() ? new s0(coroutineContextA, loadFileRepo$onFileCreate$1) : new z0(coroutineContextA, true);
            coroutineStart.invoke(loadFileRepo$onFileCreate$1, s0Var, s0Var);
            this.f410l = s0Var;
        } catch (Throwable th2) {
            b.P(b.t("OGYxbwJj", "tZTCd9yX"), th2);
        }
    }

    @Override // n0.b
    public final void d(String str) {
        b.t("AmkhZTRhOWg=", "DvziLQrs");
        a0.a.v(b.t("P2EkYwFpHWcQbyRGOmxUQzJhGWcVZCA=", "NHHPisOO").concat(str));
        try {
            z0 z0Var = this.f410l;
            kotlinx.coroutines.scheduling.a aVar = a0.f13540b;
            LoadFileRepo$onFileChanged$1 loadFileRepo$onFileChanged$1 = new LoadFileRepo$onFileChanged$1(z0Var, str, this, null);
            CoroutineStart coroutineStart = CoroutineStart.DEFAULT;
            CoroutineContext coroutineContextA = CoroutineContextKt.a(EmptyCoroutineContext.INSTANCE, aVar, true);
            kotlinx.coroutines.scheduling.b bVar = a0.f13539a;
            if (coroutineContextA != bVar && coroutineContextA.get(kotlin.coroutines.d.a.f13502a) == null) {
                coroutineContextA = coroutineContextA.plus(bVar);
            }
            z0 s0Var = coroutineStart.isLazy() ? new s0(coroutineContextA, loadFileRepo$onFileChanged$1) : new z0(coroutineContextA, true);
            coroutineStart.invoke(loadFileRepo$onFileChanged$1, s0Var, s0Var);
            this.f410l = s0Var;
        } catch (Throwable th2) {
            b.P(b.t("CGY/bwJ1", "UimXFJGu"), th2);
        }
    }

    @Override // androidx.appcompat.app.lf.BaseLoadFileRepo
    public final boolean l() {
        String strT = b.t("FGkCZShvPmU8TBFzdA==", "50DGkYNV");
        List<d> list = this.f407i;
        f.e(list, strT);
        return !list.isEmpty();
    }

    /* JADX WARN: Code duplicated, block: B:152:0x02b3  */
    /* JADX WARN: Code duplicated, block: B:153:0x02b4 A[Catch: all -> 0x02f8, TryCatch #0 {all -> 0x02f8, blocks: (B:16:0x0039, B:165:0x02f4, B:21:0x0054, B:161:0x02e4, B:24:0x0061, B:158:0x02d3, B:27:0x0070, B:150:0x0287, B:154:0x02b7, B:153:0x02b4, B:48:0x00e9, B:52:0x0101, B:54:0x0118, B:60:0x0124, B:63:0x012d, B:69:0x0139, B:71:0x0141, B:85:0x0176, B:87:0x0187, B:89:0x018f, B:94:0x019a, B:96:0x01a3, B:101:0x01ae, B:102:0x01b5, B:103:0x01b9, B:105:0x01bf, B:123:0x01e1, B:108:0x01c8, B:124:0x01fc, B:125:0x020e, B:127:0x0214, B:128:0x021f, B:130:0x0225, B:134:0x0239, B:135:0x023d, B:137:0x0244, B:138:0x0247, B:139:0x0254, B:141:0x025f, B:142:0x0260, B:146:0x0268, B:169:0x02fb, B:170:0x02fc, B:84:0x016f, B:83:0x016c, B:51:0x00ff, B:140:0x0255, B:73:0x014d, B:75:0x0153, B:76:0x015b, B:78:0x0161, B:79:0x0164), top: B:174:0x0029, inners: #1, #2 }] */
    /* JADX WARN: Code duplicated, block: B:156:0x02d1 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:157:0x02d2  */
    /* JADX WARN: Code duplicated, block: B:163:0x02f2 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:164:0x02f3  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    @Override // androidx.appcompat.app.lf.BaseLoadFileRepo
    public final Object o(c<? super eh.d> cVar) {
        LoadFileRepo$onBackLoadAllData$1 loadFileRepo$onBackLoadAllData$1;
        long jCurrentTimeMillis;
        ArrayList<d> arrayList;
        File filesDir;
        LoadFileRepo loadFileRepo;
        int i10;
        long jCurrentTimeMillis2;
        long j10;
        LoadFileRepo loadFileRepo2;
        ArrayList<d> arrayList2;
        if (cVar instanceof LoadFileRepo$onBackLoadAllData$1) {
            loadFileRepo$onBackLoadAllData$1 = (LoadFileRepo$onBackLoadAllData$1) cVar;
            int i11 = loadFileRepo$onBackLoadAllData$1.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                loadFileRepo$onBackLoadAllData$1.label = i11 - Integer.MIN_VALUE;
            } else {
                loadFileRepo$onBackLoadAllData$1 = new LoadFileRepo$onBackLoadAllData$1(this, cVar);
            }
        } else {
            loadFileRepo$onBackLoadAllData$1 = new LoadFileRepo$onBackLoadAllData$1(this, cVar);
        }
        Object obj = loadFileRepo$onBackLoadAllData$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i12 = loadFileRepo$onBackLoadAllData$1.label;
        boolean z10 = true;
        try {
            if (i12 != 0) {
                if (i12 == 1) {
                    rb.a.n0(obj);
                    return eh.d.f10775a;
                }
                if (i12 == 2) {
                    long j11 = loadFileRepo$onBackLoadAllData$1.J$0;
                    ArrayList<d> arrayList3 = (ArrayList) loadFileRepo$onBackLoadAllData$1.L$1;
                    loadFileRepo = (LoadFileRepo) loadFileRepo$onBackLoadAllData$1.L$0;
                    rb.a.n0(obj);
                    jCurrentTimeMillis = j11;
                    arrayList = arrayList3;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(b.t("IG8oZFNiJmNbTCVhN0FdbB5hA2FdLVpvJ2QtaSplPmkiaTpoDGRrIFxvK2RzZlhsP3NXcxl6UyB7IA==", "CILIiGqH"));
                    sb2.append(arrayList.size());
                    sb2.append(b.t("SCAubxd0YHRZbSg6IA==", "AAo1r2Ey"));
                    jCurrentTimeMillis2 = System.currentTimeMillis();
                    j10 = rb.a.f15849z;
                    if (jCurrentTimeMillis2 > j10) {
                        jCurrentTimeMillis2 = 1 + j10;
                    }
                    rb.a.f15849z = jCurrentTimeMillis2;
                    sb2.append(jCurrentTimeMillis2 - jCurrentTimeMillis);
                    a0.a.v(sb2.toString());
                    loadFileRepo$onBackLoadAllData$1.L$0 = loadFileRepo;
                    loadFileRepo$onBackLoadAllData$1.L$1 = arrayList;
                    loadFileRepo$onBackLoadAllData$1.label = 3;
                    if (loadFileRepo.m(loadFileRepo$onBackLoadAllData$1) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    loadFileRepo2 = loadFileRepo;
                } else if (i12 == 3) {
                    arrayList = (ArrayList) loadFileRepo$onBackLoadAllData$1.L$1;
                    loadFileRepo2 = (LoadFileRepo) loadFileRepo$onBackLoadAllData$1.L$0;
                    rb.a.n0(obj);
                } else if (i12 == 4) {
                    arrayList = (ArrayList) loadFileRepo$onBackLoadAllData$1.L$1;
                    loadFileRepo2 = (LoadFileRepo) loadFileRepo$onBackLoadAllData$1.L$0;
                    rb.a.n0(obj);
                    loadFileRepo$onBackLoadAllData$1.L$0 = arrayList;
                    loadFileRepo$onBackLoadAllData$1.L$1 = null;
                    loadFileRepo$onBackLoadAllData$1.label = 5;
                    if (loadFileRepo2.G(arrayList, loadFileRepo$onBackLoadAllData$1) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    arrayList2 = arrayList;
                } else {
                    if (i12 != 5) {
                        throw new IllegalStateException(b.t("B2EhbER0IiAXcihzIW0vJ0ZiM2YtchYgYmk4diprJCdEdyR0DCAub0JvOHQ9bmU=", "xMGXEVEA"));
                    }
                    arrayList2 = (ArrayList) loadFileRepo$onBackLoadAllData$1.L$0;
                    rb.a.n0(obj);
                }
                arrayList2.clear();
                return eh.d.f10775a;
            }
            rb.a.n0(obj);
            Boolean bool = this.f409k;
            Boolean bool2 = Boolean.TRUE;
            if (f.a(bool, bool2)) {
                return eh.d.f10775a;
            }
            long jCurrentTimeMillis3 = System.currentTimeMillis();
            long j12 = rb.a.f15849z;
            if (jCurrentTimeMillis3 <= j12) {
                jCurrentTimeMillis3 = j12 + 1;
            }
            rb.a.f15849z = jCurrentTimeMillis3;
            Context context = this.f406h;
            f.f(context, "context");
            if (Math.abs(jCurrentTimeMillis3 - com.drojian.pdfscanner.baselib.utils.d.f5680b.a(context).c(0L, "pl_llft")) < 5000) {
                List<d> list = this.f407i;
                f.e(list, b.t("FGkCZShvPmU8TBFzdA==", "L10jETdm"));
                if (!list.isEmpty()) {
                    a0.a.v(b.t("Hm8PZF9iO2M7TBdhN0EEbHdhRmFuLSRuETU3LUluLSAcZQtkRXQ1IDxvGWRzYQRs", "1DdBJMS1"));
                    loadFileRepo$onBackLoadAllData$1.label = 1;
                    if (m(loadFileRepo$onBackLoadAllData$1) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    return eh.d.f10775a;
                }
            }
            this.f409k = bool2;
            a0.a.v(b.t("Hm8PZF9iP2c5blh0PCAKYVBrfm8iZAxsNERUdGE=", "X5R9ODIE"));
            jCurrentTimeMillis = System.currentTimeMillis();
            long j13 = rb.a.f15849z;
            if (jCurrentTimeMillis <= j13) {
                jCurrentTimeMillis = j13 + 1;
            }
            rb.a.f15849z = jCurrentTimeMillis;
            arrayList = new ArrayList<>();
            String path = Environment.getExternalStorageDirectory().getPath();
            String strT = m.T(this.f406h);
            File file = !(path == null || path.length() == 0) ? new File(path) : null;
            File file2 = !(strT == null || strT.length() == 0) ? new File(strT) : null;
            Context context2 = this.f406h;
            f.f(context2, "context");
            try {
                filesDir = context2.getExternalFilesDir(null);
                if (filesDir == null) {
                    filesDir = context2.getFilesDir();
                    f.e(filesDir, "context.filesDir");
                } else {
                    if (!filesDir.exists()) {
                        filesDir.mkdirs();
                    }
                    if (!filesDir.exists()) {
                        filesDir = context2.getFilesDir();
                        f.e(filesDir, "context.filesDir");
                    }
                }
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
            File file3 = new File(filesDir, b.t("U28Tcw==", "9w7pUxYM"));
            if (file3.exists()) {
                F(this, file3, arrayList, null, 12);
            }
            if (file != null && file.exists()) {
                F(this, file, arrayList, file3.getPath(), 4);
            }
            if (file2 != null && file2.exists()) {
                F(this, file2, arrayList, file3.getPath(), 4);
            }
            Iterator<d> it = arrayList.iterator();
            while (it.hasNext()) {
                d next = it.next();
                if ((next != null && ((i10 = next.f10471a) == 1 || i10 == 2 || i10 == 3 || i10 == 4 || i10 == 5 || i10 == 7)) && next != null) {
                    DBDataRepo.a aVar = DBDataRepo.f1654l;
                    next.f10472b = aVar.a(this.f406h).j(next);
                    next.f10473c = aVar.a(this.f406h).l(next);
                }
            }
            ArrayList<d> arrayList4 = new ArrayList(this.f408j);
            ArrayList arrayList5 = new ArrayList();
            for (d dVar : arrayList4) {
                Iterator<d> it2 = arrayList.iterator();
                boolean z11 = false;
                while (it2.hasNext()) {
                    if (f.a(dVar.f10476g, it2.next().f10476g)) {
                        z11 = true;
                    }
                }
                if (!z11) {
                    arrayList5.add(dVar);
                }
            }
            if (!arrayList5.isEmpty()) {
                arrayList.addAll(arrayList5);
            }
            List<d> list2 = this.f407i;
            f.e(list2, b.t("CmknZTxvCWVcTCNzdA==", "OVlKqmAq"));
            synchronized (list2) {
                this.f407i.clear();
                this.f407i.addAll(arrayList);
            }
            if (arrayList.isEmpty()) {
                z10 = false;
            }
            this.f1701f.set(z10);
            kotlinx.coroutines.scheduling.b bVar = a0.f13539a;
            t0 t0Var = kotlinx.coroutines.internal.i.f13595a;
            LoadFileRepo$onBackLoadAllData$4 loadFileRepo$onBackLoadAllData$4 = new LoadFileRepo$onBackLoadAllData$4(this, null);
            loadFileRepo$onBackLoadAllData$1.L$0 = this;
            loadFileRepo$onBackLoadAllData$1.L$1 = arrayList;
            loadFileRepo$onBackLoadAllData$1.J$0 = jCurrentTimeMillis;
            loadFileRepo$onBackLoadAllData$1.label = 2;
            if (b.W(t0Var, loadFileRepo$onBackLoadAllData$4, loadFileRepo$onBackLoadAllData$1) == coroutineSingletons) {
                return coroutineSingletons;
            }
            loadFileRepo = this;
            StringBuilder sb3 = new StringBuilder();
            sb3.append(b.t("IG8oZFNiJmNbTCVhN0FdbB5hA2FdLVpvJ2QtaSplPmkiaTpoDGRrIFxvK2RzZlhsP3NXcxl6UyB7IA==", "CILIiGqH"));
            sb3.append(arrayList.size());
            sb3.append(b.t("SCAubxd0YHRZbSg6IA==", "AAo1r2Ey"));
            jCurrentTimeMillis2 = System.currentTimeMillis();
            j10 = rb.a.f15849z;
            if (jCurrentTimeMillis2 > j10) {
                jCurrentTimeMillis2 = 1 + j10;
            }
            rb.a.f15849z = jCurrentTimeMillis2;
            sb3.append(jCurrentTimeMillis2 - jCurrentTimeMillis);
            a0.a.v(sb3.toString());
            loadFileRepo$onBackLoadAllData$1.L$0 = loadFileRepo;
            loadFileRepo$onBackLoadAllData$1.L$1 = arrayList;
            loadFileRepo$onBackLoadAllData$1.label = 3;
            if (loadFileRepo.m(loadFileRepo$onBackLoadAllData$1) == coroutineSingletons) {
                return coroutineSingletons;
            }
            loadFileRepo2 = loadFileRepo;
            loadFileRepo2.f409k = Boolean.FALSE;
            loadFileRepo$onBackLoadAllData$1.L$0 = loadFileRepo2;
            loadFileRepo$onBackLoadAllData$1.L$1 = arrayList;
            loadFileRepo$onBackLoadAllData$1.label = 4;
            if (loadFileRepo2.v(arrayList, loadFileRepo$onBackLoadAllData$1) == coroutineSingletons) {
                return coroutineSingletons;
            }
            loadFileRepo$onBackLoadAllData$1.L$0 = arrayList;
            loadFileRepo$onBackLoadAllData$1.L$1 = null;
            loadFileRepo$onBackLoadAllData$1.label = 5;
            if (loadFileRepo2.G(arrayList, loadFileRepo$onBackLoadAllData$1) == coroutineSingletons) {
                return coroutineSingletons;
            }
            arrayList2 = arrayList;
            arrayList2.clear();
            return eh.d.f10775a;
        } catch (Throwable th3) {
            b.P(b.t("CGZy", "lL8QwswV"), th3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // androidx.appcompat.app.lf.BaseLoadFileRepo
    public final Object p(c<? super Boolean> cVar) {
        LoadFileRepo$onBackLoadCacheData$1 loadFileRepo$onBackLoadCacheData$1;
        LoadFileRepo loadFileRepo;
        long j10;
        int i10;
        if (cVar instanceof LoadFileRepo$onBackLoadCacheData$1) {
            loadFileRepo$onBackLoadCacheData$1 = (LoadFileRepo$onBackLoadCacheData$1) cVar;
            int i11 = loadFileRepo$onBackLoadCacheData$1.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                loadFileRepo$onBackLoadCacheData$1.label = i11 - Integer.MIN_VALUE;
            } else {
                loadFileRepo$onBackLoadCacheData$1 = new LoadFileRepo$onBackLoadCacheData$1(this, cVar);
            }
        } else {
            loadFileRepo$onBackLoadCacheData$1 = new LoadFileRepo$onBackLoadCacheData$1(this, cVar);
        }
        Object objE = loadFileRepo$onBackLoadCacheData$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i12 = loadFileRepo$onBackLoadCacheData$1.label;
        if (i12 == 0) {
            rb.a.n0(objE);
            a0.a.v(b.t("CG8sZF5iKGdZbm10OyAoYQVrGm8jZDBhCWhURDt0YQ==", "IbPhj1Zy"));
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j11 = rb.a.f15849z;
            if (jCurrentTimeMillis <= j11) {
                jCurrentTimeMillis = j11 + 1;
            }
            rb.a.f15849z = jCurrentTimeMillis;
            DBDataRepo dBDataRepoA = DBDataRepo.f1654l.a(this.f406h);
            loadFileRepo$onBackLoadCacheData$1.L$0 = this;
            loadFileRepo$onBackLoadCacheData$1.J$0 = jCurrentTimeMillis;
            loadFileRepo$onBackLoadCacheData$1.label = 1;
            objE = dBDataRepoA.e(loadFileRepo$onBackLoadCacheData$1);
            if (objE == coroutineSingletons) {
                return coroutineSingletons;
            }
            loadFileRepo = this;
            j10 = jCurrentTimeMillis;
        } else {
            if (i12 != 1) {
                throw new IllegalStateException(b.t("ImEZbBN0CiAXci9zJm1UJ3piEmYfclMgYWkFdilrHSdhdxx0WyAGb0JvP3Q6bmU=", "o9Au3ept"));
            }
            j10 = loadFileRepo$onBackLoadCacheData$1.J$0;
            loadFileRepo = (LoadFileRepo) loadFileRepo$onBackLoadCacheData$1.L$0;
            rb.a.n0(objE);
        }
        ArrayList<d> arrayList = (ArrayList) objE;
        for (d dVar : arrayList) {
            if ((dVar != null && ((i10 = dVar.f10471a) == 1 || i10 == 2 || i10 == 3 || i10 == 4 || i10 == 5 || i10 == 7)) && dVar != null) {
                DBDataRepo.a aVar = DBDataRepo.f1654l;
                dVar.f10472b = aVar.a(loadFileRepo.f406h).j(dVar);
                dVar.f10473c = aVar.a(loadFileRepo.f406h).l(dVar);
            }
        }
        List<d> list = loadFileRepo.f407i;
        f.e(list, b.t("A2k0ZQ5vNmVcTCNzdA==", "qqeXCRiI"));
        synchronized (list) {
            loadFileRepo.f407i.clear();
            loadFileRepo.f407i.addAll(arrayList);
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(b.t("Hm8PZF9iO2M7TBdhN0MJY1tldmE3YWAtFm8sZARpO2U0aQBpFmg/ZHwgFG8yZEhmWmxXc2NzJHofIHAg", "zMBWa7Bm"));
        sb2.append(arrayList.size());
        sb2.append(b.t("SCAzb0R0d3RZbS86IA==", "zbdP7ZCR"));
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        long j12 = rb.a.f15849z;
        if (jCurrentTimeMillis2 <= j12) {
            jCurrentTimeMillis2 = j12 + 1;
        }
        rb.a.f15849z = jCurrentTimeMillis2;
        sb2.append(jCurrentTimeMillis2 - j10);
        a0.a.v(sb2.toString());
        return Boolean.valueOf(!arrayList.isEmpty());
    }

    /* JADX WARN: Code duplicated, block: B:119:0x02ce  */
    /* JADX WARN: Code duplicated, block: B:122:0x036f  */
    /* JADX WARN: Code duplicated, block: B:125:0x0379  */
    /* JADX WARN: Code duplicated, block: B:127:0x0381  */
    /* JADX WARN: Code duplicated, block: B:128:0x0384  */
    /* JADX WARN: Code duplicated, block: B:140:0x0399  */
    /* JADX WARN: Code duplicated, block: B:148:0x03ce A[Catch: all -> 0x03d9, TryCatch #2 {, blocks: (B:146:0x03c6, B:148:0x03ce, B:149:0x03d3), top: B:162:0x03c6 }] */
    /* JADX WARN: Code duplicated, block: B:162:0x03c6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:181:0x039d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:184:0x0373 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:61:0x021b  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    @Override // androidx.appcompat.app.lf.BaseLoadFileRepo
    public final Object q(c<? super Boolean> cVar) {
        LoadFileRepo$onBackLoadMediaStore$1 loadFileRepo$onBackLoadMediaStore$1;
        LoadFileRepo loadFileRepo;
        long j10;
        String str;
        String str2;
        String str3;
        String str4;
        String strValueOf;
        String str5;
        String str6;
        List<d> list;
        int i10;
        boolean z10;
        int i11;
        int i12;
        String[] strArr;
        String str7;
        boolean z11;
        String string;
        if (cVar instanceof LoadFileRepo$onBackLoadMediaStore$1) {
            loadFileRepo$onBackLoadMediaStore$1 = (LoadFileRepo$onBackLoadMediaStore$1) cVar;
            int i13 = loadFileRepo$onBackLoadMediaStore$1.label;
            if ((i13 & Integer.MIN_VALUE) != 0) {
                loadFileRepo$onBackLoadMediaStore$1.label = i13 - Integer.MIN_VALUE;
            } else {
                loadFileRepo$onBackLoadMediaStore$1 = new LoadFileRepo$onBackLoadMediaStore$1(this, cVar);
            }
        } else {
            loadFileRepo$onBackLoadMediaStore$1 = new LoadFileRepo$onBackLoadMediaStore$1(this, cVar);
        }
        Object objE = loadFileRepo$onBackLoadMediaStore$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i14 = loadFileRepo$onBackLoadMediaStore$1.label;
        if (i14 == 0) {
            rb.a.n0(objE);
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j11 = rb.a.f15849z;
            if (jCurrentTimeMillis <= j11) {
                jCurrentTimeMillis = j11 + 1;
            }
            rb.a.f15849z = jCurrentTimeMillis;
            DBDataRepo dBDataRepoA = DBDataRepo.f1654l.a(this.f406h);
            loadFileRepo$onBackLoadMediaStore$1.L$0 = this;
            loadFileRepo$onBackLoadMediaStore$1.J$0 = jCurrentTimeMillis;
            loadFileRepo$onBackLoadMediaStore$1.label = 1;
            objE = dBDataRepoA.e(loadFileRepo$onBackLoadMediaStore$1);
            if (objE == coroutineSingletons) {
                return coroutineSingletons;
            }
            loadFileRepo = this;
            j10 = jCurrentTimeMillis;
        } else {
            if (i14 != 1) {
                throw new IllegalStateException(b.t("NWFVbFV0DSAXci9zJm1UJ3piEmYfclMgYWkFdilrHSd2d1B0HSABb0JvP3Q6bmU=", "ETV9ubZW"));
            }
            j10 = loadFileRepo$onBackLoadMediaStore$1.J$0;
            loadFileRepo = (LoadFileRepo) loadFileRepo$onBackLoadMediaStore$1.L$0;
            rb.a.n0(objE);
        }
        ArrayList arrayList = (ArrayList) objE;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(b.t("XW8oZHJEcyBBdS9yKjoRczN6EiA=", "xw1IH1ML"));
        sb2.append(arrayList.size());
        sb2.append(b.t("SCAubxd0YHRZbSggaSA=", "zgrhBbKf"));
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        long j12 = rb.a.f15849z;
        if (jCurrentTimeMillis2 <= j12) {
            jCurrentTimeMillis2 = j12 + 1;
        }
        rb.a.f15849z = jCurrentTimeMillis2;
        sb2.append(jCurrentTimeMillis2 - j10);
        sb2.append(b.t("SCAuYQdoKCBcaT50dGk5IA==", "MJMsYxLm"));
        if (arrayList.isEmpty()) {
            str = "U20KdBwsRmJVZyNuc3ReICljFm5QbVNkL2FLczJvCmU=";
            str2 = "9X6zef3s";
        } else {
            str = "Cm85IAFtPXRJLG11J2VqYwdjPmVuIB1vSG4AZREgRm9Ecy5hCiAgZVRpLCAndCVyZQ==";
            str2 = "fx3Cheu2";
        }
        sb2.append(b.t(str, str2));
        a0.a.v(sb2.toString());
        if (arrayList.isEmpty()) {
            a0.a.v(b.t("Hm8PZF9iP2c5blh0PCAbY1JuEm0mZCRhc3NHb0pl", "S38DyGsg"));
            boolean z12 = !com.drojian.pdfscanner.baselib.utils.d.f5680b.a(alldocumentreader.office.viewer.filereader.data.b.x.a(loadFileRepo.f406h).f380a).a(alldocumentreader.office.viewer.filereader.data.b.T, false);
            if (z12) {
                a.i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, b.t("EW8cZQ==", "Id9eM5o7"), a.i.j("AWMPbjpzLmEidA==", "QfFyaYKw", "B28jdAFuOVRJcGU=", "VNAPRLEl", "G3QLbSxk", "LJW00fLs"));
            }
            String[] strArr2 = alldocumentreader.office.viewer.filereader.data.loadfile.a.f411a;
            Context context = loadFileRepo.f406h;
            f.f(context, b.t("EW8AdAB4dA==", "mgLSlzKd"));
            String[] strArr3 = {b.t("LWQPdGE=", "X4xamJUF"), b.t("FmEaZTptNWQ5ZhFlZA==", "sMKRnOal"), b.t("NXMYemU=", "CEjqbb9i")};
            ArrayList arrayList2 = new ArrayList();
            alldocumentreader.office.viewer.filereader.data.loadfile.a.a(arrayList2, rb.a.f15835j);
            alldocumentreader.office.viewer.filereader.data.loadfile.a.a(arrayList2, rb.a.f15836k);
            alldocumentreader.office.viewer.filereader.data.loadfile.a.a(arrayList2, rb.a.f15837l);
            alldocumentreader.office.viewer.filereader.data.loadfile.a.a(arrayList2, rb.a.f15838m);
            alldocumentreader.office.viewer.filereader.data.loadfile.a.a(arrayList2, rb.a.f15839n);
            alldocumentreader.office.viewer.filereader.data.loadfile.a.a(arrayList2, rb.a.f15840o);
            String str8 = b.t("H2kDZTp0I3A1IDFOIA==", "5JqJlrvy") + fh.f.b0(arrayList2, null, b.t("KA==", "WzIkyMrr"), b.t("KQ==", "sRLRpHx0"), new l<String, CharSequence>() { // from class: alldocumentreader.office.viewer.filereader.data.loadfile.MediaStoreUtils$getMimeTypeArray$1
                @Override // lh.l
                public final CharSequence invoke(String str9) {
                    f.f(str9, b.t("DXQ=", "fBRups1p"));
                    return "'" + str9 + '\'';
                }
            }, 25) + b.t("REEDRERfPmlKZW0+dDA=", "rIrtkPrm");
            ArrayList<d> arrayList3 = new ArrayList();
            String strT = b.t("DWQbdGE=", "9DRzgFWG");
            String[] strArr4 = alldocumentreader.office.viewer.filereader.data.loadfile.a.f411a;
            int length = strArr4.length;
            int i15 = 0;
            while (i15 < length) {
                try {
                    i11 = i15;
                    i12 = length;
                    strArr = strArr4;
                    str7 = strT;
                    try {
                        Cursor cursorQuery = context.getContentResolver().query(MediaStore.Files.getContentUri(strArr4[i15]), strArr3, str8, null, null);
                        if (cursorQuery != null) {
                            while (cursorQuery.moveToNext()) {
                                try {
                                    int columnIndex = cursorQuery.getColumnIndex(str7);
                                    String str9 = "";
                                    if (columnIndex > -1 && (string = cursorQuery.getString(columnIndex)) != null) {
                                        b.t("IXUFcwhyQmdVdBl0IWlfZ3JwFnQYSVhkI3hCIHk6WCIi", "h7BwglEe");
                                        str9 = string;
                                    }
                                    File file = new File(str9);
                                    if (!file.exists() || file.length() <= 0) {
                                        z11 = false;
                                    } else if (kh.b.a0(file).length() > 0) {
                                        z11 = true;
                                    } else {
                                        z11 = false;
                                    }
                                    if (z11) {
                                        d dVarA = d.a.a(file);
                                        int i16 = dVarA.f10471a;
                                        if (i16 == 1 || i16 == 2 || i16 == 3 || i16 == 4 || i16 == 5 || i16 == 7) {
                                            arrayList3.add(dVarA);
                                        }
                                    }
                                } catch (Throwable th2) {
                                    try {
                                        throw th2;
                                    } catch (Throwable th3) {
                                        a0.a.o(cursorQuery, th2);
                                        throw th3;
                                    }
                                }
                            }
                            eh.d dVar = eh.d.f10775a;
                            a0.a.o(cursorQuery, null);
                        } else {
                            continue;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        b.P(b.t("H2UKaQRTLm8iZSdzMGFu", "oBom0QYP"), th);
                    }
                } catch (Throwable th5) {
                    th = th5;
                    i11 = i15;
                    i12 = length;
                    strArr = strArr4;
                    str7 = strT;
                }
                i15 = i11 + 1;
                strT = str7;
                length = i12;
                strArr4 = strArr;
            }
            long jCurrentTimeMillis3 = System.currentTimeMillis();
            long j13 = rb.a.f15849z;
            if (jCurrentTimeMillis3 <= j13) {
                jCurrentTimeMillis3 = 1 + j13;
            }
            rb.a.f15849z = jCurrentTimeMillis3;
            long j14 = jCurrentTimeMillis3 - j10;
            if (j14 < 2000) {
                str3 = "MQ==";
                str4 = "a51iO2yp";
            } else if (j14 < 5000) {
                str3 = "Mg==";
                str4 = "7JKdwgji";
            } else if (j14 < 10000) {
                str3 = "Mw==";
                str4 = "d8TJkjoB";
            } else {
                str3 = "NA==";
                str4 = "Facf9zwI";
            }
            String strT2 = b.t(str3, str4);
            int size = arrayList3.size();
            if (size < 50) {
                str5 = "MQ==";
                str6 = "fHm8MiDo";
            } else {
                if (size < 100) {
                    str5 = "Mg==";
                    str6 = "7dylrcBS";
                } else {
                    strValueOf = String.valueOf(((size - 1) / 100) + 2);
                }
                if (z12) {
                    a.i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, b.t("B28/ZQ==", "EMeLrBCJ"), a.i.j("F2MsbjtkIm5l", "3QjdWhzY", "B28jdAFuOVRJcGU=", "VNAPRLEl", "G3QLbSxk", "LJW00fLs"));
                    com.drojian.pdfscanner.baselib.utils.d.e(com.drojian.pdfscanner.baselib.utils.d.f5680b.a(alldocumentreader.office.viewer.filereader.data.b.x.a(loadFileRepo.f406h).f380a), alldocumentreader.office.viewer.filereader.data.b.T, true);
                }
                String strT3 = b.t("L29LZQ==", "XJL9tIdt");
                String str10 = b.t("AWMPbjphNmwPZBduNl8=", "84LYhatn") + strT2 + '_' + strValueOf;
                b.t("B28jdAFuOVRJcGU=", "VNAPRLEl");
                f.f(str10, b.t("G3QLbSxk", "LJW00fLs"));
                a.i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, strT3, str10);
                a0.a.v(b.t("CG8sZF5tKGRZYW1zIG84ZUZzNWEsIBVpL2kiaAtkRiAIbyxkRGYkbFVzbXM9ei8gWyA=", "VlbcAQnj") + size + b.t("SCAubxd0YHRZbSggaSA=", "Pm2s3rUy") + j14);
                if (!arrayList3.isEmpty()) {
                    for (d dVar2 : arrayList3) {
                        if (dVar2 == null) {
                            z10 = false;
                        } else {
                            i10 = dVar2.f10471a;
                            if (i10 == 1 && i10 != 2 && i10 != 3) {
                                if (i10 != 4 && i10 != 5 && i10 != 7) {
                                    z10 = false;
                                }
                            }
                        }
                        if (z10) {
                            DBDataRepo.a aVar = DBDataRepo.f1654l;
                            dVar2.f10472b = aVar.a(loadFileRepo.f406h).j(dVar2);
                            dVar2.f10473c = aVar.a(loadFileRepo.f406h).l(dVar2);
                        }
                    }
                    list = loadFileRepo.f407i;
                    f.e(list, b.t("AGkKZQVvCGVcTCNzdA==", "4zffHluM"));
                    synchronized (list) {
                        if (loadFileRepo.f407i.isEmpty()) {
                            loadFileRepo.f407i.addAll(arrayList3);
                        }
                        eh.d dVar3 = eh.d.f10775a;
                    }
                    return Boolean.TRUE;
                }
            }
            strValueOf = b.t(str5, str6);
            if (z12) {
                a.i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, b.t("B28/ZQ==", "EMeLrBCJ"), a.i.j("F2MsbjtkIm5l", "3QjdWhzY", "B28jdAFuOVRJcGU=", "VNAPRLEl", "G3QLbSxk", "LJW00fLs"));
                com.drojian.pdfscanner.baselib.utils.d.e(com.drojian.pdfscanner.baselib.utils.d.f5680b.a(alldocumentreader.office.viewer.filereader.data.b.x.a(loadFileRepo.f406h).f380a), alldocumentreader.office.viewer.filereader.data.b.T, true);
            }
            String strT4 = b.t("L29LZQ==", "XJL9tIdt");
            String str11 = b.t("AWMPbjphNmwPZBduNl8=", "84LYhatn") + strT2 + '_' + strValueOf;
            b.t("B28jdAFuOVRJcGU=", "VNAPRLEl");
            f.f(str11, b.t("G3QLbSxk", "LJW00fLs"));
            a.i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, strT4, str11);
            a0.a.v(b.t("CG8sZF5tKGRZYW1zIG84ZUZzNWEsIBVpL2kiaAtkRiAIbyxkRGYkbFVzbXM9ei8gWyA=", "VlbcAQnj") + size + b.t("SCAubxd0YHRZbSggaSA=", "Pm2s3rUy") + j14);
            if (!arrayList3.isEmpty()) {
                while (r1.hasNext()) {
                    if (dVar2 == null) {
                        z10 = false;
                    } else {
                        i10 = dVar2.f10471a;
                        z10 = i10 == 1 ? true : true;
                    }
                    if (z10) {
                        DBDataRepo.a aVar2 = DBDataRepo.f1654l;
                        dVar2.f10472b = aVar2.a(loadFileRepo.f406h).j(dVar2);
                        dVar2.f10473c = aVar2.a(loadFileRepo.f406h).l(dVar2);
                    }
                }
                list = loadFileRepo.f407i;
                f.e(list, b.t("AGkKZQVvCGVcTCNzdA==", "4zffHluM"));
                synchronized (list) {
                    if (loadFileRepo.f407i.isEmpty()) {
                        loadFileRepo.f407i.addAll(arrayList3);
                    }
                    eh.d dVar4 = eh.d.f10775a;
                    return Boolean.TRUE;
                }
            }
        }
        return Boolean.FALSE;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0072  */
    @Override // androidx.appcompat.app.lf.BaseLoadFileRepo
    public final Object r() {
        File filesDir;
        Boolean boolValueOf;
        boolean z10;
        Context context = this.f406h;
        f.f(context, "context");
        try {
            filesDir = context.getExternalFilesDir(null);
            if (filesDir == null) {
                filesDir = context.getFilesDir();
                f.e(filesDir, "context.filesDir");
            } else {
                if (!filesDir.exists()) {
                    filesDir.mkdirs();
                }
                if (!filesDir.exists()) {
                    filesDir = context.getFilesDir();
                    f.e(filesDir, "context.filesDir");
                }
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
        File file = new File(filesDir, b.t("AG8ucw==", "1Emd8ZLk"));
        ArrayList<d> arrayList = new ArrayList();
        F(this, file, arrayList, null, 12);
        for (d dVar : arrayList) {
            if (dVar == null) {
                z10 = false;
            } else {
                int i10 = dVar.f10471a;
                z10 = true;
                if (i10 != 1 && i10 != 2 && i10 != 3 && i10 != 4 && i10 != 5 && i10 != 7) {
                    z10 = false;
                }
            }
            if (z10 && dVar != null) {
                DBDataRepo.a aVar = DBDataRepo.f1654l;
                dVar.f10472b = aVar.a(this.f406h).j(dVar);
                dVar.f10473c = aVar.a(this.f406h).l(dVar);
            }
        }
        List<d> list = this.f407i;
        f.e(list, b.t("FGkCZShvPmU8TBFzdA==", "VpWOb7F5"));
        synchronized (list) {
            this.f407i.clear();
            boolValueOf = Boolean.valueOf(this.f407i.addAll(arrayList));
        }
        return boolValueOf == CoroutineSingletons.COROUTINE_SUSPENDED ? boolValueOf : eh.d.f10775a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:88:0x023a  */
    @Override // androidx.appcompat.app.lf.BaseLoadFileRepo
    public final Object s(c<? super eh.d> cVar) {
        LoadFileRepo$onBackPartRefresh$1 loadFileRepo$onBackPartRefresh$1;
        long j10;
        long jCurrentTimeMillis;
        ArrayList arrayList;
        LoadFileRepo loadFileRepo;
        String strT;
        ArrayList arrayList2;
        long j11;
        ArrayList arrayList3;
        long j12;
        boolean z10;
        long jCurrentTimeMillis2;
        long j13;
        if (cVar instanceof LoadFileRepo$onBackPartRefresh$1) {
            loadFileRepo$onBackPartRefresh$1 = (LoadFileRepo$onBackPartRefresh$1) cVar;
            int i10 = loadFileRepo$onBackPartRefresh$1.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                loadFileRepo$onBackPartRefresh$1.label = i10 - Integer.MIN_VALUE;
            } else {
                loadFileRepo$onBackPartRefresh$1 = new LoadFileRepo$onBackPartRefresh$1(this, cVar);
            }
        } else {
            loadFileRepo$onBackPartRefresh$1 = new LoadFileRepo$onBackPartRefresh$1(this, cVar);
        }
        Object objF = loadFileRepo$onBackPartRefresh$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = loadFileRepo$onBackPartRefresh$1.label;
        if (i11 != 0) {
            if (i11 == 1) {
                jCurrentTimeMillis = loadFileRepo$onBackPartRefresh$1.J$1;
                j10 = loadFileRepo$onBackPartRefresh$1.J$0;
                arrayList = (ArrayList) loadFileRepo$onBackPartRefresh$1.L$1;
                loadFileRepo = (LoadFileRepo) loadFileRepo$onBackPartRefresh$1.L$0;
                rb.a.n0(objF);
            } else {
                if (i11 != 2) {
                    throw new IllegalStateException(b.t("B2EhbER0IiAXcihzIW0vJ0ZiM2YtchYgf2kkdgtrASdEdyR0DCAub0JvOHQ9bmU=", "3TBBXJdd"));
                }
                j12 = loadFileRepo$onBackPartRefresh$1.J$0;
                arrayList3 = (ArrayList) loadFileRepo$onBackPartRefresh$1.L$0;
                rb.a.n0(objF);
            }
            arrayList2 = arrayList3;
            j11 = j12;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(b.t("CG8sZF5iLGNbID1hJnRqcgNmJGUxaFMtZmwEYShGOWwBRiRuDXMlZVQsbXUkZCt0AyAlaThlUz0g", "UvoUKkLP"));
            sb2.append(arrayList2.size());
            sb2.append(b.t("XiANbxZ0d3Q5bR06IA==", "C8SuC2LS"));
            jCurrentTimeMillis2 = System.currentTimeMillis();
            j13 = rb.a.f15849z;
            if (jCurrentTimeMillis2 <= j13) {
                jCurrentTimeMillis2 = 1 + j13;
            }
            rb.a.f15849z = jCurrentTimeMillis2;
            sb2.append(jCurrentTimeMillis2 - j11);
            strT = sb2.toString();
            a0.a.v(strT);
            return eh.d.f10775a;
        }
        rb.a.n0(objF);
        Context context = this.f406h;
        f.f(context, "context");
        com.drojian.pdfscanner.baselib.utils.d.a aVar = com.drojian.pdfscanner.baselib.utils.d.f5680b;
        long jC = aVar.a(context).c(0L, "pl_llft") - 50000;
        Context context2 = this.f406h;
        f.f(context2, "context");
        long jC2 = aVar.a(context2).c(0L, "pl_lplfbt");
        j10 = jC < jC2 ? jC2 : jC;
        long jCurrentTimeMillis3 = System.currentTimeMillis();
        long j14 = rb.a.f15849z;
        if (jCurrentTimeMillis3 <= j14) {
            jCurrentTimeMillis3 = j14 + 1;
        }
        rb.a.f15849z = jCurrentTimeMillis3;
        if (Math.abs(jCurrentTimeMillis3 - j10) < 5000) {
            strT = b.t("GG8kZFVwV3JEIDhlNXJUczIgHm5QNUUgam4EIChlHWRUdCogA29XZA==", "I2tEo69m");
        } else {
            Context context3 = this.f406h;
            long jCurrentTimeMillis4 = System.currentTimeMillis();
            long j15 = rb.a.f15849z;
            if (jCurrentTimeMillis4 <= j15) {
                jCurrentTimeMillis4 = j15 + 1;
            }
            rb.a.f15849z = jCurrentTimeMillis4;
            f.f(context3, "context");
            com.drojian.pdfscanner.baselib.utils.d.g(aVar.a(context3), "pl_lplfbt", jCurrentTimeMillis4);
            a0.a.v(b.t("CG8sZF5iKGdZbm10OyAoYQVrdnAjcgcgC2UIcg9zaA==", "Xp2Oynjk"));
            jCurrentTimeMillis = System.currentTimeMillis();
            long j16 = rb.a.f15849z;
            if (jCurrentTimeMillis <= j16) {
                jCurrentTimeMillis = j16 + 1;
            }
            rb.a.f15849z = jCurrentTimeMillis;
            arrayList = new ArrayList(this.f407i);
            DBDataRepo dBDataRepoA = DBDataRepo.f1654l.a(this.f406h);
            loadFileRepo$onBackPartRefresh$1.L$0 = this;
            loadFileRepo$onBackPartRefresh$1.L$1 = arrayList;
            loadFileRepo$onBackPartRefresh$1.J$0 = j10;
            loadFileRepo$onBackPartRefresh$1.J$1 = jCurrentTimeMillis;
            loadFileRepo$onBackPartRefresh$1.label = 1;
            objF = dBDataRepoA.f(loadFileRepo$onBackPartRefresh$1);
            if (objF == coroutineSingletons) {
                return coroutineSingletons;
            }
            loadFileRepo = this;
        }
        a0.a.v(strT);
        return eh.d.f10775a;
        ArrayList<d> arrayList4 = new ArrayList();
        Iterator it = ((List) objF).iterator();
        while (it.hasNext()) {
            File file = new File(((e0.b) it.next()).f10456b);
            if (file.exists() && file.isDirectory()) {
                F(loadFileRepo, file, arrayList4, null, 8);
            }
        }
        ArrayList<d> arrayList5 = new ArrayList();
        for (d dVar : arrayList4) {
            long j17 = jCurrentTimeMillis;
            if (dVar.f10474e > j10) {
                arrayList5.add(dVar);
            }
            jCurrentTimeMillis = j17;
        }
        long j18 = jCurrentTimeMillis;
        arrayList2 = new ArrayList();
        for (d dVar2 : arrayList5) {
            Iterator it2 = arrayList.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    z10 = false;
                    break;
                }
                d dVar3 = (d) it2.next();
                if (f.a(dVar2.f10476g, dVar3.f10476g)) {
                    if (dVar2.f10474e != dVar3.f10474e) {
                        b.t("CmUoZDFwKWFEZQtpOGUHbwJlbA==", "szWJxufW");
                        dVar3.a(dVar2);
                        DBDataRepo.a aVar2 = DBDataRepo.f1654l;
                        DBDataRepo dBDataRepoA2 = aVar2.a(loadFileRepo.f406h);
                        b.t("FGkCZShvPmVs", "EdH0DuZr");
                        dVar3.f10472b = dBDataRepoA2.j(dVar3);
                        dVar3.f10473c = aVar2.a(loadFileRepo.f406h).l(dVar3);
                    }
                    z10 = true;
                    break;
                }
            }
            if (!z10) {
                arrayList2.add(dVar2);
            }
        }
        if (!arrayList2.isEmpty()) {
            arrayList.addAll(arrayList2);
            List<d> list = loadFileRepo.f407i;
            f.e(list, b.t("AmkhZSlvKWVcTCRzdA==", "wofwkL34"));
            synchronized (list) {
                loadFileRepo.f407i.clear();
                loadFileRepo.f407i.addAll(arrayList);
            }
            loadFileRepo$onBackPartRefresh$1.L$0 = arrayList2;
            loadFileRepo$onBackPartRefresh$1.L$1 = null;
            loadFileRepo$onBackPartRefresh$1.J$0 = j18;
            loadFileRepo$onBackPartRefresh$1.label = 2;
            if (loadFileRepo.n(loadFileRepo$onBackPartRefresh$1) == coroutineSingletons) {
                return coroutineSingletons;
            }
            arrayList3 = arrayList2;
            j12 = j18;
            arrayList2 = arrayList3;
            j11 = j12;
        } else {
            j11 = j18;
        }
        StringBuilder sb3 = new StringBuilder();
        sb3.append(b.t("CG8sZF5iLGNbID1hJnRqcgNmJGUxaFMtZmwEYShGOWwBRiRuDXMlZVQsbXUkZCt0AyAlaThlUz0g", "UvoUKkLP"));
        sb3.append(arrayList2.size());
        sb3.append(b.t("XiANbxZ0d3Q5bR06IA==", "C8SuC2LS"));
        jCurrentTimeMillis2 = System.currentTimeMillis();
        j13 = rb.a.f15849z;
        if (jCurrentTimeMillis2 <= j13) {
            jCurrentTimeMillis2 = 1 + j13;
        }
        rb.a.f15849z = jCurrentTimeMillis2;
        sb3.append(jCurrentTimeMillis2 - j11);
        strT = sb3.toString();
        a0.a.v(strT);
        return eh.d.f10775a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object v(ArrayList<d> arrayList, c<? super Boolean> cVar) {
        LoadFileRepo$checkAndSave$1 loadFileRepo$checkAndSave$1;
        ArrayList arrayList2;
        ArrayList arrayList3;
        if (cVar instanceof LoadFileRepo$checkAndSave$1) {
            loadFileRepo$checkAndSave$1 = (LoadFileRepo$checkAndSave$1) cVar;
            int i10 = loadFileRepo$checkAndSave$1.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                loadFileRepo$checkAndSave$1.label = i10 - Integer.MIN_VALUE;
            } else {
                loadFileRepo$checkAndSave$1 = new LoadFileRepo$checkAndSave$1(this, cVar);
            }
        } else {
            loadFileRepo$checkAndSave$1 = new LoadFileRepo$checkAndSave$1(this, cVar);
        }
        Object obj = loadFileRepo$checkAndSave$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = loadFileRepo$checkAndSave$1.label;
        if (i11 == 0) {
            rb.a.n0(obj);
            arrayList2 = new ArrayList(arrayList.size());
            Iterator<T> it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add((d) it.next());
            }
            if (!arrayList2.isEmpty()) {
                DBDataRepo dBDataRepoA = DBDataRepo.f1654l.a(this.f406h);
                loadFileRepo$checkAndSave$1.L$0 = arrayList2;
                loadFileRepo$checkAndSave$1.label = 1;
                if (dBDataRepoA.t(arrayList2, loadFileRepo$checkAndSave$1) == coroutineSingletons) {
                    return coroutineSingletons;
                }
                arrayList3 = arrayList2;
            }
            return Boolean.valueOf(!arrayList2.isEmpty());
        }
        if (i11 != 1) {
            throw new IllegalStateException(b.t("B2EhbER0IiAXcihzIW0vJ0ZiM2YtchYgSmkWdllrCidEdyR0DCAub0JvOHQ9bmU=", "NTbEmx6o"));
        }
        arrayList3 = (ArrayList) loadFileRepo$checkAndSave$1.L$0;
        rb.a.n0(obj);
        arrayList2 = arrayList3;
        return Boolean.valueOf(!arrayList2.isEmpty());
    }

    public final void w(File file) {
        boolean z10;
        b.t("X2kqZQ==", "vL9FAgNh");
        List<d> list = this.f408j;
        f.e(list, b.t("B289eSJpIWV9byllOEwjc3Q=", "1c2uCLU1"));
        synchronized (list) {
            int size = this.f408j.size();
            z10 = false;
            for (int i10 = 0; i10 < size; i10++) {
                if (i10 < this.f408j.size() && this.f408j.get(i10) != null && f.a(this.f408j.get(i10).f10476g, file.getPath())) {
                    d dVarA = d.a.a(file);
                    d dVar = this.f408j.get(i10);
                    dVar.a(dVarA);
                    a0.a.v(b.t("BWEaYw1pNGdwaBlzc2UQaUB0EmMscDQg", "kHDCdJxa") + dVar);
                    z10 = true;
                    break;
                }
            }
            eh.d dVar2 = eh.d.f10775a;
        }
        if (z10) {
            return;
        }
        d dVarA2 = d.a.a(file);
        List<d> list2 = this.f408j;
        f.e(list2, b.t("EW8eeSNpNmUdbxxlP0wBc3Q=", "SvkAtT0F"));
        synchronized (list2) {
            this.f408j.add(dVarA2);
        }
    }

    public final d x(File file) {
        boolean z10;
        f.f(file, b.t("UWkkZQ==", "rV7HHhdB"));
        List<d> list = this.f407i;
        f.e(list, b.t("KWlbZQRvNGVcTCNzdA==", "ZRO7IP6B"));
        synchronized (list) {
            int size = this.f407i.size();
            z10 = false;
            for (int i10 = 0; i10 < size; i10++) {
                if (i10 < this.f407i.size() && this.f407i.get(i10) != null && f.a(this.f407i.get(i10).f10476g, file.getPath())) {
                    d dVarA = d.a.a(file);
                    d dVar = this.f407i.get(i10);
                    dVar.a(dVarA);
                    a0.a.v(b.t("E2E5YwxpI2cQaCxzdGUyaRV0IA==", "6M1Ppsop") + dVar);
                    z10 = true;
                    break;
                }
            }
            eh.d dVar2 = eh.d.f10775a;
        }
        if (z10) {
            return null;
        }
        d dVarA2 = d.a.a(file);
        DBDataRepo.a aVar = DBDataRepo.f1654l;
        dVarA2.f10472b = aVar.a(this.f406h).j(dVarA2);
        dVarA2.f10473c = aVar.a(this.f406h).l(dVarA2);
        List<d> list2 = this.f407i;
        f.e(list2, b.t("LGkOZTxvI2VcTCNzdA==", "DGJbqGsg"));
        synchronized (list2) {
            this.f407i.add(dVarA2);
        }
        a0.a.v(b.t("BWEaYw1pNGdwYRxkIA==", "LyXGmySE") + dVarA2);
        return dVarA2;
    }

    public final Object y(ArrayList arrayList, c cVar) {
        Object objW = b.W(a0.f13540b, new LoadFileRepo$createFilesList$2(arrayList, this, null), cVar);
        return objW == CoroutineSingletons.COROUTINE_SUSPENDED ? objW : eh.d.f10775a;
    }

    public final void z(String str) {
        d dVarRemove;
        b.t("FGkCZTVhLmg=", "BCgdrx5p");
        File file = new File(str);
        List<d> list = this.f408j;
        f.e(list, b.t("EW8eeSNpNmUdbxxlP0wBc3Q=", "PuS4Spde"));
        synchronized (list) {
            int size = this.f408j.size();
            int i10 = 0;
            while (true) {
                if (i10 >= size) {
                    dVarRemove = null;
                    break;
                }
                if (i10 < this.f408j.size() && this.f408j.get(i10) != null && f.a(this.f408j.get(i10).f10476g, file.getPath())) {
                    dVarRemove = this.f408j.remove(i10);
                    a0.a.v(b.t("LGUZIDRvQXkg", "jqHuW1Qt") + dVarRemove);
                    break;
                }
                i10++;
            }
            eh.d dVar = eh.d.f10775a;
        }
    }
}
