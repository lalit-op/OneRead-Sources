package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import javax.annotation.ParametersAreNonnullByDefault;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import va.q;
import wa.k1;
import wa.n1;
import wa.u;
import ya.h1;
import ya.i0;

/* JADX INFO: loaded from: classes2.dex */
@ParametersAreNonnullByDefault
public final class zzdih implements zzdgq {
    private final zzbnu zza;
    private final zzcvg zzb;
    private final zzcum zzc;
    private final zzdca zzd;
    private final Context zze;
    private final zzeyc zzf;
    private final zzbzg zzg;
    private final zzeyx zzh;
    private boolean zzi = false;
    private boolean zzj = false;
    private boolean zzk = true;
    private final zzbnq zzl;
    private final zzbnr zzm;

    public zzdih(zzbnq zzbnqVar, zzbnr zzbnrVar, zzbnu zzbnuVar, zzcvg zzcvgVar, zzcum zzcumVar, zzdca zzdcaVar, Context context, zzeyc zzeycVar, zzbzg zzbzgVar, zzeyx zzeyxVar, byte[] bArr) {
        this.zzl = zzbnqVar;
        this.zzm = zzbnrVar;
        this.zza = zzbnuVar;
        this.zzb = zzcvgVar;
        this.zzc = zzcumVar;
        this.zzd = zzdcaVar;
        this.zze = context;
        this.zzf = zzeycVar;
        this.zzg = zzbzgVar;
        this.zzh = zzeyxVar;
    }

    private final void zzb(View view) {
        try {
            zzbnu zzbnuVar = this.zza;
            if (zzbnuVar != null && !zzbnuVar.zzA()) {
                this.zza.zzw(new sb.b(view));
                this.zzc.onAdClicked();
                if (((Boolean) u.d.f17802c.zzb(zzbar.zzjf)).booleanValue()) {
                    this.zzd.zzr();
                    return;
                }
                return;
            }
            zzbnq zzbnqVar = this.zzl;
            if (zzbnqVar != null && !zzbnqVar.zzx()) {
                this.zzl.zzs(new sb.b(view));
                this.zzc.onAdClicked();
                if (((Boolean) u.d.f17802c.zzb(zzbar.zzjf)).booleanValue()) {
                    this.zzd.zzr();
                    return;
                }
                return;
            }
            zzbnr zzbnrVar = this.zzm;
            if (zzbnrVar == null || zzbnrVar.zzv()) {
                return;
            }
            this.zzm.zzq(new sb.b(view));
            this.zzc.onAdClicked();
            if (((Boolean) u.d.f17802c.zzb(zzbar.zzjf)).booleanValue()) {
                this.zzd.zzr();
            }
        } catch (RemoteException e4) {
            zzbza.zzk("Failed to call handleClick", e4);
        }
    }

    private static final HashMap zzc(Map map) {
        HashMap map2 = new HashMap();
        if (map == null) {
            return map2;
        }
        synchronized (map) {
            for (Map.Entry entry : map.entrySet()) {
                View view = (View) ((WeakReference) entry.getValue()).get();
                if (view != null) {
                    map2.put((String) entry.getKey(), view);
                }
            }
        }
        return map2;
    }

    @Override // com.google.android.gms.internal.ads.zzdgq
    public final boolean zzA() {
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzdgq
    public final boolean zzB() {
        return this.zzf.zzM;
    }

    @Override // com.google.android.gms.internal.ads.zzdgq
    public final boolean zzC(Bundle bundle) {
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzdgq
    public final int zza() {
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.zzdgq
    public final JSONObject zze(View view, Map map, Map map2, ImageView.ScaleType scaleType) {
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzdgq
    public final JSONObject zzf(View view, Map map, Map map2, ImageView.ScaleType scaleType) {
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzdgq
    public final void zzg() {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzdgq
    public final void zzh() {
    }

    @Override // com.google.android.gms.internal.ads.zzdgq
    public final void zzi() {
    }

    @Override // com.google.android.gms.internal.ads.zzdgq
    public final void zzj(n1 n1Var) {
        zzbza.zzj("Mute This Ad is not supported for 3rd party ads");
    }

    @Override // com.google.android.gms.internal.ads.zzdgq
    public final void zzk(View view, View view2, Map map, Map map2, boolean z10, ImageView.ScaleType scaleType) {
        if (this.zzj && this.zzf.zzM) {
            return;
        }
        zzb(view);
    }

    @Override // com.google.android.gms.internal.ads.zzdgq
    public final void zzl(String str) {
    }

    @Override // com.google.android.gms.internal.ads.zzdgq
    public final void zzm(Bundle bundle) {
    }

    @Override // com.google.android.gms.internal.ads.zzdgq
    public final void zzo(View view, View view2, Map map, Map map2, boolean z10, ImageView.ScaleType scaleType, int i10) {
        String str;
        if (!this.zzj) {
            str = "Custom click reporting for 3p ads failed. enableCustomClickGesture is not set.";
        } else {
            if (this.zzf.zzM) {
                zzb(view2);
                return;
            }
            str = "Custom click reporting for 3p ads failed. Ad unit id not in allow list.";
        }
        zzbza.zzj(str);
    }

    @Override // com.google.android.gms.internal.ads.zzdgq
    public final void zzp() {
    }

    @Override // com.google.android.gms.internal.ads.zzdgq
    public final void zzq(View view, Map map, Map map2, ImageView.ScaleType scaleType) {
        try {
            if (!this.zzi) {
                this.zzi = q.B.f17169m.i(this.zze, this.zzg.zza, this.zzf.zzD.toString(), this.zzh.zzf);
            }
            if (this.zzk) {
                zzbnu zzbnuVar = this.zza;
                if (zzbnuVar != null && !zzbnuVar.zzB()) {
                    this.zza.zzx();
                    this.zzb.zza();
                    return;
                }
                zzbnq zzbnqVar = this.zzl;
                if (zzbnqVar != null && !zzbnqVar.zzy()) {
                    this.zzl.zzt();
                    this.zzb.zza();
                    return;
                }
                zzbnr zzbnrVar = this.zzm;
                if (zzbnrVar == null || zzbnrVar.zzw()) {
                    return;
                }
                this.zzm.zzr();
                this.zzb.zza();
            }
        } catch (RemoteException e4) {
            zzbza.zzk("Failed to call recordImpression", e4);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzdgq
    public final void zzr() {
    }

    @Override // com.google.android.gms.internal.ads.zzdgq
    public final void zzs(View view, MotionEvent motionEvent, View view2) {
    }

    @Override // com.google.android.gms.internal.ads.zzdgq
    public final void zzt(Bundle bundle) {
    }

    @Override // com.google.android.gms.internal.ads.zzdgq
    public final void zzu(View view) {
    }

    @Override // com.google.android.gms.internal.ads.zzdgq
    public final void zzv() {
        this.zzj = true;
    }

    @Override // com.google.android.gms.internal.ads.zzdgq
    public final void zzw(k1 k1Var) {
        zzbza.zzj("Mute This Ad is not supported for 3rd party ads");
    }

    @Override // com.google.android.gms.internal.ads.zzdgq
    public final void zzx(zzbfr zzbfrVar) {
    }

    @Override // com.google.android.gms.internal.ads.zzdgq
    public final void zzy(View view, Map map, Map map2, View.OnTouchListener onTouchListener, View.OnClickListener onClickListener) {
        boolean z10;
        Object obj;
        sb.a aVarZzn;
        try {
            sb.b bVar = new sb.b(view);
            JSONObject jSONObject = this.zzf.zzak;
            if (((Boolean) u.d.f17802c.zzb(zzbar.zzbq)).booleanValue() && jSONObject.length() != 0) {
                Map map3 = map == null ? new HashMap() : map;
                Map map4 = map2 == null ? new HashMap() : map2;
                HashMap map5 = new HashMap();
                map5.putAll(map3);
                map5.putAll(map4);
                Iterator<String> itKeys = jSONObject.keys();
                loop0: while (true) {
                    if (!itKeys.hasNext()) {
                        z10 = true;
                        break;
                    }
                    String next = itKeys.next();
                    JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(next);
                    if (jSONArrayOptJSONArray != null) {
                        WeakReference weakReference = (WeakReference) map5.get(next);
                        z10 = false;
                        if (weakReference == null || (obj = weakReference.get()) == null) {
                            break;
                            break;
                        }
                        Class<?> cls = obj.getClass();
                        if (((Boolean) u.d.f17802c.zzb(zzbar.zzbr)).booleanValue() && next.equals("3010")) {
                            zzbnu zzbnuVar = this.zza;
                            Object objI = null;
                            if (zzbnuVar != null) {
                                try {
                                    aVarZzn = zzbnuVar.zzn();
                                } catch (RemoteException | IllegalArgumentException unused) {
                                }
                            } else {
                                zzbnq zzbnqVar = this.zzl;
                                if (zzbnqVar != null) {
                                    aVarZzn = zzbnqVar.zzk();
                                } else {
                                    zzbnr zzbnrVar = this.zzm;
                                    aVarZzn = zzbnrVar != null ? zzbnrVar.zzj() : null;
                                }
                            }
                            if (aVarZzn != null) {
                                objI = sb.b.I(aVarZzn);
                            }
                            if (objI == null) {
                                break;
                            } else {
                                cls = objI.getClass();
                            }
                        }
                        try {
                            ArrayList arrayList = new ArrayList();
                            i0.b(jSONArrayOptJSONArray, arrayList);
                            h1 h1Var = q.B.f17160c;
                            ClassLoader classLoader = this.zze.getClassLoader();
                            Iterator it = arrayList.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    break loop0;
                                } else if (Class.forName((String) it.next(), false, classLoader).isAssignableFrom(cls)) {
                                    break;
                                }
                            }
                        } catch (JSONException unused2) {
                            continue;
                        }
                    }
                }
            } else {
                z10 = true;
                break;
            }
            this.zzk = z10;
            HashMap mapZzc = zzc(map);
            HashMap mapZzc2 = zzc(map2);
            zzbnu zzbnuVar2 = this.zza;
            if (zzbnuVar2 != null) {
                zzbnuVar2.zzy(bVar, new sb.b(mapZzc), new sb.b(mapZzc2));
                return;
            }
            zzbnq zzbnqVar2 = this.zzl;
            if (zzbnqVar2 != null) {
                zzbnqVar2.zzv(bVar, new sb.b(mapZzc), new sb.b(mapZzc2));
                this.zzl.zzu(bVar);
                return;
            }
            zzbnr zzbnrVar2 = this.zzm;
            if (zzbnrVar2 != null) {
                zzbnrVar2.zzt(bVar, new sb.b(mapZzc), new sb.b(mapZzc2));
                this.zzm.zzs(bVar);
            }
        } catch (RemoteException e4) {
            zzbza.zzk("Failed to call trackView", e4);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzdgq
    public final void zzz(View view, Map map) {
        try {
            sb.b bVar = new sb.b(view);
            zzbnu zzbnuVar = this.zza;
            if (zzbnuVar != null) {
                zzbnuVar.zzz(bVar);
                return;
            }
            zzbnq zzbnqVar = this.zzl;
            if (zzbnqVar != null) {
                zzbnqVar.zzw(bVar);
                return;
            }
            zzbnr zzbnrVar = this.zzm;
            if (zzbnrVar != null) {
                zzbnrVar.zzu(bVar);
            }
        } catch (RemoteException e4) {
            zzbza.zzk("Failed to call untrackView", e4);
        }
    }
}
