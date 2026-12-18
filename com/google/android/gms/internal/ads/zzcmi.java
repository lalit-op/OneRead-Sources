package com.google.android.gms.internal.ads;

import a.j;
import android.content.Context;
import android.text.TextUtils;
import android.webkit.CookieManager;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import va.q;
import wa.u;

/* JADX INFO: loaded from: classes2.dex */
public final class zzcmi implements zzcls {
    private final CookieManager zza = q.B.f17161e.h();

    public zzcmi(Context context) {
    }

    @Override // com.google.android.gms.internal.ads.zzcls
    public final void zza(Map map) {
        if (this.zza == null) {
            return;
        }
        if (((String) map.get("clear")) == null) {
            String str = (String) map.get("cookie");
            if (TextUtils.isEmpty(str)) {
                return;
            }
            this.zza.setCookie((String) u.d.f17802c.zzb(zzbar.zzaH), str);
            return;
        }
        String str2 = (String) u.d.f17802c.zzb(zzbar.zzaH);
        String cookie = this.zza.getCookie(str2);
        if (cookie == null) {
            return;
        }
        List listZzf = zzfoh.zzc(zzfng.zzc(';')).zzf(cookie);
        for (int i10 = 0; i10 < listZzf.size(); i10++) {
            CookieManager cookieManager = this.zza;
            Iterator it = zzfoh.zzc(zzfng.zzc('=')).zzd((String) listZzf.get(i10)).iterator();
            it.getClass();
            if (!it.hasNext()) {
                throw new IndexOutOfBoundsException(j.h("position (0) must be less than the number of elements that remained (", 0, ")"));
            }
            cookieManager.setCookie(str2, String.valueOf((String) it.next()).concat(String.valueOf((String) u.d.f17802c.zzb(zzbar.zzau))));
        }
    }
}
