package com.google.android.material.datepicker;

import alldocumentreader.office.viewer.filereader.R;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.GridView;
import android.widget.ListAdapter;
import java.util.Calendar;

/* JADX INFO: loaded from: classes2.dex */
final class MaterialCalendarGridView extends GridView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Calendar f7703a;

    public class a extends n4.a {
        @Override // n4.a
        public final void d(View view, o4.b bVar) {
            View.AccessibilityDelegate accessibilityDelegate = this.f14715a;
            AccessibilityNodeInfo accessibilityNodeInfo = bVar.f14968a;
            accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
            accessibilityNodeInfo.setCollectionInfo(null);
        }
    }

    public MaterialCalendarGridView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public MaterialCalendarGridView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f7703a = w.c(null);
        if (n.u0(getContext())) {
            setNextFocusLeftId(R.id.cancel_button);
            setNextFocusRightId(R.id.confirm_button);
        }
        n4.n.m(this, new a());
    }

    @Override // android.widget.GridView, android.widget.AdapterView
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final p getAdapter() {
        return (p) super.getAdapter();
    }

    @Override // android.widget.AbsListView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        getAdapter().notifyDataSetChanged();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int iB;
        int width;
        int iB2;
        int width2;
        MaterialCalendarGridView materialCalendarGridView = this;
        super.onDraw(canvas);
        p adapter = getAdapter();
        c<?> cVar = adapter.f7738b;
        wa.q qVar = adapter.f7739c;
        Long item = adapter.getItem(adapter.b());
        Long item2 = adapter.getItem(adapter.d());
        for (m4.c<Long, Long> cVar2 : cVar.c()) {
            Long l10 = cVar2.f14363a;
            if (l10 != null) {
                Long l11 = cVar2.f14364b;
                if (l11 == null) {
                    continue;
                } else {
                    long jLongValue = l10.longValue();
                    long jLongValue2 = l11.longValue();
                    Long lValueOf = Long.valueOf(jLongValue);
                    Long lValueOf2 = Long.valueOf(jLongValue2);
                    int i10 = 1;
                    if (item == null || item2 == null || lValueOf == null || lValueOf2 == null || lValueOf.longValue() > item2.longValue() || lValueOf2.longValue() < item.longValue()) {
                        return;
                    }
                    long jLongValue3 = item.longValue();
                    Calendar calendar = materialCalendarGridView.f7703a;
                    o oVar = adapter.f7737a;
                    if (jLongValue < jLongValue3) {
                        iB = adapter.b();
                        width = iB % oVar.f7734e == 0 ? 0 : materialCalendarGridView.getChildAt(iB - 1).getRight();
                    } else {
                        calendar.setTimeInMillis(jLongValue);
                        iB = (calendar.get(5) - 1) + adapter.b();
                        View childAt = materialCalendarGridView.getChildAt(iB);
                        width = (childAt.getWidth() / 2) + childAt.getLeft();
                    }
                    if (jLongValue2 > item2.longValue()) {
                        iB2 = Math.min(adapter.d(), getChildCount() - 1);
                        width2 = (iB2 + 1) % oVar.f7734e == 0 ? getWidth() : materialCalendarGridView.getChildAt(iB2).getRight();
                    } else {
                        calendar.setTimeInMillis(jLongValue2);
                        iB2 = (calendar.get(5) - 1) + adapter.b();
                        View childAt2 = materialCalendarGridView.getChildAt(iB2);
                        width2 = (childAt2.getWidth() / 2) + childAt2.getLeft();
                    }
                    int itemId = (int) adapter.getItemId(iB);
                    int itemId2 = (int) adapter.getItemId(iB2);
                    while (itemId <= itemId2) {
                        int numColumns = getNumColumns() * itemId;
                        int numColumns2 = (getNumColumns() + numColumns) - i10;
                        View childAt3 = materialCalendarGridView.getChildAt(numColumns);
                        canvas.drawRect(numColumns > iB ? 0 : width, childAt3.getTop() + ((b) qVar.f17755a).f7709a.top, iB2 > numColumns2 ? getWidth() : width2, childAt3.getBottom() - ((b) qVar.f17755a).f7709a.bottom, (Paint) qVar.f17761h);
                        itemId++;
                        i10 = 1;
                        materialCalendarGridView = this;
                    }
                }
            }
            materialCalendarGridView = this;
        }
    }

    @Override // android.widget.GridView, android.widget.AbsListView, android.view.View
    public final void onFocusChanged(boolean z10, int i10, Rect rect) {
        int iB;
        if (!z10) {
            super.onFocusChanged(false, i10, rect);
            return;
        }
        if (i10 == 33) {
            iB = getAdapter().d();
        } else {
            if (i10 != 130) {
                super.onFocusChanged(true, i10, rect);
                return;
            }
            iB = getAdapter().b();
        }
        setSelection(iB);
    }

    @Override // android.widget.GridView, android.widget.AbsListView, android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i10, KeyEvent keyEvent) {
        if (!super.onKeyDown(i10, keyEvent)) {
            return false;
        }
        if (getSelectedItemPosition() == -1 || getSelectedItemPosition() >= getAdapter().b()) {
            return true;
        }
        if (19 != i10) {
            return false;
        }
        setSelection(getAdapter().b());
        return true;
    }

    @Override // android.widget.AdapterView
    public final void setAdapter(ListAdapter listAdapter) {
        if (!(listAdapter instanceof p)) {
            throw new IllegalArgumentException(String.format("%1$s must have its Adapter set to a %2$s", MaterialCalendarGridView.class.getCanonicalName(), p.class.getCanonicalName()));
        }
        super.setAdapter(listAdapter);
    }

    @Override // android.widget.GridView, android.widget.AdapterView
    public final void setSelection(int i10) {
        if (i10 < getAdapter().b()) {
            i10 = getAdapter().b();
        }
        super.setSelection(i10);
    }
}
