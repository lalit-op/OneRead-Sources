package r4;

import android.graphics.Rect;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.appcompat.widget.wps.fc.hpsf.Variant;
import java.util.ArrayList;
import java.util.Collections;
import java.util.WeakHashMap;
import n4.n;
import n4.s;
import t3.i;

/* JADX INFO: loaded from: classes.dex */
public abstract class a extends n4.a {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final Rect f15699n = new Rect(com.google.android.gms.common.api.a.d.API_PRIORITY_OTHER, com.google.android.gms.common.api.a.d.API_PRIORITY_OTHER, Integer.MIN_VALUE, Integer.MIN_VALUE);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final C0183a f15700o = new C0183a();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final b f15701p = new b();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final AccessibilityManager f15705h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final View f15706i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public c f15707j;
    public final Rect d = new Rect();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Rect f15702e = new Rect();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Rect f15703f = new Rect();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int[] f15704g = new int[2];

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f15708k = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f15709l = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f15710m = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: r4.a$a, reason: collision with other inner class name */
    public static class C0183a implements r4.b.a<o4.b> {
    }

    public static class b {
    }

    public class c extends o4.c {
        public c() {
        }

        @Override // o4.c
        public final o4.b a(int i10) {
            return new o4.b(AccessibilityNodeInfo.obtain(a.this.r(i10).f14968a));
        }

        @Override // o4.c
        public final o4.b b(int i10) {
            a aVar = a.this;
            int i11 = i10 == 2 ? aVar.f15708k : aVar.f15709l;
            if (i11 == Integer.MIN_VALUE) {
                return null;
            }
            return a(i11);
        }

        /* JADX WARN: Code duplicated, block: B:16:0x002c  */
        @Override // o4.c
        public final boolean c(int i10, int i11, Bundle bundle) {
            int i12;
            a aVar = a.this;
            View view = aVar.f15706i;
            if (i10 == -1) {
                WeakHashMap<View, s> weakHashMap = n.f14736a;
                return n.c.j(view, i11, bundle);
            }
            boolean z10 = true;
            if (i11 == 1) {
                return aVar.w(i10);
            }
            if (i11 == 2) {
                return aVar.j(i10);
            }
            if (i11 == 64) {
                AccessibilityManager accessibilityManager = aVar.f15705h;
                if (accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled() && (i12 = aVar.f15708k) != i10) {
                    if (i12 != Integer.MIN_VALUE) {
                        aVar.f15708k = Integer.MIN_VALUE;
                        aVar.f15706i.invalidate();
                        aVar.x(i12, 65536);
                    }
                    aVar.f15708k = i10;
                    view.invalidate();
                    aVar.x(i10, Variant.VT_RESERVED);
                } else {
                    z10 = false;
                }
            } else {
                if (i11 != 128) {
                    return aVar.s(i10, i11, bundle);
                }
                if (aVar.f15708k == i10) {
                    aVar.f15708k = Integer.MIN_VALUE;
                    view.invalidate();
                    aVar.x(i10, 65536);
                } else {
                    z10 = false;
                }
            }
            return z10;
        }
    }

    public a(View view) {
        if (view == null) {
            throw new IllegalArgumentException("View may not be null");
        }
        this.f15706i = view;
        this.f15705h = (AccessibilityManager) view.getContext().getSystemService("accessibility");
        view.setFocusable(true);
        WeakHashMap<View, s> weakHashMap = n.f14736a;
        if (n.c.c(view) == 0) {
            n.c.s(view, 1);
        }
    }

    @Override // n4.a
    public final o4.c b(View view) {
        if (this.f15707j == null) {
            this.f15707j = new c();
        }
        return this.f15707j;
    }

    @Override // n4.a
    public final void c(View view, AccessibilityEvent accessibilityEvent) {
        super.c(view, accessibilityEvent);
    }

    @Override // n4.a
    public final void d(View view, o4.b bVar) {
        this.f14715a.onInitializeAccessibilityNodeInfo(view, bVar.f14968a);
        t(bVar);
    }

    public final boolean j(int i10) {
        if (this.f15709l != i10) {
            return false;
        }
        this.f15709l = Integer.MIN_VALUE;
        v(i10, false);
        x(i10, 8);
        return true;
    }

    public final AccessibilityEvent k(int i10, int i11) {
        View view = this.f15706i;
        if (i10 == -1) {
            AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(i11);
            view.onInitializeAccessibilityEvent(accessibilityEventObtain);
            return accessibilityEventObtain;
        }
        AccessibilityEvent accessibilityEventObtain2 = AccessibilityEvent.obtain(i11);
        o4.b bVarR = r(i10);
        accessibilityEventObtain2.getText().add(bVarR.e());
        AccessibilityNodeInfo accessibilityNodeInfo = bVarR.f14968a;
        accessibilityEventObtain2.setContentDescription(accessibilityNodeInfo.getContentDescription());
        accessibilityEventObtain2.setScrollable(accessibilityNodeInfo.isScrollable());
        accessibilityEventObtain2.setPassword(accessibilityNodeInfo.isPassword());
        accessibilityEventObtain2.setEnabled(accessibilityNodeInfo.isEnabled());
        accessibilityEventObtain2.setChecked(accessibilityNodeInfo.isChecked());
        if (accessibilityEventObtain2.getText().isEmpty() && accessibilityEventObtain2.getContentDescription() == null) {
            throw new RuntimeException("Callbacks must add text or a content description in populateEventForVirtualViewId()");
        }
        accessibilityEventObtain2.setClassName(accessibilityNodeInfo.getClassName());
        accessibilityEventObtain2.setSource(view, i10);
        accessibilityEventObtain2.setPackageName(view.getContext().getPackageName());
        return accessibilityEventObtain2;
    }

    public final o4.b l(int i10) {
        AccessibilityNodeInfo accessibilityNodeInfo;
        AccessibilityNodeInfo accessibilityNodeInfoObtain = AccessibilityNodeInfo.obtain();
        o4.b bVar = new o4.b(accessibilityNodeInfoObtain);
        accessibilityNodeInfoObtain.setEnabled(true);
        accessibilityNodeInfoObtain.setFocusable(true);
        bVar.g("android.view.View");
        Rect rect = f15699n;
        accessibilityNodeInfoObtain.setBoundsInParent(rect);
        accessibilityNodeInfoObtain.setBoundsInScreen(rect);
        bVar.f14969b = -1;
        View view = this.f15706i;
        accessibilityNodeInfoObtain.setParent(view);
        u(i10, bVar);
        if (bVar.e() == null && accessibilityNodeInfoObtain.getContentDescription() == null) {
            throw new RuntimeException("Callbacks must add text or a content description in populateNodeForVirtualViewId()");
        }
        Rect rect2 = this.f15702e;
        bVar.d(rect2);
        if (rect2.equals(rect)) {
            throw new RuntimeException("Callbacks must set parent bounds in populateNodeForVirtualViewId()");
        }
        int actions = accessibilityNodeInfoObtain.getActions();
        if ((actions & 64) != 0) {
            throw new RuntimeException("Callbacks must not add ACTION_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
        }
        if ((actions & 128) != 0) {
            throw new RuntimeException("Callbacks must not add ACTION_CLEAR_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
        }
        accessibilityNodeInfoObtain.setPackageName(view.getContext().getPackageName());
        bVar.f14970c = i10;
        accessibilityNodeInfoObtain.setSource(view, i10);
        boolean z10 = false;
        if (this.f15708k == i10) {
            accessibilityNodeInfoObtain.setAccessibilityFocused(true);
            bVar.a(128);
        } else {
            accessibilityNodeInfoObtain.setAccessibilityFocused(false);
            bVar.a(64);
        }
        boolean z11 = this.f15709l == i10;
        if (z11) {
            bVar.a(2);
        } else if (accessibilityNodeInfoObtain.isFocusable()) {
            bVar.a(1);
        }
        accessibilityNodeInfoObtain.setFocused(z11);
        int[] iArr = this.f15704g;
        view.getLocationOnScreen(iArr);
        Rect rect3 = this.d;
        accessibilityNodeInfoObtain.getBoundsInScreen(rect3);
        if (rect3.equals(rect)) {
            bVar.d(rect3);
            if (bVar.f14969b != -1) {
                o4.b bVar2 = new o4.b(AccessibilityNodeInfo.obtain());
                int i11 = bVar.f14969b;
                while (true) {
                    accessibilityNodeInfo = bVar2.f14968a;
                    if (i11 == -1) {
                        break;
                    }
                    bVar2.f14969b = -1;
                    accessibilityNodeInfo.setParent(view, -1);
                    accessibilityNodeInfo.setBoundsInParent(rect);
                    u(i11, bVar2);
                    bVar2.d(rect2);
                    rect3.offset(rect2.left, rect2.top);
                    i11 = bVar2.f14969b;
                }
                accessibilityNodeInfo.recycle();
            }
            rect3.offset(iArr[0] - view.getScrollX(), iArr[1] - view.getScrollY());
        }
        Rect rect4 = this.f15703f;
        if (view.getLocalVisibleRect(rect4)) {
            rect4.offset(iArr[0] - view.getScrollX(), iArr[1] - view.getScrollY());
            if (rect3.intersect(rect4)) {
                AccessibilityNodeInfo accessibilityNodeInfo2 = bVar.f14968a;
                accessibilityNodeInfo2.setBoundsInScreen(rect3);
                if (!rect3.isEmpty() && view.getWindowVisibility() == 0) {
                    do {
                        Object parent = view.getParent();
                        if (!(parent instanceof View)) {
                            if (parent == null) {
                                break;
                            }
                            z10 = true;
                            break;
                        }
                        view = (View) parent;
                        if (view.getAlpha() <= 0.0f) {
                            break;
                        }
                    } while (view.getVisibility() == 0);
                }
                if (z10) {
                    accessibilityNodeInfo2.setVisibleToUser(true);
                }
            }
        }
        return bVar;
    }

    public final boolean m(MotionEvent motionEvent) {
        AccessibilityManager accessibilityManager = this.f15705h;
        if (!accessibilityManager.isEnabled() || !accessibilityManager.isTouchExplorationEnabled()) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action == 7 || action == 9) {
            int iN = n(motionEvent.getX(), motionEvent.getY());
            y(iN);
            return iN != Integer.MIN_VALUE;
        }
        if (action != 10 || this.f15710m == Integer.MIN_VALUE) {
            return false;
        }
        y(Integer.MIN_VALUE);
        return true;
    }

    public abstract int n(float f10, float f11);

    public abstract void o(ArrayList arrayList);

    public final void p(int i10) {
        View view;
        ViewParent parent;
        if (i10 == Integer.MIN_VALUE || !this.f15705h.isEnabled() || (parent = (view = this.f15706i).getParent()) == null) {
            return;
        }
        AccessibilityEvent accessibilityEventK = k(i10, 2048);
        accessibilityEventK.setContentChangeTypes(0);
        parent.requestSendAccessibilityEvent(view, accessibilityEventK);
    }

    /* JADX WARN: Code duplicated, block: B:127:0x013c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:128:0x013c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:52:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:55:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:58:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:67:0x0111  */
    /* JADX WARN: Code duplicated, block: B:70:0x0134  */
    /* JADX WARN: Code duplicated, block: B:72:0x0137  */
    public final boolean q(int i10, Rect rect) {
        Object obj;
        o4.b bVar;
        int i11;
        int i12;
        int iWidth;
        int iF;
        Rect rect2;
        int i13;
        o4.b bVar2;
        o4.b bVar3;
        boolean z10;
        int i14;
        int iD;
        int iE;
        int iHeight;
        ArrayList arrayList = new ArrayList();
        o(arrayList);
        i iVar = new i();
        for (int i15 = 0; i15 < arrayList.size(); i15++) {
            iVar.e(i15, l(i15));
        }
        int i16 = this.f15709l;
        int i17 = Integer.MIN_VALUE;
        o4.b bVar4 = i16 == Integer.MIN_VALUE ? null : (o4.b) iVar.d(i16, null);
        C0183a c0183a = f15700o;
        b bVar5 = f15701p;
        View view = this.f15706i;
        if (i10 == 1 || i10 == 2) {
            WeakHashMap<View, s> weakHashMap = n.f14736a;
            boolean z11 = n.d.d(view) == 1;
            bVar5.getClass();
            int iF2 = iVar.f();
            ArrayList arrayList2 = new ArrayList(iF2);
            for (int i18 = 0; i18 < iF2; i18++) {
                arrayList2.add((o4.b) iVar.g(i18));
            }
            Collections.sort(arrayList2, new r4.b.C0184b(z11, c0183a));
            if (i10 == 1) {
                int size = arrayList2.size();
                if (bVar4 != null) {
                    size = arrayList2.indexOf(bVar4);
                }
                int i19 = size - 1;
                obj = i19 >= 0 ? arrayList2.get(i19) : null;
            } else {
                if (i10 != 2) {
                    throw new IllegalArgumentException("direction must be one of {FOCUS_FORWARD, FOCUS_BACKWARD}.");
                }
                int size2 = arrayList2.size();
                int iLastIndexOf = (bVar4 == null ? -1 : arrayList2.lastIndexOf(bVar4)) + 1;
                obj = iLastIndexOf < size2 ? arrayList2.get(iLastIndexOf) : null;
            }
            bVar = (o4.b) obj;
        } else {
            if (i10 != 17 && i10 != 33 && i10 != 66 && i10 != 130) {
                throw new IllegalArgumentException("direction must be one of {FOCUS_FORWARD, FOCUS_BACKWARD, FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
            }
            Rect rect3 = new Rect();
            int i20 = this.f15709l;
            if (i20 != Integer.MIN_VALUE) {
                r(i20).d(rect3);
            } else if (rect != null) {
                rect3.set(rect);
            } else {
                int width = view.getWidth();
                int height = view.getHeight();
                if (i10 == 17) {
                    rect3.set(width, 0, width, height);
                } else if (i10 == 33) {
                    rect3.set(0, height, width, height);
                } else if (i10 == 66) {
                    rect3.set(-1, 0, -1, height);
                } else {
                    if (i10 != 130) {
                        throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                    }
                    rect3.set(0, -1, width, -1);
                }
            }
            Rect rect4 = new Rect(rect3);
            if (i10 != 17) {
                if (i10 == 33) {
                    iHeight = rect3.height() + 1;
                } else if (i10 == 66) {
                    iWidth = -(rect3.width() + 1);
                    i12 = 0;
                } else {
                    if (i10 != 130) {
                        throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                    }
                    iHeight = -(rect3.height() + 1);
                }
                rect4.offset(0, iHeight);
                bVar5.getClass();
                iF = iVar.f();
                rect2 = new Rect();
                bVar2 = null;
                for (i13 = 0; i13 < iF; i13++) {
                    bVar3 = (o4.b) iVar.g(i13);
                    if (bVar3 == bVar4) {
                        c0183a.getClass();
                        bVar3.d(rect2);
                        if (r4.b.c(i10, rect3, rect2)) {
                            if (r4.b.c(i10, rect3, rect4) && !r4.b.a(i10, rect3, rect2, rect4)) {
                                if (!r4.b.a(i10, rect3, rect4, rect2)) {
                                    int iD2 = r4.b.d(i10, rect3, rect2);
                                    int iE2 = r4.b.e(i10, rect3, rect2);
                                    i14 = (iE2 * iE2) + (iD2 * 13 * iD2);
                                    iD = r4.b.d(i10, rect3, rect4);
                                    iE = r4.b.e(i10, rect3, rect4);
                                    if (i14 < (iE * iE) + (iD * 13 * iD)) {
                                    }
                                }
                                z10 = false;
                            }
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        if (z10) {
                            rect4.set(rect2);
                            bVar2 = bVar3;
                        }
                    }
                }
                bVar = bVar2;
            } else {
                i12 = 0;
                iWidth = rect3.width() + 1;
            }
            rect4.offset(iWidth, i12);
            bVar5.getClass();
            iF = iVar.f();
            rect2 = new Rect();
            bVar2 = null;
            while (i13 < iF) {
                bVar3 = (o4.b) iVar.g(i13);
                if (bVar3 == bVar4) {
                    c0183a.getClass();
                    bVar3.d(rect2);
                    if (r4.b.c(i10, rect3, rect2)) {
                        if (r4.b.c(i10, rect3, rect4)) {
                            if (!r4.b.a(i10, rect3, rect4, rect2)) {
                                int iD3 = r4.b.d(i10, rect3, rect2);
                                int iE3 = r4.b.e(i10, rect3, rect2);
                                i14 = (iE3 * iE3) + (iD3 * 13 * iD3);
                                iD = r4.b.d(i10, rect3, rect4);
                                iE = r4.b.e(i10, rect3, rect4);
                                if (i14 < (iE * iE) + (iD * 13 * iD)) {
                                }
                            }
                            z10 = false;
                        }
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (z10) {
                        rect4.set(rect2);
                        bVar2 = bVar3;
                    }
                }
            }
            bVar = bVar2;
        }
        if (bVar != null) {
            if (iVar.f16214a) {
                iVar.c();
            }
            int i21 = 0;
            while (true) {
                if (i21 >= iVar.d) {
                    i11 = -1;
                    break;
                }
                if (iVar.f16216c[i21] == bVar) {
                    i11 = i21;
                    break;
                }
                i21++;
            }
            if (iVar.f16214a) {
                iVar.c();
            }
            i17 = iVar.f16215b[i11];
        }
        return w(i17);
    }

    public final o4.b r(int i10) {
        if (i10 != -1) {
            return l(i10);
        }
        View view = this.f15706i;
        AccessibilityNodeInfo accessibilityNodeInfoObtain = AccessibilityNodeInfo.obtain(view);
        o4.b bVar = new o4.b(accessibilityNodeInfoObtain);
        WeakHashMap<View, s> weakHashMap = n.f14736a;
        view.onInitializeAccessibilityNodeInfo(accessibilityNodeInfoObtain);
        ArrayList arrayList = new ArrayList();
        o(arrayList);
        if (accessibilityNodeInfoObtain.getChildCount() > 0 && arrayList.size() > 0) {
            throw new RuntimeException("Views cannot have both real and virtual children");
        }
        int size = arrayList.size();
        for (int i11 = 0; i11 < size; i11++) {
            bVar.f14968a.addChild(view, ((Integer) arrayList.get(i11)).intValue());
        }
        return bVar;
    }

    public abstract boolean s(int i10, int i11, Bundle bundle);

    public void t(o4.b bVar) {
    }

    public abstract void u(int i10, o4.b bVar);

    public void v(int i10, boolean z10) {
    }

    public final boolean w(int i10) {
        int i11;
        View view = this.f15706i;
        if ((!view.isFocused() && !view.requestFocus()) || (i11 = this.f15709l) == i10) {
            return false;
        }
        if (i11 != Integer.MIN_VALUE) {
            j(i11);
        }
        this.f15709l = i10;
        v(i10, true);
        x(i10, 8);
        return true;
    }

    public final void x(int i10, int i11) {
        View view;
        ViewParent parent;
        if (i10 == Integer.MIN_VALUE || !this.f15705h.isEnabled() || (parent = (view = this.f15706i).getParent()) == null) {
            return;
        }
        parent.requestSendAccessibilityEvent(view, k(i10, i11));
    }

    public final void y(int i10) {
        int i11 = this.f15710m;
        if (i11 == i10) {
            return;
        }
        this.f15710m = i10;
        x(i10, 128);
        x(i11, 256);
    }
}
