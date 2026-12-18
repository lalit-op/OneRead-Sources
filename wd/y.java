package wd;

import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.hardware.SensorManager;
import android.os.Environment;
import android.os.StatFs;
import android.util.Log;
import com.google.firebase.crashlytics.internal.common.CommonUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public final class y {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final HashMap f18627f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String f18628g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f18629a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final f0 f18630b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a f18631c;
    public final ee.b d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final de.e f18632e;

    static {
        HashMap map = new HashMap();
        f18627f = map;
        a.i.l(5, map, "armeabi", 6, "armeabi-v7a", 9, "arm64-v8a", 0, "x86");
        map.put("x86_64", 1);
        f18628g = String.format(Locale.US, "Crashlytics Android SDK/%s", "18.3.6");
    }

    public y(Context context, f0 f0Var, a aVar, s2.b bVar, com.google.firebase.crashlytics.internal.settings.a aVar2) {
        this.f18629a = context;
        this.f18630b = f0Var;
        this.f18631c = aVar;
        this.d = bVar;
        this.f18632e = aVar2;
    }

    public static yd.p c(i6.h hVar, int i10) {
        String str = (String) hVar.f12377b;
        String str2 = (String) hVar.f12376a;
        StackTraceElement[] stackTraceElementArr = (StackTraceElement[]) hVar.f12378c;
        int i11 = 0;
        if (stackTraceElementArr == null) {
            stackTraceElementArr = new StackTraceElement[0];
        }
        i6.h hVar2 = (i6.h) hVar.d;
        if (i10 >= 8) {
            i6.h hVar3 = hVar2;
            while (hVar3 != null) {
                hVar3 = (i6.h) hVar3.d;
                i11++;
            }
        }
        if (str == null) {
            throw new NullPointerException("Null type");
        }
        yd.c0 c0Var = new yd.c0(d(stackTraceElementArr, 4));
        Integer numValueOf = Integer.valueOf(i11);
        yd.p pVarC = null;
        if (hVar2 != null && i11 == 0) {
            pVarC = c(hVar2, i10 + 1);
        }
        String strH = numValueOf == null ? androidx.appcompat.widget.wps.fc.codec.a.h("", " overflowCount") : "";
        if (strH.isEmpty()) {
            return new yd.p(str, str2, c0Var, pVarC, numValueOf.intValue());
        }
        throw new IllegalStateException("Missing required properties:".concat(strH));
    }

    public static yd.c0 d(StackTraceElement[] stackTraceElementArr, int i10) {
        ArrayList arrayList = new ArrayList();
        for (StackTraceElement stackTraceElement : stackTraceElementArr) {
            yd.s.a aVar = new yd.s.a();
            aVar.f19538e = Integer.valueOf(i10);
            long lineNumber = 0;
            long jMax = stackTraceElement.isNativeMethod() ? Math.max(stackTraceElement.getLineNumber(), 0L) : 0L;
            String str = stackTraceElement.getClassName() + "." + stackTraceElement.getMethodName();
            String fileName = stackTraceElement.getFileName();
            if (!stackTraceElement.isNativeMethod() && stackTraceElement.getLineNumber() > 0) {
                lineNumber = stackTraceElement.getLineNumber();
            }
            aVar.f19535a = Long.valueOf(jMax);
            if (str == null) {
                throw new NullPointerException("Null symbol");
            }
            aVar.f19536b = str;
            aVar.f19537c = fileName;
            aVar.d = Long.valueOf(lineNumber);
            arrayList.add(aVar.a());
        }
        return new yd.c0(arrayList);
    }

    public static yd.r e(Thread thread, StackTraceElement[] stackTraceElementArr, int i10) {
        String name = thread.getName();
        if (name == null) {
            throw new NullPointerException("Null name");
        }
        Integer numValueOf = Integer.valueOf(i10);
        yd.c0 c0Var = new yd.c0(d(stackTraceElementArr, i10));
        String strConcat = numValueOf == null ? "".concat(" importance") : "";
        if (strConcat.isEmpty()) {
            return new yd.r(name, numValueOf.intValue(), c0Var);
        }
        throw new IllegalStateException("Missing required properties:".concat(strConcat));
    }

    public final yd.c0<yd.b0.e.d.a.b.AbstractC0228a> a() {
        yd.b0.e.d.a.b.AbstractC0228a[] abstractC0228aArr = new yd.b0.e.d.a.b.AbstractC0228a[1];
        yd.o.a aVar = new yd.o.a();
        aVar.f19518a = 0L;
        aVar.f19519b = 0L;
        a aVar2 = this.f18631c;
        String str = aVar2.f18533e;
        if (str == null) {
            throw new NullPointerException("Null name");
        }
        aVar.f19520c = str;
        aVar.d = aVar2.f18531b;
        abstractC0228aArr[0] = aVar.a();
        return new yd.c0<>(Arrays.asList(abstractC0228aArr));
    }

    public final yd.t b(int i10) {
        boolean z10;
        Float fValueOf;
        Context context = this.f18629a;
        int i11 = 2;
        try {
            Intent intentRegisterReceiver = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
            if (intentRegisterReceiver != null) {
                int intExtra = intentRegisterReceiver.getIntExtra("status", -1);
                z10 = intExtra != -1 && (intExtra == 2 || intExtra == 5);
                try {
                    int intExtra2 = intentRegisterReceiver.getIntExtra("level", -1);
                    int intExtra3 = intentRegisterReceiver.getIntExtra("scale", -1);
                    fValueOf = (intExtra2 == -1 || intExtra3 == -1) ? null : Float.valueOf(intExtra2 / intExtra3);
                } catch (IllegalStateException e4) {
                    e = e4;
                    Log.e("FirebaseCrashlytics", "An error occurred getting battery state.", e);
                }
            } else {
                fValueOf = null;
                z10 = false;
            }
        } catch (IllegalStateException e10) {
            e = e10;
            z10 = false;
        }
        Double dValueOf = fValueOf != null ? Double.valueOf(fValueOf.doubleValue()) : null;
        if (!z10 || fValueOf == null) {
            i11 = 1;
        } else if (fValueOf.floatValue() >= 0.99d) {
            i11 = 3;
        }
        boolean z11 = (CommonUtils.i() || ((SensorManager) context.getSystemService("sensor")).getDefaultSensor(8) == null) ? false : true;
        long jG = CommonUtils.g();
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        ((ActivityManager) context.getSystemService("activity")).getMemoryInfo(memoryInfo);
        long j10 = jG - memoryInfo.availMem;
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        long blockSize = statFs.getBlockSize();
        long blockCount = (((long) statFs.getBlockCount()) * blockSize) - (blockSize * ((long) statFs.getAvailableBlocks()));
        yd.t.a aVar = new yd.t.a();
        aVar.f19544a = dValueOf;
        aVar.f19545b = Integer.valueOf(i11);
        aVar.f19546c = Boolean.valueOf(z11);
        aVar.d = Integer.valueOf(i10);
        aVar.f19547e = Long.valueOf(j10);
        aVar.f19548f = Long.valueOf(blockCount);
        return aVar.a();
    }
}
