package com.google.android.gms.ads.nativead;

import android.content.Context;
import android.os.RemoteException;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.google.android.gms.internal.ads.zzbeb;
import com.google.android.gms.internal.ads.zzber;
import com.google.android.gms.internal.ads.zzbza;
import f3.p;
import k2.c;
import oa.k;
import sb.b;
import wa.b3;

/* JADX INFO: loaded from: classes.dex */
public class MediaView extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public k f7082a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f7083b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ImageView.ScaleType f7084c;
    public boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public c f7085e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public p f7086f;

    public MediaView(Context context) {
        super(context);
    }

    public MediaView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public MediaView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
    }

    public final synchronized void a(p pVar) {
        this.f7086f = pVar;
        if (this.d) {
            ImageView.ScaleType scaleType = this.f7084c;
            zzbeb zzbebVar = ((NativeAdView) pVar.f10931b).f7088b;
            if (zzbebVar != null && scaleType != null) {
                try {
                    zzbebVar.zzbv(new b(scaleType));
                } catch (RemoteException e4) {
                    zzbza.zzh("Unable to call setMediaViewImageScaleType on delegate", e4);
                }
            }
        }
    }

    public k getMediaContent() {
        return this.f7082a;
    }

    public void setImageScaleType(ImageView.ScaleType scaleType) {
        zzbeb zzbebVar;
        this.d = true;
        this.f7084c = scaleType;
        p pVar = this.f7086f;
        if (pVar == null || (zzbebVar = ((NativeAdView) pVar.f10931b).f7088b) == null || scaleType == null) {
            return;
        }
        try {
            zzbebVar.zzbv(new b(scaleType));
        } catch (RemoteException e4) {
            zzbza.zzh("Unable to call setMediaViewImageScaleType on delegate", e4);
        }
    }

    public void setMediaContent(k kVar) {
        this.f7083b = true;
        this.f7082a = kVar;
        c cVar = this.f7085e;
        if (cVar != null) {
            ((NativeAdView) cVar.f13208a).b(kVar);
        }
        if (kVar == null) {
            return;
        }
        try {
            zzber zzberVar = ((b3) kVar).f17647b;
            if (zzberVar == null || zzberVar.zzr(new b(this))) {
                return;
            }
            removeAllViews();
        } catch (RemoteException e4) {
            removeAllViews();
            zzbza.zzh("", e4);
        }
    }
}
