package androidx.appcompat.app.b;

import android.content.Context;
import androidx.appcompat.app.b.db.AppDatabase;
import d0.c;
import d0.e;
import d0.g;
import d0.i;
import d0.k;
import d0.m;
import e0.h;
import eh.d;
import fd.b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.jvm.internal.f;
import kotlinx.coroutines.CoroutineContextKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.a0;
import kotlinx.coroutines.s0;
import kotlinx.coroutines.t;
import kotlinx.coroutines.z0;
import lh.p;

/* JADX INFO: loaded from: classes.dex */
public final class DBDataRepo {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final a f1654l = new a();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static volatile DBDataRepo f1655m;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f1656a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final g f1657b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d0.a f1658c;
    public final c d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final m f1659e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final k f1660f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final i f1661g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ArrayList<e0.c> f1662h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ArrayList<e0.e> f1663i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ArrayList<h> f1664j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ArrayList<e0.g> f1665k;

    /* JADX INFO: renamed from: androidx.appcompat.app.b.DBDataRepo$1, reason: invalid class name */
    @gh.c(c = "androidx.appcompat.app.b.DBDataRepo$1", f = "DBDataRepo.kt", l = {}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends SuspendLambda implements p<t, kotlin.coroutines.c<? super d>, Object> {
        int label;

        public AnonymousClass1(kotlin.coroutines.c<? super AnonymousClass1> cVar) {
            super(2, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.c<d> create(Object obj, kotlin.coroutines.c<?> cVar) {
            return DBDataRepo.this.new AnonymousClass1(cVar);
        }

        @Override // lh.p
        public final Object invoke(t tVar, kotlin.coroutines.c<? super d> cVar) {
            return ((AnonymousClass1) create(tVar, cVar)).invokeSuspend(d.f10775a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            rb.a.n0(obj);
            try {
                DBDataRepo dBDataRepo = DBDataRepo.this;
                dBDataRepo.f1662h.addAll(dBDataRepo.f1656a.a());
                DBDataRepo dBDataRepo2 = DBDataRepo.this;
                dBDataRepo2.f1663i.addAll(dBDataRepo2.f1657b.a());
                DBDataRepo dBDataRepo3 = DBDataRepo.this;
                dBDataRepo3.f1664j.addAll(dBDataRepo3.f1659e.a());
                DBDataRepo dBDataRepo4 = DBDataRepo.this;
                dBDataRepo4.f1665k.addAll(dBDataRepo4.f1660f.a());
            } catch (Throwable th2) {
                b.P("fdri", th2);
            }
            return d.f10775a;
        }
    }

    public static final class a {
        public final DBDataRepo a(Context context) {
            f.f(context, "context");
            DBDataRepo dBDataRepo = DBDataRepo.f1655m;
            if (dBDataRepo == null) {
                synchronized (this) {
                    dBDataRepo = DBDataRepo.f1655m;
                    if (dBDataRepo == null) {
                        Context applicationContext = context.getApplicationContext();
                        f.e(applicationContext, "context.applicationContext");
                        dBDataRepo = new DBDataRepo(applicationContext);
                        DBDataRepo.f1655m = dBDataRepo;
                    }
                }
            }
            return dBDataRepo;
        }
    }

    public DBDataRepo(Context context) {
        AppDatabase.e eVar = AppDatabase.f1666k;
        this.f1656a = eVar.a(context).n();
        this.f1657b = eVar.a(context).o();
        this.f1658c = eVar.a(context).l();
        this.d = eVar.a(context).m();
        this.f1659e = eVar.a(context).r();
        this.f1660f = eVar.a(context).q();
        this.f1661g = eVar.a(context).p();
        this.f1662h = new ArrayList<>();
        this.f1663i = new ArrayList<>();
        this.f1664j = new ArrayList<>();
        this.f1665k = new ArrayList<>();
        kotlinx.coroutines.scheduling.a aVar = a0.f13540b;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(null);
        CoroutineStart coroutineStart = CoroutineStart.DEFAULT;
        CoroutineContext coroutineContextA = CoroutineContextKt.a(EmptyCoroutineContext.INSTANCE, aVar, true);
        kotlinx.coroutines.scheduling.b bVar = a0.f13539a;
        if (coroutineContextA != bVar && coroutineContextA.get(kotlin.coroutines.d.a.f13502a) == null) {
            coroutineContextA = coroutineContextA.plus(bVar);
        }
        CoroutineContext.a s0Var = coroutineStart.isLazy() ? new s0(coroutineContextA, anonymousClass1) : new z0(coroutineContextA, true);
        coroutineStart.invoke(anonymousClass1, s0Var, s0Var);
    }

    public final void a(e0.d fileModel) {
        f.f(fileModel, "fileModel");
        if (i(fileModel) != null) {
            return;
        }
        e0.c cVar = new e0.c(0);
        cVar.f10462b = fileModel.f10472b;
        cVar.f10463c = fileModel.f10473c;
        cVar.d = fileModel.f10474e;
        String str = fileModel.f10475f;
        f.f(str, "<set-?>");
        cVar.f10464e = str;
        String str2 = fileModel.f10476g;
        f.f(str2, "<set-?>");
        cVar.f10465f = str2;
        cVar.f10466g = fileModel.f10477h;
        this.f1662h.add(cVar);
        kotlinx.coroutines.scheduling.a aVar = a0.f13540b;
        DBDataRepo$addFavoriteFile$1 dBDataRepo$addFavoriteFile$1 = new DBDataRepo$addFavoriteFile$1(this, cVar, null);
        CoroutineStart coroutineStart = CoroutineStart.DEFAULT;
        CoroutineContext coroutineContextA = CoroutineContextKt.a(EmptyCoroutineContext.INSTANCE, aVar, true);
        kotlinx.coroutines.scheduling.b bVar = a0.f13539a;
        if (coroutineContextA != bVar && coroutineContextA.get(kotlin.coroutines.d.a.f13502a) == null) {
            coroutineContextA = coroutineContextA.plus(bVar);
        }
        z0 s0Var = coroutineStart.isLazy() ? new s0(coroutineContextA, dBDataRepo$addFavoriteFile$1) : new z0(coroutineContextA, true);
        coroutineStart.invoke(dBDataRepo$addFavoriteFile$1, s0Var, s0Var);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [T, e0.e] */
    /* JADX WARN: Type inference failed for: r1v2, types: [T, e0.e, java.lang.Object] */
    public final void b(e0.d fileModel) {
        f.f(fileModel, "fileModel");
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        ?? K = k(fileModel);
        ref$ObjectRef.element = K;
        if (K == 0) {
            ?? eVar = new e0.e(0);
            eVar.f10482b = fileModel.f10472b;
            eVar.f10483c = fileModel.f10473c;
            eVar.d = fileModel.f10474e;
            String str = fileModel.f10475f;
            f.f(str, "<set-?>");
            eVar.f10484e = str;
            String str2 = fileModel.f10476g;
            f.f(str2, "<set-?>");
            eVar.f10485f = str2;
            eVar.f10486g = fileModel.f10477h;
            ref$ObjectRef.element = eVar;
            this.f1663i.add((e0.e) eVar);
        } else {
            K.f10483c = fileModel.f10473c;
        }
        kotlinx.coroutines.scheduling.a aVar = a0.f13540b;
        DBDataRepo$addOrUpdateRecentFile$1 dBDataRepo$addOrUpdateRecentFile$1 = new DBDataRepo$addOrUpdateRecentFile$1(this, ref$ObjectRef, null);
        CoroutineStart coroutineStart = CoroutineStart.DEFAULT;
        CoroutineContext coroutineContextA = CoroutineContextKt.a(EmptyCoroutineContext.INSTANCE, aVar, true);
        kotlinx.coroutines.scheduling.b bVar = a0.f13539a;
        if (coroutineContextA != bVar && coroutineContextA.get(kotlin.coroutines.d.a.f13502a) == null) {
            coroutineContextA = coroutineContextA.plus(bVar);
        }
        CoroutineContext.a s0Var = coroutineStart.isLazy() ? new s0(coroutineContextA, dBDataRepo$addOrUpdateRecentFile$1) : new z0(coroutineContextA, true);
        coroutineStart.invoke(dBDataRepo$addOrUpdateRecentFile$1, s0Var, s0Var);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [T, e0.g] */
    /* JADX WARN: Type inference failed for: r1v8, types: [T, e0.g, java.lang.Object] */
    public final void c(int i10, String filePath) {
        f.f(filePath, "filePath");
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        ?? M = m(filePath);
        ref$ObjectRef.element = M;
        if (M == 0) {
            ?? gVar = new e0.g(0);
            gVar.f10507b = filePath;
            gVar.f10508c = i10;
            gVar.d = System.currentTimeMillis();
            ref$ObjectRef.element = gVar;
            this.f1665k.add((e0.g) gVar);
        } else {
            M.f10508c = i10;
            M.d = System.currentTimeMillis();
        }
        kotlinx.coroutines.scheduling.a aVar = a0.f13540b;
        DBDataRepo$addOrUpdateSavePageFileModel$2 dBDataRepo$addOrUpdateSavePageFileModel$2 = new DBDataRepo$addOrUpdateSavePageFileModel$2(this, ref$ObjectRef, null);
        CoroutineStart coroutineStart = CoroutineStart.DEFAULT;
        CoroutineContext coroutineContextA = CoroutineContextKt.a(EmptyCoroutineContext.INSTANCE, aVar, true);
        kotlinx.coroutines.scheduling.b bVar = a0.f13539a;
        if (coroutineContextA != bVar && coroutineContextA.get(kotlin.coroutines.d.a.f13502a) == null) {
            coroutineContextA = coroutineContextA.plus(bVar);
        }
        CoroutineContext.a s0Var = coroutineStart.isLazy() ? new s0(coroutineContextA, dBDataRepo$addOrUpdateSavePageFileModel$2) : new z0(coroutineContextA, true);
        coroutineStart.invoke(dBDataRepo$addOrUpdateSavePageFileModel$2, s0Var, s0Var);
    }

    public final void d(String path) {
        f.f(path, "path");
        h hVar = new h(0);
        hVar.f10514b = path;
        this.f1664j.add(hVar);
        kotlinx.coroutines.scheduling.a aVar = a0.f13540b;
        DBDataRepo$addUpLoadFilePath$1 dBDataRepo$addUpLoadFilePath$1 = new DBDataRepo$addUpLoadFilePath$1(this, hVar, null);
        CoroutineStart coroutineStart = CoroutineStart.DEFAULT;
        CoroutineContext coroutineContextA = CoroutineContextKt.a(EmptyCoroutineContext.INSTANCE, aVar, true);
        kotlinx.coroutines.scheduling.b bVar = a0.f13539a;
        if (coroutineContextA != bVar && coroutineContextA.get(kotlin.coroutines.d.a.f13502a) == null) {
            coroutineContextA = coroutineContextA.plus(bVar);
        }
        CoroutineContext.a s0Var = coroutineStart.isLazy() ? new s0(coroutineContextA, dBDataRepo$addUpLoadFilePath$1) : new z0(coroutineContextA, true);
        coroutineStart.invoke(dBDataRepo$addUpLoadFilePath$1, s0Var, s0Var);
    }

    public final Object e(ContinuationImpl continuationImpl) {
        return b.W(a0.f13540b, new DBDataRepo$getCacheFileList$2(this, null), continuationImpl);
    }

    public final Object f(kotlin.coroutines.c<? super List<e0.b>> cVar) {
        return b.W(a0.f13540b, new DBDataRepo$getCacheFolderList$2(this, null), cVar);
    }

    public final Object g(kotlin.coroutines.c<? super List<e0.d>> cVar) {
        return b.W(a0.f13540b, new DBDataRepo$getCacheRecycleBinList$2(this, null), cVar);
    }

    public final Object h(kotlin.coroutines.c<? super Integer> cVar) {
        return b.W(a0.f13540b, new DBDataRepo$getCacheRecycleBinListCount$2(this, null), cVar);
    }

    public final e0.c i(e0.d dVar) {
        int size = this.f1662h.size();
        for (int i10 = 0; i10 < size && i10 < this.f1662h.size(); i10++) {
            e0.c cVar = this.f1662h.get(i10);
            f.e(cVar, "favoriteFileModelList[index]");
            e0.c cVar2 = cVar;
            if (f.a(cVar2.f10464e, dVar.f10475f) && f.a(cVar2.f10465f, dVar.f10476g)) {
                return cVar2;
            }
        }
        return null;
    }

    public final long j(e0.d fileModel) {
        f.f(fileModel, "fileModel");
        e0.c cVarI = i(fileModel);
        if (cVarI != null) {
            return cVarI.f10462b;
        }
        return 0L;
    }

    public final e0.e k(e0.d dVar) {
        int size = this.f1663i.size();
        for (int i10 = 0; i10 < size && i10 < this.f1663i.size(); i10++) {
            e0.e eVar = this.f1663i.get(i10);
            f.e(eVar, "recentFileModelList[index]");
            e0.e eVar2 = eVar;
            if (f.a(eVar2.f10484e, dVar.f10475f) && f.a(eVar2.f10485f, dVar.f10476g)) {
                return eVar2;
            }
        }
        return null;
    }

    public final long l(e0.d dVar) {
        e0.e eVarK = k(dVar);
        if (eVarK != null) {
            return eVarK.f10483c;
        }
        return 0L;
    }

    public final e0.g m(String str) {
        int size = this.f1665k.size();
        for (int i10 = 0; i10 < size && i10 < this.f1665k.size(); i10++) {
            if (f.a(this.f1665k.get(i10).f10507b, str)) {
                return this.f1665k.get(i10);
            }
        }
        return null;
    }

    public final void n(e0.d fileModel) {
        f.f(fileModel, "fileModel");
        e0.c cVarI = i(fileModel);
        if (cVarI == null) {
            return;
        }
        this.f1662h.remove(cVarI);
        kotlinx.coroutines.scheduling.a aVar = a0.f13540b;
        DBDataRepo$removeFavoriteFile$1 dBDataRepo$removeFavoriteFile$1 = new DBDataRepo$removeFavoriteFile$1(this, cVarI, null);
        CoroutineStart coroutineStart = CoroutineStart.DEFAULT;
        CoroutineContext coroutineContextA = CoroutineContextKt.a(EmptyCoroutineContext.INSTANCE, aVar, true);
        kotlinx.coroutines.scheduling.b bVar = a0.f13539a;
        if (coroutineContextA != bVar && coroutineContextA.get(kotlin.coroutines.d.a.f13502a) == null) {
            coroutineContextA = coroutineContextA.plus(bVar);
        }
        CoroutineContext.a s0Var = coroutineStart.isLazy() ? new s0(coroutineContextA, dBDataRepo$removeFavoriteFile$1) : new z0(coroutineContextA, true);
        coroutineStart.invoke(dBDataRepo$removeFavoriteFile$1, s0Var, s0Var);
    }

    public final void o(List<e0.d> needDeleteFileModelList) {
        f.f(needDeleteFileModelList, "needDeleteFileModelList");
        ArrayList arrayList = new ArrayList();
        ArrayList<e0.c> arrayList2 = new ArrayList<>();
        Iterator<e0.c> it = this.f1662h.iterator();
        while (true) {
            boolean z10 = true;
            if (!it.hasNext()) {
                break;
            }
            e0.c next = it.next();
            Iterator<e0.d> it2 = needDeleteFileModelList.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    z10 = false;
                    break;
                } else {
                    if (f.a(next.f10465f, it2.next().f10476g)) {
                        arrayList.add(next);
                        break;
                    }
                }
            }
            if (!z10) {
                arrayList2.add(next);
            }
        }
        this.f1662h = arrayList2;
        kotlinx.coroutines.scheduling.a aVar = a0.f13540b;
        DBDataRepo$removeFavoriteFile$2 dBDataRepo$removeFavoriteFile$2 = new DBDataRepo$removeFavoriteFile$2(this, arrayList, null);
        CoroutineStart coroutineStart = CoroutineStart.DEFAULT;
        CoroutineContext coroutineContextA = CoroutineContextKt.a(EmptyCoroutineContext.INSTANCE, aVar, true);
        kotlinx.coroutines.scheduling.b bVar = a0.f13539a;
        if (coroutineContextA != bVar && coroutineContextA.get(kotlin.coroutines.d.a.f13502a) == null) {
            coroutineContextA = coroutineContextA.plus(bVar);
        }
        CoroutineContext.a s0Var = coroutineStart.isLazy() ? new s0(coroutineContextA, dBDataRepo$removeFavoriteFile$2) : new z0(coroutineContextA, true);
        coroutineStart.invoke(dBDataRepo$removeFavoriteFile$2, s0Var, s0Var);
    }

    public final void p(List<e0.d> recycleFileModels) {
        f.f(recycleFileModels, "recycleFileModels");
        i iVar = this.f1661g;
        ArrayList<e0.f> arrayListA = iVar.a();
        ArrayList arrayList = new ArrayList();
        for (e0.f fVar : arrayListA) {
            Iterator<e0.d> it = recycleFileModels.iterator();
            while (it.hasNext()) {
                if (f.a(fVar.d, it.next().f10476g)) {
                    arrayList.add(fVar);
                    break;
                }
            }
        }
        iVar.b(arrayList);
    }

    public final void q(List<e0.d> needDeleteFileModelList) {
        f.f(needDeleteFileModelList, "needDeleteFileModelList");
        ArrayList arrayList = new ArrayList();
        ArrayList<e0.e> arrayList2 = new ArrayList<>();
        Iterator<e0.e> it = this.f1663i.iterator();
        while (true) {
            boolean z10 = true;
            if (!it.hasNext()) {
                break;
            }
            e0.e next = it.next();
            Iterator<e0.d> it2 = needDeleteFileModelList.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    z10 = false;
                    break;
                } else {
                    if (f.a(next.f10485f, it2.next().f10476g)) {
                        arrayList.add(next);
                        break;
                    }
                }
            }
            if (!z10) {
                arrayList2.add(next);
            }
        }
        this.f1663i = arrayList2;
        kotlinx.coroutines.scheduling.a aVar = a0.f13540b;
        DBDataRepo$removeRecentFile$2 dBDataRepo$removeRecentFile$2 = new DBDataRepo$removeRecentFile$2(this, arrayList, null);
        CoroutineStart coroutineStart = CoroutineStart.DEFAULT;
        CoroutineContext coroutineContextA = CoroutineContextKt.a(EmptyCoroutineContext.INSTANCE, aVar, true);
        kotlinx.coroutines.scheduling.b bVar = a0.f13539a;
        if (coroutineContextA != bVar && coroutineContextA.get(kotlin.coroutines.d.a.f13502a) == null) {
            coroutineContextA = coroutineContextA.plus(bVar);
        }
        CoroutineContext.a s0Var = coroutineStart.isLazy() ? new s0(coroutineContextA, dBDataRepo$removeRecentFile$2) : new z0(coroutineContextA, true);
        coroutineStart.invoke(dBDataRepo$removeRecentFile$2, s0Var, s0Var);
    }

    public final void r(List<e0.d> needDeleteFileModelList) {
        f.f(needDeleteFileModelList, "needDeleteFileModelList");
        ArrayList arrayList = new ArrayList();
        ArrayList<e0.g> arrayList2 = new ArrayList<>();
        Iterator<e0.g> it = this.f1665k.iterator();
        while (true) {
            boolean z10 = true;
            if (!it.hasNext()) {
                break;
            }
            e0.g next = it.next();
            Iterator<e0.d> it2 = needDeleteFileModelList.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    z10 = false;
                    break;
                } else {
                    if (f.a(next.f10507b, it2.next().f10476g)) {
                        arrayList.add(next);
                        break;
                    }
                }
            }
            if (!z10) {
                arrayList2.add(next);
            }
        }
        this.f1665k = arrayList2;
        kotlinx.coroutines.scheduling.a aVar = a0.f13540b;
        DBDataRepo$removeSavePageFile$1 dBDataRepo$removeSavePageFile$1 = new DBDataRepo$removeSavePageFile$1(this, arrayList, null);
        CoroutineStart coroutineStart = CoroutineStart.DEFAULT;
        CoroutineContext coroutineContextA = CoroutineContextKt.a(EmptyCoroutineContext.INSTANCE, aVar, true);
        kotlinx.coroutines.scheduling.b bVar = a0.f13539a;
        if (coroutineContextA != bVar && coroutineContextA.get(kotlin.coroutines.d.a.f13502a) == null) {
            coroutineContextA = coroutineContextA.plus(bVar);
        }
        CoroutineContext.a s0Var = coroutineStart.isLazy() ? new s0(coroutineContextA, dBDataRepo$removeSavePageFile$1) : new z0(coroutineContextA, true);
        coroutineStart.invoke(dBDataRepo$removeSavePageFile$1, s0Var, s0Var);
    }

    public final void s(e0.d rawFileModel, e0.d newFileModel) {
        kotlin.coroutines.d.a aVar;
        f.f(rawFileModel, "rawFileModel");
        f.f(newFileModel, "newFileModel");
        Iterator<e0.c> it = this.f1662h.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            aVar = kotlin.coroutines.d.a.f13502a;
            if (!zHasNext) {
                break;
            }
            e0.c next = it.next();
            if (f.a(next.f10465f, rawFileModel.f10476g)) {
                String str = newFileModel.f10475f;
                f.f(str, "<set-?>");
                next.f10464e = str;
                String str2 = newFileModel.f10476g;
                f.f(str2, "<set-?>");
                next.f10465f = str2;
                DBDataRepo$renameFile$1 dBDataRepo$renameFile$1 = new DBDataRepo$renameFile$1(this, next, null);
                EmptyCoroutineContext emptyCoroutineContext = EmptyCoroutineContext.INSTANCE;
                CoroutineStart coroutineStart = CoroutineStart.DEFAULT;
                CoroutineContext coroutineContextA = CoroutineContextKt.a(emptyCoroutineContext, emptyCoroutineContext, true);
                kotlinx.coroutines.scheduling.b bVar = a0.f13539a;
                if (coroutineContextA != bVar && coroutineContextA.get(aVar) == null) {
                    coroutineContextA = coroutineContextA.plus(bVar);
                }
                CoroutineContext.a s0Var = coroutineStart.isLazy() ? new s0(coroutineContextA, dBDataRepo$renameFile$1) : new z0(coroutineContextA, true);
                coroutineStart.invoke(dBDataRepo$renameFile$1, s0Var, s0Var);
                break;
            }
        }
        for (e0.e eVar : this.f1663i) {
            if (f.a(eVar.f10485f, rawFileModel.f10476g)) {
                String str3 = newFileModel.f10475f;
                f.f(str3, "<set-?>");
                eVar.f10484e = str3;
                String str4 = newFileModel.f10476g;
                f.f(str4, "<set-?>");
                eVar.f10485f = str4;
                DBDataRepo$renameFile$2 dBDataRepo$renameFile$2 = new DBDataRepo$renameFile$2(this, eVar, null);
                EmptyCoroutineContext emptyCoroutineContext2 = EmptyCoroutineContext.INSTANCE;
                CoroutineStart coroutineStart2 = CoroutineStart.DEFAULT;
                CoroutineContext coroutineContextA2 = CoroutineContextKt.a(emptyCoroutineContext2, emptyCoroutineContext2, true);
                kotlinx.coroutines.scheduling.b bVar2 = a0.f13539a;
                if (coroutineContextA2 != bVar2 && coroutineContextA2.get(aVar) == null) {
                    coroutineContextA2 = coroutineContextA2.plus(bVar2);
                }
                CoroutineContext.a s0Var2 = coroutineStart2.isLazy() ? new s0(coroutineContextA2, dBDataRepo$renameFile$2) : new z0(coroutineContextA2, true);
                coroutineStart2.invoke(dBDataRepo$renameFile$2, s0Var2, s0Var2);
                return;
            }
        }
    }

    public final Object t(ArrayList arrayList, kotlin.coroutines.c cVar) {
        return b.W(a0.f13540b, new DBDataRepo$saveCacheFileList$2(arrayList, this, null), cVar);
    }

    public final Object u(ArrayList arrayList, kotlin.coroutines.c cVar) {
        return b.W(a0.f13540b, new DBDataRepo$saveCacheFolderList$2(this, arrayList, null), cVar);
    }

    public final void v(e0.d dVar) {
        e0.f fVar = new e0.f(0);
        fVar.f10492b = dVar.f10474e;
        String str = dVar.f10475f;
        f.f(str, "<set-?>");
        fVar.f10493c = str;
        String str2 = dVar.f10476g;
        f.f(str2, "<set-?>");
        fVar.d = str2;
        fVar.f10494e = dVar.f10477h;
        fVar.f10495f = dVar.f10473c;
        fVar.f10496g = dVar.f10472b;
        fVar.f10497h = dVar.f10478i;
        fVar.f10498i = dVar.f10479j;
        String str3 = dVar.f10480k;
        f.f(str3, "<set-?>");
        fVar.f10499j = str3;
        this.f1661g.c(fVar);
    }
}
