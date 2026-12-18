package com.google.android.gms.internal.measurement;

import a.a;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.FunctionEval;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.List;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes2.dex */
final class zzml<T> implements zzmt<T> {
    private static final int[] zza = new int[0];
    private static final Unsafe zzb = zznu.zzg();
    private final int[] zzc;
    private final Object[] zzd;
    private final int zze;
    private final int zzf;
    private final zzmi zzg;
    private final boolean zzh;
    private final boolean zzi;
    private final int[] zzj;
    private final int zzk;
    private final int zzl;
    private final zzlw zzm;
    private final zznk zzn;
    private final zzko zzo;
    private final zzmn zzp;
    private final zzmd zzq;

    private zzml(int[] iArr, Object[] objArr, int i10, int i11, zzmi zzmiVar, boolean z10, boolean z11, int[] iArr2, int i12, int i13, zzmn zzmnVar, zzlw zzlwVar, zznk zznkVar, zzko zzkoVar, zzmd zzmdVar) {
        this.zzc = iArr;
        this.zzd = objArr;
        this.zze = i10;
        this.zzf = i11;
        this.zzi = z10;
        boolean z12 = false;
        if (zzkoVar != null && zzkoVar.zzc(zzmiVar)) {
            z12 = true;
        }
        this.zzh = z12;
        this.zzj = iArr2;
        this.zzk = i12;
        this.zzl = i13;
        this.zzp = zzmnVar;
        this.zzm = zzlwVar;
        this.zzn = zznkVar;
        this.zzo = zzkoVar;
        this.zzg = zzmiVar;
        this.zzq = zzmdVar;
    }

    private final zzlf zzA(int i10) {
        int i11 = i10 / 3;
        return (zzlf) this.zzd[i11 + i11 + 1];
    }

    private final zzmt zzB(int i10) {
        int i11 = i10 / 3;
        int i12 = i11 + i11;
        zzmt zzmtVar = (zzmt) this.zzd[i12];
        if (zzmtVar != null) {
            return zzmtVar;
        }
        zzmt zzmtVarZzb = zzmq.zza().zzb((Class) this.zzd[i12 + 1]);
        this.zzd[i12] = zzmtVarZzb;
        return zzmtVarZzb;
    }

    private final Object zzC(int i10) {
        int i11 = i10 / 3;
        return this.zzd[i11 + i11];
    }

    private final Object zzD(Object obj, int i10) {
        zzmt zzmtVarZzB = zzB(i10);
        int iZzy = zzy(i10) & 1048575;
        if (!zzP(obj, i10)) {
            return zzmtVarZzB.zze();
        }
        Object object = zzb.getObject(obj, iZzy);
        if (zzS(object)) {
            return object;
        }
        Object objZze = zzmtVarZzB.zze();
        if (object != null) {
            zzmtVarZzB.zzg(objZze, object);
        }
        return objZze;
    }

    private final Object zzE(Object obj, int i10, int i11) {
        zzmt zzmtVarZzB = zzB(i11);
        if (!zzT(obj, i10, i11)) {
            return zzmtVarZzB.zze();
        }
        Object object = zzb.getObject(obj, zzy(i11) & 1048575);
        if (zzS(object)) {
            return object;
        }
        Object objZze = zzmtVarZzB.zze();
        if (object != null) {
            zzmtVarZzB.zzg(objZze, object);
        }
        return objZze;
    }

    private static Field zzF(Class cls, String str) {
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
            StringBuilder sbL = a.l("Field ", str, " for ", name, " not found. Known fields are ");
            sbL.append(string);
            throw new RuntimeException(sbL.toString());
        }
    }

    private static void zzG(Object obj) {
        if (!zzS(obj)) {
            throw new IllegalArgumentException("Mutating immutable message: ".concat(String.valueOf(obj)));
        }
    }

    private final void zzH(Object obj, Object obj2, int i10) {
        if (zzP(obj2, i10)) {
            int iZzy = zzy(i10) & 1048575;
            Unsafe unsafe = zzb;
            long j10 = iZzy;
            Object object = unsafe.getObject(obj2, j10);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + this.zzc[i10] + " is present but null: " + obj2.toString());
            }
            zzmt zzmtVarZzB = zzB(i10);
            if (!zzP(obj, i10)) {
                if (zzS(object)) {
                    Object objZze = zzmtVarZzB.zze();
                    zzmtVarZzB.zzg(objZze, object);
                    unsafe.putObject(obj, j10, objZze);
                } else {
                    unsafe.putObject(obj, j10, object);
                }
                zzJ(obj, i10);
                return;
            }
            Object object2 = unsafe.getObject(obj, j10);
            if (!zzS(object2)) {
                Object objZze2 = zzmtVarZzB.zze();
                zzmtVarZzB.zzg(objZze2, object2);
                unsafe.putObject(obj, j10, objZze2);
                object2 = objZze2;
            }
            zzmtVarZzB.zzg(object2, object);
        }
    }

    private final void zzI(Object obj, Object obj2, int i10) {
        int i11 = this.zzc[i10];
        if (zzT(obj2, i11, i10)) {
            int iZzy = zzy(i10) & 1048575;
            Unsafe unsafe = zzb;
            long j10 = iZzy;
            Object object = unsafe.getObject(obj2, j10);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + this.zzc[i10] + " is present but null: " + obj2.toString());
            }
            zzmt zzmtVarZzB = zzB(i10);
            if (!zzT(obj, i11, i10)) {
                if (zzS(object)) {
                    Object objZze = zzmtVarZzB.zze();
                    zzmtVarZzB.zzg(objZze, object);
                    unsafe.putObject(obj, j10, objZze);
                } else {
                    unsafe.putObject(obj, j10, object);
                }
                zzK(obj, i11, i10);
                return;
            }
            Object object2 = unsafe.getObject(obj, j10);
            if (!zzS(object2)) {
                Object objZze2 = zzmtVarZzB.zze();
                zzmtVarZzB.zzg(objZze2, object2);
                unsafe.putObject(obj, j10, objZze2);
                object2 = objZze2;
            }
            zzmtVarZzB.zzg(object2, object);
        }
    }

    private final void zzJ(Object obj, int i10) {
        int iZzv = zzv(i10);
        long j10 = 1048575 & iZzv;
        if (j10 == 1048575) {
            return;
        }
        zznu.zzq(obj, j10, (1 << (iZzv >>> 20)) | zznu.zzc(obj, j10));
    }

    private final void zzK(Object obj, int i10, int i11) {
        zznu.zzq(obj, zzv(i11) & 1048575, i10);
    }

    private final void zzL(Object obj, int i10, Object obj2) {
        zzb.putObject(obj, zzy(i10) & 1048575, obj2);
        zzJ(obj, i10);
    }

    private final void zzM(Object obj, int i10, int i11, Object obj2) {
        zzb.putObject(obj, zzy(i11) & 1048575, obj2);
        zzK(obj, i10, i11);
    }

    private final void zzN(zzoc zzocVar, int i10, Object obj, int i11) {
        if (obj == null) {
            return;
        }
        throw null;
    }

    private final boolean zzO(Object obj, Object obj2, int i10) {
        return zzP(obj, i10) == zzP(obj2, i10);
    }

    private final boolean zzP(Object obj, int i10) {
        int iZzv = zzv(i10);
        long j10 = iZzv & 1048575;
        if (j10 != 1048575) {
            return (zznu.zzc(obj, j10) & (1 << (iZzv >>> 20))) != 0;
        }
        int iZzy = zzy(i10);
        long j11 = iZzy & 1048575;
        switch (zzx(iZzy)) {
            case 0:
                return Double.doubleToRawLongBits(zznu.zza(obj, j11)) != 0;
            case 1:
                return Float.floatToRawIntBits(zznu.zzb(obj, j11)) != 0;
            case 2:
                return zznu.zzd(obj, j11) != 0;
            case 3:
                return zznu.zzd(obj, j11) != 0;
            case 4:
                return zznu.zzc(obj, j11) != 0;
            case 5:
                return zznu.zzd(obj, j11) != 0;
            case 6:
                return zznu.zzc(obj, j11) != 0;
            case 7:
                return zznu.zzw(obj, j11);
            case 8:
                Object objZzf = zznu.zzf(obj, j11);
                if (objZzf instanceof String) {
                    return !((String) objZzf).isEmpty();
                }
                if (objZzf instanceof zzka) {
                    return !zzka.zzb.equals(objZzf);
                }
                throw new IllegalArgumentException();
            case 9:
                return zznu.zzf(obj, j11) != null;
            case 10:
                return !zzka.zzb.equals(zznu.zzf(obj, j11));
            case 11:
                return zznu.zzc(obj, j11) != 0;
            case 12:
                return zznu.zzc(obj, j11) != 0;
            case 13:
                return zznu.zzc(obj, j11) != 0;
            case 14:
                return zznu.zzd(obj, j11) != 0;
            case 15:
                return zznu.zzc(obj, j11) != 0;
            case 16:
                return zznu.zzd(obj, j11) != 0;
            case 17:
                return zznu.zzf(obj, j11) != null;
            default:
                throw new IllegalArgumentException();
        }
    }

    private final boolean zzQ(Object obj, int i10, int i11, int i12, int i13) {
        if (i11 == 1048575) {
            return zzP(obj, i10);
        }
        return (i12 & i13) != 0;
    }

    private static boolean zzR(Object obj, int i10, zzmt zzmtVar) {
        return zzmtVar.zzk(zznu.zzf(obj, i10 & 1048575));
    }

    private static boolean zzS(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof zzlb) {
            return ((zzlb) obj).zzbR();
        }
        return true;
    }

    private final boolean zzT(Object obj, int i10, int i11) {
        return zznu.zzc(obj, (long) (zzv(i11) & 1048575)) == i10;
    }

    private static boolean zzU(Object obj, long j10) {
        return ((Boolean) zznu.zzf(obj, j10)).booleanValue();
    }

    private static final void zzV(int i10, Object obj, zzoc zzocVar) {
        if (obj instanceof String) {
            zzocVar.zzF(i10, (String) obj);
        } else {
            zzocVar.zzd(i10, (zzka) obj);
        }
    }

    public static zznl zzd(Object obj) {
        zzlb zzlbVar = (zzlb) obj;
        zznl zznlVar = zzlbVar.zzc;
        if (zznlVar != zznl.zzc()) {
            return zznlVar;
        }
        zznl zznlVarZzf = zznl.zzf();
        zzlbVar.zzc = zznlVarZzf;
        return zznlVarZzf;
    }

    /* JADX WARN: Code duplicated, block: B:124:0x026c  */
    /* JADX WARN: Code duplicated, block: B:125:0x026f  */
    /* JADX WARN: Code duplicated, block: B:128:0x0284  */
    /* JADX WARN: Code duplicated, block: B:129:0x0287  */
    /* JADX WARN: Code duplicated, block: B:178:0x036e  */
    public static zzml zzl(Class cls, zzmf zzmfVar, zzmn zzmnVar, zzlw zzlwVar, zznk zznkVar, zzko zzkoVar, zzmd zzmdVar) {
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
        Field fieldZzF;
        char cCharAt9;
        int i28;
        int i29;
        int i30;
        int i31;
        Object obj;
        Field fieldZzF2;
        int i32;
        Object obj2;
        Field fieldZzF3;
        int i33;
        char cCharAt10;
        int i34;
        char cCharAt11;
        int i35;
        char cCharAt12;
        int i36;
        char cCharAt13;
        if (!(zzmfVar instanceof zzms)) {
            throw null;
        }
        zzms zzmsVar = (zzms) zzmfVar;
        int iZzc = zzmsVar.zzc();
        String strZzd = zzmsVar.zzd();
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
        Object[] objArrZze = zzmsVar.zze();
        Class<?> cls2 = zzmsVar.zza().getClass();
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
                return new zzml(iArr3, objArr, i11, i14, zzmsVar.zza(), z10, false, iArr, i13, i70, zzmnVar, zzlwVar, zznkVar, zzkoVar, zzmdVar);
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
                        fieldZzF2 = (Field) obj;
                    } else {
                        fieldZzF2 = zzF(cls2, (String) obj);
                        objArrZze[i31] = fieldZzF2;
                    }
                    iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldZzF2);
                    i32 = i31 + 1;
                    obj2 = objArrZze[i32];
                    if (obj2 instanceof Field) {
                        fieldZzF3 = (Field) obj2;
                    } else {
                        fieldZzF3 = zzF(cls2, (String) obj2);
                        objArrZze[i32] = fieldZzF3;
                    }
                    iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldZzF3);
                    objArrZze = objArrZze;
                    i26 = i91;
                    i27 = 0;
                }
                i12 = i30;
                i31 = iCharAt12 + iCharAt12;
                obj = objArrZze[i31];
                if (obj instanceof Field) {
                    fieldZzF2 = (Field) obj;
                } else {
                    fieldZzF2 = zzF(cls2, (String) obj);
                    objArrZze[i31] = fieldZzF2;
                }
                iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldZzF2);
                i32 = i31 + 1;
                obj2 = objArrZze[i32];
                if (obj2 instanceof Field) {
                    fieldZzF3 = (Field) obj2;
                } else {
                    fieldZzF3 = zzF(cls2, (String) obj2);
                    objArrZze[i32] = fieldZzF3;
                }
                iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldZzF3);
                objArrZze = objArrZze;
                i26 = i91;
                i27 = 0;
            } else {
                i25 = i11;
                int i94 = i12 + 1;
                Field fieldZzF4 = zzF(cls2, (String) objArrZze[i12]);
                if (i84 == 9 || i84 == 17) {
                    int i95 = i74 / 3;
                    objArr[i95 + i95 + 1] = fieldZzF4.getType();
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
                        iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldZzF4);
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
                                fieldZzF = (Field) obj3;
                            } else {
                                fieldZzF = zzF(cls2, (String) obj3);
                                objArrZze[i105] = fieldZzF;
                            }
                            i27 = iCharAt13 % 32;
                            iObjectFieldOffset4 = (int) unsafe.objectFieldOffset(fieldZzF);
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
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldZzF4);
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
            i14 = i85;
            iZzc = i23;
            i11 = i25;
            i38 = 55296;
        }
    }

    private static double zzm(Object obj, long j10) {
        return ((Double) zznu.zzf(obj, j10)).doubleValue();
    }

    private static float zzn(Object obj, long j10) {
        return ((Float) zznu.zzf(obj, j10)).floatValue();
    }

    /* JADX WARN: Code duplicated, block: B:118:0x0247 A[PHI: r3
  0x0247: PHI (r3v111 int) = 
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
 binds: [B:117:0x0245, B:114:0x0238, B:111:0x022b, B:108:0x021e, B:105:0x0211, B:102:0x0204, B:99:0x01f7, B:96:0x01ea, B:93:0x01da, B:90:0x01cc, B:87:0x01be, B:84:0x01b0, B:81:0x01a2, B:78:0x0194] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:159:0x0355  */
    /* JADX WARN: Code duplicated, block: B:178:0x03a2  */
    /* JADX WARN: Code duplicated, block: B:17:0x0048  */
    /* JADX WARN: Code duplicated, block: B:185:0x03ba  */
    /* JADX WARN: Code duplicated, block: B:52:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:61:0x011b  */
    /* JADX WARN: Code duplicated, block: B:68:0x0138  */
    /* JADX WARN: Code duplicated, block: B:71:0x0153  */
    /* JADX WARN: Code duplicated, block: B:74:0x0163  */
    private final int zzo(Object obj) {
        int i10;
        int iZzx;
        int iZzw;
        Object object;
        int i11;
        int iZzx2;
        int iZzx3;
        int iZzp;
        int iZzg;
        int iZzh;
        int iZzx4;
        Object object2;
        int i12;
        Unsafe unsafe = zzb;
        int i13 = 1048575;
        int i14 = 0;
        int i15 = 0;
        int i16 = 1048575;
        int i17 = 0;
        while (i14 < this.zzc.length) {
            int iZzy = zzy(i14);
            int[] iArr = this.zzc;
            int i18 = iArr[i14];
            int iZzx5 = zzx(iZzy);
            if (iZzx5 <= 17) {
                int i19 = iArr[i14 + 2];
                int i20 = i19 & i13;
                int i21 = i19 >>> 20;
                if (i20 != i16) {
                    i17 = unsafe.getInt(obj, i20);
                    i16 = i20;
                }
                i10 = 1 << i21;
            } else {
                i10 = 0;
            }
            long j10 = i13 & iZzy;
            switch (iZzx5) {
                case 0:
                    if ((i17 & i10) != 0) {
                        iZzg = zzki.zzx(i18 << 3) + 8;
                        i15 += iZzg;
                    }
                    break;
                case 1:
                    if ((i17 & i10) != 0) {
                        iZzg = zzki.zzx(i18 << 3) + 4;
                        i15 += iZzg;
                    }
                    break;
                case 2:
                    if ((i17 & i10) != 0) {
                        int iZzy2 = zzki.zzy(unsafe.getLong(obj, j10));
                        iZzx = zzki.zzx(i18 << 3);
                        iZzw = iZzy2;
                        i15 = iZzx + iZzw + i15;
                    }
                    break;
                case 3:
                    if ((i17 & i10) != 0) {
                        int iZzy3 = zzki.zzy(unsafe.getLong(obj, j10));
                        iZzx = zzki.zzx(i18 << 3);
                        iZzw = iZzy3;
                        i15 = iZzx + iZzw + i15;
                    }
                    break;
                case 4:
                    if ((i17 & i10) != 0) {
                        i11 = i18 << 3;
                        iZzw = zzki.zzu(unsafe.getInt(obj, j10));
                        iZzx = zzki.zzx(i11);
                        i15 = iZzx + iZzw + i15;
                    }
                    break;
                case 5:
                    if ((i17 & i10) != 0) {
                        iZzg = zzki.zzx(i18 << 3) + 8;
                        i15 += iZzg;
                    }
                    break;
                case 6:
                    if ((i17 & i10) != 0) {
                        iZzg = zzki.zzx(i18 << 3) + 4;
                        i15 += iZzg;
                    }
                    break;
                case 7:
                    if ((i17 & i10) != 0) {
                        iZzg = zzki.zzx(i18 << 3) + 1;
                        i15 += iZzg;
                    }
                    break;
                case 8:
                    if ((i17 & i10) != 0) {
                        object = unsafe.getObject(obj, j10);
                        if (!(object instanceof zzka)) {
                            i11 = i18 << 3;
                            iZzw = zzki.zzw((String) object);
                            iZzx = zzki.zzx(i11);
                            i15 = iZzx + iZzw + i15;
                        }
                        int i22 = zzki.zzb;
                        int iZzd = ((zzka) object).zzd();
                        iZzx2 = iZzd + zzki.zzx(iZzd);
                        iZzx3 = zzki.zzx(i18 << 3);
                        iZzg = iZzx2 + iZzx3;
                        i15 += iZzg;
                        break;
                    }
                    break;
                case 9:
                    if ((i17 & i10) != 0) {
                        iZzg = zzmv.zzn(i18, unsafe.getObject(obj, j10), zzB(i14));
                        i15 += iZzg;
                    }
                    break;
                case 10:
                    if ((i17 & i10) != 0) {
                        object = unsafe.getObject(obj, j10);
                        int i23 = zzki.zzb;
                        int iZzd2 = ((zzka) object).zzd();
                        iZzx2 = iZzd2 + zzki.zzx(iZzd2);
                        iZzx3 = zzki.zzx(i18 << 3);
                        iZzg = iZzx2 + iZzx3;
                        i15 += iZzg;
                    }
                    break;
                case 11:
                    if ((i17 & i10) != 0) {
                        i11 = i18 << 3;
                        iZzw = zzki.zzx(unsafe.getInt(obj, j10));
                        iZzx = zzki.zzx(i11);
                        i15 = iZzx + iZzw + i15;
                    }
                    break;
                case 12:
                    if ((i17 & i10) != 0) {
                        i11 = i18 << 3;
                        iZzw = zzki.zzu(unsafe.getInt(obj, j10));
                        iZzx = zzki.zzx(i11);
                        i15 = iZzx + iZzw + i15;
                    }
                    break;
                case 13:
                    if ((i17 & i10) != 0) {
                        iZzg = zzki.zzx(i18 << 3) + 4;
                        i15 += iZzg;
                    }
                    break;
                case 14:
                    if ((i17 & i10) != 0) {
                        iZzg = zzki.zzx(i18 << 3) + 8;
                        i15 += iZzg;
                    }
                    break;
                case 15:
                    if ((i17 & i10) != 0) {
                        iZzp = unsafe.getInt(obj, j10);
                        iZzg = zzki.zzx((iZzp >> 31) ^ (iZzp + iZzp)) + zzki.zzx(i18 << 3);
                        i15 += iZzg;
                    }
                    break;
                case 16:
                    if ((i10 & i17) != 0) {
                        long j11 = unsafe.getLong(obj, j10);
                        iZzx2 = zzki.zzx(i18 << 3);
                        iZzx3 = zzki.zzy((j11 >> 63) ^ (j11 + j11));
                        iZzg = iZzx2 + iZzx3;
                        i15 += iZzg;
                    }
                    break;
                case 17:
                    if ((i17 & i10) != 0) {
                        iZzg = zzki.zzt(i18, (zzmi) unsafe.getObject(obj, j10), zzB(i14));
                        i15 += iZzg;
                    }
                    break;
                case 18:
                case 23:
                case 32:
                    iZzg = zzmv.zzg(i18, (List) unsafe.getObject(obj, j10), false);
                    i15 += iZzg;
                    break;
                case 19:
                case 24:
                case 31:
                    iZzg = zzmv.zze(i18, (List) unsafe.getObject(obj, j10), false);
                    i15 += iZzg;
                    break;
                case 20:
                    iZzg = zzmv.zzl(i18, (List) unsafe.getObject(obj, j10), false);
                    i15 += iZzg;
                    break;
                case 21:
                    iZzg = zzmv.zzw(i18, (List) unsafe.getObject(obj, j10), false);
                    i15 += iZzg;
                    break;
                case 22:
                    iZzg = zzmv.zzj(i18, (List) unsafe.getObject(obj, j10), false);
                    i15 += iZzg;
                    break;
                case 25:
                    iZzg = zzmv.zza(i18, (List) unsafe.getObject(obj, j10), false);
                    i15 += iZzg;
                    break;
                case 26:
                    iZzg = zzmv.zzt(i18, (List) unsafe.getObject(obj, j10));
                    i15 += iZzg;
                    break;
                case 27:
                    iZzg = zzmv.zzo(i18, (List) unsafe.getObject(obj, j10), zzB(i14));
                    i15 += iZzg;
                    break;
                case 28:
                    iZzg = zzmv.zzb(i18, (List) unsafe.getObject(obj, j10));
                    i15 += iZzg;
                    break;
                case 29:
                    iZzg = zzmv.zzu(i18, (List) unsafe.getObject(obj, j10), false);
                    i15 += iZzg;
                    break;
                case 30:
                    iZzg = zzmv.zzc(i18, (List) unsafe.getObject(obj, j10), false);
                    i15 += iZzg;
                    break;
                case 33:
                    iZzg = zzmv.zzp(i18, (List) unsafe.getObject(obj, j10), false);
                    i15 += iZzg;
                    break;
                case 34:
                    iZzg = zzmv.zzr(i18, (List) unsafe.getObject(obj, j10), false);
                    i15 += iZzg;
                    break;
                case 35:
                    iZzh = zzmv.zzh((List) unsafe.getObject(obj, j10));
                    if (iZzh > 0) {
                        iZzx4 = zzki.zzx(i18 << 3) + zzki.zzx(iZzh);
                        i15 += iZzx4 + iZzh;
                    }
                    break;
                case 36:
                    iZzh = zzmv.zzf((List) unsafe.getObject(obj, j10));
                    if (iZzh > 0) {
                        iZzx4 = zzki.zzx(i18 << 3) + zzki.zzx(iZzh);
                        i15 += iZzx4 + iZzh;
                    }
                    break;
                case 37:
                    iZzh = zzmv.zzm((List) unsafe.getObject(obj, j10));
                    if (iZzh > 0) {
                        iZzx4 = zzki.zzx(i18 << 3) + zzki.zzx(iZzh);
                        i15 += iZzx4 + iZzh;
                    }
                    break;
                case 38:
                    iZzh = zzmv.zzx((List) unsafe.getObject(obj, j10));
                    if (iZzh > 0) {
                        iZzx4 = zzki.zzx(i18 << 3) + zzki.zzx(iZzh);
                        i15 += iZzx4 + iZzh;
                    }
                    break;
                case 39:
                    iZzh = zzmv.zzk((List) unsafe.getObject(obj, j10));
                    if (iZzh > 0) {
                        iZzx4 = zzki.zzx(i18 << 3) + zzki.zzx(iZzh);
                        i15 += iZzx4 + iZzh;
                    }
                    break;
                case 40:
                    iZzh = zzmv.zzh((List) unsafe.getObject(obj, j10));
                    if (iZzh > 0) {
                        iZzx4 = zzki.zzx(i18 << 3) + zzki.zzx(iZzh);
                        i15 += iZzx4 + iZzh;
                    }
                    break;
                case 41:
                    iZzh = zzmv.zzf((List) unsafe.getObject(obj, j10));
                    if (iZzh > 0) {
                        iZzx4 = zzki.zzx(i18 << 3) + zzki.zzx(iZzh);
                        i15 += iZzx4 + iZzh;
                    }
                    break;
                case 42:
                    List list = (List) unsafe.getObject(obj, j10);
                    int i24 = zzmv.zza;
                    iZzh = list.size();
                    if (iZzh > 0) {
                        iZzx4 = zzki.zzx(i18 << 3) + zzki.zzx(iZzh);
                        i15 += iZzx4 + iZzh;
                    }
                    break;
                case 43:
                    iZzh = zzmv.zzv((List) unsafe.getObject(obj, j10));
                    if (iZzh > 0) {
                        iZzx4 = zzki.zzx(i18 << 3) + zzki.zzx(iZzh);
                        i15 += iZzx4 + iZzh;
                    }
                    break;
                case 44:
                    iZzh = zzmv.zzd((List) unsafe.getObject(obj, j10));
                    if (iZzh > 0) {
                        iZzx4 = zzki.zzx(i18 << 3) + zzki.zzx(iZzh);
                        i15 += iZzx4 + iZzh;
                    }
                    break;
                case 45:
                    iZzh = zzmv.zzf((List) unsafe.getObject(obj, j10));
                    if (iZzh > 0) {
                        iZzx4 = zzki.zzx(i18 << 3) + zzki.zzx(iZzh);
                        i15 += iZzx4 + iZzh;
                    }
                    break;
                case 46:
                    iZzh = zzmv.zzh((List) unsafe.getObject(obj, j10));
                    if (iZzh > 0) {
                        iZzx4 = zzki.zzx(i18 << 3) + zzki.zzx(iZzh);
                        i15 += iZzx4 + iZzh;
                    }
                    break;
                case 47:
                    iZzh = zzmv.zzq((List) unsafe.getObject(obj, j10));
                    if (iZzh > 0) {
                        iZzx4 = zzki.zzx(i18 << 3) + zzki.zzx(iZzh);
                        i15 += iZzx4 + iZzh;
                    }
                    break;
                case 48:
                    iZzh = zzmv.zzs((List) unsafe.getObject(obj, j10));
                    if (iZzh > 0) {
                        iZzx4 = zzki.zzx(i18 << 3) + zzki.zzx(iZzh);
                        i15 += iZzx4 + iZzh;
                    }
                    break;
                case 49:
                    iZzg = zzmv.zzi(i18, (List) unsafe.getObject(obj, j10), zzB(i14));
                    i15 += iZzg;
                    break;
                case 50:
                    zzmd.zza(i18, unsafe.getObject(obj, j10), zzC(i14));
                    break;
                case 51:
                    if (zzT(obj, i18, i14)) {
                        iZzg = zzki.zzx(i18 << 3) + 8;
                        i15 += iZzg;
                    }
                    break;
                case 52:
                    if (zzT(obj, i18, i14)) {
                        iZzg = zzki.zzx(i18 << 3) + 4;
                        i15 += iZzg;
                    }
                    break;
                case 53:
                    if (zzT(obj, i18, i14)) {
                        int iZzy4 = zzki.zzy(zzz(obj, j10));
                        iZzx4 = zzki.zzx(i18 << 3);
                        iZzh = iZzy4;
                        i15 += iZzx4 + iZzh;
                    }
                    break;
                case 54:
                    if (zzT(obj, i18, i14)) {
                        int iZzy5 = zzki.zzy(zzz(obj, j10));
                        iZzx4 = zzki.zzx(i18 << 3);
                        iZzh = iZzy5;
                        i15 += iZzx4 + iZzh;
                    }
                    break;
                case 55:
                    if (zzT(obj, i18, i14)) {
                        i12 = i18 << 3;
                        iZzh = zzki.zzu(zzp(obj, j10));
                        iZzx4 = zzki.zzx(i12);
                        i15 += iZzx4 + iZzh;
                    }
                    break;
                case 56:
                    if (zzT(obj, i18, i14)) {
                        iZzg = zzki.zzx(i18 << 3) + 8;
                        i15 += iZzg;
                    }
                    break;
                case 57:
                    if (zzT(obj, i18, i14)) {
                        iZzg = zzki.zzx(i18 << 3) + 4;
                        i15 += iZzg;
                    }
                    break;
                case 58:
                    if (zzT(obj, i18, i14)) {
                        iZzg = zzki.zzx(i18 << 3) + 1;
                        i15 += iZzg;
                    }
                    break;
                case 59:
                    if (zzT(obj, i18, i14)) {
                        object2 = unsafe.getObject(obj, j10);
                        if (!(object2 instanceof zzka)) {
                            i12 = i18 << 3;
                            iZzh = zzki.zzw((String) object2);
                            iZzx4 = zzki.zzx(i12);
                            i15 += iZzx4 + iZzh;
                        }
                        int i25 = zzki.zzb;
                        int iZzd3 = ((zzka) object2).zzd();
                        iZzx2 = iZzd3 + zzki.zzx(iZzd3);
                        iZzx3 = zzki.zzx(i18 << 3);
                        iZzg = iZzx2 + iZzx3;
                        i15 += iZzg;
                        break;
                    }
                    break;
                case 60:
                    if (zzT(obj, i18, i14)) {
                        iZzg = zzmv.zzn(i18, unsafe.getObject(obj, j10), zzB(i14));
                        i15 += iZzg;
                    }
                    break;
                case 61:
                    if (zzT(obj, i18, i14)) {
                        object2 = unsafe.getObject(obj, j10);
                        int i26 = zzki.zzb;
                        int iZzd4 = ((zzka) object2).zzd();
                        iZzx2 = iZzd4 + zzki.zzx(iZzd4);
                        iZzx3 = zzki.zzx(i18 << 3);
                        iZzg = iZzx2 + iZzx3;
                        i15 += iZzg;
                    }
                    break;
                case 62:
                    if (zzT(obj, i18, i14)) {
                        i12 = i18 << 3;
                        iZzh = zzki.zzx(zzp(obj, j10));
                        iZzx4 = zzki.zzx(i12);
                        i15 += iZzx4 + iZzh;
                    }
                    break;
                case 63:
                    if (zzT(obj, i18, i14)) {
                        i12 = i18 << 3;
                        iZzh = zzki.zzu(zzp(obj, j10));
                        iZzx4 = zzki.zzx(i12);
                        i15 += iZzx4 + iZzh;
                    }
                    break;
                case 64:
                    if (zzT(obj, i18, i14)) {
                        iZzg = zzki.zzx(i18 << 3) + 4;
                        i15 += iZzg;
                    }
                    break;
                case 65:
                    if (zzT(obj, i18, i14)) {
                        iZzg = zzki.zzx(i18 << 3) + 8;
                        i15 += iZzg;
                    }
                    break;
                case 66:
                    if (zzT(obj, i18, i14)) {
                        iZzp = zzp(obj, j10);
                        iZzg = zzki.zzx((iZzp >> 31) ^ (iZzp + iZzp)) + zzki.zzx(i18 << 3);
                        i15 += iZzg;
                    }
                    break;
                case 67:
                    if (zzT(obj, i18, i14)) {
                        long jZzz = zzz(obj, j10);
                        iZzx2 = zzki.zzx(i18 << 3);
                        iZzx3 = zzki.zzy((jZzz >> 63) ^ (jZzz + jZzz));
                        iZzg = iZzx2 + iZzx3;
                        i15 += iZzg;
                    }
                    break;
                case 68:
                    if (zzT(obj, i18, i14)) {
                        iZzg = zzki.zzt(i18, (zzmi) unsafe.getObject(obj, j10), zzB(i14));
                        i15 += iZzg;
                    }
                    break;
            }
            i14 += 3;
            i13 = 1048575;
        }
        zznk zznkVar = this.zzn;
        int iZza = i15 + zznkVar.zza(zznkVar.zzd(obj));
        if (!this.zzh) {
            return iZza;
        }
        this.zzo.zza(obj);
        throw null;
    }

    private static int zzp(Object obj, long j10) {
        return ((Integer) zznu.zzf(obj, j10)).intValue();
    }

    private final int zzq(Object obj, byte[] bArr, int i10, int i11, int i12, long j10, zzjn zzjnVar) {
        Unsafe unsafe = zzb;
        Object objZzC = zzC(i12);
        Object object = unsafe.getObject(obj, j10);
        if (!((zzmc) object).zze()) {
            zzmc zzmcVarZzb = zzmc.zza().zzb();
            zzmd.zzb(zzmcVarZzb, object);
            unsafe.putObject(obj, j10, zzmcVarZzb);
        }
        throw null;
    }

    private final int zzr(Object obj, byte[] bArr, int i10, int i11, int i12, int i13, int i14, int i15, int i16, long j10, int i17, zzjn zzjnVar) throws zzll {
        Unsafe unsafe = zzb;
        long j11 = this.zzc[i17 + 2] & 1048575;
        switch (i16) {
            case 51:
                if (i14 != 1) {
                    return i10;
                }
                unsafe.putObject(obj, j10, Double.valueOf(Double.longBitsToDouble(zzjo.zzp(bArr, i10))));
                int i18 = i10 + 8;
                unsafe.putInt(obj, j11, i13);
                return i18;
            case 52:
                if (i14 != 5) {
                    return i10;
                }
                unsafe.putObject(obj, j10, Float.valueOf(Float.intBitsToFloat(zzjo.zzb(bArr, i10))));
                int i19 = i10 + 4;
                unsafe.putInt(obj, j11, i13);
                return i19;
            case 53:
            case 54:
                if (i14 != 0) {
                    return i10;
                }
                int iZzm = zzjo.zzm(bArr, i10, zzjnVar);
                unsafe.putObject(obj, j10, Long.valueOf(zzjnVar.zzb));
                unsafe.putInt(obj, j11, i13);
                return iZzm;
            case 55:
            case 62:
                if (i14 != 0) {
                    return i10;
                }
                int iZzj = zzjo.zzj(bArr, i10, zzjnVar);
                unsafe.putObject(obj, j10, Integer.valueOf(zzjnVar.zza));
                unsafe.putInt(obj, j11, i13);
                return iZzj;
            case 56:
            case 65:
                if (i14 != 1) {
                    return i10;
                }
                unsafe.putObject(obj, j10, Long.valueOf(zzjo.zzp(bArr, i10)));
                int i20 = i10 + 8;
                unsafe.putInt(obj, j11, i13);
                return i20;
            case 57:
            case 64:
                if (i14 != 5) {
                    return i10;
                }
                unsafe.putObject(obj, j10, Integer.valueOf(zzjo.zzb(bArr, i10)));
                int i21 = i10 + 4;
                unsafe.putInt(obj, j11, i13);
                return i21;
            case 58:
                if (i14 != 0) {
                    return i10;
                }
                int iZzm2 = zzjo.zzm(bArr, i10, zzjnVar);
                unsafe.putObject(obj, j10, Boolean.valueOf(zzjnVar.zzb != 0));
                unsafe.putInt(obj, j11, i13);
                return iZzm2;
            case 59:
                if (i14 != 2) {
                    return i10;
                }
                int iZzj2 = zzjo.zzj(bArr, i10, zzjnVar);
                int i22 = zzjnVar.zza;
                if (i22 == 0) {
                    unsafe.putObject(obj, j10, "");
                } else {
                    if ((i15 & 536870912) != 0 && !zznz.zze(bArr, iZzj2, iZzj2 + i22)) {
                        throw zzll.zzc();
                    }
                    unsafe.putObject(obj, j10, new String(bArr, iZzj2, i22, zzlj.zzb));
                    iZzj2 += i22;
                }
                unsafe.putInt(obj, j11, i13);
                return iZzj2;
            case 60:
                if (i14 != 2) {
                    return i10;
                }
                Object objZzE = zzE(obj, i13, i17);
                int iZzo = zzjo.zzo(objZzE, zzB(i17), bArr, i10, i11, zzjnVar);
                zzM(obj, i13, i17, objZzE);
                return iZzo;
            case 61:
                if (i14 != 2) {
                    return i10;
                }
                int iZza = zzjo.zza(bArr, i10, zzjnVar);
                unsafe.putObject(obj, j10, zzjnVar.zzc);
                unsafe.putInt(obj, j11, i13);
                return iZza;
            case 63:
                if (i14 != 0) {
                    return i10;
                }
                int iZzj3 = zzjo.zzj(bArr, i10, zzjnVar);
                int i23 = zzjnVar.zza;
                zzlf zzlfVarZzA = zzA(i17);
                if (zzlfVarZzA == null || zzlfVarZzA.zza(i23)) {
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
                int iZzj4 = zzjo.zzj(bArr, i10, zzjnVar);
                unsafe.putObject(obj, j10, Integer.valueOf(zzke.zzb(zzjnVar.zza)));
                unsafe.putInt(obj, j11, i13);
                return iZzj4;
            case 67:
                if (i14 != 0) {
                    return i10;
                }
                int iZzm3 = zzjo.zzm(bArr, i10, zzjnVar);
                unsafe.putObject(obj, j10, Long.valueOf(zzke.zzc(zzjnVar.zzb)));
                unsafe.putInt(obj, j11, i13);
                return iZzm3;
            case 68:
                if (i14 != 3) {
                    return i10;
                }
                Object objZzE2 = zzE(obj, i13, i17);
                int iZzn = zzjo.zzn(objZzE2, zzB(i17), bArr, i10, i11, (i12 & (-8)) | 4, zzjnVar);
                zzM(obj, i13, i17, objZzE2);
                return iZzn;
            default:
                return i10;
        }
    }

    /* JADX WARN: Code duplicated, block: B:165:0x02a0 A[LOOP:11: B:166:0x02a1->B:165:0x02a0, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:168:0x02a6  */
    /* JADX WARN: Code duplicated, block: B:171:0x02af  */
    /* JADX WARN: Code duplicated, block: B:314:0x02ba A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:315:0x029e A[SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:116:0x01fe -> B:108:0x01dd). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:136:0x0242 -> B:126:0x0219). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:172:0x02b7 -> B:164:0x029e). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:88:0x0195 -> B:78:0x0170). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private final int zzs(java.lang.Object r17, byte[] r18, int r19, int r20, int r21, int r22, int r23, int r24, long r25, int r27, long r28, com.google.android.gms.internal.measurement.zzjn r30) throws com.google.android.gms.internal.measurement.zzll {
        /*
            Method dump skipped, instruction units count: 1142
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzml.zzs(java.lang.Object, byte[], int, int, int, int, int, int, long, int, long, com.google.android.gms.internal.measurement.zzjn):int");
    }

    private final int zzt(int i10) {
        if (i10 < this.zze || i10 > this.zzf) {
            return -1;
        }
        return zzw(i10, 0);
    }

    private final int zzu(int i10, int i11) {
        if (i10 < this.zze || i10 > this.zzf) {
            return -1;
        }
        return zzw(i10, i11);
    }

    private final int zzv(int i10) {
        return this.zzc[i10 + 2];
    }

    private final int zzw(int i10, int i11) {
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

    private static int zzx(int i10) {
        return (i10 >>> 20) & FunctionEval.FunctionID.EXTERNAL_FUNC;
    }

    private final int zzy(int i10) {
        return this.zzc[i10 + 1];
    }

    private static long zzz(Object obj, long j10) {
        return ((Long) zznu.zzf(obj, j10)).longValue();
    }

    /* JADX WARN: Code duplicated, block: B:114:0x01c0 A[PHI: r4
  0x01c0: PHI (r4v105 int) = 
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
 binds: [B:113:0x01be, B:110:0x01b1, B:107:0x01a4, B:104:0x0197, B:101:0x018a, B:98:0x017d, B:95:0x0170, B:92:0x0163, B:89:0x0153, B:86:0x0145, B:83:0x0137, B:80:0x0129, B:77:0x011b, B:74:0x010d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:130:0x0273  */
    /* JADX WARN: Code duplicated, block: B:154:0x02ea  */
    /* JADX WARN: Code duplicated, block: B:157:0x02f5  */
    /* JADX WARN: Code duplicated, block: B:167:0x0336  */
    /* JADX WARN: Code duplicated, block: B:176:0x0353  */
    /* JADX WARN: Code duplicated, block: B:184:0x036f  */
    /* JADX WARN: Code duplicated, block: B:189:0x0387  */
    /* JADX WARN: Code duplicated, block: B:192:0x0397  */
    /* JADX WARN: Code duplicated, block: B:58:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:64:0x00d0  */
    /* JADX WARN: Code restructure failed: missing block: B:162:0x0310, code lost:
    
        if ((r4 instanceof com.google.android.gms.internal.measurement.zzka) != false) goto L163;
     */
    /* JADX WARN: Code restructure failed: missing block: B:164:0x0327, code lost:
    
        r5 = r6 << 3;
        r4 = com.google.android.gms.internal.measurement.zzki.zzw((java.lang.String) r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x009b, code lost:
    
        if ((r4 instanceof com.google.android.gms.internal.measurement.zzka) != false) goto L163;
     */
    @Override // com.google.android.gms.internal.measurement.zzmt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int zza(java.lang.Object r12) {
        /*
            Method dump skipped, instruction units count: 1092
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzml.zza(java.lang.Object):int");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:33:0x0062  */
    /* JADX WARN: Code duplicated, block: B:48:0x0094  */
    /* JADX WARN: Code duplicated, block: B:54:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:64:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:68:0x00e3 A[PHI: r3
  0x00e3: PHI (r3v12 java.lang.Object) = (r3v10 java.lang.Object), (r3v13 java.lang.Object) binds: [B:67:0x00e1, B:62:0x00cf] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:70:0x00eb  */
    @Override // com.google.android.gms.internal.measurement.zzmt
    public final int zzb(Object obj) {
        int i10;
        double dZza;
        int i11;
        float fZzb;
        long jZzd;
        int i12;
        int iZzc;
        boolean zZzw;
        int iHashCode;
        Object objZzf;
        Object objZzf2;
        int length = this.zzc.length;
        int i13 = 0;
        for (int i14 = 0; i14 < length; i14 += 3) {
            int iZzy = zzy(i14);
            int i15 = this.zzc[i14];
            long j10 = 1048575 & iZzy;
            int iHashCode2 = 37;
            switch (zzx(iZzy)) {
                case 0:
                    i10 = i13 * 53;
                    dZza = zznu.zza(obj, j10);
                    jZzd = Double.doubleToLongBits(dZza);
                    byte[] bArr = zzlj.zzd;
                    i13 = i10 + ((int) (jZzd ^ (jZzd >>> 32)));
                    break;
                case 1:
                    i11 = i13 * 53;
                    fZzb = zznu.zzb(obj, j10);
                    iHashCode = Float.floatToIntBits(fZzb);
                    i13 = iHashCode + i11;
                    break;
                case 2:
                case 3:
                case 5:
                case 14:
                case 16:
                    i10 = i13 * 53;
                    jZzd = zznu.zzd(obj, j10);
                    byte[] bArr2 = zzlj.zzd;
                    i13 = i10 + ((int) (jZzd ^ (jZzd >>> 32)));
                    break;
                case 4:
                case 6:
                case 11:
                case 12:
                case 13:
                case 15:
                    i12 = i13 * 53;
                    iZzc = zznu.zzc(obj, j10);
                    i13 = i12 + iZzc;
                    break;
                case 7:
                    i11 = i13 * 53;
                    zZzw = zznu.zzw(obj, j10);
                    iHashCode = zzlj.zza(zZzw);
                    i13 = iHashCode + i11;
                    break;
                case 8:
                    i11 = i13 * 53;
                    iHashCode = ((String) zznu.zzf(obj, j10)).hashCode();
                    i13 = iHashCode + i11;
                    break;
                case 9:
                    objZzf = zznu.zzf(obj, j10);
                    if (objZzf != null) {
                        iHashCode2 = objZzf.hashCode();
                    }
                    i13 = (i13 * 53) + iHashCode2;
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
                    i11 = i13 * 53;
                    objZzf2 = zznu.zzf(obj, j10);
                    iHashCode = objZzf2.hashCode();
                    i13 = iHashCode + i11;
                    break;
                case 17:
                    objZzf = zznu.zzf(obj, j10);
                    if (objZzf != null) {
                        iHashCode2 = objZzf.hashCode();
                    }
                    i13 = (i13 * 53) + iHashCode2;
                    break;
                case 51:
                    if (zzT(obj, i15, i14)) {
                        i10 = i13 * 53;
                        dZza = zzm(obj, j10);
                        jZzd = Double.doubleToLongBits(dZza);
                        byte[] bArr3 = zzlj.zzd;
                        i13 = i10 + ((int) (jZzd ^ (jZzd >>> 32)));
                    }
                    break;
                case 52:
                    if (zzT(obj, i15, i14)) {
                        i11 = i13 * 53;
                        fZzb = zzn(obj, j10);
                        iHashCode = Float.floatToIntBits(fZzb);
                        i13 = iHashCode + i11;
                    }
                    break;
                case 53:
                    if (zzT(obj, i15, i14)) {
                        i10 = i13 * 53;
                        jZzd = zzz(obj, j10);
                        byte[] bArr4 = zzlj.zzd;
                        i13 = i10 + ((int) (jZzd ^ (jZzd >>> 32)));
                    }
                    break;
                case 54:
                    if (zzT(obj, i15, i14)) {
                        i10 = i13 * 53;
                        jZzd = zzz(obj, j10);
                        byte[] bArr5 = zzlj.zzd;
                        i13 = i10 + ((int) (jZzd ^ (jZzd >>> 32)));
                    }
                    break;
                case 55:
                    if (zzT(obj, i15, i14)) {
                        i12 = i13 * 53;
                        iZzc = zzp(obj, j10);
                        i13 = i12 + iZzc;
                    }
                    break;
                case 56:
                    if (zzT(obj, i15, i14)) {
                        i10 = i13 * 53;
                        jZzd = zzz(obj, j10);
                        byte[] bArr6 = zzlj.zzd;
                        i13 = i10 + ((int) (jZzd ^ (jZzd >>> 32)));
                    }
                    break;
                case 57:
                    if (zzT(obj, i15, i14)) {
                        i12 = i13 * 53;
                        iZzc = zzp(obj, j10);
                        i13 = i12 + iZzc;
                    }
                    break;
                case 58:
                    if (zzT(obj, i15, i14)) {
                        i11 = i13 * 53;
                        zZzw = zzU(obj, j10);
                        iHashCode = zzlj.zza(zZzw);
                        i13 = iHashCode + i11;
                    }
                    break;
                case 59:
                    if (zzT(obj, i15, i14)) {
                        i11 = i13 * 53;
                        iHashCode = ((String) zznu.zzf(obj, j10)).hashCode();
                        i13 = iHashCode + i11;
                    }
                    break;
                case 60:
                    if (zzT(obj, i15, i14)) {
                        objZzf2 = zznu.zzf(obj, j10);
                        i11 = i13 * 53;
                        iHashCode = objZzf2.hashCode();
                        i13 = iHashCode + i11;
                    }
                    break;
                case 61:
                    if (zzT(obj, i15, i14)) {
                        i11 = i13 * 53;
                        objZzf2 = zznu.zzf(obj, j10);
                        iHashCode = objZzf2.hashCode();
                        i13 = iHashCode + i11;
                    }
                    break;
                case 62:
                    if (zzT(obj, i15, i14)) {
                        i12 = i13 * 53;
                        iZzc = zzp(obj, j10);
                        i13 = i12 + iZzc;
                    }
                    break;
                case 63:
                    if (zzT(obj, i15, i14)) {
                        i12 = i13 * 53;
                        iZzc = zzp(obj, j10);
                        i13 = i12 + iZzc;
                    }
                    break;
                case 64:
                    if (zzT(obj, i15, i14)) {
                        i12 = i13 * 53;
                        iZzc = zzp(obj, j10);
                        i13 = i12 + iZzc;
                    }
                    break;
                case 65:
                    if (zzT(obj, i15, i14)) {
                        i10 = i13 * 53;
                        jZzd = zzz(obj, j10);
                        byte[] bArr7 = zzlj.zzd;
                        i13 = i10 + ((int) (jZzd ^ (jZzd >>> 32)));
                    }
                    break;
                case 66:
                    if (zzT(obj, i15, i14)) {
                        i12 = i13 * 53;
                        iZzc = zzp(obj, j10);
                        i13 = i12 + iZzc;
                    }
                    break;
                case 67:
                    if (zzT(obj, i15, i14)) {
                        i10 = i13 * 53;
                        jZzd = zzz(obj, j10);
                        byte[] bArr8 = zzlj.zzd;
                        i13 = i10 + ((int) (jZzd ^ (jZzd >>> 32)));
                    }
                    break;
                case 68:
                    if (zzT(obj, i15, i14)) {
                        objZzf2 = zznu.zzf(obj, j10);
                        i11 = i13 * 53;
                        iHashCode = objZzf2.hashCode();
                        i13 = iHashCode + i11;
                    }
                    break;
            }
        }
        int iHashCode3 = this.zzn.zzd(obj).hashCode() + (i13 * 53);
        if (!this.zzh) {
            return iHashCode3;
        }
        this.zzo.zza(obj);
        throw null;
    }

    public final int zzc(Object obj, byte[] bArr, int i10, int i11, int i12, zzjn zzjnVar) throws zzll {
        Unsafe unsafe;
        int i13;
        Object obj2;
        zzml<T> zzmlVar;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        zzjn zzjnVar2;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        int iZzb;
        int i29;
        int i30;
        int i31;
        zzml<T> zzmlVar2 = this;
        Object obj3 = obj;
        byte[] bArr2 = bArr;
        i11 = i11;
        int i32 = i12;
        zzjn zzjnVar3 = zzjnVar;
        zzG(obj);
        Unsafe unsafe2 = zzb;
        int i33 = -1;
        int iZzi = i10;
        int i34 = -1;
        int i35 = 0;
        int i36 = 0;
        int i37 = 0;
        int i38 = 1048575;
        while (true) {
            if (iZzi < i11) {
                int i39 = iZzi + 1;
                byte b10 = bArr2[iZzi];
                if (b10 < 0) {
                    int iZzk = zzjo.zzk(b10, bArr2, i39, zzjnVar3);
                    i14 = zzjnVar3.zza;
                    i39 = iZzk;
                } else {
                    i14 = b10;
                }
                int i40 = i14 >>> 3;
                int iZzu = i40 > i34 ? zzmlVar2.zzu(i40, i35 / 3) : zzmlVar2.zzt(i40);
                if (iZzu == i33) {
                    i15 = i40;
                    i16 = i39;
                    i17 = i14;
                    i18 = i37;
                    unsafe = unsafe2;
                    i19 = i32;
                    i20 = 0;
                } else {
                    int i41 = i14 & 7;
                    int[] iArr = zzmlVar2.zzc;
                    int i42 = iArr[iZzu + 1];
                    int iZzx = zzx(i42);
                    int i43 = i39;
                    int i44 = i14;
                    long j10 = i42 & 1048575;
                    if (iZzx <= 17) {
                        int i45 = iArr[iZzu + 2];
                        int i46 = 1 << (i45 >>> 20);
                        int i47 = i45 & 1048575;
                        if (i47 != i38) {
                            if (i38 != 1048575) {
                                unsafe2.putInt(obj3, i38, i37);
                            }
                            i38 = i47;
                            i21 = unsafe2.getInt(obj3, i47);
                        } else {
                            i21 = i37;
                            i38 = i38;
                        }
                        switch (iZzx) {
                            case 0:
                                i22 = iZzu;
                                i23 = i40;
                                i24 = i43;
                                if (i41 == 1) {
                                    zznu.zzo(obj3, j10, Double.longBitsToDouble(zzjo.zzp(bArr2, i24)));
                                    iZzi = i24 + 8;
                                    i37 = i21 | i46;
                                    i35 = i22;
                                    i34 = i23;
                                    i36 = i44;
                                    i33 = -1;
                                    i32 = i12;
                                } else {
                                    i29 = i22;
                                    i19 = i12;
                                    i18 = i21;
                                    unsafe = unsafe2;
                                    i15 = i23;
                                    i20 = i29;
                                    i16 = i24;
                                    i17 = i44;
                                    i38 = i38;
                                }
                                break;
                            case 1:
                                i22 = iZzu;
                                i23 = i40;
                                i24 = i43;
                                if (i41 == 5) {
                                    zznu.zzp(obj3, j10, Float.intBitsToFloat(zzjo.zzb(bArr2, i24)));
                                    iZzi = i24 + 4;
                                    i37 = i21 | i46;
                                    i35 = i22;
                                    i34 = i23;
                                    i36 = i44;
                                    i33 = -1;
                                    i32 = i12;
                                } else {
                                    i29 = i22;
                                    i19 = i12;
                                    i18 = i21;
                                    unsafe = unsafe2;
                                    i15 = i23;
                                    i20 = i29;
                                    i16 = i24;
                                    i17 = i44;
                                    i38 = i38;
                                }
                                break;
                            case 2:
                            case 3:
                                i22 = iZzu;
                                i23 = i40;
                                i24 = i43;
                                if (i41 == 0) {
                                    int iZzm = zzjo.zzm(bArr2, i24, zzjnVar3);
                                    unsafe2.putLong(obj, j10, zzjnVar3.zzb);
                                    i37 = i21 | i46;
                                    i35 = i22;
                                    i34 = i23;
                                    iZzi = iZzm;
                                    i36 = i44;
                                    i33 = -1;
                                    i32 = i12;
                                } else {
                                    i29 = i22;
                                    i19 = i12;
                                    i18 = i21;
                                    unsafe = unsafe2;
                                    i15 = i23;
                                    i20 = i29;
                                    i16 = i24;
                                    i17 = i44;
                                    i38 = i38;
                                }
                                break;
                            case 4:
                            case 11:
                                i22 = iZzu;
                                i23 = i40;
                                i24 = i43;
                                if (i41 == 0) {
                                    iZzi = zzjo.zzj(bArr2, i24, zzjnVar3);
                                    unsafe2.putInt(obj3, j10, zzjnVar3.zza);
                                    i37 = i21 | i46;
                                    i35 = i22;
                                    i34 = i23;
                                    i36 = i44;
                                    i33 = -1;
                                    i32 = i12;
                                } else {
                                    i29 = i22;
                                    i19 = i12;
                                    i18 = i21;
                                    unsafe = unsafe2;
                                    i15 = i23;
                                    i20 = i29;
                                    i16 = i24;
                                    i17 = i44;
                                    i38 = i38;
                                }
                                break;
                            case 5:
                            case 14:
                                i22 = iZzu;
                                i23 = i40;
                                i25 = i43;
                                if (i41 == 1) {
                                    i24 = i25;
                                    unsafe2.putLong(obj, j10, zzjo.zzp(bArr2, i25));
                                    iZzi = i24 + 8;
                                    i37 = i21 | i46;
                                    i35 = i22;
                                    i34 = i23;
                                    i36 = i44;
                                    i33 = -1;
                                    i32 = i12;
                                } else {
                                    i24 = i25;
                                    i29 = i22;
                                    i19 = i12;
                                    i18 = i21;
                                    unsafe = unsafe2;
                                    i15 = i23;
                                    i20 = i29;
                                    i16 = i24;
                                    i17 = i44;
                                    i38 = i38;
                                }
                                break;
                            case 6:
                            case 13:
                                i22 = iZzu;
                                i23 = i40;
                                i25 = i43;
                                if (i41 == 5) {
                                    unsafe2.putInt(obj3, j10, zzjo.zzb(bArr2, i25));
                                    iZzi = i25 + 4;
                                    i37 = i21 | i46;
                                    i35 = i22;
                                    i34 = i23;
                                    i36 = i44;
                                    i33 = -1;
                                    i32 = i12;
                                } else {
                                    i24 = i25;
                                    i29 = i22;
                                    i19 = i12;
                                    i18 = i21;
                                    unsafe = unsafe2;
                                    i15 = i23;
                                    i20 = i29;
                                    i16 = i24;
                                    i17 = i44;
                                    i38 = i38;
                                }
                                break;
                            case 7:
                                i22 = iZzu;
                                i23 = i40;
                                i25 = i43;
                                if (i41 == 0) {
                                    iZzi = zzjo.zzm(bArr2, i25, zzjnVar3);
                                    zznu.zzm(obj3, j10, zzjnVar3.zzb != 0);
                                    i37 = i21 | i46;
                                    i35 = i22;
                                    i34 = i23;
                                    i36 = i44;
                                    i33 = -1;
                                    i32 = i12;
                                } else {
                                    i24 = i25;
                                    i29 = i22;
                                    i19 = i12;
                                    i18 = i21;
                                    unsafe = unsafe2;
                                    i15 = i23;
                                    i20 = i29;
                                    i16 = i24;
                                    i17 = i44;
                                    i38 = i38;
                                }
                                break;
                            case 8:
                                i22 = iZzu;
                                i23 = i40;
                                i25 = i43;
                                if (i41 == 2) {
                                    iZzi = (i42 & 536870912) == 0 ? zzjo.zzg(bArr2, i25, zzjnVar3) : zzjo.zzh(bArr2, i25, zzjnVar3);
                                    unsafe2.putObject(obj3, j10, zzjnVar3.zzc);
                                    i37 = i21 | i46;
                                    i35 = i22;
                                    i34 = i23;
                                    i36 = i44;
                                    i33 = -1;
                                    i32 = i12;
                                } else {
                                    i24 = i25;
                                    i29 = i22;
                                    i19 = i12;
                                    i18 = i21;
                                    unsafe = unsafe2;
                                    i15 = i23;
                                    i20 = i29;
                                    i16 = i24;
                                    i17 = i44;
                                    i38 = i38;
                                }
                                break;
                            case 9:
                                i22 = iZzu;
                                i23 = i40;
                                i25 = i43;
                                if (i41 == 2) {
                                    Object objZzD = zzmlVar2.zzD(obj3, i22);
                                    i44 = i44;
                                    iZzi = zzjo.zzo(objZzD, zzmlVar2.zzB(i22), bArr, i25, i11, zzjnVar);
                                    zzmlVar2.zzL(obj3, i22, objZzD);
                                    i37 = i21 | i46;
                                    i35 = i22;
                                    i34 = i23;
                                    i36 = i44;
                                    i33 = -1;
                                    i32 = i12;
                                } else {
                                    i44 = i44;
                                    i24 = i25;
                                    i29 = i22;
                                    i19 = i12;
                                    i18 = i21;
                                    unsafe = unsafe2;
                                    i15 = i23;
                                    i20 = i29;
                                    i16 = i24;
                                    i17 = i44;
                                    i38 = i38;
                                }
                                break;
                            case 10:
                                i26 = iZzu;
                                i23 = i40;
                                i27 = i44;
                                i28 = i43;
                                if (i41 == 2) {
                                    iZzi = zzjo.zza(bArr2, i28, zzjnVar3);
                                    unsafe2.putObject(obj3, j10, zzjnVar3.zzc);
                                    i37 = i21 | i46;
                                    i35 = i26;
                                    i34 = i23;
                                    i36 = i27;
                                    i33 = -1;
                                    i32 = i12;
                                } else {
                                    i29 = i26;
                                    i44 = i27;
                                    i24 = i28;
                                    i19 = i12;
                                    i18 = i21;
                                    unsafe = unsafe2;
                                    i15 = i23;
                                    i20 = i29;
                                    i16 = i24;
                                    i17 = i44;
                                    i38 = i38;
                                }
                                break;
                            case 12:
                                i26 = iZzu;
                                i23 = i40;
                                i27 = i44;
                                i28 = i43;
                                if (i41 == 0) {
                                    iZzi = zzjo.zzj(bArr2, i28, zzjnVar3);
                                    iZzb = zzjnVar3.zza;
                                    zzlf zzlfVarZzA = zzmlVar2.zzA(i26);
                                    if (zzlfVarZzA == null || zzlfVarZzA.zza(iZzb)) {
                                        unsafe2.putInt(obj3, j10, iZzb);
                                        i37 = i21 | i46;
                                        i35 = i26;
                                    } else {
                                        zzd(obj).zzj(i27, Long.valueOf(iZzb));
                                        i35 = i26;
                                        i37 = i21;
                                    }
                                    i34 = i23;
                                    i36 = i27;
                                    i33 = -1;
                                    i32 = i12;
                                } else {
                                    i29 = i26;
                                    i44 = i27;
                                    i24 = i28;
                                    i19 = i12;
                                    i18 = i21;
                                    unsafe = unsafe2;
                                    i15 = i23;
                                    i20 = i29;
                                    i16 = i24;
                                    i17 = i44;
                                    i38 = i38;
                                }
                                break;
                            case 15:
                                i26 = iZzu;
                                i23 = i40;
                                i27 = i44;
                                i28 = i43;
                                if (i41 == 0) {
                                    iZzi = zzjo.zzj(bArr2, i28, zzjnVar3);
                                    iZzb = zzke.zzb(zzjnVar3.zza);
                                    unsafe2.putInt(obj3, j10, iZzb);
                                    i37 = i21 | i46;
                                    i35 = i26;
                                    i34 = i23;
                                    i36 = i27;
                                    i33 = -1;
                                    i32 = i12;
                                } else {
                                    i29 = i26;
                                    i44 = i27;
                                    i24 = i28;
                                    i19 = i12;
                                    i18 = i21;
                                    unsafe = unsafe2;
                                    i15 = i23;
                                    i20 = i29;
                                    i16 = i24;
                                    i17 = i44;
                                    i38 = i38;
                                }
                                break;
                            case 16:
                                if (i41 == 0) {
                                    int iZzm2 = zzjo.zzm(bArr2, i43, zzjnVar3);
                                    unsafe2.putLong(obj, j10, zzke.zzc(zzjnVar3.zzb));
                                    i37 = i21 | i46;
                                    i35 = iZzu;
                                    i34 = i40;
                                    i36 = i44;
                                    iZzi = iZzm2;
                                    i33 = -1;
                                    i32 = i12;
                                } else {
                                    i23 = i40;
                                    i29 = iZzu;
                                    i24 = i43;
                                    i19 = i12;
                                    i18 = i21;
                                    unsafe = unsafe2;
                                    i15 = i23;
                                    i20 = i29;
                                    i16 = i24;
                                    i17 = i44;
                                    i38 = i38;
                                }
                                break;
                            default:
                                i22 = iZzu;
                                i23 = i40;
                                i24 = i43;
                                if (i41 == 3) {
                                    Object objZzD2 = zzmlVar2.zzD(obj3, i22);
                                    iZzi = zzjo.zzn(objZzD2, zzmlVar2.zzB(i22), bArr, i24, i11, (i23 << 3) | 4, zzjnVar);
                                    zzmlVar2.zzL(obj3, i22, objZzD2);
                                    i37 = i21 | i46;
                                    i34 = i23;
                                    i35 = i22;
                                    i36 = i44;
                                    i33 = -1;
                                    bArr2 = bArr;
                                    i32 = i12;
                                } else {
                                    i29 = i22;
                                    i19 = i12;
                                    i18 = i21;
                                    unsafe = unsafe2;
                                    i15 = i23;
                                    i20 = i29;
                                    i16 = i24;
                                    i17 = i44;
                                    i38 = i38;
                                }
                                break;
                        }
                    } else if (iZzx != 27) {
                        i18 = i37;
                        i30 = i38;
                        if (iZzx <= 49) {
                            i15 = i40;
                            unsafe = unsafe2;
                            i20 = iZzu;
                            iZzi = zzs(obj, bArr, i43, i11, i44, i40, i41, iZzu, i42, iZzx, j10, zzjnVar);
                            if (iZzi != i43) {
                                zzmlVar2 = this;
                                obj3 = obj;
                                bArr2 = bArr;
                                i34 = i15;
                                i11 = i11;
                                i32 = i12;
                                zzjnVar3 = zzjnVar;
                                i37 = i18;
                                i36 = i44;
                                i35 = i20;
                                i38 = i30;
                                unsafe2 = unsafe;
                                i33 = -1;
                            } else {
                                i16 = iZzi;
                                i17 = i44;
                                i38 = i30;
                                i19 = i12;
                            }
                        } else {
                            i15 = i40;
                            unsafe = unsafe2;
                            i20 = iZzu;
                            i31 = i43;
                            if (iZzx != 50) {
                                iZzi = zzr(obj, bArr, i31, i11, i44, i15, i41, i42, iZzx, j10, i20, zzjnVar);
                                if (iZzi != i31) {
                                    zzmlVar2 = this;
                                    obj3 = obj;
                                    bArr2 = bArr;
                                    i34 = i15;
                                    i11 = i11;
                                    i32 = i12;
                                    zzjnVar3 = zzjnVar;
                                    i37 = i18;
                                    i36 = i44;
                                    i35 = i20;
                                    i38 = i30;
                                    unsafe2 = unsafe;
                                    i33 = -1;
                                } else {
                                    i16 = iZzi;
                                    i17 = i44;
                                    i38 = i30;
                                    i19 = i12;
                                }
                            } else if (i41 == 2) {
                                iZzi = zzq(obj, bArr, i31, i11, i20, j10, zzjnVar);
                                if (iZzi != i31) {
                                    zzmlVar2 = this;
                                    obj3 = obj;
                                    bArr2 = bArr;
                                    i34 = i15;
                                    i11 = i11;
                                    i32 = i12;
                                    zzjnVar3 = zzjnVar;
                                    i37 = i18;
                                    i36 = i44;
                                    i35 = i20;
                                    i38 = i30;
                                    unsafe2 = unsafe;
                                    i33 = -1;
                                } else {
                                    i16 = iZzi;
                                    i17 = i44;
                                    i38 = i30;
                                    i19 = i12;
                                }
                            } else {
                                i19 = i12;
                                i16 = i31;
                                i17 = i44;
                                i38 = i30;
                            }
                        }
                    } else if (i41 == 2) {
                        zzli zzliVarZzd = (zzli) unsafe2.getObject(obj3, j10);
                        if (!zzliVarZzd.zzc()) {
                            int size = zzliVarZzd.size();
                            zzliVarZzd = zzliVarZzd.zzd(size == 0 ? 10 : size + size);
                            unsafe2.putObject(obj3, j10, zzliVarZzd);
                        }
                        iZzi = zzjo.zze(zzmlVar2.zzB(iZzu), i44, bArr, i43, i11, zzliVarZzd, zzjnVar);
                        i11 = i11;
                        i32 = i12;
                        i34 = i40;
                        i35 = iZzu;
                        i37 = i37;
                        i36 = i44;
                        i38 = i38;
                        i33 = -1;
                        bArr2 = bArr;
                    } else {
                        i18 = i37;
                        i30 = i38;
                        i15 = i40;
                        unsafe = unsafe2;
                        i20 = iZzu;
                        i31 = i43;
                        i19 = i12;
                        i16 = i31;
                        i17 = i44;
                        i38 = i30;
                    }
                }
                if (i17 != i19 || i19 == 0) {
                    int i48 = i19;
                    if (this.zzh) {
                        zzjnVar2 = zzjnVar;
                        zzkn zzknVar = zzjnVar2.zzd;
                        if (zzknVar != zzkn.zza) {
                            i15 = i15;
                            if (zzknVar.zzb(this.zzg, i15) != null) {
                                throw null;
                            }
                            iZzi = zzjo.zzi(i17, bArr, i16, i11, zzd(obj), zzjnVar);
                            obj = obj;
                        }
                        i11 = i11;
                        i36 = i17;
                        zzmlVar2 = this;
                        i34 = i15;
                        obj3 = obj;
                        i37 = i18;
                        i35 = i20;
                        i33 = -1;
                        bArr2 = bArr;
                        i32 = i48;
                        zzjnVar3 = zzjnVar2;
                        unsafe2 = unsafe;
                    } else {
                        zzjnVar2 = zzjnVar;
                    }
                    iZzi = zzjo.zzi(i17, bArr, i16, i11, zzd(obj), zzjnVar);
                    i11 = i11;
                    i36 = i17;
                    zzmlVar2 = this;
                    i34 = i15;
                    obj3 = obj;
                    i37 = i18;
                    i35 = i20;
                    i33 = -1;
                    bArr2 = bArr;
                    i32 = i48;
                    zzjnVar3 = zzjnVar2;
                    unsafe2 = unsafe;
                } else {
                    zzmlVar = this;
                    obj2 = obj;
                    i13 = i19;
                    iZzi = i16;
                    i36 = i17;
                    i37 = i18;
                }
            } else {
                unsafe = unsafe2;
                i13 = i32;
                obj2 = obj3;
                zzmlVar = zzmlVar2;
            }
        }
        if (i38 != 1048575) {
            unsafe.putInt(obj2, i38, i37);
        }
        for (int i49 = zzmlVar.zzk; i49 < zzmlVar.zzl; i49++) {
            int i50 = zzmlVar.zzj[i49];
            int i51 = zzmlVar.zzc[i50];
            Object objZzf = zznu.zzf(obj2, zzmlVar.zzy(i50) & 1048575);
            if (objZzf != null && zzmlVar.zzA(i50) != null) {
                throw null;
            }
        }
        if (i13 == 0) {
            if (iZzi != i11) {
                throw zzll.zze();
            }
        } else if (iZzi > i11 || i36 != i13) {
            throw zzll.zze();
        }
        return iZzi;
    }

    @Override // com.google.android.gms.internal.measurement.zzmt
    public final Object zze() {
        return ((zzlb) this.zzg).zzbD();
    }

    /* JADX WARN: Code duplicated, block: B:25:0x005f  */
    /* JADX WARN: Code duplicated, block: B:27:0x0065  */
    /* JADX WARN: Code duplicated, block: B:39:0x0072 A[SYNTHETIC] */
    /* JADX WARN: Switch 'out' block B:27:0x0065 for B:16:0x0038 already processed. Defaulting to fallback option. */
    @Override // com.google.android.gms.internal.measurement.zzmt
    public final void zzf(Object obj) {
        if (zzS(obj)) {
            if (obj instanceof zzlb) {
                zzlb zzlbVar = (zzlb) obj;
                zzlbVar.zzbP(com.google.android.gms.common.api.a.d.API_PRIORITY_OTHER);
                zzlbVar.zzb = 0;
                zzlbVar.zzbN();
            }
            int length = this.zzc.length;
            for (int i10 = 0; i10 < length; i10 += 3) {
                int iZzy = zzy(i10);
                int i11 = 1048575 & iZzy;
                int iZzx = zzx(iZzy);
                long j10 = i11;
                if (iZzx != 9) {
                    if (iZzx != 60 && iZzx != 68) {
                        switch (iZzx) {
                            case 17:
                                if (zzP(obj, i10)) {
                                    zzB(i10).zzf(zzb.getObject(obj, j10));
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
                                this.zzm.zza(obj, j10);
                                continue;
                            case 50:
                                Unsafe unsafe = zzb;
                                Object object = unsafe.getObject(obj, j10);
                                if (object != null) {
                                    ((zzmc) object).zzc();
                                    unsafe.putObject(obj, j10, object);
                                } else {
                                    continue;
                                }
                                break;
                            default:
                                continue;
                        }
                    } else if (zzT(obj, this.zzc[i10], i10)) {
                        zzB(i10).zzf(zzb.getObject(obj, j10));
                    }
                } else if (zzP(obj, i10)) {
                    zzB(i10).zzf(zzb.getObject(obj, j10));
                }
            }
            this.zzn.zzg(obj);
            if (this.zzh) {
                this.zzo.zzb(obj);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0034  */
    /* JADX WARN: Code duplicated, block: B:41:0x0098  */
    /* JADX WARN: Code duplicated, block: B:53:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:59:0x00d7  */
    @Override // com.google.android.gms.internal.measurement.zzmt
    public final void zzg(Object obj, Object obj2) {
        zzG(obj);
        obj2.getClass();
        for (int i10 = 0; i10 < this.zzc.length; i10 += 3) {
            int iZzy = zzy(i10);
            int i11 = this.zzc[i10];
            long j10 = 1048575 & iZzy;
            switch (zzx(iZzy)) {
                case 0:
                    if (zzP(obj2, i10)) {
                        zznu.zzo(obj, j10, zznu.zza(obj2, j10));
                        zzJ(obj, i10);
                    }
                    break;
                case 1:
                    if (zzP(obj2, i10)) {
                        zznu.zzp(obj, j10, zznu.zzb(obj2, j10));
                        zzJ(obj, i10);
                    }
                    break;
                case 2:
                    if (zzP(obj2, i10)) {
                        zznu.zzr(obj, j10, zznu.zzd(obj2, j10));
                        zzJ(obj, i10);
                    }
                    break;
                case 3:
                    if (zzP(obj2, i10)) {
                        zznu.zzr(obj, j10, zznu.zzd(obj2, j10));
                        zzJ(obj, i10);
                    }
                    break;
                case 4:
                    if (zzP(obj2, i10)) {
                        zznu.zzq(obj, j10, zznu.zzc(obj2, j10));
                        zzJ(obj, i10);
                    }
                    break;
                case 5:
                    if (zzP(obj2, i10)) {
                        zznu.zzr(obj, j10, zznu.zzd(obj2, j10));
                        zzJ(obj, i10);
                    }
                    break;
                case 6:
                    if (zzP(obj2, i10)) {
                        zznu.zzq(obj, j10, zznu.zzc(obj2, j10));
                        zzJ(obj, i10);
                    }
                    break;
                case 7:
                    if (zzP(obj2, i10)) {
                        zznu.zzm(obj, j10, zznu.zzw(obj2, j10));
                        zzJ(obj, i10);
                    }
                    break;
                case 8:
                    if (zzP(obj2, i10)) {
                        zznu.zzs(obj, j10, zznu.zzf(obj2, j10));
                        zzJ(obj, i10);
                    }
                    break;
                case 9:
                case 17:
                    zzH(obj, obj2, i10);
                    break;
                case 10:
                    if (zzP(obj2, i10)) {
                        zznu.zzs(obj, j10, zznu.zzf(obj2, j10));
                        zzJ(obj, i10);
                    }
                    break;
                case 11:
                    if (zzP(obj2, i10)) {
                        zznu.zzq(obj, j10, zznu.zzc(obj2, j10));
                        zzJ(obj, i10);
                    }
                    break;
                case 12:
                    if (zzP(obj2, i10)) {
                        zznu.zzq(obj, j10, zznu.zzc(obj2, j10));
                        zzJ(obj, i10);
                    }
                    break;
                case 13:
                    if (zzP(obj2, i10)) {
                        zznu.zzq(obj, j10, zznu.zzc(obj2, j10));
                        zzJ(obj, i10);
                    }
                    break;
                case 14:
                    if (zzP(obj2, i10)) {
                        zznu.zzr(obj, j10, zznu.zzd(obj2, j10));
                        zzJ(obj, i10);
                    }
                    break;
                case 15:
                    if (zzP(obj2, i10)) {
                        zznu.zzq(obj, j10, zznu.zzc(obj2, j10));
                        zzJ(obj, i10);
                    }
                    break;
                case 16:
                    if (zzP(obj2, i10)) {
                        zznu.zzr(obj, j10, zznu.zzd(obj2, j10));
                        zzJ(obj, i10);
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
                    this.zzm.zzb(obj, obj2, j10);
                    break;
                case 50:
                    int i12 = zzmv.zza;
                    zznu.zzs(obj, j10, zzmd.zzb(zznu.zzf(obj, j10), zznu.zzf(obj2, j10)));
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
                    if (zzT(obj2, i11, i10)) {
                        zznu.zzs(obj, j10, zznu.zzf(obj2, j10));
                        zzK(obj, i11, i10);
                    }
                    break;
                case 60:
                case 68:
                    zzI(obj, obj2, i10);
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (zzT(obj2, i11, i10)) {
                        zznu.zzs(obj, j10, zznu.zzf(obj2, j10));
                        zzK(obj, i11, i10);
                    }
                    break;
            }
        }
        zzmv.zzC(this.zzn, obj, obj2);
        if (this.zzh) {
            this.zzo.zza(obj2);
            throw null;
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
    @Override // com.google.android.gms.internal.measurement.zzmt
    public final void zzh(Object obj, byte[] bArr, int i10, int i11, zzjn zzjnVar) throws zzll {
        int i12;
        int iZzk;
        int i13;
        Unsafe unsafe;
        int i14;
        Unsafe unsafe2;
        int i15;
        Unsafe unsafe3;
        int iZzb;
        Unsafe unsafe4;
        int i16;
        int i17;
        int i18;
        zzml<T> zzmlVar = this;
        obj = obj;
        bArr = bArr;
        i11 = i11;
        zzjnVar = zzjnVar;
        if (!zzmlVar.zzi) {
            zzc(obj, bArr, i10, i11, 0, zzjnVar);
            return;
        }
        zzG(obj);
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
                iZzk = zzjo.zzk(b10, bArr, i25, zzjnVar);
                i12 = zzjnVar.zza;
            } else {
                i12 = b10;
                iZzk = i25;
            }
            int i26 = i12 >>> 3;
            int iZzu = i26 > i21 ? zzmlVar.zzu(i26, i22 / 3) : zzmlVar.zzt(i26);
            if (iZzu == i19) {
                i13 = i26;
                unsafe = unsafe5;
                i14 = 0;
            } else {
                int i27 = i12 & 7;
                int[] iArr = zzmlVar.zzc;
                int i28 = iArr[iZzu + 1];
                int iZzx = zzx(i28);
                Unsafe unsafe6 = unsafe5;
                long j10 = i28 & i20;
                if (iZzx <= 17) {
                    int i29 = iArr[iZzu + 2];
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
                    switch (iZzx) {
                        case 0:
                            this = this;
                            i13 = i26;
                            i14 = iZzu;
                            i15 = i24;
                            unsafe3 = unsafe2;
                            if (i27 != 1) {
                                unsafe = unsafe3;
                                i24 = i15;
                            } else {
                                zznu.zzo(obj, j10, Double.longBitsToDouble(zzjo.zzp(bArr, iZzk)));
                                iZzi = iZzk + 8;
                                i23 |= i30;
                                unsafe5 = unsafe3;
                                i22 = i14;
                                i24 = i15;
                                i21 = i13;
                                i20 = 1048575;
                                i19 = -1;
                                zzmlVar = this;
                                i11 = i11;
                            }
                            break;
                        case 1:
                            i13 = i26;
                            i14 = iZzu;
                            i15 = i24;
                            unsafe3 = unsafe2;
                            if (i27 != 5) {
                                unsafe = unsafe3;
                                i24 = i15;
                            } else {
                                zznu.zzp(obj, j10, Float.intBitsToFloat(zzjo.zzb(bArr, iZzk)));
                                iZzi = iZzk + 4;
                                i23 |= i30;
                                unsafe5 = unsafe3;
                                i22 = i14;
                                i24 = i15;
                                i21 = i13;
                                i20 = 1048575;
                                i19 = -1;
                                zzmlVar = this;
                                i11 = i11;
                            }
                            break;
                        case 2:
                        case 3:
                            this = this;
                            i13 = i26;
                            i14 = iZzu;
                            i15 = i24;
                            unsafe3 = unsafe2;
                            if (i27 != 0) {
                                unsafe = unsafe3;
                                i24 = i15;
                            } else {
                                int iZzm = zzjo.zzm(bArr, iZzk, zzjnVar);
                                unsafe3.putLong(obj, j10, zzjnVar.zzb);
                                i23 |= i30;
                                unsafe5 = unsafe3;
                                i22 = i14;
                                iZzi = iZzm;
                                i24 = i15;
                                i21 = i13;
                                i20 = 1048575;
                                i19 = -1;
                                zzmlVar = this;
                                i11 = i11;
                            }
                            break;
                        case 4:
                        case 11:
                            this = this;
                            i13 = i26;
                            i14 = iZzu;
                            i15 = i24;
                            unsafe3 = unsafe2;
                            if (i27 != 0) {
                                unsafe = unsafe3;
                                i24 = i15;
                            } else {
                                iZzi = zzjo.zzj(bArr, iZzk, zzjnVar);
                                unsafe3.putInt(obj, j10, zzjnVar.zza);
                                i23 |= i30;
                                unsafe5 = unsafe3;
                                i22 = i14;
                                i24 = i15;
                                i21 = i13;
                                i20 = 1048575;
                                i19 = -1;
                                zzmlVar = this;
                                i11 = i11;
                            }
                            break;
                        case 5:
                        case 14:
                            this = this;
                            i13 = i26;
                            i14 = iZzu;
                            i15 = i24;
                            unsafe3 = unsafe2;
                            if (i27 != 1) {
                                unsafe = unsafe3;
                                i24 = i15;
                            } else {
                                unsafe3.putLong(obj, j10, zzjo.zzp(bArr, iZzk));
                                iZzi = iZzk + 8;
                                i23 |= i30;
                                unsafe5 = unsafe3;
                                i22 = i14;
                                i24 = i15;
                                i21 = i13;
                                i20 = 1048575;
                                i19 = -1;
                                zzmlVar = this;
                                i11 = i11;
                            }
                            break;
                        case 6:
                        case 13:
                            i13 = i26;
                            i14 = iZzu;
                            i15 = i24;
                            unsafe3 = unsafe2;
                            if (i27 != 5) {
                                unsafe = unsafe3;
                                i24 = i15;
                            } else {
                                unsafe3.putInt(obj, j10, zzjo.zzb(bArr, iZzk));
                                iZzi = iZzk + 4;
                                i23 |= i30;
                                unsafe5 = unsafe3;
                                i22 = i14;
                                i24 = i15;
                                i21 = i13;
                                i20 = 1048575;
                                i19 = -1;
                                zzmlVar = this;
                                i11 = i11;
                            }
                            break;
                        case 7:
                            this = this;
                            i13 = i26;
                            i14 = iZzu;
                            i15 = i24;
                            unsafe3 = unsafe2;
                            if (i27 != 0) {
                                unsafe = unsafe3;
                                i24 = i15;
                            } else {
                                iZzi = zzjo.zzm(bArr, iZzk, zzjnVar);
                                zznu.zzm(obj, j10, zzjnVar.zzb != 0);
                                i23 |= i30;
                                unsafe5 = unsafe3;
                                i22 = i14;
                                i24 = i15;
                                i21 = i13;
                                i20 = 1048575;
                                i19 = -1;
                                zzmlVar = this;
                                i11 = i11;
                            }
                            break;
                        case 8:
                            this = this;
                            i13 = i26;
                            i14 = iZzu;
                            i15 = i24;
                            unsafe3 = unsafe2;
                            if (i27 != 2) {
                                unsafe = unsafe3;
                                i24 = i15;
                            } else {
                                iZzi = (i28 & 536870912) == 0 ? zzjo.zzg(bArr, iZzk, zzjnVar) : zzjo.zzh(bArr, iZzk, zzjnVar);
                                unsafe3.putObject(obj, j10, zzjnVar.zzc);
                                i23 |= i30;
                                unsafe5 = unsafe3;
                                i22 = i14;
                                i24 = i15;
                                i21 = i13;
                                i20 = 1048575;
                                i19 = -1;
                                zzmlVar = this;
                                i11 = i11;
                            }
                            break;
                        case 9:
                            i13 = i26;
                            i14 = iZzu;
                            i15 = i24;
                            unsafe3 = unsafe2;
                            if (i27 != 2) {
                                unsafe = unsafe3;
                                i24 = i15;
                            } else {
                                this = this;
                                Object objZzD = this.zzD(obj, i14);
                                iZzi = zzjo.zzo(objZzD, this.zzB(i14), bArr, iZzk, i11, zzjnVar);
                                this.zzL(obj, i14, objZzD);
                                i23 |= i30;
                                unsafe5 = unsafe3;
                                i22 = i14;
                                i24 = i15;
                                i21 = i13;
                                i20 = 1048575;
                                i19 = -1;
                                zzmlVar = this;
                                i11 = i11;
                            }
                            break;
                        case 10:
                            i13 = i26;
                            i14 = iZzu;
                            i15 = i24;
                            unsafe3 = unsafe2;
                            if (i27 == 2) {
                                iZzi = zzjo.zza(bArr, iZzk, zzjnVar);
                                unsafe3.putObject(obj, j10, zzjnVar.zzc);
                                i23 |= i30;
                                i11 = i11;
                                unsafe5 = unsafe3;
                                i22 = i14;
                                i24 = i15;
                                i21 = i13;
                                i20 = 1048575;
                                i19 = -1;
                                zzmlVar = this;
                            }
                            unsafe = unsafe3;
                            i24 = i15;
                            break;
                        case 12:
                            i13 = i26;
                            i14 = iZzu;
                            i15 = i24;
                            unsafe3 = unsafe2;
                            if (i27 == 0) {
                                iZzi = zzjo.zzj(bArr, iZzk, zzjnVar);
                                iZzb = zzjnVar.zza;
                                unsafe3.putInt(obj, j10, iZzb);
                                i23 |= i30;
                                i11 = i11;
                                unsafe5 = unsafe3;
                                i22 = i14;
                                i24 = i15;
                                i21 = i13;
                                i20 = 1048575;
                                i19 = -1;
                                zzmlVar = this;
                            }
                            unsafe = unsafe3;
                            i24 = i15;
                            break;
                        case 15:
                            i13 = i26;
                            i14 = iZzu;
                            i15 = i24;
                            unsafe3 = unsafe2;
                            if (i27 == 0) {
                                iZzi = zzjo.zzj(bArr, iZzk, zzjnVar);
                                iZzb = zzke.zzb(zzjnVar.zza);
                                unsafe3.putInt(obj, j10, iZzb);
                                i23 |= i30;
                                i11 = i11;
                                unsafe5 = unsafe3;
                                i22 = i14;
                                i24 = i15;
                                i21 = i13;
                                i20 = 1048575;
                                i19 = -1;
                                zzmlVar = this;
                            }
                            unsafe = unsafe3;
                            i24 = i15;
                            break;
                        case 16:
                            if (i27 != 0) {
                                i13 = i26;
                                i14 = iZzu;
                                i15 = i24;
                                unsafe3 = unsafe2;
                                unsafe = unsafe3;
                                i24 = i15;
                            } else {
                                int iZzm2 = zzjo.zzm(bArr, iZzk, zzjnVar);
                                unsafe2.putLong(obj, j10, zzke.zzc(zzjnVar.zzb));
                                i23 |= i30;
                                unsafe5 = unsafe2;
                                iZzi = iZzm2;
                                i22 = iZzu;
                                i24 = i24;
                                i21 = i26;
                                i20 = 1048575;
                                i19 = -1;
                                zzmlVar = this;
                                i11 = i11;
                            }
                            break;
                        default:
                            i13 = i26;
                            i14 = iZzu;
                            i15 = i24;
                            unsafe3 = unsafe2;
                            unsafe = unsafe3;
                            i24 = i15;
                            break;
                    }
                } else {
                    i13 = i26;
                    int i32 = i24;
                    zzml<T> zzmlVar2 = zzmlVar;
                    i14 = iZzu;
                    if (iZzx != 27) {
                        if (iZzx <= 49) {
                            int i33 = iZzk;
                            i17 = i23;
                            i18 = i32;
                            unsafe = unsafe6;
                            iZzi = zzs(obj, bArr, iZzk, i11, i12, i13, i27, i14, i28, iZzx, j10, zzjnVar);
                            if (iZzi != i33) {
                                i22 = i14;
                                i21 = i13;
                                i23 = i17;
                                i24 = i18;
                            } else {
                                iZzk = iZzi;
                                i23 = i17;
                                i24 = i18;
                                iZzi = zzjo.zzi(i12, bArr, iZzk, i11, zzd(obj), zzjnVar);
                                i22 = i14;
                                i21 = i13;
                            }
                            unsafe5 = unsafe;
                        } else {
                            i16 = iZzk;
                            i17 = i23;
                            unsafe = unsafe6;
                            i18 = i32;
                            if (iZzx == 50) {
                                if (i27 == 2) {
                                    iZzi = zzq(obj, bArr, i16, i11, i14, j10, zzjnVar);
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
                                iZzi = zzjo.zzi(i12, bArr, iZzk, i11, zzd(obj), zzjnVar);
                                i22 = i14;
                                i21 = i13;
                                unsafe5 = unsafe;
                            } else {
                                iZzi = zzr(obj, bArr, i16, i11, i12, i13, i27, i28, iZzx, j10, i14, zzjnVar);
                                if (iZzi != i16) {
                                    i22 = i14;
                                    i21 = i13;
                                    i23 = i17;
                                    i24 = i18;
                                } else {
                                    iZzk = iZzi;
                                    i23 = i17;
                                    i24 = i18;
                                    iZzi = zzjo.zzi(i12, bArr, iZzk, i11, zzd(obj), zzjnVar);
                                    i22 = i14;
                                    i21 = i13;
                                }
                                unsafe5 = unsafe;
                            }
                        }
                        i20 = 1048575;
                        i19 = -1;
                        zzmlVar = this;
                    } else if (i27 == 2) {
                        zzli zzliVarZzd = (zzli) unsafe6.getObject(obj, j10);
                        if (!zzliVarZzd.zzc()) {
                            int size = zzliVarZzd.size();
                            zzliVarZzd = zzliVarZzd.zzd(size == 0 ? 10 : size + size);
                            unsafe6.putObject(obj, j10, zzliVarZzd);
                        }
                        iZzi = zzjo.zze(zzmlVar2.zzB(i14), i12, bArr, iZzk, i11, zzliVarZzd, zzjnVar);
                        i11 = i11;
                        unsafe5 = unsafe6;
                        i23 = i23;
                        i22 = i14;
                        i24 = i32;
                        i21 = i13;
                        i20 = 1048575;
                        zzmlVar = zzmlVar2;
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
                    iZzi = zzjo.zzi(i12, bArr, iZzk, i11, zzd(obj), zzjnVar);
                    i22 = i14;
                    i21 = i13;
                    unsafe5 = unsafe;
                    i20 = 1048575;
                    i19 = -1;
                    zzmlVar = this;
                }
            }
            iZzi = zzjo.zzi(i12, bArr, iZzk, i11, zzd(obj), zzjnVar);
            i22 = i14;
            i21 = i13;
            unsafe5 = unsafe;
            i20 = 1048575;
            i19 = -1;
            zzmlVar = this;
        }
        int i34 = i23;
        Unsafe unsafe7 = unsafe5;
        if (i24 != 1048575) {
            unsafe7.putInt(obj, i24, i34);
        }
        if (iZzi != i11) {
            throw zzll.zze();
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x02c8  */
    /* JADX WARN: Code duplicated, block: B:127:0x0343  */
    /* JADX WARN: Code duplicated, block: B:130:0x0356  */
    /* JADX WARN: Code duplicated, block: B:133:0x036b  */
    @Override // com.google.android.gms.internal.measurement.zzmt
    public final void zzi(Object obj, zzoc zzocVar) {
        int i10;
        double dZza;
        float fZzb;
        long jZzd;
        long jZzd2;
        int iZzc;
        long jZzd3;
        int iZzc2;
        boolean zZzw;
        int iZzc3;
        int iZzc4;
        int iZzc5;
        long jZzd4;
        int iZzc6;
        long jZzd5;
        int i11 = 1048575;
        if (this.zzi) {
            if (this.zzh) {
                this.zzo.zza(obj);
                throw null;
            }
            int length = this.zzc.length;
            for (int i12 = 0; i12 < length; i12 += 3) {
                int iZzy = zzy(i12);
                int i13 = this.zzc[i12];
                switch (zzx(iZzy)) {
                    case 0:
                        if (zzP(obj, i12)) {
                            dZza = zznu.zza(obj, iZzy & 1048575);
                            zzocVar.zzf(i13, dZza);
                        }
                        break;
                    case 1:
                        if (zzP(obj, i12)) {
                            fZzb = zznu.zzb(obj, iZzy & 1048575);
                            zzocVar.zzo(i13, fZzb);
                        }
                        break;
                    case 2:
                        if (zzP(obj, i12)) {
                            jZzd = zznu.zzd(obj, iZzy & 1048575);
                            zzocVar.zzt(i13, jZzd);
                        }
                        break;
                    case 3:
                        if (zzP(obj, i12)) {
                            jZzd2 = zznu.zzd(obj, iZzy & 1048575);
                            zzocVar.zzJ(i13, jZzd2);
                        }
                        break;
                    case 4:
                        if (zzP(obj, i12)) {
                            iZzc = zznu.zzc(obj, iZzy & 1048575);
                            zzocVar.zzr(i13, iZzc);
                        }
                        break;
                    case 5:
                        if (zzP(obj, i12)) {
                            jZzd3 = zznu.zzd(obj, iZzy & 1048575);
                            zzocVar.zzm(i13, jZzd3);
                        }
                        break;
                    case 6:
                        if (zzP(obj, i12)) {
                            iZzc2 = zznu.zzc(obj, iZzy & 1048575);
                            zzocVar.zzk(i13, iZzc2);
                        }
                        break;
                    case 7:
                        if (zzP(obj, i12)) {
                            zZzw = zznu.zzw(obj, iZzy & 1048575);
                            zzocVar.zzb(i13, zZzw);
                        }
                        break;
                    case 8:
                        if (zzP(obj, i12)) {
                            zzV(i13, zznu.zzf(obj, iZzy & 1048575), zzocVar);
                        }
                        break;
                    case 9:
                        if (zzP(obj, i12)) {
                            zzocVar.zzv(i13, zznu.zzf(obj, iZzy & 1048575), zzB(i12));
                        }
                        break;
                    case 10:
                        if (zzP(obj, i12)) {
                            zzocVar.zzd(i13, (zzka) zznu.zzf(obj, iZzy & 1048575));
                        }
                        break;
                    case 11:
                        if (zzP(obj, i12)) {
                            iZzc3 = zznu.zzc(obj, iZzy & 1048575);
                            zzocVar.zzH(i13, iZzc3);
                        }
                        break;
                    case 12:
                        if (zzP(obj, i12)) {
                            iZzc4 = zznu.zzc(obj, iZzy & 1048575);
                            zzocVar.zzi(i13, iZzc4);
                        }
                        break;
                    case 13:
                        if (zzP(obj, i12)) {
                            iZzc5 = zznu.zzc(obj, iZzy & 1048575);
                            zzocVar.zzw(i13, iZzc5);
                        }
                        break;
                    case 14:
                        if (zzP(obj, i12)) {
                            jZzd4 = zznu.zzd(obj, iZzy & 1048575);
                            zzocVar.zzy(i13, jZzd4);
                        }
                        break;
                    case 15:
                        if (zzP(obj, i12)) {
                            iZzc6 = zznu.zzc(obj, iZzy & 1048575);
                            zzocVar.zzA(i13, iZzc6);
                        }
                        break;
                    case 16:
                        if (zzP(obj, i12)) {
                            jZzd5 = zznu.zzd(obj, iZzy & 1048575);
                            zzocVar.zzC(i13, jZzd5);
                        }
                        break;
                    case 17:
                        if (zzP(obj, i12)) {
                            zzocVar.zzq(i13, zznu.zzf(obj, iZzy & 1048575), zzB(i12));
                        }
                        break;
                    case 18:
                        zzmv.zzG(i13, (List) zznu.zzf(obj, iZzy & 1048575), zzocVar, false);
                        break;
                    case 19:
                        zzmv.zzK(i13, (List) zznu.zzf(obj, iZzy & 1048575), zzocVar, false);
                        break;
                    case 20:
                        zzmv.zzN(i13, (List) zznu.zzf(obj, iZzy & 1048575), zzocVar, false);
                        break;
                    case 21:
                        zzmv.zzV(i13, (List) zznu.zzf(obj, iZzy & 1048575), zzocVar, false);
                        break;
                    case 22:
                        zzmv.zzM(i13, (List) zznu.zzf(obj, iZzy & 1048575), zzocVar, false);
                        break;
                    case 23:
                        zzmv.zzJ(i13, (List) zznu.zzf(obj, iZzy & 1048575), zzocVar, false);
                        break;
                    case 24:
                        zzmv.zzI(i13, (List) zznu.zzf(obj, iZzy & 1048575), zzocVar, false);
                        break;
                    case 25:
                        zzmv.zzE(i13, (List) zznu.zzf(obj, iZzy & 1048575), zzocVar, false);
                        break;
                    case 26:
                        zzmv.zzT(i13, (List) zznu.zzf(obj, iZzy & 1048575), zzocVar);
                        break;
                    case 27:
                        zzmv.zzO(i13, (List) zznu.zzf(obj, iZzy & 1048575), zzocVar, zzB(i12));
                        break;
                    case 28:
                        zzmv.zzF(i13, (List) zznu.zzf(obj, iZzy & 1048575), zzocVar);
                        break;
                    case 29:
                        zzmv.zzU(i13, (List) zznu.zzf(obj, iZzy & 1048575), zzocVar, false);
                        break;
                    case 30:
                        zzmv.zzH(i13, (List) zznu.zzf(obj, iZzy & 1048575), zzocVar, false);
                        break;
                    case 31:
                        zzmv.zzP(i13, (List) zznu.zzf(obj, iZzy & 1048575), zzocVar, false);
                        break;
                    case 32:
                        zzmv.zzQ(i13, (List) zznu.zzf(obj, iZzy & 1048575), zzocVar, false);
                        break;
                    case 33:
                        zzmv.zzR(i13, (List) zznu.zzf(obj, iZzy & 1048575), zzocVar, false);
                        break;
                    case 34:
                        zzmv.zzS(i13, (List) zznu.zzf(obj, iZzy & 1048575), zzocVar, false);
                        break;
                    case 35:
                        zzmv.zzG(i13, (List) zznu.zzf(obj, iZzy & 1048575), zzocVar, true);
                        break;
                    case 36:
                        zzmv.zzK(i13, (List) zznu.zzf(obj, iZzy & 1048575), zzocVar, true);
                        break;
                    case 37:
                        zzmv.zzN(i13, (List) zznu.zzf(obj, iZzy & 1048575), zzocVar, true);
                        break;
                    case 38:
                        zzmv.zzV(i13, (List) zznu.zzf(obj, iZzy & 1048575), zzocVar, true);
                        break;
                    case 39:
                        zzmv.zzM(i13, (List) zznu.zzf(obj, iZzy & 1048575), zzocVar, true);
                        break;
                    case 40:
                        zzmv.zzJ(i13, (List) zznu.zzf(obj, iZzy & 1048575), zzocVar, true);
                        break;
                    case 41:
                        zzmv.zzI(i13, (List) zznu.zzf(obj, iZzy & 1048575), zzocVar, true);
                        break;
                    case 42:
                        zzmv.zzE(i13, (List) zznu.zzf(obj, iZzy & 1048575), zzocVar, true);
                        break;
                    case 43:
                        zzmv.zzU(i13, (List) zznu.zzf(obj, iZzy & 1048575), zzocVar, true);
                        break;
                    case 44:
                        zzmv.zzH(i13, (List) zznu.zzf(obj, iZzy & 1048575), zzocVar, true);
                        break;
                    case 45:
                        zzmv.zzP(i13, (List) zznu.zzf(obj, iZzy & 1048575), zzocVar, true);
                        break;
                    case 46:
                        zzmv.zzQ(i13, (List) zznu.zzf(obj, iZzy & 1048575), zzocVar, true);
                        break;
                    case 47:
                        zzmv.zzR(i13, (List) zznu.zzf(obj, iZzy & 1048575), zzocVar, true);
                        break;
                    case 48:
                        zzmv.zzS(i13, (List) zznu.zzf(obj, iZzy & 1048575), zzocVar, true);
                        break;
                    case 49:
                        zzmv.zzL(i13, (List) zznu.zzf(obj, iZzy & 1048575), zzocVar, zzB(i12));
                        break;
                    case 50:
                        zzN(zzocVar, i13, zznu.zzf(obj, iZzy & 1048575), i12);
                        break;
                    case 51:
                        if (zzT(obj, i13, i12)) {
                            dZza = zzm(obj, iZzy & 1048575);
                            zzocVar.zzf(i13, dZza);
                        }
                        break;
                    case 52:
                        if (zzT(obj, i13, i12)) {
                            fZzb = zzn(obj, iZzy & 1048575);
                            zzocVar.zzo(i13, fZzb);
                        }
                        break;
                    case 53:
                        if (zzT(obj, i13, i12)) {
                            jZzd = zzz(obj, iZzy & 1048575);
                            zzocVar.zzt(i13, jZzd);
                        }
                        break;
                    case 54:
                        if (zzT(obj, i13, i12)) {
                            jZzd2 = zzz(obj, iZzy & 1048575);
                            zzocVar.zzJ(i13, jZzd2);
                        }
                        break;
                    case 55:
                        if (zzT(obj, i13, i12)) {
                            iZzc = zzp(obj, iZzy & 1048575);
                            zzocVar.zzr(i13, iZzc);
                        }
                        break;
                    case 56:
                        if (zzT(obj, i13, i12)) {
                            jZzd3 = zzz(obj, iZzy & 1048575);
                            zzocVar.zzm(i13, jZzd3);
                        }
                        break;
                    case 57:
                        if (zzT(obj, i13, i12)) {
                            iZzc2 = zzp(obj, iZzy & 1048575);
                            zzocVar.zzk(i13, iZzc2);
                        }
                        break;
                    case 58:
                        if (zzT(obj, i13, i12)) {
                            zZzw = zzU(obj, iZzy & 1048575);
                            zzocVar.zzb(i13, zZzw);
                        }
                        break;
                    case 59:
                        if (zzT(obj, i13, i12)) {
                            zzV(i13, zznu.zzf(obj, iZzy & 1048575), zzocVar);
                        }
                        break;
                    case 60:
                        if (zzT(obj, i13, i12)) {
                            zzocVar.zzv(i13, zznu.zzf(obj, iZzy & 1048575), zzB(i12));
                        }
                        break;
                    case 61:
                        if (zzT(obj, i13, i12)) {
                            zzocVar.zzd(i13, (zzka) zznu.zzf(obj, iZzy & 1048575));
                        }
                        break;
                    case 62:
                        if (zzT(obj, i13, i12)) {
                            iZzc3 = zzp(obj, iZzy & 1048575);
                            zzocVar.zzH(i13, iZzc3);
                        }
                        break;
                    case 63:
                        if (zzT(obj, i13, i12)) {
                            iZzc4 = zzp(obj, iZzy & 1048575);
                            zzocVar.zzi(i13, iZzc4);
                        }
                        break;
                    case 64:
                        if (zzT(obj, i13, i12)) {
                            iZzc5 = zzp(obj, iZzy & 1048575);
                            zzocVar.zzw(i13, iZzc5);
                        }
                        break;
                    case 65:
                        if (zzT(obj, i13, i12)) {
                            jZzd4 = zzz(obj, iZzy & 1048575);
                            zzocVar.zzy(i13, jZzd4);
                        }
                        break;
                    case 66:
                        if (zzT(obj, i13, i12)) {
                            iZzc6 = zzp(obj, iZzy & 1048575);
                            zzocVar.zzA(i13, iZzc6);
                        }
                        break;
                    case 67:
                        if (zzT(obj, i13, i12)) {
                            jZzd5 = zzz(obj, iZzy & 1048575);
                            zzocVar.zzC(i13, jZzd5);
                        }
                        break;
                    case 68:
                        if (zzT(obj, i13, i12)) {
                            zzocVar.zzq(i13, zznu.zzf(obj, iZzy & 1048575), zzB(i12));
                        }
                        break;
                }
            }
        } else {
            if (this.zzh) {
                this.zzo.zza(obj);
                throw null;
            }
            int length2 = this.zzc.length;
            Unsafe unsafe = zzb;
            int i14 = 0;
            int i15 = 1048575;
            int i16 = 0;
            while (i14 < length2) {
                int iZzy2 = zzy(i14);
                int[] iArr = this.zzc;
                int i17 = iArr[i14];
                int iZzx = zzx(iZzy2);
                if (iZzx <= 17) {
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
                long j10 = iZzy2 & i11;
                switch (iZzx) {
                    case 0:
                        if ((i16 & i10) != 0) {
                            zzocVar.zzf(i17, zznu.zza(obj, j10));
                        }
                        i14 += 3;
                        i11 = 1048575;
                        break;
                    case 1:
                        if ((i16 & i10) != 0) {
                            zzocVar.zzo(i17, zznu.zzb(obj, j10));
                        }
                        i14 += 3;
                        i11 = 1048575;
                        break;
                    case 2:
                        if ((i16 & i10) != 0) {
                            zzocVar.zzt(i17, unsafe.getLong(obj, j10));
                        }
                        i14 += 3;
                        i11 = 1048575;
                        break;
                    case 3:
                        if ((i16 & i10) != 0) {
                            zzocVar.zzJ(i17, unsafe.getLong(obj, j10));
                        }
                        i14 += 3;
                        i11 = 1048575;
                        break;
                    case 4:
                        if ((i16 & i10) != 0) {
                            zzocVar.zzr(i17, unsafe.getInt(obj, j10));
                        }
                        i14 += 3;
                        i11 = 1048575;
                        break;
                    case 5:
                        if ((i16 & i10) != 0) {
                            zzocVar.zzm(i17, unsafe.getLong(obj, j10));
                        }
                        i14 += 3;
                        i11 = 1048575;
                        break;
                    case 6:
                        if ((i16 & i10) != 0) {
                            zzocVar.zzk(i17, unsafe.getInt(obj, j10));
                        }
                        i14 += 3;
                        i11 = 1048575;
                        break;
                    case 7:
                        if ((i16 & i10) != 0) {
                            zzocVar.zzb(i17, zznu.zzw(obj, j10));
                        }
                        i14 += 3;
                        i11 = 1048575;
                        break;
                    case 8:
                        if ((i16 & i10) != 0) {
                            zzV(i17, unsafe.getObject(obj, j10), zzocVar);
                        }
                        i14 += 3;
                        i11 = 1048575;
                        break;
                    case 9:
                        if ((i16 & i10) != 0) {
                            zzocVar.zzv(i17, unsafe.getObject(obj, j10), zzB(i14));
                        }
                        i14 += 3;
                        i11 = 1048575;
                        break;
                    case 10:
                        if ((i16 & i10) != 0) {
                            zzocVar.zzd(i17, (zzka) unsafe.getObject(obj, j10));
                        }
                        i14 += 3;
                        i11 = 1048575;
                        break;
                    case 11:
                        if ((i16 & i10) != 0) {
                            zzocVar.zzH(i17, unsafe.getInt(obj, j10));
                        }
                        i14 += 3;
                        i11 = 1048575;
                        break;
                    case 12:
                        if ((i16 & i10) != 0) {
                            zzocVar.zzi(i17, unsafe.getInt(obj, j10));
                        }
                        i14 += 3;
                        i11 = 1048575;
                        break;
                    case 13:
                        if ((i16 & i10) != 0) {
                            zzocVar.zzw(i17, unsafe.getInt(obj, j10));
                        }
                        i14 += 3;
                        i11 = 1048575;
                        break;
                    case 14:
                        if ((i16 & i10) != 0) {
                            zzocVar.zzy(i17, unsafe.getLong(obj, j10));
                        }
                        i14 += 3;
                        i11 = 1048575;
                        break;
                    case 15:
                        if ((i16 & i10) != 0) {
                            zzocVar.zzA(i17, unsafe.getInt(obj, j10));
                        }
                        i14 += 3;
                        i11 = 1048575;
                        break;
                    case 16:
                        if ((i16 & i10) != 0) {
                            zzocVar.zzC(i17, unsafe.getLong(obj, j10));
                        }
                        i14 += 3;
                        i11 = 1048575;
                        break;
                    case 17:
                        if ((i16 & i10) != 0) {
                            zzocVar.zzq(i17, unsafe.getObject(obj, j10), zzB(i14));
                        }
                        i14 += 3;
                        i11 = 1048575;
                        break;
                    case 18:
                        zzmv.zzG(this.zzc[i14], (List) unsafe.getObject(obj, j10), zzocVar, false);
                        i14 += 3;
                        i11 = 1048575;
                        break;
                    case 19:
                        zzmv.zzK(this.zzc[i14], (List) unsafe.getObject(obj, j10), zzocVar, false);
                        i14 += 3;
                        i11 = 1048575;
                        break;
                    case 20:
                        zzmv.zzN(this.zzc[i14], (List) unsafe.getObject(obj, j10), zzocVar, false);
                        i14 += 3;
                        i11 = 1048575;
                        break;
                    case 21:
                        zzmv.zzV(this.zzc[i14], (List) unsafe.getObject(obj, j10), zzocVar, false);
                        i14 += 3;
                        i11 = 1048575;
                        break;
                    case 22:
                        zzmv.zzM(this.zzc[i14], (List) unsafe.getObject(obj, j10), zzocVar, false);
                        i14 += 3;
                        i11 = 1048575;
                        break;
                    case 23:
                        zzmv.zzJ(this.zzc[i14], (List) unsafe.getObject(obj, j10), zzocVar, false);
                        i14 += 3;
                        i11 = 1048575;
                        break;
                    case 24:
                        zzmv.zzI(this.zzc[i14], (List) unsafe.getObject(obj, j10), zzocVar, false);
                        i14 += 3;
                        i11 = 1048575;
                        break;
                    case 25:
                        zzmv.zzE(this.zzc[i14], (List) unsafe.getObject(obj, j10), zzocVar, false);
                        i14 += 3;
                        i11 = 1048575;
                        break;
                    case 26:
                        zzmv.zzT(this.zzc[i14], (List) unsafe.getObject(obj, j10), zzocVar);
                        break;
                    case 27:
                        zzmv.zzO(this.zzc[i14], (List) unsafe.getObject(obj, j10), zzocVar, zzB(i14));
                        break;
                    case 28:
                        zzmv.zzF(this.zzc[i14], (List) unsafe.getObject(obj, j10), zzocVar);
                        break;
                    case 29:
                        zzmv.zzU(this.zzc[i14], (List) unsafe.getObject(obj, j10), zzocVar, false);
                        break;
                    case 30:
                        zzmv.zzH(this.zzc[i14], (List) unsafe.getObject(obj, j10), zzocVar, false);
                        break;
                    case 31:
                        zzmv.zzP(this.zzc[i14], (List) unsafe.getObject(obj, j10), zzocVar, false);
                        break;
                    case 32:
                        zzmv.zzQ(this.zzc[i14], (List) unsafe.getObject(obj, j10), zzocVar, false);
                        break;
                    case 33:
                        zzmv.zzR(this.zzc[i14], (List) unsafe.getObject(obj, j10), zzocVar, false);
                        break;
                    case 34:
                        zzmv.zzS(this.zzc[i14], (List) unsafe.getObject(obj, j10), zzocVar, false);
                        break;
                    case 35:
                        zzmv.zzG(this.zzc[i14], (List) unsafe.getObject(obj, j10), zzocVar, true);
                        break;
                    case 36:
                        zzmv.zzK(this.zzc[i14], (List) unsafe.getObject(obj, j10), zzocVar, true);
                        break;
                    case 37:
                        zzmv.zzN(this.zzc[i14], (List) unsafe.getObject(obj, j10), zzocVar, true);
                        break;
                    case 38:
                        zzmv.zzV(this.zzc[i14], (List) unsafe.getObject(obj, j10), zzocVar, true);
                        break;
                    case 39:
                        zzmv.zzM(this.zzc[i14], (List) unsafe.getObject(obj, j10), zzocVar, true);
                        break;
                    case 40:
                        zzmv.zzJ(this.zzc[i14], (List) unsafe.getObject(obj, j10), zzocVar, true);
                        break;
                    case 41:
                        zzmv.zzI(this.zzc[i14], (List) unsafe.getObject(obj, j10), zzocVar, true);
                        break;
                    case 42:
                        zzmv.zzE(this.zzc[i14], (List) unsafe.getObject(obj, j10), zzocVar, true);
                        break;
                    case 43:
                        zzmv.zzU(this.zzc[i14], (List) unsafe.getObject(obj, j10), zzocVar, true);
                        break;
                    case 44:
                        zzmv.zzH(this.zzc[i14], (List) unsafe.getObject(obj, j10), zzocVar, true);
                        break;
                    case 45:
                        zzmv.zzP(this.zzc[i14], (List) unsafe.getObject(obj, j10), zzocVar, true);
                        break;
                    case 46:
                        zzmv.zzQ(this.zzc[i14], (List) unsafe.getObject(obj, j10), zzocVar, true);
                        break;
                    case 47:
                        zzmv.zzR(this.zzc[i14], (List) unsafe.getObject(obj, j10), zzocVar, true);
                        break;
                    case 48:
                        zzmv.zzS(this.zzc[i14], (List) unsafe.getObject(obj, j10), zzocVar, true);
                        break;
                    case 49:
                        zzmv.zzL(this.zzc[i14], (List) unsafe.getObject(obj, j10), zzocVar, zzB(i14));
                        break;
                    case 50:
                        zzN(zzocVar, i17, unsafe.getObject(obj, j10), i14);
                        break;
                    case 51:
                        if (zzT(obj, i17, i14)) {
                            zzocVar.zzf(i17, zzm(obj, j10));
                        }
                        break;
                    case 52:
                        if (zzT(obj, i17, i14)) {
                            zzocVar.zzo(i17, zzn(obj, j10));
                        }
                        break;
                    case 53:
                        if (zzT(obj, i17, i14)) {
                            zzocVar.zzt(i17, zzz(obj, j10));
                        }
                        break;
                    case 54:
                        if (zzT(obj, i17, i14)) {
                            zzocVar.zzJ(i17, zzz(obj, j10));
                        }
                        break;
                    case 55:
                        if (zzT(obj, i17, i14)) {
                            zzocVar.zzr(i17, zzp(obj, j10));
                        }
                        break;
                    case 56:
                        if (zzT(obj, i17, i14)) {
                            zzocVar.zzm(i17, zzz(obj, j10));
                        }
                        break;
                    case 57:
                        if (zzT(obj, i17, i14)) {
                            zzocVar.zzk(i17, zzp(obj, j10));
                        }
                        break;
                    case 58:
                        if (zzT(obj, i17, i14)) {
                            zzocVar.zzb(i17, zzU(obj, j10));
                        }
                        break;
                    case 59:
                        if (zzT(obj, i17, i14)) {
                            zzV(i17, unsafe.getObject(obj, j10), zzocVar);
                        }
                        break;
                    case 60:
                        if (zzT(obj, i17, i14)) {
                            zzocVar.zzv(i17, unsafe.getObject(obj, j10), zzB(i14));
                        }
                        break;
                    case 61:
                        if (zzT(obj, i17, i14)) {
                            zzocVar.zzd(i17, (zzka) unsafe.getObject(obj, j10));
                        }
                        break;
                    case 62:
                        if (zzT(obj, i17, i14)) {
                            zzocVar.zzH(i17, zzp(obj, j10));
                        }
                        break;
                    case 63:
                        if (zzT(obj, i17, i14)) {
                            zzocVar.zzi(i17, zzp(obj, j10));
                        }
                        break;
                    case 64:
                        if (zzT(obj, i17, i14)) {
                            zzocVar.zzw(i17, zzp(obj, j10));
                        }
                        break;
                    case 65:
                        if (zzT(obj, i17, i14)) {
                            zzocVar.zzy(i17, zzz(obj, j10));
                        }
                        break;
                    case 66:
                        if (zzT(obj, i17, i14)) {
                            zzocVar.zzA(i17, zzp(obj, j10));
                        }
                        break;
                    case 67:
                        if (zzT(obj, i17, i14)) {
                            zzocVar.zzC(i17, zzz(obj, j10));
                        }
                        break;
                    case 68:
                        if (zzT(obj, i17, i14)) {
                            zzocVar.zzq(i17, unsafe.getObject(obj, j10), zzB(i14));
                        }
                        break;
                }
                i14 += 3;
                i11 = 1048575;
            }
        }
        zznk zznkVar = this.zzn;
        zznkVar.zzi(zznkVar.zzd(obj), zzocVar);
    }

    @Override // com.google.android.gms.internal.measurement.zzmt
    public final boolean zzj(Object obj, Object obj2) {
        int length = this.zzc.length;
        for (int i10 = 0; i10 < length; i10 += 3) {
            int iZzy = zzy(i10);
            long j10 = iZzy & 1048575;
            switch (zzx(iZzy)) {
                case 0:
                    if (!zzO(obj, obj2, i10) || Double.doubleToLongBits(zznu.zza(obj, j10)) != Double.doubleToLongBits(zznu.zza(obj2, j10))) {
                        return false;
                    }
                    break;
                    break;
                case 1:
                    if (!zzO(obj, obj2, i10) || Float.floatToIntBits(zznu.zzb(obj, j10)) != Float.floatToIntBits(zznu.zzb(obj2, j10))) {
                        return false;
                    }
                    break;
                    break;
                case 2:
                    if (!zzO(obj, obj2, i10) || zznu.zzd(obj, j10) != zznu.zzd(obj2, j10)) {
                        return false;
                    }
                    break;
                    break;
                case 3:
                    if (!zzO(obj, obj2, i10) || zznu.zzd(obj, j10) != zznu.zzd(obj2, j10)) {
                        return false;
                    }
                    break;
                    break;
                case 4:
                    if (!zzO(obj, obj2, i10) || zznu.zzc(obj, j10) != zznu.zzc(obj2, j10)) {
                        return false;
                    }
                    break;
                    break;
                case 5:
                    if (!zzO(obj, obj2, i10) || zznu.zzd(obj, j10) != zznu.zzd(obj2, j10)) {
                        return false;
                    }
                    break;
                    break;
                case 6:
                    if (!zzO(obj, obj2, i10) || zznu.zzc(obj, j10) != zznu.zzc(obj2, j10)) {
                        return false;
                    }
                    break;
                    break;
                case 7:
                    if (!zzO(obj, obj2, i10) || zznu.zzw(obj, j10) != zznu.zzw(obj2, j10)) {
                        return false;
                    }
                    break;
                    break;
                case 8:
                    if (!zzO(obj, obj2, i10) || !zzmv.zzW(zznu.zzf(obj, j10), zznu.zzf(obj2, j10))) {
                        return false;
                    }
                    break;
                    break;
                case 9:
                    if (!zzO(obj, obj2, i10) || !zzmv.zzW(zznu.zzf(obj, j10), zznu.zzf(obj2, j10))) {
                        return false;
                    }
                    break;
                    break;
                case 10:
                    if (!zzO(obj, obj2, i10) || !zzmv.zzW(zznu.zzf(obj, j10), zznu.zzf(obj2, j10))) {
                        return false;
                    }
                    break;
                    break;
                case 11:
                    if (!zzO(obj, obj2, i10) || zznu.zzc(obj, j10) != zznu.zzc(obj2, j10)) {
                        return false;
                    }
                    break;
                    break;
                case 12:
                    if (!zzO(obj, obj2, i10) || zznu.zzc(obj, j10) != zznu.zzc(obj2, j10)) {
                        return false;
                    }
                    break;
                    break;
                case 13:
                    if (!zzO(obj, obj2, i10) || zznu.zzc(obj, j10) != zznu.zzc(obj2, j10)) {
                        return false;
                    }
                    break;
                    break;
                case 14:
                    if (!zzO(obj, obj2, i10) || zznu.zzd(obj, j10) != zznu.zzd(obj2, j10)) {
                        return false;
                    }
                    break;
                    break;
                case 15:
                    if (!zzO(obj, obj2, i10) || zznu.zzc(obj, j10) != zznu.zzc(obj2, j10)) {
                        return false;
                    }
                    break;
                    break;
                case 16:
                    if (!zzO(obj, obj2, i10) || zznu.zzd(obj, j10) != zznu.zzd(obj2, j10)) {
                        return false;
                    }
                    break;
                    break;
                case 17:
                    if (!zzO(obj, obj2, i10) || !zzmv.zzW(zznu.zzf(obj, j10), zznu.zzf(obj2, j10))) {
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
                    if (!zzmv.zzW(zznu.zzf(obj, j10), zznu.zzf(obj2, j10))) {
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
                    long jZzv = zzv(i10) & 1048575;
                    if (zznu.zzc(obj, jZzv) != zznu.zzc(obj2, jZzv) || !zzmv.zzW(zznu.zzf(obj, j10), zznu.zzf(obj2, j10))) {
                        return false;
                    }
                    break;
                    break;
            }
        }
        if (!this.zzn.zzd(obj).equals(this.zzn.zzd(obj2))) {
            return false;
        }
        if (!this.zzh) {
            return true;
        }
        this.zzo.zza(obj);
        this.zzo.zza(obj2);
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:44:0x00af  */
    /* JADX WARN: Code duplicated, block: B:47:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:50:0x00c5 A[LOOP:1: B:45:0x00b4->B:50:0x00c5, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:66:0x00c4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:70:0x00e3 A[SYNTHETIC] */
    @Override // com.google.android.gms.internal.measurement.zzmt
    public final boolean zzk(Object obj) {
        int i10;
        int i11;
        List list;
        zzmt zzmtVarZzB;
        int i12;
        int i13 = 1048575;
        int i14 = 0;
        int i15 = 0;
        while (i15 < this.zzk) {
            int i16 = this.zzj[i15];
            int i17 = this.zzc[i16];
            int iZzy = zzy(i16);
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
            if ((268435456 & iZzy) != 0 && !zzQ(obj, i16, i10, i11, i20)) {
                return false;
            }
            int iZzx = zzx(iZzy);
            if (iZzx == 9 || iZzx == 17) {
                if (zzQ(obj, i16, i10, i11, i20) && !zzR(obj, iZzy, zzB(i16))) {
                    return false;
                }
            } else if (iZzx == 27) {
                list = (List) zznu.zzf(obj, iZzy & 1048575);
                if (list.isEmpty()) {
                    continue;
                } else {
                    zzmtVarZzB = zzB(i16);
                    for (i12 = 0; i12 < list.size(); i12++) {
                        if (!zzmtVarZzB.zzk(list.get(i12))) {
                            return false;
                        }
                    }
                }
            } else if (iZzx == 60 || iZzx == 68) {
                if (zzT(obj, i17, i16) && !zzR(obj, iZzy, zzB(i16))) {
                    return false;
                }
            } else if (iZzx == 49) {
                list = (List) zznu.zzf(obj, iZzy & 1048575);
                if (list.isEmpty()) {
                    zzmtVarZzB = zzB(i16);
                    while (i12 < list.size()) {
                        if (!zzmtVarZzB.zzk(list.get(i12))) {
                            return false;
                        }
                    }
                } else {
                    continue;
                }
            } else if (iZzx == 50 && !((zzmc) zznu.zzf(obj, iZzy & 1048575)).isEmpty()) {
                throw null;
            }
            i15++;
            i13 = i10;
            i14 = i11;
        }
        if (!this.zzh) {
            return true;
        }
        this.zzo.zza(obj);
        throw null;
    }
}
