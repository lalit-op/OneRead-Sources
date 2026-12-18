package com.google.android.gms.ads.internal.overlay;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import xa.c;

/* JADX INFO: loaded from: classes.dex */
public final class zzr extends FrameLayout implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ImageButton f7077a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f7078b;

    /* JADX WARN: Code duplicated, block: B:21:0x0067  */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x005b, code lost:
    
        r0 = null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public zzr(android.app.Activity r6, f3.r r7, xa.c r8) {
        /*
            Method dump skipped, instruction units count: 261
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.ads.internal.overlay.zzr.<init>(android.app.Activity, f3.r, xa.c):void");
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        c cVar = this.f7078b;
        if (cVar != null) {
            b bVar = (b) cVar;
            bVar.t = 2;
            bVar.f7059a.finish();
        }
    }
}
