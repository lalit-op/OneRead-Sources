package alldocumentreader.office.viewer.filereader.pages;

import alldocumentreader.office.viewer.filereader.data.enumerate.SortContentType;
import alldocumentreader.office.viewer.filereader.data.enumerate.SortOrderType;
import java.io.File;
import java.util.ArrayList;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.t;

/* JADX INFO: loaded from: classes.dex */
@gh.c(c = "alldocumentreader.office.viewer.filereader.pages.StorageActivity$getDataList$2", f = "StorageActivity.kt", l = {}, m = "invokeSuspend")
final class StorageActivity$getDataList$2 extends SuspendLambda implements lh.p<t, kotlin.coroutines.c<? super ArrayList<e0.d>>, Object> {
    final /* synthetic */ File[] $fileList;
    int label;
    final /* synthetic */ StorageActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StorageActivity$getDataList$2(File[] fileArr, StorageActivity storageActivity, kotlin.coroutines.c<? super StorageActivity$getDataList$2> cVar) {
        super(2, cVar);
        this.$fileList = fileArr;
        this.this$0 = storageActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<eh.d> create(Object obj, kotlin.coroutines.c<?> cVar) {
        return new StorageActivity$getDataList$2(this.$fileList, this.this$0, cVar);
    }

    @Override // lh.p
    public final Object invoke(t tVar, kotlin.coroutines.c<? super ArrayList<e0.d>> cVar) {
        return ((StorageActivity$getDataList$2) create(tVar, cVar)).invokeSuspend(eh.d.f10775a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        if (this.label != 0) {
            throw new IllegalStateException(fd.b.t("B2EhbER0IiAXcihzIW0vJ0ZiM2YtchYgUGkgdjtrBydEdyR0DCAub0JvOHQ9bmU=", "fmWTwNTb"));
        }
        rb.a.n0(obj);
        ArrayList arrayList = new ArrayList(this.$fileList.length);
        for (File file : this.$fileList) {
            e0.d dVarA = e0.d.a.a(file);
            if (file.isDirectory() && this.this$0.f623r && kotlin.jvm.internal.f.a(file.getAbsolutePath(), this.this$0.f624s)) {
                dVarA.f10477h = 1L;
            }
            arrayList.add(dVarA);
        }
        SortContentType sortContentType = SortContentType.FILE_NAME;
        SortOrderType sortOrderType = SortOrderType.DESCENDING;
        kotlin.jvm.internal.f.f(sortContentType, "sortContentType");
        kotlin.jvm.internal.f.f(sortOrderType, "sortOrderType");
        ArrayList arrayList2 = new ArrayList(arrayList);
        try {
            fh.d.Z(arrayList2, new e.b(sortContentType, sortOrderType));
        } catch (Throwable th2) {
            fd.b.P("fmusl", th2);
        }
        return arrayList2;
    }
}
