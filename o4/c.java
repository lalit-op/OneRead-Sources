package o4;

import android.os.Build;
import android.os.Bundle;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f14987a;

    public static class a extends AccessibilityNodeProvider {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final c f14988a;

        public a(c cVar) {
            this.f14988a = cVar;
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public final AccessibilityNodeInfo createAccessibilityNodeInfo(int i10) {
            o4.b bVarA = this.f14988a.a(i10);
            if (bVarA == null) {
                return null;
            }
            return bVarA.f14968a;
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public final List<AccessibilityNodeInfo> findAccessibilityNodeInfosByText(String str, int i10) {
            this.f14988a.getClass();
            return null;
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public final boolean performAction(int i10, int i11, Bundle bundle) {
            return this.f14988a.c(i10, i11, bundle);
        }
    }

    public static class b extends a {
        public b(c cVar) {
            super(cVar);
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public final AccessibilityNodeInfo findFocus(int i10) {
            o4.b bVarB = this.f14988a.b(i10);
            if (bVarB == null) {
                return null;
            }
            return bVarB.f14968a;
        }
    }

    /* JADX INFO: renamed from: o4.c$c, reason: collision with other inner class name */
    public static class C0174c extends b {
        public C0174c(c cVar) {
            super(cVar);
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public final void addExtraDataToAccessibilityNodeInfo(int i10, AccessibilityNodeInfo accessibilityNodeInfo, String str, Bundle bundle) {
            this.f14988a.getClass();
        }
    }

    public c() {
        this.f14987a = Build.VERSION.SDK_INT >= 26 ? new C0174c(this) : new b(this);
    }

    public c(AccessibilityNodeProvider accessibilityNodeProvider) {
        this.f14987a = accessibilityNodeProvider;
    }

    public o4.b a(int i10) {
        return null;
    }

    public o4.b b(int i10) {
        return null;
    }

    public boolean c(int i10, int i11, Bundle bundle) {
        return false;
    }
}
