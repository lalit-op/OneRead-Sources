package com.google.ads.mediation;

import ab.c0;
import android.view.View;
import com.google.android.gms.ads.formats.zzg;
import java.util.Map;
import ra.h;
import ra.j;

/* JADX INFO: loaded from: classes.dex */
final class zza extends c0 {
    private final h zza;

    public zza(h hVar) {
        this.zza = hVar;
        setHeadline(hVar.getHeadline());
        setImages(hVar.getImages());
        setBody(hVar.getBody());
        setIcon(hVar.getIcon());
        setCallToAction(hVar.getCallToAction());
        setAdvertiser(hVar.getAdvertiser());
        setStarRating(hVar.getStarRating());
        setStore(hVar.getStore());
        setPrice(hVar.getPrice());
        zzd(hVar.zza());
        setOverrideImpressionRecording(true);
        setOverrideClickHandling(true);
        zze(hVar.getVideoController());
    }

    @Override // ab.c0
    public final void trackViews(View view, Map<String, View> map, Map<String, View> map2) {
        if (view instanceof zzg) {
            throw null;
        }
        if (((j) j.f15824a.get(view)) != null) {
            throw null;
        }
    }
}
