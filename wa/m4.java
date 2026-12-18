package wa;

/* JADX INFO: loaded from: classes.dex */
public final class m4 {
    public static oa.f[] a(String str) {
        String[] strArrSplit = str.split("\\s*,\\s*");
        int length = strArrSplit.length;
        oa.f[] fVarArr = new oa.f[length];
        for (int i10 = 0; i10 < strArrSplit.length; i10++) {
            String strTrim = strArrSplit[i10].trim();
            if (strTrim.matches("^(\\d+|FULL_WIDTH)\\s*[xX]\\s*(\\d+|AUTO_HEIGHT)$")) {
                String[] strArrSplit2 = strTrim.split("[xX]");
                strArrSplit2[0] = strArrSplit2[0].trim();
                strArrSplit2[1] = strArrSplit2[1].trim();
                try {
                    fVarArr[i10] = new oa.f("FULL_WIDTH".equals(strArrSplit2[0]) ? -1 : Integer.parseInt(strArrSplit2[0]), "AUTO_HEIGHT".equals(strArrSplit2[1]) ? -2 : Integer.parseInt(strArrSplit2[1]));
                } catch (NumberFormatException unused) {
                    throw new IllegalArgumentException("Could not parse XML attribute \"adSize\": ".concat(strTrim));
                }
            } else if ("BANNER".equals(strTrim)) {
                fVarArr[i10] = oa.f.f15036h;
            } else if ("LARGE_BANNER".equals(strTrim)) {
                fVarArr[i10] = oa.f.f15038j;
            } else if ("FULL_BANNER".equals(strTrim)) {
                fVarArr[i10] = oa.f.f15037i;
            } else if ("LEADERBOARD".equals(strTrim)) {
                fVarArr[i10] = oa.f.f15039k;
            } else if ("MEDIUM_RECTANGLE".equals(strTrim)) {
                fVarArr[i10] = oa.f.f15040l;
            } else if ("SMART_BANNER".equals(strTrim)) {
                fVarArr[i10] = oa.f.f15042n;
            } else if ("WIDE_SKYSCRAPER".equals(strTrim)) {
                fVarArr[i10] = oa.f.f15041m;
            } else if ("FLUID".equals(strTrim)) {
                fVarArr[i10] = oa.f.f15043o;
            } else {
                if (!"ICON".equals(strTrim)) {
                    throw new IllegalArgumentException("Could not parse XML attribute \"adSize\": ".concat(strTrim));
                }
                fVarArr[i10] = oa.f.f15045q;
            }
        }
        if (length != 0) {
            return fVarArr;
        }
        throw new IllegalArgumentException("Could not parse XML attribute \"adSize\": ".concat(str));
    }
}
