package com.google.android.gms.internal.ads;

import android.content.Context;
import android.graphics.Rect;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.EditText;
import android.widget.TextView;
import com.google.ads.mediation.facebook.FacebookMediationAdapter;
import javax.annotation.ParametersAreNonnullByDefault;
import org.json.JSONException;
import org.json.JSONObject;
import va.q;
import wa.u;

/* JADX INFO: loaded from: classes2.dex */
@ParametersAreNonnullByDefault
public final class zzaue extends Thread {
    private boolean zza;
    private boolean zzb;
    private final Object zzc;
    private final zzatv zzd;
    private final int zze;
    private final int zzf;
    private final int zzg;
    private final int zzh;
    private final int zzi;
    private final int zzj;
    private final int zzk;
    private final int zzl;
    private final String zzm;
    private final boolean zzn;
    private final boolean zzo;
    private final boolean zzp;

    public zzaue() {
        zzatv zzatvVar = new zzatv();
        this.zza = false;
        this.zzb = false;
        this.zzd = zzatvVar;
        this.zzc = new Object();
        this.zzf = ((Long) zzbcc.zzd.zze()).intValue();
        this.zzg = ((Long) zzbcc.zza.zze()).intValue();
        this.zzh = ((Long) zzbcc.zze.zze()).intValue();
        this.zzi = ((Long) zzbcc.zzc.zze()).intValue();
        zzbaj zzbajVar = zzbar.zzQ;
        u uVar = u.d;
        this.zzj = ((Integer) uVar.f17802c.zzb(zzbajVar)).intValue();
        this.zzk = ((Integer) uVar.f17802c.zzb(zzbar.zzR)).intValue();
        this.zzl = ((Integer) uVar.f17802c.zzb(zzbar.zzS)).intValue();
        this.zze = ((Long) zzbcc.zzf.zze()).intValue();
        this.zzm = (String) uVar.f17802c.zzb(zzbar.zzU);
        this.zzn = ((Boolean) uVar.f17802c.zzb(zzbar.zzV)).booleanValue();
        this.zzo = ((Boolean) uVar.f17802c.zzb(zzbar.zzW)).booleanValue();
        this.zzp = ((Boolean) uVar.f17802c.zzb(zzbar.zzX)).booleanValue();
        setName("ContentFetchTask");
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x00ee */
    /* JADX WARN: Code duplicated, block: B:66:0x00e0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:68:0x00dc A[EXC_TOP_SPLITTER, LOOP:1: B:68:0x00dc->B:73:0x00dc, LOOP_START, SYNTHETIC] */
    @Override // java.lang.Thread, java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void run() {
        /*
            Method dump skipped, instruction units count: 241
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzaue.run():void");
    }

    public final zzatu zza() {
        return this.zzd.zza(this.zzp);
    }

    public final zzaud zzb(View view, zzatu zzatuVar) {
        if (view == null) {
            return new zzaud(this, 0, 0);
        }
        boolean globalVisibleRect = view.getGlobalVisibleRect(new Rect());
        if ((view instanceof TextView) && !(view instanceof EditText)) {
            CharSequence text = ((TextView) view).getText();
            if (TextUtils.isEmpty(text)) {
                return new zzaud(this, 0, 0);
            }
            zzatuVar.zzk(text.toString(), globalVisibleRect, view.getX(), view.getY(), view.getWidth(), view.getHeight());
            return new zzaud(this, 1, 0);
        }
        if ((view instanceof WebView) && !(view instanceof zzcei)) {
            WebView webView = (WebView) view;
            zzatuVar.zzh();
            webView.post(new zzauc(this, zzatuVar, webView, globalVisibleRect));
            return new zzaud(this, 0, 1);
        }
        if (!(view instanceof ViewGroup)) {
            return new zzaud(this, 0, 0);
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int i10 = 0;
        int i11 = 0;
        for (int i12 = 0; i12 < viewGroup.getChildCount(); i12++) {
            zzaud zzaudVarZzb = zzb(viewGroup.getChildAt(i12), zzatuVar);
            i10 += zzaudVarZzb.zza;
            i11 += zzaudVarZzb.zzb;
        }
        return new zzaud(this, i10, i11);
    }

    public final void zzc(View view) {
        try {
            zzatu zzatuVar = new zzatu(this.zzf, this.zzg, this.zzh, this.zzi, this.zzj, this.zzk, this.zzl, this.zzo);
            Context contextZzb = q.B.f17162f.zzb();
            if (contextZzb != null && !TextUtils.isEmpty(this.zzm)) {
                String str = (String) view.getTag(contextZzb.getResources().getIdentifier((String) u.d.f17802c.zzb(zzbar.zzT), FacebookMediationAdapter.KEY_ID, contextZzb.getPackageName()));
                if (str != null && str.equals(this.zzm)) {
                    return;
                }
            }
            zzaud zzaudVarZzb = zzb(view, zzatuVar);
            zzatuVar.zzm();
            if (zzaudVarZzb.zza == 0 && zzaudVarZzb.zzb == 0) {
                return;
            }
            int i10 = zzaudVarZzb.zzb;
            if (i10 != 0) {
                if (i10 == 0) {
                }
                this.zzd.zzb(zzatuVar);
            } else if (zzatuVar.zzc() == 0) {
                return;
            }
            if (this.zzd.zzd(zzatuVar)) {
                return;
            }
            this.zzd.zzb(zzatuVar);
        } catch (Exception e4) {
            zzbza.zzh("Exception in fetchContentOnUIThread", e4);
            q.B.f17163g.zzu(e4, "ContentFetchTask.fetchContent");
        }
    }

    public final void zzd(zzatu zzatuVar, WebView webView, String str, boolean z10) {
        zzatuVar.zzg();
        try {
            if (!TextUtils.isEmpty(str)) {
                String strOptString = new JSONObject(str).optString("text");
                if (this.zzn || TextUtils.isEmpty(webView.getTitle())) {
                    zzatuVar.zzl(strOptString, z10, webView.getX(), webView.getY(), webView.getWidth(), webView.getHeight());
                } else {
                    zzatuVar.zzl(webView.getTitle() + "\n" + strOptString, z10, webView.getX(), webView.getY(), webView.getWidth(), webView.getHeight());
                }
            }
            if (zzatuVar.zzo()) {
                this.zzd.zzc(zzatuVar);
            }
        } catch (JSONException unused) {
            zzbza.zze("Json string may be malformed.");
        } catch (Throwable th2) {
            zzbza.zzf("Failed to get webview content.", th2);
            q.B.f17163g.zzu(th2, "ContentFetchTask.processWebViewContent");
        }
    }

    public final void zze() {
        synchronized (this.zzc) {
            if (this.zza) {
                zzbza.zze("Content hash thread already started, quitting...");
            } else {
                this.zza = true;
                start();
            }
        }
    }

    public final void zzf() {
        synchronized (this.zzc) {
            this.zzb = true;
            zzbza.zze("ContentFetchThread: paused, pause = true");
        }
    }

    public final void zzg() {
        synchronized (this.zzc) {
            this.zzb = false;
            this.zzc.notifyAll();
            zzbza.zze("ContentFetchThread: wakeup");
        }
    }

    public final boolean zzh() {
        return this.zzb;
    }
}
