package va;

import android.content.Intent;
import android.net.Uri;
import android.os.RemoteException;
import android.text.TextUtils;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.google.android.gms.internal.ads.zzapx;
import com.google.android.gms.internal.ads.zzbyt;
import com.google.android.gms.internal.ads.zzbza;
import com.google.android.gms.internal.ads.zzezx;
import wa.a0;
import wa.s;

/* JADX INFO: loaded from: classes.dex */
public final class l extends WebViewClient {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p f17142a;

    public l(p pVar) {
        this.f17142a = pVar;
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        p pVar = this.f17142a;
        a0 a0Var = pVar.f17155g;
        if (a0Var != null) {
            try {
                a0Var.zzf(zzezx.zzd(1, null, null));
            } catch (RemoteException e4) {
                zzbza.zzl("#007 Could not call remote method.", e4);
            }
        }
        a0 a0Var2 = pVar.f17155g;
        if (a0Var2 != null) {
            try {
                a0Var2.zze(0);
            } catch (RemoteException e10) {
                zzbza.zzl("#007 Could not call remote method.", e10);
            }
        }
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
        p pVar = this.f17142a;
        int iZzy = 0;
        if (str.startsWith(pVar.zzq())) {
            return false;
        }
        if (str.startsWith("gmsg://noAdLoaded")) {
            a0 a0Var = pVar.f17155g;
            if (a0Var != null) {
                try {
                    a0Var.zzf(zzezx.zzd(3, null, null));
                } catch (RemoteException e4) {
                    zzbza.zzl("#007 Could not call remote method.", e4);
                }
            }
            a0 a0Var2 = pVar.f17155g;
            if (a0Var2 != null) {
                try {
                    a0Var2.zze(3);
                } catch (RemoteException e10) {
                    zzbza.zzl("#007 Could not call remote method.", e10);
                }
            }
            pVar.r(0);
            return true;
        }
        if (str.startsWith("gmsg://scriptLoadFailed")) {
            a0 a0Var3 = pVar.f17155g;
            if (a0Var3 != null) {
                try {
                    a0Var3.zzf(zzezx.zzd(1, null, null));
                } catch (RemoteException e11) {
                    zzbza.zzl("#007 Could not call remote method.", e11);
                }
            }
            a0 a0Var4 = pVar.f17155g;
            if (a0Var4 != null) {
                try {
                    a0Var4.zze(0);
                } catch (RemoteException e12) {
                    zzbza.zzl("#007 Could not call remote method.", e12);
                }
            }
            pVar.r(0);
            return true;
        }
        if (str.startsWith("gmsg://adResized")) {
            a0 a0Var5 = pVar.f17155g;
            if (a0Var5 != null) {
                try {
                    a0Var5.zzi();
                } catch (RemoteException e13) {
                    zzbza.zzl("#007 Could not call remote method.", e13);
                }
            }
            pVar.getClass();
            String queryParameter = Uri.parse(str).getQueryParameter("height");
            if (!TextUtils.isEmpty(queryParameter)) {
                try {
                    zzbyt zzbytVar = s.f17771f.f17772a;
                    iZzy = zzbyt.zzy(pVar.d, Integer.parseInt(queryParameter));
                } catch (NumberFormatException unused) {
                }
            }
            pVar.r(iZzy);
            return true;
        }
        if (str.startsWith("gmsg://")) {
            return true;
        }
        a0 a0Var6 = pVar.f17155g;
        if (a0Var6 != null) {
            try {
                a0Var6.zzc();
                pVar.f17155g.zzh();
            } catch (RemoteException e14) {
                zzbza.zzl("#007 Could not call remote method.", e14);
            }
        }
        if (pVar.f17156h != null) {
            Uri uriZza = Uri.parse(str);
            try {
                uriZza = pVar.f17156h.zza(uriZza, pVar.d, null, null);
            } catch (zzapx e15) {
                zzbza.zzk("Unable to process ad data", e15);
            }
            str = uriZza.toString();
        }
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(Uri.parse(str));
        pVar.d.startActivity(intent);
        return true;
    }
}
