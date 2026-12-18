package androidx.room;

import a5.j;
import a5.k;
import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteCallbackList;
import android.os.RemoteException;
import android.util.Log;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class MultiInstanceInvalidationService extends Service {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f4164a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap<Integer, String> f4165b = new HashMap<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a f4166c = new a();
    public final b d = new b();

    public class a extends RemoteCallbackList<j> {
        public a() {
        }

        @Override // android.os.RemoteCallbackList
        public final void onCallbackDied(IInterface iInterface, Object obj) {
            MultiInstanceInvalidationService.this.f4165b.remove(Integer.valueOf(((Integer) obj).intValue()));
        }
    }

    public class b extends k {
        public b() {
        }

        public final int I(j jVar, String str) {
            if (str == null) {
                return 0;
            }
            synchronized (MultiInstanceInvalidationService.this.f4166c) {
                MultiInstanceInvalidationService multiInstanceInvalidationService = MultiInstanceInvalidationService.this;
                int i10 = multiInstanceInvalidationService.f4164a + 1;
                multiInstanceInvalidationService.f4164a = i10;
                if (multiInstanceInvalidationService.f4166c.register(jVar, Integer.valueOf(i10))) {
                    MultiInstanceInvalidationService.this.f4165b.put(Integer.valueOf(i10), str);
                    return i10;
                }
                MultiInstanceInvalidationService.this.f4164a--;
                return 0;
            }
        }

        public final void r(String[] strArr, int i10) {
            synchronized (MultiInstanceInvalidationService.this.f4166c) {
                String str = MultiInstanceInvalidationService.this.f4165b.get(Integer.valueOf(i10));
                if (str == null) {
                    Log.w("ROOM", "Remote invalidation client ID not registered");
                    return;
                }
                int iBeginBroadcast = MultiInstanceInvalidationService.this.f4166c.beginBroadcast();
                for (int i11 = 0; i11 < iBeginBroadcast; i11++) {
                    try {
                        int iIntValue = ((Integer) MultiInstanceInvalidationService.this.f4166c.getBroadcastCookie(i11)).intValue();
                        String str2 = MultiInstanceInvalidationService.this.f4165b.get(Integer.valueOf(iIntValue));
                        if (i10 != iIntValue && str.equals(str2)) {
                            try {
                                MultiInstanceInvalidationService.this.f4166c.getBroadcastItem(i11).d(strArr);
                            } catch (RemoteException e4) {
                                Log.w("ROOM", "Error invoking a remote callback", e4);
                            }
                        }
                    } catch (Throwable th2) {
                        MultiInstanceInvalidationService.this.f4166c.finishBroadcast();
                        throw th2;
                    }
                }
                MultiInstanceInvalidationService.this.f4166c.finishBroadcast();
            }
        }
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return this.d;
    }
}
