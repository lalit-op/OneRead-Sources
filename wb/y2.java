package wb;

import android.os.Bundle;
import android.os.Parcel;
import com.google.android.gms.internal.measurement.zzbn;
import com.google.android.gms.internal.measurement.zzbo;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutionException;

/* JADX INFO: loaded from: classes2.dex */
public abstract class y2 extends zzbn implements z2 {
    public y2() {
        super("com.google.android.gms.measurement.internal.IMeasurementService");
    }

    @Override // com.google.android.gms.internal.measurement.zzbn
    public final boolean zza(int i10, Parcel parcel, Parcel parcel2, int i11) {
        ArrayList arrayList;
        List listJ;
        switch (i10) {
            case 1:
                s sVar = (s) zzbo.zza(parcel, s.CREATOR);
                m7 m7Var = (m7) zzbo.zza(parcel, m7.CREATOR);
                zzbo.zzc(parcel);
                ((u4) this).g(sVar, m7Var);
                parcel2.writeNoException();
                return true;
            case 2:
                g7 g7Var = (g7) zzbo.zza(parcel, g7.CREATOR);
                m7 m7Var2 = (m7) zzbo.zza(parcel, m7.CREATOR);
                zzbo.zzc(parcel);
                ((u4) this).l(g7Var, m7Var2);
                parcel2.writeNoException();
                return true;
            case 3:
            case 8:
            default:
                return false;
            case 4:
                m7 m7Var3 = (m7) zzbo.zza(parcel, m7.CREATOR);
                zzbo.zzc(parcel);
                ((u4) this).D(m7Var3);
                parcel2.writeNoException();
                return true;
            case 5:
                s sVar2 = (s) zzbo.zza(parcel, s.CREATOR);
                String string = parcel.readString();
                parcel.readString();
                zzbo.zzc(parcel);
                u4 u4Var = (u4) this;
                com.google.android.gms.common.internal.l.h(sVar2);
                com.google.android.gms.common.internal.l.e(string);
                u4Var.J(string, true);
                u4Var.r(new ya.a1(3, string, u4Var, sVar2));
                parcel2.writeNoException();
                return true;
            case 6:
                m7 m7Var4 = (m7) zzbo.zza(parcel, m7.CREATOR);
                zzbo.zzc(parcel);
                ((u4) this).a(m7Var4);
                parcel2.writeNoException();
                return true;
            case 7:
                m7 m7Var5 = (m7) zzbo.zza(parcel, m7.CREATOR);
                boolean zZzf = zzbo.zzf(parcel);
                zzbo.zzc(parcel);
                u4 u4Var2 = (u4) this;
                u4Var2.I(m7Var5);
                String str = m7Var5.f18187a;
                com.google.android.gms.common.internal.l.h(str);
                d7 d7Var = u4Var2.f18345a;
                try {
                    List<i7> list = (List) d7Var.zzaB().i(new c4(1, str, u4Var2)).get();
                    arrayList = new ArrayList(list.size());
                    for (i7 i7Var : list) {
                        if (zZzf || !k7.P(i7Var.f18057c)) {
                            arrayList.add(new g7(i7Var));
                        }
                        break;
                    }
                } catch (InterruptedException | ExecutionException e4) {
                    i3 i3VarZzaA = d7Var.zzaA();
                    i3VarZzaA.f18035f.c(i3.l(str), "Failed to get user properties. appId", e4);
                    arrayList = null;
                }
                parcel2.writeNoException();
                parcel2.writeTypedList(arrayList);
                return true;
            case 9:
                s sVar3 = (s) zzbo.zza(parcel, s.CREATOR);
                String string2 = parcel.readString();
                zzbo.zzc(parcel);
                byte[] bArrF = ((u4) this).F(sVar3, string2);
                parcel2.writeNoException();
                parcel2.writeByteArray(bArrF);
                return true;
            case 10:
                long j10 = parcel.readLong();
                String string3 = parcel.readString();
                String string4 = parcel.readString();
                String string5 = parcel.readString();
                zzbo.zzc(parcel);
                ((u4) this).p(j10, string3, string4, string5);
                parcel2.writeNoException();
                return true;
            case 11:
                m7 m7Var6 = (m7) zzbo.zza(parcel, m7.CREATOR);
                zzbo.zzc(parcel);
                String strK = ((u4) this).k(m7Var6);
                parcel2.writeNoException();
                parcel2.writeString(strK);
                return true;
            case 12:
                c cVar = (c) zzbo.zza(parcel, c.CREATOR);
                m7 m7Var7 = (m7) zzbo.zza(parcel, m7.CREATOR);
                zzbo.zzc(parcel);
                ((u4) this).q(cVar, m7Var7);
                parcel2.writeNoException();
                return true;
            case 13:
                c cVar2 = (c) zzbo.zza(parcel, c.CREATOR);
                zzbo.zzc(parcel);
                u4 u4Var3 = (u4) this;
                com.google.android.gms.common.internal.l.h(cVar2);
                com.google.android.gms.common.internal.l.h(cVar2.f17893c);
                com.google.android.gms.common.internal.l.e(cVar2.f17891a);
                u4Var3.J(cVar2.f17891a, true);
                u4Var3.r(new wa.t2(2, u4Var3, new c(cVar2)));
                parcel2.writeNoException();
                return true;
            case 14:
                String string6 = parcel.readString();
                String string7 = parcel.readString();
                boolean zZzf2 = zzbo.zzf(parcel);
                m7 m7Var8 = (m7) zzbo.zza(parcel, m7.CREATOR);
                zzbo.zzc(parcel);
                listJ = ((u4) this).j(string6, string7, zZzf2, m7Var8);
                break;
            case 15:
                String string8 = parcel.readString();
                String string9 = parcel.readString();
                String string10 = parcel.readString();
                boolean zZzf3 = zzbo.zzf(parcel);
                zzbo.zzc(parcel);
                listJ = ((u4) this).b(string8, string9, string10, zZzf3);
                break;
            case 16:
                String string11 = parcel.readString();
                String string12 = parcel.readString();
                m7 m7Var9 = (m7) zzbo.zza(parcel, m7.CREATOR);
                zzbo.zzc(parcel);
                listJ = ((u4) this).C(string11, string12, m7Var9);
                break;
            case 17:
                String string13 = parcel.readString();
                String string14 = parcel.readString();
                String string15 = parcel.readString();
                zzbo.zzc(parcel);
                listJ = ((u4) this).f(string13, string14, string15);
                break;
            case 18:
                m7 m7Var10 = (m7) zzbo.zza(parcel, m7.CREATOR);
                zzbo.zzc(parcel);
                ((u4) this).h(m7Var10);
                parcel2.writeNoException();
                return true;
            case 19:
                Bundle bundle = (Bundle) zzbo.zza(parcel, Bundle.CREATOR);
                m7 m7Var11 = (m7) zzbo.zza(parcel, m7.CREATOR);
                zzbo.zzc(parcel);
                ((u4) this).E(bundle, m7Var11);
                parcel2.writeNoException();
                return true;
            case 20:
                m7 m7Var12 = (m7) zzbo.zza(parcel, m7.CREATOR);
                zzbo.zzc(parcel);
                ((u4) this).v(m7Var12);
                parcel2.writeNoException();
                return true;
        }
        parcel2.writeNoException();
        parcel2.writeTypedList(listJ);
        return true;
    }
}
