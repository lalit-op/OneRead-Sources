package j5;

import alldocumentreader.office.viewer.filereader.R;
import android.animation.Animator;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class w extends k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f12835a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f12836b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ View f12837c;
    public final /* synthetic */ x d;

    public w(x xVar, ViewGroup viewGroup, View view, View view2) {
        this.d = xVar;
        this.f12835a = viewGroup;
        this.f12836b = view;
        this.f12837c = view2;
    }

    @Override // j5.k, j5.h.d
    public final void a() {
        this.f12835a.getOverlay().remove(this.f12836b);
    }

    @Override // j5.k, j5.h.d
    public final void d() {
        View view = this.f12836b;
        if (view.getParent() == null) {
            this.f12835a.getOverlay().add(view);
            return;
        }
        x xVar = this.d;
        ArrayList<Animator> arrayList = xVar.f12796m;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            } else {
                arrayList.get(size).cancel();
            }
        }
        ArrayList<h.d> arrayList2 = xVar.f12800q;
        if (arrayList2 == null || arrayList2.size() <= 0) {
            return;
        }
        ArrayList arrayList3 = (ArrayList) xVar.f12800q.clone();
        int size2 = arrayList3.size();
        for (int i10 = 0; i10 < size2; i10++) {
            ((h.d) arrayList3.get(i10)).b();
        }
    }

    @Override // j5.h.d
    public final void e(h hVar) {
        this.f12837c.setTag(R.id.save_overlay_view, null);
        this.f12835a.getOverlay().remove(this.f12836b);
        hVar.v(this);
    }
}
