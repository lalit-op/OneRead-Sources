package com.google.android.gms.internal.measurement;

import a.a;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes2.dex */
final class zzmk {
    private static final char[] zza;

    static {
        char[] cArr = new char[80];
        zza = cArr;
        Arrays.fill(cArr, ' ');
    }

    public static String zza(zzmi zzmiVar, String str) {
        StringBuilder sbK = a.k("# ", str);
        zzd(zzmiVar, sbK, 0);
        return sbK.toString();
    }

    public static void zzb(StringBuilder sb2, int i10, String str, Object obj) {
        if (obj instanceof List) {
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                zzb(sb2, i10, str, it.next());
            }
            return;
        }
        if (obj instanceof Map) {
            Iterator it2 = ((Map) obj).entrySet().iterator();
            while (it2.hasNext()) {
                zzb(sb2, i10, str, (Map.Entry) it2.next());
            }
            return;
        }
        sb2.append('\n');
        zzc(i10, sb2);
        if (!str.isEmpty()) {
            StringBuilder sb3 = new StringBuilder();
            sb3.append(Character.toLowerCase(str.charAt(0)));
            for (int i11 = 1; i11 < str.length(); i11++) {
                char cCharAt = str.charAt(i11);
                if (Character.isUpperCase(cCharAt)) {
                    sb3.append("_");
                }
                sb3.append(Character.toLowerCase(cCharAt));
            }
            str = sb3.toString();
        }
        sb2.append(str);
        if (obj instanceof String) {
            sb2.append(": \"");
            sb2.append(zzni.zza(new zzjx(((String) obj).getBytes(zzlj.zzb))));
            sb2.append('\"');
            return;
        }
        if (obj instanceof zzka) {
            sb2.append(": \"");
            sb2.append(zzni.zza((zzka) obj));
            sb2.append('\"');
            return;
        }
        if (obj instanceof zzlb) {
            sb2.append(" {");
            zzd((zzlb) obj, sb2, i10 + 2);
            sb2.append("\n");
            zzc(i10, sb2);
            sb2.append("}");
            return;
        }
        if (!(obj instanceof Map.Entry)) {
            sb2.append(": ");
            sb2.append(obj);
            return;
        }
        sb2.append(" {");
        Map.Entry entry = (Map.Entry) obj;
        int i12 = i10 + 2;
        zzb(sb2, i12, "key", entry.getKey());
        zzb(sb2, i12, "value", entry.getValue());
        sb2.append("\n");
        zzc(i10, sb2);
        sb2.append("}");
    }

    private static void zzc(int i10, StringBuilder sb2) {
        while (i10 > 0) {
            int i11 = 80;
            if (i10 <= 80) {
                i11 = i10;
            }
            sb2.append(zza, 0, i11);
            i10 -= i11;
        }
    }

    /* JADX WARN: Code duplicated, block: B:103:0x01f4  */
    private static void zzd(zzmi zzmiVar, StringBuilder sb2, int i10) {
        int i11;
        Object obj;
        Method method;
        String strSubstring;
        Object objZzbK;
        Method method2;
        HashSet hashSet = new HashSet();
        HashMap map = new HashMap();
        TreeMap treeMap = new TreeMap();
        Method[] declaredMethods = zzmiVar.getClass().getDeclaredMethods();
        int length = declaredMethods.length;
        int i12 = 0;
        while (true) {
            i11 = 3;
            if (i12 >= length) {
                break;
            }
            Method method3 = declaredMethods[i12];
            if (!Modifier.isStatic(method3.getModifiers()) && method3.getName().length() >= 3) {
                if (method3.getName().startsWith("set")) {
                    hashSet.add(method3.getName());
                } else if (Modifier.isPublic(method3.getModifiers()) && method3.getParameterTypes().length == 0) {
                    if (method3.getName().startsWith("has")) {
                        map.put(method3.getName(), method3);
                    } else if (method3.getName().startsWith("get")) {
                        treeMap.put(method3.getName(), method3);
                    }
                }
            }
            i12++;
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            String strSubstring2 = ((String) entry.getKey()).substring(i11);
            if (!strSubstring2.endsWith("List") || strSubstring2.endsWith("OrBuilderList") || strSubstring2.equals("List") || (method2 = (Method) entry.getValue()) == null || !method2.getReturnType().equals(List.class)) {
                if (strSubstring2.endsWith("Map") && !strSubstring2.equals("Map") && (method = (Method) entry.getValue()) != null && method.getReturnType().equals(Map.class) && !method.isAnnotationPresent(Deprecated.class) && Modifier.isPublic(method.getModifiers())) {
                    strSubstring = strSubstring2.substring(0, strSubstring2.length() - 3);
                    objZzbK = zzlb.zzbK(method, zzmiVar, new Object[0]);
                } else if (hashSet.contains("set".concat(strSubstring2)) && (!strSubstring2.endsWith("Bytes") || !treeMap.containsKey("get".concat(String.valueOf(strSubstring2.substring(0, strSubstring2.length() - 5)))))) {
                    Method method4 = (Method) entry.getValue();
                    Method method5 = (Method) map.get("has".concat(strSubstring2));
                    if (method4 != null) {
                        Object objZzbK2 = zzlb.zzbK(method4, zzmiVar, new Object[0]);
                        if (method5 == null) {
                            if (objZzbK2 instanceof Boolean) {
                                if (((Boolean) objZzbK2).booleanValue()) {
                                    zzb(sb2, i10, strSubstring2, objZzbK2);
                                }
                            } else if (objZzbK2 instanceof Integer) {
                                if (((Integer) objZzbK2).intValue() != 0) {
                                    zzb(sb2, i10, strSubstring2, objZzbK2);
                                }
                            } else if (objZzbK2 instanceof Float) {
                                if (Float.floatToRawIntBits(((Float) objZzbK2).floatValue()) != 0) {
                                    zzb(sb2, i10, strSubstring2, objZzbK2);
                                }
                            } else if (!(objZzbK2 instanceof Double)) {
                                if (objZzbK2 instanceof String) {
                                    obj = "";
                                } else if (objZzbK2 instanceof zzka) {
                                    obj = zzka.zzb;
                                } else if (objZzbK2 instanceof zzmi) {
                                    if (objZzbK2 != ((zzmi) objZzbK2).zzbV()) {
                                        zzb(sb2, i10, strSubstring2, objZzbK2);
                                    }
                                } else if (!(objZzbK2 instanceof Enum) || ((Enum) objZzbK2).ordinal() != 0) {
                                    zzb(sb2, i10, strSubstring2, objZzbK2);
                                }
                                if (!objZzbK2.equals(obj)) {
                                    zzb(sb2, i10, strSubstring2, objZzbK2);
                                }
                            } else if (Double.doubleToRawLongBits(((Double) objZzbK2).doubleValue()) != 0) {
                                zzb(sb2, i10, strSubstring2, objZzbK2);
                            }
                        } else if (((Boolean) zzlb.zzbK(method5, zzmiVar, new Object[0])).booleanValue()) {
                            zzb(sb2, i10, strSubstring2, objZzbK2);
                        }
                    }
                }
                i11 = 3;
            } else {
                strSubstring = strSubstring2.substring(0, strSubstring2.length() - 4);
                objZzbK = zzlb.zzbK(method2, zzmiVar, new Object[0]);
            }
            zzb(sb2, i10, strSubstring, objZzbK);
            i11 = 3;
        }
        if (zzmiVar instanceof zzky) {
            throw null;
        }
        zznl zznlVar = ((zzlb) zzmiVar).zzc;
        if (zznlVar != null) {
            zznlVar.zzi(sb2, i10);
        }
    }
}
