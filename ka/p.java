package ka;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Handler;
import android.os.Looper;
import android.telephony.PhoneStateListener;
import android.telephony.ServiceState;
import android.telephony.TelephonyDisplayInfo;
import android.telephony.TelephonyManager;
import java.lang.ref.WeakReference;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class p {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static p f13430e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Handler f13431a = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final CopyOnWriteArrayList<WeakReference<a>> f13432b = new CopyOnWriteArrayList<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f13433c = new Object();
    public int d = 0;

    public interface a {
        void a(int i10);
    }

    public final class b extends BroadcastReceiver {
        public b() {
        }

        /* JADX WARN: Code duplicated, block: B:19:0x0036  */
        /* JADX WARN: Code duplicated, block: B:21:0x003d  */
        /* JADX WARN: Code duplicated, block: B:22:0x003f  */
        /* JADX WARN: Code duplicated, block: B:24:0x0043  */
        /* JADX WARN: Code duplicated, block: B:25:0x0046  */
        /* JADX WARN: Code duplicated, block: B:26:0x0048  */
        /* JADX WARN: Code duplicated, block: B:27:0x004a  */
        /* JADX WARN: Code duplicated, block: B:30:0x004f  */
        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            int i10;
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            if (connectivityManager == null) {
                i10 = 0;
            } else {
                try {
                    NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
                    if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
                        i10 = 1;
                    } else {
                        int type = activeNetworkInfo.getType();
                        i10 = 4;
                        if (type == 0) {
                            switch (activeNetworkInfo.getSubtype()) {
                                case 1:
                                case 2:
                                    i10 = 3;
                                    break;
                                case 3:
                                case 4:
                                case 5:
                                case 6:
                                case 7:
                                case 8:
                                case 9:
                                case 10:
                                case 11:
                                case 12:
                                case 14:
                                case 15:
                                case 17:
                                    break;
                                case 13:
                                    i10 = 5;
                                    break;
                                case 16:
                                case 19:
                                default:
                                    i10 = 6;
                                    break;
                                case 18:
                                    i10 = 2;
                                    break;
                                case 20:
                                    if (z.f13456a >= 29) {
                                        i10 = 0;
                                    } else {
                                        i10 = 9;
                                    }
                                    break;
                            }
                        } else if (type == 1) {
                            i10 = 2;
                        } else if (type == 4 || type == 5) {
                            switch (activeNetworkInfo.getSubtype()) {
                                case 1:
                                case 2:
                                    i10 = 3;
                                    break;
                                case 3:
                                case 4:
                                case 5:
                                case 6:
                                case 7:
                                case 8:
                                case 9:
                                case 10:
                                case 11:
                                case 12:
                                case 14:
                                case 15:
                                case 17:
                                    break;
                                case 13:
                                    i10 = 5;
                                    break;
                                case 16:
                                case 19:
                                default:
                                    i10 = 6;
                                    break;
                                case 18:
                                    i10 = 2;
                                    break;
                                case 20:
                                    if (z.f13456a >= 29) {
                                        i10 = 0;
                                    } else {
                                        i10 = 9;
                                    }
                                    break;
                            }
                        } else if (type != 6) {
                            i10 = type != 9 ? 8 : 7;
                        } else {
                            i10 = 5;
                        }
                    }
                } catch (SecurityException unused) {
                }
            }
            int i11 = z.f13456a;
            p pVar = p.this;
            if (i11 >= 29 && i10 == 5) {
                try {
                    TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
                    telephonyManager.getClass();
                    c cVar = pVar.new c();
                    if (i11 < 31) {
                        telephonyManager.listen(cVar, 1);
                    } else {
                        telephonyManager.listen(cVar, 1048576);
                    }
                    telephonyManager.listen(cVar, 0);
                    return;
                } catch (RuntimeException unused2) {
                }
            }
            p.a(pVar, i10);
        }
    }

    public class c extends PhoneStateListener {
        public c() {
        }

        @Override // android.telephony.PhoneStateListener
        public final void onDisplayInfoChanged(TelephonyDisplayInfo telephonyDisplayInfo) {
            int overrideNetworkType = telephonyDisplayInfo.getOverrideNetworkType();
            p.a(p.this, overrideNetworkType == 3 || overrideNetworkType == 4 ? 10 : 5);
        }

        @Override // android.telephony.PhoneStateListener
        public final void onServiceStateChanged(ServiceState serviceState) {
            String string = serviceState == null ? "" : serviceState.toString();
            p.a(p.this, string.contains("nrState=CONNECTED") || string.contains("nrState=NOT_RESTRICTED") ? 10 : 5);
        }
    }

    public p(Context context) {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
        context.registerReceiver(new b(), intentFilter);
    }

    public static void a(p pVar, int i10) {
        synchronized (pVar.f13433c) {
            if (pVar.d == i10) {
                return;
            }
            pVar.d = i10;
            for (WeakReference<a> weakReference : pVar.f13432b) {
                a aVar = weakReference.get();
                if (aVar != null) {
                    aVar.a(i10);
                } else {
                    pVar.f13432b.remove(weakReference);
                }
            }
        }
    }

    public final int b() {
        int i10;
        synchronized (this.f13433c) {
            i10 = this.d;
        }
        return i10;
    }
}
