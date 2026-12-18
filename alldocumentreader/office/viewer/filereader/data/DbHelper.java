package alldocumentreader.office.viewer.filereader.data;

import android.content.Context;
import androidx.appcompat.app.b.DBDataRepo;
import androidx.appcompat.app.b.db.AppDatabase;
import d0.k;
import e0.d;
import e0.g;
import eh.c;
import java.util.ArrayList;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.jvm.internal.f;
import kotlinx.coroutines.CoroutineContextKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.a0;
import kotlinx.coroutines.s0;
import kotlinx.coroutines.z0;

/* JADX INFO: loaded from: classes.dex */
public final class DbHelper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f367a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f368b;

    public DbHelper(Context context) {
        f.f(context, fd.b.t("EW8AdAB4dA==", "yNHYav7d"));
        this.f367a = context;
        this.f368b = kotlin.a.a(new lh.a<k>() { // from class: alldocumentreader.office.viewer.filereader.data.DbHelper$savePageFileModelDao$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // lh.a
            public final k invoke() {
                return AppDatabase.f1666k.a(this.this$0.f367a).q();
            }
        });
    }

    public final g a(String str) {
        ArrayList<g> arrayList = DBDataRepo.f1654l.a(this.f367a).f1665k;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size && i10 < arrayList.size(); i10++) {
            if (f.a(arrayList.get(i10).f10507b, str)) {
                return arrayList.get(i10);
            }
        }
        return null;
    }

    public final int b(String str) {
        long j10;
        f.f(str, fd.b.t("KmlfZRhhPWg=", "4rL3HIiA"));
        ArrayList<g> arrayList = DBDataRepo.f1654l.a(this.f367a).f1665k;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size && i10 < arrayList.size(); i10++) {
            if (f.a(arrayList.get(i10).f10507b, str)) {
                j10 = arrayList.get(i10).f10510f;
                return (int) j10;
            }
        }
        j10 = 0;
        return (int) j10;
    }

    public final boolean c(String str) {
        f.f(str, fd.b.t("FGE5aA==", "rORbiNmi"));
        g gVarA = a(str);
        return gVarA != null && gVarA.f10509e > 0;
    }

    public final void d(d dVar, d dVar2) {
        f.f(dVar, fd.b.t("AGEZRgxsP00/ZB1s", "JoyGE4l0"));
        f.f(dVar2, fd.b.t("HGUZRgxsP00/ZB1s", "DJVXr5PQ"));
        ArrayList<g> arrayList = DBDataRepo.f1654l.a(this.f367a).f1665k;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size && i10 < arrayList.size(); i10++) {
            g gVar = arrayList.get(i10);
            f.e(gVar, fd.b.t("AWEYZTVhPWUWaRRlHm8MZV9MW3M3WyRuVmUZXQ==", "2aISqgrx"));
            g gVar2 = gVar;
            if (f.a(gVar2.f10507b, dVar.f10476g)) {
                String str = dVar2.f10476g;
                f.f(str, "<set-?>");
                gVar2.f10507b = str;
                kotlinx.coroutines.scheduling.a aVar = a0.f13540b;
                DbHelper$renameFile$1 dbHelper$renameFile$1 = new DbHelper$renameFile$1(this, gVar2, null);
                CoroutineStart coroutineStart = CoroutineStart.DEFAULT;
                CoroutineContext coroutineContextA = CoroutineContextKt.a(EmptyCoroutineContext.INSTANCE, aVar, true);
                kotlinx.coroutines.scheduling.b bVar = a0.f13539a;
                if (coroutineContextA != bVar && coroutineContextA.get(kotlin.coroutines.d.a.f13502a) == null) {
                    coroutineContextA = coroutineContextA.plus(bVar);
                }
                CoroutineContext.a s0Var = coroutineStart.isLazy() ? new s0(coroutineContextA, dbHelper$renameFile$1) : new z0(coroutineContextA, true);
                coroutineStart.invoke(dbHelper$renameFile$1, s0Var, s0Var);
                return;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [T, e0.g] */
    /* JADX WARN: Type inference failed for: r1v2, types: [T, e0.g] */
    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public final void e(int i10, String str) {
        f.f(str, fd.b.t("FGE5aA==", "3tllswtp"));
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        ?? A = a(str);
        ref$ObjectRef.element = A;
        if (A != 0) {
            A.f10510f = i10;
            A.d = System.currentTimeMillis();
        } else {
            ?? gVar = new g(0);
            gVar.f10507b = str;
            gVar.f10510f = i10;
            gVar.d = System.currentTimeMillis();
            ref$ObjectRef.element = gVar;
            DBDataRepo.f1654l.a(this.f367a).f1665k.add((g) ref$ObjectRef.element);
        }
        kotlinx.coroutines.scheduling.a aVar = a0.f13540b;
        DbHelper$saveOrUpdateFilePageCount$2 dbHelper$saveOrUpdateFilePageCount$2 = new DbHelper$saveOrUpdateFilePageCount$2(this, ref$ObjectRef, null);
        CoroutineStart coroutineStart = CoroutineStart.DEFAULT;
        CoroutineContext coroutineContextA = CoroutineContextKt.a(EmptyCoroutineContext.INSTANCE, aVar, true);
        kotlinx.coroutines.scheduling.b bVar = a0.f13539a;
        if (coroutineContextA != bVar && coroutineContextA.get(kotlin.coroutines.d.a.f13502a) == null) {
            coroutineContextA = coroutineContextA.plus(bVar);
        }
        CoroutineContext.a s0Var = coroutineStart.isLazy() ? new s0(coroutineContextA, dbHelper$saveOrUpdateFilePageCount$2) : new z0(coroutineContextA, true);
        coroutineStart.invoke(dbHelper$saveOrUpdateFilePageCount$2, s0Var, s0Var);
    }

    public final void f(String str) {
        f.f(str, fd.b.t("AmEaaA==", "Lyf5uL5f"));
        g gVarA = a(str);
        if (gVarA != null) {
            gVarA.f10509e = System.currentTimeMillis();
            kotlinx.coroutines.scheduling.a aVar = a0.f13540b;
            DbHelper$updatePageFileModelClick$1$1 dbHelper$updatePageFileModelClick$1$1 = new DbHelper$updatePageFileModelClick$1$1(this, gVarA, null);
            CoroutineStart coroutineStart = CoroutineStart.DEFAULT;
            CoroutineContext coroutineContextA = CoroutineContextKt.a(EmptyCoroutineContext.INSTANCE, aVar, true);
            kotlinx.coroutines.scheduling.b bVar = a0.f13539a;
            if (coroutineContextA != bVar && coroutineContextA.get(kotlin.coroutines.d.a.f13502a) == null) {
                coroutineContextA = coroutineContextA.plus(bVar);
            }
            CoroutineContext.a s0Var = coroutineStart.isLazy() ? new s0(coroutineContextA, dbHelper$updatePageFileModelClick$1$1) : new z0(coroutineContextA, true);
            coroutineStart.invoke(dbHelper$updatePageFileModelClick$1$1, s0Var, s0Var);
        }
    }
}
