package mb;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.google.android.gms.common.api.Scope;
import java.util.Collections;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class h implements com.google.android.gms.common.api.a.e, ServiceConnection {
    @Override // com.google.android.gms.common.api.a.e
    public final void connect(com.google.android.gms.common.internal.b.c cVar) {
        Thread.currentThread();
        throw null;
    }

    @Override // com.google.android.gms.common.api.a.e
    public final void disconnect() {
        throw null;
    }

    @Override // com.google.android.gms.common.api.a.e
    public final void disconnect(String str) {
        Thread.currentThread();
        throw null;
    }

    @Override // com.google.android.gms.common.api.a.e
    public final lb.d[] getAvailableFeatures() {
        return new lb.d[0];
    }

    @Override // com.google.android.gms.common.api.a.e
    public final String getEndpointPackageName() {
        com.google.android.gms.common.internal.l.h(null);
        throw null;
    }

    @Override // com.google.android.gms.common.api.a.e
    public final String getLastDisconnectMessage() {
        return null;
    }

    @Override // com.google.android.gms.common.api.a.e
    public final int getMinApkVersion() {
        return 0;
    }

    @Override // com.google.android.gms.common.api.a.e
    public final void getRemoteService(com.google.android.gms.common.internal.h hVar, Set<Scope> set) {
    }

    @Override // com.google.android.gms.common.api.a.e
    public final Set<Scope> getScopesForConnectionlessNonSignIn() {
        return Collections.emptySet();
    }

    @Override // com.google.android.gms.common.api.a.e
    public final boolean isConnected() {
        Thread.currentThread();
        throw null;
    }

    @Override // com.google.android.gms.common.api.a.e
    public final boolean isConnecting() {
        Thread.currentThread();
        throw null;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        throw null;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        throw null;
    }

    @Override // com.google.android.gms.common.api.a.e
    public final void onUserSignOut(com.google.android.gms.common.internal.b.e eVar) {
    }

    @Override // com.google.android.gms.common.api.a.e
    public final boolean requiresGooglePlayServices() {
        return false;
    }

    @Override // com.google.android.gms.common.api.a.e
    public final boolean requiresSignIn() {
        return false;
    }
}
