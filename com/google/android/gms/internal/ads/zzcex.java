package com.google.android.gms.internal.ads;

import alldocumentreader.office.viewer.filereader.R;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.GradientDrawable;
import android.media.AudioManager;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;
import qb.i;
import va.q;
import wa.u;
import xa.g;
import ya.h0;
import ya.h1;
import ya.y0;

/* JADX INFO: loaded from: classes2.dex */
public final class zzcex extends FrameLayout implements zzcei {
    private final zzcei zza;
    private final zzcay zzb;
    private final AtomicBoolean zzc;

    /* JADX WARN: Multi-variable type inference failed */
    public zzcex(zzcei zzceiVar) {
        super(zzceiVar.getContext());
        this.zzc = new AtomicBoolean();
        this.zza = zzceiVar;
        this.zzb = new zzcay(zzceiVar.zzE(), this, this);
        addView((View) zzceiVar);
    }

    @Override // com.google.android.gms.internal.ads.zzcei
    public final boolean canGoBack() {
        return this.zza.canGoBack();
    }

    @Override // com.google.android.gms.internal.ads.zzcei
    public final void destroy() {
        final sb.a aVarZzQ = zzQ();
        if (aVarZzQ == null) {
            this.zza.destroy();
            return;
        }
        y0 y0Var = h1.f19160i;
        y0Var.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcev
            @Override // java.lang.Runnable
            public final void run() {
                sb.a aVar = aVarZzQ;
                zzeap zzeapVar = q.B.f17178w;
                if (((Boolean) u.d.f17802c.zzb(zzbar.zzeC)).booleanValue() && zzffi.zzb()) {
                    Object objI = sb.b.I(aVar);
                    if (objI instanceof zzffk) {
                        ((zzffk) objI).zzc();
                    }
                }
            }
        });
        final zzcei zzceiVar = this.zza;
        zzceiVar.getClass();
        y0Var.postDelayed(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcew
            @Override // java.lang.Runnable
            public final void run() {
                zzceiVar.destroy();
            }
        }, ((Integer) u.d.f17802c.zzb(zzbar.zzeD)).intValue());
    }

    @Override // com.google.android.gms.internal.ads.zzcei
    public final void goBack() {
        this.zza.goBack();
    }

    @Override // com.google.android.gms.internal.ads.zzcei
    public final void loadData(String str, String str2, String str3) {
        this.zza.loadData(str, "text/html", str3);
    }

    @Override // com.google.android.gms.internal.ads.zzcei
    public final void loadDataWithBaseURL(String str, String str2, String str3, String str4, String str5) {
        this.zza.loadDataWithBaseURL(str, str2, "text/html", "UTF-8", null);
    }

    @Override // com.google.android.gms.internal.ads.zzcei
    public final void loadUrl(String str) {
        this.zza.loadUrl(str);
    }

    @Override // com.google.android.gms.internal.ads.zzcei, wa.a
    public final void onAdClicked() {
        zzcei zzceiVar = this.zza;
        if (zzceiVar != null) {
            zzceiVar.onAdClicked();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcei
    public final void onPause() {
        this.zzb.zze();
        this.zza.onPause();
    }

    @Override // com.google.android.gms.internal.ads.zzcei
    public final void onResume() {
        this.zza.onResume();
    }

    @Override // android.view.View, com.google.android.gms.internal.ads.zzcei
    public final void setOnClickListener(View.OnClickListener onClickListener) {
        this.zza.setOnClickListener(onClickListener);
    }

    @Override // android.view.View, com.google.android.gms.internal.ads.zzcei
    public final void setOnTouchListener(View.OnTouchListener onTouchListener) {
        this.zza.setOnTouchListener(onTouchListener);
    }

    @Override // com.google.android.gms.internal.ads.zzcei
    public final void setWebChromeClient(WebChromeClient webChromeClient) {
        this.zza.setWebChromeClient(webChromeClient);
    }

    @Override // com.google.android.gms.internal.ads.zzcei
    public final void setWebViewClient(WebViewClient webViewClient) {
        this.zza.setWebViewClient(webViewClient);
    }

    @Override // com.google.android.gms.internal.ads.zzcbj
    public final void zzA(int i10) {
        this.zza.zzA(i10);
    }

    @Override // com.google.android.gms.internal.ads.zzcbj
    public final void zzB(int i10) {
        this.zzb.zzf(i10);
    }

    @Override // com.google.android.gms.internal.ads.zzcei, com.google.android.gms.internal.ads.zzcbj
    public final void zzC(zzcfe zzcfeVar) {
        this.zza.zzC(zzcfeVar);
    }

    @Override // com.google.android.gms.internal.ads.zzcei, com.google.android.gms.internal.ads.zzcdz
    public final zzeyc zzD() {
        return this.zza.zzD();
    }

    @Override // com.google.android.gms.internal.ads.zzcei
    public final Context zzE() {
        return this.zza.zzE();
    }

    @Override // com.google.android.gms.internal.ads.zzcei, com.google.android.gms.internal.ads.zzcfs
    public final View zzF() {
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzcei
    public final WebView zzG() {
        return (WebView) this.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzcei
    public final WebViewClient zzH() {
        return this.zza.zzH();
    }

    @Override // com.google.android.gms.internal.ads.zzcei, com.google.android.gms.internal.ads.zzcfq
    public final zzapw zzI() {
        return this.zza.zzI();
    }

    @Override // com.google.android.gms.internal.ads.zzcei
    public final zzaus zzJ() {
        return this.zza.zzJ();
    }

    @Override // com.google.android.gms.internal.ads.zzcei
    public final zzbdk zzK() {
        return this.zza.zzK();
    }

    @Override // com.google.android.gms.internal.ads.zzcei
    public final com.google.android.gms.ads.internal.overlay.b zzL() {
        return this.zza.zzL();
    }

    @Override // com.google.android.gms.internal.ads.zzcei
    public final com.google.android.gms.ads.internal.overlay.b zzM() {
        return this.zza.zzM();
    }

    @Override // com.google.android.gms.internal.ads.zzcei
    public final zzcfv zzN() {
        return ((zzcfb) this.zza).zzaJ();
    }

    @Override // com.google.android.gms.internal.ads.zzcei, com.google.android.gms.internal.ads.zzcfp
    public final zzcfx zzO() {
        return this.zza.zzO();
    }

    @Override // com.google.android.gms.internal.ads.zzcei, com.google.android.gms.internal.ads.zzcff
    public final zzeyf zzP() {
        return this.zza.zzP();
    }

    @Override // com.google.android.gms.internal.ads.zzcei
    public final sb.a zzQ() {
        return this.zza.zzQ();
    }

    @Override // com.google.android.gms.internal.ads.zzcei
    public final zzfut zzR() {
        return this.zza.zzR();
    }

    @Override // com.google.android.gms.internal.ads.zzcei
    public final String zzS() {
        return this.zza.zzS();
    }

    @Override // com.google.android.gms.internal.ads.zzcei
    public final void zzT(zzeyc zzeycVar, zzeyf zzeyfVar) {
        this.zza.zzT(zzeycVar, zzeyfVar);
    }

    @Override // com.google.android.gms.internal.ads.zzcei
    public final void zzU() {
        this.zzb.zzd();
        this.zza.zzU();
    }

    @Override // com.google.android.gms.internal.ads.zzcei
    public final void zzV() {
        this.zza.zzV();
    }

    @Override // com.google.android.gms.internal.ads.zzcei
    public final void zzW(int i10) {
        this.zza.zzW(i10);
    }

    @Override // com.google.android.gms.internal.ads.zzcei
    public final void zzX() {
        this.zza.zzX();
    }

    @Override // com.google.android.gms.internal.ads.zzcei
    public final void zzY() {
        zzcei zzceiVar = this.zza;
        HashMap map = new HashMap(3);
        q qVar = q.B;
        map.put("app_muted", String.valueOf(qVar.f17164h.d()));
        map.put("app_volume", String.valueOf(qVar.f17164h.a()));
        zzcfb zzcfbVar = (zzcfb) zzceiVar;
        AudioManager audioManager = (AudioManager) zzcfbVar.getContext().getSystemService("audio");
        float f10 = 0.0f;
        if (audioManager != null) {
            int streamMaxVolume = audioManager.getStreamMaxVolume(3);
            int streamVolume = audioManager.getStreamVolume(3);
            if (streamMaxVolume != 0) {
                f10 = streamVolume / streamMaxVolume;
            }
        }
        map.put("device_volume", String.valueOf(f10));
        zzcfbVar.zzd("volume", map);
    }

    @Override // com.google.android.gms.internal.ads.zzcei
    public final void zzZ(boolean z10) {
        this.zza.zzZ(z10);
    }

    @Override // com.google.android.gms.internal.ads.zzbkv
    public final void zza(String str) {
        ((zzcfb) this.zza).zzaO(str);
    }

    @Override // com.google.android.gms.internal.ads.zzcei
    public final boolean zzaA() {
        return this.zza.zzaA();
    }

    @Override // com.google.android.gms.internal.ads.zzcei
    public final boolean zzaB() {
        return this.zzc.get();
    }

    @Override // com.google.android.gms.internal.ads.zzcei
    public final boolean zzaC() {
        return this.zza.zzaC();
    }

    @Override // com.google.android.gms.internal.ads.zzcfn
    public final void zzaD(g gVar, boolean z10) {
        this.zza.zzaD(gVar, z10);
    }

    @Override // com.google.android.gms.internal.ads.zzcfn
    public final void zzaE(h0 h0Var, zzeaf zzeafVar, zzdpi zzdpiVar, zzfdk zzfdkVar, String str, String str2, int i10) {
        this.zza.zzaE(h0Var, zzeafVar, zzdpiVar, zzfdkVar, str, str2, 14);
    }

    @Override // com.google.android.gms.internal.ads.zzcfn
    public final void zzaF(boolean z10, int i10, boolean z11) {
        this.zza.zzaF(z10, i10, z11);
    }

    @Override // com.google.android.gms.internal.ads.zzcfn
    public final void zzaG(boolean z10, int i10, String str, boolean z11) {
        this.zza.zzaG(z10, i10, str, z11);
    }

    @Override // com.google.android.gms.internal.ads.zzcfn
    public final void zzaH(boolean z10, int i10, String str, String str2, boolean z11) {
        this.zza.zzaH(z10, i10, str, str2, z11);
    }

    @Override // com.google.android.gms.internal.ads.zzcei
    public final void zzaa() {
        this.zza.zzaa();
    }

    @Override // com.google.android.gms.internal.ads.zzcei
    public final void zzab(String str, String str2, String str3) {
        this.zza.zzab(str, str2, null);
    }

    @Override // com.google.android.gms.internal.ads.zzcei
    public final void zzac() {
        this.zza.zzac();
    }

    @Override // com.google.android.gms.internal.ads.zzcei
    public final void zzad(String str, zzbhp zzbhpVar) {
        this.zza.zzad(str, zzbhpVar);
    }

    @Override // com.google.android.gms.internal.ads.zzcei
    public final void zzae() {
        TextView textView = new TextView(getContext());
        q qVar = q.B;
        h1 h1Var = qVar.f17160c;
        Resources resourcesZzd = qVar.f17163g.zzd();
        textView.setText(resourcesZzd != null ? resourcesZzd.getString(R.string.f336s7) : "Test Ad");
        textView.setTextSize(15.0f);
        textView.setTextColor(-1);
        textView.setPadding(5, 0, 5, 0);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setColor(-12303292);
        gradientDrawable.setCornerRadius(8.0f);
        textView.setBackground(gradientDrawable);
        addView(textView, new FrameLayout.LayoutParams(-2, -2, 49));
        bringChildToFront(textView);
    }

    @Override // com.google.android.gms.internal.ads.zzcei
    public final void zzaf(com.google.android.gms.ads.internal.overlay.b bVar) {
        this.zza.zzaf(bVar);
    }

    @Override // com.google.android.gms.internal.ads.zzcei
    public final void zzag(zzcfx zzcfxVar) {
        this.zza.zzag(zzcfxVar);
    }

    @Override // com.google.android.gms.internal.ads.zzcei
    public final void zzah(zzaus zzausVar) {
        this.zza.zzah(zzausVar);
    }

    @Override // com.google.android.gms.internal.ads.zzcei
    public final void zzai(boolean z10) {
        this.zza.zzai(z10);
    }

    @Override // com.google.android.gms.internal.ads.zzcei
    public final void zzaj() {
        setBackgroundColor(0);
        this.zza.setBackgroundColor(0);
    }

    @Override // com.google.android.gms.internal.ads.zzcei
    public final void zzak(Context context) {
        this.zza.zzak(context);
    }

    @Override // com.google.android.gms.internal.ads.zzcei
    public final void zzal(boolean z10) {
        this.zza.zzal(z10);
    }

    @Override // com.google.android.gms.internal.ads.zzcei
    public final void zzam(zzbdi zzbdiVar) {
        this.zza.zzam(zzbdiVar);
    }

    @Override // com.google.android.gms.internal.ads.zzcei
    public final void zzan(boolean z10) {
        this.zza.zzan(z10);
    }

    @Override // com.google.android.gms.internal.ads.zzcei
    public final void zzao(zzbdk zzbdkVar) {
        this.zza.zzao(zzbdkVar);
    }

    @Override // com.google.android.gms.internal.ads.zzcei
    public final void zzap(sb.a aVar) {
        this.zza.zzap(aVar);
    }

    @Override // com.google.android.gms.internal.ads.zzcei
    public final void zzaq(int i10) {
        this.zza.zzaq(i10);
    }

    @Override // com.google.android.gms.internal.ads.zzcei
    public final void zzar(com.google.android.gms.ads.internal.overlay.b bVar) {
        this.zza.zzar(bVar);
    }

    @Override // com.google.android.gms.internal.ads.zzcei
    public final void zzas(boolean z10) {
        this.zza.zzas(z10);
    }

    @Override // com.google.android.gms.internal.ads.zzcei
    public final void zzat(boolean z10) {
        this.zza.zzat(z10);
    }

    @Override // com.google.android.gms.internal.ads.zzcei
    public final void zzau(String str, zzbhp zzbhpVar) {
        this.zza.zzau(str, zzbhpVar);
    }

    @Override // com.google.android.gms.internal.ads.zzcei
    public final void zzav(String str, i iVar) {
        this.zza.zzav(str, iVar);
    }

    @Override // com.google.android.gms.internal.ads.zzcei
    public final boolean zzaw() {
        return this.zza.zzaw();
    }

    @Override // com.google.android.gms.internal.ads.zzcei
    public final boolean zzax() {
        return this.zza.zzax();
    }

    @Override // com.google.android.gms.internal.ads.zzcei
    public final boolean zzay(boolean z10, int i10) {
        if (!this.zzc.compareAndSet(false, true)) {
            return true;
        }
        if (((Boolean) u.d.f17802c.zzb(zzbar.zzaF)).booleanValue()) {
            return false;
        }
        if (this.zza.getParent() instanceof ViewGroup) {
            ((ViewGroup) this.zza.getParent()).removeView((View) this.zza);
        }
        this.zza.zzay(z10, i10);
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzcei
    public final boolean zzaz() {
        return this.zza.zzaz();
    }

    @Override // com.google.android.gms.internal.ads.zzbkv
    public final void zzb(String str, String str2) {
        this.zza.zzb("window.inspectorInfo", str2);
    }

    @Override // com.google.android.gms.internal.ads.zzcei, va.k
    public final void zzbj() {
        this.zza.zzbj();
    }

    @Override // com.google.android.gms.internal.ads.zzcei, va.k
    public final void zzbk() {
        this.zza.zzbk();
    }

    @Override // com.google.android.gms.internal.ads.zzcbj
    public final String zzbl() {
        return this.zza.zzbl();
    }

    @Override // com.google.android.gms.internal.ads.zzcbj
    public final String zzbm() {
        return this.zza.zzbm();
    }

    @Override // com.google.android.gms.internal.ads.zzatf
    public final void zzc(zzate zzateVar) {
        this.zza.zzc(zzateVar);
    }

    @Override // com.google.android.gms.internal.ads.zzbki
    public final void zzd(String str, Map map) {
        this.zza.zzd(str, map);
    }

    @Override // com.google.android.gms.internal.ads.zzbki
    public final void zze(String str, JSONObject jSONObject) {
        this.zza.zze(str, jSONObject);
    }

    @Override // com.google.android.gms.internal.ads.zzcbj
    public final int zzf() {
        return this.zza.zzf();
    }

    @Override // com.google.android.gms.internal.ads.zzcbj
    public final int zzg() {
        return ((Boolean) u.d.f17802c.zzb(zzbar.zzdt)).booleanValue() ? this.zza.getMeasuredHeight() : getMeasuredHeight();
    }

    @Override // com.google.android.gms.internal.ads.zzcbj
    public final int zzh() {
        return ((Boolean) u.d.f17802c.zzb(zzbar.zzdt)).booleanValue() ? this.zza.getMeasuredWidth() : getMeasuredWidth();
    }

    @Override // com.google.android.gms.internal.ads.zzcei, com.google.android.gms.internal.ads.zzcfj, com.google.android.gms.internal.ads.zzcbj
    public final Activity zzi() {
        return this.zza.zzi();
    }

    @Override // com.google.android.gms.internal.ads.zzcei, com.google.android.gms.internal.ads.zzcbj
    public final va.a zzj() {
        return this.zza.zzj();
    }

    @Override // com.google.android.gms.internal.ads.zzcbj
    public final zzbbg zzk() {
        return this.zza.zzk();
    }

    @Override // com.google.android.gms.internal.ads.zzbkv
    public final void zzl(String str, JSONObject jSONObject) {
        ((zzcfb) this.zza).zzb(str, jSONObject.toString());
    }

    @Override // com.google.android.gms.internal.ads.zzcei, com.google.android.gms.internal.ads.zzcbj
    public final zzbbh zzm() {
        return this.zza.zzm();
    }

    @Override // com.google.android.gms.internal.ads.zzcei, com.google.android.gms.internal.ads.zzcfr, com.google.android.gms.internal.ads.zzcbj
    public final zzbzg zzn() {
        return this.zza.zzn();
    }

    @Override // com.google.android.gms.internal.ads.zzcbj
    public final zzcay zzo() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzcbj
    public final zzccu zzp(String str) {
        return this.zza.zzp(str);
    }

    @Override // com.google.android.gms.internal.ads.zzcei, com.google.android.gms.internal.ads.zzcbj
    public final zzcfe zzq() {
        return this.zza.zzq();
    }

    @Override // com.google.android.gms.internal.ads.zzdcc
    public final void zzr() {
        zzcei zzceiVar = this.zza;
        if (zzceiVar != null) {
            zzceiVar.zzr();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzdcc
    public final void zzs() {
        zzcei zzceiVar = this.zza;
        if (zzceiVar != null) {
            zzceiVar.zzs();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcei, com.google.android.gms.internal.ads.zzcbj
    public final void zzt(String str, zzccu zzccuVar) {
        this.zza.zzt(str, zzccuVar);
    }

    @Override // com.google.android.gms.internal.ads.zzcbj
    public final void zzu() {
        this.zza.zzu();
    }

    @Override // com.google.android.gms.internal.ads.zzcbj
    public final void zzv(boolean z10, long j10) {
        this.zza.zzv(z10, j10);
    }

    @Override // com.google.android.gms.internal.ads.zzcbj
    public final void zzw() {
        this.zza.zzw();
    }

    @Override // com.google.android.gms.internal.ads.zzcbj
    public final void zzx(int i10) {
    }

    @Override // com.google.android.gms.internal.ads.zzcbj
    public final void zzy(int i10) {
    }

    @Override // com.google.android.gms.internal.ads.zzcbj
    public final void zzz(boolean z10) {
        this.zza.zzz(false);
    }
}
