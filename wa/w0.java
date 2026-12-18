package wa;

import android.content.Context;
import android.os.IInterface;
import android.os.Parcel;
import android.view.View;
import com.google.android.gms.ads.internal.ClientApi;
import com.google.android.gms.internal.ads.zzasw;
import com.google.android.gms.internal.ads.zzasx;
import com.google.android.gms.internal.ads.zzbil;
import com.google.android.gms.internal.ads.zzbim;
import com.google.android.gms.internal.ads.zzbne;
import com.google.android.gms.internal.ads.zzbnf;
import com.google.android.gms.internal.ads.zzcgd;
import com.google.android.gms.internal.ads.zzdhc;
import com.google.android.gms.internal.ads.zzexv;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class w0 extends zzasw implements x0 {
    public w0() {
        super("com.google.android.gms.ads.internal.client.IClientApi");
    }

    @Override // com.google.android.gms.internal.ads.zzasw
    public final boolean zzbE(int i10, Parcel parcel, Parcel parcel2, int i11) {
        IInterface iInterfaceZ;
        switch (i10) {
            case 1:
                sb.a aVarR = sb.a.AbstractBinderC0195a.r(parcel.readStrongBinder());
                e4 e4Var = (e4) zzasx.zza(parcel, e4.CREATOR);
                String string = parcel.readString();
                zzbnf zzbnfVarZzf = zzbne.zzf(parcel.readStrongBinder());
                int i12 = parcel.readInt();
                zzasx.zzc(parcel);
                iInterfaceZ = ((ClientApi) this).z(aVarR, e4Var, string, zzbnfVarZzf, i12);
                break;
            case 2:
                sb.a aVarR2 = sb.a.AbstractBinderC0195a.r(parcel.readStrongBinder());
                e4 e4Var2 = (e4) zzasx.zza(parcel, e4.CREATOR);
                String string2 = parcel.readString();
                zzbnf zzbnfVarZzf2 = zzbne.zzf(parcel.readStrongBinder());
                int i13 = parcel.readInt();
                zzasx.zzc(parcel);
                iInterfaceZ = ((ClientApi) this).H(aVarR2, e4Var2, string2, zzbnfVarZzf2, i13);
                break;
            case 3:
                sb.a aVarR3 = sb.a.AbstractBinderC0195a.r(parcel.readStrongBinder());
                String string3 = parcel.readString();
                zzbnf zzbnfVarZzf3 = zzbne.zzf(parcel.readStrongBinder());
                int i14 = parcel.readInt();
                zzasx.zzc(parcel);
                iInterfaceZ = ((ClientApi) this).y(aVarR3, string3, zzbnfVarZzf3, i14);
                break;
            case 4:
            case 7:
                sb.a.AbstractBinderC0195a.r(parcel.readStrongBinder());
                zzasx.zzc(parcel);
                parcel2.writeNoException();
                zzasx.zzg(parcel2, null);
                return true;
            case 5:
                sb.a aVarR4 = sb.a.AbstractBinderC0195a.r(parcel.readStrongBinder());
                sb.a aVarR5 = sb.a.AbstractBinderC0195a.r(parcel.readStrongBinder());
                zzasx.zzc(parcel);
                iInterfaceZ = ((ClientApi) this).n(aVarR4, aVarR5);
                break;
            case 6:
                sb.a aVarR6 = sb.a.AbstractBinderC0195a.r(parcel.readStrongBinder());
                zzbnf zzbnfVarZzf4 = zzbne.zzf(parcel.readStrongBinder());
                int i15 = parcel.readInt();
                zzasx.zzc(parcel);
                Context context = (Context) sb.b.I(aVarR6);
                zzexv zzexvVarZzu = zzcgd.zza(context, zzbnfVarZzf4, i15).zzu();
                zzexvVarZzu.zzb(context);
                iInterfaceZ = zzexvVarZzu.zzc().zzb();
                break;
            case 8:
                sb.a aVarR7 = sb.a.AbstractBinderC0195a.r(parcel.readStrongBinder());
                zzasx.zzc(parcel);
                iInterfaceZ = ((ClientApi) this).zzm(aVarR7);
                break;
            case 9:
                sb.a aVarR8 = sb.a.AbstractBinderC0195a.r(parcel.readStrongBinder());
                int i16 = parcel.readInt();
                zzasx.zzc(parcel);
                iInterfaceZ = ((ClientApi) this).zzg(aVarR8, i16);
                break;
            case 10:
                sb.a aVarR9 = sb.a.AbstractBinderC0195a.r(parcel.readStrongBinder());
                e4 e4Var3 = (e4) zzasx.zza(parcel, e4.CREATOR);
                String string4 = parcel.readString();
                int i17 = parcel.readInt();
                zzasx.zzc(parcel);
                iInterfaceZ = ((ClientApi) this).t(aVarR9, e4Var3, string4, i17);
                break;
            case 11:
                sb.a aVarR10 = sb.a.AbstractBinderC0195a.r(parcel.readStrongBinder());
                sb.a aVarR11 = sb.a.AbstractBinderC0195a.r(parcel.readStrongBinder());
                sb.a aVarR12 = sb.a.AbstractBinderC0195a.r(parcel.readStrongBinder());
                zzasx.zzc(parcel);
                zzdhc zzdhcVar = new zzdhc((View) sb.b.I(aVarR10), (HashMap) sb.b.I(aVarR11), (HashMap) sb.b.I(aVarR12));
                parcel2.writeNoException();
                zzasx.zzg(parcel2, zzdhcVar);
                return true;
            case 12:
                sb.a aVarR13 = sb.a.AbstractBinderC0195a.r(parcel.readStrongBinder());
                String string5 = parcel.readString();
                zzbnf zzbnfVarZzf5 = zzbne.zzf(parcel.readStrongBinder());
                int i18 = parcel.readInt();
                zzasx.zzc(parcel);
                iInterfaceZ = ((ClientApi) this).m(aVarR13, string5, zzbnfVarZzf5, i18);
                break;
            case 13:
                sb.a aVarR14 = sb.a.AbstractBinderC0195a.r(parcel.readStrongBinder());
                e4 e4Var4 = (e4) zzasx.zza(parcel, e4.CREATOR);
                String string6 = parcel.readString();
                zzbnf zzbnfVarZzf6 = zzbne.zzf(parcel.readStrongBinder());
                int i19 = parcel.readInt();
                zzasx.zzc(parcel);
                iInterfaceZ = ((ClientApi) this).e(aVarR14, e4Var4, string6, zzbnfVarZzf6, i19);
                break;
            case 14:
                sb.a aVarR15 = sb.a.AbstractBinderC0195a.r(parcel.readStrongBinder());
                zzbnf zzbnfVarZzf7 = zzbne.zzf(parcel.readStrongBinder());
                int i20 = parcel.readInt();
                zzasx.zzc(parcel);
                iInterfaceZ = ((ClientApi) this).x(aVarR15, zzbnfVarZzf7, i20);
                break;
            case 15:
                sb.a aVarR16 = sb.a.AbstractBinderC0195a.r(parcel.readStrongBinder());
                zzbnf zzbnfVarZzf8 = zzbne.zzf(parcel.readStrongBinder());
                int i21 = parcel.readInt();
                zzasx.zzc(parcel);
                iInterfaceZ = ((ClientApi) this).i(aVarR16, zzbnfVarZzf8, i21);
                break;
            case 16:
                sb.a aVarR17 = sb.a.AbstractBinderC0195a.r(parcel.readStrongBinder());
                zzbnf zzbnfVarZzf9 = zzbne.zzf(parcel.readStrongBinder());
                int i22 = parcel.readInt();
                zzbim zzbimVarZzc = zzbil.zzc(parcel.readStrongBinder());
                zzasx.zzc(parcel);
                iInterfaceZ = ((ClientApi) this).w(aVarR17, zzbnfVarZzf9, i22, zzbimVarZzc);
                break;
            case 17:
                sb.a aVarR18 = sb.a.AbstractBinderC0195a.r(parcel.readStrongBinder());
                zzbnf zzbnfVarZzf10 = zzbne.zzf(parcel.readStrongBinder());
                int i23 = parcel.readInt();
                zzasx.zzc(parcel);
                iInterfaceZ = ((ClientApi) this).A(aVarR18, zzbnfVarZzf10, i23);
                break;
            default:
                return false;
        }
        parcel2.writeNoException();
        zzasx.zzg(parcel2, iInterfaceZ);
        return true;
    }
}
