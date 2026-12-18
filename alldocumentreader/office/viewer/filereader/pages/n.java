package alldocumentreader.office.viewer.filereader.pages;

import alldocumentreader.office.viewer.filereader.data.enumerate.SortContentType;
import alldocumentreader.office.viewer.filereader.data.enumerate.SortOrderType;
import alldocumentreader.office.viewer.filereader.pages.dialog.y;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class n implements y.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FileListActivity f908a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ FileListActivity f909b;

    public n(FileListActivity fileListActivity, FileListActivity fileListActivity2) {
        this.f908a = fileListActivity;
        this.f909b = fileListActivity2;
    }

    @Override // alldocumentreader.office.viewer.filereader.pages.dialog.y.b
    public final void a() {
        FileListActivity fileListActivity = this.f908a;
        ArrayList<e0.d> arrayList = fileListActivity.F;
        alldocumentreader.office.viewer.filereader.data.b.a aVar = alldocumentreader.office.viewer.filereader.data.b.x;
        FileListActivity fileListActivity2 = this.f909b;
        SortContentType sortContentType = aVar.a(fileListActivity2).h();
        SortOrderType sortOrderType = aVar.a(fileListActivity2).i();
        kotlin.jvm.internal.f.f(arrayList, "<this>");
        kotlin.jvm.internal.f.f(sortContentType, "sortContentType");
        kotlin.jvm.internal.f.f(sortOrderType, "sortOrderType");
        ArrayList<e0.d> arrayList2 = new ArrayList<>(arrayList);
        try {
            fh.d.Z(arrayList2, new e.b(sortContentType, sortOrderType));
        } catch (Throwable th2) {
            fd.b.P("fmusl", th2);
        }
        fileListActivity.F = arrayList2;
        alldocumentreader.office.viewer.filereader.pages.list.i iVar = fileListActivity.A;
        if (iVar != null) {
            iVar.p(arrayList2);
        }
    }
}
