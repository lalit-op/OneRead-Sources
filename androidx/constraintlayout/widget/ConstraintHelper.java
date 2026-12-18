package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import com.google.ads.mediation.facebook.FacebookMediationAdapter;
import java.util.Arrays;
import java.util.HashMap;
import x3.b;
import z3.c;

/* JADX INFO: loaded from: classes.dex */
public abstract class ConstraintHelper extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int[] f3364a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f3365b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f3366c;
    public b d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f3367e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public View[] f3368f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final HashMap<Integer, String> f3369g;

    public ConstraintHelper(Context context) {
        super(context);
        this.f3364a = new int[32];
        this.f3368f = null;
        this.f3369g = new HashMap<>();
        this.f3366c = context;
        k(null);
    }

    public ConstraintHelper(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f3364a = new int[32];
        this.f3368f = null;
        this.f3369g = new HashMap<>();
        this.f3366c = context;
        k(attributeSet);
    }

    public ConstraintHelper(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f3364a = new int[32];
        this.f3368f = null;
        this.f3369g = new HashMap<>();
        this.f3366c = context;
        k(attributeSet);
    }

    public final void e(String str) {
        if (str == null || str.length() == 0 || this.f3366c == null) {
            return;
        }
        String strTrim = str.trim();
        if (getParent() instanceof ConstraintLayout) {
        }
        int i10 = i(strTrim);
        if (i10 != 0) {
            this.f3369g.put(Integer.valueOf(i10), strTrim);
            f(i10);
        } else {
            Log.w("ConstraintHelper", "Could not find id of \"" + strTrim + "\"");
        }
    }

    public final void f(int i10) {
        if (i10 == getId()) {
            return;
        }
        int i11 = this.f3365b + 1;
        int[] iArr = this.f3364a;
        if (i11 > iArr.length) {
            this.f3364a = Arrays.copyOf(iArr, iArr.length * 2);
        }
        int[] iArr2 = this.f3364a;
        int i12 = this.f3365b;
        iArr2[i12] = i10;
        this.f3365b = i12 + 1;
    }

    public final void g() {
        ViewParent parent = getParent();
        if (parent == null || !(parent instanceof ConstraintLayout)) {
            return;
        }
        ConstraintLayout constraintLayout = (ConstraintLayout) parent;
        int visibility = getVisibility();
        float elevation = getElevation();
        for (int i10 = 0; i10 < this.f3365b; i10++) {
            View viewB = constraintLayout.b(this.f3364a[i10]);
            if (viewB != null) {
                viewB.setVisibility(visibility);
                if (elevation > 0.0f) {
                    viewB.setTranslationZ(viewB.getTranslationZ() + elevation);
                }
            }
        }
    }

    public int[] getReferencedIds() {
        return Arrays.copyOf(this.f3364a, this.f3365b);
    }

    public final int h(ConstraintLayout constraintLayout, String str) {
        Resources resources;
        String resourceEntryName;
        if (str == null || constraintLayout == null || (resources = this.f3366c.getResources()) == null) {
            return 0;
        }
        int childCount = constraintLayout.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = constraintLayout.getChildAt(i10);
            if (childAt.getId() != -1) {
                try {
                    resourceEntryName = resources.getResourceEntryName(childAt.getId());
                } catch (Resources.NotFoundException unused) {
                    resourceEntryName = null;
                }
                if (str.equals(resourceEntryName)) {
                    return childAt.getId();
                }
            }
        }
        return 0;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x003a  */
    public final int i(String str) {
        int iH;
        HashMap<String, Integer> map;
        ConstraintLayout constraintLayout = getParent() instanceof ConstraintLayout ? (ConstraintLayout) getParent() : null;
        if (!isInEditMode() || constraintLayout == null) {
            iH = 0;
        } else {
            Integer num = ((str instanceof String) && (map = constraintLayout.f3382m) != null && map.containsKey(str)) ? constraintLayout.f3382m.get(str) : null;
            if (num instanceof Integer) {
                iH = num.intValue();
            } else {
                iH = 0;
            }
        }
        if (iH == 0 && constraintLayout != null) {
            iH = h(constraintLayout, str);
        }
        if (iH == 0) {
            try {
                iH = c.class.getField(str).getInt(null);
            } catch (Exception unused) {
            }
        }
        if (iH != 0) {
            return iH;
        }
        Context context = this.f3366c;
        return context.getResources().getIdentifier(str, FacebookMediationAdapter.KEY_ID, context.getPackageName());
    }

    public final View[] j(ConstraintLayout constraintLayout) {
        View[] viewArr = this.f3368f;
        if (viewArr == null || viewArr.length != this.f3365b) {
            this.f3368f = new View[this.f3365b];
        }
        for (int i10 = 0; i10 < this.f3365b; i10++) {
            this.f3368f[i10] = constraintLayout.b(this.f3364a[i10]);
        }
        return this.f3368f;
    }

    public void k(AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, wc.a.f18506c);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == 19) {
                    String string = typedArrayObtainStyledAttributes.getString(index);
                    this.f3367e = string;
                    setIds(string);
                }
            }
        }
    }

    public void l(a.C0021a c0021a, b bVar, Constraints.a aVar, SparseArray sparseArray) {
        a.b bVar2 = c0021a.d;
        int[] iArr = bVar2.f3460e0;
        int i10 = 0;
        if (iArr != null) {
            setReferencedIds(iArr);
        } else {
            String str = bVar2.f3462f0;
            if (str != null && str.length() > 0) {
                String[] strArrSplit = bVar2.f3462f0.split(",");
                getContext();
                int[] iArrCopyOf = new int[strArrSplit.length];
                int i11 = 0;
                for (String str2 : strArrSplit) {
                    int i12 = i(str2.trim());
                    if (i12 != 0) {
                        iArrCopyOf[i11] = i12;
                        i11++;
                    }
                }
                if (i11 != strArrSplit.length) {
                    iArrCopyOf = Arrays.copyOf(iArrCopyOf, i11);
                }
                bVar2.f3460e0 = iArrCopyOf;
            }
        }
        bVar.b();
        if (bVar2.f3460e0 == null) {
            return;
        }
        while (true) {
            int[] iArr2 = bVar2.f3460e0;
            if (i10 >= iArr2.length) {
                return;
            }
            ConstraintWidget constraintWidget = (ConstraintWidget) sparseArray.get(iArr2[i10]);
            if (constraintWidget != null) {
                bVar.a(constraintWidget);
            }
            i10++;
        }
    }

    public void m(ConstraintWidget constraintWidget, boolean z10) {
    }

    public void n() {
    }

    public void o(ConstraintLayout constraintLayout) {
    }

    @Override // android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        String str = this.f3367e;
        if (str != null) {
            setIds(str);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
    }

    @Override // android.view.View
    public void onMeasure(int i10, int i11) {
        setMeasuredDimension(0, 0);
    }

    public final void p() {
        if (this.d == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams instanceof ConstraintLayout.b) {
            ((ConstraintLayout.b) layoutParams).f3407l0 = this.d;
        }
    }

    public void setIds(String str) {
        this.f3367e = str;
        if (str == null) {
            return;
        }
        int i10 = 0;
        this.f3365b = 0;
        while (true) {
            int iIndexOf = str.indexOf(44, i10);
            if (iIndexOf == -1) {
                e(str.substring(i10));
                return;
            } else {
                e(str.substring(i10, iIndexOf));
                i10 = iIndexOf + 1;
            }
        }
    }

    public void setReferencedIds(int[] iArr) {
        this.f3367e = null;
        this.f3365b = 0;
        for (int i10 : iArr) {
            f(i10);
        }
    }
}
