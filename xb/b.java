package xb;

import android.content.Context;
import android.os.Bundle;
import android.os.Looper;

/* JADX INFO: loaded from: classes2.dex */
public final class b extends com.google.android.gms.common.api.a.AbstractC0069a<yb.a, a> {
    @Override // com.google.android.gms.common.api.a.AbstractC0069a
    public final com.google.android.gms.common.api.a.e buildClient(Context context, Looper looper, com.google.android.gms.common.internal.c cVar, a aVar, com.google.android.gms.common.api.d.a aVar2, com.google.android.gms.common.api.d.b bVar) {
        cVar.getClass();
        Integer num = cVar.f7265h;
        Bundle bundle = new Bundle();
        bundle.putParcelable("com.google.android.gms.signin.internal.clientRequestedAccount", cVar.f7259a);
        if (num != null) {
            bundle.putInt("com.google.android.gms.common.internal.ClientSettings.sessionId", num.intValue());
        }
        bundle.putBoolean("com.google.android.gms.signin.internal.offlineAccessRequested", false);
        bundle.putBoolean("com.google.android.gms.signin.internal.idTokenRequested", false);
        bundle.putString("com.google.android.gms.signin.internal.serverClientId", null);
        bundle.putBoolean("com.google.android.gms.signin.internal.usePromptModeForAuthCode", true);
        bundle.putBoolean("com.google.android.gms.signin.internal.forceCodeForRefreshToken", false);
        bundle.putString("com.google.android.gms.signin.internal.hostedDomain", null);
        bundle.putString("com.google.android.gms.signin.internal.logSessionId", null);
        bundle.putBoolean("com.google.android.gms.signin.internal.waitForAccessTokenRefresh", false);
        return new yb.a(context, looper, cVar, bundle, aVar2, bVar);
    }
}
