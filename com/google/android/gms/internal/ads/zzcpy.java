package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.res.Resources;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import org.json.JSONObject;
import va.q;
import wa.s;

/* JADX INFO: loaded from: classes2.dex */
public final class zzcpy extends FrameLayout implements ViewTreeObserver.OnScrollChangedListener, ViewTreeObserver.OnGlobalLayoutListener {
    private final Context zza;
    private View zzb;

    private zzcpy(Context context) {
        super(context);
        this.zza = context;
    }

    public static zzcpy zza(Context context, View view, zzeyc zzeycVar) {
        Resources resources;
        DisplayMetrics displayMetrics;
        zzcpy zzcpyVar = new zzcpy(context);
        if (!zzeycVar.zzv.isEmpty() && (resources = zzcpyVar.zza.getResources()) != null && (displayMetrics = resources.getDisplayMetrics()) != null) {
            zzeyd zzeydVar = (zzeyd) zzeycVar.zzv.get(0);
            float f10 = zzeydVar.zza;
            float f11 = displayMetrics.density;
            zzcpyVar.setLayoutParams(new FrameLayout.LayoutParams((int) (f10 * f11), (int) (zzeydVar.zzb * f11)));
        }
        zzcpyVar.zzb = view;
        zzcpyVar.addView(view);
        q qVar = q.B;
        zzcaa zzcaaVar = qVar.A;
        zzcaa.zzb(zzcpyVar, zzcpyVar);
        zzcaa zzcaaVar2 = qVar.A;
        zzcaa.zza(zzcpyVar, zzcpyVar);
        JSONObject jSONObject = zzeycVar.zzai;
        RelativeLayout relativeLayout = new RelativeLayout(zzcpyVar.zza);
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("header");
        if (jSONObjectOptJSONObject != null) {
            zzcpyVar.zzc(jSONObjectOptJSONObject, relativeLayout, 10);
        }
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("footer");
        if (jSONObjectOptJSONObject2 != null) {
            zzcpyVar.zzc(jSONObjectOptJSONObject2, relativeLayout, 12);
        }
        zzcpyVar.addView(relativeLayout);
        return zzcpyVar;
    }

    private final int zzb(double d) {
        zzbyt zzbytVar = s.f17771f.f17772a;
        return zzbyt.zzy(this.zza, (int) d);
    }

    private final void zzc(JSONObject jSONObject, RelativeLayout relativeLayout, int i10) {
        TextView textView = new TextView(this.zza);
        textView.setTextColor(-1);
        textView.setBackgroundColor(-16777216);
        textView.setGravity(17);
        textView.setText(jSONObject.optString("text", ""));
        textView.setTextSize((float) jSONObject.optDouble("text_size", 11.0d));
        int iZzb = zzb(jSONObject.optDouble("padding", 0.0d));
        textView.setPadding(0, iZzb, 0, iZzb);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, zzb(jSONObject.optDouble("height", 15.0d)));
        layoutParams.addRule(i10);
        relativeLayout.addView(textView, layoutParams);
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        int[] iArr = new int[2];
        getLocationInWindow(iArr);
        this.zzb.setY(-iArr[1]);
    }

    @Override // android.view.ViewTreeObserver.OnScrollChangedListener
    public final void onScrollChanged() {
        int[] iArr = new int[2];
        getLocationInWindow(iArr);
        this.zzb.setY(-iArr[1]);
    }
}
