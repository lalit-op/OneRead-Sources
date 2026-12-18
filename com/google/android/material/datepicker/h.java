package com.google.android.material.datepicker;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Calendar;

/* JADX INFO: loaded from: classes2.dex */
public final class h extends RecyclerView.n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Calendar f7720a = w.c(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Calendar f7721b = w.c(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ MaterialCalendar f7722c;

    public h(MaterialCalendar materialCalendar) {
        this.f7722c = materialCalendar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final void onDraw(Canvas canvas, RecyclerView recyclerView, RecyclerView.a0 a0Var) {
        Long l10;
        if ((recyclerView.getAdapter() instanceof y) && (recyclerView.getLayoutManager() instanceof GridLayoutManager)) {
            y yVar = (y) recyclerView.getAdapter();
            GridLayoutManager gridLayoutManager = (GridLayoutManager) recyclerView.getLayoutManager();
            MaterialCalendar materialCalendar = this.f7722c;
            for (m4.c<Long, Long> cVar : materialCalendar.f7692b0.c()) {
                Long l11 = cVar.f14363a;
                if (l11 != null && (l10 = cVar.f14364b) != null) {
                    long jLongValue = l11.longValue();
                    Calendar calendar = this.f7720a;
                    calendar.setTimeInMillis(jLongValue);
                    long jLongValue2 = l10.longValue();
                    Calendar calendar2 = this.f7721b;
                    calendar2.setTimeInMillis(jLongValue2);
                    int i10 = calendar.get(1) - yVar.f7753g.c0.f7704a.d;
                    int i11 = calendar2.get(1) - yVar.f7753g.c0.f7704a.d;
                    View viewFindViewByPosition = gridLayoutManager.findViewByPosition(i10);
                    View viewFindViewByPosition2 = gridLayoutManager.findViewByPosition(i11);
                    int i12 = gridLayoutManager.f3899i;
                    int i13 = i10 / i12;
                    int i14 = i11 / i12;
                    int i15 = i13;
                    while (i15 <= i14) {
                        View viewFindViewByPosition3 = gridLayoutManager.findViewByPosition(gridLayoutManager.f3899i * i15);
                        if (viewFindViewByPosition3 != null) {
                            canvas.drawRect(i15 == i13 ? (viewFindViewByPosition.getWidth() / 2) + viewFindViewByPosition.getLeft() : 0, viewFindViewByPosition3.getTop() + ((b) materialCalendar.f7695f0.d).f7709a.top, i15 == i14 ? (viewFindViewByPosition2.getWidth() / 2) + viewFindViewByPosition2.getLeft() : recyclerView.getWidth(), viewFindViewByPosition3.getBottom() - ((b) materialCalendar.f7695f0.d).f7709a.bottom, (Paint) materialCalendar.f7695f0.f17761h);
                        }
                        i15++;
                    }
                }
            }
        }
    }
}
