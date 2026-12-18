package y8;

import android.net.Uri;
import h9.c0;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public final class f implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int[] f18994a = {5, 4, 12, 8, 3, 10, 9, 11, 6, 2, 0, 1, 7, 14};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f18995b = new a();

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final AtomicBoolean f18996a = new AtomicBoolean(false);

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Constructor<? extends h> f18997b;
    }

    public static void a(int i10, ArrayList arrayList) {
        Object aVar;
        h hVarNewInstance;
        Constructor<? extends h> constructor;
        switch (i10) {
            case 0:
                aVar = new h9.a();
                break;
            case 1:
                aVar = new h9.c();
                break;
            case 2:
                aVar = new h9.e(0);
                break;
            case 3:
                aVar = new z8.a();
                break;
            case 4:
                a aVar2 = f18995b;
                synchronized (aVar2.f18996a) {
                    hVarNewInstance = null;
                    if (!aVar2.f18996a.get()) {
                        try {
                            if (Boolean.TRUE.equals(Class.forName("com.google.android.exoplayer2.ext.flac.FlacLibrary").getMethod("isAvailable", new Class[0]).invoke(null, new Object[0]))) {
                                aVar2.f18997b = Class.forName("com.google.android.exoplayer2.ext.flac.FlacExtractor").asSubclass(h.class).getConstructor(Integer.TYPE);
                            }
                            break;
                        } catch (ClassNotFoundException unused) {
                        } catch (Exception e4) {
                            throw new RuntimeException("Error instantiating FLAC extension", e4);
                        }
                        aVar2.f18996a.set(true);
                    }
                    constructor = aVar2.f18997b;
                }
                if (constructor != null) {
                    try {
                        hVarNewInstance = constructor.newInstance(0);
                    } catch (Exception e10) {
                        throw new IllegalStateException("Unexpected error creating FLAC extractor", e10);
                    }
                }
                if (hVarNewInstance != null) {
                    arrayList.add(hVarNewInstance);
                    return;
                }
                aVar = new a9.b();
                break;
            case 5:
                aVar = new b9.a();
                break;
            case 6:
                aVar = new d9.d();
                break;
            case 7:
                aVar = new e9.d(0);
                break;
            case 8:
                arrayList.add(new f9.e());
                aVar = new f9.g(0);
                break;
            case 9:
                aVar = new g9.c();
                break;
            case 10:
                aVar = new h9.w();
                break;
            case 11:
                aVar = new c0();
                break;
            case 12:
                aVar = new i9.a();
                break;
            case 13:
            default:
                return;
            case 14:
                aVar = new c9.a();
                break;
        }
        arrayList.add(aVar);
    }

    @Override // y8.l
    public final synchronized h[] f(Uri uri, Map<String, List<String>> map) {
        ArrayList arrayList;
        arrayList = new ArrayList(14);
        int iB0 = a.m.b0(map);
        if (iB0 != -1) {
            a(iB0, arrayList);
        }
        int iC0 = a.m.c0(uri);
        if (iC0 != -1 && iC0 != iB0) {
            a(iC0, arrayList);
        }
        int[] iArr = f18994a;
        for (int i10 = 0; i10 < 14; i10++) {
            int i11 = iArr[i10];
            if (i11 != iB0 && i11 != iC0) {
                a(i11, arrayList);
            }
        }
        return (h[]) arrayList.toArray(new h[arrayList.size()]);
    }
}
