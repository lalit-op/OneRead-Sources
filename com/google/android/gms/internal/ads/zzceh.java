package com.google.android.gms.internal.ads;

import a.j;
import android.R;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.os.Message;
import android.view.View;
import android.view.WindowManager;
import android.webkit.ConsoleMessage;
import android.webkit.GeolocationPermissions;
import android.webkit.JsPromptResult;
import android.webkit.JsResult;
import android.webkit.WebChromeClient;
import android.webkit.WebStorage;
import android.webkit.WebView;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import va.q;
import ya.h1;

/* JADX INFO: loaded from: classes2.dex */
public final class zzceh extends WebChromeClient {
    private final zzcei zza;

    public zzceh(zzcei zzceiVar) {
        this.zza = zzceiVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final Context zzb(WebView webView) {
        if (!(webView instanceof zzcei)) {
            return webView.getContext();
        }
        zzcei zzceiVar = (zzcei) webView;
        Activity activityZzi = zzceiVar.zzi();
        return activityZzi != null ? activityZzi : zzceiVar.getContext();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.webkit.WebChromeClient
    public final void onCloseWindow(WebView webView) {
        String str;
        if (webView instanceof zzcei) {
            com.google.android.gms.ads.internal.overlay.b bVarZzL = ((zzcei) webView).zzL();
            if (bVarZzL != null) {
                bVarZzL.zzb();
                return;
            }
            str = "Tried to close an AdWebView not associated with an overlay.";
        } else {
            str = "Tried to close a WebView that wasn't an AdWebView.";
        }
        zzbza.zzj(str);
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onConsoleMessage(ConsoleMessage consoleMessage) {
        String strMessage = consoleMessage.message();
        String strSourceId = consoleMessage.sourceId();
        String strJ = j.j(a.a.l("JS: ", strMessage, " (", strSourceId, ":"), consoleMessage.lineNumber(), ")");
        if (strJ.contains("Application Cache")) {
            return super.onConsoleMessage(consoleMessage);
        }
        int i10 = zzceg.zza[consoleMessage.messageLevel().ordinal()];
        if (i10 == 1) {
            zzbza.zzg(strJ);
        } else if (i10 == 2) {
            zzbza.zzj(strJ);
        } else if (i10 == 3 || i10 == 4 || i10 != 5) {
            zzbza.zzi(strJ);
        } else {
            zzbza.zze(strJ);
        }
        return super.onConsoleMessage(consoleMessage);
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onCreateWindow(WebView webView, boolean z10, boolean z11, Message message) {
        WebView.WebViewTransport webViewTransport = (WebView.WebViewTransport) message.obj;
        WebView webView2 = new WebView(webView.getContext());
        if (this.zza.zzH() != null) {
            webView2.setWebViewClient(this.zza.zzH());
        }
        webViewTransport.setWebView(webView2);
        message.sendToTarget();
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public final void onExceededDatabaseQuota(String str, String str2, long j10, long j11, long j12, WebStorage.QuotaUpdater quotaUpdater) {
        long j13 = 5242880 - j12;
        if (j13 <= 0) {
            quotaUpdater.updateQuota(j10);
            return;
        }
        if (j10 == 0) {
            if (j11 > j13 || j11 > 1048576) {
                j11 = 0;
            }
        } else if (j11 == 0) {
            j11 = Math.min(Math.min(131072L, j13) + j10, 1048576L);
        } else {
            if (j11 <= Math.min(1048576 - j10, j13)) {
                j10 += j11;
            }
            j11 = j10;
        }
        quotaUpdater.updateQuota(j11);
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0028  */
    @Override // android.webkit.WebChromeClient
    public final void onGeolocationPermissionsShowPrompt(String str, GeolocationPermissions.Callback callback) {
        boolean z10;
        if (callback != null) {
            q qVar = q.B;
            h1 h1Var = qVar.f17160c;
            if (h1.G(this.zza.getContext(), "android.permission.ACCESS_FINE_LOCATION")) {
                z10 = true;
            } else {
                h1 h1Var2 = qVar.f17160c;
                if (h1.G(this.zza.getContext(), "android.permission.ACCESS_COARSE_LOCATION")) {
                    z10 = true;
                } else {
                    z10 = false;
                }
            }
            callback.invoke(str, z10, true);
        }
    }

    @Override // android.webkit.WebChromeClient
    public final void onHideCustomView() {
        com.google.android.gms.ads.internal.overlay.b bVarZzL = this.zza.zzL();
        if (bVarZzL == null) {
            zzbza.zzj("Could not get ad overlay when hiding custom view.");
        } else {
            bVarZzL.zzf();
        }
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onJsAlert(WebView webView, String str, String str2, JsResult jsResult) {
        return zza(zzb(webView), "alert", str, str2, null, jsResult, null, false);
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onJsBeforeUnload(WebView webView, String str, String str2, JsResult jsResult) {
        return zza(zzb(webView), "onBeforeUnload", str, str2, null, jsResult, null, false);
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onJsConfirm(WebView webView, String str, String str2, JsResult jsResult) {
        return zza(zzb(webView), "confirm", str, str2, null, jsResult, null, false);
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onJsPrompt(WebView webView, String str, String str2, String str3, JsPromptResult jsPromptResult) {
        return zza(zzb(webView), "prompt", str, str2, str3, null, jsPromptResult, true);
    }

    @Override // android.webkit.WebChromeClient
    @Deprecated
    public final void onShowCustomView(View view, int i10, WebChromeClient.CustomViewCallback customViewCallback) {
        com.google.android.gms.ads.internal.overlay.b bVarZzL = this.zza.zzL();
        if (bVarZzL == null) {
            zzbza.zzj("Could not get ad overlay when showing custom view.");
            customViewCallback.onCustomViewHidden();
            return;
        }
        Activity activity = bVarZzL.f7059a;
        FrameLayout frameLayout = new FrameLayout(activity);
        bVarZzL.f7064g = frameLayout;
        frameLayout.setBackgroundColor(-16777216);
        bVarZzL.f7064g.addView(view, -1, -1);
        activity.setContentView(bVarZzL.f7064g);
        bVarZzL.f7073p = true;
        bVarZzL.f7065h = customViewCallback;
        bVarZzL.f7063f = true;
        bVarZzL.M(i10);
    }

    @Override // android.webkit.WebChromeClient
    public final void onShowCustomView(View view, WebChromeClient.CustomViewCallback customViewCallback) {
        onShowCustomView(view, -1, customViewCallback);
    }

    public final boolean zza(Context context, String str, String str2, String str3, String str4, JsResult jsResult, JsPromptResult jsPromptResult, boolean z10) {
        AlertDialog alertDialogCreate;
        va.b bVarZzd;
        try {
            zzcei zzceiVar = this.zza;
            if (zzceiVar != null && zzceiVar.zzN() != null && this.zza.zzN().zzd() != null && (bVarZzd = this.zza.zzN().zzd()) != null && !bVarZzd.b()) {
                bVarZzd.a("window." + str + "('" + str3 + "')");
                return false;
            }
            h1 h1Var = q.B.f17160c;
            AlertDialog.Builder builderF = h1.f(context);
            builderF.setTitle(str2);
            if (z10) {
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                TextView textView = new TextView(context);
                textView.setText(str3);
                EditText editText = new EditText(context);
                editText.setText(str4);
                linearLayout.addView(textView);
                linearLayout.addView(editText);
                alertDialogCreate = builderF.setView(linearLayout).setPositiveButton(R.string.ok, new zzcef(jsPromptResult, editText)).setNegativeButton(R.string.cancel, new zzcee(jsPromptResult)).setOnCancelListener(new zzced(jsPromptResult)).create();
            } else {
                alertDialogCreate = builderF.setMessage(str3).setPositiveButton(R.string.ok, new zzcec(jsResult)).setNegativeButton(R.string.cancel, new zzceb(jsResult)).setOnCancelListener(new zzcea(jsResult)).create();
            }
            alertDialogCreate.show();
            return true;
        } catch (WindowManager.BadTokenException e4) {
            zzbza.zzk("Fail to display Dialog.", e4);
        }
    }
}
