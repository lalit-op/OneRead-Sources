package e7;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Build;
import android.text.format.Formatter;
import android.util.DisplayMetrics;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f10714a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f10715b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f10716c;

    public static final class a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final int f10717e;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Context f10718a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final ActivityManager f10719b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final b f10720c;
        public final float d;

        static {
            f10717e = Build.VERSION.SDK_INT < 26 ? 4 : 1;
        }

        public a(Context context) {
            this.d = f10717e;
            this.f10718a = context;
            ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
            this.f10719b = activityManager;
            this.f10720c = new b(context.getResources().getDisplayMetrics());
            if (Build.VERSION.SDK_INT < 26 || !activityManager.isLowRamDevice()) {
                return;
            }
            this.d = 0.0f;
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final DisplayMetrics f10721a;

        public b(DisplayMetrics displayMetrics) {
            this.f10721a = displayMetrics;
        }
    }

    public i(a aVar) {
        Context context = aVar.f10718a;
        ActivityManager activityManager = aVar.f10719b;
        int i10 = activityManager.isLowRamDevice() ? 2097152 : 4194304;
        this.f10716c = i10;
        int iRound = Math.round(activityManager.getMemoryClass() * 1024 * 1024 * (activityManager.isLowRamDevice() ? 0.33f : 0.4f));
        DisplayMetrics displayMetrics = aVar.f10720c.f10721a;
        float f10 = displayMetrics.widthPixels * displayMetrics.heightPixels * 4;
        float f11 = aVar.d;
        int iRound2 = Math.round(f10 * f11);
        int iRound3 = Math.round(f10 * 2.0f);
        int i11 = iRound - i10;
        int i12 = iRound3 + iRound2;
        if (i12 <= i11) {
            this.f10715b = iRound3;
            this.f10714a = iRound2;
        } else {
            float f12 = i11 / (f11 + 2.0f);
            this.f10715b = Math.round(2.0f * f12);
            this.f10714a = Math.round(f12 * f11);
        }
        if (Log.isLoggable("MemorySizeCalculator", 3)) {
            StringBuilder sb2 = new StringBuilder("Calculation complete, Calculated memory cache size: ");
            sb2.append(Formatter.formatFileSize(context, this.f10715b));
            sb2.append(", pool size: ");
            sb2.append(Formatter.formatFileSize(context, this.f10714a));
            sb2.append(", byte array size: ");
            sb2.append(Formatter.formatFileSize(context, i10));
            sb2.append(", memory class limited? ");
            sb2.append(i12 > iRound);
            sb2.append(", max size: ");
            sb2.append(Formatter.formatFileSize(context, iRound));
            sb2.append(", memoryClass: ");
            sb2.append(activityManager.getMemoryClass());
            sb2.append(", isLowMemoryDevice: ");
            sb2.append(activityManager.isLowRamDevice());
            Log.d("MemorySizeCalculator", sb2.toString());
        }
    }
}
