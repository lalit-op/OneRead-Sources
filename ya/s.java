package ya;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.google.android.gms.internal.ads.zzbaj;
import com.google.android.gms.internal.ads.zzbar;
import com.google.android.gms.internal.ads.zzbza;
import com.google.android.gms.internal.ads.zzdse;
import com.google.android.gms.internal.ads.zzdsf;
import java.io.ByteArrayOutputStream;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import javax.annotation.concurrent.GuardedBy;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f19214a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @GuardedBy("lock")
    public String f19215b = "";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @GuardedBy("lock")
    public String f19216c = "";

    @GuardedBy("lock")
    public boolean d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @GuardedBy("lock")
    public boolean f19217e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f19218f = "";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public zzdsf f19219g;

    public static void e(String str, Context context, boolean z10, boolean z11) {
        if (context instanceof Activity) {
            h1.f19160i.post(new r(context, str, z10, z11));
        } else {
            zzbza.zzi("Can not create dialog without Activity Context");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final String j(Context context, String str, String str2) {
        String strValueOf;
        String str3;
        HashMap map = new HashMap();
        map.put("User-Agent", va.q.B.f17160c.t(context, str2));
        new e0(context);
        c0 c0VarA = e0.a(0, str, map, null);
        try {
            return (String) c0VarA.get(((Integer) wa.u.d.f17802c.zzb(zzbar.zzep)).intValue(), TimeUnit.MILLISECONDS);
        } catch (InterruptedException e4) {
            e = e4;
            strValueOf = String.valueOf(str);
            str3 = "Interrupted while retrieving a response from: ";
            zzbza.zzh(str3.concat(strValueOf), e);
            c0VarA.cancel(true);
            return null;
        } catch (TimeoutException e10) {
            e = e10;
            strValueOf = String.valueOf(str);
            str3 = "Timeout while retrieving a response from: ";
            zzbza.zzh(str3.concat(strValueOf), e);
            c0VarA.cancel(true);
            return null;
        } catch (Exception e11) {
            zzbza.zzh("Error retrieving a response from: ".concat(String.valueOf(str)), e11);
            return null;
        }
    }

    public final void a(Context context) {
        zzdsf zzdsfVar;
        if (!((Boolean) wa.u.d.f17802c.zzb(zzbar.zziu)).booleanValue() || (zzdsfVar = this.f19219g) == null) {
            return;
        }
        zzdsfVar.zzh(new p(this, context), zzdse.DEBUG_MENU);
    }

    public final void b(Context context, String str, String str2) {
        h1 h1Var = va.q.B.f17160c;
        h1.o(context, k(context, (String) wa.u.d.f17802c.zzb(zzbar.zzel), str, str2));
    }

    public final void c(Context context, String str, String str2, String str3) {
        Uri.Builder builderBuildUpon = k(context, (String) wa.u.d.f17802c.zzb(zzbar.zzeo), str3, str).buildUpon();
        builderBuildUpon.appendQueryParameter("debugData", str2);
        h1 h1Var = va.q.B.f17160c;
        h1.g(context, str, builderBuildUpon.build().toString());
    }

    public final void d(boolean z10) {
        synchronized (this.f19214a) {
            try {
                this.f19217e = z10;
                if (((Boolean) wa.u.d.f17802c.zzb(zzbar.zziu)).booleanValue()) {
                    va.q.B.f17163g.zzh().c(z10);
                    zzdsf zzdsfVar = this.f19219g;
                    if (zzdsfVar != null) {
                        zzdsfVar.zzj(z10);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final boolean f(Context context, String str, String str2) {
        zzbaj zzbajVar = zzbar.zzen;
        wa.u uVar = wa.u.d;
        String strJ = j(context, k(context, (String) uVar.f17802c.zzb(zzbajVar), str, str2).toString(), str2);
        if (TextUtils.isEmpty(strJ)) {
            zzbza.zze("Not linked for debug signals.");
            return false;
        }
        try {
            boolean zEquals = "1".equals(new JSONObject(strJ.trim()).optString("debug_mode"));
            d(zEquals);
            if (((Boolean) uVar.f17802c.zzb(zzbar.zziu)).booleanValue()) {
                z0 z0VarZzh = va.q.B.f17163g.zzh();
                if (true != zEquals) {
                    str = "";
                }
                z0VarZzh.zzA(str);
            }
            return zEquals;
        } catch (JSONException e4) {
            zzbza.zzk("Fail to get debug mode response json.", e4);
            return false;
        }
    }

    public final boolean g() {
        boolean z10;
        synchronized (this.f19214a) {
            z10 = this.f19217e;
        }
        return z10;
    }

    public final boolean h() {
        boolean z10;
        synchronized (this.f19214a) {
            z10 = this.d;
        }
        return z10;
    }

    public final boolean i(Context context, String str, String str2, String str3) {
        if (TextUtils.isEmpty(str2) || !h()) {
            return false;
        }
        zzbza.zze("Sending troubleshooting signals to the server.");
        c(context, str, str2, str3);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0069 A[Catch: all -> 0x0080, TryCatch #0 {, blocks: (B:4:0x000b, B:6:0x0013, B:7:0x0019, B:10:0x0039, B:12:0x0041, B:14:0x0052, B:17:0x0064, B:9:0x0032, B:18:0x0069, B:19:0x006b), top: B:25:0x000b, inners: #1, #2 }] */
    public final Uri k(Context context, String str, String str2, String str3) {
        String str4;
        String str5;
        Uri.Builder builderBuildUpon = Uri.parse(str).buildUpon();
        synchronized (this.f19214a) {
            if (TextUtils.isEmpty(this.f19215b)) {
                h1 h1Var = va.q.B.f17160c;
                try {
                    FileInputStream fileInputStreamOpenFileInput = context.openFileInput("debug_signals_id.txt");
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    qb.g.b(fileInputStreamOpenFileInput, byteArrayOutputStream, true);
                    str5 = new String(byteArrayOutputStream.toByteArray(), "UTF-8");
                } catch (IOException unused) {
                    zzbza.zze("Error reading from internal storage.");
                    str5 = "";
                }
                this.f19215b = str5;
                if (TextUtils.isEmpty(str5)) {
                    h1 h1Var2 = va.q.B.f17160c;
                    String string = UUID.randomUUID().toString();
                    this.f19215b = string;
                    try {
                        FileOutputStream fileOutputStreamOpenFileOutput = context.openFileOutput("debug_signals_id.txt", 0);
                        fileOutputStreamOpenFileOutput.write(string.getBytes("UTF-8"));
                        fileOutputStreamOpenFileOutput.close();
                    } catch (Exception e4) {
                        zzbza.zzh("Error writing to file in internal storage.", e4);
                    }
                    str4 = this.f19215b;
                } else {
                    str4 = this.f19215b;
                }
            } else {
                str4 = this.f19215b;
            }
            throw th;
        }
        builderBuildUpon.appendQueryParameter("linkedDeviceId", str4);
        builderBuildUpon.appendQueryParameter("adSlotPath", str2);
        builderBuildUpon.appendQueryParameter("afmaVersion", str3);
        return builderBuildUpon.build();
    }
}
