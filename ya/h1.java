package ya;

import android.R;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.ActivityManager;
import android.app.AlertDialog;
import android.app.KeyguardManager;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.PowerManager;
import android.os.Process;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import com.google.android.gms.ads.formats.zzg;
import com.google.android.gms.ads.nativead.NativeAdView;
import com.google.android.gms.internal.ads.zzbaj;
import com.google.android.gms.internal.ads.zzbap;
import com.google.android.gms.internal.ads.zzbar;
import com.google.android.gms.internal.ads.zzbbs;
import com.google.android.gms.internal.ads.zzbub;
import com.google.android.gms.internal.ads.zzbyz;
import com.google.android.gms.internal.ads.zzbza;
import com.google.android.gms.internal.ads.zzcdz;
import com.google.android.gms.internal.ads.zzcff;
import com.google.android.gms.internal.ads.zzdmt;
import com.google.android.gms.internal.ads.zzeyc;
import com.google.android.gms.internal.ads.zzeyf;
import com.google.android.gms.internal.ads.zzgxm;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;
import javax.annotation.concurrent.GuardedBy;

/* JADX INFO: loaded from: classes.dex */
public final class h1 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final y0 f19160i = new y0(Looper.getMainLooper());

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @GuardedBy("userAgentLock")
    public String f19164e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicReference f19161a = new AtomicReference(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AtomicReference f19162b = new AtomicReference(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f19163c = true;
    public final Object d = new Object();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f19165f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f19166g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ExecutorService f19167h = Executors.newSingleThreadExecutor();

    public static final String A(Context context) {
        Bundle bundle;
        if (context.getApplicationContext() != null) {
            context = context.getApplicationContext();
        }
        try {
            bundle = rb.c.a(context).a(128, context.getPackageName()).metaData;
        } catch (PackageManager.NameNotFoundException | NullPointerException e4) {
            x0.b("Error getting metadata", e4);
            bundle = null;
        }
        return q(bundle);
    }

    public static final String B() {
        StringBuilder sb2 = new StringBuilder(256);
        sb2.append("Mozilla/5.0 (Linux; U; Android");
        String str = Build.VERSION.RELEASE;
        if (str != null) {
            sb2.append(" ");
            sb2.append(str);
        }
        sb2.append("; ");
        sb2.append(Locale.getDefault());
        String str2 = Build.DEVICE;
        if (str2 != null) {
            sb2.append("; ");
            sb2.append(str2);
            String str3 = Build.DISPLAY;
            if (str3 != null) {
                sb2.append(" Build/");
                sb2.append(str3);
            }
        }
        sb2.append(") AppleWebKit/533 Version/4.0 Safari/533");
        return sb2.toString();
    }

    public static final String C() {
        String str = Build.MANUFACTURER;
        String str2 = Build.MODEL;
        return str2.startsWith(str) ? str2 : alldocumentreader.office.viewer.filereader.utils.d.d(str, " ", str2);
    }

    public static final DisplayMetrics D(WindowManager windowManager) {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        windowManager.getDefaultDisplay().getMetrics(displayMetrics);
        return displayMetrics;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v6, types: [android.view.ViewParent] */
    public static final long E(View view) {
        float fMin = Float.MAX_VALUE;
        do {
            if (!(view instanceof View)) {
                break;
            }
            View view2 = (View) view;
            fMin = Math.min(fMin, view2.getAlpha());
            view = view2.getParent();
        } while (fMin > 0.0f);
        return Math.round((fMin >= 0.0f ? fMin : 0.0f) * 100.0f);
    }

    public static final h0 F(Context context) {
        try {
            Object objNewInstance = context.getClassLoader().loadClass("com.google.android.gms.ads.internal.util.WorkManagerUtil").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
            if (!(objNewInstance instanceof IBinder)) {
                zzbza.zzg("Instantiated WorkManagerUtil not instance of IBinder.");
                return null;
            }
            IBinder iBinder = (IBinder) objNewInstance;
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.util.IWorkManagerUtil");
            return iInterfaceQueryLocalInterface instanceof h0 ? (h0) iInterfaceQueryLocalInterface : new f0(iBinder);
        } catch (Exception e4) {
            va.q.B.f17163g.zzu(e4, "Failed to instantiate WorkManagerUtil");
            return null;
        }
    }

    public static final boolean G(Context context, String str) {
        Context contextZza = zzbub.zza(context);
        return rb.c.a(contextZza).f15850a.getPackageManager().checkPermission(str, contextZza.getPackageName()) == 0;
    }

    public static final boolean H(Context context) {
        try {
            if (qb.f.f15533f == null) {
                qb.f.f15533f = Boolean.valueOf(qb.h.b() && context.getPackageManager().hasSystemFeature("com.google.android.play.feature.HPE_EXPERIENCE"));
            }
            return qb.f.f15533f.booleanValue();
        } catch (NoSuchMethodError unused) {
            return false;
        }
    }

    public static final boolean I(String str) {
        if (!zzbyz.zzl()) {
            return false;
        }
        zzbaj zzbajVar = zzbar.zzey;
        wa.u uVar = wa.u.d;
        if (!((Boolean) uVar.f17802c.zzb(zzbajVar)).booleanValue()) {
            return false;
        }
        String str2 = (String) uVar.f17802c.zzb(zzbar.zzeA);
        if (!str2.isEmpty()) {
            for (String str3 : str2.split(";")) {
                if (str3.equals(str)) {
                    return false;
                }
            }
        }
        String str4 = (String) wa.u.d.f17802c.zzb(zzbar.zzez);
        if (str4.isEmpty()) {
            return true;
        }
        for (String str5 : str4.split(";")) {
            if (str5.equals(str)) {
                return true;
            }
        }
        return false;
    }

    public static final boolean a(Context context) {
        try {
            context.getClassLoader().loadClass("com.google.android.gms.ads.internal.ClientApi");
            return false;
        } catch (ClassNotFoundException unused) {
            return true;
        } catch (Throwable th2) {
            zzbza.zzh("Error loading class.", th2);
            va.q.B.f17163g.zzu(th2, "AdUtil.isLiteSdk");
            return false;
        }
    }

    public static final boolean b(Context context) {
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses;
        PowerManager powerManager;
        try {
            ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
            KeyguardManager keyguardManager = (KeyguardManager) context.getSystemService("keyguard");
            if (activityManager == null || keyguardManager == null || (runningAppProcesses = activityManager.getRunningAppProcesses()) == null) {
                return false;
            }
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
                if (Process.myPid() == runningAppProcessInfo.pid) {
                    return runningAppProcessInfo.importance != 100 || keyguardManager.inKeyguardRestrictedInputMode() || (powerManager = (PowerManager) context.getSystemService("power")) == null || !powerManager.isScreenOn();
                }
            }
            return true;
        } catch (Throwable unused) {
        }
        return false;
    }

    public static final boolean c(Context context) {
        Bundle bundle;
        try {
            bundle = rb.c.a(context).a(128, context.getPackageName()).metaData;
        } catch (PackageManager.NameNotFoundException | NullPointerException e4) {
            x0.b("Error getting metadata", e4);
            bundle = null;
        }
        return TextUtils.isEmpty(q(bundle)) && !TextUtils.isEmpty(bundle.getString("com.google.android.gms.ads.INTEGRATION_MANAGER"));
    }

    public static final boolean d(Context context) {
        Window window;
        if ((context instanceof Activity) && (window = ((Activity) context).getWindow()) != null && window.getDecorView() != null) {
            Rect rect = new Rect();
            Rect rect2 = new Rect();
            window.getDecorView().getGlobalVisibleRect(rect, null);
            window.getDecorView().getWindowVisibleDisplayFrame(rect2);
            if (rect.bottom != 0 && rect2.bottom != 0 && rect.top == rect2.top) {
                return true;
            }
        }
        return false;
    }

    public static final void e(View view, int i10) {
        String strZza;
        int i11;
        int iHeight;
        int iWidth;
        String str;
        zzeyc zzeycVarZzD;
        zzeyf zzeyfVarZzP;
        View childAt = view;
        int[] iArr = new int[2];
        Rect rect = new Rect();
        try {
            String packageName = view.getContext().getPackageName();
            if (childAt instanceof zzdmt) {
                childAt = ((zzdmt) childAt).getChildAt(0);
            }
            if ((childAt instanceof zzg) || (childAt instanceof NativeAdView)) {
                strZza = "NATIVE";
                i11 = 1;
            } else {
                strZza = "UNKNOWN";
                i11 = 0;
            }
            if (childAt.getLocalVisibleRect(rect)) {
                iWidth = rect.width();
                iHeight = rect.height();
            } else {
                iHeight = 0;
                iWidth = 0;
            }
            h1 h1Var = va.q.B.f17160c;
            long jE = E(childAt);
            childAt.getLocationOnScreen(iArr);
            int i12 = iArr[0];
            int i13 = iArr[1];
            String str2 = "none";
            if (!(childAt instanceof zzcff) || (zzeyfVarZzP = ((zzcff) childAt).zzP()) == null) {
                str = "none";
            } else {
                str = zzeyfVarZzP.zzb;
                childAt.setContentDescription(str + ":" + childAt.hashCode());
            }
            if ((childAt instanceof zzcdz) && (zzeycVarZzD = ((zzcdz) childAt).zzD()) != null) {
                strZza = zzeyc.zza(zzeycVarZzD.zzb);
                i11 = zzeycVarZzD.zzf;
                str2 = zzeycVarZzD.zzF;
            }
            zzbza.zzi(String.format(Locale.US, "<Ad hashCode=%d, package=%s, adNetCls=%s, gwsQueryId=%s, format=%s, impType=%d, class=%s, x=%d, y=%d, width=%d, height=%d, vWidth=%d, vHeight=%d, alpha=%d, state=%s>", Integer.valueOf(childAt.hashCode()), packageName, str2, str, strZza, Integer.valueOf(i11), childAt.getClass().getName(), Integer.valueOf(i12), Integer.valueOf(i13), Integer.valueOf(childAt.getWidth()), Integer.valueOf(childAt.getHeight()), Integer.valueOf(iWidth), Integer.valueOf(iHeight), Long.valueOf(jE), Integer.toString(i10, 2)));
        } catch (Exception e4) {
            zzbza.zzh("Failure getting view location.", e4);
        }
    }

    public static final AlertDialog.Builder f(Context context) {
        va.q.B.f17161e.getClass();
        return new AlertDialog.Builder(context, R.style.Theme.Material.Dialog.Alert);
    }

    public static final void g(Context context, String str, String str2) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(str2);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            new l0(context, str, (String) it.next()).zzb();
        }
    }

    public static final int h(String str) {
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException e4) {
            zzbza.zzj("Could not parse value:".concat(e4.toString()));
            return 0;
        }
    }

    public static final HashMap i(Uri uri) {
        if (uri == null) {
            return null;
        }
        HashMap map = new HashMap();
        for (String str : uri.getQueryParameterNames()) {
            if (!TextUtils.isEmpty(str)) {
                map.put(str, uri.getQueryParameter(str));
            }
        }
        return map;
    }

    public static final WebResourceResponse j(HttpURLConnection httpURLConnection) throws IOException {
        h1 h1Var = va.q.B.f17160c;
        String contentType = httpURLConnection.getContentType();
        String strTrim = "";
        String strTrim2 = TextUtils.isEmpty(contentType) ? "" : contentType.split(";")[0].trim();
        String contentType2 = httpURLConnection.getContentType();
        if (!TextUtils.isEmpty(contentType2)) {
            String[] strArrSplit = contentType2.split(";");
            if (strArrSplit.length != 1) {
                for (int i10 = 1; i10 < strArrSplit.length; i10++) {
                    if (strArrSplit[i10].trim().startsWith("charset")) {
                        String[] strArrSplit2 = strArrSplit[i10].trim().split("=");
                        if (strArrSplit2.length > 1) {
                            strTrim = strArrSplit2[1].trim();
                            break;
                        }
                    }
                }
            }
        }
        String str = strTrim;
        Map<String, List<String>> headerFields = httpURLConnection.getHeaderFields();
        HashMap map = new HashMap(headerFields.size());
        for (Map.Entry<String, List<String>> entry : headerFields.entrySet()) {
            if (entry.getKey() != null && entry.getValue() != null && !entry.getValue().isEmpty()) {
                map.put(entry.getKey(), entry.getValue().get(0));
            }
        }
        i1 i1Var = va.q.B.f17161e;
        int responseCode = httpURLConnection.getResponseCode();
        String responseMessage = httpURLConnection.getResponseMessage();
        InputStream inputStream = httpURLConnection.getInputStream();
        i1Var.getClass();
        return new WebResourceResponse(strTrim2, str, responseCode, responseMessage, map, inputStream);
    }

    public static final int[] k(Activity activity) {
        View viewFindViewById;
        Window window = activity.getWindow();
        return (window == null || (viewFindViewById = window.findViewById(R.id.content)) == null) ? new int[]{0, 0} : new int[]{viewFindViewById.getWidth(), viewFindViewById.getHeight()};
    }

    public static final int[] l(Activity activity) {
        View viewFindViewById;
        Window window = activity.getWindow();
        int[] iArr = (window == null || (viewFindViewById = window.findViewById(R.id.content)) == null) ? new int[]{0, 0} : new int[]{viewFindViewById.getTop(), viewFindViewById.getBottom()};
        wa.s sVar = wa.s.f17771f;
        return new int[]{sVar.f17772a.zzb(activity, iArr[0]), sVar.f17772a.zzb(activity, iArr[1])};
    }

    public static final boolean m(View view, PowerManager powerManager, KeyguardManager keyguardManager) {
        boolean z10 = va.q.B.f17160c.f19163c || keyguardManager == null || !keyguardManager.inKeyguardRestrictedInputMode() || y(view);
        long jE = E(view);
        if (view.getVisibility() == 0 && view.isShown() && ((powerManager == null || powerManager.isScreenOn()) && z10)) {
            zzbaj zzbajVar = zzbar.zzbe;
            wa.u uVar = wa.u.d;
            if (!((Boolean) uVar.f17802c.zzb(zzbajVar)).booleanValue() || view.getLocalVisibleRect(new Rect()) || view.getGlobalVisibleRect(new Rect())) {
                if (!((Boolean) uVar.f17802c.zzb(zzbar.zziW)).booleanValue()) {
                    return true;
                }
                if (jE >= ((Integer) uVar.f17802c.zzb(zzbar.zziY)).intValue()) {
                    return true;
                }
            }
        }
        return false;
    }

    public static final void n(Context context, Intent intent) {
        if (!((Boolean) wa.u.d.f17802c.zzb(zzbar.zzjo)).booleanValue()) {
            try {
                context.startActivity(intent);
                return;
            } catch (Throwable unused) {
                intent.addFlags(268435456);
                context.startActivity(intent);
                return;
            }
        }
        try {
            try {
                context.startActivity(intent);
            } catch (SecurityException e4) {
                zzbza.zzk("", e4);
                va.q.B.f17163g.zzu(e4, "AdUtil.startActivityWithUnknownContext");
            }
        } catch (Throwable unused2) {
            intent.addFlags(268435456);
            context.startActivity(intent);
        }
    }

    public static final void o(Context context, Uri uri) {
        try {
            Intent intent = new Intent("android.intent.action.VIEW", uri);
            Bundle bundle = new Bundle();
            intent.putExtras(bundle);
            z(context, intent);
            bundle.putString("com.android.browser.application_id", context.getPackageName());
            context.startActivity(intent);
            zzbza.zze("Opening " + uri.toString() + " in a new browser.");
        } catch (ActivityNotFoundException e4) {
            zzbza.zzh("No browser is found.", e4);
        }
    }

    public static final int[] p(Activity activity) {
        int[] iArrK = k(activity);
        wa.s sVar = wa.s.f17771f;
        return new int[]{sVar.f17772a.zzb(activity, iArrK[0]), sVar.f17772a.zzb(activity, iArrK[1])};
    }

    public static String q(Bundle bundle) {
        if (bundle == null) {
            return "";
        }
        String string = bundle.getString("com.google.android.gms.ads.APPLICATION_ID");
        if (TextUtils.isEmpty(string)) {
            return "";
        }
        return (string.matches("^ca-app-pub-[0-9]{16}~[0-9]{10}$") || string.matches("^/\\d+~.+$")) ? string : "";
    }

    public static boolean r(String str, AtomicReference atomicReference, String str2) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            Pattern patternCompile = (Pattern) atomicReference.get();
            if (patternCompile == null || !str2.equals(patternCompile.pattern())) {
                patternCompile = Pattern.compile(str2);
                atomicReference.set(patternCompile);
            }
            return patternCompile.matcher(str).matches();
        } catch (PatternSyntaxException unused) {
            return false;
        }
    }

    public static int s(int i10) {
        if (i10 >= 5000) {
            return i10;
        }
        if (i10 <= 0) {
            return 60000;
        }
        zzbza.zzj("HTTP timeout too low: " + i10 + " milliseconds. Reverting to default timeout: 60000 milliseconds.");
        return 60000;
    }

    public static int x(Context context, Uri uri) {
        int i10;
        if (context == null) {
            x0.a("Trying to open chrome custom tab on a null context");
            return 3;
        }
        if (context instanceof Activity) {
            i10 = 0;
        } else {
            x0.a("Chrome Custom Tabs can only work with Activity context.");
            i10 = 2;
        }
        zzbaj zzbajVar = zzbar.zzee;
        wa.u uVar = wa.u.d;
        Boolean bool = (Boolean) uVar.f17802c.zzb(zzbajVar);
        zzbaj zzbajVar2 = zzbar.zzef;
        zzbap zzbapVar = uVar.f17802c;
        if (true == bool.equals(zzbapVar.zzb(zzbajVar2))) {
            i10 = 9;
        }
        if (i10 != 0) {
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setData(uri);
            intent.addFlags(268435456);
            context.startActivity(intent);
            return i10;
        }
        if (((Boolean) zzbapVar.zzb(zzbajVar)).booleanValue()) {
            zzbbs zzbbsVar = new zzbbs();
            zzbbsVar.zze(new e1(zzbbsVar, context, uri));
            zzbbsVar.zzb((Activity) context);
        }
        if (!((Boolean) zzbapVar.zzb(zzbajVar2)).booleanValue()) {
            return 5;
        }
        Intent intent2 = new Intent("android.intent.action.VIEW");
        if (!intent2.hasExtra("android.support.customtabs.extra.SESSION")) {
            Bundle bundle = new Bundle();
            bundle.putBinder("android.support.customtabs.extra.SESSION", null);
            intent2.putExtras(bundle);
        }
        intent2.putExtra("android.support.customtabs.extra.EXTRA_ENABLE_INSTANT_APPS", true);
        intent2.putExtras(new Bundle());
        intent2.putExtra("androidx.browser.customtabs.extra.SHARE_STATE", 0);
        intent2.setPackage(zzgxm.zza(context));
        intent2.setData(uri);
        Object obj = androidx.core.content.a.f3557a;
        androidx.core.content.a.C0022a.b(context, intent2, null);
        return 5;
    }

    /* JADX WARN: Code duplicated, block: B:4:0x0007  */
    public static final boolean y(View view) {
        Activity activity;
        View rootView = view.getRootView();
        if (rootView == null) {
            activity = null;
        } else {
            Context context = rootView.getContext();
            if (context instanceof Activity) {
                activity = (Activity) context;
            } else {
                activity = null;
            }
        }
        if (activity == null) {
            return false;
        }
        Window window = activity.getWindow();
        WindowManager.LayoutParams attributes = window != null ? window.getAttributes() : null;
        return (attributes == null || (attributes.flags & 524288) == 0) ? false : true;
    }

    public static final void z(Context context, Intent intent) {
        if (intent == null) {
            return;
        }
        Bundle extras = intent.getExtras() != null ? intent.getExtras() : new Bundle();
        extras.putBinder("android.support.customtabs.extra.SESSION", null);
        extras.putString("com.android.browser.application_id", context.getPackageName());
        intent.putExtras(extras);
    }

    public final String t(Context context, String str) {
        Context contextCreatePackageContext;
        synchronized (this.d) {
            String str2 = this.f19164e;
            if (str2 != null) {
                return str2;
            }
            if (str == null) {
                return B();
            }
            try {
                if (s0.f19220b == null) {
                    s0.f19220b = new s0();
                }
                s0 s0Var = s0.f19220b;
                if (TextUtils.isEmpty(s0Var.f19221a)) {
                    AtomicBoolean atomicBoolean = lb.h.f13926a;
                    try {
                        contextCreatePackageContext = context.createPackageContext("com.google.android.gms", 3);
                    } catch (PackageManager.NameNotFoundException unused) {
                        contextCreatePackageContext = null;
                    }
                    s0Var.f19221a = (String) p0.a(context, new r0(0, contextCreatePackageContext, context));
                }
                this.f19164e = s0Var.f19221a;
            } catch (Exception unused2) {
            }
            if (TextUtils.isEmpty(this.f19164e)) {
                this.f19164e = WebSettings.getDefaultUserAgent(context);
            }
            if (TextUtils.isEmpty(this.f19164e)) {
                this.f19164e = B();
            }
            this.f19164e = this.f19164e + " (Mobile; " + str;
            try {
                if (rb.c.a(context).c()) {
                    this.f19164e = this.f19164e + ";aia";
                }
            } catch (Exception e4) {
                va.q.B.f17163g.zzu(e4, "AdUtil.getUserAgent");
            }
            String str3 = this.f19164e + ")";
            this.f19164e = str3;
            return str3;
        }
    }

    public final void u(Context context, String str, HttpURLConnection httpURLConnection, int i10) {
        int iS = s(i10);
        zzbza.zzi("HTTP timeout: " + iS + " milliseconds.");
        httpURLConnection.setConnectTimeout(iS);
        httpURLConnection.setInstanceFollowRedirects(false);
        httpURLConnection.setReadTimeout(iS);
        if (TextUtils.isEmpty(httpURLConnection.getRequestProperty("User-Agent"))) {
            httpURLConnection.setRequestProperty("User-Agent", t(context, str));
        }
        httpURLConnection.setUseCaches(false);
    }

    @SuppressLint({"UnprotectedReceiver"})
    public final void v(Context context) {
        if (this.f19166g) {
            return;
        }
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.google.android.ads.intent.DEBUG_LOGGING_ENABLEMENT_CHANGED");
        zzbar.zzc(context);
        if (!((Boolean) wa.u.d.f17802c.zzb(zzbar.zzjn)).booleanValue() || Build.VERSION.SDK_INT < 33) {
            context.getApplicationContext().registerReceiver(new f1(), intentFilter);
        } else {
            context.getApplicationContext().registerReceiver(new f1(), intentFilter, 4);
        }
        this.f19166g = true;
    }

    @SuppressLint({"UnprotectedReceiver"})
    public final void w(Context context) {
        if (this.f19165f) {
            return;
        }
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.USER_PRESENT");
        intentFilter.addAction("android.intent.action.SCREEN_OFF");
        zzbar.zzc(context);
        if (!((Boolean) wa.u.d.f17802c.zzb(zzbar.zzjn)).booleanValue() || Build.VERSION.SDK_INT < 33) {
            context.getApplicationContext().registerReceiver(new g1(this), intentFilter);
        } else {
            context.getApplicationContext().registerReceiver(new g1(this), intentFilter, 4);
        }
        this.f19165f = true;
    }
}
