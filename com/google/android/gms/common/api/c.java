package com.google.android.gms.common.api;

import android.accounts.Account;
import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.a.c;
import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.android.gms.common.api.internal.LifecycleCallback;
import com.google.android.gms.common.internal.l;
import com.google.android.gms.internal.base.zaq;
import java.lang.reflect.InvocationTargetException;
import java.util.Collection;
import java.util.Collections;
import mb.a0;
import mb.e0;
import mb.k;
import mb.k0;
import mb.m;
import mb.n;
import mb.n0;
import mb.o;
import mb.q0;
import mb.r0;
import mb.s;
import mb.s0;
import mb.t;
import org.checkerframework.checker.initialization.qual.NotOnlyInitialized;

/* JADX INFO: loaded from: classes.dex */
public abstract class c<O extends com.google.android.gms.common.api.a.c> {
    protected final mb.d zaa;
    private final Context zab;
    private final String zac;
    private final com.google.android.gms.common.api.a<O> zad;
    private final O zae;
    private final mb.a<O> zaf;
    private final Looper zag;
    private final int zah;

    @NotOnlyInitialized
    private final d zai;
    private final m zaj;

    public static class a {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final a f7234c = new a(new a0.a(), Looper.getMainLooper());

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final m f7235a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Looper f7236b;

        public a(m mVar, Looper looper) {
            this.f7235a = mVar;
            this.f7236b = looper;
        }
    }

    public c(Activity activity, com.google.android.gms.common.api.a<O> aVar, O o6, a aVar2) {
        this(activity, activity, aVar, o6, aVar2);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    @Deprecated
    public c(Activity activity, com.google.android.gms.common.api.a<O> aVar, O o6, m mVar) {
        if (mVar == null) {
            throw new NullPointerException("StatusExceptionMapper must not be null.");
        }
        Looper mainLooper = activity.getMainLooper();
        l.i(mainLooper, "Looper must not be null.");
        this(activity, (com.google.android.gms.common.api.a) aVar, (com.google.android.gms.common.api.a.c) o6, new a(mVar, mainLooper));
    }

    public c(Context context, com.google.android.gms.common.api.a<O> aVar, O o6, a aVar2) {
        this(context, (Activity) null, aVar, o6, aVar2);
    }

    private final <A, T extends com.google.android.gms.common.api.internal.a<? extends g, A>> T zad(int i10, T t) {
        t.f7242f = t.f7242f || BasePendingResult.f7237g.get().booleanValue();
        mb.d dVar = this.zaa;
        dVar.getClass();
        q0 q0Var = new q0(i10, t);
        zaq zaqVar = dVar.f14496n;
        zaqVar.sendMessage(zaqVar.obtainMessage(4, new k0(q0Var, dVar.f14491i.get(), this)));
        return t;
    }

    private final <TResult, A> zb.g<TResult> zae(int i10, n<A, TResult> nVar) {
        zb.h hVar = new zb.h();
        mb.d dVar = this.zaa;
        m mVar = this.zaj;
        dVar.getClass();
        dVar.f(hVar, nVar.f14522c, this);
        r0 r0Var = new r0(i10, nVar, hVar, mVar);
        zaq zaqVar = dVar.f14496n;
        zaqVar.sendMessage(zaqVar.obtainMessage(4, new k0(r0Var, dVar.f14491i.get(), this)));
        return hVar.f19910a;
    }

    public d asGoogleApiClient() {
        return this.zai;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x002d  */
    public com.google.android.gms.common.internal.c.a createClientSettingsBuilder() {
        Account accountB;
        GoogleSignInAccount googleSignInAccountA;
        GoogleSignInAccount googleSignInAccountA2;
        com.google.android.gms.common.internal.c.a aVar = new com.google.android.gms.common.internal.c.a();
        O o6 = this.zae;
        if (!(o6 instanceof com.google.android.gms.common.api.a.c.b) || (googleSignInAccountA2 = ((com.google.android.gms.common.api.a.c.b) o6).a()) == null) {
            O o10 = this.zae;
            if (o10 instanceof com.google.android.gms.common.api.a.c.InterfaceC0070a) {
                accountB = ((com.google.android.gms.common.api.a.c.InterfaceC0070a) o10).b();
            } else {
                accountB = null;
            }
        } else {
            String str = googleSignInAccountA2.d;
            if (str == null) {
                accountB = null;
            } else {
                accountB = new Account(str, "com.google");
            }
        }
        aVar.f7266a = accountB;
        O o11 = this.zae;
        Collection<? extends Scope> collectionEmptySet = (!(o11 instanceof com.google.android.gms.common.api.a.c.b) || (googleSignInAccountA = ((com.google.android.gms.common.api.a.c.b) o11).a()) == null) ? Collections.emptySet() : googleSignInAccountA.s();
        if (aVar.f7267b == null) {
            aVar.f7267b = new t3.d<>();
        }
        aVar.f7267b.addAll(collectionEmptySet);
        aVar.d = this.zab.getClass().getName();
        aVar.f7268c = this.zab.getPackageName();
        return aVar;
    }

    public zb.g<Boolean> disconnectService() {
        mb.d dVar = this.zaa;
        dVar.getClass();
        t tVar = new t(getApiKey());
        zaq zaqVar = dVar.f14496n;
        zaqVar.sendMessage(zaqVar.obtainMessage(14, tVar));
        return tVar.f14546b.f19910a;
    }

    public <A, T extends com.google.android.gms.common.api.internal.a<? extends g, A>> T doBestEffortWrite(T t) {
        zad(2, t);
        return t;
    }

    public <TResult, A> zb.g<TResult> doBestEffortWrite(n<A, TResult> nVar) {
        return zae(2, nVar);
    }

    public <A, T extends com.google.android.gms.common.api.internal.a<? extends g, A>> T doRead(T t) {
        zad(0, t);
        return t;
    }

    public <TResult, A> zb.g<TResult> doRead(n<A, TResult> nVar) {
        return zae(0, nVar);
    }

    @Deprecated
    public <A, T extends mb.j<A, ?>, U extends o<A, ?>> zb.g<Void> doRegisterEventListener(T t, U u10) {
        l.h(t);
        throw null;
    }

    public <A> zb.g<Void> doRegisterEventListener(k<A, ?> kVar) {
        l.h(kVar);
        throw null;
    }

    public zb.g<Boolean> doUnregisterEventListener(mb.g.a<?> aVar) {
        return doUnregisterEventListener(aVar, 0);
    }

    public zb.g<Boolean> doUnregisterEventListener(mb.g.a<?> aVar, int i10) {
        if (aVar == null) {
            throw new NullPointerException("Listener key cannot be null.");
        }
        mb.d dVar = this.zaa;
        dVar.getClass();
        zb.h hVar = new zb.h();
        dVar.f(hVar, i10, this);
        s0 s0Var = new s0(aVar, hVar);
        zaq zaqVar = dVar.f14496n;
        zaqVar.sendMessage(zaqVar.obtainMessage(13, new k0(s0Var, dVar.f14491i.get(), this)));
        return hVar.f19910a;
    }

    public <A, T extends com.google.android.gms.common.api.internal.a<? extends g, A>> T doWrite(T t) {
        zad(1, t);
        return t;
    }

    public <TResult, A> zb.g<TResult> doWrite(n<A, TResult> nVar) {
        return zae(1, nVar);
    }

    public final mb.a<O> getApiKey() {
        return this.zaf;
    }

    public O getApiOptions() {
        return this.zae;
    }

    public Context getApplicationContext() {
        return this.zab;
    }

    public String getContextAttributionTag() {
        return this.zac;
    }

    @Deprecated
    public String getContextFeatureId() {
        return this.zac;
    }

    public Looper getLooper() {
        return this.zag;
    }

    public <L> mb.g<L> registerListener(L l10, String str) {
        Looper looper = this.zag;
        if (l10 == null) {
            throw new NullPointerException("Listener must not be null");
        }
        l.i(looper, "Looper must not be null");
        if (str != null) {
            return new mb.g<>(looper, l10, str);
        }
        throw new NullPointerException("Listener type must not be null");
    }

    public final int zaa() {
        return this.zah;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final com.google.android.gms.common.api.a.e zab(Looper looper, a0<O> a0Var) {
        com.google.android.gms.common.internal.c.a aVarCreateClientSettingsBuilder = createClientSettingsBuilder();
        com.google.android.gms.common.internal.c cVar = new com.google.android.gms.common.internal.c(aVarCreateClientSettingsBuilder.f7266a, aVarCreateClientSettingsBuilder.f7267b, aVarCreateClientSettingsBuilder.f7268c, aVarCreateClientSettingsBuilder.d);
        com.google.android.gms.common.api.a.AbstractC0069a<?, O> abstractC0069a = this.zad.f7231a;
        l.h(abstractC0069a);
        com.google.android.gms.common.api.a.e eVarBuildClient = abstractC0069a.buildClient(this.zab, looper, cVar, this.zae, (d.a) a0Var, (d.b) a0Var);
        String contextAttributionTag = getContextAttributionTag();
        if (contextAttributionTag != null && (eVarBuildClient instanceof com.google.android.gms.common.internal.b)) {
            ((com.google.android.gms.common.internal.b) eVarBuildClient).setAttributionTag(contextAttributionTag);
        }
        if (contextAttributionTag != null && (eVarBuildClient instanceof mb.h)) {
            ((mb.h) eVarBuildClient).getClass();
        }
        return eVarBuildClient;
    }

    public final n0 zac(Context context, Handler handler) {
        com.google.android.gms.common.internal.c.a aVarCreateClientSettingsBuilder = createClientSettingsBuilder();
        return new n0(context, handler, new com.google.android.gms.common.internal.c(aVarCreateClientSettingsBuilder.f7266a, aVarCreateClientSettingsBuilder.f7267b, aVarCreateClientSettingsBuilder.f7268c, aVarCreateClientSettingsBuilder.d));
    }

    private c(Context context, Activity activity, com.google.android.gms.common.api.a<O> aVar, O o6, a aVar2) {
        String str;
        if (context == null) {
            throw new NullPointerException("Null context is not permitted.");
        }
        if (aVar == null) {
            throw new NullPointerException("Api must not be null.");
        }
        if (aVar2 != null) {
            this.zab = context.getApplicationContext();
            if (qb.h.b()) {
                try {
                    str = (String) Context.class.getMethod("getAttributionTag", new Class[0]).invoke(context, new Object[0]);
                } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
                    str = null;
                }
            } else {
                str = null;
            }
            this.zac = str;
            this.zad = aVar;
            this.zae = o6;
            this.zag = aVar2.f7236b;
            mb.a<O> aVar3 = new mb.a<>(aVar, o6, str);
            this.zaf = aVar3;
            this.zai = new e0();
            mb.d dVarG = mb.d.g(this.zab);
            this.zaa = dVarG;
            this.zah = dVarG.f14490h.getAndIncrement();
            this.zaj = aVar2.f7235a;
            if (activity != null && !(activity instanceof GoogleApiActivity) && Looper.myLooper() == Looper.getMainLooper()) {
                mb.f fVarB = LifecycleCallback.b(new mb.e(activity));
                s sVar = (s) fVarB.l(s.class, "ConnectionlessLifecycleHelper");
                if (sVar == null) {
                    Object obj = lb.e.f13919c;
                    sVar = new s(fVarB, dVarG);
                }
                sVar.f14542f.add(aVar3);
                dVarG.a(sVar);
            }
            zaq zaqVar = dVarG.f14496n;
            zaqVar.sendMessage(zaqVar.obtainMessage(7, this));
            return;
        }
        throw new NullPointerException("Settings must not be null; use Settings.DEFAULT_SETTINGS instead.");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @Deprecated
    public c(Context context, com.google.android.gms.common.api.a<O> aVar, O o6, Looper looper, m mVar) {
        this(context, aVar, o6, new a(mVar, looper));
        if (looper == null) {
            throw new NullPointerException("Looper must not be null.");
        }
        if (mVar != null) {
            return;
        }
        throw new NullPointerException("StatusExceptionMapper must not be null.");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @Deprecated
    public c(Context context, com.google.android.gms.common.api.a<O> aVar, O o6, m mVar) {
        this(context, aVar, o6, new a(mVar, Looper.getMainLooper()));
        if (mVar != null) {
            return;
        }
        throw new NullPointerException("StatusExceptionMapper must not be null.");
    }
}
