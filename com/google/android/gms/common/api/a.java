package com.google.android.gms.common.api;

import android.accounts.Account;
import android.content.Context;
import android.os.Looper;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.a.c;
import java.util.Collections;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class a<O extends c> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC0069a<?, O> f7231a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f7232b;

    /* JADX INFO: renamed from: com.google.android.gms.common.api.a$a, reason: collision with other inner class name */
    public static abstract class AbstractC0069a<T extends e, O> extends d<T, O> {
        @Deprecated
        public T buildClient(Context context, Looper looper, com.google.android.gms.common.internal.c cVar, O o6, com.google.android.gms.common.api.d.a aVar, com.google.android.gms.common.api.d.b bVar) {
            return (T) buildClient(context, looper, cVar, (Object) o6, (mb.c) aVar, (mb.i) bVar);
        }

        public T buildClient(Context context, Looper looper, com.google.android.gms.common.internal.c cVar, O o6, mb.c cVar2, mb.i iVar) {
            throw new UnsupportedOperationException("buildClient must be implemented");
        }
    }

    public static class b<C> {
    }

    public interface c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C0071c f7233a = new C0071c(0);

        /* JADX INFO: renamed from: com.google.android.gms.common.api.a$c$a, reason: collision with other inner class name */
        public interface InterfaceC0070a extends c {
            Account b();
        }

        public interface b extends c {
            GoogleSignInAccount a();
        }

        /* JADX INFO: renamed from: com.google.android.gms.common.api.a$c$c, reason: collision with other inner class name */
        public static final class C0071c implements c {
            public C0071c() {
            }

            public /* synthetic */ C0071c(int i10) {
            }
        }
    }

    public static abstract class d<T, O> {
        public static final int API_PRIORITY_GAMES = 1;
        public static final int API_PRIORITY_OTHER = Integer.MAX_VALUE;
        public static final int API_PRIORITY_PLUS = 2;

        public List<Scope> getImpliedScopes(O o6) {
            return Collections.emptyList();
        }

        public int getPriority() {
            return API_PRIORITY_OTHER;
        }
    }

    public interface e {
        void connect(com.google.android.gms.common.internal.b.c cVar);

        void disconnect();

        void disconnect(String str);

        lb.d[] getAvailableFeatures();

        String getEndpointPackageName();

        String getLastDisconnectMessage();

        int getMinApkVersion();

        void getRemoteService(com.google.android.gms.common.internal.h hVar, Set<Scope> set);

        Set<Scope> getScopesForConnectionlessNonSignIn();

        boolean isConnected();

        boolean isConnecting();

        void onUserSignOut(com.google.android.gms.common.internal.b.e eVar);

        boolean requiresGooglePlayServices();

        boolean requiresSignIn();
    }

    public static final class f<C extends e> extends b<C> {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <C extends e> a(String str, AbstractC0069a<C, O> abstractC0069a, f<C> fVar) {
        this.f7232b = str;
        this.f7231a = abstractC0069a;
    }
}
