package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.Base64;
import java.io.ByteArrayOutputStream;
import org.json.JSONException;
import org.json.JSONObject;
import va.q;
import wa.u;
import ya.h1;

/* JADX INFO: loaded from: classes2.dex */
public final class zzdrp {
    private final Context zza;
    private final ApplicationInfo zzb;
    private final int zzc;
    private final int zzd;
    private String zze = "";

    public zzdrp(Context context) {
        this.zza = context;
        this.zzb = context.getApplicationInfo();
        zzbaj zzbajVar = zzbar.zzis;
        u uVar = u.d;
        this.zzc = ((Integer) uVar.f17802c.zzb(zzbajVar)).intValue();
        this.zzd = ((Integer) uVar.f17802c.zzb(zzbar.zzit)).intValue();
    }

    public final JSONObject zza() throws JSONException {
        Drawable applicationIcon;
        String strEncodeToString;
        JSONObject jSONObject = new JSONObject();
        try {
            rb.b bVarA = rb.c.a(this.zza);
            String str = this.zzb.packageName;
            Context context = bVarA.f15850a;
            jSONObject.put("name", context.getPackageManager().getApplicationLabel(context.getPackageManager().getApplicationInfo(str, 0)));
        } catch (PackageManager.NameNotFoundException unused) {
        }
        jSONObject.put("packageName", this.zzb.packageName);
        h1 h1Var = q.B.f17160c;
        jSONObject.put("adMobAppId", h1.A(this.zza));
        if (this.zze.isEmpty()) {
            try {
                rb.b bVarA2 = rb.c.a(this.zza);
                String str2 = this.zzb.packageName;
                Context context2 = bVarA2.f15850a;
                ApplicationInfo applicationInfo = context2.getPackageManager().getApplicationInfo(str2, 0);
                context2.getPackageManager().getApplicationLabel(applicationInfo);
                applicationIcon = context2.getPackageManager().getApplicationIcon(applicationInfo);
            } catch (PackageManager.NameNotFoundException unused2) {
                applicationIcon = null;
            }
            if (applicationIcon == null) {
                strEncodeToString = "";
            } else {
                applicationIcon.setBounds(0, 0, this.zzc, this.zzd);
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(this.zzc, this.zzd, Bitmap.Config.ARGB_8888);
                applicationIcon.draw(new Canvas(bitmapCreateBitmap));
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                bitmapCreateBitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
                strEncodeToString = Base64.encodeToString(byteArrayOutputStream.toByteArray(), 2);
            }
            this.zze = strEncodeToString;
        }
        if (!this.zze.isEmpty()) {
            jSONObject.put("icon", this.zze);
            jSONObject.put("iconWidthPx", this.zzc);
            jSONObject.put("iconHeightPx", this.zzd);
        }
        return jSONObject;
    }
}
