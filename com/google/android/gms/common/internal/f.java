package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.content.Context;
import android.os.Handler;
import android.os.IInterface;
import android.os.Looper;
import com.google.android.gms.common.api.Scope;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public abstract class f<T extends IInterface> extends b<T> implements com.google.android.gms.common.api.a.e {
    private static volatile Executor zaa;
    private final c zab;
    private final Set<Scope> zac;
    private final Account zad;

    public f(Context context, Handler handler, int i10, c cVar) {
        super(context, handler, g.a(context), lb.e.d, i10, null, null);
        l.h(cVar);
        this.zab = cVar;
        this.zad = cVar.f7259a;
        this.zac = zaa(cVar.f7261c);
    }

    public f(Context context, Looper looper, int i10, c cVar) {
        this(context, looper, g.a(context), lb.e.d, i10, cVar, null, null);
    }

    @Deprecated
    public f(Context context, Looper looper, int i10, c cVar, com.google.android.gms.common.api.d.a aVar, com.google.android.gms.common.api.d.b bVar) {
        this(context, looper, i10, cVar, (mb.c) aVar, (mb.i) bVar);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public f(Context context, Looper looper, int i10, c cVar, mb.c cVar2, mb.i iVar) {
        d1 d1VarA = g.a(context);
        lb.e eVar = lb.e.d;
        l.h(cVar2);
        l.h(iVar);
        this(context, looper, d1VarA, eVar, i10, cVar, cVar2, iVar);
    }

    public f(Context context, Looper looper, g gVar, lb.e eVar, int i10, c cVar, mb.c cVar2, mb.i iVar) {
        super(context, looper, gVar, eVar, i10, cVar2 == null ? null : new w(cVar2), iVar == null ? null : new x(iVar), cVar.f7263f);
        this.zab = cVar;
        this.zad = cVar.f7259a;
        this.zac = zaa(cVar.f7261c);
    }

    private final Set<Scope> zaa(Set<Scope> set) {
        Set<Scope> setValidateScopes = validateScopes(set);
        Iterator<Scope> it = setValidateScopes.iterator();
        while (it.hasNext()) {
            if (!set.contains(it.next())) {
                throw new IllegalStateException("Expanding scopes is not permitted, use implied scopes instead");
            }
        }
        return setValidateScopes;
    }

    @Override // com.google.android.gms.common.internal.b
    public final Account getAccount() {
        return this.zad;
    }

    @Override // com.google.android.gms.common.internal.b
    public final Executor getBindServiceExecutor() {
        return null;
    }

    public final c getClientSettings() {
        return this.zab;
    }

    public lb.d[] getRequiredFeatures() {
        return new lb.d[0];
    }

    @Override // com.google.android.gms.common.internal.b
    public final Set<Scope> getScopes() {
        return this.zac;
    }

    @Override // com.google.android.gms.common.api.a.e
    public Set<Scope> getScopesForConnectionlessNonSignIn() {
        return requiresSignIn() ? this.zac : Collections.emptySet();
    }

    public Set<Scope> validateScopes(Set<Scope> set) {
        return set;
    }
}
