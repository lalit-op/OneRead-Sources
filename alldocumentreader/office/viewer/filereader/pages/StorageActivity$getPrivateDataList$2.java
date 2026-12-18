package alldocumentreader.office.viewer.filereader.pages;

import alldocumentreader.office.viewer.filereader.data.enumerate.SortContentType;
import alldocumentreader.office.viewer.filereader.data.enumerate.SortOrderType;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.t;

/* JADX INFO: loaded from: classes.dex */
@gh.c(c = "alldocumentreader.office.viewer.filereader.pages.StorageActivity$getPrivateDataList$2", f = "StorageActivity.kt", l = {}, m = "invokeSuspend")
final class StorageActivity$getPrivateDataList$2 extends SuspendLambda implements lh.p<t, kotlin.coroutines.c<? super ArrayList<e0.d>>, Object> {
    final /* synthetic */ List<StorageActivity.b> $privateFileList;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StorageActivity$getPrivateDataList$2(List<StorageActivity.b> list, kotlin.coroutines.c<? super StorageActivity$getPrivateDataList$2> cVar) {
        super(2, cVar);
        this.$privateFileList = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<eh.d> create(Object obj, kotlin.coroutines.c<?> cVar) {
        return new StorageActivity$getPrivateDataList$2(this.$privateFileList, cVar);
    }

    @Override // lh.p
    public final Object invoke(t tVar, kotlin.coroutines.c<? super ArrayList<e0.d>> cVar) {
        return ((StorageActivity$getPrivateDataList$2) create(tVar, cVar)).invokeSuspend(eh.d.f10775a);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0038  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z10;
        if (this.label != 0) {
            throw new IllegalStateException(fd.b.t("E2EBbFF0ISAXci9zJm1UJ3piEmYfclMgYWkFdilrHSdQdwR0GSAtb0JvP3Q6bmU=", "ZXpmqNCA"));
        }
        rb.a.n0(obj);
        ArrayList arrayList = new ArrayList(this.$privateFileList.size());
        for (StorageActivity.b bVar : this.$privateFileList) {
            File file = bVar.f627a;
            if (file != null) {
                e0.d dVarA = e0.d.a.a(file);
                File file2 = bVar.f627a;
                if (file2 != null) {
                    z10 = file2.isDirectory();
                }
                if (z10) {
                    ArrayList<StorageActivity.b> arrayList2 = bVar.f628b;
                    dVarA.f10477h = arrayList2 != null ? arrayList2.size() : 0L;
                }
                arrayList.add(dVarA);
            }
        }
        SortContentType sortContentType = SortContentType.FILE_NAME;
        SortOrderType sortOrderType = SortOrderType.DESCENDING;
        kotlin.jvm.internal.f.f(sortContentType, "sortContentType");
        kotlin.jvm.internal.f.f(sortOrderType, "sortOrderType");
        ArrayList arrayList3 = new ArrayList(arrayList);
        try {
            fh.d.Z(arrayList3, new e.b(sortContentType, sortOrderType));
        } catch (Throwable th2) {
            fd.b.P("fmusl", th2);
        }
        return arrayList3;
    }
}
