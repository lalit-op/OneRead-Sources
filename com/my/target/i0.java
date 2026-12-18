package com.my.target;

import android.app.UiModeManager;
import android.content.Context;

/* JADX INFO: loaded from: classes2.dex */
public class i0 extends i1 {
    public static boolean a(Context context) {
        UiModeManager uiModeManager = (UiModeManager) context.getSystemService("uimode");
        return uiModeManager != null && uiModeManager.getCurrentModeType() == 3;
    }

    @Override // com.my.target.i1
    public void collectData(Context context) {
        addParam("isc", a(context) ? "1" : null);
    }
}
