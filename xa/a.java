package xa;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import androidx.appcompat.widget.wps.fc.openxml4j.opc.PackagingURIHelper;
import com.google.android.gms.internal.ads.zzbaj;
import com.google.android.gms.internal.ads.zzbar;
import com.google.android.gms.internal.ads.zzbza;
import wa.u;
import ya.h1;
import ya.x0;

/* JADX INFO: loaded from: classes.dex */
public final class a {
    public static final boolean a(Context context, Intent intent, r rVar, p pVar, boolean z10) {
        int iX;
        if (z10) {
            Uri data = intent.getData();
            try {
                va.q.B.f17160c.getClass();
                iX = h1.x(context, data);
                if (rVar != null) {
                    rVar.zzg();
                }
            } catch (ActivityNotFoundException e4) {
                zzbza.zzj(e4.getMessage());
                iX = 6;
            }
            if (pVar != null) {
                pVar.zzb(iX);
            }
            return iX == 5;
        }
        try {
            x0.a("Launching an intent: " + intent.toURI());
            h1 h1Var = va.q.B.f17160c;
            h1.n(context, intent);
            if (rVar != null) {
                rVar.zzg();
            }
            if (pVar != null) {
                pVar.zza(true);
            }
            return true;
        } catch (ActivityNotFoundException e10) {
            zzbza.zzj(e10.getMessage());
            if (pVar != null) {
                pVar.zza(false);
            }
            return false;
        }
    }

    public static final boolean b(Context context, g gVar, r rVar, p pVar) {
        String strConcat;
        int i10 = 0;
        if (gVar == null) {
            strConcat = "No intent data for launcher overlay.";
        } else {
            zzbar.zzc(context);
            boolean z10 = gVar.f18754j;
            Intent intent = gVar.f18752h;
            if (intent != null) {
                return a(context, intent, rVar, pVar, z10);
            }
            Intent intent2 = new Intent();
            String str = gVar.f18747b;
            if (!TextUtils.isEmpty(str)) {
                String str2 = gVar.f18748c;
                boolean zIsEmpty = TextUtils.isEmpty(str2);
                Uri uri = Uri.parse(str);
                if (zIsEmpty) {
                    intent2.setData(uri);
                } else {
                    intent2.setDataAndType(uri, str2);
                }
                intent2.setAction("android.intent.action.VIEW");
                String str3 = gVar.d;
                if (!TextUtils.isEmpty(str3)) {
                    intent2.setPackage(str3);
                }
                String str4 = gVar.f18749e;
                if (!TextUtils.isEmpty(str4)) {
                    String[] strArrSplit = str4.split(PackagingURIHelper.FORWARD_SLASH_STRING, 2);
                    if (strArrSplit.length < 2) {
                        strConcat = "Could not parse component name from open GMSG: ".concat(String.valueOf(str4));
                    } else {
                        intent2.setClassName(strArrSplit[0], strArrSplit[1]);
                    }
                }
                String str5 = gVar.f18750f;
                if (!TextUtils.isEmpty(str5)) {
                    try {
                        i10 = Integer.parseInt(str5);
                    } catch (NumberFormatException unused) {
                        zzbza.zzj("Could not parse intent flags.");
                    }
                    intent2.addFlags(i10);
                }
                zzbaj zzbajVar = zzbar.zzec;
                u uVar = u.d;
                if (((Boolean) uVar.f17802c.zzb(zzbajVar)).booleanValue()) {
                    intent2.addFlags(268435456);
                    intent2.putExtra("android.support.customtabs.extra.user_opt_out", true);
                } else {
                    if (((Boolean) uVar.f17802c.zzb(zzbar.zzeb)).booleanValue()) {
                        h1 h1Var = va.q.B.f17160c;
                        h1.z(context, intent2);
                    }
                }
                return a(context, intent2, rVar, pVar, z10);
            }
            strConcat = "Open GMSG did not contain a URL.";
        }
        zzbza.zzj(strConcat);
        return false;
    }
}
