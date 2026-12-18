package com.facebook.ads.redexgen.X;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* JADX INFO: loaded from: assets/audience_network.dex */
@SuppressLint({"HandlerLeak"})
public class B5 extends Handler {
    public final /* synthetic */ C1033Wc A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.B5 != com.facebook.ads.internal.exoplayer2.thirdparty.drm.DefaultDrmSessionManager<T>$MediaDrmHandler */
    public B5(C1033Wc c1033Wc, Looper looper) {
        super(looper);
        this.A00 = c1033Wc;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.B5 != com.facebook.ads.internal.exoplayer2.thirdparty.drm.DefaultDrmSessionManager<T>$MediaDrmHandler */
    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Wd != com.facebook.ads.internal.exoplayer2.thirdparty.drm.DefaultDrmSession<T> */
    @Override // android.os.Handler
    public final void handleMessage(Message msg) throws Throwable {
        if (C0720Jt.A02(this)) {
            return;
        }
        try {
            byte[] bArr = (byte[]) msg.obj;
            for (C1034Wd c1034Wd : this.A00.A09) {
                if (c1034Wd.A0N(bArr)) {
                    c1034Wd.A0J(msg.what);
                    return;
                }
            }
        } catch (Throwable th2) {
            C0720Jt.A00(th2, this);
        }
    }
}
