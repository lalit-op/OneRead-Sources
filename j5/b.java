package j5;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TypeConverter;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import java.util.HashMap;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class b extends j5.h {
    public static final d A;
    public static final e B;
    public static final f C;
    public static final String[] x = {"android:changeBounds:bounds", "android:changeBounds:clip", "android:changeBounds:parent", "android:changeBounds:windowX", "android:changeBounds:windowY"};

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final C0137b f12760y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final c f12761z;

    public static class a extends Property<Drawable, PointF> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Rect f12762a;

        public a() {
            super(PointF.class, "boundsOrigin");
            this.f12762a = new Rect();
        }

        @Override // android.util.Property
        public final PointF get(Drawable drawable) {
            Rect rect = this.f12762a;
            drawable.copyBounds(rect);
            return new PointF(rect.left, rect.top);
        }

        @Override // android.util.Property
        public final void set(Drawable drawable, PointF pointF) {
            Drawable drawable2 = drawable;
            PointF pointF2 = pointF;
            Rect rect = this.f12762a;
            drawable2.copyBounds(rect);
            rect.offsetTo(Math.round(pointF2.x), Math.round(pointF2.y));
            drawable2.setBounds(rect);
        }
    }

    /* JADX INFO: renamed from: j5.b$b, reason: collision with other inner class name */
    public static class C0137b extends Property<i, PointF> {
        public C0137b() {
            super(PointF.class, "topLeft");
        }

        @Override // android.util.Property
        public final /* bridge */ /* synthetic */ PointF get(i iVar) {
            return null;
        }

        @Override // android.util.Property
        public final void set(i iVar, PointF pointF) {
            i iVar2 = iVar;
            PointF pointF2 = pointF;
            iVar2.getClass();
            iVar2.f12765a = Math.round(pointF2.x);
            int iRound = Math.round(pointF2.y);
            iVar2.f12766b = iRound;
            int i10 = iVar2.f12769f + 1;
            iVar2.f12769f = i10;
            if (i10 == iVar2.f12770g) {
                q.a(iVar2.f12768e, iVar2.f12765a, iRound, iVar2.f12767c, iVar2.d);
                iVar2.f12769f = 0;
                iVar2.f12770g = 0;
            }
        }
    }

    public static class c extends Property<i, PointF> {
        public c() {
            super(PointF.class, "bottomRight");
        }

        @Override // android.util.Property
        public final /* bridge */ /* synthetic */ PointF get(i iVar) {
            return null;
        }

        @Override // android.util.Property
        public final void set(i iVar, PointF pointF) {
            i iVar2 = iVar;
            PointF pointF2 = pointF;
            iVar2.getClass();
            iVar2.f12767c = Math.round(pointF2.x);
            int iRound = Math.round(pointF2.y);
            iVar2.d = iRound;
            int i10 = iVar2.f12770g + 1;
            iVar2.f12770g = i10;
            if (iVar2.f12769f == i10) {
                q.a(iVar2.f12768e, iVar2.f12765a, iVar2.f12766b, iVar2.f12767c, iRound);
                iVar2.f12769f = 0;
                iVar2.f12770g = 0;
            }
        }
    }

    public static class d extends Property<View, PointF> {
        public d() {
            super(PointF.class, "bottomRight");
        }

        @Override // android.util.Property
        public final /* bridge */ /* synthetic */ PointF get(View view) {
            return null;
        }

        @Override // android.util.Property
        public final void set(View view, PointF pointF) {
            View view2 = view;
            PointF pointF2 = pointF;
            q.a(view2, view2.getLeft(), view2.getTop(), Math.round(pointF2.x), Math.round(pointF2.y));
        }
    }

    public static class e extends Property<View, PointF> {
        public e() {
            super(PointF.class, "topLeft");
        }

        @Override // android.util.Property
        public final /* bridge */ /* synthetic */ PointF get(View view) {
            return null;
        }

        @Override // android.util.Property
        public final void set(View view, PointF pointF) {
            View view2 = view;
            PointF pointF2 = pointF;
            q.a(view2, Math.round(pointF2.x), Math.round(pointF2.y), view2.getRight(), view2.getBottom());
        }
    }

    public static class f extends Property<View, PointF> {
        public f() {
            super(PointF.class, "position");
        }

        @Override // android.util.Property
        public final /* bridge */ /* synthetic */ PointF get(View view) {
            return null;
        }

        @Override // android.util.Property
        public final void set(View view, PointF pointF) {
            View view2 = view;
            PointF pointF2 = pointF;
            int iRound = Math.round(pointF2.x);
            int iRound2 = Math.round(pointF2.y);
            q.a(view2, iRound, iRound2, view2.getWidth() + iRound, view2.getHeight() + iRound2);
        }
    }

    public class g extends AnimatorListenerAdapter {
        private i mViewBounds;

        public g(i iVar) {
            this.mViewBounds = iVar;
        }
    }

    public class h extends k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f12763a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ ViewGroup f12764b;

        public h(ViewGroup viewGroup) {
            this.f12764b = viewGroup;
        }

        @Override // j5.k, j5.h.d
        public final void a() {
            p.a(this.f12764b, false);
        }

        @Override // j5.k, j5.h.d
        public final void b() {
            p.a(this.f12764b, false);
            this.f12763a = true;
        }

        @Override // j5.k, j5.h.d
        public final void d() {
            p.a(this.f12764b, true);
        }

        @Override // j5.h.d
        public final void e(j5.h hVar) {
            if (!this.f12763a) {
                p.a(this.f12764b, false);
            }
            hVar.v(this);
        }
    }

    public static class i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f12765a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f12766b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f12767c;
        public int d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final View f12768e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f12769f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f12770g;

        public i(View view) {
            this.f12768e = view;
        }
    }

    static {
        new a();
        f12760y = new C0137b();
        f12761z = new c();
        A = new d();
        B = new e();
        C = new f();
    }

    public final void H(o oVar) {
        WeakHashMap<View, n4.s> weakHashMap = n4.n.f14736a;
        View view = oVar.f12825b;
        if (!n4.n.f.c(view) && view.getWidth() == 0 && view.getHeight() == 0) {
            return;
        }
        HashMap map = oVar.f12824a;
        map.put("android:changeBounds:bounds", new Rect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom()));
        map.put("android:changeBounds:parent", view.getParent());
    }

    @Override // j5.h
    public final void d(o oVar) {
        H(oVar);
    }

    @Override // j5.h
    public final void g(o oVar) {
        H(oVar);
    }

    /* JADX WARN: Code duplicated, block: B:47:0x010e  */
    @Override // j5.h
    public final Animator k(ViewGroup viewGroup, o oVar, o oVar2) {
        int i10;
        b bVar;
        Path pathU;
        Property property;
        Animator animatorOfObject;
        if (oVar == null || oVar2 == null) {
            return null;
        }
        HashMap map = oVar.f12824a;
        HashMap map2 = oVar2.f12824a;
        ViewGroup viewGroup2 = (ViewGroup) map.get("android:changeBounds:parent");
        ViewGroup viewGroup3 = (ViewGroup) map2.get("android:changeBounds:parent");
        if (viewGroup2 == null || viewGroup3 == null) {
            return null;
        }
        Rect rect = (Rect) map.get("android:changeBounds:bounds");
        Rect rect2 = (Rect) map2.get("android:changeBounds:bounds");
        int i11 = rect.left;
        int i12 = rect2.left;
        int i13 = rect.top;
        int i14 = rect2.top;
        int i15 = rect.right;
        int i16 = rect2.right;
        int i17 = rect.bottom;
        int i18 = rect2.bottom;
        int i19 = i15 - i11;
        int i20 = i17 - i13;
        int i21 = i16 - i12;
        int i22 = i18 - i14;
        Rect rect3 = (Rect) map.get("android:changeBounds:clip");
        Rect rect4 = (Rect) map2.get("android:changeBounds:clip");
        if ((i19 == 0 || i20 == 0) && (i21 == 0 || i22 == 0)) {
            i10 = 0;
        } else {
            i10 = (i11 == i12 && i13 == i14) ? 0 : 1;
            if (i15 != i16 || i17 != i18) {
                i10++;
            }
        }
        if ((rect3 != null && !rect3.equals(rect4)) || (rect3 == null && rect4 != null)) {
            i10++;
        }
        int i23 = i10;
        if (i23 <= 0) {
            return null;
        }
        View view = oVar2.f12825b;
        q.a(view, i11, i13, i15, i17);
        if (i23 == 2) {
            if (i19 == i21 && i20 == i22) {
                bVar = this;
                pathU = bVar.t.u(i11, i13, i12, i14);
                property = C;
            } else {
                bVar = this;
                i iVar = new i(view);
                ObjectAnimator objectAnimatorOfObject = ObjectAnimator.ofObject(iVar, f12760y, (TypeConverter) null, bVar.t.u(i11, i13, i12, i14));
                ObjectAnimator objectAnimatorOfObject2 = ObjectAnimator.ofObject(iVar, f12761z, (TypeConverter) null, bVar.t.u(i15, i17, i16, i18));
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.playTogether(objectAnimatorOfObject, objectAnimatorOfObject2);
                animatorSet.addListener(new g(iVar));
                animatorOfObject = animatorSet;
            }
            if (view.getParent() instanceof ViewGroup) {
                ViewGroup viewGroup4 = (ViewGroup) view.getParent();
                p.a(viewGroup4, true);
                bVar.a(new h(viewGroup4));
            }
            return animatorOfObject;
        }
        bVar = this;
        if (i11 == i12 && i13 == i14) {
            pathU = bVar.t.u(i15, i17, i16, i18);
            property = A;
        } else {
            pathU = bVar.t.u(i11, i13, i12, i14);
            property = B;
        }
        animatorOfObject = ObjectAnimator.ofObject(view, (Property<View, V>) property, (TypeConverter) null, pathU);
        if (view.getParent() instanceof ViewGroup) {
            ViewGroup viewGroup5 = (ViewGroup) view.getParent();
            p.a(viewGroup5, true);
            bVar.a(new h(viewGroup5));
        }
        return animatorOfObject;
    }

    @Override // j5.h
    public final String[] p() {
        return x;
    }
}
