package com.google.android.gms.internal.ads;

import android.content.Context;
import android.graphics.Rect;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import com.google.ads.mediation.facebook.FacebookMediationAdapter;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import wa.e4;
import wa.s;
import wa.u;
import ya.k0;

/* JADX INFO: loaded from: classes2.dex */
public final class zzdic {
    private final zzdmq zza;
    private final zzdlf zzb;
    private ViewTreeObserver.OnScrollChangedListener zzc = null;

    public zzdic(zzdmq zzdmqVar, zzdlf zzdlfVar) {
        this.zza = zzdmqVar;
        this.zzb = zzdlfVar;
    }

    private static final int zzf(Context context, String str, int i10) {
        try {
            i10 = Integer.parseInt(str);
        } catch (NumberFormatException unused) {
        }
        zzbyt zzbytVar = s.f17771f.f17772a;
        return zzbyt.zzy(context, i10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final View zza(final View view, final WindowManager windowManager) {
        zzcei zzceiVarZza = this.zza.zza(e4.t(), null, null);
        View view2 = (View) zzceiVarZza;
        view2.setVisibility(4);
        view2.setContentDescription("policy_validator");
        zzceiVarZza.zzad("/sendMessageToSdk", new zzbhp() { // from class: com.google.android.gms.internal.ads.zzdhy
            @Override // com.google.android.gms.internal.ads.zzbhp
            public final void zza(Object obj, Map map) {
                this.zza.zzb((zzcei) obj, map);
            }
        });
        zzceiVarZza.zzad("/hideValidatorOverlay", new zzbhp() { // from class: com.google.android.gms.internal.ads.zzdhz
            @Override // com.google.android.gms.internal.ads.zzbhp
            public final void zza(Object obj, Map map) {
                this.zza.zzc(windowManager, view, (zzcei) obj, map);
            }
        });
        zzceiVarZza.zzad("/open", new zzbhz(null, null, null, null, null));
        this.zzb.zzj(new WeakReference(zzceiVarZza), "/loadNativeAdPolicyViolations", new zzbhp() { // from class: com.google.android.gms.internal.ads.zzdia
            @Override // com.google.android.gms.internal.ads.zzbhp
            public final void zza(Object obj, Map map) {
                this.zza.zze(view, windowManager, (zzcei) obj, map);
            }
        });
        this.zzb.zzj(new WeakReference(zzceiVarZza), "/showValidatorOverlay", new zzbhp() { // from class: com.google.android.gms.internal.ads.zzdib
            @Override // com.google.android.gms.internal.ads.zzbhp
            public final void zza(Object obj, Map map) {
                zzbza.zze("Show native ad policy validator overlay.");
                ((zzcei) obj).zzF().setVisibility(0);
            }
        });
        return (View) zzceiVarZza;
    }

    public final /* synthetic */ void zzb(zzcei zzceiVar, Map map) {
        this.zzb.zzg("sendMessageToNativeJs", map);
    }

    public final /* synthetic */ void zzc(WindowManager windowManager, View view, zzcei zzceiVar, Map map) {
        zzbza.zze("Hide native ad policy validator overlay.");
        zzceiVar.zzF().setVisibility(8);
        if (zzceiVar.zzF().getWindowToken() != null) {
            windowManager.removeView(zzceiVar.zzF());
        }
        zzceiVar.destroy();
        ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
        if (this.zzc == null || viewTreeObserver == null || !viewTreeObserver.isAlive()) {
            return;
        }
        viewTreeObserver.removeOnScrollChangedListener(this.zzc);
    }

    public final /* synthetic */ void zzd(Map map, boolean z10) {
        HashMap map2 = new HashMap();
        map2.put("messageType", "validatorHtmlLoaded");
        map2.put(FacebookMediationAdapter.KEY_ID, (String) map.get(FacebookMediationAdapter.KEY_ID));
        this.zzb.zzg("sendMessageToNativeJs", map2);
    }

    public final void zze(final View view, final WindowManager windowManager, final zzcei zzceiVar, final Map map) {
        zzceiVar.zzN().zzA(new zzcft() { // from class: com.google.android.gms.internal.ads.zzdhw
            @Override // com.google.android.gms.internal.ads.zzcft
            public final void zza(boolean z10) {
                this.zza.zzd(map, z10);
            }
        });
        if (map == null) {
            return;
        }
        Context context = view.getContext();
        String str = (String) map.get("validator_width");
        zzbaj zzbajVar = zzbar.zzhu;
        u uVar = u.d;
        int iZzf = zzf(context, str, ((Integer) uVar.f17802c.zzb(zzbajVar)).intValue());
        int iZzf2 = zzf(context, (String) map.get("validator_height"), ((Integer) uVar.f17802c.zzb(zzbar.zzhv)).intValue());
        int iZzf3 = zzf(context, (String) map.get("validator_x"), 0);
        int iZzf4 = zzf(context, (String) map.get("validator_y"), 0);
        zzceiVar.zzag(zzcfx.zzb(iZzf, iZzf2));
        try {
            zzceiVar.zzG().getSettings().setUseWideViewPort(((Boolean) uVar.f17802c.zzb(zzbar.zzhw)).booleanValue());
            zzceiVar.zzG().getSettings().setLoadWithOverviewMode(((Boolean) uVar.f17802c.zzb(zzbar.zzhx)).booleanValue());
        } catch (NullPointerException unused) {
        }
        final WindowManager.LayoutParams layoutParamsA = k0.a();
        layoutParamsA.x = iZzf3;
        layoutParamsA.y = iZzf4;
        windowManager.updateViewLayout(zzceiVar.zzF(), layoutParamsA);
        final String str2 = (String) map.get("orientation");
        Rect rect = new Rect();
        if (view.getGlobalVisibleRect(rect)) {
            final int i10 = (("1".equals(str2) || "2".equals(str2)) ? rect.bottom : rect.top) - iZzf4;
            this.zzc = new ViewTreeObserver.OnScrollChangedListener() { // from class: com.google.android.gms.internal.ads.zzdhx
                @Override // android.view.ViewTreeObserver.OnScrollChangedListener
                public final void onScrollChanged() {
                    View view2 = view;
                    zzcei zzceiVar2 = zzceiVar;
                    String str3 = str2;
                    WindowManager.LayoutParams layoutParams = layoutParamsA;
                    int i11 = i10;
                    WindowManager windowManager2 = windowManager;
                    Rect rect2 = new Rect();
                    if (!view2.getGlobalVisibleRect(rect2) || zzceiVar2.zzF().getWindowToken() == null) {
                        return;
                    }
                    layoutParams.y = (("1".equals(str3) || "2".equals(str3)) ? rect2.bottom : rect2.top) - i11;
                    windowManager2.updateViewLayout(zzceiVar2.zzF(), layoutParams);
                }
            };
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            if (viewTreeObserver != null && viewTreeObserver.isAlive()) {
                viewTreeObserver.addOnScrollChangedListener(this.zzc);
            }
        }
        String str3 = (String) map.get("overlay_url");
        if (TextUtils.isEmpty(str3)) {
            return;
        }
        zzceiVar.loadUrl(str3);
    }
}
