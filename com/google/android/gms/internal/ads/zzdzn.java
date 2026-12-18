package com.google.android.gms.internal.ads;

import android.content.Context;
import android.net.NetworkInfo;
import android.os.Bundle;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.util.SparseArray;
import java.util.ArrayList;
import va.q;
import ya.z0;

/* JADX INFO: loaded from: classes2.dex */
public final class zzdzn extends zzdzo {
    private static final SparseArray zzb;
    private final Context zzc;
    private final zzctt zzd;
    private final TelephonyManager zze;
    private final zzdzf zzf;
    private int zzg;

    static {
        SparseArray sparseArray = new SparseArray();
        zzb = sparseArray;
        sparseArray.put(NetworkInfo.DetailedState.CONNECTED.ordinal(), zzayr.CONNECTED);
        int iOrdinal = NetworkInfo.DetailedState.AUTHENTICATING.ordinal();
        zzayr zzayrVar = zzayr.CONNECTING;
        sparseArray.put(iOrdinal, zzayrVar);
        sparseArray.put(NetworkInfo.DetailedState.CONNECTING.ordinal(), zzayrVar);
        sparseArray.put(NetworkInfo.DetailedState.OBTAINING_IPADDR.ordinal(), zzayrVar);
        sparseArray.put(NetworkInfo.DetailedState.DISCONNECTING.ordinal(), zzayr.DISCONNECTING);
        int iOrdinal2 = NetworkInfo.DetailedState.BLOCKED.ordinal();
        zzayr zzayrVar2 = zzayr.DISCONNECTED;
        sparseArray.put(iOrdinal2, zzayrVar2);
        sparseArray.put(NetworkInfo.DetailedState.DISCONNECTED.ordinal(), zzayrVar2);
        sparseArray.put(NetworkInfo.DetailedState.FAILED.ordinal(), zzayrVar2);
        sparseArray.put(NetworkInfo.DetailedState.IDLE.ordinal(), zzayrVar2);
        sparseArray.put(NetworkInfo.DetailedState.SCANNING.ordinal(), zzayrVar2);
        sparseArray.put(NetworkInfo.DetailedState.SUSPENDED.ordinal(), zzayr.SUSPENDED);
        sparseArray.put(NetworkInfo.DetailedState.CAPTIVE_PORTAL_CHECK.ordinal(), zzayrVar);
        sparseArray.put(NetworkInfo.DetailedState.VERIFYING_POOR_LINK.ordinal(), zzayrVar);
    }

    public zzdzn(Context context, zzctt zzcttVar, zzdzf zzdzfVar, zzdzb zzdzbVar, z0 z0Var) {
        super(zzdzbVar, z0Var);
        this.zzc = context;
        this.zzd = zzcttVar;
        this.zzf = zzdzfVar;
        this.zze = (TelephonyManager) context.getSystemService("phone");
    }

    public static /* bridge */ /* synthetic */ zzayi zza(zzdzn zzdznVar, Bundle bundle) {
        zzayb zzaybVarZza = zzayi.zza();
        int i10 = bundle.getInt("cnt", -2);
        int i11 = bundle.getInt("gnt", 0);
        int i12 = 2;
        if (i10 == -1) {
            zzdznVar.zzg = 2;
        } else {
            zzdznVar.zzg = 1;
            if (i10 == 0) {
                zzaybVarZza.zzb(2);
            } else if (i10 != 1) {
                zzaybVarZza.zzb(1);
            } else {
                zzaybVarZza.zzb(3);
            }
            switch (i11) {
                case 1:
                case 2:
                case 4:
                case 7:
                case 11:
                case 16:
                    break;
                case 3:
                case 5:
                case 6:
                case 8:
                case 9:
                case 10:
                case 12:
                case 14:
                case 15:
                case 17:
                    i12 = 3;
                    break;
                case 13:
                    i12 = 5;
                    break;
                default:
                    i12 = 1;
                    break;
            }
            zzaybVarZza.zza(i12);
        }
        return (zzayi) zzaybVarZza.zzal();
    }

    public static /* bridge */ /* synthetic */ zzayr zzb(zzdzn zzdznVar, Bundle bundle) {
        return (zzayr) zzb.get(zzezi.zza(zzezi.zza(bundle, "device"), "network").getInt("active_network_state", -1), zzayr.UNSPECIFIED);
    }

    public static byte[] zze(zzdzn zzdznVar, boolean z10, ArrayList arrayList, zzayi zzayiVar, zzayr zzayrVar) {
        zzaym zzaymVarZzg = zzayn.zzg();
        zzaymVarZzg.zza(arrayList);
        zzaymVarZzg.zzi(zzg(Settings.Global.getInt(zzdznVar.zzc.getContentResolver(), "airplane_mode_on", 0) != 0));
        q qVar = q.B;
        zzaymVarZzg.zzj(qVar.f17161e.d(zzdznVar.zzc, zzdznVar.zze));
        zzaymVarZzg.zzf(zzdznVar.zzf.zze());
        zzaymVarZzg.zze(zzdznVar.zzf.zzb());
        zzaymVarZzg.zzb(zzdznVar.zzf.zza());
        zzaymVarZzg.zzc(zzayrVar);
        zzaymVarZzg.zzd(zzayiVar);
        zzaymVarZzg.zzk(zzdznVar.zzg);
        zzaymVarZzg.zzl(zzg(z10));
        zzaymVarZzg.zzh(zzdznVar.zzf.zzd());
        qVar.f17166j.getClass();
        zzaymVarZzg.zzg(System.currentTimeMillis());
        zzaymVarZzg.zzm(zzg(Settings.Global.getInt(zzdznVar.zzc.getContentResolver(), "wifi_on", 0) != 0));
        return ((zzayn) zzaymVarZzg.zzal()).zzax();
    }

    private static final int zzg(boolean z10) {
        return z10 ? 2 : 1;
    }

    public final void zzd(boolean z10) {
        zzfuj.zzq(this.zzd.zzb(), new zzdzm(this, z10), zzbzn.zzf);
    }
}
