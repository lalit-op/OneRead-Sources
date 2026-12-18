package l4;

import android.text.SpannableStringBuilder;

/* JADX INFO: loaded from: classes.dex */
public final class a {
    public static final String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f13716e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a f13717f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final a f13718g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f13719a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f13720b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c f13721c;

    /* JADX INFO: renamed from: l4.a$a, reason: collision with other inner class name */
    public static class C0155a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final byte[] f13722e = new byte[1792];

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final CharSequence f13723a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f13724b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f13725c;
        public char d;

        static {
            for (int i10 = 0; i10 < 1792; i10++) {
                f13722e[i10] = Character.getDirectionality(i10);
            }
        }

        public C0155a(CharSequence charSequence) {
            this.f13723a = charSequence;
            this.f13724b = charSequence.length();
        }

        public final byte a() {
            int i10 = this.f13725c - 1;
            CharSequence charSequence = this.f13723a;
            char cCharAt = charSequence.charAt(i10);
            this.d = cCharAt;
            if (Character.isLowSurrogate(cCharAt)) {
                int iCodePointBefore = Character.codePointBefore(charSequence, this.f13725c);
                this.f13725c -= Character.charCount(iCodePointBefore);
                return Character.getDirectionality(iCodePointBefore);
            }
            this.f13725c--;
            char c4 = this.d;
            return c4 < 1792 ? f13722e[c4] : Character.getDirectionality(c4);
        }
    }

    static {
        d.C0156d c0156d = d.f13731c;
        d = Character.toString((char) 8206);
        f13716e = Character.toString((char) 8207);
        f13717f = new a(false, 2, c0156d);
        f13718g = new a(true, 2, c0156d);
    }

    public a(boolean z10, int i10, d.C0156d c0156d) {
        this.f13719a = z10;
        this.f13720b = i10;
        this.f13721c = c0156d;
    }

    public static int a(CharSequence charSequence) {
        byte directionality;
        C0155a c0155a = new C0155a(charSequence);
        c0155a.f13725c = 0;
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        while (true) {
            int i13 = c0155a.f13725c;
            if (i13 < c0155a.f13724b && i10 == 0) {
                CharSequence charSequence2 = c0155a.f13723a;
                char cCharAt = charSequence2.charAt(i13);
                c0155a.d = cCharAt;
                if (Character.isHighSurrogate(cCharAt)) {
                    int iCodePointAt = Character.codePointAt(charSequence2, c0155a.f13725c);
                    c0155a.f13725c = Character.charCount(iCodePointAt) + c0155a.f13725c;
                    directionality = Character.getDirectionality(iCodePointAt);
                } else {
                    c0155a.f13725c++;
                    char c4 = c0155a.d;
                    directionality = c4 < 1792 ? C0155a.f13722e[c4] : Character.getDirectionality(c4);
                }
                if (directionality != 0) {
                    if (directionality == 1 || directionality == 2) {
                        if (i12 == 0) {
                            return 1;
                        }
                    } else if (directionality != 9) {
                        switch (directionality) {
                            case 14:
                            case 15:
                                i12++;
                                i11 = -1;
                                continue;
                            case 16:
                            case 17:
                                i12++;
                                i11 = 1;
                                continue;
                            case 18:
                                i12--;
                                i11 = 0;
                                continue;
                        }
                    }
                } else if (i12 == 0) {
                    return -1;
                }
                i10 = i12;
            }
        }
        if (i10 == 0) {
            return 0;
        }
        if (i11 != 0) {
            return i11;
        }
        while (c0155a.f13725c > 0) {
            switch (c0155a.a()) {
                case 14:
                case 15:
                    if (i10 == i12) {
                        return -1;
                    }
                    i12--;
                    break;
                case 16:
                case 17:
                    if (i10 == i12) {
                        return 1;
                    }
                    i12--;
                    break;
                case 18:
                    i12++;
                    break;
                default:
                    break;
            }
        }
        return 0;
    }

    public static int b(CharSequence charSequence) {
        C0155a c0155a = new C0155a(charSequence);
        c0155a.f13725c = c0155a.f13724b;
        int i10 = 0;
        int i11 = 0;
        while (c0155a.f13725c > 0) {
            byte bA = c0155a.a();
            if (bA == 0) {
                if (i10 == 0) {
                    return -1;
                }
                if (i11 == 0) {
                    i11 = i10;
                }
            } else if (bA == 1 || bA == 2) {
                if (i10 == 0) {
                    return 1;
                }
                if (i11 == 0) {
                    i11 = i10;
                }
            } else if (bA != 9) {
                switch (bA) {
                    case 14:
                    case 15:
                        if (i11 == i10) {
                            return -1;
                        }
                        i10--;
                        break;
                    case 16:
                    case 17:
                        if (i11 == i10) {
                            return 1;
                        }
                        i10--;
                        break;
                    case 18:
                        i10++;
                        break;
                    default:
                        if (i11 == 0) {
                            i11 = i10;
                        }
                        break;
                }
            } else {
                continue;
            }
        }
        return 0;
    }

    public final SpannableStringBuilder c(CharSequence charSequence, c cVar) {
        String str;
        if (charSequence == null) {
            return null;
        }
        boolean zB = ((d.c) cVar).b(charSequence, charSequence.length());
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        boolean z10 = (this.f13720b & 2) != 0;
        String str2 = f13716e;
        String str3 = d;
        boolean z11 = this.f13719a;
        if (z10) {
            boolean zB2 = (zB ? d.f13730b : d.f13729a).b(charSequence, charSequence.length());
            if (z11 || !(zB2 || a(charSequence) == 1)) {
                str = (!z11 || (zB2 && a(charSequence) != -1)) ? "" : str2;
            } else {
                str = str3;
            }
            spannableStringBuilder.append((CharSequence) str);
        }
        if (zB != z11) {
            spannableStringBuilder.append(zB ? (char) 8235 : (char) 8234);
            spannableStringBuilder.append(charSequence);
            spannableStringBuilder.append((char) 8236);
        } else {
            spannableStringBuilder.append(charSequence);
        }
        boolean zB3 = (zB ? d.f13730b : d.f13729a).b(charSequence, charSequence.length());
        if (!z11 && (zB3 || b(charSequence) == 1)) {
            str2 = str3;
        } else if (!z11 || (zB3 && b(charSequence) != -1)) {
            str2 = "";
        }
        spannableStringBuilder.append((CharSequence) str2);
        return spannableStringBuilder;
    }
}
