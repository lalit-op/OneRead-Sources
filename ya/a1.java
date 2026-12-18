package ya;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Bundle;
import android.os.RemoteException;
import android.security.NetworkSecurityPolicy;
import android.webkit.CookieManager;
import com.google.android.gms.ads.AdFormat;
import com.google.android.gms.common.api.internal.LifecycleCallback;
import com.google.android.gms.internal.ads.zzbyd;
import com.google.android.gms.internal.ads.zzbza;
import com.google.android.gms.internal.measurement.zzcf;
import com.google.android.gms.measurement.internal.zzah;
import org.json.JSONException;
import org.json.JSONObject;
import wb.i3;
import wb.j6;
import wb.k7;
import wb.l4;
import wb.m5;
import wb.m7;
import wb.u4;
import wb.w3;
import wb.z2;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a1 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19106a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f19107b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f19108c;
    public final /* synthetic */ Object d;

    public /* synthetic */ a1(int i10, String str, Object obj, Object obj2) {
        this.f19106a = i10;
        this.f19108c = obj;
        this.f19107b = obj2;
        this.d = str;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // java.lang.Runnable
    public final void run() {
        String strK = null;
        strK = null;
        strK = null;
        switch (this.f19106a) {
            case 0:
                b1 b1Var = (b1) this.f19107b;
                Context context = (Context) this.f19108c;
                b1Var.getClass();
                SharedPreferences sharedPreferences = context.getSharedPreferences("admob", 0);
                SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                synchronized (b1Var.f19114a) {
                    b1Var.f19118f = sharedPreferences;
                    b1Var.f19119g = editorEdit;
                    if (Build.VERSION.SDK_INT >= 23) {
                        NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted();
                    }
                    b1Var.f19120h = b1Var.f19118f.getBoolean("use_https", b1Var.f19120h);
                    b1Var.f19134w = b1Var.f19118f.getBoolean("content_url_opted_out", b1Var.f19134w);
                    b1Var.f19121i = b1Var.f19118f.getString("content_url_hashes", b1Var.f19121i);
                    b1Var.f19123k = b1Var.f19118f.getBoolean("gad_idless", b1Var.f19123k);
                    b1Var.x = b1Var.f19118f.getBoolean("content_vertical_opted_out", b1Var.x);
                    b1Var.f19122j = b1Var.f19118f.getString("content_vertical_hashes", b1Var.f19122j);
                    b1Var.t = b1Var.f19118f.getInt("version_code", b1Var.t);
                    b1Var.f19128p = new zzbyd(b1Var.f19118f.getString("app_settings_json", b1Var.f19128p.zzc()), b1Var.f19118f.getLong("app_settings_last_update_ms", b1Var.f19128p.zza()));
                    b1Var.f19129q = b1Var.f19118f.getLong("app_last_background_time_ms", b1Var.f19129q);
                    b1Var.f19131s = b1Var.f19118f.getInt("request_in_session_count", b1Var.f19131s);
                    b1Var.f19130r = b1Var.f19118f.getLong("first_ad_req_time_ms", b1Var.f19130r);
                    b1Var.f19132u = b1Var.f19118f.getStringSet("never_pool_slots", b1Var.f19132u);
                    b1Var.f19135y = b1Var.f19118f.getString("display_cutout", b1Var.f19135y);
                    b1Var.C = b1Var.f19118f.getInt("app_measurement_npa", b1Var.C);
                    b1Var.D = b1Var.f19118f.getInt("sd_app_measure_npa", b1Var.D);
                    b1Var.E = b1Var.f19118f.getLong("sd_app_measure_npa_ts", b1Var.E);
                    b1Var.f19136z = b1Var.f19118f.getString("inspector_info", b1Var.f19136z);
                    b1Var.A = b1Var.f19118f.getBoolean("linked_device", b1Var.A);
                    b1Var.B = b1Var.f19118f.getString("linked_ad_unit", b1Var.B);
                    b1Var.f19124l = b1Var.f19118f.getString("IABTCF_gdprApplies", b1Var.f19124l);
                    b1Var.f19126n = b1Var.f19118f.getString("IABTCF_PurposeConsents", b1Var.f19126n);
                    b1Var.f19125m = b1Var.f19118f.getString("IABTCF_TCString", b1Var.f19125m);
                    b1Var.f19127o = b1Var.f19118f.getInt("gad_has_consent_for_cookies", b1Var.f19127o);
                    try {
                        b1Var.f19133v = new JSONObject(b1Var.f19118f.getString("native_advanced_settings", "{}"));
                    } catch (JSONException e4) {
                        zzbza.zzk("Could not convert native advanced settings to json object", e4);
                    }
                    b1Var.t();
                    break;
                }
                return;
            case 1:
                com.google.android.gms.ads.nonagon.signalgeneration.a aVar = (com.google.android.gms.ads.nonagon.signalgeneration.a) this.f19107b;
                Bundle bundle = (Bundle) this.f19108c;
                eb.b bVar = (eb.b) this.d;
                aVar.getClass();
                i1 i1Var = va.q.B.f17161e;
                Context context2 = aVar.f7089a;
                CookieManager cookieManagerH = i1Var.h();
                bundle.putBoolean("accept_3p_cookie", cookieManagerH != null ? cookieManagerH.acceptThirdPartyCookies(aVar.f7090b) : false);
                AdFormat adFormat = AdFormat.BANNER;
                oa.e.a aVar2 = new oa.e.a();
                aVar2.a(bundle);
                eb.a.a(context2, adFormat, new oa.e(aVar2), bVar);
                return;
            case 2:
                mb.b1 b1Var2 = (mb.b1) this.f19108c;
                int i10 = b1Var2.f14476a0;
                Object obj = this.f19107b;
                if (i10 > 0) {
                    LifecycleCallback lifecycleCallback = (LifecycleCallback) obj;
                    Bundle bundle2 = b1Var2.f14477b0;
                    lifecycleCallback.d(bundle2 != null ? bundle2.getBundle((String) this.d) : null);
                }
                if (b1Var2.f14476a0 >= 2) {
                    ((LifecycleCallback) obj).g();
                }
                if (b1Var2.f14476a0 >= 3) {
                    ((LifecycleCallback) obj).e();
                }
                if (b1Var2.f14476a0 >= 4) {
                    ((LifecycleCallback) obj).h();
                }
                if (b1Var2.f14476a0 >= 5) {
                    ((LifecycleCallback) obj).getClass();
                    return;
                }
                return;
            case 3:
                u4 u4Var = (u4) this.f19108c;
                u4Var.f18345a.b();
                u4Var.f18345a.f((wb.s) this.f19107b, (String) this.d);
                return;
            default:
                Object obj2 = this.f19107b;
                Object obj3 = this.f19108c;
                Object obj4 = this.d;
                try {
                    try {
                        w3 w3Var = ((j6) obj4).f18367a.f18130h;
                        l4.e(w3Var);
                        if (w3Var.i().f(zzah.ANALYTICS_STORAGE)) {
                            j6 j6Var = (j6) obj4;
                            z2 z2Var = j6Var.d;
                            if (z2Var == null) {
                                i3 i3Var = j6Var.f18367a.f18131i;
                                l4.g(i3Var);
                                i3Var.f18035f.a("Failed to get app instance id");
                            } else {
                                com.google.android.gms.common.internal.l.h((m7) obj2);
                                strK = z2Var.k((m7) obj2);
                                if (strK != null) {
                                    m5 m5Var = ((j6) obj4).f18367a.f18138p;
                                    l4.f(m5Var);
                                    m5Var.f18172g.set(strK);
                                    w3 w3Var2 = ((j6) obj4).f18367a.f18130h;
                                    l4.e(w3Var2);
                                    w3Var2.f18422f.b(strK);
                                }
                                ((j6) obj4).n();
                            }
                        } else {
                            i3 i3Var2 = ((j6) obj4).f18367a.f18131i;
                            l4.g(i3Var2);
                            i3Var2.f18040k.a("Analytics storage consent denied; will not get app instance id");
                            m5 m5Var2 = ((j6) obj4).f18367a.f18138p;
                            l4.f(m5Var2);
                            m5Var2.f18172g.set(null);
                            w3 w3Var3 = ((j6) obj4).f18367a.f18130h;
                            l4.e(w3Var3);
                            w3Var3.f18422f.b(null);
                        }
                    } catch (RemoteException e10) {
                        i3 i3Var3 = ((j6) obj4).f18367a.f18131i;
                        l4.g(i3Var3);
                        i3Var3.f18035f.b(e10, "Failed to get app instance id");
                    }
                    return;
                } finally {
                    k7 k7Var = ((j6) obj4).f18367a.f18134l;
                    l4.e(k7Var);
                    k7Var.B(null, (zzcf) obj3);
                }
        }
    }

    public /* synthetic */ a1(com.google.android.gms.ads.nonagon.signalgeneration.a aVar, Bundle bundle, com.google.android.gms.ads.nonagon.signalgeneration.r rVar) {
        this.f19106a = 1;
        this.f19107b = aVar;
        this.f19108c = bundle;
        this.d = rVar;
    }

    public a1(j6 j6Var, m7 m7Var, zzcf zzcfVar) {
        this.f19106a = 4;
        this.d = j6Var;
        this.f19107b = m7Var;
        this.f19108c = zzcfVar;
    }

    public /* synthetic */ a1(b1 b1Var, Context context) {
        this.f19106a = 0;
        this.f19107b = b1Var;
        this.f19108c = context;
        this.d = "admob";
    }
}
