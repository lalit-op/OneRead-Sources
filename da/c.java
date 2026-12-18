package da;

import a.i;
import a.j;
import android.graphics.Color;
import android.graphics.PointF;
import android.util.Log;
import com.google.common.primitives.Ints;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import ka.z;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f10333a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f10334b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Integer f10335c;
    public final float d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f10336e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f10337f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f10338g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f10339h;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f10340a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f10341b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f10342c;
        public final int d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f10343e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f10344f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final int f10345g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final int f10346h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final int f10347i;

        public a(int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
            this.f10340a = i10;
            this.f10341b = i11;
            this.f10342c = i12;
            this.d = i13;
            this.f10343e = i14;
            this.f10344f = i15;
            this.f10345g = i16;
            this.f10346h = i17;
            this.f10347i = i18;
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final Pattern f10348a = Pattern.compile("\\{([^}]*)\\}");

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final Pattern f10349b = Pattern.compile(z.l("\\\\pos\\((%1$s),(%1$s)\\)", "\\s*\\d+(?:\\.\\d+)?\\s*"));

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final Pattern f10350c = Pattern.compile(z.l("\\\\move\\(%1$s,%1$s,(%1$s),(%1$s)(?:,%1$s,%1$s)?\\)", "\\s*\\d+(?:\\.\\d+)?\\s*"));
        public static final Pattern d = Pattern.compile("\\\\an(\\d+)");

        public static PointF a(String str) {
            String strGroup;
            String strGroup2;
            Matcher matcher = f10349b.matcher(str);
            Matcher matcher2 = f10350c.matcher(str);
            boolean zFind = matcher.find();
            boolean zFind2 = matcher2.find();
            if (zFind) {
                if (zFind2) {
                    StringBuilder sb2 = new StringBuilder(str.length() + 82);
                    sb2.append("Override has both \\pos(x,y) and \\move(x1,y1,x2,y2); using \\pos values. override='");
                    sb2.append(str);
                    sb2.append("'");
                    Log.i("SsaStyle.Overrides", sb2.toString());
                }
                strGroup = matcher.group(1);
                strGroup2 = matcher.group(2);
            } else {
                if (!zFind2) {
                    return null;
                }
                strGroup = matcher2.group(1);
                strGroup2 = matcher2.group(2);
            }
            strGroup.getClass();
            float f10 = Float.parseFloat(strGroup.trim());
            strGroup2.getClass();
            return new PointF(f10, Float.parseFloat(strGroup2.trim()));
        }
    }

    public c(String str, int i10, Integer num, float f10, boolean z10, boolean z11, boolean z12, boolean z13) {
        this.f10333a = str;
        this.f10334b = i10;
        this.f10335c = num;
        this.d = f10;
        this.f10336e = z10;
        this.f10337f = z11;
        this.f10338g = z12;
        this.f10339h = z13;
    }

    public static int a(String str) {
        boolean z10;
        try {
            int i10 = Integer.parseInt(str.trim());
            switch (i10) {
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                case 9:
                    z10 = true;
                    break;
                default:
                    z10 = false;
                    break;
            }
            if (z10) {
                return i10;
            }
        } catch (NumberFormatException unused) {
        }
        String strValueOf = String.valueOf(str);
        Log.w("SsaStyle", strValueOf.length() != 0 ? "Ignoring unknown alignment: ".concat(strValueOf) : new String("Ignoring unknown alignment: "));
        return -1;
    }

    public static boolean b(String str) {
        try {
            int i10 = Integer.parseInt(str);
            return i10 == 1 || i10 == -1;
        } catch (NumberFormatException e4) {
            ka.a.i("SsaStyle", i.f(j.f(str, 33), "Failed to parse boolean value: '", str, "'"), e4);
            return false;
        }
    }

    public static Integer c(String str) {
        try {
            long j10 = str.startsWith("&H") ? Long.parseLong(str.substring(2), 16) : Long.parseLong(str);
            ka.a.c(j10 <= 4294967295L);
            return Integer.valueOf(Color.argb(Ints.H(((j10 >> 24) & 255) ^ 255), Ints.H(j10 & 255), Ints.H((j10 >> 8) & 255), Ints.H((j10 >> 16) & 255)));
        } catch (IllegalArgumentException e4) {
            ka.a.i("SsaStyle", i.f(j.f(str, 36), "Failed to parse color expression: '", str, "'"), e4);
            return null;
        }
    }
}
