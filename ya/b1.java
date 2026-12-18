package ya;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Looper;
import android.text.TextUtils;
import com.google.android.gms.internal.ads.zzaue;
import com.google.android.gms.internal.ads.zzbar;
import com.google.android.gms.internal.ads.zzbcc;
import com.google.android.gms.internal.ads.zzbyd;
import com.google.android.gms.internal.ads.zzbza;
import com.google.android.gms.internal.ads.zzbzn;
import com.google.android.gms.internal.ads.zzfut;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import javax.annotation.concurrent.GuardedBy;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class b1 implements z0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f19115b;
    public zzfut d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @GuardedBy("lock")
    public SharedPreferences f19118f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @GuardedBy("lock")
    public SharedPreferences.Editor f19119g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @GuardedBy("lock")
    public String f19121i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @GuardedBy("lock")
    public String f19122j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f19114a = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f19116c = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @GuardedBy("lock")
    public zzaue f19117e = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @GuardedBy("lock")
    public boolean f19120h = true;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @GuardedBy("lock")
    public boolean f19123k = true;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @GuardedBy("lock")
    public String f19124l = "-1";

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @GuardedBy("lock")
    public String f19125m = "-1";

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @GuardedBy("lock")
    public String f19126n = "-1";

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @GuardedBy("lock")
    public int f19127o = -1;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @GuardedBy("lock")
    public zzbyd f19128p = new zzbyd("", 0);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @GuardedBy("lock")
    public long f19129q = 0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @GuardedBy("lock")
    public long f19130r = 0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @GuardedBy("lock")
    public int f19131s = -1;

    @GuardedBy("lock")
    public int t = 0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @GuardedBy("lock")
    public Set f19132u = Collections.emptySet();

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @GuardedBy("lock")
    public JSONObject f19133v = new JSONObject();

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @GuardedBy("lock")
    public boolean f19134w = true;

    @GuardedBy("lock")
    public boolean x = true;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @GuardedBy("lock")
    public String f19135y = null;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @GuardedBy("lock")
    public String f19136z = "";

    @GuardedBy("lock")
    public boolean A = false;

    @GuardedBy("lock")
    public String B = "";

    @GuardedBy("lock")
    public int C = -1;

    @GuardedBy("lock")
    public int D = -1;

    @GuardedBy("lock")
    public long E = 0;

    @Override // ya.z0
    public final void a(Runnable runnable) {
        this.f19116c.add(runnable);
    }

    @Override // ya.z0
    public final void b(int i10) {
        s();
        synchronized (this.f19114a) {
            if (this.D == i10) {
                return;
            }
            this.D = i10;
            SharedPreferences.Editor editor = this.f19119g;
            if (editor != null) {
                editor.putInt("sd_app_measure_npa", i10);
                this.f19119g.apply();
            }
            t();
        }
    }

    @Override // ya.z0
    public final void c(boolean z10) {
        if (((Boolean) wa.u.d.f17802c.zzb(zzbar.zziu)).booleanValue()) {
            s();
            synchronized (this.f19114a) {
                if (this.A == z10) {
                    return;
                }
                this.A = z10;
                SharedPreferences.Editor editor = this.f19119g;
                if (editor != null) {
                    editor.putBoolean("linked_device", z10);
                    this.f19119g.apply();
                }
                t();
            }
        }
    }

    @Override // ya.z0
    public final void d(int i10) {
        s();
        synchronized (this.f19114a) {
            if (this.t == i10) {
                return;
            }
            this.t = i10;
            SharedPreferences.Editor editor = this.f19119g;
            if (editor != null) {
                editor.putInt("version_code", i10);
                this.f19119g.apply();
            }
            t();
        }
    }

    @Override // ya.z0
    public final void e(long j10) {
        s();
        synchronized (this.f19114a) {
            if (this.E == j10) {
                return;
            }
            this.E = j10;
            SharedPreferences.Editor editor = this.f19119g;
            if (editor != null) {
                editor.putLong("sd_app_measure_npa_ts", j10);
                this.f19119g.apply();
            }
            t();
        }
    }

    @Override // ya.z0
    public final void f(boolean z10) {
        s();
        synchronized (this.f19114a) {
            if (z10 == this.f19123k) {
                return;
            }
            this.f19123k = z10;
            SharedPreferences.Editor editor = this.f19119g;
            if (editor != null) {
                editor.putBoolean("gad_idless", z10);
                this.f19119g.apply();
            }
            t();
        }
    }

    @Override // ya.z0
    public final void g(String str) {
        s();
        synchronized (this.f19114a) {
            if (TextUtils.equals(this.f19135y, str)) {
                return;
            }
            this.f19135y = str;
            SharedPreferences.Editor editor = this.f19119g;
            if (editor != null) {
                editor.putString("display_cutout", str);
                this.f19119g.apply();
            }
            t();
        }
    }

    @Override // ya.z0
    public final void h(String str) {
        s();
        synchronized (this.f19114a) {
            if (str.equals(this.f19121i)) {
                return;
            }
            this.f19121i = str;
            SharedPreferences.Editor editor = this.f19119g;
            if (editor != null) {
                editor.putString("content_url_hashes", str);
                this.f19119g.apply();
            }
            t();
        }
    }

    @Override // ya.z0
    public final void i(long j10) {
        s();
        synchronized (this.f19114a) {
            if (this.f19129q == j10) {
                return;
            }
            this.f19129q = j10;
            SharedPreferences.Editor editor = this.f19119g;
            if (editor != null) {
                editor.putLong("app_last_background_time_ms", j10);
                this.f19119g.apply();
            }
            t();
        }
    }

    @Override // ya.z0
    public final void j(String str) {
        s();
        synchronized (this.f19114a) {
            va.q.B.f17166j.getClass();
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (str != null && !str.equals(this.f19128p.zzc())) {
                this.f19128p = new zzbyd(str, jCurrentTimeMillis);
                SharedPreferences.Editor editor = this.f19119g;
                if (editor != null) {
                    editor.putString("app_settings_json", str);
                    this.f19119g.putLong("app_settings_last_update_ms", jCurrentTimeMillis);
                    this.f19119g.apply();
                }
                t();
                Iterator it = this.f19116c.iterator();
                while (it.hasNext()) {
                    ((Runnable) it.next()).run();
                }
                return;
            }
            this.f19128p.zzg(jCurrentTimeMillis);
        }
    }

    @Override // ya.z0
    public final void k(int i10) {
        s();
        synchronized (this.f19114a) {
            if (this.f19131s == i10) {
                return;
            }
            this.f19131s = i10;
            SharedPreferences.Editor editor = this.f19119g;
            if (editor != null) {
                editor.putInt("request_in_session_count", i10);
                this.f19119g.apply();
            }
            t();
        }
    }

    @Override // ya.z0
    public final void l(Context context) {
        synchronized (this.f19114a) {
            if (this.f19118f != null) {
                return;
            }
            this.d = zzbzn.zza.zza(new a1(this, context));
            this.f19115b = true;
        }
    }

    @Override // ya.z0
    public final void m(String str) {
        s();
        synchronized (this.f19114a) {
            if (str.equals(this.f19122j)) {
                return;
            }
            this.f19122j = str;
            SharedPreferences.Editor editor = this.f19119g;
            if (editor != null) {
                editor.putString("content_vertical_hashes", str);
                this.f19119g.apply();
            }
            t();
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x003a  */
    @Override // ya.z0
    public final void n(String str, String str2) {
        byte b10;
        s();
        synchronized (this.f19114a) {
            int iHashCode = str.hashCode();
            if (iHashCode != -2004976699) {
                if (iHashCode != 83641339) {
                    if (iHashCode == 1218895378 && str.equals("IABTCF_TCString")) {
                        b10 = 1;
                    } else {
                        b10 = -1;
                    }
                } else if (str.equals("IABTCF_gdprApplies")) {
                    b10 = 0;
                } else {
                    b10 = -1;
                }
            } else if (str.equals("IABTCF_PurposeConsents")) {
                b10 = 2;
            } else {
                b10 = -1;
            }
            if (b10 == 0) {
                this.f19124l = str2;
            } else if (b10 == 1) {
                this.f19125m = str2;
            } else if (b10 != 2) {
                return;
            } else {
                this.f19126n = str2;
            }
            if (this.f19119g != null) {
                if (str2.equals("-1")) {
                    this.f19119g.remove(str);
                } else {
                    this.f19119g.putString(str, str2);
                }
                this.f19119g.apply();
            }
            t();
        }
    }

    @Override // ya.z0
    public final void o(long j10) {
        s();
        synchronized (this.f19114a) {
            if (this.f19130r == j10) {
                return;
            }
            this.f19130r = j10;
            SharedPreferences.Editor editor = this.f19119g;
            if (editor != null) {
                editor.putLong("first_ad_req_time_ms", j10);
                this.f19119g.apply();
            }
            t();
        }
    }

    @Override // ya.z0
    public final void p(String str, String str2, boolean z10) {
        s();
        synchronized (this.f19114a) {
            JSONArray jSONArrayOptJSONArray = this.f19133v.optJSONArray(str);
            if (jSONArrayOptJSONArray == null) {
                jSONArrayOptJSONArray = new JSONArray();
            }
            int length = jSONArrayOptJSONArray.length();
            for (int i10 = 0; i10 < jSONArrayOptJSONArray.length(); i10++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i10);
                if (jSONObjectOptJSONObject == null) {
                    return;
                }
                if (str2.equals(jSONObjectOptJSONObject.optString("template_id"))) {
                    if (z10 && jSONObjectOptJSONObject.optBoolean("uses_media_view", false)) {
                        return;
                    }
                    length = i10;
                    break;
                }
            }
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("template_id", str2);
                jSONObject.put("uses_media_view", z10);
                va.q.B.f17166j.getClass();
                jSONObject.put("timestamp_ms", System.currentTimeMillis());
                jSONArrayOptJSONArray.put(length, jSONObject);
                this.f19133v.put(str, jSONArrayOptJSONArray);
            } catch (JSONException e4) {
                zzbza.zzk("Could not update native advanced settings", e4);
            }
            SharedPreferences.Editor editor = this.f19119g;
            if (editor != null) {
                editor.putString("native_advanced_settings", this.f19133v.toString());
                this.f19119g.apply();
            }
            t();
        }
    }

    @Override // ya.z0
    public final void q(boolean z10) {
        s();
        synchronized (this.f19114a) {
            if (this.f19134w == z10) {
                return;
            }
            this.f19134w = z10;
            SharedPreferences.Editor editor = this.f19119g;
            if (editor != null) {
                editor.putBoolean("content_url_opted_out", z10);
                this.f19119g.apply();
            }
            t();
        }
    }

    @Override // ya.z0
    public final void r(String str) {
        if (((Boolean) wa.u.d.f17802c.zzb(zzbar.zzif)).booleanValue()) {
            s();
            synchronized (this.f19114a) {
                if (this.f19136z.equals(str)) {
                    return;
                }
                this.f19136z = str;
                SharedPreferences.Editor editor = this.f19119g;
                if (editor != null) {
                    editor.putString("inspector_info", str);
                    this.f19119g.apply();
                }
                t();
            }
        }
    }

    public final void s() {
        zzfut zzfutVar = this.d;
        if (zzfutVar == null || zzfutVar.isDone()) {
            return;
        }
        try {
            this.d.get(1L, TimeUnit.SECONDS);
        } catch (InterruptedException e4) {
            Thread.currentThread().interrupt();
            zzbza.zzk("Interrupted while waiting for preferences loaded.", e4);
        } catch (CancellationException e10) {
            e = e10;
            zzbza.zzh("Fail to initialize AdSharedPreferenceManager.", e);
        } catch (ExecutionException e11) {
            e = e11;
            zzbza.zzh("Fail to initialize AdSharedPreferenceManager.", e);
        } catch (TimeoutException e12) {
            e = e12;
            zzbza.zzh("Fail to initialize AdSharedPreferenceManager.", e);
        }
    }

    public final void t() {
        zzbzn.zza.execute(new f(this, 1));
    }

    @Override // ya.z0
    public final void zzA(String str) {
        if (((Boolean) wa.u.d.f17802c.zzb(zzbar.zziu)).booleanValue()) {
            s();
            synchronized (this.f19114a) {
                if (this.B.equals(str)) {
                    return;
                }
                this.B = str;
                SharedPreferences.Editor editor = this.f19119g;
                if (editor != null) {
                    editor.putString("linked_ad_unit", str);
                    this.f19119g.apply();
                }
                t();
            }
        }
    }

    @Override // ya.z0
    public final void zzE(int i10) {
        s();
        synchronized (this.f19114a) {
            this.f19127o = i10;
            SharedPreferences.Editor editor = this.f19119g;
            if (editor != null) {
                if (i10 == -1) {
                    editor.remove("gad_has_consent_for_cookies");
                } else {
                    editor.putInt("gad_has_consent_for_cookies", i10);
                }
                this.f19119g.apply();
            }
            t();
        }
    }

    @Override // ya.z0
    public final boolean zzM() {
        boolean z10;
        s();
        synchronized (this.f19114a) {
            z10 = this.f19134w;
        }
        return z10;
    }

    @Override // ya.z0
    public final boolean zzN() {
        boolean z10;
        s();
        synchronized (this.f19114a) {
            z10 = this.x;
        }
        return z10;
    }

    @Override // ya.z0
    public final boolean zzO() {
        boolean z10;
        s();
        synchronized (this.f19114a) {
            z10 = this.A;
        }
        return z10;
    }

    @Override // ya.z0
    public final boolean zzP() {
        boolean z10;
        if (!((Boolean) wa.u.d.f17802c.zzb(zzbar.zzar)).booleanValue()) {
            return false;
        }
        s();
        synchronized (this.f19114a) {
            z10 = this.f19123k;
        }
        return z10;
    }

    @Override // ya.z0
    public final int zza() {
        int i10;
        s();
        synchronized (this.f19114a) {
            i10 = this.t;
        }
        return i10;
    }

    @Override // ya.z0
    public final int zzb() {
        int i10;
        s();
        synchronized (this.f19114a) {
            i10 = this.f19127o;
        }
        return i10;
    }

    @Override // ya.z0
    public final int zzc() {
        int i10;
        s();
        synchronized (this.f19114a) {
            i10 = this.f19131s;
        }
        return i10;
    }

    @Override // ya.z0
    public final long zzd() {
        long j10;
        s();
        synchronized (this.f19114a) {
            j10 = this.f19129q;
        }
        return j10;
    }

    @Override // ya.z0
    public final long zze() {
        long j10;
        s();
        synchronized (this.f19114a) {
            j10 = this.f19130r;
        }
        return j10;
    }

    @Override // ya.z0
    public final long zzf() {
        long j10;
        s();
        synchronized (this.f19114a) {
            j10 = this.E;
        }
        return j10;
    }

    @Override // ya.z0
    public final zzaue zzg() {
        if (!this.f19115b) {
            return null;
        }
        if ((zzM() && zzN()) || !((Boolean) zzbcc.zzb.zze()).booleanValue()) {
            return null;
        }
        synchronized (this.f19114a) {
            if (Looper.getMainLooper() == null) {
                return null;
            }
            if (this.f19117e == null) {
                this.f19117e = new zzaue();
            }
            this.f19117e.zze();
            zzbza.zzi("start fetching content...");
            return this.f19117e;
        }
    }

    @Override // ya.z0
    public final zzbyd zzh() {
        zzbyd zzbydVar;
        s();
        synchronized (this.f19114a) {
            zzbydVar = this.f19128p;
        }
        return zzbydVar;
    }

    @Override // ya.z0
    public final zzbyd zzi() {
        zzbyd zzbydVar;
        synchronized (this.f19114a) {
            zzbydVar = this.f19128p;
        }
        return zzbydVar;
    }

    @Override // ya.z0
    public final String zzj() {
        String str;
        s();
        synchronized (this.f19114a) {
            str = this.f19121i;
        }
        return str;
    }

    @Override // ya.z0
    public final String zzk() {
        String str;
        s();
        synchronized (this.f19114a) {
            str = this.f19122j;
        }
        return str;
    }

    @Override // ya.z0
    public final String zzl() {
        String str;
        s();
        synchronized (this.f19114a) {
            str = this.B;
        }
        return str;
    }

    @Override // ya.z0
    public final String zzm() {
        String str;
        s();
        synchronized (this.f19114a) {
            str = this.f19135y;
        }
        return str;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x003a  */
    @Override // ya.z0
    public final String zzn(String str) {
        byte b10;
        s();
        synchronized (this.f19114a) {
            int iHashCode = str.hashCode();
            if (iHashCode != -2004976699) {
                if (iHashCode != 83641339) {
                    if (iHashCode == 1218895378 && str.equals("IABTCF_TCString")) {
                        b10 = 1;
                    } else {
                        b10 = -1;
                    }
                } else if (str.equals("IABTCF_gdprApplies")) {
                    b10 = 0;
                } else {
                    b10 = -1;
                }
            } else if (str.equals("IABTCF_PurposeConsents")) {
                b10 = 2;
            } else {
                b10 = -1;
            }
            if (b10 == 0) {
                return this.f19124l;
            }
            if (b10 == 1) {
                return this.f19125m;
            }
            if (b10 != 2) {
                return null;
            }
            return this.f19126n;
        }
    }

    @Override // ya.z0
    public final String zzo() {
        String str;
        s();
        synchronized (this.f19114a) {
            str = this.f19136z;
        }
        return str;
    }

    @Override // ya.z0
    public final JSONObject zzp() {
        JSONObject jSONObject;
        s();
        synchronized (this.f19114a) {
            jSONObject = this.f19133v;
        }
        return jSONObject;
    }

    @Override // ya.z0
    public final void zzs() {
        s();
        synchronized (this.f19114a) {
            this.f19133v = new JSONObject();
            SharedPreferences.Editor editor = this.f19119g;
            if (editor != null) {
                editor.remove("native_advanced_settings");
                this.f19119g.apply();
            }
            t();
        }
    }

    @Override // ya.z0
    public final void zzz(boolean z10) {
        s();
        synchronized (this.f19114a) {
            if (this.x == z10) {
                return;
            }
            this.x = z10;
            SharedPreferences.Editor editor = this.f19119g;
            if (editor != null) {
                editor.putBoolean("content_vertical_opted_out", z10);
                this.f19119g.apply();
            }
            t();
        }
    }
}
