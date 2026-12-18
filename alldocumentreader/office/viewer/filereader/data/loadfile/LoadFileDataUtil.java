package alldocumentreader.office.viewer.filereader.data.loadfile;

import android.content.Context;
import androidx.appcompat.app.b.DBDataRepo;
import androidx.fragment.app.e;
import b0.g;
import e0.c;
import e0.d;
import fd.b;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.internal.f;

/* JADX INFO: loaded from: classes.dex */
public final class LoadFileDataUtil {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final LoadFileDataUtil f403a = new LoadFileDataUtil();

    public static ArrayList a(Context context, boolean z10) {
        boolean z11;
        f.f(context, "context");
        ArrayList arrayList = new ArrayList();
        try {
            ArrayList<d> arrayListC = LoadFileRepo.f404m.a(context).C();
            DBDataRepo.a aVar = DBDataRepo.f1654l;
            ArrayList<c> arrayList2 = new ArrayList(aVar.a(context).f1662h);
            int size = arrayListC.size();
            for (int i10 = 0; i10 < size && i10 < arrayListC.size(); i10++) {
                d dVar = arrayListC.get(i10);
                f.e(dVar, "fileModelList[i]");
                d dVar2 = dVar;
                if (dVar2.e() && h(dVar2)) {
                    if (z10) {
                        dVar2.d = false;
                    }
                    arrayList.add(dVar2);
                }
            }
            for (c cVar : arrayList2) {
                Iterator it = arrayList.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z11 = false;
                        break;
                    }
                    if (f.a(cVar.f10465f, ((d) it.next()).f10476g)) {
                        z11 = true;
                        break;
                    }
                }
                if (!z11) {
                    if (new File(cVar.f10465f).exists()) {
                        arrayList.add(cVar.a());
                    } else {
                        aVar.a(context).n(cVar.a());
                    }
                }
            }
        } catch (Throwable th2) {
            b.P("lfdugffl", th2);
        }
        return arrayList;
    }

    public static d b(Context context, String str) {
        f.f(context, "context");
        if (str == null || str.length() == 0) {
            return null;
        }
        try {
            ArrayList<d> arrayListC = LoadFileRepo.f404m.a(context).C();
            int size = arrayListC.size();
            for (int i10 = 0; i10 < size && i10 < arrayListC.size(); i10++) {
                d dVar = arrayListC.get(i10);
                f.e(dVar, "fileModelList[i]");
                d dVar2 = dVar;
                if (f.a(dVar2.f10476g, str)) {
                    return dVar2;
                }
            }
        } catch (Throwable th2) {
            b.P("lfdugfmfp", th2);
        }
        File file = new File(str);
        if (file.exists()) {
            return d.a.a(file);
        }
        d dVar3 = new d();
        f.f(str, "<set-?>");
        dVar3.f10476g = str;
        return dVar3;
    }

    public static ArrayList c(e context) {
        f.f(context, "context");
        ArrayList arrayList = new ArrayList();
        try {
            ArrayList<d> arrayListC = LoadFileRepo.f404m.a(context).C();
            int size = arrayListC.size();
            for (int i10 = 0; i10 < size && i10 < arrayListC.size(); i10++) {
                d dVar = arrayListC.get(i10);
                f.e(dVar, "fileModelList[i]");
                d dVar2 = dVar;
                if (h(dVar2)) {
                    if (dVar2.f10473c > 0) {
                        arrayList.add(dVar2);
                    } else {
                        continue;
                    }
                }
            }
        } catch (Throwable th2) {
            b.P("lfdugrfl", th2);
        }
        return arrayList;
    }

    public static ArrayList f(Context context) {
        f.f(context, "context");
        ArrayList<d> arrayListC = LoadFileRepo.f404m.a(context).C();
        ArrayList arrayList = new ArrayList();
        try {
            int size = arrayListC.size();
            for (int i10 = 0; i10 < size && i10 < arrayListC.size(); i10++) {
                d dVar = arrayListC.get(i10);
                f.e(dVar, "fileModelList[i]");
                d dVar2 = dVar;
                if (h(dVar2)) {
                    arrayList.add(dVar2);
                }
            }
        } catch (Throwable th2) {
            b.P("lfdugsfml", th2);
        }
        return arrayList;
    }

    public static ArrayList g(Context context, int i10, boolean z10) {
        int i11;
        f.f(context, "context");
        ArrayList<d> arrayListC = LoadFileRepo.f404m.a(context).C();
        ArrayList arrayList = new ArrayList();
        try {
            int size = arrayListC.size();
            for (int i12 = 0; i12 < size && i12 < arrayListC.size(); i12++) {
                d dVar = arrayListC.get(i12);
                f.e(dVar, "fileModelList[i]");
                d dVar2 = dVar;
                if (h(dVar2) && (i10 == 0 || ((i10 == 2 && ((i11 = dVar2.f10471a) == 2 || i11 == 7)) || dVar2.f10471a == i10))) {
                    if (z10) {
                        dVar2.d = false;
                    }
                    arrayList.add(dVar2);
                }
            }
        } catch (Throwable th2) {
            b.P("lfdugtfl", th2);
        }
        return arrayList;
    }

    public static boolean h(d dVar) {
        int i10 = dVar.f10471a;
        return i10 == 1 || i10 == 2 || i10 == 3 || i10 == 4 || i10 == 5 || i10 == 7;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d(Context context, kotlin.coroutines.c<? super List<d>> cVar) {
        LoadFileDataUtil$getRecycleFileList$1 loadFileDataUtil$getRecycleFileList$1;
        List list;
        if (cVar instanceof LoadFileDataUtil$getRecycleFileList$1) {
            loadFileDataUtil$getRecycleFileList$1 = (LoadFileDataUtil$getRecycleFileList$1) cVar;
            int i10 = loadFileDataUtil$getRecycleFileList$1.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                loadFileDataUtil$getRecycleFileList$1.label = i10 - Integer.MIN_VALUE;
            } else {
                loadFileDataUtil$getRecycleFileList$1 = new LoadFileDataUtil$getRecycleFileList$1(this, cVar);
            }
        } else {
            loadFileDataUtil$getRecycleFileList$1 = new LoadFileDataUtil$getRecycleFileList$1(this, cVar);
        }
        Object objG = loadFileDataUtil$getRecycleFileList$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = loadFileDataUtil$getRecycleFileList$1.label;
        try {
            if (i11 == 0) {
                rb.a.n0(objG);
                DBDataRepo dBDataRepoA = DBDataRepo.f1654l.a(context);
                loadFileDataUtil$getRecycleFileList$1.label = 1;
                objG = dBDataRepoA.g(loadFileDataUtil$getRecycleFileList$1);
                if (objG == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                rb.a.n0(objG);
            }
            list = (List) objG;
        } catch (Throwable th2) {
            b.P("lfdugrfl", th2);
            list = null;
        }
        return list == null ? new ArrayList() : list;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e(g gVar, kotlin.coroutines.c cVar) {
        LoadFileDataUtil$getRecycleFilesCount$1 loadFileDataUtil$getRecycleFilesCount$1;
        Throwable th2;
        int iIntValue;
        if (cVar instanceof LoadFileDataUtil$getRecycleFilesCount$1) {
            loadFileDataUtil$getRecycleFilesCount$1 = (LoadFileDataUtil$getRecycleFilesCount$1) cVar;
            int i10 = loadFileDataUtil$getRecycleFilesCount$1.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                loadFileDataUtil$getRecycleFilesCount$1.label = i10 - Integer.MIN_VALUE;
            } else {
                loadFileDataUtil$getRecycleFilesCount$1 = new LoadFileDataUtil$getRecycleFilesCount$1(this, cVar);
            }
        } else {
            loadFileDataUtil$getRecycleFilesCount$1 = new LoadFileDataUtil$getRecycleFilesCount$1(this, cVar);
        }
        Object obj = loadFileDataUtil$getRecycleFilesCount$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = loadFileDataUtil$getRecycleFilesCount$1.label;
        if (i11 == 0) {
            rb.a.n0(obj);
            try {
                DBDataRepo dBDataRepoA = DBDataRepo.f1654l.a(gVar);
                loadFileDataUtil$getRecycleFilesCount$1.I$0 = 0;
                loadFileDataUtil$getRecycleFilesCount$1.label = 1;
                Object objH = dBDataRepoA.h(loadFileDataUtil$getRecycleFilesCount$1);
                if (objH == coroutineSingletons) {
                    return coroutineSingletons;
                }
                obj = objH;
            } catch (Throwable th3) {
                th2 = th3;
                iIntValue = 0;
                b.P("lfdugrfc", th2);
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            iIntValue = loadFileDataUtil$getRecycleFilesCount$1.I$0;
            try {
                rb.a.n0(obj);
            } catch (Throwable th4) {
                th2 = th4;
                b.P("lfdugrfc", th2);
            }
        }
        iIntValue = ((Number) obj).intValue();
        return new Integer(iIntValue);
    }
}
