package e7;

import android.util.Log;
import java.io.File;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class d implements a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final File f10709b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f10710c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public y6.a f10711e;
    public final b d = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j f10708a = new j();

    @Deprecated
    public d(File file, long j10) {
        this.f10709b = file;
        this.f10710c = j10;
    }

    public final synchronized y6.a a() {
        if (this.f10711e == null) {
            this.f10711e = y6.a.D(this.f10709b, this.f10710c);
        }
        return this.f10711e;
    }

    @Override // e7.a
    public final File c(a7.b bVar) {
        String strB = this.f10708a.b(bVar);
        if (Log.isLoggable("DiskLruCacheWrapper", 2)) {
            Log.v("DiskLruCacheWrapper", "Get: Obtained: " + strB + " for for Key: " + bVar);
        }
        try {
            y6.a.e eVarR = a().r(strB);
            if (eVarR != null) {
                return eVarR.f18951a[0];
            }
        } catch (IOException e4) {
            if (Log.isLoggable("DiskLruCacheWrapper", 5)) {
                Log.w("DiskLruCacheWrapper", "Unable to get from disk cache", e4);
            }
        }
        return null;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // e7.a
    public final void d(a7.b bVar, c7.d dVar) {
        b.a aVarA;
        String strB = this.f10708a.b(bVar);
        b bVar2 = this.d;
        synchronized (bVar2) {
            aVarA = (b.a) bVar2.f10701a.get(strB);
            if (aVarA == null) {
                aVarA = bVar2.f10702b.a();
                bVar2.f10701a.put(strB, aVarA);
            }
            aVarA.f10704b++;
        }
        aVarA.f10703a.lock();
        try {
            if (Log.isLoggable("DiskLruCacheWrapper", 2)) {
                Log.v("DiskLruCacheWrapper", "Put: Obtained: " + strB + " for for Key: " + bVar);
            }
            try {
                y6.a aVarA2 = a();
                if (aVarA2.r(strB) == null) {
                    y6.a.c cVarM = aVarA2.m(strB);
                    if (cVarM == null) {
                        throw new IllegalStateException("Had two simultaneous puts for: ".concat(strB));
                    }
                    try {
                        if (dVar.f5016a.n(dVar.f5017b, cVarM.b(), dVar.f5018c)) {
                            y6.a.a(y6.a.this, cVarM, true);
                            cVarM.f18944c = true;
                        }
                        if (!cVarM.f18944c) {
                            try {
                                cVarM.a();
                            } catch (IOException unused) {
                            }
                        }
                    } catch (Throwable th2) {
                        if (!cVarM.f18944c) {
                            try {
                                cVarM.a();
                            } catch (IOException unused2) {
                            }
                        }
                        throw th2;
                    }
                }
            } catch (IOException e4) {
                if (Log.isLoggable("DiskLruCacheWrapper", 5)) {
                    Log.w("DiskLruCacheWrapper", "Unable to put to disk cache", e4);
                }
            }
            this.d.a(strB);
        } catch (Throwable th3) {
            this.d.a(strB);
            throw th3;
        }
    }
}
