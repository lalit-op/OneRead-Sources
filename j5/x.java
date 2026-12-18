package j5;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class x extends h {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final String[] f12838y = {"android:visibility:visibility", "android:visibility:parent"};
    public int x = 3;

    public static class a extends AnimatorListenerAdapter implements h.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final View f12839a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f12840b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final ViewGroup f12841c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f12842e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f12843f = false;
        public final boolean d = true;

        public a(View view, int i10) {
            this.f12839a = view;
            this.f12840b = i10;
            this.f12841c = (ViewGroup) view.getParent();
            f(true);
        }

        @Override // j5.h.d
        public final void a() {
            f(false);
        }

        @Override // j5.h.d
        public final void b() {
        }

        @Override // j5.h.d
        public final void c() {
        }

        @Override // j5.h.d
        public final void d() {
            f(true);
        }

        @Override // j5.h.d
        public final void e(h hVar) {
            if (!this.f12843f) {
                q.f12828a.i0(this.f12840b, this.f12839a);
                ViewGroup viewGroup = this.f12841c;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
            f(false);
            hVar.v(this);
        }

        public final void f(boolean z10) {
            ViewGroup viewGroup;
            if (!this.d || this.f12842e == z10 || (viewGroup = this.f12841c) == null) {
                return;
            }
            this.f12842e = z10;
            p.a(viewGroup, z10);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
            this.f12843f = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            if (!this.f12843f) {
                q.f12828a.i0(this.f12840b, this.f12839a);
                ViewGroup viewGroup = this.f12841c;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
            f(false);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public final void onAnimationPause(Animator animator) {
            if (this.f12843f) {
                return;
            }
            q.f12828a.i0(this.f12840b, this.f12839a);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public final void onAnimationResume(Animator animator) {
            if (this.f12843f) {
                return;
            }
            q.f12828a.i0(0, this.f12839a);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f12844a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f12845b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f12846c;
        public int d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public ViewGroup f12847e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public ViewGroup f12848f;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0052  */
    /* JADX WARN: Code duplicated, block: B:39:0x0089  */
    /* JADX WARN: Code duplicated, block: B:7:0x002f  */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x006d, code lost:
    
        if (r9 == 0) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0077, code lost:
    
        if (r0.f12847e == null) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0087, code lost:
    
        if (r0.f12846c == 0) goto L39;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static j5.x.b I(j5.o r8, j5.o r9) {
        /*
            j5.x$b r0 = new j5.x$b
            r0.<init>()
            r1 = 0
            r0.f12844a = r1
            r0.f12845b = r1
            java.lang.String r2 = "android:visibility:parent"
            r3 = 0
            r4 = -1
            java.lang.String r5 = "android:visibility:visibility"
            if (r8 == 0) goto L2f
            java.util.HashMap r6 = r8.f12824a
            boolean r7 = r6.containsKey(r5)
            if (r7 == 0) goto L2f
            java.lang.Object r7 = r6.get(r5)
            java.lang.Integer r7 = (java.lang.Integer) r7
            int r7 = r7.intValue()
            r0.f12846c = r7
            java.lang.Object r6 = r6.get(r2)
            android.view.ViewGroup r6 = (android.view.ViewGroup) r6
            r0.f12847e = r6
            goto L33
        L2f:
            r0.f12846c = r4
            r0.f12847e = r3
        L33:
            if (r9 == 0) goto L52
            java.util.HashMap r6 = r9.f12824a
            boolean r7 = r6.containsKey(r5)
            if (r7 == 0) goto L52
            java.lang.Object r3 = r6.get(r5)
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r3 = r3.intValue()
            r0.d = r3
            java.lang.Object r2 = r6.get(r2)
            android.view.ViewGroup r2 = (android.view.ViewGroup) r2
            r0.f12848f = r2
            goto L56
        L52:
            r0.d = r4
            r0.f12848f = r3
        L56:
            r2 = 1
            if (r8 == 0) goto L7a
            if (r9 == 0) goto L7a
            int r8 = r0.f12846c
            int r9 = r0.d
            if (r8 != r9) goto L68
            android.view.ViewGroup r3 = r0.f12847e
            android.view.ViewGroup r4 = r0.f12848f
            if (r3 != r4) goto L68
            return r0
        L68:
            if (r8 == r9) goto L70
            if (r8 != 0) goto L6d
            goto L89
        L6d:
            if (r9 != 0) goto L8d
            goto L80
        L70:
            android.view.ViewGroup r8 = r0.f12848f
            if (r8 != 0) goto L75
            goto L89
        L75:
            android.view.ViewGroup r8 = r0.f12847e
            if (r8 != 0) goto L8d
            goto L80
        L7a:
            if (r8 != 0) goto L83
            int r8 = r0.d
            if (r8 != 0) goto L83
        L80:
            r0.f12845b = r2
            goto L8b
        L83:
            if (r9 != 0) goto L8d
            int r8 = r0.f12846c
            if (r8 != 0) goto L8d
        L89:
            r0.f12845b = r1
        L8b:
            r0.f12844a = r2
        L8d:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: j5.x.I(j5.o, j5.o):j5.x$b");
    }

    public final void H(o oVar) {
        View view = oVar.f12825b;
        int visibility = view.getVisibility();
        HashMap map = oVar.f12824a;
        map.put("android:visibility:visibility", Integer.valueOf(visibility));
        map.put("android:visibility:parent", view.getParent());
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        map.put("android:visibility:screenLocation", iArr);
    }

    @Override // j5.h
    public final void d(o oVar) {
        H(oVar);
    }

    /* JADX WARN: Code duplicated, block: B:55:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:88:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:95:0x021d  */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0043, code lost:
    
        if (I(n(r3, false), q(r3, false)).f12844a != false) goto L30;
     */
    @Override // j5.h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.animation.Animator k(android.view.ViewGroup r22, j5.o r23, j5.o r24) {
        /*
            Method dump skipped, instruction units count: 737
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: j5.x.k(android.view.ViewGroup, j5.o, j5.o):android.animation.Animator");
    }

    @Override // j5.h
    public final String[] p() {
        return f12838y;
    }

    @Override // j5.h
    public final boolean r(o oVar, o oVar2) {
        if (oVar == null && oVar2 == null) {
            return false;
        }
        if (oVar != null && oVar2 != null && oVar2.f12824a.containsKey("android:visibility:visibility") != oVar.f12824a.containsKey("android:visibility:visibility")) {
            return false;
        }
        b bVarI = I(oVar, oVar2);
        if (bVarI.f12844a) {
            return bVarI.f12846c == 0 || bVarI.d == 0;
        }
        return false;
    }
}
