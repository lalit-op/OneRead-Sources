package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import javax.annotation.ParametersAreNonnullByDefault;
import qb.i;
import va.k;

/* JADX INFO: loaded from: classes2.dex */
@ParametersAreNonnullByDefault
public interface zzcei extends wa.a, zzdcc, zzcdz, zzbki, zzcff, zzcfj, zzbkv, zzatf, zzcfn, k, zzcfq, zzcfr, zzcbj, zzcfs {
    boolean canGoBack();

    void destroy();

    @Override // com.google.android.gms.internal.ads.zzcfj, com.google.android.gms.internal.ads.zzcbj
    Context getContext();

    int getHeight();

    ViewGroup.LayoutParams getLayoutParams();

    void getLocationOnScreen(int[] iArr);

    int getMeasuredHeight();

    int getMeasuredWidth();

    ViewParent getParent();

    int getWidth();

    void goBack();

    void loadData(String str, String str2, String str3);

    void loadDataWithBaseURL(String str, String str2, String str3, String str4, String str5);

    void loadUrl(String str);

    void measure(int i10, int i11);

    @Override // wa.a
    /* synthetic */ void onAdClicked();

    void onPause();

    void onResume();

    @Override // com.google.android.gms.internal.ads.zzcbj
    void setBackgroundColor(int i10);

    void setOnClickListener(View.OnClickListener onClickListener);

    void setOnTouchListener(View.OnTouchListener onTouchListener);

    void setWebChromeClient(WebChromeClient webChromeClient);

    void setWebViewClient(WebViewClient webViewClient);

    @Override // com.google.android.gms.internal.ads.zzcbj
    void zzC(zzcfe zzcfeVar);

    @Override // com.google.android.gms.internal.ads.zzcdz
    zzeyc zzD();

    Context zzE();

    @Override // com.google.android.gms.internal.ads.zzcfs
    View zzF();

    WebView zzG();

    WebViewClient zzH();

    @Override // com.google.android.gms.internal.ads.zzcfq
    zzapw zzI();

    zzaus zzJ();

    zzbdk zzK();

    com.google.android.gms.ads.internal.overlay.b zzL();

    com.google.android.gms.ads.internal.overlay.b zzM();

    zzcfv zzN();

    @Override // com.google.android.gms.internal.ads.zzcfp
    zzcfx zzO();

    @Override // com.google.android.gms.internal.ads.zzcff
    zzeyf zzP();

    sb.a zzQ();

    zzfut zzR();

    String zzS();

    void zzT(zzeyc zzeycVar, zzeyf zzeyfVar);

    void zzU();

    void zzV();

    void zzW(int i10);

    void zzX();

    void zzY();

    void zzZ(boolean z10);

    boolean zzaA();

    boolean zzaB();

    boolean zzaC();

    void zzaa();

    void zzab(String str, String str2, String str3);

    void zzac();

    void zzad(String str, zzbhp zzbhpVar);

    void zzae();

    void zzaf(com.google.android.gms.ads.internal.overlay.b bVar);

    void zzag(zzcfx zzcfxVar);

    void zzah(zzaus zzausVar);

    void zzai(boolean z10);

    void zzaj();

    void zzak(Context context);

    void zzal(boolean z10);

    void zzam(zzbdi zzbdiVar);

    void zzan(boolean z10);

    void zzao(zzbdk zzbdkVar);

    void zzap(sb.a aVar);

    void zzaq(int i10);

    void zzar(com.google.android.gms.ads.internal.overlay.b bVar);

    void zzas(boolean z10);

    void zzat(boolean z10);

    void zzau(String str, zzbhp zzbhpVar);

    void zzav(String str, i iVar);

    boolean zzaw();

    boolean zzax();

    boolean zzay(boolean z10, int i10);

    boolean zzaz();

    @Override // va.k
    /* synthetic */ void zzbj();

    @Override // va.k
    /* synthetic */ void zzbk();

    @Override // com.google.android.gms.internal.ads.zzcfj, com.google.android.gms.internal.ads.zzcbj
    Activity zzi();

    @Override // com.google.android.gms.internal.ads.zzcbj
    va.a zzj();

    @Override // com.google.android.gms.internal.ads.zzcbj
    zzbbh zzm();

    @Override // com.google.android.gms.internal.ads.zzcfr, com.google.android.gms.internal.ads.zzcbj
    zzbzg zzn();

    @Override // com.google.android.gms.internal.ads.zzcbj
    zzcfe zzq();

    @Override // com.google.android.gms.internal.ads.zzcbj
    void zzt(String str, zzccu zzccuVar);
}
