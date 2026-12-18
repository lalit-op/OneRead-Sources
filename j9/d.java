package j9;

import android.media.MediaCodec;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class d extends Handler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f12990a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(e eVar, Looper looper) {
        super(looper);
        this.f12990a = eVar;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        e eVar = this.f12990a;
        eVar.getClass();
        int i10 = message.what;
        e.a aVar = null;
        if (i10 == 0) {
            e.a aVar2 = (e.a) message.obj;
            try {
                eVar.f12993a.queueInputBuffer(aVar2.f12998a, aVar2.f12999b, aVar2.f13000c, aVar2.f13001e, aVar2.f13002f);
            } catch (RuntimeException e4) {
                AtomicReference<RuntimeException> atomicReference = eVar.d;
                while (!atomicReference.compareAndSet(null, e4) && atomicReference.get() == null) {
                }
            }
            aVar = aVar2;
        } else if (i10 == 1) {
            e.a aVar3 = (e.a) message.obj;
            int i11 = aVar3.f12998a;
            int i12 = aVar3.f12999b;
            MediaCodec.CryptoInfo cryptoInfo = aVar3.d;
            long j10 = aVar3.f13001e;
            int i13 = aVar3.f13002f;
            try {
                synchronized (e.f12992h) {
                    eVar.f12993a.queueSecureInputBuffer(i11, i12, cryptoInfo, j10, i13);
                }
            } catch (RuntimeException e10) {
                AtomicReference<RuntimeException> atomicReference2 = eVar.d;
                while (!atomicReference2.compareAndSet(null, e10) && atomicReference2.get() == null) {
                }
            }
            aVar = aVar3;
        } else if (i10 != 2) {
            AtomicReference<RuntimeException> atomicReference3 = eVar.d;
            IllegalStateException illegalStateException = new IllegalStateException(String.valueOf(message.what));
            while (!atomicReference3.compareAndSet(null, illegalStateException) && atomicReference3.get() == null) {
            }
        } else {
            eVar.f12996e.c();
        }
        if (aVar != null) {
            e.c(aVar);
        }
    }
}
