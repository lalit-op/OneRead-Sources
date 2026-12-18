package com.google.android.material.datepicker;

import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;

/* JADX INFO: loaded from: classes2.dex */
public final class e extends n4.a {
    @Override // n4.a
    public final void d(View view, o4.b bVar) {
        View.AccessibilityDelegate accessibilityDelegate = this.f14715a;
        AccessibilityNodeInfo accessibilityNodeInfo = bVar.f14968a;
        accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
        accessibilityNodeInfo.setCollectionInfo(null);
    }
}
