package wa;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.ads.dynamite.ModuleDescriptor;
import com.google.android.gms.internal.ads.zzasv;
import com.google.android.gms.internal.ads.zzasx;
import com.google.android.gms.internal.ads.zzbea;
import com.google.android.gms.internal.ads.zzbeb;
import com.google.android.gms.internal.ads.zzbim;
import com.google.android.gms.internal.ads.zzbio;
import com.google.android.gms.internal.ads.zzbip;
import com.google.android.gms.internal.ads.zzbnf;
import com.google.android.gms.internal.ads.zzbqu;
import com.google.android.gms.internal.ads.zzbqv;
import com.google.android.gms.internal.ads.zzbrb;
import com.google.android.gms.internal.ads.zzbrc;
import com.google.android.gms.internal.ads.zzbuv;
import com.google.android.gms.internal.ads.zzbuw;
import com.google.android.gms.internal.ads.zzbxq;
import com.google.android.gms.internal.ads.zzbxr;

/* JADX INFO: loaded from: classes.dex */
public final class v0 extends zzasv implements x0 {
    public v0(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.client.IClientApi");
    }

    @Override // wa.x0
    public final a2 A(sb.a aVar, zzbnf zzbnfVar, int i10) {
        a2 y1Var;
        Parcel parcelZza = zza();
        zzasx.zzg(parcelZza, aVar);
        zzasx.zzg(parcelZza, zzbnfVar);
        parcelZza.writeInt(ModuleDescriptor.MODULE_VERSION);
        Parcel parcelZzbg = zzbg(17, parcelZza);
        IBinder strongBinder = parcelZzbg.readStrongBinder();
        if (strongBinder == null) {
            y1Var = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IOutOfContextTester");
            y1Var = iInterfaceQueryLocalInterface instanceof a2 ? (a2) iInterfaceQueryLocalInterface : new y1(strongBinder);
        }
        parcelZzbg.recycle();
        return y1Var;
    }

    @Override // wa.x0
    public final n0 H(sb.a aVar, e4 e4Var, String str, zzbnf zzbnfVar, int i10) {
        n0 l0Var;
        Parcel parcelZza = zza();
        zzasx.zzg(parcelZza, aVar);
        zzasx.zze(parcelZza, e4Var);
        parcelZza.writeString(str);
        zzasx.zzg(parcelZza, zzbnfVar);
        parcelZza.writeInt(ModuleDescriptor.MODULE_VERSION);
        Parcel parcelZzbg = zzbg(2, parcelZza);
        IBinder strongBinder = parcelZzbg.readStrongBinder();
        if (strongBinder == null) {
            l0Var = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdManager");
            l0Var = iInterfaceQueryLocalInterface instanceof n0 ? (n0) iInterfaceQueryLocalInterface : new l0(strongBinder);
        }
        parcelZzbg.recycle();
        return l0Var;
    }

    @Override // wa.x0
    public final n0 e(sb.a aVar, e4 e4Var, String str, zzbnf zzbnfVar, int i10) {
        n0 l0Var;
        Parcel parcelZza = zza();
        zzasx.zzg(parcelZza, aVar);
        zzasx.zze(parcelZza, e4Var);
        parcelZza.writeString(str);
        zzasx.zzg(parcelZza, zzbnfVar);
        parcelZza.writeInt(ModuleDescriptor.MODULE_VERSION);
        Parcel parcelZzbg = zzbg(13, parcelZza);
        IBinder strongBinder = parcelZzbg.readStrongBinder();
        if (strongBinder == null) {
            l0Var = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdManager");
            l0Var = iInterfaceQueryLocalInterface instanceof n0 ? (n0) iInterfaceQueryLocalInterface : new l0(strongBinder);
        }
        parcelZzbg.recycle();
        return l0Var;
    }

    @Override // wa.x0
    public final zzbqv i(sb.a aVar, zzbnf zzbnfVar, int i10) {
        Parcel parcelZza = zza();
        zzasx.zzg(parcelZza, aVar);
        zzasx.zzg(parcelZza, zzbnfVar);
        parcelZza.writeInt(ModuleDescriptor.MODULE_VERSION);
        Parcel parcelZzbg = zzbg(15, parcelZza);
        zzbqv zzbqvVarZzb = zzbqu.zzb(parcelZzbg.readStrongBinder());
        parcelZzbg.recycle();
        return zzbqvVarZzb;
    }

    @Override // wa.x0
    public final zzbuw m(sb.a aVar, String str, zzbnf zzbnfVar, int i10) {
        Parcel parcelZza = zza();
        zzasx.zzg(parcelZza, aVar);
        parcelZza.writeString(str);
        zzasx.zzg(parcelZza, zzbnfVar);
        parcelZza.writeInt(ModuleDescriptor.MODULE_VERSION);
        Parcel parcelZzbg = zzbg(12, parcelZza);
        zzbuw zzbuwVarZzq = zzbuv.zzq(parcelZzbg.readStrongBinder());
        parcelZzbg.recycle();
        return zzbuwVarZzq;
    }

    @Override // wa.x0
    public final zzbeb n(sb.a aVar, sb.a aVar2) {
        Parcel parcelZza = zza();
        zzasx.zzg(parcelZza, aVar);
        zzasx.zzg(parcelZza, aVar2);
        Parcel parcelZzbg = zzbg(5, parcelZza);
        zzbeb zzbebVarZzbx = zzbea.zzbx(parcelZzbg.readStrongBinder());
        parcelZzbg.recycle();
        return zzbebVarZzbx;
    }

    @Override // wa.x0
    public final n0 t(sb.a aVar, e4 e4Var, String str, int i10) {
        n0 l0Var;
        Parcel parcelZza = zza();
        zzasx.zzg(parcelZza, aVar);
        zzasx.zze(parcelZza, e4Var);
        parcelZza.writeString(str);
        parcelZza.writeInt(ModuleDescriptor.MODULE_VERSION);
        Parcel parcelZzbg = zzbg(10, parcelZza);
        IBinder strongBinder = parcelZzbg.readStrongBinder();
        if (strongBinder == null) {
            l0Var = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdManager");
            l0Var = iInterfaceQueryLocalInterface instanceof n0 ? (n0) iInterfaceQueryLocalInterface : new l0(strongBinder);
        }
        parcelZzbg.recycle();
        return l0Var;
    }

    @Override // wa.x0
    public final zzbip w(sb.a aVar, zzbnf zzbnfVar, int i10, zzbim zzbimVar) {
        Parcel parcelZza = zza();
        zzasx.zzg(parcelZza, aVar);
        zzasx.zzg(parcelZza, zzbnfVar);
        parcelZza.writeInt(ModuleDescriptor.MODULE_VERSION);
        zzasx.zzg(parcelZza, zzbimVar);
        Parcel parcelZzbg = zzbg(16, parcelZza);
        zzbip zzbipVarZzb = zzbio.zzb(parcelZzbg.readStrongBinder());
        parcelZzbg.recycle();
        return zzbipVarZzb;
    }

    @Override // wa.x0
    public final zzbxr x(sb.a aVar, zzbnf zzbnfVar, int i10) {
        Parcel parcelZza = zza();
        zzasx.zzg(parcelZza, aVar);
        zzasx.zzg(parcelZza, zzbnfVar);
        parcelZza.writeInt(ModuleDescriptor.MODULE_VERSION);
        Parcel parcelZzbg = zzbg(14, parcelZza);
        zzbxr zzbxrVarZzb = zzbxq.zzb(parcelZzbg.readStrongBinder());
        parcelZzbg.recycle();
        return zzbxrVarZzb;
    }

    @Override // wa.x0
    public final j0 y(sb.a aVar, String str, zzbnf zzbnfVar, int i10) {
        j0 h0Var;
        Parcel parcelZza = zza();
        zzasx.zzg(parcelZza, aVar);
        parcelZza.writeString(str);
        zzasx.zzg(parcelZza, zzbnfVar);
        parcelZza.writeInt(ModuleDescriptor.MODULE_VERSION);
        Parcel parcelZzbg = zzbg(3, parcelZza);
        IBinder strongBinder = parcelZzbg.readStrongBinder();
        if (strongBinder == null) {
            h0Var = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdLoaderBuilder");
            h0Var = iInterfaceQueryLocalInterface instanceof j0 ? (j0) iInterfaceQueryLocalInterface : new h0(strongBinder);
        }
        parcelZzbg.recycle();
        return h0Var;
    }

    @Override // wa.x0
    public final n0 z(sb.a aVar, e4 e4Var, String str, zzbnf zzbnfVar, int i10) {
        n0 l0Var;
        Parcel parcelZza = zza();
        zzasx.zzg(parcelZza, aVar);
        zzasx.zze(parcelZza, e4Var);
        parcelZza.writeString(str);
        zzasx.zzg(parcelZza, zzbnfVar);
        parcelZza.writeInt(ModuleDescriptor.MODULE_VERSION);
        Parcel parcelZzbg = zzbg(1, parcelZza);
        IBinder strongBinder = parcelZzbg.readStrongBinder();
        if (strongBinder == null) {
            l0Var = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdManager");
            l0Var = iInterfaceQueryLocalInterface instanceof n0 ? (n0) iInterfaceQueryLocalInterface : new l0(strongBinder);
        }
        parcelZzbg.recycle();
        return l0Var;
    }

    @Override // wa.x0
    public final h1 zzg(sb.a aVar, int i10) {
        h1 f1Var;
        Parcel parcelZza = zza();
        zzasx.zzg(parcelZza, aVar);
        parcelZza.writeInt(ModuleDescriptor.MODULE_VERSION);
        Parcel parcelZzbg = zzbg(9, parcelZza);
        IBinder strongBinder = parcelZzbg.readStrongBinder();
        if (strongBinder == null) {
            f1Var = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IMobileAdsSettingManager");
            f1Var = iInterfaceQueryLocalInterface instanceof h1 ? (h1) iInterfaceQueryLocalInterface : new f1(strongBinder);
        }
        parcelZzbg.recycle();
        return f1Var;
    }

    @Override // wa.x0
    public final zzbrc zzm(sb.a aVar) {
        Parcel parcelZza = zza();
        zzasx.zzg(parcelZza, aVar);
        Parcel parcelZzbg = zzbg(8, parcelZza);
        zzbrc zzbrcVarZzF = zzbrb.zzF(parcelZzbg.readStrongBinder());
        parcelZzbg.recycle();
        return zzbrcVarZzF;
    }
}
