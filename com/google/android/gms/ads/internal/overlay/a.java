package com.google.android.gms.ads.internal.overlay;

import android.content.Context;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.google.android.gms.internal.ads.zzcei;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f7055a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ViewGroup.LayoutParams f7056b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ViewGroup f7057c;
    public final Context d;

    public a(zzcei zzceiVar) throws zzf {
        this.f7056b = zzceiVar.getLayoutParams();
        ViewParent parent = zzceiVar.getParent();
        this.d = zzceiVar.zzE();
        if (parent == null || !(parent instanceof ViewGroup)) {
            throw new zzf("Could not get the parent of the WebView for an overlay.");
        }
        ViewGroup viewGroup = (ViewGroup) parent;
        this.f7057c = viewGroup;
        this.f7055a = viewGroup.indexOfChild(zzceiVar.zzF());
        viewGroup.removeView(zzceiVar.zzF());
        zzceiVar.zzan(true);
    }
}
