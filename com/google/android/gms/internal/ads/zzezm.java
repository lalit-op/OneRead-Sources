package com.google.android.gms.internal.ads;

import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;
import wa.u;

/* JADX INFO: loaded from: classes2.dex */
public final class zzezm {
    private final Pattern zza;

    public zzezm() {
        Pattern patternCompile;
        try {
            patternCompile = Pattern.compile((String) u.d.f17802c.zzb(zzbar.zzgv));
        } catch (PatternSyntaxException unused) {
            patternCompile = null;
        }
        this.zza = patternCompile;
    }

    public final String zza(String str) {
        Pattern pattern = this.zza;
        if (pattern != null && str != null) {
            Matcher matcher = pattern.matcher(str);
            if (matcher.find()) {
                return matcher.group();
            }
        }
        return null;
    }
}
