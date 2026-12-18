package y8;

import java.util.regex.Matcher;
import java.util.regex.Pattern;
import ka.z;

/* JADX INFO: loaded from: classes.dex */
public final class q {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Pattern f19015c = Pattern.compile("^ [0-9a-fA-F]{8} ([0-9a-fA-F]{8}) ([0-9a-fA-F]{8})");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f19016a = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f19017b = -1;

    public final boolean a(String str) {
        Matcher matcher = f19015c.matcher(str);
        if (!matcher.find()) {
            return false;
        }
        try {
            String strGroup = matcher.group(1);
            int i10 = z.f13456a;
            int i11 = Integer.parseInt(strGroup, 16);
            int i12 = Integer.parseInt(matcher.group(2), 16);
            if (i11 <= 0 && i12 <= 0) {
                return false;
            }
            this.f19016a = i11;
            this.f19017b = i12;
            return true;
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    public final void b(k9.a aVar) {
        int i10 = 0;
        while (true) {
            k9.a.b[] bVarArr = aVar.f13366a;
            if (i10 >= bVarArr.length) {
                return;
            }
            k9.a.b bVar = bVarArr[i10];
            if (bVar instanceof p9.e) {
                p9.e eVar = (p9.e) bVar;
                if ("iTunSMPB".equals(eVar.f15307c) && a(eVar.d)) {
                    return;
                }
            } else if (bVar instanceof p9.i) {
                p9.i iVar = (p9.i) bVar;
                if ("com.apple.iTunes".equals(iVar.f15317b) && "iTunSMPB".equals(iVar.f15318c) && a(iVar.d)) {
                    return;
                }
            } else {
                continue;
            }
            i10++;
        }
    }
}
