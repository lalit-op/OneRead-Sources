package va;

import android.content.Context;
import android.os.AsyncTask;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.webkit.WebView;
import com.google.ads.mediation.admob.AdMobAdapter;
import com.google.android.gms.internal.ads.zzapv;
import com.google.android.gms.internal.ads.zzapw;
import com.google.android.gms.internal.ads.zzavb;
import com.google.android.gms.internal.ads.zzbbp;
import com.google.android.gms.internal.ads.zzbby;
import com.google.android.gms.internal.ads.zzbrl;
import com.google.android.gms.internal.ads.zzbro;
import com.google.android.gms.internal.ads.zzbuj;
import com.google.android.gms.internal.ads.zzbza;
import com.google.android.gms.internal.ads.zzbzg;
import com.google.android.gms.internal.ads.zzbzn;
import com.google.android.gms.internal.ads.zzepk;
import com.google.android.gms.internal.ads.zzfut;
import java.util.Iterator;
import java.util.TreeMap;
import java.util.concurrent.Callable;
import javax.annotation.ParametersAreNonnullByDefault;
import org.json.JSONArray;
import org.json.JSONException;
import wa.a0;
import wa.b1;
import wa.d0;
import wa.e2;
import wa.e4;
import wa.h2;
import wa.k4;
import wa.l2;
import wa.m0;
import wa.q0;
import wa.t3;
import wa.u0;
import wa.x;
import wa.x1;
import wa.y0;
import wa.z3;

/* JADX INFO: loaded from: classes.dex */
@ParametersAreNonnullByDefault
public final class p extends m0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final zzbzg f17150a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final e4 f17151b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final zzfut f17152c = zzbzn.zza.zzb(new Callable() { // from class: ya.q0
        @Override // java.util.concurrent.Callable
        public final Object call() {
            va.p pVar = (va.p) this;
            return new zzapw(zzapv.zzt(pVar.f17150a.zza, pVar.d, false));
        }
    });
    public final Context d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final o f17153e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public WebView f17154f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public a0 f17155g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public zzapw f17156h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public AsyncTask f17157i;

    public p(Context context, e4 e4Var, String str, zzbzg zzbzgVar) {
        this.d = context;
        this.f17150a = zzbzgVar;
        this.f17151b = e4Var;
        this.f17154f = new WebView(context);
        this.f17153e = new o(context, str);
        r(0);
        this.f17154f.setVerticalScrollBarEnabled(false);
        this.f17154f.getSettings().setJavaScriptEnabled(true);
        this.f17154f.setWebViewClient(new l(this));
        this.f17154f.setOnTouchListener(new m(this));
    }

    public final void r(int i10) {
        if (this.f17154f == null) {
            return;
        }
        this.f17154f.setLayoutParams(new ViewGroup.LayoutParams(-1, i10));
    }

    @Override // wa.n0
    public final void zzA() {
        throw new IllegalStateException("Unused method");
    }

    @Override // wa.n0
    public final void zzB() {
        com.google.android.gms.common.internal.l.d("resume must be called on the main UI thread.");
    }

    @Override // wa.n0
    public final void zzC(x xVar) {
        throw new IllegalStateException("Unused method");
    }

    @Override // wa.n0
    public final void zzD(a0 a0Var) {
        this.f17155g = a0Var;
    }

    @Override // wa.n0
    public final void zzE(q0 q0Var) {
        throw new IllegalStateException("Unused method");
    }

    @Override // wa.n0
    public final void zzF(e4 e4Var) {
        throw new IllegalStateException("AdSize must be set before initialization");
    }

    @Override // wa.n0
    public final void zzG(u0 u0Var) {
        throw new IllegalStateException("Unused method");
    }

    @Override // wa.n0
    public final void zzH(zzavb zzavbVar) {
        throw new IllegalStateException("Unused method");
    }

    @Override // wa.n0
    public final void zzI(k4 k4Var) {
        throw new IllegalStateException("Unused method");
    }

    @Override // wa.n0
    public final void zzJ(b1 b1Var) {
    }

    @Override // wa.n0
    public final void zzK(l2 l2Var) {
        throw new IllegalStateException("Unused method");
    }

    @Override // wa.n0
    public final void zzL(boolean z10) {
        throw new IllegalStateException("Unused method");
    }

    @Override // wa.n0
    public final void zzM(zzbrl zzbrlVar) {
        throw new IllegalStateException("Unused method");
    }

    @Override // wa.n0
    public final void zzN(boolean z10) {
    }

    @Override // wa.n0
    public final void zzO(zzbbp zzbbpVar) {
        throw new IllegalStateException("Unused method");
    }

    @Override // wa.n0
    public final void zzP(x1 x1Var) {
    }

    @Override // wa.n0
    public final void zzQ(zzbro zzbroVar, String str) {
        throw new IllegalStateException("Unused method");
    }

    @Override // wa.n0
    public final void zzR(String str) {
        throw new IllegalStateException("Unused method");
    }

    @Override // wa.n0
    public final void zzS(zzbuj zzbujVar) {
        throw new IllegalStateException("Unused method");
    }

    @Override // wa.n0
    public final void zzT(String str) {
        throw new IllegalStateException("Unused method");
    }

    @Override // wa.n0
    public final void zzU(t3 t3Var) {
        throw new IllegalStateException("Unused method");
    }

    @Override // wa.n0
    public final void zzW(sb.a aVar) {
    }

    @Override // wa.n0
    public final void zzX() {
        throw new IllegalStateException("Unused method");
    }

    @Override // wa.n0
    public final boolean zzY() {
        return false;
    }

    @Override // wa.n0
    public final boolean zzZ() {
        return false;
    }

    @Override // wa.n0
    public final boolean zzaa(z3 z3Var) {
        TreeMap treeMap;
        com.google.android.gms.common.internal.l.i(this.f17154f, "This Search Ad has already been torn down");
        o oVar = this.f17153e;
        oVar.getClass();
        oVar.d = z3Var.f17832j.f17765a;
        Bundle bundle = z3Var.f17835m;
        Bundle bundle2 = bundle != null ? bundle.getBundle(AdMobAdapter.class.getName()) : null;
        if (bundle2 != null) {
            String str = (String) zzbby.zzc.zze();
            Iterator<String> it = bundle2.keySet().iterator();
            while (true) {
                boolean zHasNext = it.hasNext();
                treeMap = oVar.f17147c;
                if (!zHasNext) {
                    break;
                }
                String next = it.next();
                if (str.equals(next)) {
                    oVar.f17148e = bundle2.getString(next);
                } else if (next.startsWith("csa_")) {
                    treeMap.put(next.substring(4), bundle2.getString(next));
                }
            }
            treeMap.put("SDKVersion", this.f17150a.zza);
            if (((Boolean) zzbby.zza.zze()).booleanValue()) {
                try {
                    Bundle bundleZzc = zzepk.zzc(oVar.f17145a, new JSONArray((String) zzbby.zzb.zze()));
                    for (String str2 : bundleZzc.keySet()) {
                        treeMap.put(str2, bundleZzc.get(str2).toString());
                    }
                } catch (JSONException e4) {
                    zzbza.zzh("Flag gads:afs:csa_tcf_data_to_collect not a valid JSON array", e4);
                }
            }
        }
        this.f17157i = new n(this).execute(new Void[0]);
        return true;
    }

    @Override // wa.n0
    public final void zzab(y0 y0Var) {
        throw new IllegalStateException("Unused method");
    }

    @Override // wa.n0
    public final Bundle zzd() {
        throw new IllegalStateException("Unused method");
    }

    @Override // wa.n0
    public final e4 zzg() {
        return this.f17151b;
    }

    @Override // wa.n0
    public final a0 zzi() {
        throw new IllegalStateException("getIAdListener not implemented");
    }

    @Override // wa.n0
    public final u0 zzj() {
        throw new IllegalStateException("getIAppEventListener not implemented");
    }

    @Override // wa.n0
    public final e2 zzk() {
        return null;
    }

    @Override // wa.n0
    public final h2 zzl() {
        return null;
    }

    @Override // wa.n0
    public final sb.a zzn() {
        com.google.android.gms.common.internal.l.d("getAdFrame must be called on the main UI thread.");
        return new sb.b(this.f17154f);
    }

    public final String zzq() {
        String str = this.f17153e.f17148e;
        if (true == TextUtils.isEmpty(str)) {
            str = "www.google.com";
        }
        return androidx.appcompat.widget.wps.fc.codec.a.i("https://", str, (String) zzbby.zzd.zze());
    }

    @Override // wa.n0
    public final String zzr() {
        throw new IllegalStateException("getAdUnitId not implemented");
    }

    @Override // wa.n0
    public final String zzs() {
        return null;
    }

    @Override // wa.n0
    public final String zzt() {
        return null;
    }

    @Override // wa.n0
    public final void zzx() {
        com.google.android.gms.common.internal.l.d("destroy must be called on the main UI thread.");
        this.f17157i.cancel(true);
        this.f17152c.cancel(true);
        this.f17154f.destroy();
        this.f17154f = null;
    }

    @Override // wa.n0
    public final void zzy(z3 z3Var, d0 d0Var) {
    }

    @Override // wa.n0
    public final void zzz() {
        com.google.android.gms.common.internal.l.d("pause must be called on the main UI thread.");
    }
}
