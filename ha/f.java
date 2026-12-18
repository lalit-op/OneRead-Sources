package ha;

import a.m;
import alldocumentreader.office.viewer.filereader.utils.o;
import android.graphics.Color;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.SpannedString;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import android.util.Log;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.FunctionEval;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import ka.q;
import ka.z;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Pattern f12201a = Pattern.compile("^(\\S+)\\s+-->\\s+(\\S+)(.*)?$");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Pattern f12202b = Pattern.compile("(\\S+?):(\\S+)");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Map<String, Integer> f12203c;
    public static final Map<String, Integer> d;

    public static class a {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final e f12204c = new e(0);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final b f12205a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f12206b;

        public a(b bVar, int i10) {
            this.f12205a = bVar;
            this.f12206b = i10;
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f12207a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f12208b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f12209c;
        public final Set<String> d;

        public b(String str, int i10, String str2, Set<String> set) {
            this.f12208b = i10;
            this.f12207a = str;
            this.f12209c = str2;
            this.d = set;
        }
    }

    public static final class c implements Comparable<c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f12210a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final ha.c f12211b;

        public c(int i10, ha.c cVar) {
            this.f12210a = i10;
            this.f12211b = cVar;
        }

        @Override // java.lang.Comparable
        public final int compareTo(c cVar) {
            return Integer.compare(this.f12210a, cVar.f12210a);
        }
    }

    public static final class d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public CharSequence f12214c;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public long f12212a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long f12213b = 0;
        public int d = 2;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public float f12215e = -3.4028235E38f;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f12216f = 1;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f12217g = 0;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public float f12218h = -3.4028235E38f;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f12219i = Integer.MIN_VALUE;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public float f12220j = 1.0f;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public int f12221k = Integer.MIN_VALUE;

        /* JADX WARN: Code duplicated, block: B:20:0x0034  */
        /* JADX WARN: Code duplicated, block: B:21:0x0036  */
        /* JADX WARN: Code duplicated, block: B:29:0x0053  */
        /* JADX WARN: Code duplicated, block: B:31:0x0059  */
        /* JADX WARN: Code duplicated, block: B:43:0x0076  */
        public final y9.a.C0223a a() {
            Layout.Alignment alignment;
            float f10 = this.f12218h;
            float f11 = -3.4028235E38f;
            if (f10 == -3.4028235E38f) {
                int i10 = this.d;
                if (i10 != 4) {
                    f10 = i10 != 5 ? 0.5f : 1.0f;
                } else {
                    f10 = 0.0f;
                }
            }
            int i11 = this.f12219i;
            if (i11 == Integer.MIN_VALUE) {
                int i12 = this.d;
                if (i12 == 1) {
                    i11 = 0;
                } else if (i12 == 3) {
                    i11 = 2;
                } else if (i12 == 4) {
                    i11 = 0;
                } else if (i12 != 5) {
                    i11 = 1;
                } else {
                    i11 = 2;
                }
            }
            y9.a.C0223a c0223a = new y9.a.C0223a();
            int i13 = this.d;
            if (i13 == 1) {
                alignment = Layout.Alignment.ALIGN_NORMAL;
            } else if (i13 == 2) {
                alignment = Layout.Alignment.ALIGN_CENTER;
            } else if (i13 == 3) {
                alignment = Layout.Alignment.ALIGN_OPPOSITE;
            } else if (i13 == 4) {
                alignment = Layout.Alignment.ALIGN_NORMAL;
            } else if (i13 != 5) {
                a.a.m(34, "Unknown textAlignment: ", i13, "WebvttCueParser");
                alignment = null;
            } else {
                alignment = Layout.Alignment.ALIGN_OPPOSITE;
            }
            c0223a.f19067c = alignment;
            float f12 = this.f12215e;
            int i14 = this.f12216f;
            if (f12 != -3.4028235E38f && i14 == 0 && (f12 < 0.0f || f12 > 1.0f)) {
                f11 = 1.0f;
            } else if (f12 != -3.4028235E38f) {
                f11 = f12;
            } else if (i14 == 0) {
                f11 = 1.0f;
            }
            c0223a.f19068e = f11;
            c0223a.f19069f = i14;
            c0223a.f19070g = this.f12217g;
            c0223a.f19071h = f10;
            c0223a.f19072i = i11;
            float f13 = this.f12220j;
            if (i11 == 0) {
                f10 = 1.0f - f10;
            } else if (i11 == 1) {
                f10 = f10 <= 0.5f ? f10 * 2.0f : (1.0f - f10) * 2.0f;
            } else if (i11 != 2) {
                throw new IllegalStateException(String.valueOf(i11));
            }
            c0223a.f19075l = Math.min(f13, f10);
            c0223a.f19079p = this.f12221k;
            CharSequence charSequence = this.f12214c;
            if (charSequence != null) {
                c0223a.f19065a = charSequence;
            }
            return c0223a;
        }
    }

    static {
        HashMap map = new HashMap();
        map.put("white", Integer.valueOf(Color.rgb(FunctionEval.FunctionID.EXTERNAL_FUNC, FunctionEval.FunctionID.EXTERNAL_FUNC, FunctionEval.FunctionID.EXTERNAL_FUNC)));
        map.put("lime", Integer.valueOf(Color.rgb(0, FunctionEval.FunctionID.EXTERNAL_FUNC, 0)));
        map.put("cyan", Integer.valueOf(Color.rgb(0, FunctionEval.FunctionID.EXTERNAL_FUNC, FunctionEval.FunctionID.EXTERNAL_FUNC)));
        map.put("red", Integer.valueOf(Color.rgb(FunctionEval.FunctionID.EXTERNAL_FUNC, 0, 0)));
        map.put("yellow", Integer.valueOf(Color.rgb(FunctionEval.FunctionID.EXTERNAL_FUNC, FunctionEval.FunctionID.EXTERNAL_FUNC, 0)));
        map.put("magenta", Integer.valueOf(Color.rgb(FunctionEval.FunctionID.EXTERNAL_FUNC, 0, FunctionEval.FunctionID.EXTERNAL_FUNC)));
        map.put("blue", Integer.valueOf(Color.rgb(0, 0, FunctionEval.FunctionID.EXTERNAL_FUNC)));
        map.put("black", Integer.valueOf(Color.rgb(0, 0, 0)));
        f12203c = Collections.unmodifiableMap(map);
        HashMap map2 = new HashMap();
        map2.put("bg_white", Integer.valueOf(Color.rgb(FunctionEval.FunctionID.EXTERNAL_FUNC, FunctionEval.FunctionID.EXTERNAL_FUNC, FunctionEval.FunctionID.EXTERNAL_FUNC)));
        map2.put("bg_lime", Integer.valueOf(Color.rgb(0, FunctionEval.FunctionID.EXTERNAL_FUNC, 0)));
        map2.put("bg_cyan", Integer.valueOf(Color.rgb(0, FunctionEval.FunctionID.EXTERNAL_FUNC, FunctionEval.FunctionID.EXTERNAL_FUNC)));
        map2.put("bg_red", Integer.valueOf(Color.rgb(FunctionEval.FunctionID.EXTERNAL_FUNC, 0, 0)));
        map2.put("bg_yellow", Integer.valueOf(Color.rgb(FunctionEval.FunctionID.EXTERNAL_FUNC, FunctionEval.FunctionID.EXTERNAL_FUNC, 0)));
        map2.put("bg_magenta", Integer.valueOf(Color.rgb(FunctionEval.FunctionID.EXTERNAL_FUNC, 0, FunctionEval.FunctionID.EXTERNAL_FUNC)));
        map2.put("bg_blue", Integer.valueOf(Color.rgb(0, 0, FunctionEval.FunctionID.EXTERNAL_FUNC)));
        map2.put("bg_black", Integer.valueOf(Color.rgb(0, 0, 0)));
        d = Collections.unmodifiableMap(map2);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:100:0x0194  */
    /* JADX WARN: Code duplicated, block: B:104:0x0199  */
    /* JADX WARN: Code duplicated, block: B:106:0x019f  */
    /* JADX WARN: Code duplicated, block: B:109:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:111:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:112:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:115:0x01af  */
    /* JADX WARN: Code duplicated, block: B:116:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:121:0x01be  */
    /* JADX WARN: Code duplicated, block: B:122:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:124:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:127:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:128:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:130:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:133:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:135:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:140:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:142:0x0203  */
    /* JADX WARN: Code duplicated, block: B:147:0x0218  */
    /* JADX WARN: Code duplicated, block: B:150:0x0227 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:151:0x0229  */
    /* JADX WARN: Code duplicated, block: B:153:0x022c  */
    /* JADX WARN: Code duplicated, block: B:154:0x022e  */
    /* JADX WARN: Code duplicated, block: B:155:0x0239  */
    /* JADX WARN: Code duplicated, block: B:157:0x0243  */
    /* JADX WARN: Code duplicated, block: B:161:0x0254  */
    /* JADX WARN: Code duplicated, block: B:173:0x01f1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:174:0x020c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:178:0x025c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:49:0x008f  */
    /* JADX WARN: Code duplicated, block: B:85:0x016e  */
    /* JADX WARN: Code duplicated, block: B:87:0x0178  */
    /* JADX WARN: Code duplicated, block: B:88:0x017d  */
    /* JADX WARN: Code duplicated, block: B:90:0x0182  */
    /* JADX WARN: Code duplicated, block: B:93:0x0188  */
    /* JADX WARN: Code duplicated, block: B:95:0x018b  */
    /* JADX WARN: Code duplicated, block: B:96:0x018d  */
    /* JADX WARN: Code duplicated, block: B:99:0x0192  */
    public static void a(SpannableStringBuilder spannableStringBuilder, b bVar, String str, List list, List list2) {
        byte b10;
        ArrayList arrayListB;
        int i10;
        ha.c cVar;
        int i11;
        char c4;
        char c10;
        int i12;
        boolean z10;
        boolean z11;
        int i13;
        Object absoluteSizeSpan;
        int i14;
        int i15;
        int i16;
        int i17;
        Object styleSpan;
        Object foregroundColorSpan;
        int i18 = bVar.f12208b;
        int length = spannableStringBuilder.length();
        String str2 = bVar.f12207a;
        str2.getClass();
        int iHashCode = str2.hashCode();
        int i19 = -1;
        if (iHashCode != 0) {
            if (iHashCode != 105) {
                if (iHashCode != 3314158) {
                    if (iHashCode != 3511770) {
                        if (iHashCode != 98) {
                            if (iHashCode != 99) {
                                if (iHashCode != 117) {
                                    if (iHashCode == 118 && str2.equals("v")) {
                                        b10 = 5;
                                    } else {
                                        b10 = -1;
                                    }
                                } else if (str2.equals("u")) {
                                    b10 = 4;
                                } else {
                                    b10 = -1;
                                }
                            } else if (str2.equals("c")) {
                                b10 = 2;
                            } else {
                                b10 = -1;
                            }
                        } else if (str2.equals("b")) {
                            b10 = 1;
                        } else {
                            b10 = -1;
                        }
                    } else if (str2.equals("ruby")) {
                        b10 = 7;
                    } else {
                        b10 = -1;
                    }
                } else if (str2.equals("lang")) {
                    b10 = 6;
                } else {
                    b10 = -1;
                }
            } else if (str2.equals("i")) {
                b10 = 3;
            } else {
                b10 = -1;
            }
        } else if (str2.equals("")) {
            b10 = 0;
        } else {
            b10 = -1;
        }
        switch (b10) {
            case 0:
            case 5:
            case 6:
                arrayListB = b(list2, str, bVar);
                for (i10 = 0; i10 < arrayListB.size(); i10++) {
                    cVar = ((c) arrayListB.get(i10)).f12211b;
                    if (cVar != null) {
                        i11 = cVar.f12191l;
                        if (i11 == -1 || cVar.f12192m != -1) {
                            if (i11 == 1) {
                                c4 = 1;
                            } else {
                                c4 = 0;
                            }
                            if (cVar.f12192m == 1) {
                                c10 = 2;
                            } else {
                                c10 = 0;
                            }
                            i12 = c10 | c4;
                        } else {
                            i12 = -1;
                        }
                        if (i12 != -1) {
                            i14 = cVar.f12191l;
                            if (i14 == -1 || cVar.f12192m != -1) {
                                if (i14 == 1) {
                                    i15 = 1;
                                } else {
                                    i15 = 0;
                                }
                                if (cVar.f12192m == 1) {
                                    i16 = 2;
                                } else {
                                    i16 = 0;
                                }
                                i17 = i15 | i16;
                            } else {
                                i17 = -1;
                            }
                            o.b(spannableStringBuilder, new StyleSpan(i17), i18, length);
                        }
                        if (cVar.f12189j == 1) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        if (z10) {
                            spannableStringBuilder.setSpan(new StrikethroughSpan(), i18, length, 33);
                        }
                        if (cVar.f12190k == 1) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        if (z11) {
                            spannableStringBuilder.setSpan(new UnderlineSpan(), i18, length, 33);
                        }
                        if (cVar.f12186g) {
                            if (cVar.f12186g) {
                                throw new IllegalStateException("Font color not defined");
                            }
                            o.b(spannableStringBuilder, new ForegroundColorSpan(cVar.f12185f), i18, length);
                        }
                        if (cVar.f12188i) {
                            if (cVar.f12188i) {
                                throw new IllegalStateException("Background color not defined.");
                            }
                            o.b(spannableStringBuilder, new BackgroundColorSpan(cVar.f12187h), i18, length);
                        }
                        if (cVar.f12184e != null) {
                            o.b(spannableStringBuilder, new TypefaceSpan(cVar.f12184e), i18, length);
                        }
                        i13 = cVar.f12193n;
                        if (i13 != 1) {
                            absoluteSizeSpan = new AbsoluteSizeSpan((int) cVar.f12194o, true);
                        } else if (i13 != 2) {
                            if (i13 != 3) {
                                absoluteSizeSpan = new RelativeSizeSpan(cVar.f12194o / 100.0f);
                            }
                            if (cVar.f12196q) {
                                spannableStringBuilder.setSpan(new m(), i18, length, 33);
                            }
                        } else {
                            absoluteSizeSpan = new RelativeSizeSpan(cVar.f12194o);
                        }
                        o.b(spannableStringBuilder, absoluteSizeSpan, i18, length);
                        if (cVar.f12196q) {
                            spannableStringBuilder.setSpan(new m(), i18, length, 33);
                        }
                    }
                }
                return;
            case 1:
                styleSpan = new StyleSpan(1);
                spannableStringBuilder.setSpan(styleSpan, i18, length, 33);
                arrayListB = b(list2, str, bVar);
                while (i10 < arrayListB.size()) {
                    cVar = ((c) arrayListB.get(i10)).f12211b;
                    if (cVar != null) {
                        i11 = cVar.f12191l;
                        if (i11 == -1) {
                            if (i11 == 1) {
                                c4 = 1;
                            } else {
                                c4 = 0;
                            }
                            if (cVar.f12192m == 1) {
                                c10 = 2;
                            } else {
                                c10 = 0;
                            }
                            i12 = c10 | c4;
                        } else {
                            if (i11 == 1) {
                                c4 = 1;
                            } else {
                                c4 = 0;
                            }
                            if (cVar.f12192m == 1) {
                                c10 = 2;
                            } else {
                                c10 = 0;
                            }
                            i12 = c10 | c4;
                        }
                        if (i12 != -1) {
                            i14 = cVar.f12191l;
                            if (i14 == -1) {
                                if (i14 == 1) {
                                    i15 = 1;
                                } else {
                                    i15 = 0;
                                }
                                if (cVar.f12192m == 1) {
                                    i16 = 2;
                                } else {
                                    i16 = 0;
                                }
                                i17 = i15 | i16;
                            } else {
                                if (i14 == 1) {
                                    i15 = 1;
                                } else {
                                    i15 = 0;
                                }
                                if (cVar.f12192m == 1) {
                                    i16 = 2;
                                } else {
                                    i16 = 0;
                                }
                                i17 = i15 | i16;
                            }
                            o.b(spannableStringBuilder, new StyleSpan(i17), i18, length);
                        }
                        if (cVar.f12189j == 1) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        if (z10) {
                            spannableStringBuilder.setSpan(new StrikethroughSpan(), i18, length, 33);
                        }
                        if (cVar.f12190k == 1) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        if (z11) {
                            spannableStringBuilder.setSpan(new UnderlineSpan(), i18, length, 33);
                        }
                        if (cVar.f12186g) {
                            if (cVar.f12186g) {
                                throw new IllegalStateException("Font color not defined");
                            }
                            o.b(spannableStringBuilder, new ForegroundColorSpan(cVar.f12185f), i18, length);
                        }
                        if (cVar.f12188i) {
                            if (cVar.f12188i) {
                                throw new IllegalStateException("Background color not defined.");
                            }
                            o.b(spannableStringBuilder, new BackgroundColorSpan(cVar.f12187h), i18, length);
                        }
                        if (cVar.f12184e != null) {
                            o.b(spannableStringBuilder, new TypefaceSpan(cVar.f12184e), i18, length);
                        }
                        i13 = cVar.f12193n;
                        if (i13 != 1) {
                            absoluteSizeSpan = new AbsoluteSizeSpan((int) cVar.f12194o, true);
                        } else if (i13 != 2) {
                            if (i13 != 3) {
                                absoluteSizeSpan = new RelativeSizeSpan(cVar.f12194o / 100.0f);
                            }
                            if (cVar.f12196q) {
                                spannableStringBuilder.setSpan(new m(), i18, length, 33);
                            }
                        } else {
                            absoluteSizeSpan = new RelativeSizeSpan(cVar.f12194o);
                        }
                        o.b(spannableStringBuilder, absoluteSizeSpan, i18, length);
                        if (cVar.f12196q) {
                            spannableStringBuilder.setSpan(new m(), i18, length, 33);
                        }
                    }
                }
                return;
            case 2:
                for (String str3 : bVar.d) {
                    Map<String, Integer> map = f12203c;
                    if (map.containsKey(str3)) {
                        foregroundColorSpan = new ForegroundColorSpan(map.get(str3).intValue());
                    } else {
                        Map<String, Integer> map2 = d;
                        if (map2.containsKey(str3)) {
                            foregroundColorSpan = new BackgroundColorSpan(map2.get(str3).intValue());
                        }
                    }
                    spannableStringBuilder.setSpan(foregroundColorSpan, i18, length, 33);
                }
                arrayListB = b(list2, str, bVar);
                while (i10 < arrayListB.size()) {
                    cVar = ((c) arrayListB.get(i10)).f12211b;
                    if (cVar != null) {
                        i11 = cVar.f12191l;
                        if (i11 == -1) {
                            if (i11 == 1) {
                                c4 = 1;
                            } else {
                                c4 = 0;
                            }
                            if (cVar.f12192m == 1) {
                                c10 = 2;
                            } else {
                                c10 = 0;
                            }
                            i12 = c10 | c4;
                        } else {
                            if (i11 == 1) {
                                c4 = 1;
                            } else {
                                c4 = 0;
                            }
                            if (cVar.f12192m == 1) {
                                c10 = 2;
                            } else {
                                c10 = 0;
                            }
                            i12 = c10 | c4;
                        }
                        if (i12 != -1) {
                            i14 = cVar.f12191l;
                            if (i14 == -1) {
                                if (i14 == 1) {
                                    i15 = 1;
                                } else {
                                    i15 = 0;
                                }
                                if (cVar.f12192m == 1) {
                                    i16 = 2;
                                } else {
                                    i16 = 0;
                                }
                                i17 = i15 | i16;
                            } else {
                                if (i14 == 1) {
                                    i15 = 1;
                                } else {
                                    i15 = 0;
                                }
                                if (cVar.f12192m == 1) {
                                    i16 = 2;
                                } else {
                                    i16 = 0;
                                }
                                i17 = i15 | i16;
                            }
                            o.b(spannableStringBuilder, new StyleSpan(i17), i18, length);
                        }
                        if (cVar.f12189j == 1) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        if (z10) {
                            spannableStringBuilder.setSpan(new StrikethroughSpan(), i18, length, 33);
                        }
                        if (cVar.f12190k == 1) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        if (z11) {
                            spannableStringBuilder.setSpan(new UnderlineSpan(), i18, length, 33);
                        }
                        if (cVar.f12186g) {
                            if (cVar.f12186g) {
                                throw new IllegalStateException("Font color not defined");
                            }
                            o.b(spannableStringBuilder, new ForegroundColorSpan(cVar.f12185f), i18, length);
                        }
                        if (cVar.f12188i) {
                            if (cVar.f12188i) {
                                throw new IllegalStateException("Background color not defined.");
                            }
                            o.b(spannableStringBuilder, new BackgroundColorSpan(cVar.f12187h), i18, length);
                        }
                        if (cVar.f12184e != null) {
                            o.b(spannableStringBuilder, new TypefaceSpan(cVar.f12184e), i18, length);
                        }
                        i13 = cVar.f12193n;
                        if (i13 != 1) {
                            absoluteSizeSpan = new AbsoluteSizeSpan((int) cVar.f12194o, true);
                        } else if (i13 != 2) {
                            if (i13 != 3) {
                                absoluteSizeSpan = new RelativeSizeSpan(cVar.f12194o / 100.0f);
                            }
                            if (cVar.f12196q) {
                                spannableStringBuilder.setSpan(new m(), i18, length, 33);
                            }
                        } else {
                            absoluteSizeSpan = new RelativeSizeSpan(cVar.f12194o);
                        }
                        o.b(spannableStringBuilder, absoluteSizeSpan, i18, length);
                        if (cVar.f12196q) {
                            spannableStringBuilder.setSpan(new m(), i18, length, 33);
                        }
                    }
                }
                return;
            case 3:
                styleSpan = new StyleSpan(2);
                spannableStringBuilder.setSpan(styleSpan, i18, length, 33);
                arrayListB = b(list2, str, bVar);
                while (i10 < arrayListB.size()) {
                    cVar = ((c) arrayListB.get(i10)).f12211b;
                    if (cVar != null) {
                        i11 = cVar.f12191l;
                        if (i11 == -1) {
                            if (i11 == 1) {
                                c4 = 1;
                            } else {
                                c4 = 0;
                            }
                            if (cVar.f12192m == 1) {
                                c10 = 2;
                            } else {
                                c10 = 0;
                            }
                            i12 = c10 | c4;
                        } else {
                            if (i11 == 1) {
                                c4 = 1;
                            } else {
                                c4 = 0;
                            }
                            if (cVar.f12192m == 1) {
                                c10 = 2;
                            } else {
                                c10 = 0;
                            }
                            i12 = c10 | c4;
                        }
                        if (i12 != -1) {
                            i14 = cVar.f12191l;
                            if (i14 == -1) {
                                if (i14 == 1) {
                                    i15 = 1;
                                } else {
                                    i15 = 0;
                                }
                                if (cVar.f12192m == 1) {
                                    i16 = 2;
                                } else {
                                    i16 = 0;
                                }
                                i17 = i15 | i16;
                            } else {
                                if (i14 == 1) {
                                    i15 = 1;
                                } else {
                                    i15 = 0;
                                }
                                if (cVar.f12192m == 1) {
                                    i16 = 2;
                                } else {
                                    i16 = 0;
                                }
                                i17 = i15 | i16;
                            }
                            o.b(spannableStringBuilder, new StyleSpan(i17), i18, length);
                        }
                        if (cVar.f12189j == 1) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        if (z10) {
                            spannableStringBuilder.setSpan(new StrikethroughSpan(), i18, length, 33);
                        }
                        if (cVar.f12190k == 1) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        if (z11) {
                            spannableStringBuilder.setSpan(new UnderlineSpan(), i18, length, 33);
                        }
                        if (cVar.f12186g) {
                            if (cVar.f12186g) {
                                throw new IllegalStateException("Font color not defined");
                            }
                            o.b(spannableStringBuilder, new ForegroundColorSpan(cVar.f12185f), i18, length);
                        }
                        if (cVar.f12188i) {
                            if (cVar.f12188i) {
                                throw new IllegalStateException("Background color not defined.");
                            }
                            o.b(spannableStringBuilder, new BackgroundColorSpan(cVar.f12187h), i18, length);
                        }
                        if (cVar.f12184e != null) {
                            o.b(spannableStringBuilder, new TypefaceSpan(cVar.f12184e), i18, length);
                        }
                        i13 = cVar.f12193n;
                        if (i13 != 1) {
                            absoluteSizeSpan = new AbsoluteSizeSpan((int) cVar.f12194o, true);
                        } else if (i13 != 2) {
                            if (i13 != 3) {
                                absoluteSizeSpan = new RelativeSizeSpan(cVar.f12194o / 100.0f);
                            }
                            if (cVar.f12196q) {
                                spannableStringBuilder.setSpan(new m(), i18, length, 33);
                            }
                        } else {
                            absoluteSizeSpan = new RelativeSizeSpan(cVar.f12194o);
                        }
                        o.b(spannableStringBuilder, absoluteSizeSpan, i18, length);
                        if (cVar.f12196q) {
                            spannableStringBuilder.setSpan(new m(), i18, length, 33);
                        }
                    }
                }
                return;
            case 4:
                styleSpan = new UnderlineSpan();
                spannableStringBuilder.setSpan(styleSpan, i18, length, 33);
                arrayListB = b(list2, str, bVar);
                while (i10 < arrayListB.size()) {
                    cVar = ((c) arrayListB.get(i10)).f12211b;
                    if (cVar != null) {
                        i11 = cVar.f12191l;
                        if (i11 == -1) {
                            if (i11 == 1) {
                                c4 = 1;
                            } else {
                                c4 = 0;
                            }
                            if (cVar.f12192m == 1) {
                                c10 = 2;
                            } else {
                                c10 = 0;
                            }
                            i12 = c10 | c4;
                        } else {
                            if (i11 == 1) {
                                c4 = 1;
                            } else {
                                c4 = 0;
                            }
                            if (cVar.f12192m == 1) {
                                c10 = 2;
                            } else {
                                c10 = 0;
                            }
                            i12 = c10 | c4;
                        }
                        if (i12 != -1) {
                            i14 = cVar.f12191l;
                            if (i14 == -1) {
                                if (i14 == 1) {
                                    i15 = 1;
                                } else {
                                    i15 = 0;
                                }
                                if (cVar.f12192m == 1) {
                                    i16 = 2;
                                } else {
                                    i16 = 0;
                                }
                                i17 = i15 | i16;
                            } else {
                                if (i14 == 1) {
                                    i15 = 1;
                                } else {
                                    i15 = 0;
                                }
                                if (cVar.f12192m == 1) {
                                    i16 = 2;
                                } else {
                                    i16 = 0;
                                }
                                i17 = i15 | i16;
                            }
                            o.b(spannableStringBuilder, new StyleSpan(i17), i18, length);
                        }
                        if (cVar.f12189j == 1) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        if (z10) {
                            spannableStringBuilder.setSpan(new StrikethroughSpan(), i18, length, 33);
                        }
                        if (cVar.f12190k == 1) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        if (z11) {
                            spannableStringBuilder.setSpan(new UnderlineSpan(), i18, length, 33);
                        }
                        if (cVar.f12186g) {
                            if (cVar.f12186g) {
                                throw new IllegalStateException("Font color not defined");
                            }
                            o.b(spannableStringBuilder, new ForegroundColorSpan(cVar.f12185f), i18, length);
                        }
                        if (cVar.f12188i) {
                            if (cVar.f12188i) {
                                throw new IllegalStateException("Background color not defined.");
                            }
                            o.b(spannableStringBuilder, new BackgroundColorSpan(cVar.f12187h), i18, length);
                        }
                        if (cVar.f12184e != null) {
                            o.b(spannableStringBuilder, new TypefaceSpan(cVar.f12184e), i18, length);
                        }
                        i13 = cVar.f12193n;
                        if (i13 != 1) {
                            absoluteSizeSpan = new AbsoluteSizeSpan((int) cVar.f12194o, true);
                        } else if (i13 != 2) {
                            if (i13 != 3) {
                                absoluteSizeSpan = new RelativeSizeSpan(cVar.f12194o / 100.0f);
                            }
                            if (cVar.f12196q) {
                                spannableStringBuilder.setSpan(new m(), i18, length, 33);
                            }
                        } else {
                            absoluteSizeSpan = new RelativeSizeSpan(cVar.f12194o);
                        }
                        o.b(spannableStringBuilder, absoluteSizeSpan, i18, length);
                        if (cVar.f12196q) {
                            spannableStringBuilder.setSpan(new m(), i18, length, 33);
                        }
                    }
                }
                return;
            case 7:
                int iC = c(list2, str, bVar);
                ArrayList arrayList = new ArrayList(list.size());
                arrayList.addAll(list);
                Collections.sort(arrayList, a.f12204c);
                int i20 = bVar.f12208b;
                int i21 = 0;
                int length2 = 0;
                while (i21 < arrayList.size()) {
                    if ("rt".equals(((a) arrayList.get(i21)).f12205a.f12207a)) {
                        a aVar = (a) arrayList.get(i21);
                        int iC2 = c(list2, str, aVar.f12205a);
                        if (iC2 == i19) {
                            iC2 = iC != i19 ? iC : 1;
                        }
                        int i22 = aVar.f12205a.f12208b - length2;
                        int i23 = aVar.f12206b - length2;
                        CharSequence charSequenceSubSequence = spannableStringBuilder.subSequence(i22, i23);
                        spannableStringBuilder.delete(i22, i23);
                        spannableStringBuilder.setSpan(new d9.e(charSequenceSubSequence.toString(), iC2), i20, i22, 33);
                        length2 = charSequenceSubSequence.length() + length2;
                        i20 = i22;
                    }
                    i21++;
                    i19 = -1;
                }
                arrayListB = b(list2, str, bVar);
                while (i10 < arrayListB.size()) {
                    cVar = ((c) arrayListB.get(i10)).f12211b;
                    if (cVar != null) {
                        i11 = cVar.f12191l;
                        if (i11 == -1) {
                            if (i11 == 1) {
                                c4 = 1;
                            } else {
                                c4 = 0;
                            }
                            if (cVar.f12192m == 1) {
                                c10 = 2;
                            } else {
                                c10 = 0;
                            }
                            i12 = c10 | c4;
                        } else {
                            if (i11 == 1) {
                                c4 = 1;
                            } else {
                                c4 = 0;
                            }
                            if (cVar.f12192m == 1) {
                                c10 = 2;
                            } else {
                                c10 = 0;
                            }
                            i12 = c10 | c4;
                        }
                        if (i12 != -1) {
                            i14 = cVar.f12191l;
                            if (i14 == -1) {
                                if (i14 == 1) {
                                    i15 = 1;
                                } else {
                                    i15 = 0;
                                }
                                if (cVar.f12192m == 1) {
                                    i16 = 2;
                                } else {
                                    i16 = 0;
                                }
                                i17 = i15 | i16;
                            } else {
                                if (i14 == 1) {
                                    i15 = 1;
                                } else {
                                    i15 = 0;
                                }
                                if (cVar.f12192m == 1) {
                                    i16 = 2;
                                } else {
                                    i16 = 0;
                                }
                                i17 = i15 | i16;
                            }
                            o.b(spannableStringBuilder, new StyleSpan(i17), i18, length);
                        }
                        if (cVar.f12189j == 1) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        if (z10) {
                            spannableStringBuilder.setSpan(new StrikethroughSpan(), i18, length, 33);
                        }
                        if (cVar.f12190k == 1) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        if (z11) {
                            spannableStringBuilder.setSpan(new UnderlineSpan(), i18, length, 33);
                        }
                        if (cVar.f12186g) {
                            if (cVar.f12186g) {
                                throw new IllegalStateException("Font color not defined");
                            }
                            o.b(spannableStringBuilder, new ForegroundColorSpan(cVar.f12185f), i18, length);
                        }
                        if (cVar.f12188i) {
                            if (cVar.f12188i) {
                                throw new IllegalStateException("Background color not defined.");
                            }
                            o.b(spannableStringBuilder, new BackgroundColorSpan(cVar.f12187h), i18, length);
                        }
                        if (cVar.f12184e != null) {
                            o.b(spannableStringBuilder, new TypefaceSpan(cVar.f12184e), i18, length);
                        }
                        i13 = cVar.f12193n;
                        if (i13 != 1) {
                            absoluteSizeSpan = new AbsoluteSizeSpan((int) cVar.f12194o, true);
                        } else if (i13 != 2) {
                            if (i13 != 3) {
                                absoluteSizeSpan = new RelativeSizeSpan(cVar.f12194o / 100.0f);
                            }
                            if (cVar.f12196q) {
                                spannableStringBuilder.setSpan(new m(), i18, length, 33);
                            }
                        } else {
                            absoluteSizeSpan = new RelativeSizeSpan(cVar.f12194o);
                        }
                        o.b(spannableStringBuilder, absoluteSizeSpan, i18, length);
                        if (cVar.f12196q) {
                            spannableStringBuilder.setSpan(new m(), i18, length, 33);
                        }
                    }
                }
                return;
            default:
                return;
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x006a  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v5, types: [int] */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    public static ArrayList b(List list, String str, b bVar) {
        ?? size;
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < list.size(); i10++) {
            ha.c cVar = (ha.c) list.get(i10);
            String str2 = bVar.f12207a;
            if (cVar.f12181a.isEmpty() && cVar.f12182b.isEmpty() && cVar.f12183c.isEmpty() && cVar.d.isEmpty()) {
                size = TextUtils.isEmpty(str2);
            } else {
                int iA = ha.c.a(ha.c.a(ha.c.a(0, 1073741824, cVar.f12181a, str), 2, cVar.f12182b, str2), 4, cVar.d, bVar.f12209c);
                if (iA != -1) {
                    if (bVar.d.containsAll(cVar.f12183c)) {
                        size = iA + (cVar.f12183c.size() * 4);
                    } else {
                        size = 0;
                    }
                } else {
                    size = 0;
                }
            }
            if (size > 0) {
                arrayList.add(new c(size, cVar));
            }
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    public static int c(List<ha.c> list, String str, b bVar) {
        ArrayList arrayListB = b(list, str, bVar);
        for (int i10 = 0; i10 < arrayListB.size(); i10++) {
            int i11 = ((c) arrayListB.get(i10)).f12211b.f12195p;
            if (i11 != -1) {
                return i11;
            }
        }
        return -1;
    }

    public static ha.d d(String str, Matcher matcher, q qVar, ArrayList arrayList) {
        d dVar = new d();
        try {
            String strGroup = matcher.group(1);
            strGroup.getClass();
            dVar.f12212a = h.c(strGroup);
            String strGroup2 = matcher.group(2);
            strGroup2.getClass();
            dVar.f12213b = h.c(strGroup2);
            String strGroup3 = matcher.group(3);
            strGroup3.getClass();
            e(strGroup3, dVar);
            StringBuilder sb2 = new StringBuilder();
            while (true) {
                String strD = qVar.d();
                if (TextUtils.isEmpty(strD)) {
                    dVar.f12214c = f(str, sb2.toString(), arrayList);
                    return new ha.d(dVar.a().a(), dVar.f12212a, dVar.f12213b);
                }
                if (sb2.length() > 0) {
                    sb2.append("\n");
                }
                sb2.append(strD.trim());
            }
        } catch (NumberFormatException unused) {
            String strValueOf = String.valueOf(matcher.group());
            Log.w("WebvttCueParser", strValueOf.length() != 0 ? "Skipping cue with bad header: ".concat(strValueOf) : new String("Skipping cue with bad header: "));
            return null;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static void e(String str, d dVar) {
        Matcher matcher = f12202b.matcher(str);
        while (matcher.find()) {
            int i10 = 1;
            String strGroup = matcher.group(1);
            strGroup.getClass();
            String strGroup2 = matcher.group(2);
            strGroup2.getClass();
            try {
                if ("line".equals(strGroup)) {
                    g(strGroup2, dVar);
                } else if ("align".equals(strGroup)) {
                    switch (strGroup2) {
                        case "center":
                        case "middle":
                            i10 = 2;
                            break;
                        case "end":
                            i10 = 3;
                            break;
                        case "left":
                            i10 = 4;
                            break;
                        case "right":
                            i10 = 5;
                            break;
                        case "start":
                            break;
                        default:
                            Log.w("WebvttCueParser", strGroup2.length() != 0 ? "Invalid alignment value: ".concat(strGroup2) : new String("Invalid alignment value: "));
                            i10 = 2;
                            break;
                    }
                    dVar.d = i10;
                } else if ("position".equals(strGroup)) {
                    h(strGroup2, dVar);
                } else if ("size".equals(strGroup)) {
                    dVar.f12220j = h.b(strGroup2);
                } else if ("vertical".equals(strGroup)) {
                    if (strGroup2.equals("lr")) {
                        i10 = 2;
                    } else if (!strGroup2.equals("rl")) {
                        Log.w("WebvttCueParser", strGroup2.length() != 0 ? "Invalid 'vertical' value: ".concat(strGroup2) : new String("Invalid 'vertical' value: "));
                        i10 = Integer.MIN_VALUE;
                    }
                    dVar.f12221k = i10;
                } else {
                    StringBuilder sb2 = new StringBuilder(strGroup.length() + 21 + strGroup2.length());
                    sb2.append("Unknown cue setting ");
                    sb2.append(strGroup);
                    sb2.append(":");
                    sb2.append(strGroup2);
                    Log.w("WebvttCueParser", sb2.toString());
                }
            } catch (NumberFormatException unused) {
                String strValueOf = String.valueOf(matcher.group());
                Log.w("WebvttCueParser", strValueOf.length() != 0 ? "Skipping bad cue setting: ".concat(strValueOf) : new String("Skipping bad cue setting: "));
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:81:0x0114  */
    public static SpannedString f(String str, String str2, List<ha.c> list) {
        boolean z10;
        char c4;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        ArrayDeque arrayDeque = new ArrayDeque();
        ArrayList arrayList = new ArrayList();
        int i10 = 0;
        while (true) {
            String strTrim = "";
            if (i10 >= str2.length()) {
                while (!arrayDeque.isEmpty()) {
                    a(spannableStringBuilder, (b) arrayDeque.pop(), str, arrayList, list);
                }
                a(spannableStringBuilder, new b("", 0, "", Collections.emptySet()), str, Collections.emptyList(), list);
                return SpannedString.valueOf(spannableStringBuilder);
            }
            char cCharAt = str2.charAt(i10);
            char c10 = '&';
            if (cCharAt == '&') {
                i10++;
                int iIndexOf = str2.indexOf(59, i10);
                int iIndexOf2 = str2.indexOf(32, i10);
                if (iIndexOf == -1) {
                    iIndexOf = iIndexOf2;
                } else if (iIndexOf2 != -1) {
                    iIndexOf = Math.min(iIndexOf, iIndexOf2);
                }
                if (iIndexOf != -1) {
                    String strSubstring = str2.substring(i10, iIndexOf);
                    strSubstring.getClass();
                    switch (strSubstring) {
                        case "gt":
                            c10 = '>';
                            spannableStringBuilder.append(c10);
                            break;
                        case "lt":
                            c10 = '<';
                            spannableStringBuilder.append(c10);
                            break;
                        case "amp":
                            spannableStringBuilder.append(c10);
                            break;
                        case "nbsp":
                            c10 = ' ';
                            spannableStringBuilder.append(c10);
                            break;
                        default:
                            StringBuilder sb2 = new StringBuilder(strSubstring.length() + 33);
                            sb2.append("ignoring unsupported entity: '&");
                            sb2.append(strSubstring);
                            sb2.append(";'");
                            Log.w("WebvttCueParser", sb2.toString());
                            break;
                    }
                    if (iIndexOf == iIndexOf2) {
                        spannableStringBuilder.append((CharSequence) " ");
                    }
                    i10 = iIndexOf + 1;
                } else {
                    spannableStringBuilder.append(cCharAt);
                }
            } else if (cCharAt != '<') {
                spannableStringBuilder.append(cCharAt);
                i10++;
            } else {
                int length = i10 + 1;
                if (length < str2.length()) {
                    boolean z11 = str2.charAt(length) == '/';
                    int iIndexOf3 = str2.indexOf(62, length);
                    length = iIndexOf3 == -1 ? str2.length() : iIndexOf3 + 1;
                    int i11 = length - 2;
                    boolean z12 = str2.charAt(i11) == '/';
                    int i12 = i10 + (z11 ? 2 : 1);
                    if (!z12) {
                        i11 = length - 1;
                    }
                    String strSubstring2 = str2.substring(i12, i11);
                    if (!strSubstring2.trim().isEmpty()) {
                        String strTrim2 = strSubstring2.trim();
                        ka.a.c(!strTrim2.isEmpty());
                        int i13 = z.f13456a;
                        String str3 = strTrim2.split("[ \\.]", 2)[0];
                        str3.getClass();
                        switch (str3) {
                            case "b":
                            case "c":
                            case "i":
                            case "u":
                            case "v":
                            case "rt":
                            case "lang":
                            case "ruby":
                                z10 = true;
                                break;
                            default:
                                z10 = false;
                                break;
                        }
                        if (z10) {
                            if (z11) {
                                while (!arrayDeque.isEmpty()) {
                                    b bVar = (b) arrayDeque.pop();
                                    a(spannableStringBuilder, bVar, str, arrayList, list);
                                    if (arrayDeque.isEmpty()) {
                                        arrayList.clear();
                                    } else {
                                        arrayList.add(new a(bVar, spannableStringBuilder.length()));
                                    }
                                    if (bVar.f12207a.equals(str3)) {
                                    }
                                }
                            } else if (!z12) {
                                int length2 = spannableStringBuilder.length();
                                String strTrim3 = strSubstring2.trim();
                                ka.a.c(!strTrim3.isEmpty());
                                int iIndexOf4 = strTrim3.indexOf(" ");
                                if (iIndexOf4 == -1) {
                                    c4 = 0;
                                } else {
                                    strTrim = strTrim3.substring(iIndexOf4).trim();
                                    c4 = 0;
                                    strTrim3 = strTrim3.substring(0, iIndexOf4);
                                }
                                String[] strArrSplit = strTrim3.split("\\.", -1);
                                String str4 = strArrSplit[c4];
                                HashSet hashSet = new HashSet();
                                for (int i14 = 1; i14 < strArrSplit.length; i14++) {
                                    hashSet.add(strArrSplit[i14]);
                                }
                                arrayDeque.push(new b(str4, length2, strTrim, hashSet));
                            }
                        }
                    }
                }
                i10 = length;
            }
        }
    }

    public static void g(String str, d dVar) {
        int iIndexOf = str.indexOf(44);
        if (iIndexOf != -1) {
            String strSubstring = str.substring(iIndexOf + 1);
            strSubstring.getClass();
            int i10 = 2;
            switch (strSubstring) {
                case "center":
                case "middle":
                    i10 = 1;
                    break;
                case "end":
                    break;
                case "start":
                    i10 = 0;
                    break;
                default:
                    Log.w("WebvttCueParser", strSubstring.length() != 0 ? "Invalid anchor value: ".concat(strSubstring) : new String("Invalid anchor value: "));
                    i10 = Integer.MIN_VALUE;
                    break;
            }
            dVar.f12217g = i10;
            str = str.substring(0, iIndexOf);
        }
        if (str.endsWith("%")) {
            dVar.f12215e = h.b(str);
            dVar.f12216f = 0;
        } else {
            dVar.f12215e = Integer.parseInt(str);
            dVar.f12216f = 1;
        }
    }

    public static void h(String str, d dVar) {
        int iIndexOf = str.indexOf(44);
        if (iIndexOf != -1) {
            String strSubstring = str.substring(iIndexOf + 1);
            strSubstring.getClass();
            int i10 = 2;
            switch (strSubstring) {
                case "line-left":
                case "start":
                    i10 = 0;
                    break;
                case "center":
                case "middle":
                    i10 = 1;
                    break;
                case "line-right":
                case "end":
                    break;
                default:
                    Log.w("WebvttCueParser", strSubstring.length() != 0 ? "Invalid anchor value: ".concat(strSubstring) : new String("Invalid anchor value: "));
                    i10 = Integer.MIN_VALUE;
                    break;
            }
            dVar.f12219i = i10;
            str = str.substring(0, iIndexOf);
        }
        dVar.f12218h = h.b(str);
    }
}
