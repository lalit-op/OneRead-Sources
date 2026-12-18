package w5;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import p5.h;

/* JADX INFO: loaded from: classes.dex */
public final class a extends c<Boolean> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final String f17501i = h.e("BatteryChrgTracker");

    public a(Context context, a6.a aVar) {
        super(context, aVar);
    }

    @Override // w5.d
    public final Object a() {
        int intExtra;
        Intent intentRegisterReceiver = this.f17508b.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        boolean z10 = false;
        if (intentRegisterReceiver == null) {
            h.c().b(f17501i, "getInitialState - null intent received", new Throwable[0]);
            return null;
        }
        if (Build.VERSION.SDK_INT < 23 ? intentRegisterReceiver.getIntExtra("plugged", 0) != 0 : !((intExtra = intentRegisterReceiver.getIntExtra("status", -1)) != 2 && intExtra != 5)) {
            z10 = true;
        }
        return Boolean.valueOf(z10);
    }

    @Override // w5.c
    public final IntentFilter f() {
        String str;
        IntentFilter intentFilter = new IntentFilter();
        if (Build.VERSION.SDK_INT >= 23) {
            intentFilter.addAction("android.os.action.CHARGING");
            str = "android.os.action.DISCHARGING";
        } else {
            intentFilter.addAction("android.intent.action.ACTION_POWER_CONNECTED");
            str = "android.intent.action.ACTION_POWER_DISCONNECTED";
        }
        intentFilter.addAction(str);
        return intentFilter;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:22:0x0051  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // w5.c
    public final void g(Intent intent) {
        Boolean bool;
        String action = intent.getAction();
        if (action == null) {
            return;
        }
        byte b10 = 0;
        h.c().a(f17501i, String.format("Received %s", action), new Throwable[0]);
        switch (action.hashCode()) {
            case -1886648615:
                if (!action.equals("android.intent.action.ACTION_POWER_DISCONNECTED")) {
                    b10 = -1;
                }
                break;
            case -54942926:
                if (!action.equals("android.os.action.DISCHARGING")) {
                    b10 = -1;
                } else {
                    b10 = 1;
                }
                break;
            case 948344062:
                if (!action.equals("android.os.action.CHARGING")) {
                    b10 = -1;
                } else {
                    b10 = 2;
                }
                break;
            case 1019184907:
                if (!action.equals("android.intent.action.ACTION_POWER_CONNECTED")) {
                    b10 = -1;
                } else {
                    b10 = 3;
                }
                break;
            default:
                b10 = -1;
                break;
        }
        if (b10 == 0 || b10 == 1) {
            bool = Boolean.FALSE;
        } else if (b10 != 2 && b10 != 3) {
            return;
        } else {
            bool = Boolean.TRUE;
        }
        c(bool);
    }
}
