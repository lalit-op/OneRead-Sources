package alldocumentreader.office.viewer.filereader.main;

import android.annotation.SuppressLint;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes.dex */
public final class h extends RecyclerView.t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ RecentFragment f457a;

    public h(RecentFragment recentFragment) {
        this.f457a = recentFragment;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.t
    @SuppressLint({"NotifyDataSetChanged"})
    public final void onScrollStateChanged(RecyclerView recyclerView, int i10) {
        g.a aVar;
        kotlin.jvm.internal.f.f(recyclerView, fd.b.t("AGUNeQZsP3IGaR13", "GmKZOV5G"));
        super.onScrollStateChanged(recyclerView, i10);
        boolean z10 = i10 == 0;
        RecentFragment recentFragment = this.f457a;
        recentFragment.f438o0 = z10;
        if (i10 == 0 && recentFragment.f439p0) {
            recentFragment.f439p0 = false;
            androidx.fragment.app.e eVarA = recentFragment.A();
            if (!((eVarA == null || eVarA.isDestroyed()) ? false : true) || (aVar = recentFragment.f434k0) == null) {
                return;
            }
            aVar.b();
        }
    }
}
