package g4;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import k4.n;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final k f11452a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final t3.f<String, Typeface> f11453b;

    public static class a extends a0.a {
        public final f4.f.c I0;

        public a(f4.f.c cVar) {
            this.I0 = cVar;
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x003e  */
    static {
        k eVar;
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 29) {
            eVar = new i();
        } else if (i10 >= 28) {
            eVar = new h();
        } else if (i10 >= 26) {
            eVar = new g();
        } else if (i10 < 24) {
            eVar = new e();
        } else {
            Method method = f.f11460c;
            if (method == null) {
                Log.w("TypefaceCompatApi24Impl", "Unable to collect necessary private methods.Fallback to legacy implementation.");
            }
            if (method != null) {
                eVar = new f();
            } else {
                eVar = new e();
            }
        }
        f11452a = eVar;
        f11453b = new t3.f<>(16);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0027  */
    public static Typeface a(Context context, f4.d.a aVar, Resources resources, int i10, int i11, f4.f.c cVar, boolean z10) {
        Typeface typefaceA;
        Typeface typefaceCreate;
        if (aVar instanceof f4.d.C0110d) {
            f4.d.C0110d c0110d = (f4.d.C0110d) aVar;
            String str = c0110d.d;
            typefaceA = null;
            boolean z11 = false;
            if (str == null || str.isEmpty()) {
                typefaceCreate = null;
            } else {
                typefaceCreate = Typeface.create(str, 0);
                Typeface typefaceCreate2 = Typeface.create(Typeface.DEFAULT, 0);
                if (typefaceCreate == null || typefaceCreate.equals(typefaceCreate2)) {
                    typefaceCreate = null;
                }
            }
            if (typefaceCreate != null) {
                if (cVar != null) {
                    cVar.b(typefaceCreate);
                }
                return typefaceCreate;
            }
            if (!z10 ? cVar == null : c0110d.f11025c == 0) {
                z11 = true;
            }
            int i12 = z10 ? c0110d.f11024b : -1;
            Handler handler = new Handler(Looper.getMainLooper());
            a aVar2 = new a(cVar);
            k4.e eVar = c0110d.f11023a;
            k4.c cVar2 = new k4.c(aVar2, handler);
            if (z11) {
                t3.f<String, Typeface> fVar = k4.j.f13237a;
                String str2 = eVar.f13228e + "-" + i11;
                Typeface typeface = k4.j.f13237a.get(str2);
                if (typeface != null) {
                    handler.post(new k4.a(aVar2, typeface));
                    typefaceA = typeface;
                } else if (i12 == -1) {
                    k4.j.a aVarA = k4.j.a(str2, context, eVar, i11);
                    cVar2.a(aVarA);
                    typefaceA = aVarA.f13240a;
                } else {
                    try {
                        try {
                            try {
                                k4.j.a aVar3 = (k4.j.a) k4.j.f13238b.submit(new k4.f(str2, context, eVar, i11)).get(i12, TimeUnit.MILLISECONDS);
                                cVar2.a(aVar3);
                                typefaceA = aVar3.f13240a;
                            } catch (InterruptedException e4) {
                                throw e4;
                            } catch (ExecutionException e10) {
                                throw new RuntimeException(e10);
                            }
                        } catch (TimeoutException unused) {
                            throw new InterruptedException("timeout");
                        }
                    } catch (InterruptedException unused2) {
                        cVar2.f13223b.post(new k4.b(cVar2.f13222a, -3));
                    }
                }
            } else {
                t3.f<String, Typeface> fVar2 = k4.j.f13237a;
                String str3 = eVar.f13228e + "-" + i11;
                Typeface typeface2 = k4.j.f13237a.get(str3);
                if (typeface2 != null) {
                    handler.post(new k4.a(aVar2, typeface2));
                    typefaceA = typeface2;
                } else {
                    k4.g gVar = new k4.g(cVar2);
                    synchronized (k4.j.f13239c) {
                        t3.h<String, ArrayList<m4.a<k4.j.a>>> hVar = k4.j.d;
                        ArrayList<m4.a<k4.j.a>> orDefault = hVar.getOrDefault(str3, null);
                        if (orDefault != null) {
                            orDefault.add(gVar);
                        } else {
                            ArrayList<m4.a<k4.j.a>> arrayList = new ArrayList<>();
                            arrayList.add(gVar);
                            hVar.put(str3, arrayList);
                            k4.j.f13238b.execute(new n(Looper.myLooper() == null ? new Handler(Looper.getMainLooper()) : new Handler(), new k4.h(str3, context, eVar, i11), new k4.i(str3)));
                        }
                    }
                }
            }
        } else {
            typefaceA = f11452a.a(context, (f4.d.b) aVar, resources, i11);
            if (cVar != null) {
                if (typefaceA != null) {
                    cVar.b(typefaceA);
                } else {
                    cVar.a(-3);
                }
            }
        }
        if (typefaceA != null) {
            f11453b.put(b(resources, i10, i11), typefaceA);
        }
        return typefaceA;
    }

    public static String b(Resources resources, int i10, int i11) {
        return resources.getResourcePackageName(i10) + "-" + i10 + "-" + i11;
    }
}
