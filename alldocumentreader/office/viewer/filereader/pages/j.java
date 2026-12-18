package alldocumentreader.office.viewer.filereader.pages;

import alldocumentreader.office.viewer.filereader.data.enumerate.SortContentType;
import alldocumentreader.office.viewer.filereader.data.enumerate.SortOrderType;
import alldocumentreader.office.viewer.filereader.pages.dialog.y;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class j implements y.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FavoriteActivity f746a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ FavoriteActivity f747b;

    public j(FavoriteActivity favoriteActivity, FavoriteActivity favoriteActivity2) {
        this.f746a = favoriteActivity;
        this.f747b = favoriteActivity2;
    }

    @Override // alldocumentreader.office.viewer.filereader.pages.dialog.y.b
    public final void a() {
        FavoriteActivity favoriteActivity = this.f746a;
        ArrayList<e0.d> arrayList = favoriteActivity.A;
        alldocumentreader.office.viewer.filereader.data.b.a aVar = alldocumentreader.office.viewer.filereader.data.b.x;
        FavoriteActivity favoriteActivity2 = this.f747b;
        SortContentType sortContentType = aVar.a(favoriteActivity2).h();
        SortOrderType sortOrderType = aVar.a(favoriteActivity2).i();
        kotlin.jvm.internal.f.f(arrayList, "<this>");
        kotlin.jvm.internal.f.f(sortContentType, "sortContentType");
        kotlin.jvm.internal.f.f(sortOrderType, "sortOrderType");
        ArrayList<e0.d> arrayList2 = new ArrayList<>(arrayList);
        try {
            fh.d.Z(arrayList2, new e.b(sortContentType, sortOrderType));
        } catch (Throwable th2) {
            fd.b.P("fmusl", th2);
        }
        favoriteActivity.A = arrayList2;
        alldocumentreader.office.viewer.filereader.pages.list.f fVar = favoriteActivity.x;
        if (fVar != null) {
            fVar.p(arrayList2);
        }
    }
}
