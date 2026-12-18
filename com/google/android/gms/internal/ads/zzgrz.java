package com.google.android.gms.internal.ads;

import androidx.appcompat.widget.wps.fc.hssf.formula.eval.FunctionEval;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.List;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes2.dex */
final class zzgrz<T> implements zzgsp<T> {
    private static final int[] zza = new int[0];
    private static final Unsafe zzb = zzgtq.zzi();
    private final int[] zzc;
    private final Object[] zzd;
    private final int zze;
    private final int zzf;
    private final zzgrw zzg;
    private final boolean zzh;
    private final boolean zzi;
    private final boolean zzj;
    private final int[] zzk;
    private final int zzl;
    private final int zzm;
    private final zzgrk zzn;
    private final zzgtg zzo;
    private final zzgpz zzp;
    private final zzgsb zzq;
    private final zzgrr zzr;

    private zzgrz(int[] iArr, Object[] objArr, int i10, int i11, zzgrw zzgrwVar, boolean z10, boolean z11, int[] iArr2, int i12, int i13, zzgsb zzgsbVar, zzgrk zzgrkVar, zzgtg zzgtgVar, zzgpz zzgpzVar, zzgrr zzgrrVar, byte[] bArr) {
        this.zzc = iArr;
        this.zzd = objArr;
        this.zze = i10;
        this.zzf = i11;
        this.zzi = zzgrwVar instanceof zzgqm;
        this.zzj = z10;
        boolean z12 = false;
        if (zzgpzVar != null && zzgpzVar.zzh(zzgrwVar)) {
            z12 = true;
        }
        this.zzh = z12;
        this.zzk = iArr2;
        this.zzl = i12;
        this.zzm = i13;
        this.zzq = zzgsbVar;
        this.zzn = zzgrkVar;
        this.zzo = zzgtgVar;
        this.zzp = zzgpzVar;
        this.zzg = zzgrwVar;
        this.zzr = zzgrrVar;
    }

    private static long zzA(Object obj, long j10) {
        return ((Long) zzgtq.zzh(obj, j10)).longValue();
    }

    private final zzgqq zzB(int i10) {
        int i11 = i10 / 3;
        return (zzgqq) this.zzd[i11 + i11 + 1];
    }

    private final zzgsp zzC(int i10) {
        int i11 = i10 / 3;
        int i12 = i11 + i11;
        zzgsp zzgspVar = (zzgsp) this.zzd[i12];
        if (zzgspVar != null) {
            return zzgspVar;
        }
        zzgsp zzgspVarZzb = zzgse.zza().zzb((Class) this.zzd[i12 + 1]);
        this.zzd[i12] = zzgspVarZzb;
        return zzgspVarZzb;
    }

    private final Object zzD(Object obj, int i10, Object obj2, zzgtg zzgtgVar, Object obj3) {
        int i11 = this.zzc[i10];
        Object objZzh = zzgtq.zzh(obj, zzz(i10) & 1048575);
        if (objZzh == null || zzB(i10) == null) {
            return obj2;
        }
        throw null;
    }

    private final Object zzE(int i10) {
        int i11 = i10 / 3;
        return this.zzd[i11 + i11];
    }

    private final Object zzF(Object obj, int i10) {
        zzgsp zzgspVarZzC = zzC(i10);
        int iZzz = zzz(i10) & 1048575;
        if (!zzS(obj, i10)) {
            return zzgspVarZzC.zze();
        }
        Object object = zzb.getObject(obj, iZzz);
        if (zzV(object)) {
            return object;
        }
        Object objZze = zzgspVarZzC.zze();
        if (object != null) {
            zzgspVarZzC.zzg(objZze, object);
        }
        return objZze;
    }

    private final Object zzG(Object obj, int i10, int i11) {
        zzgsp zzgspVarZzC = zzC(i11);
        if (!zzW(obj, i10, i11)) {
            return zzgspVarZzC.zze();
        }
        Object object = zzb.getObject(obj, zzz(i11) & 1048575);
        if (zzV(object)) {
            return object;
        }
        Object objZze = zzgspVarZzC.zze();
        if (object != null) {
            zzgspVarZzC.zzg(objZze, object);
        }
        return objZze;
    }

    private static Field zzH(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            String name = cls.getName();
            String string = Arrays.toString(declaredFields);
            StringBuilder sbL = a.a.l("Field ", str, " for ", name, " not found. Known fields are ");
            sbL.append(string);
            throw new RuntimeException(sbL.toString());
        }
    }

    private static void zzI(Object obj) {
        if (!zzV(obj)) {
            throw new IllegalArgumentException("Mutating immutable message: ".concat(String.valueOf(obj)));
        }
    }

    private final void zzJ(Object obj, Object obj2, int i10) {
        if (zzS(obj2, i10)) {
            int iZzz = zzz(i10) & 1048575;
            Unsafe unsafe = zzb;
            long j10 = iZzz;
            Object object = unsafe.getObject(obj2, j10);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + this.zzc[i10] + " is present but null: " + obj2.toString());
            }
            zzgsp zzgspVarZzC = zzC(i10);
            if (!zzS(obj, i10)) {
                if (zzV(object)) {
                    Object objZze = zzgspVarZzC.zze();
                    zzgspVarZzC.zzg(objZze, object);
                    unsafe.putObject(obj, j10, objZze);
                } else {
                    unsafe.putObject(obj, j10, object);
                }
                zzM(obj, i10);
                return;
            }
            Object object2 = unsafe.getObject(obj, j10);
            if (!zzV(object2)) {
                Object objZze2 = zzgspVarZzC.zze();
                zzgspVarZzC.zzg(objZze2, object2);
                unsafe.putObject(obj, j10, objZze2);
                object2 = objZze2;
            }
            zzgspVarZzC.zzg(object2, object);
        }
    }

    private final void zzK(Object obj, Object obj2, int i10) {
        int i11 = this.zzc[i10];
        if (zzW(obj2, i11, i10)) {
            int iZzz = zzz(i10) & 1048575;
            Unsafe unsafe = zzb;
            long j10 = iZzz;
            Object object = unsafe.getObject(obj2, j10);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + this.zzc[i10] + " is present but null: " + obj2.toString());
            }
            zzgsp zzgspVarZzC = zzC(i10);
            if (!zzW(obj, i11, i10)) {
                if (zzV(object)) {
                    Object objZze = zzgspVarZzC.zze();
                    zzgspVarZzC.zzg(objZze, object);
                    unsafe.putObject(obj, j10, objZze);
                } else {
                    unsafe.putObject(obj, j10, object);
                }
                zzN(obj, i11, i10);
                return;
            }
            Object object2 = unsafe.getObject(obj, j10);
            if (!zzV(object2)) {
                Object objZze2 = zzgspVarZzC.zze();
                zzgspVarZzC.zzg(objZze2, object2);
                unsafe.putObject(obj, j10, objZze2);
                object2 = objZze2;
            }
            zzgspVarZzC.zzg(object2, object);
        }
    }

    private final void zzL(Object obj, int i10, zzgsh zzgshVar) {
        int i11;
        Object objZzr;
        if (zzR(i10)) {
            i11 = i10 & 1048575;
            objZzr = zzgshVar.zzs();
        } else {
            i11 = i10 & 1048575;
            objZzr = this.zzi ? zzgshVar.zzr() : zzgshVar.zzp();
        }
        zzgtq.zzv(obj, i11, objZzr);
    }

    private final void zzM(Object obj, int i10) {
        int iZzw = zzw(i10);
        long j10 = 1048575 & iZzw;
        if (j10 == 1048575) {
            return;
        }
        zzgtq.zzt(obj, j10, (1 << (iZzw >>> 20)) | zzgtq.zzd(obj, j10));
    }

    private final void zzN(Object obj, int i10, int i11) {
        zzgtq.zzt(obj, zzw(i11) & 1048575, i10);
    }

    private final void zzO(Object obj, int i10, Object obj2) {
        zzb.putObject(obj, zzz(i10) & 1048575, obj2);
        zzM(obj, i10);
    }

    private final void zzP(Object obj, int i10, int i11, Object obj2) {
        zzb.putObject(obj, zzz(i11) & 1048575, obj2);
        zzN(obj, i10, i11);
    }

    private final boolean zzQ(Object obj, Object obj2, int i10) {
        return zzS(obj, i10) == zzS(obj2, i10);
    }

    private static boolean zzR(int i10) {
        return (i10 & 536870912) != 0;
    }

    private final boolean zzS(Object obj, int i10) {
        int iZzw = zzw(i10);
        long j10 = iZzw & 1048575;
        if (j10 != 1048575) {
            return (zzgtq.zzd(obj, j10) & (1 << (iZzw >>> 20))) != 0;
        }
        int iZzz = zzz(i10);
        long j11 = iZzz & 1048575;
        switch (zzy(iZzz)) {
            case 0:
                return Double.doubleToRawLongBits(zzgtq.zzb(obj, j11)) != 0;
            case 1:
                return Float.floatToRawIntBits(zzgtq.zzc(obj, j11)) != 0;
            case 2:
                return zzgtq.zzf(obj, j11) != 0;
            case 3:
                return zzgtq.zzf(obj, j11) != 0;
            case 4:
                return zzgtq.zzd(obj, j11) != 0;
            case 5:
                return zzgtq.zzf(obj, j11) != 0;
            case 6:
                return zzgtq.zzd(obj, j11) != 0;
            case 7:
                return zzgtq.zzz(obj, j11);
            case 8:
                Object objZzh = zzgtq.zzh(obj, j11);
                if (objZzh instanceof String) {
                    return !((String) objZzh).isEmpty();
                }
                if (objZzh instanceof zzgpe) {
                    return !zzgpe.zzb.equals(objZzh);
                }
                throw new IllegalArgumentException();
            case 9:
                return zzgtq.zzh(obj, j11) != null;
            case 10:
                return !zzgpe.zzb.equals(zzgtq.zzh(obj, j11));
            case 11:
                return zzgtq.zzd(obj, j11) != 0;
            case 12:
                return zzgtq.zzd(obj, j11) != 0;
            case 13:
                return zzgtq.zzd(obj, j11) != 0;
            case 14:
                return zzgtq.zzf(obj, j11) != 0;
            case 15:
                return zzgtq.zzd(obj, j11) != 0;
            case 16:
                return zzgtq.zzf(obj, j11) != 0;
            case 17:
                return zzgtq.zzh(obj, j11) != null;
            default:
                throw new IllegalArgumentException();
        }
    }

    private final boolean zzT(Object obj, int i10, int i11, int i12, int i13) {
        if (i11 == 1048575) {
            return zzS(obj, i10);
        }
        return (i12 & i13) != 0;
    }

    private static boolean zzU(Object obj, int i10, zzgsp zzgspVar) {
        return zzgspVar.zzk(zzgtq.zzh(obj, i10 & 1048575));
    }

    private static boolean zzV(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof zzgqm) {
            return ((zzgqm) obj).zzaX();
        }
        return true;
    }

    private final boolean zzW(Object obj, int i10, int i11) {
        return zzgtq.zzd(obj, (long) (zzw(i11) & 1048575)) == i10;
    }

    private static boolean zzX(Object obj, long j10) {
        return ((Boolean) zzgtq.zzh(obj, j10)).booleanValue();
    }

    private final void zzY(zzgpu zzgpuVar, int i10, Object obj, int i11) {
        if (obj == null) {
            return;
        }
        throw null;
    }

    private static final void zzZ(int i10, Object obj, zzgpu zzgpuVar) {
        if (obj instanceof String) {
            zzgpuVar.zzF(i10, (String) obj);
        } else {
            zzgpuVar.zzd(i10, (zzgpe) obj);
        }
    }

    public static zzgth zzd(Object obj) {
        zzgqm zzgqmVar = (zzgqm) obj;
        zzgth zzgthVar = zzgqmVar.zzc;
        if (zzgthVar != zzgth.zzc()) {
            return zzgthVar;
        }
        zzgth zzgthVarZzf = zzgth.zzf();
        zzgqmVar.zzc = zzgthVarZzf;
        return zzgthVarZzf;
    }

    /* JADX WARN: Code duplicated, block: B:124:0x026c  */
    /* JADX WARN: Code duplicated, block: B:125:0x026f  */
    /* JADX WARN: Code duplicated, block: B:128:0x0284  */
    /* JADX WARN: Code duplicated, block: B:129:0x0287  */
    /* JADX WARN: Code duplicated, block: B:178:0x036e  */
    public static zzgrz zzl(Class cls, zzgrt zzgrtVar, zzgsb zzgsbVar, zzgrk zzgrkVar, zzgtg zzgtgVar, zzgpz zzgpzVar, zzgrr zzgrrVar) {
        int i10;
        int iCharAt;
        int iCharAt2;
        int[] iArr;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        char cCharAt;
        int i16;
        char cCharAt2;
        int i17;
        char cCharAt3;
        int i18;
        char cCharAt4;
        int i19;
        char cCharAt5;
        int i20;
        char cCharAt6;
        int i21;
        char cCharAt7;
        int i22;
        char cCharAt8;
        int i23;
        int i24;
        int i25;
        int iObjectFieldOffset;
        int i26;
        int i27;
        int iObjectFieldOffset2;
        int iObjectFieldOffset3;
        Field fieldZzH;
        char cCharAt9;
        int i28;
        int i29;
        int i30;
        int i31;
        Object obj;
        Field fieldZzH2;
        int i32;
        Object obj2;
        Field fieldZzH3;
        int i33;
        char cCharAt10;
        int i34;
        char cCharAt11;
        int i35;
        char cCharAt12;
        int i36;
        char cCharAt13;
        if (!(zzgrtVar instanceof zzgsg)) {
            throw null;
        }
        zzgsg zzgsgVar = (zzgsg) zzgrtVar;
        int iZzc = zzgsgVar.zzc();
        String strZzd = zzgsgVar.zzd();
        int length = strZzd.length();
        int i37 = 0;
        int i38 = 55296;
        if (strZzd.charAt(0) >= 55296) {
            int i39 = 1;
            while (true) {
                i10 = i39 + 1;
                if (strZzd.charAt(i39) < 55296) {
                    break;
                }
                i39 = i10;
            }
        } else {
            i10 = 1;
        }
        int i40 = i10 + 1;
        int iCharAt3 = strZzd.charAt(i10);
        if (iCharAt3 >= 55296) {
            int i41 = iCharAt3 & 8191;
            int i42 = 13;
            while (true) {
                i36 = i40 + 1;
                cCharAt13 = strZzd.charAt(i40);
                if (cCharAt13 < 55296) {
                    break;
                }
                i41 |= (cCharAt13 & 8191) << i42;
                i42 += 13;
                i40 = i36;
            }
            iCharAt3 = i41 | (cCharAt13 << i42);
            i40 = i36;
        }
        if (iCharAt3 == 0) {
            iArr = zza;
            i11 = 0;
            i12 = 0;
            iCharAt = 0;
            iCharAt2 = 0;
            i14 = 0;
            i13 = 0;
        } else {
            int i43 = i40 + 1;
            int iCharAt4 = strZzd.charAt(i40);
            if (iCharAt4 >= 55296) {
                int i44 = iCharAt4 & 8191;
                int i45 = 13;
                while (true) {
                    i22 = i43 + 1;
                    cCharAt8 = strZzd.charAt(i43);
                    if (cCharAt8 < 55296) {
                        break;
                    }
                    i44 |= (cCharAt8 & 8191) << i45;
                    i45 += 13;
                    i43 = i22;
                }
                iCharAt4 = i44 | (cCharAt8 << i45);
                i43 = i22;
            }
            int i46 = i43 + 1;
            int iCharAt5 = strZzd.charAt(i43);
            if (iCharAt5 >= 55296) {
                int i47 = iCharAt5 & 8191;
                int i48 = 13;
                while (true) {
                    i21 = i46 + 1;
                    cCharAt7 = strZzd.charAt(i46);
                    if (cCharAt7 < 55296) {
                        break;
                    }
                    i47 |= (cCharAt7 & 8191) << i48;
                    i48 += 13;
                    i46 = i21;
                }
                iCharAt5 = i47 | (cCharAt7 << i48);
                i46 = i21;
            }
            int i49 = i46 + 1;
            int iCharAt6 = strZzd.charAt(i46);
            if (iCharAt6 >= 55296) {
                int i50 = iCharAt6 & 8191;
                int i51 = 13;
                while (true) {
                    i20 = i49 + 1;
                    cCharAt6 = strZzd.charAt(i49);
                    if (cCharAt6 < 55296) {
                        break;
                    }
                    i50 |= (cCharAt6 & 8191) << i51;
                    i51 += 13;
                    i49 = i20;
                }
                iCharAt6 = i50 | (cCharAt6 << i51);
                i49 = i20;
            }
            int i52 = i49 + 1;
            int iCharAt7 = strZzd.charAt(i49);
            if (iCharAt7 >= 55296) {
                int i53 = iCharAt7 & 8191;
                int i54 = 13;
                while (true) {
                    i19 = i52 + 1;
                    cCharAt5 = strZzd.charAt(i52);
                    if (cCharAt5 < 55296) {
                        break;
                    }
                    i53 |= (cCharAt5 & 8191) << i54;
                    i54 += 13;
                    i52 = i19;
                }
                iCharAt7 = i53 | (cCharAt5 << i54);
                i52 = i19;
            }
            int i55 = i52 + 1;
            iCharAt = strZzd.charAt(i52);
            if (iCharAt >= 55296) {
                int i56 = iCharAt & 8191;
                int i57 = 13;
                while (true) {
                    i18 = i55 + 1;
                    cCharAt4 = strZzd.charAt(i55);
                    if (cCharAt4 < 55296) {
                        break;
                    }
                    i56 |= (cCharAt4 & 8191) << i57;
                    i57 += 13;
                    i55 = i18;
                }
                iCharAt = i56 | (cCharAt4 << i57);
                i55 = i18;
            }
            int i58 = i55 + 1;
            iCharAt2 = strZzd.charAt(i55);
            if (iCharAt2 >= 55296) {
                int i59 = iCharAt2 & 8191;
                int i60 = 13;
                while (true) {
                    i17 = i58 + 1;
                    cCharAt3 = strZzd.charAt(i58);
                    if (cCharAt3 < 55296) {
                        break;
                    }
                    i59 |= (cCharAt3 & 8191) << i60;
                    i60 += 13;
                    i58 = i17;
                }
                iCharAt2 = i59 | (cCharAt3 << i60);
                i58 = i17;
            }
            int i61 = i58 + 1;
            int iCharAt8 = strZzd.charAt(i58);
            if (iCharAt8 >= 55296) {
                int i62 = iCharAt8 & 8191;
                int i63 = 13;
                while (true) {
                    i16 = i61 + 1;
                    cCharAt2 = strZzd.charAt(i61);
                    if (cCharAt2 < 55296) {
                        break;
                    }
                    i62 |= (cCharAt2 & 8191) << i63;
                    i63 += 13;
                    i61 = i16;
                }
                iCharAt8 = i62 | (cCharAt2 << i63);
                i61 = i16;
            }
            int i64 = i61 + 1;
            int iCharAt9 = strZzd.charAt(i61);
            if (iCharAt9 >= 55296) {
                int i65 = iCharAt9 & 8191;
                int i66 = i64;
                int i67 = 13;
                while (true) {
                    i15 = i66 + 1;
                    cCharAt = strZzd.charAt(i66);
                    if (cCharAt < 55296) {
                        break;
                    }
                    i65 |= (cCharAt & 8191) << i67;
                    i67 += 13;
                    i66 = i15;
                }
                iCharAt9 = i65 | (cCharAt << i67);
                i64 = i15;
            }
            int i68 = iCharAt9 + iCharAt2 + iCharAt8;
            int i69 = iCharAt4 + iCharAt4 + iCharAt5;
            int[] iArr2 = new int[i68];
            i37 = iCharAt4;
            iArr = iArr2;
            i11 = iCharAt6;
            i12 = i69;
            i13 = iCharAt9;
            i40 = i64;
            i14 = iCharAt7;
        }
        Unsafe unsafe = zzb;
        Object[] objArrZze = zzgsgVar.zze();
        Class<?> cls2 = zzgsgVar.zza().getClass();
        int i70 = i13 + iCharAt2;
        int i71 = iCharAt + iCharAt;
        int[] iArr3 = new int[iCharAt * 3];
        Object[] objArr = new Object[i71];
        int i72 = i13;
        int i73 = i70;
        int i74 = 0;
        int i75 = 0;
        while (true) {
            boolean z10 = iZzc == 2;
            if (i40 >= length) {
                return new zzgrz(iArr3, objArr, i11, i14, zzgsgVar.zza(), z10, false, iArr, i13, i70, zzgsbVar, zzgrkVar, zzgtgVar, zzgpzVar, zzgrrVar, null);
            }
            int i76 = i40 + 1;
            int iCharAt10 = strZzd.charAt(i40);
            if (iCharAt10 >= i38) {
                int i77 = iCharAt10 & 8191;
                int i78 = i76;
                int i79 = 13;
                while (true) {
                    i35 = i78 + 1;
                    cCharAt12 = strZzd.charAt(i78);
                    i23 = iZzc;
                    if (cCharAt12 < 55296) {
                        break;
                    }
                    i77 |= (cCharAt12 & 8191) << i79;
                    i79 += 13;
                    i78 = i35;
                    iZzc = i23;
                }
                iCharAt10 = i77 | (cCharAt12 << i79);
                i24 = i35;
            } else {
                i23 = iZzc;
                i24 = i76;
            }
            int i80 = i24 + 1;
            int iCharAt11 = strZzd.charAt(i24);
            int i81 = length;
            char c4 = 55296;
            if (iCharAt11 >= 55296) {
                int i82 = iCharAt11 & 8191;
                int i83 = 13;
                while (true) {
                    i34 = i80 + 1;
                    cCharAt11 = strZzd.charAt(i80);
                    if (cCharAt11 < c4) {
                        break;
                    }
                    i82 |= (cCharAt11 & 8191) << i83;
                    i83 += 13;
                    i80 = i34;
                    c4 = 55296;
                }
                iCharAt11 = i82 | (cCharAt11 << i83);
                i80 = i34;
            }
            if ((iCharAt11 & 1024) != 0) {
                iArr[i75] = i74;
                i75++;
            }
            int i84 = iCharAt11 & FunctionEval.FunctionID.EXTERNAL_FUNC;
            int i85 = i14;
            if (i84 >= 51) {
                int i86 = i80 + 1;
                int iCharAt12 = strZzd.charAt(i80);
                if (iCharAt12 >= 55296) {
                    int i87 = iCharAt12 & 8191;
                    int i88 = i86;
                    int i89 = 13;
                    while (true) {
                        i33 = i88 + 1;
                        cCharAt10 = strZzd.charAt(i88);
                        i25 = i11;
                        if (cCharAt10 < 55296) {
                            break;
                        }
                        i87 |= (cCharAt10 & 8191) << i89;
                        i89 += 13;
                        i88 = i33;
                        i11 = i25;
                    }
                    iCharAt12 = i87 | (cCharAt10 << i89);
                    i29 = i33;
                } else {
                    i25 = i11;
                    i29 = i86;
                }
                int i90 = i84 - 51;
                int i91 = i29;
                if (i90 == 9 || i90 == 17) {
                    int i92 = i74 / 3;
                    i30 = i12 + 1;
                    objArr[i92 + i92 + 1] = objArrZze[i12];
                } else {
                    if (i90 == 12 && !z10) {
                        int i93 = i74 / 3;
                        i30 = i12 + 1;
                        objArr[i93 + i93 + 1] = objArrZze[i12];
                    }
                    i31 = iCharAt12 + iCharAt12;
                    obj = objArrZze[i31];
                    if (obj instanceof Field) {
                        fieldZzH2 = (Field) obj;
                    } else {
                        fieldZzH2 = zzH(cls2, (String) obj);
                        objArrZze[i31] = fieldZzH2;
                    }
                    iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldZzH2);
                    i32 = i31 + 1;
                    obj2 = objArrZze[i32];
                    if (obj2 instanceof Field) {
                        fieldZzH3 = (Field) obj2;
                    } else {
                        fieldZzH3 = zzH(cls2, (String) obj2);
                        objArrZze[i32] = fieldZzH3;
                    }
                    iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldZzH3);
                    objArrZze = objArrZze;
                    i26 = i91;
                    i27 = 0;
                }
                i12 = i30;
                i31 = iCharAt12 + iCharAt12;
                obj = objArrZze[i31];
                if (obj instanceof Field) {
                    fieldZzH2 = (Field) obj;
                } else {
                    fieldZzH2 = zzH(cls2, (String) obj);
                    objArrZze[i31] = fieldZzH2;
                }
                iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldZzH2);
                i32 = i31 + 1;
                obj2 = objArrZze[i32];
                if (obj2 instanceof Field) {
                    fieldZzH3 = (Field) obj2;
                } else {
                    fieldZzH3 = zzH(cls2, (String) obj2);
                    objArrZze[i32] = fieldZzH3;
                }
                iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldZzH3);
                objArrZze = objArrZze;
                i26 = i91;
                i27 = 0;
            } else {
                i25 = i11;
                int i94 = i12 + 1;
                Field fieldZzH4 = zzH(cls2, (String) objArrZze[i12]);
                if (i84 == 9 || i84 == 17) {
                    int i95 = i74 / 3;
                    objArr[i95 + i95 + 1] = fieldZzH4.getType();
                } else {
                    if (i84 == 27 || i84 == 49) {
                        int i96 = i74 / 3;
                        i28 = i94 + 1;
                        objArr[i96 + i96 + 1] = objArrZze[i94];
                    } else if (i84 == 12 || i84 == 30 || i84 == 44) {
                        if (!z10) {
                            int i97 = i74 / 3;
                            i28 = i94 + 1;
                            objArr[i97 + i97 + 1] = objArrZze[i94];
                        }
                    } else if (i84 == 50) {
                        int i98 = i72 + 1;
                        iArr[i72] = i74;
                        int i99 = i74 / 3;
                        int i100 = i94 + 1;
                        int i101 = i99 + i99;
                        objArr[i101] = objArrZze[i94];
                        if ((iCharAt11 & 2048) != 0) {
                            i94 = i100 + 1;
                            objArr[i101 + 1] = objArrZze[i100];
                            i72 = i98;
                        } else {
                            i94 = i100;
                            i72 = i98;
                        }
                        iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldZzH4);
                        int iObjectFieldOffset4 = 1048575;
                        if ((iCharAt11 & 4096) == 4096 || i84 > 17) {
                            i26 = i80;
                            i27 = 0;
                        } else {
                            int i102 = i80 + 1;
                            int iCharAt13 = strZzd.charAt(i80);
                            if (iCharAt13 >= 55296) {
                                int i103 = iCharAt13 & 8191;
                                int i104 = 13;
                                while (true) {
                                    i26 = i102 + 1;
                                    cCharAt9 = strZzd.charAt(i102);
                                    if (cCharAt9 < 55296) {
                                        break;
                                    }
                                    i103 |= (cCharAt9 & 8191) << i104;
                                    i104 += 13;
                                    i102 = i26;
                                }
                                iCharAt13 = i103 | (cCharAt9 << i104);
                            } else {
                                i26 = i102;
                            }
                            int i105 = (iCharAt13 / 32) + i37 + i37;
                            Object obj3 = objArrZze[i105];
                            if (obj3 instanceof Field) {
                                fieldZzH = (Field) obj3;
                            } else {
                                fieldZzH = zzH(cls2, (String) obj3);
                                objArrZze[i105] = fieldZzH;
                            }
                            i27 = iCharAt13 % 32;
                            iObjectFieldOffset4 = (int) unsafe.objectFieldOffset(fieldZzH);
                        }
                        if (i84 >= 18 && i84 <= 49) {
                            iArr[i73] = iObjectFieldOffset;
                            i73++;
                        }
                        i12 = i94;
                        iObjectFieldOffset2 = iObjectFieldOffset;
                        iObjectFieldOffset3 = iObjectFieldOffset4;
                    }
                    i94 = i28;
                }
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldZzH4);
                int iObjectFieldOffset5 = 1048575;
                if ((iCharAt11 & 4096) == 4096) {
                    i26 = i80;
                    i27 = 0;
                } else {
                    i26 = i80;
                    i27 = 0;
                }
                if (i84 >= 18) {
                    iArr[i73] = iObjectFieldOffset;
                    i73++;
                }
                i12 = i94;
                iObjectFieldOffset2 = iObjectFieldOffset;
                iObjectFieldOffset3 = iObjectFieldOffset5;
            }
            int i106 = i74 + 1;
            iArr3[i74] = iCharAt10;
            int i107 = i106 + 1;
            iArr3[i106] = ((iCharAt11 & 256) != 0 ? 268435456 : 0) | ((iCharAt11 & 512) != 0 ? 536870912 : 0) | (i84 << 20) | iObjectFieldOffset2;
            i74 = i107 + 1;
            iArr3[i107] = (i27 << 20) | iObjectFieldOffset3;
            objArrZze = objArrZze;
            length = i81;
            i40 = i26;
            iZzc = i23;
            i14 = i85;
            i11 = i25;
            i38 = 55296;
        }
    }

    private static double zzn(Object obj, long j10) {
        return ((Double) zzgtq.zzh(obj, j10)).doubleValue();
    }

    private static float zzo(Object obj, long j10) {
        return ((Float) zzgtq.zzh(obj, j10)).floatValue();
    }

    /* JADX WARN: Code duplicated, block: B:119:0x0246 A[PHI: r3
  0x0246: PHI (r3v111 int) = 
  (r3v74 int)
  (r3v77 int)
  (r3v80 int)
  (r3v83 int)
  (r3v86 int)
  (r3v89 int)
  (r3v92 int)
  (r3v95 int)
  (r3v98 int)
  (r3v101 int)
  (r3v104 int)
  (r3v107 int)
  (r3v110 int)
  (r3v114 int)
 binds: [B:118:0x0244, B:115:0x0237, B:112:0x022a, B:109:0x021d, B:106:0x0210, B:103:0x0203, B:100:0x01f6, B:97:0x01e9, B:94:0x01db, B:91:0x01cd, B:88:0x01bf, B:85:0x01b1, B:82:0x01a3, B:79:0x0195] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:159:0x0352  */
    /* JADX WARN: Code duplicated, block: B:178:0x039f  */
    /* JADX WARN: Code duplicated, block: B:17:0x0048  */
    /* JADX WARN: Code duplicated, block: B:185:0x03b7  */
    /* JADX WARN: Code duplicated, block: B:52:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:61:0x011b  */
    /* JADX WARN: Code duplicated, block: B:68:0x0137  */
    /* JADX WARN: Code duplicated, block: B:72:0x0154  */
    /* JADX WARN: Code duplicated, block: B:75:0x0164  */
    private final int zzp(Object obj) {
        int i10;
        int iZzE;
        int iZzC;
        Object object;
        int i11;
        int iZzE2;
        int iZzE3;
        int iZzq;
        int iZzh;
        int iZzi;
        int iZzE4;
        int iZzC2;
        Object object2;
        int i12;
        Unsafe unsafe = zzb;
        int i13 = 1048575;
        int i14 = 0;
        int iZzE5 = 0;
        int i15 = 1048575;
        int i16 = 0;
        while (i14 < this.zzc.length) {
            int iZzz = zzz(i14);
            int[] iArr = this.zzc;
            int i17 = iArr[i14];
            int iZzy = zzy(iZzz);
            if (iZzy <= 17) {
                int i18 = iArr[i14 + 2];
                int i19 = i18 & i13;
                int i20 = i18 >>> 20;
                if (i19 != i15) {
                    i16 = unsafe.getInt(obj, i19);
                    i15 = i19;
                }
                i10 = 1 << i20;
            } else {
                i10 = 0;
            }
            long j10 = i13 & iZzz;
            switch (iZzy) {
                case 0:
                    if ((i16 & i10) != 0) {
                        iZzh = zzgpt.zzE(i17 << 3) + 8;
                        iZzE5 += iZzh;
                    }
                    break;
                case 1:
                    if ((i16 & i10) != 0) {
                        iZzh = zzgpt.zzE(i17 << 3) + 4;
                        iZzE5 += iZzh;
                    }
                    break;
                case 2:
                    if ((i16 & i10) != 0) {
                        int iZzF = zzgpt.zzF(unsafe.getLong(obj, j10));
                        iZzE = zzgpt.zzE(i17 << 3);
                        iZzC = iZzF;
                        iZzE5 = iZzE + iZzC + iZzE5;
                    }
                    break;
                case 3:
                    if ((i16 & i10) != 0) {
                        int iZzF2 = zzgpt.zzF(unsafe.getLong(obj, j10));
                        iZzE = zzgpt.zzE(i17 << 3);
                        iZzC = iZzF2;
                        iZzE5 = iZzE + iZzC + iZzE5;
                    }
                    break;
                case 4:
                    if ((i16 & i10) != 0) {
                        i11 = i17 << 3;
                        iZzC = zzgpt.zzy(unsafe.getInt(obj, j10));
                        iZzE = zzgpt.zzE(i11);
                        iZzE5 = iZzE + iZzC + iZzE5;
                    }
                    break;
                case 5:
                    if ((i16 & i10) != 0) {
                        iZzh = zzgpt.zzE(i17 << 3) + 8;
                        iZzE5 += iZzh;
                    }
                    break;
                case 6:
                    if ((i16 & i10) != 0) {
                        iZzh = zzgpt.zzE(i17 << 3) + 4;
                        iZzE5 += iZzh;
                    }
                    break;
                case 7:
                    if ((i16 & i10) != 0) {
                        iZzh = zzgpt.zzE(i17 << 3) + 1;
                        iZzE5 += iZzh;
                    }
                    break;
                case 8:
                    if ((i16 & i10) != 0) {
                        object = unsafe.getObject(obj, j10);
                        if (!(object instanceof zzgpe)) {
                            i11 = i17 << 3;
                            iZzC = zzgpt.zzC((String) object);
                            iZzE = zzgpt.zzE(i11);
                            iZzE5 = iZzE + iZzC + iZzE5;
                        }
                        int i21 = zzgpt.zzf;
                        int iZzd = ((zzgpe) object).zzd();
                        iZzE2 = iZzd + zzgpt.zzE(iZzd);
                        iZzE3 = zzgpt.zzE(i17 << 3);
                        iZzh = iZzE2 + iZzE3;
                        iZzE5 += iZzh;
                        break;
                    }
                    break;
                case 9:
                    if ((i16 & i10) != 0) {
                        iZzh = zzgsr.zzo(i17, unsafe.getObject(obj, j10), zzC(i14));
                        iZzE5 += iZzh;
                    }
                    break;
                case 10:
                    if ((i16 & i10) != 0) {
                        object = unsafe.getObject(obj, j10);
                        int i22 = zzgpt.zzf;
                        int iZzd2 = ((zzgpe) object).zzd();
                        iZzE2 = iZzd2 + zzgpt.zzE(iZzd2);
                        iZzE3 = zzgpt.zzE(i17 << 3);
                        iZzh = iZzE2 + iZzE3;
                        iZzE5 += iZzh;
                    }
                    break;
                case 11:
                    if ((i16 & i10) != 0) {
                        i11 = i17 << 3;
                        iZzC = zzgpt.zzE(unsafe.getInt(obj, j10));
                        iZzE = zzgpt.zzE(i11);
                        iZzE5 = iZzE + iZzC + iZzE5;
                    }
                    break;
                case 12:
                    if ((i16 & i10) != 0) {
                        i11 = i17 << 3;
                        iZzC = zzgpt.zzy(unsafe.getInt(obj, j10));
                        iZzE = zzgpt.zzE(i11);
                        iZzE5 = iZzE + iZzC + iZzE5;
                    }
                    break;
                case 13:
                    if ((i16 & i10) != 0) {
                        iZzh = zzgpt.zzE(i17 << 3) + 4;
                        iZzE5 += iZzh;
                    }
                    break;
                case 14:
                    if ((i16 & i10) != 0) {
                        iZzh = zzgpt.zzE(i17 << 3) + 8;
                        iZzE5 += iZzh;
                    }
                    break;
                case 15:
                    if ((i16 & i10) != 0) {
                        iZzq = unsafe.getInt(obj, j10);
                        iZzh = zzgpt.zzE((iZzq >> 31) ^ (iZzq + iZzq)) + zzgpt.zzE(i17 << 3);
                        iZzE5 += iZzh;
                    }
                    break;
                case 16:
                    if ((i10 & i16) != 0) {
                        long j11 = unsafe.getLong(obj, j10);
                        iZzE2 = zzgpt.zzE(i17 << 3);
                        iZzE3 = zzgpt.zzF((j11 >> 63) ^ (j11 + j11));
                        iZzh = iZzE2 + iZzE3;
                        iZzE5 += iZzh;
                    }
                    break;
                case 17:
                    if ((i16 & i10) != 0) {
                        iZzh = zzgpt.zzx(i17, (zzgrw) unsafe.getObject(obj, j10), zzC(i14));
                        iZzE5 += iZzh;
                    }
                    break;
                case 18:
                case 23:
                case 32:
                    iZzh = zzgsr.zzh(i17, (List) unsafe.getObject(obj, j10), false);
                    iZzE5 += iZzh;
                    break;
                case 19:
                case 24:
                case 31:
                    iZzh = zzgsr.zzf(i17, (List) unsafe.getObject(obj, j10), false);
                    iZzE5 += iZzh;
                    break;
                case 20:
                    iZzh = zzgsr.zzm(i17, (List) unsafe.getObject(obj, j10), false);
                    iZzE5 += iZzh;
                    break;
                case 21:
                    iZzh = zzgsr.zzx(i17, (List) unsafe.getObject(obj, j10), false);
                    iZzE5 += iZzh;
                    break;
                case 22:
                    iZzh = zzgsr.zzk(i17, (List) unsafe.getObject(obj, j10), false);
                    iZzE5 += iZzh;
                    break;
                case 25:
                    iZzh = zzgsr.zza(i17, (List) unsafe.getObject(obj, j10), false);
                    iZzE5 += iZzh;
                    break;
                case 26:
                    iZzh = zzgsr.zzu(i17, (List) unsafe.getObject(obj, j10));
                    iZzE5 += iZzh;
                    break;
                case 27:
                    iZzh = zzgsr.zzp(i17, (List) unsafe.getObject(obj, j10), zzC(i14));
                    iZzE5 += iZzh;
                    break;
                case 28:
                    iZzh = zzgsr.zzc(i17, (List) unsafe.getObject(obj, j10));
                    iZzE5 += iZzh;
                    break;
                case 29:
                    iZzh = zzgsr.zzv(i17, (List) unsafe.getObject(obj, j10), false);
                    iZzE5 += iZzh;
                    break;
                case 30:
                    iZzh = zzgsr.zzd(i17, (List) unsafe.getObject(obj, j10), false);
                    iZzE5 += iZzh;
                    break;
                case 33:
                    iZzh = zzgsr.zzq(i17, (List) unsafe.getObject(obj, j10), false);
                    iZzE5 += iZzh;
                    break;
                case 34:
                    iZzh = zzgsr.zzs(i17, (List) unsafe.getObject(obj, j10), false);
                    iZzE5 += iZzh;
                    break;
                case 35:
                    iZzi = zzgsr.zzi((List) unsafe.getObject(obj, j10));
                    if (iZzi > 0) {
                        iZzE5 += zzgpt.zzE(iZzi) + zzgpt.zzD(i17) + iZzi;
                    }
                    break;
                case 36:
                    iZzi = zzgsr.zzg((List) unsafe.getObject(obj, j10));
                    if (iZzi > 0) {
                        iZzE5 += zzgpt.zzE(iZzi) + zzgpt.zzD(i17) + iZzi;
                    }
                    break;
                case 37:
                    iZzi = zzgsr.zzn((List) unsafe.getObject(obj, j10));
                    if (iZzi > 0) {
                        iZzE5 += zzgpt.zzE(iZzi) + zzgpt.zzD(i17) + iZzi;
                    }
                    break;
                case 38:
                    iZzi = zzgsr.zzy((List) unsafe.getObject(obj, j10));
                    if (iZzi > 0) {
                        iZzE5 += zzgpt.zzE(iZzi) + zzgpt.zzD(i17) + iZzi;
                    }
                    break;
                case 39:
                    iZzi = zzgsr.zzl((List) unsafe.getObject(obj, j10));
                    if (iZzi > 0) {
                        iZzE5 += zzgpt.zzE(iZzi) + zzgpt.zzD(i17) + iZzi;
                    }
                    break;
                case 40:
                    iZzi = zzgsr.zzi((List) unsafe.getObject(obj, j10));
                    if (iZzi > 0) {
                        iZzE5 += zzgpt.zzE(iZzi) + zzgpt.zzD(i17) + iZzi;
                    }
                    break;
                case 41:
                    iZzi = zzgsr.zzg((List) unsafe.getObject(obj, j10));
                    if (iZzi > 0) {
                        iZzE5 += zzgpt.zzE(iZzi) + zzgpt.zzD(i17) + iZzi;
                    }
                    break;
                case 42:
                    iZzi = zzgsr.zzb((List) unsafe.getObject(obj, j10));
                    if (iZzi > 0) {
                        iZzE5 += zzgpt.zzE(iZzi) + zzgpt.zzD(i17) + iZzi;
                    }
                    break;
                case 43:
                    iZzi = zzgsr.zzw((List) unsafe.getObject(obj, j10));
                    if (iZzi > 0) {
                        iZzE5 += zzgpt.zzE(iZzi) + zzgpt.zzD(i17) + iZzi;
                    }
                    break;
                case 44:
                    iZzi = zzgsr.zze((List) unsafe.getObject(obj, j10));
                    if (iZzi > 0) {
                        iZzE5 += zzgpt.zzE(iZzi) + zzgpt.zzD(i17) + iZzi;
                    }
                    break;
                case 45:
                    iZzi = zzgsr.zzg((List) unsafe.getObject(obj, j10));
                    if (iZzi > 0) {
                        iZzE5 += zzgpt.zzE(iZzi) + zzgpt.zzD(i17) + iZzi;
                    }
                    break;
                case 46:
                    iZzi = zzgsr.zzi((List) unsafe.getObject(obj, j10));
                    if (iZzi > 0) {
                        iZzE5 += zzgpt.zzE(iZzi) + zzgpt.zzD(i17) + iZzi;
                    }
                    break;
                case 47:
                    iZzi = zzgsr.zzr((List) unsafe.getObject(obj, j10));
                    if (iZzi > 0) {
                        iZzE5 += zzgpt.zzE(iZzi) + zzgpt.zzD(i17) + iZzi;
                    }
                    break;
                case 48:
                    iZzi = zzgsr.zzt((List) unsafe.getObject(obj, j10));
                    if (iZzi > 0) {
                        iZzE5 += zzgpt.zzE(iZzi) + zzgpt.zzD(i17) + iZzi;
                    }
                    break;
                case 49:
                    iZzh = zzgsr.zzj(i17, (List) unsafe.getObject(obj, j10), zzC(i14));
                    iZzE5 += iZzh;
                    break;
                case 50:
                    zzgrr.zza(i17, unsafe.getObject(obj, j10), zzE(i14));
                    break;
                case 51:
                    if (zzW(obj, i17, i14)) {
                        iZzh = zzgpt.zzE(i17 << 3) + 8;
                        iZzE5 += iZzh;
                    }
                    break;
                case 52:
                    if (zzW(obj, i17, i14)) {
                        iZzh = zzgpt.zzE(i17 << 3) + 4;
                        iZzE5 += iZzh;
                    }
                    break;
                case 53:
                    if (zzW(obj, i17, i14)) {
                        int iZzF3 = zzgpt.zzF(zzA(obj, j10));
                        iZzE4 = zzgpt.zzE(i17 << 3);
                        iZzC2 = iZzF3;
                        iZzE5 += iZzE4 + iZzC2;
                    }
                    break;
                case 54:
                    if (zzW(obj, i17, i14)) {
                        int iZzF4 = zzgpt.zzF(zzA(obj, j10));
                        iZzE4 = zzgpt.zzE(i17 << 3);
                        iZzC2 = iZzF4;
                        iZzE5 += iZzE4 + iZzC2;
                    }
                    break;
                case 55:
                    if (zzW(obj, i17, i14)) {
                        i12 = i17 << 3;
                        iZzC2 = zzgpt.zzy(zzq(obj, j10));
                        iZzE4 = zzgpt.zzE(i12);
                        iZzE5 += iZzE4 + iZzC2;
                    }
                    break;
                case 56:
                    if (zzW(obj, i17, i14)) {
                        iZzh = zzgpt.zzE(i17 << 3) + 8;
                        iZzE5 += iZzh;
                    }
                    break;
                case 57:
                    if (zzW(obj, i17, i14)) {
                        iZzh = zzgpt.zzE(i17 << 3) + 4;
                        iZzE5 += iZzh;
                    }
                    break;
                case 58:
                    if (zzW(obj, i17, i14)) {
                        iZzh = zzgpt.zzE(i17 << 3) + 1;
                        iZzE5 += iZzh;
                    }
                    break;
                case 59:
                    if (zzW(obj, i17, i14)) {
                        object2 = unsafe.getObject(obj, j10);
                        if (!(object2 instanceof zzgpe)) {
                            i12 = i17 << 3;
                            iZzC2 = zzgpt.zzC((String) object2);
                            iZzE4 = zzgpt.zzE(i12);
                            iZzE5 += iZzE4 + iZzC2;
                        }
                        int i23 = zzgpt.zzf;
                        int iZzd3 = ((zzgpe) object2).zzd();
                        iZzE2 = iZzd3 + zzgpt.zzE(iZzd3);
                        iZzE3 = zzgpt.zzE(i17 << 3);
                        iZzh = iZzE2 + iZzE3;
                        iZzE5 += iZzh;
                        break;
                    }
                    break;
                case 60:
                    if (zzW(obj, i17, i14)) {
                        iZzh = zzgsr.zzo(i17, unsafe.getObject(obj, j10), zzC(i14));
                        iZzE5 += iZzh;
                    }
                    break;
                case 61:
                    if (zzW(obj, i17, i14)) {
                        object2 = unsafe.getObject(obj, j10);
                        int i24 = zzgpt.zzf;
                        int iZzd4 = ((zzgpe) object2).zzd();
                        iZzE2 = iZzd4 + zzgpt.zzE(iZzd4);
                        iZzE3 = zzgpt.zzE(i17 << 3);
                        iZzh = iZzE2 + iZzE3;
                        iZzE5 += iZzh;
                    }
                    break;
                case 62:
                    if (zzW(obj, i17, i14)) {
                        i12 = i17 << 3;
                        iZzC2 = zzgpt.zzE(zzq(obj, j10));
                        iZzE4 = zzgpt.zzE(i12);
                        iZzE5 += iZzE4 + iZzC2;
                    }
                    break;
                case 63:
                    if (zzW(obj, i17, i14)) {
                        i12 = i17 << 3;
                        iZzC2 = zzgpt.zzy(zzq(obj, j10));
                        iZzE4 = zzgpt.zzE(i12);
                        iZzE5 += iZzE4 + iZzC2;
                    }
                    break;
                case 64:
                    if (zzW(obj, i17, i14)) {
                        iZzh = zzgpt.zzE(i17 << 3) + 4;
                        iZzE5 += iZzh;
                    }
                    break;
                case 65:
                    if (zzW(obj, i17, i14)) {
                        iZzh = zzgpt.zzE(i17 << 3) + 8;
                        iZzE5 += iZzh;
                    }
                    break;
                case 66:
                    if (zzW(obj, i17, i14)) {
                        iZzq = zzq(obj, j10);
                        iZzh = zzgpt.zzE((iZzq >> 31) ^ (iZzq + iZzq)) + zzgpt.zzE(i17 << 3);
                        iZzE5 += iZzh;
                    }
                    break;
                case 67:
                    if (zzW(obj, i17, i14)) {
                        long jZzA = zzA(obj, j10);
                        iZzE2 = zzgpt.zzE(i17 << 3);
                        iZzE3 = zzgpt.zzF((jZzA >> 63) ^ (jZzA + jZzA));
                        iZzh = iZzE2 + iZzE3;
                        iZzE5 += iZzh;
                    }
                    break;
                case 68:
                    if (zzW(obj, i17, i14)) {
                        iZzh = zzgpt.zzx(i17, (zzgrw) unsafe.getObject(obj, j10), zzC(i14));
                        iZzE5 += iZzh;
                    }
                    break;
            }
            i14 += 3;
            i13 = 1048575;
        }
        zzgtg zzgtgVar = this.zzo;
        int iZza = iZzE5 + zzgtgVar.zza(zzgtgVar.zzd(obj));
        if (!this.zzh) {
            return iZza;
        }
        this.zzp.zza(obj);
        throw null;
    }

    private static int zzq(Object obj, long j10) {
        return ((Integer) zzgtq.zzh(obj, j10)).intValue();
    }

    private final int zzr(Object obj, byte[] bArr, int i10, int i11, int i12, long j10, zzgoq zzgoqVar) {
        Unsafe unsafe = zzb;
        Object objZzE = zzE(i12);
        Object object = unsafe.getObject(obj, j10);
        if (zzgrr.zzb(object)) {
            zzgrq zzgrqVarZzb = zzgrq.zza().zzb();
            zzgrr.zzc(zzgrqVarZzb, object);
            unsafe.putObject(obj, j10, zzgrqVarZzb);
        }
        throw null;
    }

    private final int zzs(Object obj, byte[] bArr, int i10, int i11, int i12, int i13, int i14, int i15, int i16, long j10, int i17, zzgoq zzgoqVar) throws zzgqy {
        Unsafe unsafe = zzb;
        long j11 = this.zzc[i17 + 2] & 1048575;
        switch (i16) {
            case 51:
                if (i14 != 1) {
                    return i10;
                }
                unsafe.putObject(obj, j10, Double.valueOf(Double.longBitsToDouble(zzgor.zzp(bArr, i10))));
                int i18 = i10 + 8;
                unsafe.putInt(obj, j11, i13);
                return i18;
            case 52:
                if (i14 != 5) {
                    return i10;
                }
                unsafe.putObject(obj, j10, Float.valueOf(Float.intBitsToFloat(zzgor.zzb(bArr, i10))));
                int i19 = i10 + 4;
                unsafe.putInt(obj, j11, i13);
                return i19;
            case 53:
            case 54:
                if (i14 != 0) {
                    return i10;
                }
                int iZzm = zzgor.zzm(bArr, i10, zzgoqVar);
                unsafe.putObject(obj, j10, Long.valueOf(zzgoqVar.zzb));
                unsafe.putInt(obj, j11, i13);
                return iZzm;
            case 55:
            case 62:
                if (i14 != 0) {
                    return i10;
                }
                int iZzj = zzgor.zzj(bArr, i10, zzgoqVar);
                unsafe.putObject(obj, j10, Integer.valueOf(zzgoqVar.zza));
                unsafe.putInt(obj, j11, i13);
                return iZzj;
            case 56:
            case 65:
                if (i14 != 1) {
                    return i10;
                }
                unsafe.putObject(obj, j10, Long.valueOf(zzgor.zzp(bArr, i10)));
                int i20 = i10 + 8;
                unsafe.putInt(obj, j11, i13);
                return i20;
            case 57:
            case 64:
                if (i14 != 5) {
                    return i10;
                }
                unsafe.putObject(obj, j10, Integer.valueOf(zzgor.zzb(bArr, i10)));
                int i21 = i10 + 4;
                unsafe.putInt(obj, j11, i13);
                return i21;
            case 58:
                if (i14 != 0) {
                    return i10;
                }
                int iZzm2 = zzgor.zzm(bArr, i10, zzgoqVar);
                unsafe.putObject(obj, j10, Boolean.valueOf(zzgoqVar.zzb != 0));
                unsafe.putInt(obj, j11, i13);
                return iZzm2;
            case 59:
                if (i14 != 2) {
                    return i10;
                }
                int iZzj2 = zzgor.zzj(bArr, i10, zzgoqVar);
                int i22 = zzgoqVar.zza;
                if (i22 == 0) {
                    unsafe.putObject(obj, j10, "");
                } else {
                    if ((i15 & 536870912) != 0 && !zzgtv.zzj(bArr, iZzj2, iZzj2 + i22)) {
                        throw zzgqy.zzd();
                    }
                    unsafe.putObject(obj, j10, new String(bArr, iZzj2, i22, zzgqw.zzb));
                    iZzj2 += i22;
                }
                unsafe.putInt(obj, j11, i13);
                return iZzj2;
            case 60:
                if (i14 != 2) {
                    return i10;
                }
                Object objZzG = zzG(obj, i13, i17);
                int iZzo = zzgor.zzo(objZzG, zzC(i17), bArr, i10, i11, zzgoqVar);
                zzP(obj, i13, i17, objZzG);
                return iZzo;
            case 61:
                if (i14 != 2) {
                    return i10;
                }
                int iZza = zzgor.zza(bArr, i10, zzgoqVar);
                unsafe.putObject(obj, j10, zzgoqVar.zzc);
                unsafe.putInt(obj, j11, i13);
                return iZza;
            case 63:
                if (i14 != 0) {
                    return i10;
                }
                int iZzj3 = zzgor.zzj(bArr, i10, zzgoqVar);
                int i23 = zzgoqVar.zza;
                zzgqq zzgqqVarZzB = zzB(i17);
                if (zzgqqVarZzB == null || zzgqqVarZzB.zza(i23)) {
                    unsafe.putObject(obj, j10, Integer.valueOf(i23));
                    unsafe.putInt(obj, j11, i13);
                } else {
                    zzd(obj).zzj(i12, Long.valueOf(i23));
                }
                return iZzj3;
            case 66:
                if (i14 != 0) {
                    return i10;
                }
                int iZzj4 = zzgor.zzj(bArr, i10, zzgoqVar);
                unsafe.putObject(obj, j10, Integer.valueOf(zzgpm.zzF(zzgoqVar.zza)));
                unsafe.putInt(obj, j11, i13);
                return iZzj4;
            case 67:
                if (i14 != 0) {
                    return i10;
                }
                int iZzm3 = zzgor.zzm(bArr, i10, zzgoqVar);
                unsafe.putObject(obj, j10, Long.valueOf(zzgpm.zzG(zzgoqVar.zzb)));
                unsafe.putInt(obj, j11, i13);
                return iZzm3;
            case 68:
                if (i14 != 3) {
                    return i10;
                }
                Object objZzG2 = zzG(obj, i13, i17);
                int iZzn = zzgor.zzn(objZzG2, zzC(i17), bArr, i10, i11, (i12 & (-8)) | 4, zzgoqVar);
                zzP(obj, i13, i17, objZzG2);
                return iZzn;
            default:
                return i10;
        }
    }

    /* JADX WARN: Code duplicated, block: B:145:0x024e A[LOOP:9: B:146:0x024f->B:145:0x024e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:148:0x0254  */
    /* JADX WARN: Code duplicated, block: B:151:0x025d  */
    /* JADX WARN: Code duplicated, block: B:286:0x0268 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:287:0x024c A[SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:115:0x01ef -> B:105:0x01c6). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:152:0x0265 -> B:144:0x024c). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:67:0x0142 -> B:57:0x011d). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:95:0x01ab -> B:87:0x018a). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private final int zzt(java.lang.Object r16, byte[] r17, int r18, int r19, int r20, int r21, int r22, int r23, long r24, int r26, long r27, com.google.android.gms.internal.ads.zzgoq r29) throws com.google.android.gms.internal.ads.zzgqy {
        /*
            Method dump skipped, instruction units count: 1060
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzgrz.zzt(java.lang.Object, byte[], int, int, int, int, int, int, long, int, long, com.google.android.gms.internal.ads.zzgoq):int");
    }

    private final int zzu(int i10) {
        if (i10 < this.zze || i10 > this.zzf) {
            return -1;
        }
        return zzx(i10, 0);
    }

    private final int zzv(int i10, int i11) {
        if (i10 < this.zze || i10 > this.zzf) {
            return -1;
        }
        return zzx(i10, i11);
    }

    private final int zzw(int i10) {
        return this.zzc[i10 + 2];
    }

    private final int zzx(int i10, int i11) {
        int length = (this.zzc.length / 3) - 1;
        while (i11 <= length) {
            int i12 = (length + i11) >>> 1;
            int i13 = i12 * 3;
            int i14 = this.zzc[i13];
            if (i10 == i14) {
                return i13;
            }
            if (i10 < i14) {
                length = i12 - 1;
            } else {
                i11 = i12 + 1;
            }
        }
        return -1;
    }

    private static int zzy(int i10) {
        return (i10 >>> 20) & FunctionEval.FunctionID.EXTERNAL_FUNC;
    }

    private final int zzz(int i10) {
        return this.zzc[i10 + 1];
    }

    /* JADX WARN: Code duplicated, block: B:114:0x01be A[PHI: r4
  0x01be: PHI (r4v105 int) = 
  (r4v68 int)
  (r4v71 int)
  (r4v74 int)
  (r4v77 int)
  (r4v80 int)
  (r4v83 int)
  (r4v86 int)
  (r4v89 int)
  (r4v92 int)
  (r4v95 int)
  (r4v98 int)
  (r4v101 int)
  (r4v104 int)
  (r4v108 int)
 binds: [B:113:0x01bc, B:110:0x01af, B:107:0x01a2, B:104:0x0195, B:101:0x0188, B:98:0x017b, B:95:0x016e, B:92:0x0161, B:89:0x0153, B:86:0x0145, B:83:0x0137, B:80:0x0129, B:77:0x011b, B:74:0x010d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:130:0x0272  */
    /* JADX WARN: Code duplicated, block: B:154:0x02e9  */
    /* JADX WARN: Code duplicated, block: B:157:0x02f4  */
    /* JADX WARN: Code duplicated, block: B:167:0x0335  */
    /* JADX WARN: Code duplicated, block: B:176:0x0352  */
    /* JADX WARN: Code duplicated, block: B:184:0x036e  */
    /* JADX WARN: Code duplicated, block: B:189:0x0386  */
    /* JADX WARN: Code duplicated, block: B:192:0x0396  */
    /* JADX WARN: Code duplicated, block: B:58:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:64:0x00d0  */
    /* JADX WARN: Code restructure failed: missing block: B:162:0x030f, code lost:
    
        if ((r4 instanceof com.google.android.gms.internal.ads.zzgpe) != false) goto L163;
     */
    /* JADX WARN: Code restructure failed: missing block: B:164:0x0326, code lost:
    
        r5 = r6 << 3;
        r4 = com.google.android.gms.internal.ads.zzgpt.zzC((java.lang.String) r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x009b, code lost:
    
        if ((r4 instanceof com.google.android.gms.internal.ads.zzgpe) != false) goto L163;
     */
    @Override // com.google.android.gms.internal.ads.zzgsp
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int zza(java.lang.Object r12) {
        /*
            Method dump skipped, instruction units count: 1092
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzgrz.zza(java.lang.Object):int");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:33:0x0060  */
    /* JADX WARN: Code duplicated, block: B:48:0x0092  */
    /* JADX WARN: Code duplicated, block: B:54:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:64:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:68:0x00e1 A[PHI: r3
  0x00e1: PHI (r3v12 java.lang.Object) = (r3v10 java.lang.Object), (r3v13 java.lang.Object) binds: [B:67:0x00df, B:62:0x00cd] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:70:0x00e9  */
    @Override // com.google.android.gms.internal.ads.zzgsp
    public final int zzb(Object obj) {
        int i10;
        double dZzb;
        float fZzc;
        long jZzf;
        int i11;
        int iZzd;
        boolean zZzz;
        int iHashCode;
        Object objZzh;
        Object objZzh2;
        int length = this.zzc.length;
        int i12 = 0;
        for (int i13 = 0; i13 < length; i13 += 3) {
            int iZzz = zzz(i13);
            int i14 = this.zzc[i13];
            long j10 = 1048575 & iZzz;
            int iHashCode2 = 37;
            switch (zzy(iZzz)) {
                case 0:
                    i10 = i12 * 53;
                    dZzb = zzgtq.zzb(obj, j10);
                    jZzf = Double.doubleToLongBits(dZzb);
                    iHashCode = zzgqw.zzc(jZzf);
                    i12 = iHashCode + i10;
                    break;
                case 1:
                    i10 = i12 * 53;
                    fZzc = zzgtq.zzc(obj, j10);
                    iHashCode = Float.floatToIntBits(fZzc);
                    i12 = iHashCode + i10;
                    break;
                case 2:
                case 3:
                case 5:
                case 14:
                case 16:
                    i10 = i12 * 53;
                    jZzf = zzgtq.zzf(obj, j10);
                    iHashCode = zzgqw.zzc(jZzf);
                    i12 = iHashCode + i10;
                    break;
                case 4:
                case 6:
                case 11:
                case 12:
                case 13:
                case 15:
                    i11 = i12 * 53;
                    iZzd = zzgtq.zzd(obj, j10);
                    i12 = i11 + iZzd;
                    break;
                case 7:
                    i10 = i12 * 53;
                    zZzz = zzgtq.zzz(obj, j10);
                    iHashCode = zzgqw.zza(zZzz);
                    i12 = iHashCode + i10;
                    break;
                case 8:
                    i10 = i12 * 53;
                    iHashCode = ((String) zzgtq.zzh(obj, j10)).hashCode();
                    i12 = iHashCode + i10;
                    break;
                case 9:
                    objZzh = zzgtq.zzh(obj, j10);
                    if (objZzh != null) {
                        iHashCode2 = objZzh.hashCode();
                    }
                    i12 = (i12 * 53) + iHashCode2;
                    break;
                case 10:
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                case 50:
                    i10 = i12 * 53;
                    objZzh2 = zzgtq.zzh(obj, j10);
                    iHashCode = objZzh2.hashCode();
                    i12 = iHashCode + i10;
                    break;
                case 17:
                    objZzh = zzgtq.zzh(obj, j10);
                    if (objZzh != null) {
                        iHashCode2 = objZzh.hashCode();
                    }
                    i12 = (i12 * 53) + iHashCode2;
                    break;
                case 51:
                    if (zzW(obj, i14, i13)) {
                        i10 = i12 * 53;
                        dZzb = zzn(obj, j10);
                        jZzf = Double.doubleToLongBits(dZzb);
                        iHashCode = zzgqw.zzc(jZzf);
                        i12 = iHashCode + i10;
                    }
                    break;
                case 52:
                    if (zzW(obj, i14, i13)) {
                        i10 = i12 * 53;
                        fZzc = zzo(obj, j10);
                        iHashCode = Float.floatToIntBits(fZzc);
                        i12 = iHashCode + i10;
                    }
                    break;
                case 53:
                    if (zzW(obj, i14, i13)) {
                        i10 = i12 * 53;
                        jZzf = zzA(obj, j10);
                        iHashCode = zzgqw.zzc(jZzf);
                        i12 = iHashCode + i10;
                    }
                    break;
                case 54:
                    if (zzW(obj, i14, i13)) {
                        i10 = i12 * 53;
                        jZzf = zzA(obj, j10);
                        iHashCode = zzgqw.zzc(jZzf);
                        i12 = iHashCode + i10;
                    }
                    break;
                case 55:
                    if (zzW(obj, i14, i13)) {
                        i11 = i12 * 53;
                        iZzd = zzq(obj, j10);
                        i12 = i11 + iZzd;
                    }
                    break;
                case 56:
                    if (zzW(obj, i14, i13)) {
                        i10 = i12 * 53;
                        jZzf = zzA(obj, j10);
                        iHashCode = zzgqw.zzc(jZzf);
                        i12 = iHashCode + i10;
                    }
                    break;
                case 57:
                    if (zzW(obj, i14, i13)) {
                        i11 = i12 * 53;
                        iZzd = zzq(obj, j10);
                        i12 = i11 + iZzd;
                    }
                    break;
                case 58:
                    if (zzW(obj, i14, i13)) {
                        i10 = i12 * 53;
                        zZzz = zzX(obj, j10);
                        iHashCode = zzgqw.zza(zZzz);
                        i12 = iHashCode + i10;
                    }
                    break;
                case 59:
                    if (zzW(obj, i14, i13)) {
                        i10 = i12 * 53;
                        iHashCode = ((String) zzgtq.zzh(obj, j10)).hashCode();
                        i12 = iHashCode + i10;
                    }
                    break;
                case 60:
                    if (zzW(obj, i14, i13)) {
                        objZzh2 = zzgtq.zzh(obj, j10);
                        i10 = i12 * 53;
                        iHashCode = objZzh2.hashCode();
                        i12 = iHashCode + i10;
                    }
                    break;
                case 61:
                    if (zzW(obj, i14, i13)) {
                        i10 = i12 * 53;
                        objZzh2 = zzgtq.zzh(obj, j10);
                        iHashCode = objZzh2.hashCode();
                        i12 = iHashCode + i10;
                    }
                    break;
                case 62:
                    if (zzW(obj, i14, i13)) {
                        i11 = i12 * 53;
                        iZzd = zzq(obj, j10);
                        i12 = i11 + iZzd;
                    }
                    break;
                case 63:
                    if (zzW(obj, i14, i13)) {
                        i11 = i12 * 53;
                        iZzd = zzq(obj, j10);
                        i12 = i11 + iZzd;
                    }
                    break;
                case 64:
                    if (zzW(obj, i14, i13)) {
                        i11 = i12 * 53;
                        iZzd = zzq(obj, j10);
                        i12 = i11 + iZzd;
                    }
                    break;
                case 65:
                    if (zzW(obj, i14, i13)) {
                        i10 = i12 * 53;
                        jZzf = zzA(obj, j10);
                        iHashCode = zzgqw.zzc(jZzf);
                        i12 = iHashCode + i10;
                    }
                    break;
                case 66:
                    if (zzW(obj, i14, i13)) {
                        i11 = i12 * 53;
                        iZzd = zzq(obj, j10);
                        i12 = i11 + iZzd;
                    }
                    break;
                case 67:
                    if (zzW(obj, i14, i13)) {
                        i10 = i12 * 53;
                        jZzf = zzA(obj, j10);
                        iHashCode = zzgqw.zzc(jZzf);
                        i12 = iHashCode + i10;
                    }
                    break;
                case 68:
                    if (zzW(obj, i14, i13)) {
                        objZzh2 = zzgtq.zzh(obj, j10);
                        i10 = i12 * 53;
                        iHashCode = objZzh2.hashCode();
                        i12 = iHashCode + i10;
                    }
                    break;
            }
        }
        int iHashCode3 = this.zzo.zzd(obj).hashCode() + (i12 * 53);
        if (!this.zzh) {
            return iHashCode3;
        }
        this.zzp.zza(obj);
        throw null;
    }

    public final int zzc(Object obj, byte[] bArr, int i10, int i11, int i12, zzgoq zzgoqVar) throws zzgqy {
        Unsafe unsafe;
        int i13;
        Object obj2;
        zzgrz<T> zzgrzVar;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        zzgoq zzgoqVar2;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        int i29;
        int i30;
        int i31;
        int iZzF;
        int i32;
        int i33;
        int i34;
        zzgrz<T> zzgrzVar2 = this;
        Object obj3 = obj;
        byte[] bArr2 = bArr;
        i11 = i11;
        int i35 = i12;
        zzgoq zzgoqVar3 = zzgoqVar;
        zzI(obj);
        Unsafe unsafe2 = zzb;
        int i36 = -1;
        int iZzi = i10;
        int i37 = -1;
        int i38 = 0;
        int i39 = 0;
        int i40 = 0;
        int i41 = 1048575;
        while (true) {
            if (iZzi < i11) {
                int i42 = iZzi + 1;
                byte b10 = bArr2[iZzi];
                if (b10 < 0) {
                    int iZzk = zzgor.zzk(b10, bArr2, i42, zzgoqVar3);
                    i18 = zzgoqVar3.zza;
                    i42 = iZzk;
                } else {
                    i18 = b10;
                }
                int i43 = i18 >>> 3;
                int iZzv = i43 > i37 ? zzgrzVar2.zzv(i43, i38 / 3) : zzgrzVar2.zzu(i43);
                if (iZzv == i36) {
                    i19 = i43;
                    i20 = i42;
                    i15 = i18;
                    i21 = i40;
                    unsafe = unsafe2;
                    i22 = i35;
                    i23 = 0;
                } else {
                    int i44 = i18 & 7;
                    int[] iArr = zzgrzVar2.zzc;
                    int i45 = iArr[iZzv + 1];
                    int iZzy = zzy(i45);
                    int i46 = i42;
                    int i47 = i18;
                    long j10 = i45 & 1048575;
                    if (iZzy <= 17) {
                        int i48 = iArr[iZzv + 2];
                        int i49 = 1 << (i48 >>> 20);
                        int i50 = i48 & 1048575;
                        if (i50 != i41) {
                            if (i41 != 1048575) {
                                unsafe2.putInt(obj3, i41, i40);
                            }
                            i41 = i50;
                            i24 = unsafe2.getInt(obj3, i50);
                        } else {
                            i24 = i40;
                            i41 = i41;
                        }
                        switch (iZzy) {
                            case 0:
                                i25 = iZzv;
                                i26 = i43;
                                i27 = i46;
                                if (i44 == 1) {
                                    zzgtq.zzr(obj3, j10, Double.longBitsToDouble(zzgor.zzp(bArr2, i27)));
                                    iZzi = i27 + 8;
                                    i40 = i24 | i49;
                                    i38 = i25;
                                    i37 = i26;
                                    i39 = i47;
                                    i36 = -1;
                                    i35 = i12;
                                } else {
                                    i32 = i25;
                                    i22 = i12;
                                    i21 = i24;
                                    unsafe = unsafe2;
                                    i19 = i26;
                                    i23 = i32;
                                    i20 = i27;
                                    i15 = i47;
                                    i41 = i41;
                                }
                                break;
                            case 1:
                                i25 = iZzv;
                                i26 = i43;
                                i27 = i46;
                                if (i44 == 5) {
                                    zzgtq.zzs(obj3, j10, Float.intBitsToFloat(zzgor.zzb(bArr2, i27)));
                                    iZzi = i27 + 4;
                                    i40 = i24 | i49;
                                    i38 = i25;
                                    i37 = i26;
                                    i39 = i47;
                                    i36 = -1;
                                    i35 = i12;
                                } else {
                                    i32 = i25;
                                    i22 = i12;
                                    i21 = i24;
                                    unsafe = unsafe2;
                                    i19 = i26;
                                    i23 = i32;
                                    i20 = i27;
                                    i15 = i47;
                                    i41 = i41;
                                }
                                break;
                            case 2:
                            case 3:
                                i25 = iZzv;
                                i26 = i43;
                                i27 = i46;
                                if (i44 == 0) {
                                    int iZzm = zzgor.zzm(bArr2, i27, zzgoqVar3);
                                    unsafe2.putLong(obj, j10, zzgoqVar3.zzb);
                                    i40 = i24 | i49;
                                    i38 = i25;
                                    i37 = i26;
                                    iZzi = iZzm;
                                    i39 = i47;
                                    i36 = -1;
                                    i35 = i12;
                                } else {
                                    i32 = i25;
                                    i22 = i12;
                                    i21 = i24;
                                    unsafe = unsafe2;
                                    i19 = i26;
                                    i23 = i32;
                                    i20 = i27;
                                    i15 = i47;
                                    i41 = i41;
                                }
                                break;
                            case 4:
                            case 11:
                                i25 = iZzv;
                                i26 = i43;
                                i27 = i46;
                                if (i44 == 0) {
                                    iZzi = zzgor.zzj(bArr2, i27, zzgoqVar3);
                                    unsafe2.putInt(obj3, j10, zzgoqVar3.zza);
                                    i40 = i24 | i49;
                                    i38 = i25;
                                    i37 = i26;
                                    i39 = i47;
                                    i36 = -1;
                                    i35 = i12;
                                } else {
                                    i32 = i25;
                                    i22 = i12;
                                    i21 = i24;
                                    unsafe = unsafe2;
                                    i19 = i26;
                                    i23 = i32;
                                    i20 = i27;
                                    i15 = i47;
                                    i41 = i41;
                                }
                                break;
                            case 5:
                            case 14:
                                i25 = iZzv;
                                i26 = i43;
                                i28 = i46;
                                if (i44 == 1) {
                                    i27 = i28;
                                    unsafe2.putLong(obj, j10, zzgor.zzp(bArr2, i28));
                                    iZzi = i27 + 8;
                                    i40 = i24 | i49;
                                    i38 = i25;
                                    i37 = i26;
                                    i39 = i47;
                                    i36 = -1;
                                    i35 = i12;
                                } else {
                                    i27 = i28;
                                    i32 = i25;
                                    i22 = i12;
                                    i21 = i24;
                                    unsafe = unsafe2;
                                    i19 = i26;
                                    i23 = i32;
                                    i20 = i27;
                                    i15 = i47;
                                    i41 = i41;
                                }
                                break;
                            case 6:
                            case 13:
                                i25 = iZzv;
                                i26 = i43;
                                i28 = i46;
                                if (i44 == 5) {
                                    unsafe2.putInt(obj3, j10, zzgor.zzb(bArr2, i28));
                                    iZzi = i28 + 4;
                                    i40 = i24 | i49;
                                    i38 = i25;
                                    i37 = i26;
                                    i39 = i47;
                                    i36 = -1;
                                    i35 = i12;
                                } else {
                                    i27 = i28;
                                    i32 = i25;
                                    i22 = i12;
                                    i21 = i24;
                                    unsafe = unsafe2;
                                    i19 = i26;
                                    i23 = i32;
                                    i20 = i27;
                                    i15 = i47;
                                    i41 = i41;
                                }
                                break;
                            case 7:
                                i25 = iZzv;
                                i26 = i43;
                                i28 = i46;
                                if (i44 == 0) {
                                    iZzi = zzgor.zzm(bArr2, i28, zzgoqVar3);
                                    zzgtq.zzp(obj3, j10, zzgoqVar3.zzb != 0);
                                    i40 = i24 | i49;
                                    i38 = i25;
                                    i37 = i26;
                                    i39 = i47;
                                    i36 = -1;
                                    i35 = i12;
                                } else {
                                    i27 = i28;
                                    i32 = i25;
                                    i22 = i12;
                                    i21 = i24;
                                    unsafe = unsafe2;
                                    i19 = i26;
                                    i23 = i32;
                                    i20 = i27;
                                    i15 = i47;
                                    i41 = i41;
                                }
                                break;
                            case 8:
                                i25 = iZzv;
                                i26 = i43;
                                i28 = i46;
                                if (i44 == 2) {
                                    iZzi = (i45 & 536870912) == 0 ? zzgor.zzg(bArr2, i28, zzgoqVar3) : zzgor.zzh(bArr2, i28, zzgoqVar3);
                                    unsafe2.putObject(obj3, j10, zzgoqVar3.zzc);
                                    i40 = i24 | i49;
                                    i38 = i25;
                                    i37 = i26;
                                    i39 = i47;
                                    i36 = -1;
                                    i35 = i12;
                                } else {
                                    i27 = i28;
                                    i32 = i25;
                                    i22 = i12;
                                    i21 = i24;
                                    unsafe = unsafe2;
                                    i19 = i26;
                                    i23 = i32;
                                    i20 = i27;
                                    i15 = i47;
                                    i41 = i41;
                                }
                                break;
                            case 9:
                                i25 = iZzv;
                                i26 = i43;
                                i28 = i46;
                                if (i44 == 2) {
                                    Object objZzF = zzgrzVar2.zzF(obj3, i25);
                                    i47 = i47;
                                    iZzi = zzgor.zzo(objZzF, zzgrzVar2.zzC(i25), bArr, i28, i11, zzgoqVar);
                                    zzgrzVar2.zzO(obj3, i25, objZzF);
                                    i40 = i24 | i49;
                                    i38 = i25;
                                    i37 = i26;
                                    i39 = i47;
                                    i36 = -1;
                                    i35 = i12;
                                } else {
                                    i47 = i47;
                                    i27 = i28;
                                    i32 = i25;
                                    i22 = i12;
                                    i21 = i24;
                                    unsafe = unsafe2;
                                    i19 = i26;
                                    i23 = i32;
                                    i20 = i27;
                                    i15 = i47;
                                    i41 = i41;
                                }
                                break;
                            case 10:
                                i29 = iZzv;
                                i26 = i43;
                                i30 = i47;
                                i31 = i46;
                                if (i44 == 2) {
                                    iZzi = zzgor.zza(bArr2, i31, zzgoqVar3);
                                    unsafe2.putObject(obj3, j10, zzgoqVar3.zzc);
                                    i40 = i24 | i49;
                                    i38 = i29;
                                    i37 = i26;
                                    i39 = i30;
                                    i36 = -1;
                                    i35 = i12;
                                } else {
                                    i32 = i29;
                                    i47 = i30;
                                    i27 = i31;
                                    i22 = i12;
                                    i21 = i24;
                                    unsafe = unsafe2;
                                    i19 = i26;
                                    i23 = i32;
                                    i20 = i27;
                                    i15 = i47;
                                    i41 = i41;
                                }
                                break;
                            case 12:
                                i29 = iZzv;
                                i26 = i43;
                                i30 = i47;
                                i31 = i46;
                                if (i44 == 0) {
                                    iZzi = zzgor.zzj(bArr2, i31, zzgoqVar3);
                                    iZzF = zzgoqVar3.zza;
                                    zzgqq zzgqqVarZzB = zzgrzVar2.zzB(i29);
                                    if (zzgqqVarZzB == null || zzgqqVarZzB.zza(iZzF)) {
                                        unsafe2.putInt(obj3, j10, iZzF);
                                        i40 = i24 | i49;
                                        i38 = i29;
                                    } else {
                                        zzd(obj).zzj(i30, Long.valueOf(iZzF));
                                        i38 = i29;
                                        i40 = i24;
                                    }
                                    i37 = i26;
                                    i39 = i30;
                                    i36 = -1;
                                    i35 = i12;
                                } else {
                                    i32 = i29;
                                    i47 = i30;
                                    i27 = i31;
                                    i22 = i12;
                                    i21 = i24;
                                    unsafe = unsafe2;
                                    i19 = i26;
                                    i23 = i32;
                                    i20 = i27;
                                    i15 = i47;
                                    i41 = i41;
                                }
                                break;
                            case 15:
                                i29 = iZzv;
                                i26 = i43;
                                i30 = i47;
                                i31 = i46;
                                if (i44 == 0) {
                                    iZzi = zzgor.zzj(bArr2, i31, zzgoqVar3);
                                    iZzF = zzgpm.zzF(zzgoqVar3.zza);
                                    unsafe2.putInt(obj3, j10, iZzF);
                                    i40 = i24 | i49;
                                    i38 = i29;
                                    i37 = i26;
                                    i39 = i30;
                                    i36 = -1;
                                    i35 = i12;
                                } else {
                                    i32 = i29;
                                    i47 = i30;
                                    i27 = i31;
                                    i22 = i12;
                                    i21 = i24;
                                    unsafe = unsafe2;
                                    i19 = i26;
                                    i23 = i32;
                                    i20 = i27;
                                    i15 = i47;
                                    i41 = i41;
                                }
                                break;
                            case 16:
                                if (i44 == 0) {
                                    int iZzm2 = zzgor.zzm(bArr2, i46, zzgoqVar3);
                                    unsafe2.putLong(obj, j10, zzgpm.zzG(zzgoqVar3.zzb));
                                    i40 = i24 | i49;
                                    i38 = iZzv;
                                    i37 = i43;
                                    i39 = i47;
                                    iZzi = iZzm2;
                                    i36 = -1;
                                    i35 = i12;
                                } else {
                                    i26 = i43;
                                    i32 = iZzv;
                                    i27 = i46;
                                    i22 = i12;
                                    i21 = i24;
                                    unsafe = unsafe2;
                                    i19 = i26;
                                    i23 = i32;
                                    i20 = i27;
                                    i15 = i47;
                                    i41 = i41;
                                }
                                break;
                            default:
                                i25 = iZzv;
                                i26 = i43;
                                i27 = i46;
                                if (i44 == 3) {
                                    Object objZzF2 = zzgrzVar2.zzF(obj3, i25);
                                    iZzi = zzgor.zzn(objZzF2, zzgrzVar2.zzC(i25), bArr, i27, i11, (i26 << 3) | 4, zzgoqVar);
                                    zzgrzVar2.zzO(obj3, i25, objZzF2);
                                    i40 = i24 | i49;
                                    i37 = i26;
                                    i38 = i25;
                                    i39 = i47;
                                    i36 = -1;
                                    bArr2 = bArr;
                                    i35 = i12;
                                } else {
                                    i32 = i25;
                                    i22 = i12;
                                    i21 = i24;
                                    unsafe = unsafe2;
                                    i19 = i26;
                                    i23 = i32;
                                    i20 = i27;
                                    i15 = i47;
                                    i41 = i41;
                                }
                                break;
                        }
                    } else if (iZzy != 27) {
                        i21 = i40;
                        i33 = i41;
                        if (iZzy <= 49) {
                            i19 = i43;
                            unsafe = unsafe2;
                            i23 = iZzv;
                            iZzi = zzt(obj, bArr, i46, i11, i47, i43, i44, iZzv, i45, iZzy, j10, zzgoqVar);
                            if (iZzi != i46) {
                                zzgrzVar2 = this;
                                obj3 = obj;
                                bArr2 = bArr;
                                i37 = i19;
                                i11 = i11;
                                i35 = i12;
                                zzgoqVar3 = zzgoqVar;
                                i40 = i21;
                                i39 = i47;
                                i38 = i23;
                                i41 = i33;
                                unsafe2 = unsafe;
                                i36 = -1;
                            } else {
                                i20 = iZzi;
                                i15 = i47;
                                i41 = i33;
                                i22 = i12;
                            }
                        } else {
                            i19 = i43;
                            unsafe = unsafe2;
                            i23 = iZzv;
                            i34 = i46;
                            if (iZzy != 50) {
                                iZzi = zzs(obj, bArr, i34, i11, i47, i19, i44, i45, iZzy, j10, i23, zzgoqVar);
                                if (iZzi != i34) {
                                    zzgrzVar2 = this;
                                    obj3 = obj;
                                    bArr2 = bArr;
                                    i37 = i19;
                                    i11 = i11;
                                    i35 = i12;
                                    zzgoqVar3 = zzgoqVar;
                                    i40 = i21;
                                    i39 = i47;
                                    i38 = i23;
                                    i41 = i33;
                                    unsafe2 = unsafe;
                                    i36 = -1;
                                } else {
                                    i20 = iZzi;
                                    i15 = i47;
                                    i41 = i33;
                                    i22 = i12;
                                }
                            } else if (i44 == 2) {
                                iZzi = zzr(obj, bArr, i34, i11, i23, j10, zzgoqVar);
                                if (iZzi != i34) {
                                    zzgrzVar2 = this;
                                    obj3 = obj;
                                    bArr2 = bArr;
                                    i37 = i19;
                                    i11 = i11;
                                    i35 = i12;
                                    zzgoqVar3 = zzgoqVar;
                                    i40 = i21;
                                    i39 = i47;
                                    i38 = i23;
                                    i41 = i33;
                                    unsafe2 = unsafe;
                                    i36 = -1;
                                } else {
                                    i20 = iZzi;
                                    i15 = i47;
                                    i41 = i33;
                                    i22 = i12;
                                }
                            } else {
                                i22 = i12;
                                i20 = i34;
                                i15 = i47;
                                i41 = i33;
                            }
                        }
                    } else if (i44 == 2) {
                        zzgqv zzgqvVarZzd = (zzgqv) unsafe2.getObject(obj3, j10);
                        if (!zzgqvVarZzd.zzc()) {
                            int size = zzgqvVarZzd.size();
                            zzgqvVarZzd = zzgqvVarZzd.zzd(size == 0 ? 10 : size + size);
                            unsafe2.putObject(obj3, j10, zzgqvVarZzd);
                        }
                        iZzi = zzgor.zze(zzgrzVar2.zzC(iZzv), i47, bArr, i46, i11, zzgqvVarZzd, zzgoqVar);
                        i11 = i11;
                        i35 = i12;
                        i37 = i43;
                        i38 = iZzv;
                        i40 = i40;
                        i39 = i47;
                        i41 = i41;
                        i36 = -1;
                        bArr2 = bArr;
                    } else {
                        i21 = i40;
                        i33 = i41;
                        i19 = i43;
                        unsafe = unsafe2;
                        i23 = iZzv;
                        i34 = i46;
                        i22 = i12;
                        i20 = i34;
                        i15 = i47;
                        i41 = i33;
                    }
                }
                if (i15 != i22 || i22 == 0) {
                    int i51 = i22;
                    if (this.zzh) {
                        zzgoqVar2 = zzgoqVar;
                        zzgpy zzgpyVar = zzgoqVar2.zzd;
                        if (zzgpyVar != zzgpy.zza) {
                            i19 = i19;
                            if (zzgpyVar.zzc(this.zzg, i19) != null) {
                                throw null;
                            }
                            iZzi = zzgor.zzi(i15, bArr, i20, i11, zzd(obj), zzgoqVar);
                            obj = obj;
                        }
                        i11 = i11;
                        i39 = i15;
                        zzgrzVar2 = this;
                        i37 = i19;
                        obj3 = obj;
                        i40 = i21;
                        i38 = i23;
                        i36 = -1;
                        bArr2 = bArr;
                        i35 = i51;
                        zzgoqVar3 = zzgoqVar2;
                        unsafe2 = unsafe;
                    } else {
                        zzgoqVar2 = zzgoqVar;
                    }
                    iZzi = zzgor.zzi(i15, bArr, i20, i11, zzd(obj), zzgoqVar);
                    i11 = i11;
                    i39 = i15;
                    zzgrzVar2 = this;
                    i37 = i19;
                    obj3 = obj;
                    i40 = i21;
                    i38 = i23;
                    i36 = -1;
                    bArr2 = bArr;
                    i35 = i51;
                    zzgoqVar3 = zzgoqVar2;
                    unsafe2 = unsafe;
                } else {
                    zzgrzVar = this;
                    obj2 = obj;
                    i13 = i22;
                    i16 = i41;
                    i40 = i21;
                    i17 = 1048575;
                    i14 = i20;
                }
            } else {
                int i52 = i41;
                unsafe = unsafe2;
                i13 = i35;
                obj2 = obj3;
                zzgrzVar = zzgrzVar2;
                i14 = iZzi;
                i15 = i39;
                i16 = i52;
                i17 = 1048575;
            }
        }
        if (i16 != i17) {
            unsafe.putInt(obj2, i16, i40);
        }
        for (int i53 = zzgrzVar.zzl; i53 < zzgrzVar.zzm; i53++) {
            zzD(obj, zzgrzVar.zzk[i53], null, zzgrzVar.zzo, obj);
        }
        if (i13 == 0) {
            if (i14 != i11) {
                throw zzgqy.zzg();
            }
        } else if (i14 > i11 || i15 != i13) {
            throw zzgqy.zzg();
        }
        return i14;
    }

    @Override // com.google.android.gms.internal.ads.zzgsp
    public final Object zze() {
        return ((zzgqm) this.zzg).zzaD();
    }

    /* JADX WARN: Code duplicated, block: B:18:0x004c  */
    /* JADX WARN: Code duplicated, block: B:20:0x0052  */
    /* JADX WARN: Code duplicated, block: B:31:0x005f A[SYNTHETIC] */
    @Override // com.google.android.gms.internal.ads.zzgsp
    public final void zzf(Object obj) {
        if (zzV(obj)) {
            if (obj instanceof zzgqm) {
                zzgqm zzgqmVar = (zzgqm) obj;
                zzgqmVar.zzaU(com.google.android.gms.common.api.a.d.API_PRIORITY_OTHER);
                zzgqmVar.zza = 0;
                zzgqmVar.zzaS();
            }
            int length = this.zzc.length;
            for (int i10 = 0; i10 < length; i10 += 3) {
                int iZzz = zzz(i10);
                int i11 = 1048575 & iZzz;
                int iZzy = zzy(iZzz);
                long j10 = i11;
                if (iZzy != 9) {
                    switch (iZzy) {
                        case 17:
                            if (zzS(obj, i10)) {
                                zzC(i10).zzf(zzb.getObject(obj, j10));
                            }
                            break;
                        case 18:
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                        case 23:
                        case 24:
                        case 25:
                        case 26:
                        case 27:
                        case 28:
                        case 29:
                        case 30:
                        case 31:
                        case 32:
                        case 33:
                        case 34:
                        case 35:
                        case 36:
                        case 37:
                        case 38:
                        case 39:
                        case 40:
                        case 41:
                        case 42:
                        case 43:
                        case 44:
                        case 45:
                        case 46:
                        case 47:
                        case 48:
                        case 49:
                            this.zzn.zzb(obj, j10);
                            break;
                        case 50:
                            Unsafe unsafe = zzb;
                            Object object = unsafe.getObject(obj, j10);
                            if (object != null) {
                                ((zzgrq) object).zzc();
                                unsafe.putObject(obj, j10, object);
                            }
                            break;
                    }
                } else if (zzS(obj, i10)) {
                    zzC(i10).zzf(zzb.getObject(obj, j10));
                }
            }
            this.zzo.zzm(obj);
            if (this.zzh) {
                this.zzp.zze(obj);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0034  */
    /* JADX WARN: Code duplicated, block: B:41:0x008c  */
    /* JADX WARN: Code duplicated, block: B:53:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:59:0x00cb  */
    @Override // com.google.android.gms.internal.ads.zzgsp
    public final void zzg(Object obj, Object obj2) {
        zzI(obj);
        obj2.getClass();
        for (int i10 = 0; i10 < this.zzc.length; i10 += 3) {
            int iZzz = zzz(i10);
            int i11 = this.zzc[i10];
            long j10 = 1048575 & iZzz;
            switch (zzy(iZzz)) {
                case 0:
                    if (zzS(obj2, i10)) {
                        zzgtq.zzr(obj, j10, zzgtq.zzb(obj2, j10));
                        zzM(obj, i10);
                    }
                    break;
                case 1:
                    if (zzS(obj2, i10)) {
                        zzgtq.zzs(obj, j10, zzgtq.zzc(obj2, j10));
                        zzM(obj, i10);
                    }
                    break;
                case 2:
                    if (zzS(obj2, i10)) {
                        zzgtq.zzu(obj, j10, zzgtq.zzf(obj2, j10));
                        zzM(obj, i10);
                    }
                    break;
                case 3:
                    if (zzS(obj2, i10)) {
                        zzgtq.zzu(obj, j10, zzgtq.zzf(obj2, j10));
                        zzM(obj, i10);
                    }
                    break;
                case 4:
                    if (zzS(obj2, i10)) {
                        zzgtq.zzt(obj, j10, zzgtq.zzd(obj2, j10));
                        zzM(obj, i10);
                    }
                    break;
                case 5:
                    if (zzS(obj2, i10)) {
                        zzgtq.zzu(obj, j10, zzgtq.zzf(obj2, j10));
                        zzM(obj, i10);
                    }
                    break;
                case 6:
                    if (zzS(obj2, i10)) {
                        zzgtq.zzt(obj, j10, zzgtq.zzd(obj2, j10));
                        zzM(obj, i10);
                    }
                    break;
                case 7:
                    if (zzS(obj2, i10)) {
                        zzgtq.zzp(obj, j10, zzgtq.zzz(obj2, j10));
                        zzM(obj, i10);
                    }
                    break;
                case 8:
                    if (zzS(obj2, i10)) {
                        zzgtq.zzv(obj, j10, zzgtq.zzh(obj2, j10));
                        zzM(obj, i10);
                    }
                    break;
                case 9:
                case 17:
                    zzJ(obj, obj2, i10);
                    break;
                case 10:
                    if (zzS(obj2, i10)) {
                        zzgtq.zzv(obj, j10, zzgtq.zzh(obj2, j10));
                        zzM(obj, i10);
                    }
                    break;
                case 11:
                    if (zzS(obj2, i10)) {
                        zzgtq.zzt(obj, j10, zzgtq.zzd(obj2, j10));
                        zzM(obj, i10);
                    }
                    break;
                case 12:
                    if (zzS(obj2, i10)) {
                        zzgtq.zzt(obj, j10, zzgtq.zzd(obj2, j10));
                        zzM(obj, i10);
                    }
                    break;
                case 13:
                    if (zzS(obj2, i10)) {
                        zzgtq.zzt(obj, j10, zzgtq.zzd(obj2, j10));
                        zzM(obj, i10);
                    }
                    break;
                case 14:
                    if (zzS(obj2, i10)) {
                        zzgtq.zzu(obj, j10, zzgtq.zzf(obj2, j10));
                        zzM(obj, i10);
                    }
                    break;
                case 15:
                    if (zzS(obj2, i10)) {
                        zzgtq.zzt(obj, j10, zzgtq.zzd(obj2, j10));
                        zzM(obj, i10);
                    }
                    break;
                case 16:
                    if (zzS(obj2, i10)) {
                        zzgtq.zzu(obj, j10, zzgtq.zzf(obj2, j10));
                        zzM(obj, i10);
                    }
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    this.zzn.zzc(obj, obj2, j10);
                    break;
                case 50:
                    zzgsr.zzI(this.zzr, obj, obj2, j10);
                    break;
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case 56:
                case 57:
                case 58:
                case 59:
                    if (zzW(obj2, i11, i10)) {
                        zzgtq.zzv(obj, j10, zzgtq.zzh(obj2, j10));
                        zzN(obj, i11, i10);
                    }
                    break;
                case 60:
                case 68:
                    zzK(obj, obj2, i10);
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (zzW(obj2, i11, i10)) {
                        zzgtq.zzv(obj, j10, zzgtq.zzh(obj2, j10));
                        zzN(obj, i11, i10);
                    }
                    break;
            }
        }
        zzgsr.zzF(this.zzo, obj, obj2);
        if (this.zzh) {
            zzgsr.zzE(this.zzp, obj, obj2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:187:0x05af A[Catch: all -> 0x05a4, TryCatch #3 {all -> 0x05a4, blocks: (B:171:0x057d, B:185:0x05aa, B:187:0x05af, B:188:0x05b4), top: B:211:0x057d }] */
    /* JADX WARN: Code duplicated, block: B:193:0x05c0 A[LOOP:2: B:191:0x05bc->B:193:0x05c0, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:195:0x05d4  */
    /* JADX WARN: Code duplicated, block: B:205:0x05e7 A[LOOP:3: B:203:0x05e3->B:205:0x05e7, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:207:0x05fb  */
    /* JADX WARN: Code duplicated, block: B:233:0x05ba A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:245:? A[RETURN, SYNTHETIC] */
    @Override // com.google.android.gms.internal.ads.zzgsp
    public final void zzh(Object obj, zzgsh zzgshVar, zzgpy zzgpyVar) throws Throwable {
        Object obj2;
        zzgtg zzgtgVar;
        int i10;
        zzgtg zzgtgVar2;
        Object obj3;
        int i11;
        zzgrw zzgrwVar;
        List listZza;
        List listZza2;
        List listZza3;
        List listZza4;
        List listZza5;
        List listZza6;
        List listZza7;
        List listZza8;
        List listZza9;
        zzgrw zzgrwVar2;
        Object obj4 = obj;
        zzgpy zzgpyVar2 = zzgpyVar;
        zzgpyVar.getClass();
        zzI(obj);
        zzgtg zzgtgVar3 = this.zzo;
        zzgpz zzgpzVar = this.zzp;
        Object objZzD = null;
        zzgqd zzgqdVar = null;
        while (true) {
            try {
                int iZzc = zzgshVar.zzc();
                int iZzu = zzu(iZzc);
                if (iZzu >= 0) {
                    zzgtgVar = zzgtgVar3;
                    obj4 = obj4;
                    try {
                        int iZzz = zzz(iZzu);
                        try {
                            switch (zzy(iZzz)) {
                                case 0:
                                    objZzD = objZzD;
                                    zzgpzVar = zzgpzVar;
                                    zzgpyVar2 = zzgpyVar2;
                                    zzgtq.zzr(obj4, iZzz & 1048575, zzgshVar.zza());
                                    zzM(obj4, iZzu);
                                    zzgpzVar = zzgpzVar;
                                    objZzD = objZzD;
                                    zzgpyVar2 = zzgpyVar2;
                                    zzgtgVar3 = zzgtgVar;
                                    break;
                                case 1:
                                    objZzD = objZzD;
                                    zzgpzVar = zzgpzVar;
                                    zzgpyVar2 = zzgpyVar2;
                                    zzgtq.zzs(obj4, iZzz & 1048575, zzgshVar.zzb());
                                    zzM(obj4, iZzu);
                                    zzgpzVar = zzgpzVar;
                                    objZzD = objZzD;
                                    zzgpyVar2 = zzgpyVar2;
                                    zzgtgVar3 = zzgtgVar;
                                    break;
                                case 2:
                                    objZzD = objZzD;
                                    zzgpzVar = zzgpzVar;
                                    zzgpyVar2 = zzgpyVar2;
                                    zzgtq.zzu(obj4, iZzz & 1048575, zzgshVar.zzl());
                                    zzM(obj4, iZzu);
                                    zzgpzVar = zzgpzVar;
                                    objZzD = objZzD;
                                    zzgpyVar2 = zzgpyVar2;
                                    zzgtgVar3 = zzgtgVar;
                                    break;
                                case 3:
                                    objZzD = objZzD;
                                    zzgpzVar = zzgpzVar;
                                    zzgpyVar2 = zzgpyVar2;
                                    zzgtq.zzu(obj4, iZzz & 1048575, zzgshVar.zzo());
                                    zzM(obj4, iZzu);
                                    zzgpzVar = zzgpzVar;
                                    objZzD = objZzD;
                                    zzgpyVar2 = zzgpyVar2;
                                    zzgtgVar3 = zzgtgVar;
                                    break;
                                case 4:
                                    objZzD = objZzD;
                                    zzgpzVar = zzgpzVar;
                                    zzgpyVar2 = zzgpyVar2;
                                    zzgtq.zzt(obj4, iZzz & 1048575, zzgshVar.zzg());
                                    zzM(obj4, iZzu);
                                    zzgpzVar = zzgpzVar;
                                    objZzD = objZzD;
                                    zzgpyVar2 = zzgpyVar2;
                                    zzgtgVar3 = zzgtgVar;
                                    break;
                                case 5:
                                    objZzD = objZzD;
                                    zzgpzVar = zzgpzVar;
                                    zzgpyVar2 = zzgpyVar2;
                                    zzgtq.zzu(obj4, iZzz & 1048575, zzgshVar.zzk());
                                    zzM(obj4, iZzu);
                                    zzgpzVar = zzgpzVar;
                                    objZzD = objZzD;
                                    zzgpyVar2 = zzgpyVar2;
                                    zzgtgVar3 = zzgtgVar;
                                    break;
                                case 6:
                                    objZzD = objZzD;
                                    zzgpzVar = zzgpzVar;
                                    zzgpyVar2 = zzgpyVar2;
                                    zzgtq.zzt(obj4, iZzz & 1048575, zzgshVar.zzf());
                                    zzM(obj4, iZzu);
                                    zzgpzVar = zzgpzVar;
                                    objZzD = objZzD;
                                    zzgpyVar2 = zzgpyVar2;
                                    zzgtgVar3 = zzgtgVar;
                                    break;
                                case 7:
                                    objZzD = objZzD;
                                    zzgpzVar = zzgpzVar;
                                    zzgpyVar2 = zzgpyVar2;
                                    zzgtq.zzp(obj4, iZzz & 1048575, zzgshVar.zzN());
                                    zzM(obj4, iZzu);
                                    zzgpzVar = zzgpzVar;
                                    objZzD = objZzD;
                                    zzgpyVar2 = zzgpyVar2;
                                    zzgtgVar3 = zzgtgVar;
                                    break;
                                case 8:
                                    objZzD = objZzD;
                                    zzgpzVar = zzgpzVar;
                                    zzgpyVar2 = zzgpyVar2;
                                    zzL(obj4, iZzz, zzgshVar);
                                    zzM(obj4, iZzu);
                                    zzgpzVar = zzgpzVar;
                                    objZzD = objZzD;
                                    zzgpyVar2 = zzgpyVar2;
                                    zzgtgVar3 = zzgtgVar;
                                    break;
                                case 9:
                                    zzgpyVar2 = zzgpyVar2;
                                    zzgrwVar = (zzgrw) zzF(obj4, iZzu);
                                    zzgshVar.zzu(zzgrwVar, zzC(iZzu), zzgpyVar2);
                                    zzO(obj4, iZzu, zzgrwVar);
                                    zzgpzVar = zzgpzVar;
                                    objZzD = objZzD;
                                    zzgpyVar2 = zzgpyVar2;
                                    zzgtgVar3 = zzgtgVar;
                                    break;
                                case 10:
                                    objZzD = objZzD;
                                    zzgpzVar = zzgpzVar;
                                    zzgpyVar2 = zzgpyVar2;
                                    zzgtq.zzv(obj4, iZzz & 1048575, zzgshVar.zzp());
                                    zzM(obj4, iZzu);
                                    zzgpzVar = zzgpzVar;
                                    objZzD = objZzD;
                                    zzgpyVar2 = zzgpyVar2;
                                    zzgtgVar3 = zzgtgVar;
                                    break;
                                case 11:
                                    objZzD = objZzD;
                                    zzgpzVar = zzgpzVar;
                                    zzgpyVar2 = zzgpyVar2;
                                    zzgtq.zzt(obj4, iZzz & 1048575, zzgshVar.zzj());
                                    zzM(obj4, iZzu);
                                    zzgpzVar = zzgpzVar;
                                    objZzD = objZzD;
                                    zzgpyVar2 = zzgpyVar2;
                                    zzgtgVar3 = zzgtgVar;
                                    break;
                                case 12:
                                    objZzD = objZzD;
                                    zzgpzVar = zzgpzVar;
                                    zzgpyVar2 = zzgpyVar2;
                                    int iZze = zzgshVar.zze();
                                    zzgqq zzgqqVarZzB = zzB(iZzu);
                                    if (zzgqqVarZzB != null && !zzgqqVarZzB.zza(iZze)) {
                                        objZzD = zzgsr.zzD(obj4, iZzc, iZze, objZzD, zzgtgVar);
                                        zzgpzVar = zzgpzVar;
                                        zzgpyVar2 = zzgpyVar2;
                                        zzgtgVar3 = zzgtgVar;
                                    }
                                    zzgtq.zzt(obj4, iZzz & 1048575, iZze);
                                    zzM(obj4, iZzu);
                                    zzgpzVar = zzgpzVar;
                                    objZzD = objZzD;
                                    zzgpyVar2 = zzgpyVar2;
                                    zzgtgVar3 = zzgtgVar;
                                    break;
                                case 13:
                                    objZzD = objZzD;
                                    zzgpzVar = zzgpzVar;
                                    zzgpyVar2 = zzgpyVar2;
                                    zzgtq.zzt(obj4, iZzz & 1048575, zzgshVar.zzh());
                                    zzM(obj4, iZzu);
                                    zzgpzVar = zzgpzVar;
                                    objZzD = objZzD;
                                    zzgpyVar2 = zzgpyVar2;
                                    zzgtgVar3 = zzgtgVar;
                                    break;
                                case 14:
                                    objZzD = objZzD;
                                    zzgpzVar = zzgpzVar;
                                    zzgpyVar2 = zzgpyVar2;
                                    zzgtq.zzu(obj4, iZzz & 1048575, zzgshVar.zzm());
                                    zzM(obj4, iZzu);
                                    zzgpzVar = zzgpzVar;
                                    objZzD = objZzD;
                                    zzgpyVar2 = zzgpyVar2;
                                    zzgtgVar3 = zzgtgVar;
                                    break;
                                case 15:
                                    objZzD = objZzD;
                                    zzgpzVar = zzgpzVar;
                                    zzgpyVar2 = zzgpyVar2;
                                    zzgtq.zzt(obj4, iZzz & 1048575, zzgshVar.zzi());
                                    zzM(obj4, iZzu);
                                    zzgpzVar = zzgpzVar;
                                    objZzD = objZzD;
                                    zzgpyVar2 = zzgpyVar2;
                                    zzgtgVar3 = zzgtgVar;
                                    break;
                                case 16:
                                    objZzD = objZzD;
                                    zzgpzVar = zzgpzVar;
                                    zzgpyVar2 = zzgpyVar2;
                                    zzgtq.zzu(obj4, iZzz & 1048575, zzgshVar.zzn());
                                    zzM(obj4, iZzu);
                                    zzgpzVar = zzgpzVar;
                                    objZzD = objZzD;
                                    zzgpyVar2 = zzgpyVar2;
                                    zzgtgVar3 = zzgtgVar;
                                    break;
                                case 17:
                                    zzgpyVar2 = zzgpyVar2;
                                    zzgrwVar = (zzgrw) zzF(obj4, iZzu);
                                    zzgshVar.zzt(zzgrwVar, zzC(iZzu), zzgpyVar2);
                                    zzO(obj4, iZzu, zzgrwVar);
                                    zzgpzVar = zzgpzVar;
                                    objZzD = objZzD;
                                    zzgpyVar2 = zzgpyVar2;
                                    zzgtgVar3 = zzgtgVar;
                                    break;
                                case 18:
                                    listZza = this.zzn.zza(obj4, iZzz & 1048575);
                                    zzgshVar.zzx(listZza);
                                    zzgpzVar = zzgpzVar;
                                    objZzD = objZzD;
                                    zzgpyVar2 = zzgpyVar2;
                                    zzgtgVar3 = zzgtgVar;
                                    break;
                                case 19:
                                    listZza2 = this.zzn.zza(obj4, iZzz & 1048575);
                                    zzgshVar.zzB(listZza2);
                                    zzgpzVar = zzgpzVar;
                                    objZzD = objZzD;
                                    zzgpyVar2 = zzgpyVar2;
                                    zzgtgVar3 = zzgtgVar;
                                    break;
                                case 20:
                                    listZza3 = this.zzn.zza(obj4, iZzz & 1048575);
                                    zzgshVar.zzE(listZza3);
                                    zzgpzVar = zzgpzVar;
                                    objZzD = objZzD;
                                    zzgpyVar2 = zzgpyVar2;
                                    zzgtgVar3 = zzgtgVar;
                                    break;
                                case 21:
                                    listZza4 = this.zzn.zza(obj4, iZzz & 1048575);
                                    zzgshVar.zzM(listZza4);
                                    zzgpzVar = zzgpzVar;
                                    objZzD = objZzD;
                                    zzgpyVar2 = zzgpyVar2;
                                    zzgtgVar3 = zzgtgVar;
                                    break;
                                case 22:
                                    listZza5 = this.zzn.zza(obj4, iZzz & 1048575);
                                    zzgshVar.zzD(listZza5);
                                    zzgpzVar = zzgpzVar;
                                    objZzD = objZzD;
                                    zzgpyVar2 = zzgpyVar2;
                                    zzgtgVar3 = zzgtgVar;
                                    break;
                                case 23:
                                    listZza6 = this.zzn.zza(obj4, iZzz & 1048575);
                                    zzgshVar.zzA(listZza6);
                                    zzgpzVar = zzgpzVar;
                                    objZzD = objZzD;
                                    zzgpyVar2 = zzgpyVar2;
                                    zzgtgVar3 = zzgtgVar;
                                    break;
                                case 24:
                                    listZza7 = this.zzn.zza(obj4, iZzz & 1048575);
                                    zzgshVar.zzz(listZza7);
                                    zzgpzVar = zzgpzVar;
                                    objZzD = objZzD;
                                    zzgpyVar2 = zzgpyVar2;
                                    zzgtgVar3 = zzgtgVar;
                                    break;
                                case 25:
                                    listZza8 = this.zzn.zza(obj4, iZzz & 1048575);
                                    zzgshVar.zzv(listZza8);
                                    zzgpzVar = zzgpzVar;
                                    objZzD = objZzD;
                                    zzgpyVar2 = zzgpyVar2;
                                    zzgtgVar3 = zzgtgVar;
                                    break;
                                case 26:
                                    objZzD = objZzD;
                                    zzgpzVar = zzgpzVar;
                                    zzgpyVar2 = zzgpyVar2;
                                    if (zzR(iZzz)) {
                                        ((zzgpn) zzgshVar).zzK(this.zzn.zza(obj4, iZzz & 1048575), true);
                                    } else {
                                        ((zzgpn) zzgshVar).zzK(this.zzn.zza(obj4, iZzz & 1048575), false);
                                    }
                                    zzgpzVar = zzgpzVar;
                                    objZzD = objZzD;
                                    zzgpyVar2 = zzgpyVar2;
                                    zzgtgVar3 = zzgtgVar;
                                    break;
                                case 27:
                                    objZzD = objZzD;
                                    zzgpzVar = zzgpzVar;
                                    zzgpyVar2 = zzgpyVar2;
                                    zzgshVar.zzF(this.zzn.zza(obj4, iZzz & 1048575), zzC(iZzu), zzgpyVar2);
                                    zzgpzVar = zzgpzVar;
                                    objZzD = objZzD;
                                    zzgpyVar2 = zzgpyVar2;
                                    zzgtgVar3 = zzgtgVar;
                                    break;
                                case 28:
                                    objZzD = objZzD;
                                    zzgpzVar = zzgpzVar;
                                    zzgpyVar2 = zzgpyVar2;
                                    zzgshVar.zzw(this.zzn.zza(obj4, iZzz & 1048575));
                                    zzgpzVar = zzgpzVar;
                                    objZzD = objZzD;
                                    zzgpyVar2 = zzgpyVar2;
                                    zzgtgVar3 = zzgtgVar;
                                    break;
                                case 29:
                                    listZza9 = this.zzn.zza(obj4, iZzz & 1048575);
                                    zzgshVar.zzL(listZza9);
                                    zzgpzVar = zzgpzVar;
                                    objZzD = objZzD;
                                    zzgpyVar2 = zzgpyVar2;
                                    zzgtgVar3 = zzgtgVar;
                                    break;
                                case 30:
                                    zzgpzVar = zzgpzVar;
                                    zzgpyVar2 = zzgpyVar2;
                                    List listZza10 = this.zzn.zza(obj4, iZzz & 1048575);
                                    zzgshVar.zzy(listZza10);
                                    objZzD = zzgsr.zzC(obj, iZzc, listZza10, zzB(iZzu), objZzD, zzgtgVar);
                                    zzgpzVar = zzgpzVar;
                                    zzgpyVar2 = zzgpyVar2;
                                    zzgtgVar3 = zzgtgVar;
                                    break;
                                case 31:
                                    objZzD = objZzD;
                                    zzgpzVar = zzgpzVar;
                                    zzgpyVar2 = zzgpyVar2;
                                    zzgshVar.zzG(this.zzn.zza(obj4, iZzz & 1048575));
                                    zzgpzVar = zzgpzVar;
                                    objZzD = objZzD;
                                    zzgpyVar2 = zzgpyVar2;
                                    zzgtgVar3 = zzgtgVar;
                                    break;
                                case 32:
                                    objZzD = objZzD;
                                    zzgpzVar = zzgpzVar;
                                    zzgpyVar2 = zzgpyVar2;
                                    zzgshVar.zzH(this.zzn.zza(obj4, iZzz & 1048575));
                                    zzgpzVar = zzgpzVar;
                                    objZzD = objZzD;
                                    zzgpyVar2 = zzgpyVar2;
                                    zzgtgVar3 = zzgtgVar;
                                    break;
                                case 33:
                                    objZzD = objZzD;
                                    zzgpzVar = zzgpzVar;
                                    zzgpyVar2 = zzgpyVar2;
                                    zzgshVar.zzI(this.zzn.zza(obj4, iZzz & 1048575));
                                    zzgpzVar = zzgpzVar;
                                    objZzD = objZzD;
                                    zzgpyVar2 = zzgpyVar2;
                                    zzgtgVar3 = zzgtgVar;
                                    break;
                                case 34:
                                    objZzD = objZzD;
                                    zzgpzVar = zzgpzVar;
                                    zzgpyVar2 = zzgpyVar2;
                                    zzgshVar.zzJ(this.zzn.zza(obj4, iZzz & 1048575));
                                    zzgpzVar = zzgpzVar;
                                    objZzD = objZzD;
                                    zzgpyVar2 = zzgpyVar2;
                                    zzgtgVar3 = zzgtgVar;
                                    break;
                                case 35:
                                    listZza = this.zzn.zza(obj4, iZzz & 1048575);
                                    zzgshVar.zzx(listZza);
                                    zzgpzVar = zzgpzVar;
                                    objZzD = objZzD;
                                    zzgpyVar2 = zzgpyVar2;
                                    zzgtgVar3 = zzgtgVar;
                                    break;
                                case 36:
                                    listZza2 = this.zzn.zza(obj4, iZzz & 1048575);
                                    zzgshVar.zzB(listZza2);
                                    zzgpzVar = zzgpzVar;
                                    objZzD = objZzD;
                                    zzgpyVar2 = zzgpyVar2;
                                    zzgtgVar3 = zzgtgVar;
                                    break;
                                case 37:
                                    listZza3 = this.zzn.zza(obj4, iZzz & 1048575);
                                    zzgshVar.zzE(listZza3);
                                    zzgpzVar = zzgpzVar;
                                    objZzD = objZzD;
                                    zzgpyVar2 = zzgpyVar2;
                                    zzgtgVar3 = zzgtgVar;
                                    break;
                                case 38:
                                    listZza4 = this.zzn.zza(obj4, iZzz & 1048575);
                                    zzgshVar.zzM(listZza4);
                                    zzgpzVar = zzgpzVar;
                                    objZzD = objZzD;
                                    zzgpyVar2 = zzgpyVar2;
                                    zzgtgVar3 = zzgtgVar;
                                    break;
                                case 39:
                                    listZza5 = this.zzn.zza(obj4, iZzz & 1048575);
                                    zzgshVar.zzD(listZza5);
                                    zzgpzVar = zzgpzVar;
                                    objZzD = objZzD;
                                    zzgpyVar2 = zzgpyVar2;
                                    zzgtgVar3 = zzgtgVar;
                                    break;
                                case 40:
                                    listZza6 = this.zzn.zza(obj4, iZzz & 1048575);
                                    zzgshVar.zzA(listZza6);
                                    zzgpzVar = zzgpzVar;
                                    objZzD = objZzD;
                                    zzgpyVar2 = zzgpyVar2;
                                    zzgtgVar3 = zzgtgVar;
                                    break;
                                case 41:
                                    listZza7 = this.zzn.zza(obj4, iZzz & 1048575);
                                    zzgshVar.zzz(listZza7);
                                    zzgpzVar = zzgpzVar;
                                    objZzD = objZzD;
                                    zzgpyVar2 = zzgpyVar2;
                                    zzgtgVar3 = zzgtgVar;
                                    break;
                                case 42:
                                    listZza8 = this.zzn.zza(obj4, iZzz & 1048575);
                                    zzgshVar.zzv(listZza8);
                                    zzgpzVar = zzgpzVar;
                                    objZzD = objZzD;
                                    zzgpyVar2 = zzgpyVar2;
                                    zzgtgVar3 = zzgtgVar;
                                    break;
                                case 43:
                                    listZza9 = this.zzn.zza(obj4, iZzz & 1048575);
                                    zzgshVar.zzL(listZza9);
                                    zzgpzVar = zzgpzVar;
                                    objZzD = objZzD;
                                    zzgpyVar2 = zzgpyVar2;
                                    zzgtgVar3 = zzgtgVar;
                                    break;
                                case 44:
                                    List listZza11 = this.zzn.zza(obj4, iZzz & 1048575);
                                    zzgshVar.zzy(listZza11);
                                    zzgpzVar = zzgpzVar;
                                    zzgpyVar2 = zzgpyVar2;
                                    objZzD = zzgsr.zzC(obj, iZzc, listZza11, zzB(iZzu), objZzD, zzgtgVar);
                                    zzgpzVar = zzgpzVar;
                                    zzgpyVar2 = zzgpyVar2;
                                    zzgtgVar3 = zzgtgVar;
                                    break;
                                case 45:
                                    zzgshVar.zzG(this.zzn.zza(obj4, iZzz & 1048575));
                                    objZzD = objZzD;
                                    zzgpzVar = zzgpzVar;
                                    zzgpyVar2 = zzgpyVar2;
                                    zzgpzVar = zzgpzVar;
                                    objZzD = objZzD;
                                    zzgpyVar2 = zzgpyVar2;
                                    zzgtgVar3 = zzgtgVar;
                                    break;
                                case 46:
                                    zzgshVar.zzH(this.zzn.zza(obj4, iZzz & 1048575));
                                    objZzD = objZzD;
                                    zzgpzVar = zzgpzVar;
                                    zzgpyVar2 = zzgpyVar2;
                                    zzgpzVar = zzgpzVar;
                                    objZzD = objZzD;
                                    zzgpyVar2 = zzgpyVar2;
                                    zzgtgVar3 = zzgtgVar;
                                    break;
                                case 47:
                                    zzgshVar.zzI(this.zzn.zza(obj4, iZzz & 1048575));
                                    objZzD = objZzD;
                                    zzgpzVar = zzgpzVar;
                                    zzgpyVar2 = zzgpyVar2;
                                    zzgpzVar = zzgpzVar;
                                    objZzD = objZzD;
                                    zzgpyVar2 = zzgpyVar2;
                                    zzgtgVar3 = zzgtgVar;
                                    break;
                                case 48:
                                    zzgshVar.zzJ(this.zzn.zza(obj4, iZzz & 1048575));
                                    objZzD = objZzD;
                                    zzgpzVar = zzgpzVar;
                                    zzgpyVar2 = zzgpyVar2;
                                    zzgpzVar = zzgpzVar;
                                    objZzD = objZzD;
                                    zzgpyVar2 = zzgpyVar2;
                                    zzgtgVar3 = zzgtgVar;
                                    break;
                                case 49:
                                    zzgshVar.zzC(this.zzn.zza(obj4, iZzz & 1048575), zzC(iZzu), zzgpyVar2);
                                    objZzD = objZzD;
                                    zzgpzVar = zzgpzVar;
                                    zzgpyVar2 = zzgpyVar2;
                                    zzgpzVar = zzgpzVar;
                                    objZzD = objZzD;
                                    zzgpyVar2 = zzgpyVar2;
                                    zzgtgVar3 = zzgtgVar;
                                    break;
                                case 50:
                                    Object objZzE = zzE(iZzu);
                                    long jZzz = zzz(iZzu) & 1048575;
                                    Object objZzh = zzgtq.zzh(obj4, jZzz);
                                    if (objZzh == null) {
                                        objZzh = zzgrq.zza().zzb();
                                        zzgtq.zzv(obj4, jZzz, objZzh);
                                    } else if (zzgrr.zzb(objZzh)) {
                                        Object objZzb = zzgrq.zza().zzb();
                                        zzgrr.zzc(objZzb, objZzh);
                                        zzgtq.zzv(obj4, jZzz, objZzb);
                                        objZzh = objZzb;
                                    }
                                    throw null;
                                case 51:
                                    zzgtq.zzv(obj4, iZzz & 1048575, Double.valueOf(zzgshVar.zza()));
                                    zzN(obj4, iZzc, iZzu);
                                    objZzD = objZzD;
                                    zzgpzVar = zzgpzVar;
                                    zzgpyVar2 = zzgpyVar2;
                                    zzgpzVar = zzgpzVar;
                                    objZzD = objZzD;
                                    zzgpyVar2 = zzgpyVar2;
                                    zzgtgVar3 = zzgtgVar;
                                    break;
                                case 52:
                                    zzgtq.zzv(obj4, iZzz & 1048575, Float.valueOf(zzgshVar.zzb()));
                                    zzN(obj4, iZzc, iZzu);
                                    objZzD = objZzD;
                                    zzgpzVar = zzgpzVar;
                                    zzgpyVar2 = zzgpyVar2;
                                    zzgpzVar = zzgpzVar;
                                    objZzD = objZzD;
                                    zzgpyVar2 = zzgpyVar2;
                                    zzgtgVar3 = zzgtgVar;
                                    break;
                                case 53:
                                    zzgtq.zzv(obj4, iZzz & 1048575, Long.valueOf(zzgshVar.zzl()));
                                    zzN(obj4, iZzc, iZzu);
                                    objZzD = objZzD;
                                    zzgpzVar = zzgpzVar;
                                    zzgpyVar2 = zzgpyVar2;
                                    zzgpzVar = zzgpzVar;
                                    objZzD = objZzD;
                                    zzgpyVar2 = zzgpyVar2;
                                    zzgtgVar3 = zzgtgVar;
                                    break;
                                case 54:
                                    zzgtq.zzv(obj4, iZzz & 1048575, Long.valueOf(zzgshVar.zzo()));
                                    zzN(obj4, iZzc, iZzu);
                                    objZzD = objZzD;
                                    zzgpzVar = zzgpzVar;
                                    zzgpyVar2 = zzgpyVar2;
                                    zzgpzVar = zzgpzVar;
                                    objZzD = objZzD;
                                    zzgpyVar2 = zzgpyVar2;
                                    zzgtgVar3 = zzgtgVar;
                                    break;
                                case 55:
                                    zzgtq.zzv(obj4, iZzz & 1048575, Integer.valueOf(zzgshVar.zzg()));
                                    zzN(obj4, iZzc, iZzu);
                                    objZzD = objZzD;
                                    zzgpzVar = zzgpzVar;
                                    zzgpyVar2 = zzgpyVar2;
                                    zzgpzVar = zzgpzVar;
                                    objZzD = objZzD;
                                    zzgpyVar2 = zzgpyVar2;
                                    zzgtgVar3 = zzgtgVar;
                                    break;
                                case 56:
                                    zzgtq.zzv(obj4, iZzz & 1048575, Long.valueOf(zzgshVar.zzk()));
                                    zzN(obj4, iZzc, iZzu);
                                    objZzD = objZzD;
                                    zzgpzVar = zzgpzVar;
                                    zzgpyVar2 = zzgpyVar2;
                                    zzgpzVar = zzgpzVar;
                                    objZzD = objZzD;
                                    zzgpyVar2 = zzgpyVar2;
                                    zzgtgVar3 = zzgtgVar;
                                    break;
                                case 57:
                                    zzgtq.zzv(obj4, iZzz & 1048575, Integer.valueOf(zzgshVar.zzf()));
                                    zzN(obj4, iZzc, iZzu);
                                    objZzD = objZzD;
                                    zzgpzVar = zzgpzVar;
                                    zzgpyVar2 = zzgpyVar2;
                                    zzgpzVar = zzgpzVar;
                                    objZzD = objZzD;
                                    zzgpyVar2 = zzgpyVar2;
                                    zzgtgVar3 = zzgtgVar;
                                    break;
                                case 58:
                                    zzgtq.zzv(obj4, iZzz & 1048575, Boolean.valueOf(zzgshVar.zzN()));
                                    zzN(obj4, iZzc, iZzu);
                                    objZzD = objZzD;
                                    zzgpzVar = zzgpzVar;
                                    zzgpyVar2 = zzgpyVar2;
                                    zzgpzVar = zzgpzVar;
                                    objZzD = objZzD;
                                    zzgpyVar2 = zzgpyVar2;
                                    zzgtgVar3 = zzgtgVar;
                                    break;
                                case 59:
                                    zzL(obj4, iZzz, zzgshVar);
                                    zzN(obj4, iZzc, iZzu);
                                    objZzD = objZzD;
                                    zzgpzVar = zzgpzVar;
                                    zzgpyVar2 = zzgpyVar2;
                                    zzgpzVar = zzgpzVar;
                                    objZzD = objZzD;
                                    zzgpyVar2 = zzgpyVar2;
                                    zzgtgVar3 = zzgtgVar;
                                    break;
                                case 60:
                                    zzgrwVar2 = (zzgrw) zzG(obj4, iZzc, iZzu);
                                    zzgshVar.zzu(zzgrwVar2, zzC(iZzu), zzgpyVar2);
                                    zzP(obj4, iZzc, iZzu, zzgrwVar2);
                                    objZzD = objZzD;
                                    zzgpzVar = zzgpzVar;
                                    zzgpyVar2 = zzgpyVar2;
                                    zzgpzVar = zzgpzVar;
                                    objZzD = objZzD;
                                    zzgpyVar2 = zzgpyVar2;
                                    zzgtgVar3 = zzgtgVar;
                                    break;
                                case 61:
                                    zzgtq.zzv(obj4, iZzz & 1048575, zzgshVar.zzp());
                                    zzN(obj4, iZzc, iZzu);
                                    objZzD = objZzD;
                                    zzgpzVar = zzgpzVar;
                                    zzgpyVar2 = zzgpyVar2;
                                    zzgpzVar = zzgpzVar;
                                    objZzD = objZzD;
                                    zzgpyVar2 = zzgpyVar2;
                                    zzgtgVar3 = zzgtgVar;
                                    break;
                                case 62:
                                    zzgtq.zzv(obj4, iZzz & 1048575, Integer.valueOf(zzgshVar.zzj()));
                                    zzN(obj4, iZzc, iZzu);
                                    objZzD = objZzD;
                                    zzgpzVar = zzgpzVar;
                                    zzgpyVar2 = zzgpyVar2;
                                    zzgpzVar = zzgpzVar;
                                    objZzD = objZzD;
                                    zzgpyVar2 = zzgpyVar2;
                                    zzgtgVar3 = zzgtgVar;
                                    break;
                                case 63:
                                    int iZze2 = zzgshVar.zze();
                                    zzgqq zzgqqVarZzB2 = zzB(iZzu);
                                    if (zzgqqVarZzB2 == null || zzgqqVarZzB2.zza(iZze2)) {
                                        zzgtq.zzv(obj4, iZzz & 1048575, Integer.valueOf(iZze2));
                                        zzN(obj4, iZzc, iZzu);
                                        objZzD = objZzD;
                                        zzgpzVar = zzgpzVar;
                                        zzgpyVar2 = zzgpyVar2;
                                        zzgpzVar = zzgpzVar;
                                        objZzD = objZzD;
                                        zzgpyVar2 = zzgpyVar2;
                                    } else {
                                        objZzD = zzgsr.zzD(obj4, iZzc, iZze2, objZzD, zzgtgVar);
                                        obj4 = obj4;
                                    }
                                    zzgtgVar3 = zzgtgVar;
                                    break;
                                case 64:
                                    zzgtq.zzv(obj4, iZzz & 1048575, Integer.valueOf(zzgshVar.zzh()));
                                    zzN(obj4, iZzc, iZzu);
                                    objZzD = objZzD;
                                    zzgpzVar = zzgpzVar;
                                    zzgpyVar2 = zzgpyVar2;
                                    zzgpzVar = zzgpzVar;
                                    objZzD = objZzD;
                                    zzgpyVar2 = zzgpyVar2;
                                    zzgtgVar3 = zzgtgVar;
                                    break;
                                case 65:
                                    zzgtq.zzv(obj4, iZzz & 1048575, Long.valueOf(zzgshVar.zzm()));
                                    zzN(obj4, iZzc, iZzu);
                                    objZzD = objZzD;
                                    zzgpzVar = zzgpzVar;
                                    zzgpyVar2 = zzgpyVar2;
                                    zzgpzVar = zzgpzVar;
                                    objZzD = objZzD;
                                    zzgpyVar2 = zzgpyVar2;
                                    zzgtgVar3 = zzgtgVar;
                                    break;
                                case 66:
                                    zzgtq.zzv(obj4, iZzz & 1048575, Integer.valueOf(zzgshVar.zzi()));
                                    zzN(obj4, iZzc, iZzu);
                                    objZzD = objZzD;
                                    zzgpzVar = zzgpzVar;
                                    zzgpyVar2 = zzgpyVar2;
                                    zzgpzVar = zzgpzVar;
                                    objZzD = objZzD;
                                    zzgpyVar2 = zzgpyVar2;
                                    zzgtgVar3 = zzgtgVar;
                                    break;
                                case 67:
                                    zzgtq.zzv(obj4, iZzz & 1048575, Long.valueOf(zzgshVar.zzn()));
                                    zzN(obj4, iZzc, iZzu);
                                    objZzD = objZzD;
                                    zzgpzVar = zzgpzVar;
                                    zzgpyVar2 = zzgpyVar2;
                                    zzgpzVar = zzgpzVar;
                                    objZzD = objZzD;
                                    zzgpyVar2 = zzgpyVar2;
                                    zzgtgVar3 = zzgtgVar;
                                    break;
                                case 68:
                                    zzgrwVar2 = (zzgrw) zzG(obj4, iZzc, iZzu);
                                    zzgshVar.zzt(zzgrwVar2, zzC(iZzu), zzgpyVar2);
                                    zzP(obj4, iZzc, iZzu, zzgrwVar2);
                                    objZzD = objZzD;
                                    zzgpzVar = zzgpzVar;
                                    zzgpyVar2 = zzgpyVar2;
                                    zzgpzVar = zzgpzVar;
                                    objZzD = objZzD;
                                    zzgpyVar2 = zzgpyVar2;
                                    zzgtgVar3 = zzgtgVar;
                                    break;
                                default:
                                    obj2 = objZzD;
                                    zzgpzVar = zzgpzVar;
                                    zzgpyVar2 = zzgpyVar2;
                                    if (obj2 == null) {
                                        try {
                                            objZzD = zzgtgVar.zzc(obj4);
                                        } catch (zzgqx unused) {
                                            objZzD = obj2;
                                            zzgtgVar.zzq(zzgshVar);
                                            if (objZzD == null) {
                                                objZzD = zzgtgVar.zzc(obj4);
                                            }
                                            if (!zzgtgVar.zzp(objZzD, zzgshVar)) {
                                                for (i11 = this.zzl; i11 < this.zzm; i11++) {
                                                    objZzD = zzD(obj, this.zzk[i11], objZzD, zzgtgVar, obj);
                                                }
                                                if (objZzD != null) {
                                                    zzgtgVar.zzn(obj4, objZzD);
                                                    return;
                                                }
                                                return;
                                            }
                                            zzgpzVar = zzgpzVar;
                                            zzgpyVar2 = zzgpyVar2;
                                            zzgtgVar3 = zzgtgVar;
                                        } catch (Throwable th2) {
                                            th = th2;
                                            objZzD = obj2;
                                        }
                                    } else {
                                        objZzD = obj2;
                                    }
                                    try {
                                        try {
                                            if (!zzgtgVar.zzp(objZzD, zzgshVar)) {
                                                for (int i12 = this.zzl; i12 < this.zzm; i12++) {
                                                    objZzD = zzD(obj, this.zzk[i12], objZzD, zzgtgVar, obj);
                                                }
                                                if (objZzD != null) {
                                                    zzgtgVar.zzn(obj4, objZzD);
                                                    return;
                                                }
                                                return;
                                            }
                                        } catch (Throwable th3) {
                                            th = th3;
                                        }
                                    } catch (zzgqx unused2) {
                                        zzgtgVar.zzq(zzgshVar);
                                        if (objZzD == null) {
                                            objZzD = zzgtgVar.zzc(obj4);
                                        }
                                        if (!zzgtgVar.zzp(objZzD, zzgshVar)) {
                                            while (i11 < this.zzm) {
                                                objZzD = zzD(obj, this.zzk[i11], objZzD, zzgtgVar, obj);
                                            }
                                            if (objZzD != null) {
                                                zzgtgVar.zzn(obj4, objZzD);
                                                return;
                                            }
                                            return;
                                        }
                                    }
                                    zzgpzVar = zzgpzVar;
                                    zzgpyVar2 = zzgpyVar2;
                                    zzgtgVar3 = zzgtgVar;
                                    break;
                            }
                        } catch (zzgqx unused3) {
                            obj2 = objZzD;
                            zzgpzVar = zzgpzVar;
                            zzgpyVar2 = zzgpyVar2;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        obj2 = objZzD;
                    }
                } else {
                    if (iZzc == Integer.MAX_VALUE) {
                        for (int i13 = this.zzl; i13 < this.zzm; i13++) {
                            objZzD = zzD(obj, this.zzk[i13], objZzD, zzgtgVar3, obj);
                        }
                        if (objZzD != null) {
                            zzgtgVar3.zzn(obj4, objZzD);
                            return;
                        }
                        return;
                    }
                    try {
                        Object objZzc = !this.zzh ? null : zzgpzVar.zzc(zzgpyVar2, this.zzg, iZzc);
                        if (objZzc != null) {
                            zzgqd zzgqdVarZzb = zzgqdVar == null ? zzgpzVar.zzb(obj4) : zzgqdVar;
                            zzgtgVar2 = zzgtgVar3;
                            obj3 = obj4;
                            try {
                                objZzD = zzgpzVar.zzd(obj, zzgshVar, objZzc, zzgpyVar, zzgqdVarZzb, objZzD, zzgtgVar2);
                                zzgqdVar = zzgqdVarZzb;
                            } catch (Throwable th5) {
                                th = th5;
                                obj4 = obj3;
                                zzgtgVar = zzgtgVar2;
                                obj2 = objZzD;
                                objZzD = obj2;
                                for (i10 = this.zzl; i10 < this.zzm; i10++) {
                                    objZzD = zzD(obj, this.zzk[i10], objZzD, zzgtgVar, obj);
                                }
                                if (objZzD != null) {
                                    zzgtgVar.zzn(obj4, objZzD);
                                }
                                throw th;
                            }
                        } else {
                            zzgtgVar2 = zzgtgVar3;
                            obj3 = obj4;
                            zzgtgVar2.zzq(zzgshVar);
                            if (objZzD == null) {
                                objZzD = zzgtgVar2.zzc(obj3);
                            }
                            try {
                                if (!zzgtgVar2.zzp(objZzD, zzgshVar)) {
                                    int i14 = this.zzl;
                                    while (i14 < this.zzm) {
                                        zzgtg zzgtgVar4 = zzgtgVar2;
                                        objZzD = zzD(obj, this.zzk[i14], objZzD, zzgtgVar4, obj);
                                        i14++;
                                        obj3 = obj3;
                                        zzgtgVar2 = zzgtgVar4;
                                    }
                                    Object obj5 = obj3;
                                    zzgtg zzgtgVar5 = zzgtgVar2;
                                    if (objZzD != null) {
                                        zzgtgVar5.zzn(obj5, objZzD);
                                        return;
                                    }
                                    return;
                                }
                            } catch (Throwable th6) {
                                th = th6;
                                obj4 = obj3;
                                zzgtgVar = zzgtgVar2;
                            }
                        }
                        obj4 = obj3;
                        zzgtgVar3 = zzgtgVar2;
                    } catch (Throwable th7) {
                        th = th7;
                        zzgtgVar = zzgtgVar3;
                        obj4 = obj4;
                    }
                }
            } catch (Throwable th8) {
                th = th8;
                obj2 = objZzD;
                zzgtgVar = zzgtgVar3;
                obj4 = obj4;
            }
            objZzD = obj2;
            while (i10 < this.zzm) {
                objZzD = zzD(obj, this.zzk[i10], objZzD, zzgtgVar, obj);
            }
            if (objZzD != null) {
                zzgtgVar.zzn(obj4, objZzD);
            }
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:104:0x02ec A[PHI: r0 r25 r26 r29
  0x02ec: PHI (r0v60 int) = (r0v55 int), (r0v58 int), (r0v62 int) binds: [B:116:0x034a, B:111:0x0329, B:103:0x02ea] A[DONT_GENERATE, DONT_INLINE]
  0x02ec: PHI (r25v3 int) = (r25v1 int), (r25v1 int), (r25v4 int) binds: [B:116:0x034a, B:111:0x0329, B:103:0x02ea] A[DONT_GENERATE, DONT_INLINE]
  0x02ec: PHI (r26v2 int) = (r26v0 int), (r26v0 int), (r26v3 int) binds: [B:116:0x034a, B:111:0x0329, B:103:0x02ea] A[DONT_GENERATE, DONT_INLINE]
  0x02ec: PHI (r29v8 sun.misc.Unsafe) = (r29v6 sun.misc.Unsafe), (r29v6 sun.misc.Unsafe), (r29v9 sun.misc.Unsafe) binds: [B:116:0x034a, B:111:0x0329, B:103:0x02ea] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:105:0x02fd A[PHI: r0 r25 r26 r29
  0x02fd: PHI (r0v59 int) = (r0v55 int), (r0v58 int), (r0v62 int) binds: [B:116:0x034a, B:111:0x0329, B:103:0x02ea] A[DONT_GENERATE, DONT_INLINE]
  0x02fd: PHI (r25v2 int) = (r25v1 int), (r25v1 int), (r25v4 int) binds: [B:116:0x034a, B:111:0x0329, B:103:0x02ea] A[DONT_GENERATE, DONT_INLINE]
  0x02fd: PHI (r26v1 int) = (r26v0 int), (r26v0 int), (r26v3 int) binds: [B:116:0x034a, B:111:0x0329, B:103:0x02ea] A[DONT_GENERATE, DONT_INLINE]
  0x02fd: PHI (r29v7 sun.misc.Unsafe) = (r29v6 sun.misc.Unsafe), (r29v6 sun.misc.Unsafe), (r29v9 sun.misc.Unsafe) binds: [B:116:0x034a, B:111:0x0329, B:103:0x02ea] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Failed to find 'out' block for switch in B:30:0x0095. Please report as an issue. */
    @Override // com.google.android.gms.internal.ads.zzgsp
    public final void zzi(Object obj, byte[] bArr, int i10, int i11, zzgoq zzgoqVar) throws zzgqy {
        int i12;
        int iZzk;
        int i13;
        Unsafe unsafe;
        int i14;
        Unsafe unsafe2;
        int i15;
        Unsafe unsafe3;
        int iZzF;
        Unsafe unsafe4;
        int i16;
        int i17;
        int i18;
        zzgrz<T> zzgrzVar = this;
        obj = obj;
        bArr = bArr;
        i11 = i11;
        zzgoqVar = zzgoqVar;
        if (!zzgrzVar.zzj) {
            zzc(obj, bArr, i10, i11, 0, zzgoqVar);
            return;
        }
        zzI(obj);
        Unsafe unsafe5 = zzb;
        int i19 = -1;
        int i20 = 1048575;
        int iZzi = i10;
        int i21 = -1;
        int i22 = 0;
        int i23 = 0;
        int i24 = 1048575;
        while (iZzi < i11) {
            int i25 = iZzi + 1;
            byte b10 = bArr[iZzi];
            if (b10 < 0) {
                iZzk = zzgor.zzk(b10, bArr, i25, zzgoqVar);
                i12 = zzgoqVar.zza;
            } else {
                i12 = b10;
                iZzk = i25;
            }
            int i26 = i12 >>> 3;
            int iZzv = i26 > i21 ? zzgrzVar.zzv(i26, i22 / 3) : zzgrzVar.zzu(i26);
            if (iZzv == i19) {
                i13 = i26;
                unsafe = unsafe5;
                i14 = 0;
            } else {
                int i27 = i12 & 7;
                int[] iArr = zzgrzVar.zzc;
                int i28 = iArr[iZzv + 1];
                int iZzy = zzy(i28);
                Unsafe unsafe6 = unsafe5;
                long j10 = i28 & i20;
                if (iZzy <= 17) {
                    int i29 = iArr[iZzv + 2];
                    int i30 = 1 << (i29 >>> 20);
                    int i31 = i29 & 1048575;
                    if (i31 != i24) {
                        if (i24 != 1048575) {
                            long j11 = i24;
                            unsafe4 = unsafe6;
                            unsafe4.putInt(obj, j11, i23);
                        } else {
                            unsafe4 = unsafe6;
                        }
                        if (i31 != 1048575) {
                            i23 = unsafe4.getInt(obj, i31);
                        }
                        unsafe2 = unsafe4;
                        i24 = i31;
                    } else {
                        unsafe2 = unsafe6;
                    }
                    switch (iZzy) {
                        case 0:
                            this = this;
                            i13 = i26;
                            i14 = iZzv;
                            i15 = i24;
                            unsafe3 = unsafe2;
                            if (i27 != 1) {
                                unsafe = unsafe3;
                                i24 = i15;
                            } else {
                                zzgtq.zzr(obj, j10, Double.longBitsToDouble(zzgor.zzp(bArr, iZzk)));
                                iZzi = iZzk + 8;
                                i23 |= i30;
                                unsafe5 = unsafe3;
                                i22 = i14;
                                i24 = i15;
                                i21 = i13;
                                i20 = 1048575;
                                i19 = -1;
                                zzgrzVar = this;
                                i11 = i11;
                            }
                            break;
                        case 1:
                            i13 = i26;
                            i14 = iZzv;
                            i15 = i24;
                            unsafe3 = unsafe2;
                            if (i27 != 5) {
                                unsafe = unsafe3;
                                i24 = i15;
                            } else {
                                zzgtq.zzs(obj, j10, Float.intBitsToFloat(zzgor.zzb(bArr, iZzk)));
                                iZzi = iZzk + 4;
                                i23 |= i30;
                                unsafe5 = unsafe3;
                                i22 = i14;
                                i24 = i15;
                                i21 = i13;
                                i20 = 1048575;
                                i19 = -1;
                                zzgrzVar = this;
                                i11 = i11;
                            }
                            break;
                        case 2:
                        case 3:
                            this = this;
                            i13 = i26;
                            i14 = iZzv;
                            i15 = i24;
                            unsafe3 = unsafe2;
                            if (i27 != 0) {
                                unsafe = unsafe3;
                                i24 = i15;
                            } else {
                                int iZzm = zzgor.zzm(bArr, iZzk, zzgoqVar);
                                unsafe3.putLong(obj, j10, zzgoqVar.zzb);
                                i23 |= i30;
                                unsafe5 = unsafe3;
                                i22 = i14;
                                iZzi = iZzm;
                                i24 = i15;
                                i21 = i13;
                                i20 = 1048575;
                                i19 = -1;
                                zzgrzVar = this;
                                i11 = i11;
                            }
                            break;
                        case 4:
                        case 11:
                            this = this;
                            i13 = i26;
                            i14 = iZzv;
                            i15 = i24;
                            unsafe3 = unsafe2;
                            if (i27 != 0) {
                                unsafe = unsafe3;
                                i24 = i15;
                            } else {
                                iZzi = zzgor.zzj(bArr, iZzk, zzgoqVar);
                                unsafe3.putInt(obj, j10, zzgoqVar.zza);
                                i23 |= i30;
                                unsafe5 = unsafe3;
                                i22 = i14;
                                i24 = i15;
                                i21 = i13;
                                i20 = 1048575;
                                i19 = -1;
                                zzgrzVar = this;
                                i11 = i11;
                            }
                            break;
                        case 5:
                        case 14:
                            this = this;
                            i13 = i26;
                            i14 = iZzv;
                            i15 = i24;
                            unsafe3 = unsafe2;
                            if (i27 != 1) {
                                unsafe = unsafe3;
                                i24 = i15;
                            } else {
                                unsafe3.putLong(obj, j10, zzgor.zzp(bArr, iZzk));
                                iZzi = iZzk + 8;
                                i23 |= i30;
                                unsafe5 = unsafe3;
                                i22 = i14;
                                i24 = i15;
                                i21 = i13;
                                i20 = 1048575;
                                i19 = -1;
                                zzgrzVar = this;
                                i11 = i11;
                            }
                            break;
                        case 6:
                        case 13:
                            i13 = i26;
                            i14 = iZzv;
                            i15 = i24;
                            unsafe3 = unsafe2;
                            if (i27 != 5) {
                                unsafe = unsafe3;
                                i24 = i15;
                            } else {
                                unsafe3.putInt(obj, j10, zzgor.zzb(bArr, iZzk));
                                iZzi = iZzk + 4;
                                i23 |= i30;
                                unsafe5 = unsafe3;
                                i22 = i14;
                                i24 = i15;
                                i21 = i13;
                                i20 = 1048575;
                                i19 = -1;
                                zzgrzVar = this;
                                i11 = i11;
                            }
                            break;
                        case 7:
                            this = this;
                            i13 = i26;
                            i14 = iZzv;
                            i15 = i24;
                            unsafe3 = unsafe2;
                            if (i27 != 0) {
                                unsafe = unsafe3;
                                i24 = i15;
                            } else {
                                iZzi = zzgor.zzm(bArr, iZzk, zzgoqVar);
                                zzgtq.zzp(obj, j10, zzgoqVar.zzb != 0);
                                i23 |= i30;
                                unsafe5 = unsafe3;
                                i22 = i14;
                                i24 = i15;
                                i21 = i13;
                                i20 = 1048575;
                                i19 = -1;
                                zzgrzVar = this;
                                i11 = i11;
                            }
                            break;
                        case 8:
                            this = this;
                            i13 = i26;
                            i14 = iZzv;
                            i15 = i24;
                            unsafe3 = unsafe2;
                            if (i27 != 2) {
                                unsafe = unsafe3;
                                i24 = i15;
                            } else {
                                iZzi = (i28 & 536870912) == 0 ? zzgor.zzg(bArr, iZzk, zzgoqVar) : zzgor.zzh(bArr, iZzk, zzgoqVar);
                                unsafe3.putObject(obj, j10, zzgoqVar.zzc);
                                i23 |= i30;
                                unsafe5 = unsafe3;
                                i22 = i14;
                                i24 = i15;
                                i21 = i13;
                                i20 = 1048575;
                                i19 = -1;
                                zzgrzVar = this;
                                i11 = i11;
                            }
                            break;
                        case 9:
                            i13 = i26;
                            i14 = iZzv;
                            i15 = i24;
                            unsafe3 = unsafe2;
                            if (i27 != 2) {
                                unsafe = unsafe3;
                                i24 = i15;
                            } else {
                                this = this;
                                Object objZzF = this.zzF(obj, i14);
                                iZzi = zzgor.zzo(objZzF, this.zzC(i14), bArr, iZzk, i11, zzgoqVar);
                                this.zzO(obj, i14, objZzF);
                                i23 |= i30;
                                unsafe5 = unsafe3;
                                i22 = i14;
                                i24 = i15;
                                i21 = i13;
                                i20 = 1048575;
                                i19 = -1;
                                zzgrzVar = this;
                                i11 = i11;
                            }
                            break;
                        case 10:
                            i13 = i26;
                            i14 = iZzv;
                            i15 = i24;
                            unsafe3 = unsafe2;
                            if (i27 == 2) {
                                iZzi = zzgor.zza(bArr, iZzk, zzgoqVar);
                                unsafe3.putObject(obj, j10, zzgoqVar.zzc);
                                i23 |= i30;
                                i11 = i11;
                                unsafe5 = unsafe3;
                                i22 = i14;
                                i24 = i15;
                                i21 = i13;
                                i20 = 1048575;
                                i19 = -1;
                                zzgrzVar = this;
                            }
                            unsafe = unsafe3;
                            i24 = i15;
                            break;
                        case 12:
                            i13 = i26;
                            i14 = iZzv;
                            i15 = i24;
                            unsafe3 = unsafe2;
                            if (i27 == 0) {
                                iZzi = zzgor.zzj(bArr, iZzk, zzgoqVar);
                                iZzF = zzgoqVar.zza;
                                unsafe3.putInt(obj, j10, iZzF);
                                i23 |= i30;
                                i11 = i11;
                                unsafe5 = unsafe3;
                                i22 = i14;
                                i24 = i15;
                                i21 = i13;
                                i20 = 1048575;
                                i19 = -1;
                                zzgrzVar = this;
                            }
                            unsafe = unsafe3;
                            i24 = i15;
                            break;
                        case 15:
                            i13 = i26;
                            i14 = iZzv;
                            i15 = i24;
                            unsafe3 = unsafe2;
                            if (i27 == 0) {
                                iZzi = zzgor.zzj(bArr, iZzk, zzgoqVar);
                                iZzF = zzgpm.zzF(zzgoqVar.zza);
                                unsafe3.putInt(obj, j10, iZzF);
                                i23 |= i30;
                                i11 = i11;
                                unsafe5 = unsafe3;
                                i22 = i14;
                                i24 = i15;
                                i21 = i13;
                                i20 = 1048575;
                                i19 = -1;
                                zzgrzVar = this;
                            }
                            unsafe = unsafe3;
                            i24 = i15;
                            break;
                        case 16:
                            if (i27 != 0) {
                                i13 = i26;
                                i14 = iZzv;
                                i15 = i24;
                                unsafe3 = unsafe2;
                                unsafe = unsafe3;
                                i24 = i15;
                            } else {
                                int iZzm2 = zzgor.zzm(bArr, iZzk, zzgoqVar);
                                unsafe2.putLong(obj, j10, zzgpm.zzG(zzgoqVar.zzb));
                                i23 |= i30;
                                unsafe5 = unsafe2;
                                iZzi = iZzm2;
                                i22 = iZzv;
                                i24 = i24;
                                i21 = i26;
                                i20 = 1048575;
                                i19 = -1;
                                zzgrzVar = this;
                                i11 = i11;
                            }
                            break;
                        default:
                            i13 = i26;
                            i14 = iZzv;
                            i15 = i24;
                            unsafe3 = unsafe2;
                            unsafe = unsafe3;
                            i24 = i15;
                            break;
                    }
                } else {
                    i13 = i26;
                    int i32 = i24;
                    zzgrz<T> zzgrzVar2 = zzgrzVar;
                    i14 = iZzv;
                    if (iZzy != 27) {
                        if (iZzy <= 49) {
                            int i33 = iZzk;
                            i17 = i23;
                            i18 = i32;
                            unsafe = unsafe6;
                            iZzi = zzt(obj, bArr, iZzk, i11, i12, i13, i27, i14, i28, iZzy, j10, zzgoqVar);
                            if (iZzi != i33) {
                                i22 = i14;
                                i21 = i13;
                                i23 = i17;
                                i24 = i18;
                            } else {
                                iZzk = iZzi;
                                i23 = i17;
                                i24 = i18;
                                iZzi = zzgor.zzi(i12, bArr, iZzk, i11, zzd(obj), zzgoqVar);
                                i22 = i14;
                                i21 = i13;
                            }
                            unsafe5 = unsafe;
                        } else {
                            i16 = iZzk;
                            i17 = i23;
                            unsafe = unsafe6;
                            i18 = i32;
                            if (iZzy == 50) {
                                if (i27 == 2) {
                                    iZzi = zzr(obj, bArr, i16, i11, i14, j10, zzgoqVar);
                                    if (iZzi != i16) {
                                        i22 = i14;
                                        i21 = i13;
                                        i23 = i17;
                                        i24 = i18;
                                    } else {
                                        iZzk = iZzi;
                                    }
                                    unsafe5 = unsafe;
                                }
                                i23 = i17;
                                i24 = i18;
                                iZzi = zzgor.zzi(i12, bArr, iZzk, i11, zzd(obj), zzgoqVar);
                                i22 = i14;
                                i21 = i13;
                                unsafe5 = unsafe;
                            } else {
                                iZzi = zzs(obj, bArr, i16, i11, i12, i13, i27, i28, iZzy, j10, i14, zzgoqVar);
                                if (iZzi != i16) {
                                    i22 = i14;
                                    i21 = i13;
                                    i23 = i17;
                                    i24 = i18;
                                } else {
                                    iZzk = iZzi;
                                    i23 = i17;
                                    i24 = i18;
                                    iZzi = zzgor.zzi(i12, bArr, iZzk, i11, zzd(obj), zzgoqVar);
                                    i22 = i14;
                                    i21 = i13;
                                }
                                unsafe5 = unsafe;
                            }
                        }
                        i20 = 1048575;
                        i19 = -1;
                        zzgrzVar = this;
                    } else if (i27 == 2) {
                        zzgqv zzgqvVarZzd = (zzgqv) unsafe6.getObject(obj, j10);
                        if (!zzgqvVarZzd.zzc()) {
                            int size = zzgqvVarZzd.size();
                            zzgqvVarZzd = zzgqvVarZzd.zzd(size == 0 ? 10 : size + size);
                            unsafe6.putObject(obj, j10, zzgqvVarZzd);
                        }
                        iZzi = zzgor.zze(zzgrzVar2.zzC(i14), i12, bArr, iZzk, i11, zzgqvVarZzd, zzgoqVar);
                        i11 = i11;
                        unsafe5 = unsafe6;
                        i23 = i23;
                        i22 = i14;
                        i24 = i32;
                        i21 = i13;
                        i20 = 1048575;
                        zzgrzVar = zzgrzVar2;
                        i19 = -1;
                    } else {
                        i16 = iZzk;
                        i17 = i23;
                        unsafe = unsafe6;
                        i18 = i32;
                    }
                    iZzk = i16;
                    i23 = i17;
                    i24 = i18;
                    iZzi = zzgor.zzi(i12, bArr, iZzk, i11, zzd(obj), zzgoqVar);
                    i22 = i14;
                    i21 = i13;
                    unsafe5 = unsafe;
                    i20 = 1048575;
                    i19 = -1;
                    zzgrzVar = this;
                }
            }
            iZzi = zzgor.zzi(i12, bArr, iZzk, i11, zzd(obj), zzgoqVar);
            i22 = i14;
            i21 = i13;
            unsafe5 = unsafe;
            i20 = 1048575;
            i19 = -1;
            zzgrzVar = this;
        }
        int i34 = i23;
        Unsafe unsafe7 = unsafe5;
        if (i24 != 1048575) {
            unsafe7.putInt(obj, i24, i34);
        }
        if (iZzi != i11) {
            throw zzgqy.zzg();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzgsp
    public final boolean zzj(Object obj, Object obj2) {
        int length = this.zzc.length;
        for (int i10 = 0; i10 < length; i10 += 3) {
            int iZzz = zzz(i10);
            long j10 = iZzz & 1048575;
            switch (zzy(iZzz)) {
                case 0:
                    if (!zzQ(obj, obj2, i10) || Double.doubleToLongBits(zzgtq.zzb(obj, j10)) != Double.doubleToLongBits(zzgtq.zzb(obj2, j10))) {
                        return false;
                    }
                    break;
                    break;
                case 1:
                    if (!zzQ(obj, obj2, i10) || Float.floatToIntBits(zzgtq.zzc(obj, j10)) != Float.floatToIntBits(zzgtq.zzc(obj2, j10))) {
                        return false;
                    }
                    break;
                    break;
                case 2:
                    if (!zzQ(obj, obj2, i10) || zzgtq.zzf(obj, j10) != zzgtq.zzf(obj2, j10)) {
                        return false;
                    }
                    break;
                    break;
                case 3:
                    if (!zzQ(obj, obj2, i10) || zzgtq.zzf(obj, j10) != zzgtq.zzf(obj2, j10)) {
                        return false;
                    }
                    break;
                    break;
                case 4:
                    if (!zzQ(obj, obj2, i10) || zzgtq.zzd(obj, j10) != zzgtq.zzd(obj2, j10)) {
                        return false;
                    }
                    break;
                    break;
                case 5:
                    if (!zzQ(obj, obj2, i10) || zzgtq.zzf(obj, j10) != zzgtq.zzf(obj2, j10)) {
                        return false;
                    }
                    break;
                    break;
                case 6:
                    if (!zzQ(obj, obj2, i10) || zzgtq.zzd(obj, j10) != zzgtq.zzd(obj2, j10)) {
                        return false;
                    }
                    break;
                    break;
                case 7:
                    if (!zzQ(obj, obj2, i10) || zzgtq.zzz(obj, j10) != zzgtq.zzz(obj2, j10)) {
                        return false;
                    }
                    break;
                    break;
                case 8:
                    if (!zzQ(obj, obj2, i10) || !zzgsr.zzH(zzgtq.zzh(obj, j10), zzgtq.zzh(obj2, j10))) {
                        return false;
                    }
                    break;
                    break;
                case 9:
                    if (!zzQ(obj, obj2, i10) || !zzgsr.zzH(zzgtq.zzh(obj, j10), zzgtq.zzh(obj2, j10))) {
                        return false;
                    }
                    break;
                    break;
                case 10:
                    if (!zzQ(obj, obj2, i10) || !zzgsr.zzH(zzgtq.zzh(obj, j10), zzgtq.zzh(obj2, j10))) {
                        return false;
                    }
                    break;
                    break;
                case 11:
                    if (!zzQ(obj, obj2, i10) || zzgtq.zzd(obj, j10) != zzgtq.zzd(obj2, j10)) {
                        return false;
                    }
                    break;
                    break;
                case 12:
                    if (!zzQ(obj, obj2, i10) || zzgtq.zzd(obj, j10) != zzgtq.zzd(obj2, j10)) {
                        return false;
                    }
                    break;
                    break;
                case 13:
                    if (!zzQ(obj, obj2, i10) || zzgtq.zzd(obj, j10) != zzgtq.zzd(obj2, j10)) {
                        return false;
                    }
                    break;
                    break;
                case 14:
                    if (!zzQ(obj, obj2, i10) || zzgtq.zzf(obj, j10) != zzgtq.zzf(obj2, j10)) {
                        return false;
                    }
                    break;
                    break;
                case 15:
                    if (!zzQ(obj, obj2, i10) || zzgtq.zzd(obj, j10) != zzgtq.zzd(obj2, j10)) {
                        return false;
                    }
                    break;
                    break;
                case 16:
                    if (!zzQ(obj, obj2, i10) || zzgtq.zzf(obj, j10) != zzgtq.zzf(obj2, j10)) {
                        return false;
                    }
                    break;
                    break;
                case 17:
                    if (!zzQ(obj, obj2, i10) || !zzgsr.zzH(zzgtq.zzh(obj, j10), zzgtq.zzh(obj2, j10))) {
                        return false;
                    }
                    break;
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                case 50:
                    if (!zzgsr.zzH(zzgtq.zzh(obj, j10), zzgtq.zzh(obj2, j10))) {
                        return false;
                    }
                    break;
                    break;
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case 56:
                case 57:
                case 58:
                case 59:
                case 60:
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                case 68:
                    long jZzw = zzw(i10) & 1048575;
                    if (zzgtq.zzd(obj, jZzw) != zzgtq.zzd(obj2, jZzw) || !zzgsr.zzH(zzgtq.zzh(obj, j10), zzgtq.zzh(obj2, j10))) {
                        return false;
                    }
                    break;
                    break;
            }
        }
        if (!this.zzo.zzd(obj).equals(this.zzo.zzd(obj2))) {
            return false;
        }
        if (!this.zzh) {
            return true;
        }
        this.zzp.zza(obj);
        this.zzp.zza(obj2);
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:44:0x00af  */
    /* JADX WARN: Code duplicated, block: B:47:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:50:0x00c5 A[LOOP:1: B:45:0x00b4->B:50:0x00c5, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:66:0x00c4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:70:0x00e3 A[SYNTHETIC] */
    @Override // com.google.android.gms.internal.ads.zzgsp
    public final boolean zzk(Object obj) {
        int i10;
        int i11;
        List list;
        zzgsp zzgspVarZzC;
        int i12;
        int i13 = 1048575;
        int i14 = 0;
        int i15 = 0;
        while (i15 < this.zzl) {
            int i16 = this.zzk[i15];
            int i17 = this.zzc[i16];
            int iZzz = zzz(i16);
            int i18 = this.zzc[i16 + 2];
            int i19 = i18 & 1048575;
            int i20 = 1 << (i18 >>> 20);
            if (i19 != i13) {
                if (i19 != 1048575) {
                    i14 = zzb.getInt(obj, i19);
                }
                i11 = i14;
                i10 = i19;
            } else {
                i10 = i13;
                i11 = i14;
            }
            if ((268435456 & iZzz) != 0 && !zzT(obj, i16, i10, i11, i20)) {
                return false;
            }
            int iZzy = zzy(iZzz);
            if (iZzy == 9 || iZzy == 17) {
                if (zzT(obj, i16, i10, i11, i20) && !zzU(obj, iZzz, zzC(i16))) {
                    return false;
                }
            } else if (iZzy == 27) {
                list = (List) zzgtq.zzh(obj, iZzz & 1048575);
                if (list.isEmpty()) {
                    continue;
                } else {
                    zzgspVarZzC = zzC(i16);
                    for (i12 = 0; i12 < list.size(); i12++) {
                        if (!zzgspVarZzC.zzk(list.get(i12))) {
                            return false;
                        }
                    }
                }
            } else if (iZzy == 60 || iZzy == 68) {
                if (zzW(obj, i17, i16) && !zzU(obj, iZzz, zzC(i16))) {
                    return false;
                }
            } else if (iZzy == 49) {
                list = (List) zzgtq.zzh(obj, iZzz & 1048575);
                if (list.isEmpty()) {
                    zzgspVarZzC = zzC(i16);
                    while (i12 < list.size()) {
                        if (!zzgspVarZzC.zzk(list.get(i12))) {
                            return false;
                        }
                    }
                } else {
                    continue;
                }
            } else if (iZzy == 50 && !((zzgrq) zzgtq.zzh(obj, iZzz & 1048575)).isEmpty()) {
                throw null;
            }
            i15++;
            i13 = i10;
            i14 = i11;
        }
        if (!this.zzh) {
            return true;
        }
        this.zzp.zza(obj);
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x02c8  */
    /* JADX WARN: Code duplicated, block: B:127:0x0343  */
    /* JADX WARN: Code duplicated, block: B:130:0x0356  */
    /* JADX WARN: Code duplicated, block: B:133:0x036b  */
    @Override // com.google.android.gms.internal.ads.zzgsp
    public final void zzm(Object obj, zzgpu zzgpuVar) {
        int i10;
        double dZzb;
        float fZzc;
        long jZzf;
        long jZzf2;
        int iZzd;
        long jZzf3;
        int iZzd2;
        boolean zZzz;
        int iZzd3;
        int iZzd4;
        int iZzd5;
        long jZzf4;
        int iZzd6;
        long jZzf5;
        int i11 = 1048575;
        if (this.zzj) {
            if (this.zzh) {
                this.zzp.zza(obj);
                throw null;
            }
            int length = this.zzc.length;
            for (int i12 = 0; i12 < length; i12 += 3) {
                int iZzz = zzz(i12);
                int i13 = this.zzc[i12];
                switch (zzy(iZzz)) {
                    case 0:
                        if (zzS(obj, i12)) {
                            dZzb = zzgtq.zzb(obj, iZzz & 1048575);
                            zzgpuVar.zzf(i13, dZzb);
                        }
                        break;
                    case 1:
                        if (zzS(obj, i12)) {
                            fZzc = zzgtq.zzc(obj, iZzz & 1048575);
                            zzgpuVar.zzo(i13, fZzc);
                        }
                        break;
                    case 2:
                        if (zzS(obj, i12)) {
                            jZzf = zzgtq.zzf(obj, iZzz & 1048575);
                            zzgpuVar.zzt(i13, jZzf);
                        }
                        break;
                    case 3:
                        if (zzS(obj, i12)) {
                            jZzf2 = zzgtq.zzf(obj, iZzz & 1048575);
                            zzgpuVar.zzJ(i13, jZzf2);
                        }
                        break;
                    case 4:
                        if (zzS(obj, i12)) {
                            iZzd = zzgtq.zzd(obj, iZzz & 1048575);
                            zzgpuVar.zzr(i13, iZzd);
                        }
                        break;
                    case 5:
                        if (zzS(obj, i12)) {
                            jZzf3 = zzgtq.zzf(obj, iZzz & 1048575);
                            zzgpuVar.zzm(i13, jZzf3);
                        }
                        break;
                    case 6:
                        if (zzS(obj, i12)) {
                            iZzd2 = zzgtq.zzd(obj, iZzz & 1048575);
                            zzgpuVar.zzk(i13, iZzd2);
                        }
                        break;
                    case 7:
                        if (zzS(obj, i12)) {
                            zZzz = zzgtq.zzz(obj, iZzz & 1048575);
                            zzgpuVar.zzb(i13, zZzz);
                        }
                        break;
                    case 8:
                        if (zzS(obj, i12)) {
                            zzZ(i13, zzgtq.zzh(obj, iZzz & 1048575), zzgpuVar);
                        }
                        break;
                    case 9:
                        if (zzS(obj, i12)) {
                            zzgpuVar.zzv(i13, zzgtq.zzh(obj, iZzz & 1048575), zzC(i12));
                        }
                        break;
                    case 10:
                        if (zzS(obj, i12)) {
                            zzgpuVar.zzd(i13, (zzgpe) zzgtq.zzh(obj, iZzz & 1048575));
                        }
                        break;
                    case 11:
                        if (zzS(obj, i12)) {
                            iZzd3 = zzgtq.zzd(obj, iZzz & 1048575);
                            zzgpuVar.zzH(i13, iZzd3);
                        }
                        break;
                    case 12:
                        if (zzS(obj, i12)) {
                            iZzd4 = zzgtq.zzd(obj, iZzz & 1048575);
                            zzgpuVar.zzi(i13, iZzd4);
                        }
                        break;
                    case 13:
                        if (zzS(obj, i12)) {
                            iZzd5 = zzgtq.zzd(obj, iZzz & 1048575);
                            zzgpuVar.zzw(i13, iZzd5);
                        }
                        break;
                    case 14:
                        if (zzS(obj, i12)) {
                            jZzf4 = zzgtq.zzf(obj, iZzz & 1048575);
                            zzgpuVar.zzy(i13, jZzf4);
                        }
                        break;
                    case 15:
                        if (zzS(obj, i12)) {
                            iZzd6 = zzgtq.zzd(obj, iZzz & 1048575);
                            zzgpuVar.zzA(i13, iZzd6);
                        }
                        break;
                    case 16:
                        if (zzS(obj, i12)) {
                            jZzf5 = zzgtq.zzf(obj, iZzz & 1048575);
                            zzgpuVar.zzC(i13, jZzf5);
                        }
                        break;
                    case 17:
                        if (zzS(obj, i12)) {
                            zzgpuVar.zzq(i13, zzgtq.zzh(obj, iZzz & 1048575), zzC(i12));
                        }
                        break;
                    case 18:
                        zzgsr.zzL(i13, (List) zzgtq.zzh(obj, iZzz & 1048575), zzgpuVar, false);
                        break;
                    case 19:
                        zzgsr.zzP(i13, (List) zzgtq.zzh(obj, iZzz & 1048575), zzgpuVar, false);
                        break;
                    case 20:
                        zzgsr.zzS(i13, (List) zzgtq.zzh(obj, iZzz & 1048575), zzgpuVar, false);
                        break;
                    case 21:
                        zzgsr.zzaa(i13, (List) zzgtq.zzh(obj, iZzz & 1048575), zzgpuVar, false);
                        break;
                    case 22:
                        zzgsr.zzR(i13, (List) zzgtq.zzh(obj, iZzz & 1048575), zzgpuVar, false);
                        break;
                    case 23:
                        zzgsr.zzO(i13, (List) zzgtq.zzh(obj, iZzz & 1048575), zzgpuVar, false);
                        break;
                    case 24:
                        zzgsr.zzN(i13, (List) zzgtq.zzh(obj, iZzz & 1048575), zzgpuVar, false);
                        break;
                    case 25:
                        zzgsr.zzJ(i13, (List) zzgtq.zzh(obj, iZzz & 1048575), zzgpuVar, false);
                        break;
                    case 26:
                        zzgsr.zzY(i13, (List) zzgtq.zzh(obj, iZzz & 1048575), zzgpuVar);
                        break;
                    case 27:
                        zzgsr.zzT(i13, (List) zzgtq.zzh(obj, iZzz & 1048575), zzgpuVar, zzC(i12));
                        break;
                    case 28:
                        zzgsr.zzK(i13, (List) zzgtq.zzh(obj, iZzz & 1048575), zzgpuVar);
                        break;
                    case 29:
                        zzgsr.zzZ(i13, (List) zzgtq.zzh(obj, iZzz & 1048575), zzgpuVar, false);
                        break;
                    case 30:
                        zzgsr.zzM(i13, (List) zzgtq.zzh(obj, iZzz & 1048575), zzgpuVar, false);
                        break;
                    case 31:
                        zzgsr.zzU(i13, (List) zzgtq.zzh(obj, iZzz & 1048575), zzgpuVar, false);
                        break;
                    case 32:
                        zzgsr.zzV(i13, (List) zzgtq.zzh(obj, iZzz & 1048575), zzgpuVar, false);
                        break;
                    case 33:
                        zzgsr.zzW(i13, (List) zzgtq.zzh(obj, iZzz & 1048575), zzgpuVar, false);
                        break;
                    case 34:
                        zzgsr.zzX(i13, (List) zzgtq.zzh(obj, iZzz & 1048575), zzgpuVar, false);
                        break;
                    case 35:
                        zzgsr.zzL(i13, (List) zzgtq.zzh(obj, iZzz & 1048575), zzgpuVar, true);
                        break;
                    case 36:
                        zzgsr.zzP(i13, (List) zzgtq.zzh(obj, iZzz & 1048575), zzgpuVar, true);
                        break;
                    case 37:
                        zzgsr.zzS(i13, (List) zzgtq.zzh(obj, iZzz & 1048575), zzgpuVar, true);
                        break;
                    case 38:
                        zzgsr.zzaa(i13, (List) zzgtq.zzh(obj, iZzz & 1048575), zzgpuVar, true);
                        break;
                    case 39:
                        zzgsr.zzR(i13, (List) zzgtq.zzh(obj, iZzz & 1048575), zzgpuVar, true);
                        break;
                    case 40:
                        zzgsr.zzO(i13, (List) zzgtq.zzh(obj, iZzz & 1048575), zzgpuVar, true);
                        break;
                    case 41:
                        zzgsr.zzN(i13, (List) zzgtq.zzh(obj, iZzz & 1048575), zzgpuVar, true);
                        break;
                    case 42:
                        zzgsr.zzJ(i13, (List) zzgtq.zzh(obj, iZzz & 1048575), zzgpuVar, true);
                        break;
                    case 43:
                        zzgsr.zzZ(i13, (List) zzgtq.zzh(obj, iZzz & 1048575), zzgpuVar, true);
                        break;
                    case 44:
                        zzgsr.zzM(i13, (List) zzgtq.zzh(obj, iZzz & 1048575), zzgpuVar, true);
                        break;
                    case 45:
                        zzgsr.zzU(i13, (List) zzgtq.zzh(obj, iZzz & 1048575), zzgpuVar, true);
                        break;
                    case 46:
                        zzgsr.zzV(i13, (List) zzgtq.zzh(obj, iZzz & 1048575), zzgpuVar, true);
                        break;
                    case 47:
                        zzgsr.zzW(i13, (List) zzgtq.zzh(obj, iZzz & 1048575), zzgpuVar, true);
                        break;
                    case 48:
                        zzgsr.zzX(i13, (List) zzgtq.zzh(obj, iZzz & 1048575), zzgpuVar, true);
                        break;
                    case 49:
                        zzgsr.zzQ(i13, (List) zzgtq.zzh(obj, iZzz & 1048575), zzgpuVar, zzC(i12));
                        break;
                    case 50:
                        zzY(zzgpuVar, i13, zzgtq.zzh(obj, iZzz & 1048575), i12);
                        break;
                    case 51:
                        if (zzW(obj, i13, i12)) {
                            dZzb = zzn(obj, iZzz & 1048575);
                            zzgpuVar.zzf(i13, dZzb);
                        }
                        break;
                    case 52:
                        if (zzW(obj, i13, i12)) {
                            fZzc = zzo(obj, iZzz & 1048575);
                            zzgpuVar.zzo(i13, fZzc);
                        }
                        break;
                    case 53:
                        if (zzW(obj, i13, i12)) {
                            jZzf = zzA(obj, iZzz & 1048575);
                            zzgpuVar.zzt(i13, jZzf);
                        }
                        break;
                    case 54:
                        if (zzW(obj, i13, i12)) {
                            jZzf2 = zzA(obj, iZzz & 1048575);
                            zzgpuVar.zzJ(i13, jZzf2);
                        }
                        break;
                    case 55:
                        if (zzW(obj, i13, i12)) {
                            iZzd = zzq(obj, iZzz & 1048575);
                            zzgpuVar.zzr(i13, iZzd);
                        }
                        break;
                    case 56:
                        if (zzW(obj, i13, i12)) {
                            jZzf3 = zzA(obj, iZzz & 1048575);
                            zzgpuVar.zzm(i13, jZzf3);
                        }
                        break;
                    case 57:
                        if (zzW(obj, i13, i12)) {
                            iZzd2 = zzq(obj, iZzz & 1048575);
                            zzgpuVar.zzk(i13, iZzd2);
                        }
                        break;
                    case 58:
                        if (zzW(obj, i13, i12)) {
                            zZzz = zzX(obj, iZzz & 1048575);
                            zzgpuVar.zzb(i13, zZzz);
                        }
                        break;
                    case 59:
                        if (zzW(obj, i13, i12)) {
                            zzZ(i13, zzgtq.zzh(obj, iZzz & 1048575), zzgpuVar);
                        }
                        break;
                    case 60:
                        if (zzW(obj, i13, i12)) {
                            zzgpuVar.zzv(i13, zzgtq.zzh(obj, iZzz & 1048575), zzC(i12));
                        }
                        break;
                    case 61:
                        if (zzW(obj, i13, i12)) {
                            zzgpuVar.zzd(i13, (zzgpe) zzgtq.zzh(obj, iZzz & 1048575));
                        }
                        break;
                    case 62:
                        if (zzW(obj, i13, i12)) {
                            iZzd3 = zzq(obj, iZzz & 1048575);
                            zzgpuVar.zzH(i13, iZzd3);
                        }
                        break;
                    case 63:
                        if (zzW(obj, i13, i12)) {
                            iZzd4 = zzq(obj, iZzz & 1048575);
                            zzgpuVar.zzi(i13, iZzd4);
                        }
                        break;
                    case 64:
                        if (zzW(obj, i13, i12)) {
                            iZzd5 = zzq(obj, iZzz & 1048575);
                            zzgpuVar.zzw(i13, iZzd5);
                        }
                        break;
                    case 65:
                        if (zzW(obj, i13, i12)) {
                            jZzf4 = zzA(obj, iZzz & 1048575);
                            zzgpuVar.zzy(i13, jZzf4);
                        }
                        break;
                    case 66:
                        if (zzW(obj, i13, i12)) {
                            iZzd6 = zzq(obj, iZzz & 1048575);
                            zzgpuVar.zzA(i13, iZzd6);
                        }
                        break;
                    case 67:
                        if (zzW(obj, i13, i12)) {
                            jZzf5 = zzA(obj, iZzz & 1048575);
                            zzgpuVar.zzC(i13, jZzf5);
                        }
                        break;
                    case 68:
                        if (zzW(obj, i13, i12)) {
                            zzgpuVar.zzq(i13, zzgtq.zzh(obj, iZzz & 1048575), zzC(i12));
                        }
                        break;
                }
            }
        } else {
            if (this.zzh) {
                this.zzp.zza(obj);
                throw null;
            }
            int length2 = this.zzc.length;
            Unsafe unsafe = zzb;
            int i14 = 0;
            int i15 = 1048575;
            int i16 = 0;
            while (i14 < length2) {
                int iZzz2 = zzz(i14);
                int[] iArr = this.zzc;
                int i17 = iArr[i14];
                int iZzy = zzy(iZzz2);
                if (iZzy <= 17) {
                    int i18 = iArr[i14 + 2];
                    int i19 = i18 & i11;
                    if (i19 != i15) {
                        i16 = unsafe.getInt(obj, i19);
                        i15 = i19;
                    }
                    i10 = 1 << (i18 >>> 20);
                } else {
                    i10 = 0;
                }
                long j10 = iZzz2 & i11;
                switch (iZzy) {
                    case 0:
                        if ((i16 & i10) != 0) {
                            zzgpuVar.zzf(i17, zzgtq.zzb(obj, j10));
                        }
                        i14 += 3;
                        i11 = 1048575;
                        break;
                    case 1:
                        if ((i16 & i10) != 0) {
                            zzgpuVar.zzo(i17, zzgtq.zzc(obj, j10));
                        }
                        i14 += 3;
                        i11 = 1048575;
                        break;
                    case 2:
                        if ((i16 & i10) != 0) {
                            zzgpuVar.zzt(i17, unsafe.getLong(obj, j10));
                        }
                        i14 += 3;
                        i11 = 1048575;
                        break;
                    case 3:
                        if ((i16 & i10) != 0) {
                            zzgpuVar.zzJ(i17, unsafe.getLong(obj, j10));
                        }
                        i14 += 3;
                        i11 = 1048575;
                        break;
                    case 4:
                        if ((i16 & i10) != 0) {
                            zzgpuVar.zzr(i17, unsafe.getInt(obj, j10));
                        }
                        i14 += 3;
                        i11 = 1048575;
                        break;
                    case 5:
                        if ((i16 & i10) != 0) {
                            zzgpuVar.zzm(i17, unsafe.getLong(obj, j10));
                        }
                        i14 += 3;
                        i11 = 1048575;
                        break;
                    case 6:
                        if ((i16 & i10) != 0) {
                            zzgpuVar.zzk(i17, unsafe.getInt(obj, j10));
                        }
                        i14 += 3;
                        i11 = 1048575;
                        break;
                    case 7:
                        if ((i16 & i10) != 0) {
                            zzgpuVar.zzb(i17, zzgtq.zzz(obj, j10));
                        }
                        i14 += 3;
                        i11 = 1048575;
                        break;
                    case 8:
                        if ((i16 & i10) != 0) {
                            zzZ(i17, unsafe.getObject(obj, j10), zzgpuVar);
                        }
                        i14 += 3;
                        i11 = 1048575;
                        break;
                    case 9:
                        if ((i16 & i10) != 0) {
                            zzgpuVar.zzv(i17, unsafe.getObject(obj, j10), zzC(i14));
                        }
                        i14 += 3;
                        i11 = 1048575;
                        break;
                    case 10:
                        if ((i16 & i10) != 0) {
                            zzgpuVar.zzd(i17, (zzgpe) unsafe.getObject(obj, j10));
                        }
                        i14 += 3;
                        i11 = 1048575;
                        break;
                    case 11:
                        if ((i16 & i10) != 0) {
                            zzgpuVar.zzH(i17, unsafe.getInt(obj, j10));
                        }
                        i14 += 3;
                        i11 = 1048575;
                        break;
                    case 12:
                        if ((i16 & i10) != 0) {
                            zzgpuVar.zzi(i17, unsafe.getInt(obj, j10));
                        }
                        i14 += 3;
                        i11 = 1048575;
                        break;
                    case 13:
                        if ((i16 & i10) != 0) {
                            zzgpuVar.zzw(i17, unsafe.getInt(obj, j10));
                        }
                        i14 += 3;
                        i11 = 1048575;
                        break;
                    case 14:
                        if ((i16 & i10) != 0) {
                            zzgpuVar.zzy(i17, unsafe.getLong(obj, j10));
                        }
                        i14 += 3;
                        i11 = 1048575;
                        break;
                    case 15:
                        if ((i16 & i10) != 0) {
                            zzgpuVar.zzA(i17, unsafe.getInt(obj, j10));
                        }
                        i14 += 3;
                        i11 = 1048575;
                        break;
                    case 16:
                        if ((i16 & i10) != 0) {
                            zzgpuVar.zzC(i17, unsafe.getLong(obj, j10));
                        }
                        i14 += 3;
                        i11 = 1048575;
                        break;
                    case 17:
                        if ((i16 & i10) != 0) {
                            zzgpuVar.zzq(i17, unsafe.getObject(obj, j10), zzC(i14));
                        }
                        i14 += 3;
                        i11 = 1048575;
                        break;
                    case 18:
                        zzgsr.zzL(this.zzc[i14], (List) unsafe.getObject(obj, j10), zzgpuVar, false);
                        i14 += 3;
                        i11 = 1048575;
                        break;
                    case 19:
                        zzgsr.zzP(this.zzc[i14], (List) unsafe.getObject(obj, j10), zzgpuVar, false);
                        i14 += 3;
                        i11 = 1048575;
                        break;
                    case 20:
                        zzgsr.zzS(this.zzc[i14], (List) unsafe.getObject(obj, j10), zzgpuVar, false);
                        i14 += 3;
                        i11 = 1048575;
                        break;
                    case 21:
                        zzgsr.zzaa(this.zzc[i14], (List) unsafe.getObject(obj, j10), zzgpuVar, false);
                        i14 += 3;
                        i11 = 1048575;
                        break;
                    case 22:
                        zzgsr.zzR(this.zzc[i14], (List) unsafe.getObject(obj, j10), zzgpuVar, false);
                        i14 += 3;
                        i11 = 1048575;
                        break;
                    case 23:
                        zzgsr.zzO(this.zzc[i14], (List) unsafe.getObject(obj, j10), zzgpuVar, false);
                        i14 += 3;
                        i11 = 1048575;
                        break;
                    case 24:
                        zzgsr.zzN(this.zzc[i14], (List) unsafe.getObject(obj, j10), zzgpuVar, false);
                        i14 += 3;
                        i11 = 1048575;
                        break;
                    case 25:
                        zzgsr.zzJ(this.zzc[i14], (List) unsafe.getObject(obj, j10), zzgpuVar, false);
                        i14 += 3;
                        i11 = 1048575;
                        break;
                    case 26:
                        zzgsr.zzY(this.zzc[i14], (List) unsafe.getObject(obj, j10), zzgpuVar);
                        break;
                    case 27:
                        zzgsr.zzT(this.zzc[i14], (List) unsafe.getObject(obj, j10), zzgpuVar, zzC(i14));
                        break;
                    case 28:
                        zzgsr.zzK(this.zzc[i14], (List) unsafe.getObject(obj, j10), zzgpuVar);
                        break;
                    case 29:
                        zzgsr.zzZ(this.zzc[i14], (List) unsafe.getObject(obj, j10), zzgpuVar, false);
                        break;
                    case 30:
                        zzgsr.zzM(this.zzc[i14], (List) unsafe.getObject(obj, j10), zzgpuVar, false);
                        break;
                    case 31:
                        zzgsr.zzU(this.zzc[i14], (List) unsafe.getObject(obj, j10), zzgpuVar, false);
                        break;
                    case 32:
                        zzgsr.zzV(this.zzc[i14], (List) unsafe.getObject(obj, j10), zzgpuVar, false);
                        break;
                    case 33:
                        zzgsr.zzW(this.zzc[i14], (List) unsafe.getObject(obj, j10), zzgpuVar, false);
                        break;
                    case 34:
                        zzgsr.zzX(this.zzc[i14], (List) unsafe.getObject(obj, j10), zzgpuVar, false);
                        break;
                    case 35:
                        zzgsr.zzL(this.zzc[i14], (List) unsafe.getObject(obj, j10), zzgpuVar, true);
                        break;
                    case 36:
                        zzgsr.zzP(this.zzc[i14], (List) unsafe.getObject(obj, j10), zzgpuVar, true);
                        break;
                    case 37:
                        zzgsr.zzS(this.zzc[i14], (List) unsafe.getObject(obj, j10), zzgpuVar, true);
                        break;
                    case 38:
                        zzgsr.zzaa(this.zzc[i14], (List) unsafe.getObject(obj, j10), zzgpuVar, true);
                        break;
                    case 39:
                        zzgsr.zzR(this.zzc[i14], (List) unsafe.getObject(obj, j10), zzgpuVar, true);
                        break;
                    case 40:
                        zzgsr.zzO(this.zzc[i14], (List) unsafe.getObject(obj, j10), zzgpuVar, true);
                        break;
                    case 41:
                        zzgsr.zzN(this.zzc[i14], (List) unsafe.getObject(obj, j10), zzgpuVar, true);
                        break;
                    case 42:
                        zzgsr.zzJ(this.zzc[i14], (List) unsafe.getObject(obj, j10), zzgpuVar, true);
                        break;
                    case 43:
                        zzgsr.zzZ(this.zzc[i14], (List) unsafe.getObject(obj, j10), zzgpuVar, true);
                        break;
                    case 44:
                        zzgsr.zzM(this.zzc[i14], (List) unsafe.getObject(obj, j10), zzgpuVar, true);
                        break;
                    case 45:
                        zzgsr.zzU(this.zzc[i14], (List) unsafe.getObject(obj, j10), zzgpuVar, true);
                        break;
                    case 46:
                        zzgsr.zzV(this.zzc[i14], (List) unsafe.getObject(obj, j10), zzgpuVar, true);
                        break;
                    case 47:
                        zzgsr.zzW(this.zzc[i14], (List) unsafe.getObject(obj, j10), zzgpuVar, true);
                        break;
                    case 48:
                        zzgsr.zzX(this.zzc[i14], (List) unsafe.getObject(obj, j10), zzgpuVar, true);
                        break;
                    case 49:
                        zzgsr.zzQ(this.zzc[i14], (List) unsafe.getObject(obj, j10), zzgpuVar, zzC(i14));
                        break;
                    case 50:
                        zzY(zzgpuVar, i17, unsafe.getObject(obj, j10), i14);
                        break;
                    case 51:
                        if (zzW(obj, i17, i14)) {
                            zzgpuVar.zzf(i17, zzn(obj, j10));
                        }
                        break;
                    case 52:
                        if (zzW(obj, i17, i14)) {
                            zzgpuVar.zzo(i17, zzo(obj, j10));
                        }
                        break;
                    case 53:
                        if (zzW(obj, i17, i14)) {
                            zzgpuVar.zzt(i17, zzA(obj, j10));
                        }
                        break;
                    case 54:
                        if (zzW(obj, i17, i14)) {
                            zzgpuVar.zzJ(i17, zzA(obj, j10));
                        }
                        break;
                    case 55:
                        if (zzW(obj, i17, i14)) {
                            zzgpuVar.zzr(i17, zzq(obj, j10));
                        }
                        break;
                    case 56:
                        if (zzW(obj, i17, i14)) {
                            zzgpuVar.zzm(i17, zzA(obj, j10));
                        }
                        break;
                    case 57:
                        if (zzW(obj, i17, i14)) {
                            zzgpuVar.zzk(i17, zzq(obj, j10));
                        }
                        break;
                    case 58:
                        if (zzW(obj, i17, i14)) {
                            zzgpuVar.zzb(i17, zzX(obj, j10));
                        }
                        break;
                    case 59:
                        if (zzW(obj, i17, i14)) {
                            zzZ(i17, unsafe.getObject(obj, j10), zzgpuVar);
                        }
                        break;
                    case 60:
                        if (zzW(obj, i17, i14)) {
                            zzgpuVar.zzv(i17, unsafe.getObject(obj, j10), zzC(i14));
                        }
                        break;
                    case 61:
                        if (zzW(obj, i17, i14)) {
                            zzgpuVar.zzd(i17, (zzgpe) unsafe.getObject(obj, j10));
                        }
                        break;
                    case 62:
                        if (zzW(obj, i17, i14)) {
                            zzgpuVar.zzH(i17, zzq(obj, j10));
                        }
                        break;
                    case 63:
                        if (zzW(obj, i17, i14)) {
                            zzgpuVar.zzi(i17, zzq(obj, j10));
                        }
                        break;
                    case 64:
                        if (zzW(obj, i17, i14)) {
                            zzgpuVar.zzw(i17, zzq(obj, j10));
                        }
                        break;
                    case 65:
                        if (zzW(obj, i17, i14)) {
                            zzgpuVar.zzy(i17, zzA(obj, j10));
                        }
                        break;
                    case 66:
                        if (zzW(obj, i17, i14)) {
                            zzgpuVar.zzA(i17, zzq(obj, j10));
                        }
                        break;
                    case 67:
                        if (zzW(obj, i17, i14)) {
                            zzgpuVar.zzC(i17, zzA(obj, j10));
                        }
                        break;
                    case 68:
                        if (zzW(obj, i17, i14)) {
                            zzgpuVar.zzq(i17, unsafe.getObject(obj, j10), zzC(i14));
                        }
                        break;
                }
                i14 += 3;
                i11 = 1048575;
            }
        }
        zzgtg zzgtgVar = this.zzo;
        zzgtgVar.zzr(zzgtgVar.zzd(obj), zzgpuVar);
    }
}
