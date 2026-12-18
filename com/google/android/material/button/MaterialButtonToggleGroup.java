package com.google.android.material.button;

import alldocumentreader.office.viewer.filereader.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.LinearLayout;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.TreeMap;
import java.util.WeakHashMap;
import n4.n;
import n4.s;
import qc.i;
import vc.k;

/* JADX INFO: loaded from: classes2.dex */
public class MaterialButtonToggleGroup extends LinearLayout {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final /* synthetic */ int f7593k = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f7594a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f7595b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final f f7596c;
    public final LinkedHashSet<e> d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a f7597e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Integer[] f7598f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f7599g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f7600h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f7601i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f7602j;

    public class a implements Comparator<MaterialButton> {
        public a() {
        }

        @Override // java.util.Comparator
        public final int compare(MaterialButton materialButton, MaterialButton materialButton2) {
            MaterialButton materialButton3 = materialButton;
            MaterialButton materialButton4 = materialButton2;
            int iCompareTo = Boolean.valueOf(materialButton3.isChecked()).compareTo(Boolean.valueOf(materialButton4.isChecked()));
            if (iCompareTo != 0) {
                return iCompareTo;
            }
            int iCompareTo2 = Boolean.valueOf(materialButton3.isPressed()).compareTo(Boolean.valueOf(materialButton4.isPressed()));
            if (iCompareTo2 != 0) {
                return iCompareTo2;
            }
            MaterialButtonToggleGroup materialButtonToggleGroup = MaterialButtonToggleGroup.this;
            return Integer.valueOf(materialButtonToggleGroup.indexOfChild(materialButton3)).compareTo(Integer.valueOf(materialButtonToggleGroup.indexOfChild(materialButton4)));
        }
    }

    public class b extends n4.a {
        public b() {
        }

        @Override // n4.a
        public final void d(View view, o4.b bVar) {
            int i10;
            this.f14715a.onInitializeAccessibilityNodeInfo(view, bVar.f14968a);
            int i11 = MaterialButtonToggleGroup.f7593k;
            MaterialButtonToggleGroup materialButtonToggleGroup = MaterialButtonToggleGroup.this;
            materialButtonToggleGroup.getClass();
            if (view instanceof MaterialButton) {
                i10 = 0;
                for (int i12 = 0; i12 < materialButtonToggleGroup.getChildCount(); i12++) {
                    if (materialButtonToggleGroup.getChildAt(i12) != view) {
                        if ((materialButtonToggleGroup.getChildAt(i12) instanceof MaterialButton) && materialButtonToggleGroup.d(i12)) {
                            i10++;
                        }
                    }
                }
                i10 = -1;
            } else {
                i10 = -1;
            }
            bVar.h(o4.b.c.a(0, 1, i10, 1, ((MaterialButton) view).isChecked()));
        }
    }

    public class c implements MaterialButton.a {
        public c() {
        }

        @Override // com.google.android.material.button.MaterialButton.a
        public final void a(MaterialButton materialButton, boolean z10) {
            MaterialButtonToggleGroup materialButtonToggleGroup = MaterialButtonToggleGroup.this;
            if (materialButtonToggleGroup.f7599g) {
                return;
            }
            if (materialButtonToggleGroup.f7600h) {
                materialButtonToggleGroup.f7602j = z10 ? materialButton.getId() : -1;
            }
            if (materialButtonToggleGroup.f(materialButton.getId(), z10)) {
                materialButtonToggleGroup.b(materialButton.getId(), materialButton.isChecked());
            }
            materialButtonToggleGroup.invalidate();
        }
    }

    public static class d {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final vc.a f7605e = new vc.a(0.0f);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final vc.c f7606a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final vc.c f7607b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final vc.c f7608c;
        public final vc.c d;

        public d(vc.c cVar, vc.c cVar2, vc.c cVar3, vc.c cVar4) {
            this.f7606a = cVar;
            this.f7607b = cVar3;
            this.f7608c = cVar4;
            this.d = cVar2;
        }
    }

    public interface e {
        void a();
    }

    public class f implements MaterialButton.b {
        public f() {
        }
    }

    public MaterialButtonToggleGroup(Context context) {
        this(context, null);
    }

    public MaterialButtonToggleGroup(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.materialButtonToggleGroupStyle);
    }

    public MaterialButtonToggleGroup(Context context, AttributeSet attributeSet, int i10) {
        super(zc.a.a(context, attributeSet, i10, R.style.Widget_MaterialComponents_MaterialButtonToggleGroup), attributeSet, i10);
        this.f7594a = new ArrayList();
        this.f7595b = new c();
        this.f7596c = new f();
        this.d = new LinkedHashSet<>();
        this.f7597e = new a();
        this.f7599g = false;
        TypedArray typedArrayD = i.d(getContext(), attributeSet, a0.a.f80w, i10, R.style.Widget_MaterialComponents_MaterialButtonToggleGroup, new int[0]);
        setSingleSelection(typedArrayD.getBoolean(2, false));
        this.f7602j = typedArrayD.getResourceId(0, -1);
        this.f7601i = typedArrayD.getBoolean(1, false);
        setChildrenDrawingOrderEnabled(true);
        typedArrayD.recycle();
        WeakHashMap<View, s> weakHashMap = n.f14736a;
        n.c.s(this, 1);
    }

    private int getFirstVisibleChildIndex() {
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            if (d(i10)) {
                return i10;
            }
        }
        return -1;
    }

    private int getLastVisibleChildIndex() {
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            if (d(childCount)) {
                return childCount;
            }
        }
        return -1;
    }

    private int getVisibleButtonCount() {
        int i10 = 0;
        for (int i11 = 0; i11 < getChildCount(); i11++) {
            if ((getChildAt(i11) instanceof MaterialButton) && d(i11)) {
                i10++;
            }
        }
        return i10;
    }

    private void setCheckedId(int i10) {
        this.f7602j = i10;
        b(i10, true);
    }

    private void setGeneratedIdIfNeeded(MaterialButton materialButton) {
        if (materialButton.getId() == -1) {
            WeakHashMap<View, s> weakHashMap = n.f14736a;
            materialButton.setId(n.d.a());
        }
    }

    private void setupButtonChild(MaterialButton materialButton) {
        materialButton.setMaxLines(1);
        materialButton.setEllipsize(TextUtils.TruncateAt.END);
        materialButton.setCheckable(true);
        materialButton.d.add(this.f7595b);
        materialButton.setOnPressedChangeListenerInternal(this.f7596c);
        materialButton.setShouldDrawSurfaceColorStroke(true);
    }

    public final void a() {
        int firstVisibleChildIndex = getFirstVisibleChildIndex();
        if (firstVisibleChildIndex == -1) {
            return;
        }
        for (int i10 = firstVisibleChildIndex + 1; i10 < getChildCount(); i10++) {
            MaterialButton materialButtonC = c(i10);
            int iMin = Math.min(materialButtonC.getStrokeWidth(), c(i10 - 1).getStrokeWidth());
            ViewGroup.LayoutParams layoutParams = materialButtonC.getLayoutParams();
            LinearLayout.LayoutParams layoutParams2 = layoutParams instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams : new LinearLayout.LayoutParams(layoutParams.width, layoutParams.height);
            if (getOrientation() == 0) {
                layoutParams2.setMarginEnd(0);
                layoutParams2.setMarginStart(-iMin);
            } else {
                layoutParams2.bottomMargin = 0;
                layoutParams2.topMargin = -iMin;
            }
            materialButtonC.setLayoutParams(layoutParams2);
        }
        if (getChildCount() == 0 || firstVisibleChildIndex == -1) {
            return;
        }
        LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) c(firstVisibleChildIndex).getLayoutParams();
        if (getOrientation() == 1) {
            layoutParams3.topMargin = 0;
            layoutParams3.bottomMargin = 0;
        } else {
            layoutParams3.setMarginEnd(0);
            layoutParams3.setMarginStart(0);
            layoutParams3.leftMargin = 0;
            layoutParams3.rightMargin = 0;
        }
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i10, ViewGroup.LayoutParams layoutParams) {
        if (!(view instanceof MaterialButton)) {
            Log.e("MaterialButtonToggleGroup", "Child views must be of type MaterialButton.");
            return;
        }
        super.addView(view, i10, layoutParams);
        MaterialButton materialButton = (MaterialButton) view;
        setGeneratedIdIfNeeded(materialButton);
        setupButtonChild(materialButton);
        if (materialButton.isChecked()) {
            f(materialButton.getId(), true);
            setCheckedId(materialButton.getId());
        }
        k shapeAppearanceModel = materialButton.getShapeAppearanceModel();
        this.f7594a.add(new d(shapeAppearanceModel.f17234e, shapeAppearanceModel.f17237h, shapeAppearanceModel.f17235f, shapeAppearanceModel.f17236g));
        n.m(materialButton, new b());
    }

    public final void b(int i10, boolean z10) {
        Iterator<e> it = this.d.iterator();
        while (it.hasNext()) {
            it.next().a();
        }
    }

    public final MaterialButton c(int i10) {
        return (MaterialButton) getChildAt(i10);
    }

    public final boolean d(int i10) {
        return getChildAt(i10).getVisibility() != 8;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        TreeMap treeMap = new TreeMap(this.f7597e);
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            treeMap.put(c(i10), Integer.valueOf(i10));
        }
        this.f7598f = (Integer[]) treeMap.values().toArray(new Integer[0]);
        super.dispatchDraw(canvas);
    }

    public final void e(int i10, boolean z10) {
        View viewFindViewById = findViewById(i10);
        if (viewFindViewById instanceof MaterialButton) {
            this.f7599g = true;
            ((MaterialButton) viewFindViewById).setChecked(z10);
            this.f7599g = false;
        }
    }

    public final boolean f(int i10, boolean z10) {
        List<Integer> checkedButtonIds = getCheckedButtonIds();
        if (this.f7601i && checkedButtonIds.isEmpty()) {
            e(i10, true);
            this.f7602j = i10;
            return false;
        }
        if (z10 && this.f7600h) {
            checkedButtonIds.remove(Integer.valueOf(i10));
            Iterator<Integer> it = checkedButtonIds.iterator();
            while (it.hasNext()) {
                int iIntValue = it.next().intValue();
                e(iIntValue, false);
                b(iIntValue, false);
            }
        }
        return true;
    }

    public final void g() {
        d dVar;
        int childCount = getChildCount();
        int firstVisibleChildIndex = getFirstVisibleChildIndex();
        int lastVisibleChildIndex = getLastVisibleChildIndex();
        for (int i10 = 0; i10 < childCount; i10++) {
            MaterialButton materialButtonC = c(i10);
            if (materialButtonC.getVisibility() != 8) {
                k shapeAppearanceModel = materialButtonC.getShapeAppearanceModel();
                shapeAppearanceModel.getClass();
                k.a aVar = new k.a(shapeAppearanceModel);
                d dVar2 = (d) this.f7594a.get(i10);
                if (firstVisibleChildIndex != lastVisibleChildIndex) {
                    boolean z10 = getOrientation() == 0;
                    vc.a aVar2 = d.f7605e;
                    if (i10 == firstVisibleChildIndex) {
                        dVar = z10 ? qc.k.e(this) ? new d(aVar2, aVar2, dVar2.f7607b, dVar2.f7608c) : new d(dVar2.f7606a, dVar2.d, aVar2, aVar2) : new d(dVar2.f7606a, aVar2, dVar2.f7607b, aVar2);
                    } else if (i10 != lastVisibleChildIndex) {
                        dVar2 = null;
                    } else if (z10) {
                        dVar = qc.k.e(this) ? new d(dVar2.f7606a, dVar2.d, aVar2, aVar2) : new d(aVar2, aVar2, dVar2.f7607b, dVar2.f7608c);
                    } else {
                        dVar = new d(aVar2, dVar2.d, aVar2, dVar2.f7608c);
                    }
                    dVar2 = dVar;
                }
                if (dVar2 == null) {
                    aVar.c(0.0f);
                } else {
                    aVar.f17245e = dVar2.f7606a;
                    aVar.f17248h = dVar2.d;
                    aVar.f17246f = dVar2.f7607b;
                    aVar.f17247g = dVar2.f7608c;
                }
                materialButtonC.setShapeAppearanceModel(new k(aVar));
            }
        }
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return MaterialButtonToggleGroup.class.getName();
    }

    public int getCheckedButtonId() {
        if (this.f7600h) {
            return this.f7602j;
        }
        return -1;
    }

    public List<Integer> getCheckedButtonIds() {
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            MaterialButton materialButtonC = c(i10);
            if (materialButtonC.isChecked()) {
                arrayList.add(Integer.valueOf(materialButtonC.getId()));
            }
        }
        return arrayList;
    }

    @Override // android.view.ViewGroup
    public final int getChildDrawingOrder(int i10, int i11) {
        Integer[] numArr = this.f7598f;
        if (numArr != null && i11 < numArr.length) {
            return numArr[i11].intValue();
        }
        Log.w("MaterialButtonToggleGroup", "Child order wasn't updated");
        return i11;
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        int i10 = this.f7602j;
        if (i10 != -1) {
            e(i10, true);
            f(i10, true);
            setCheckedId(i10);
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setCollectionInfo((AccessibilityNodeInfo.CollectionInfo) o4.b.C0173b.a(1, getVisibleButtonCount(), this.f7600h ? 1 : 2, false).f14985a);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i10, int i11) {
        g();
        a();
        super.onMeasure(i10, i11);
    }

    @Override // android.view.ViewGroup
    public final void onViewRemoved(View view) {
        super.onViewRemoved(view);
        if (view instanceof MaterialButton) {
            MaterialButton materialButton = (MaterialButton) view;
            materialButton.d.remove(this.f7595b);
            materialButton.setOnPressedChangeListenerInternal(null);
        }
        int iIndexOfChild = indexOfChild(view);
        if (iIndexOfChild >= 0) {
            this.f7594a.remove(iIndexOfChild);
        }
        g();
        a();
    }

    public void setSelectionRequired(boolean z10) {
        this.f7601i = z10;
    }

    public void setSingleSelection(int i10) {
        setSingleSelection(getResources().getBoolean(i10));
    }

    public void setSingleSelection(boolean z10) {
        if (this.f7600h != z10) {
            this.f7600h = z10;
            this.f7599g = true;
            for (int i10 = 0; i10 < getChildCount(); i10++) {
                MaterialButton materialButtonC = c(i10);
                materialButtonC.setChecked(false);
                b(materialButtonC.getId(), false);
            }
            this.f7599g = false;
            setCheckedId(-1);
        }
    }
}
