package hh;

import kotlin.jvm.internal.f;
import kotlin.text.j;

/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f12245a;

    /* JADX WARN: Code duplicated, block: B:71:0x00d5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    static {
        int i10;
        a aVar;
        Object objNewInstance;
        String property = System.getProperty("java.specification.version");
        if (property == null) {
            i10 = 65542;
        } else {
            int iH0 = j.h0(property, '.', 0, 6);
            try {
                if (iH0 < 0) {
                    i10 = Integer.parseInt(property) * 65536;
                } else {
                    int i11 = iH0 + 1;
                    int iH1 = j.h0(property, '.', i11, 4);
                    if (iH1 < 0) {
                        iH1 = property.length();
                    }
                    String strSubstring = property.substring(0, iH0);
                    f.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                    String strSubstring2 = property.substring(i11, iH1);
                    f.e(strSubstring2, "this as java.lang.String…ing(startIndex, endIndex)");
                    i10 = Integer.parseInt(strSubstring2) + (Integer.parseInt(strSubstring) * 65536);
                }
            } catch (NumberFormatException unused) {
                i10 = 65542;
            }
        }
        if (i10 >= 65544 || i10 < 65536) {
            try {
                Object objNewInstance2 = jh.a.class.newInstance();
                f.e(objNewInstance2, "forName(\"kotlin.internal…entations\").newInstance()");
                try {
                    try {
                        aVar = (a) objNewInstance2;
                    } catch (ClassNotFoundException unused2) {
                        if (i10 < 65543) {
                            try {
                                objNewInstance = ih.a.class.newInstance();
                                f.e(objNewInstance, "forName(\"kotlin.internal…entations\").newInstance()");
                                try {
                                    try {
                                        aVar = (a) objNewInstance;
                                    } catch (ClassNotFoundException unused3) {
                                        aVar = new a();
                                    }
                                } catch (ClassCastException e4) {
                                    ClassLoader classLoader = objNewInstance.getClass().getClassLoader();
                                    ClassLoader classLoader2 = a.class.getClassLoader();
                                    if (f.a(classLoader, classLoader2)) {
                                        throw e4;
                                    }
                                    throw new ClassNotFoundException("Instance class was loaded from a different classloader: " + classLoader + ", base type classloader: " + classLoader2, e4);
                                }
                            } catch (ClassNotFoundException unused4) {
                                Object objNewInstance3 = Class.forName("kotlin.internal.JRE7PlatformImplementations").newInstance();
                                f.e(objNewInstance3, "forName(\"kotlin.internal…entations\").newInstance()");
                                try {
                                    aVar = (a) objNewInstance3;
                                } catch (ClassCastException e10) {
                                    ClassLoader classLoader3 = objNewInstance3.getClass().getClassLoader();
                                    ClassLoader classLoader4 = a.class.getClassLoader();
                                    if (f.a(classLoader3, classLoader4)) {
                                        throw e10;
                                    }
                                    throw new ClassNotFoundException("Instance class was loaded from a different classloader: " + classLoader3 + ", base type classloader: " + classLoader4, e10);
                                }
                            }
                        } else {
                            objNewInstance = ih.a.class.newInstance();
                            f.e(objNewInstance, "forName(\"kotlin.internal…entations\").newInstance()");
                            aVar = (a) objNewInstance;
                        }
                    }
                } catch (ClassCastException e11) {
                    ClassLoader classLoader5 = objNewInstance2.getClass().getClassLoader();
                    ClassLoader classLoader6 = a.class.getClassLoader();
                    if (f.a(classLoader5, classLoader6)) {
                        throw e11;
                    }
                    throw new ClassNotFoundException("Instance class was loaded from a different classloader: " + classLoader5 + ", base type classloader: " + classLoader6, e11);
                }
            } catch (ClassNotFoundException unused5) {
                Object objNewInstance4 = Class.forName("kotlin.internal.JRE8PlatformImplementations").newInstance();
                f.e(objNewInstance4, "forName(\"kotlin.internal…entations\").newInstance()");
                try {
                    aVar = (a) objNewInstance4;
                } catch (ClassCastException e12) {
                    ClassLoader classLoader7 = objNewInstance4.getClass().getClassLoader();
                    ClassLoader classLoader8 = a.class.getClassLoader();
                    if (f.a(classLoader7, classLoader8)) {
                        throw e12;
                    }
                    throw new ClassNotFoundException("Instance class was loaded from a different classloader: " + classLoader7 + ", base type classloader: " + classLoader8, e12);
                }
            }
        } else if (i10 < 65543 || i10 < 65536) {
            objNewInstance = ih.a.class.newInstance();
            f.e(objNewInstance, "forName(\"kotlin.internal…entations\").newInstance()");
            aVar = (a) objNewInstance;
        } else {
            aVar = new a();
        }
        f12245a = aVar;
    }
}
