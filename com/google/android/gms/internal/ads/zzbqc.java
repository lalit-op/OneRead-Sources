package com.google.android.gms.internal.ads;

import alldocumentreader.office.viewer.filereader.R;
import android.app.AlertDialog;
import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import android.text.TextUtils;
import android.webkit.URLUtil;
import java.util.Map;
import va.q;
import ya.h1;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbqc extends zzbqf {
    private final Map zza;
    private final Context zzb;

    public zzbqc(zzcei zzceiVar, Map map) {
        super(zzceiVar, "storePicture");
        this.zza = map;
        this.zzb = zzceiVar.zzi();
    }

    public final void zzb() {
        Context context = this.zzb;
        if (context == null) {
            zzg("Activity context is not available");
            return;
        }
        q qVar = q.B;
        h1 h1Var = qVar.f17160c;
        if (!new zzbab(context).zzc()) {
            zzg("Feature is not supported by the device.");
            return;
        }
        String str = (String) this.zza.get("iurl");
        if (TextUtils.isEmpty(str)) {
            zzg("Image url cannot be empty.");
            return;
        }
        if (!URLUtil.isValidUrl(str)) {
            zzg("Invalid image url: ".concat(String.valueOf(str)));
            return;
        }
        String lastPathSegment = Uri.parse(str).getLastPathSegment();
        h1 h1Var2 = qVar.f17160c;
        if (TextUtils.isEmpty(lastPathSegment) || !lastPathSegment.matches("([^\\s]+(\\.(?i)(jpg|png|gif|bmp|webp))$)")) {
            zzg("Image type not recognized: ".concat(String.valueOf(lastPathSegment)));
            return;
        }
        Resources resourcesZzd = qVar.f17163g.zzd();
        h1 h1Var3 = qVar.f17160c;
        AlertDialog.Builder builderF = h1.f(this.zzb);
        builderF.setTitle(resourcesZzd != null ? resourcesZzd.getString(R.string.f330s1) : "Save image");
        builderF.setMessage(resourcesZzd != null ? resourcesZzd.getString(R.string.f331s2) : "Allow Ad to store image in Picture gallery?");
        builderF.setPositiveButton(resourcesZzd != null ? resourcesZzd.getString(R.string.f332s3) : "Accept", new zzbqa(this, str, lastPathSegment));
        builderF.setNegativeButton(resourcesZzd != null ? resourcesZzd.getString(R.string.f333s4) : "Decline", new zzbqb(this));
        builderF.create().show();
    }
}
