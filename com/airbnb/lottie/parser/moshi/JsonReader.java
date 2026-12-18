package com.airbnb.lottie.parser.moshi;

import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.util.Arrays;
import okio.ByteString;
import okio.e;

/* JADX INFO: loaded from: classes.dex */
public abstract class JsonReader implements Closeable {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String[] f5314e = new String[128];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f5315a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int[] f5316b = new int[32];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String[] f5317c = new String[32];
    public int[] d = new int[32];

    public enum Token {
        BEGIN_ARRAY,
        END_ARRAY,
        BEGIN_OBJECT,
        END_OBJECT,
        NAME,
        STRING,
        NUMBER,
        BOOLEAN,
        NULL,
        END_DOCUMENT
    }

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String[] f5319a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final e f5320b;

        public a(String[] strArr, e eVar) {
            this.f5319a = strArr;
            this.f5320b = eVar;
        }

        /* JADX WARN: Code duplicated, block: B:19:0x003a A[Catch: IOException -> 0x007b, TryCatch #1 {IOException -> 0x007b, blocks: (B:2:0x0000, B:3:0x000a, B:5:0x000d, B:7:0x001e, B:9:0x0026, B:21:0x0046, B:19:0x003a, B:20:0x003d, B:23:0x004b, B:24:0x004e, B:25:0x0056, B:26:0x005c, B:28:0x0065, B:29:0x006a, B:30:0x006b), top: B:37:0x0000, inners: #0 }] */
        public static a a(String... strArr) {
            String str;
            try {
                ByteString[] byteStringArr = new ByteString[strArr.length];
                okio.a aVar = new okio.a();
                for (int i10 = 0; i10 < strArr.length; i10++) {
                    String str2 = strArr[i10];
                    String[] strArr2 = JsonReader.f5314e;
                    aVar.J(34);
                    int length = str2.length();
                    int i11 = 0;
                    for (int i12 = 0; i12 < length; i12++) {
                        char cCharAt = str2.charAt(i12);
                        if (cCharAt < 128) {
                            str = strArr2[cCharAt];
                            if (str != null) {
                                if (i11 < i12) {
                                    aVar.N(i11, i12, str2);
                                }
                                aVar.N(0, str.length(), str);
                                i11 = i12 + 1;
                            }
                        } else {
                            if (cCharAt == 8232) {
                                str = "\\u2028";
                            } else if (cCharAt == 8233) {
                                str = "\\u2029";
                            }
                            if (i11 < i12) {
                                aVar.N(i11, i12, str2);
                            }
                            aVar.N(0, str.length(), str);
                            i11 = i12 + 1;
                        }
                    }
                    if (i11 < length) {
                        aVar.N(i11, length, str2);
                    }
                    aVar.J(34);
                    aVar.h();
                    try {
                        byteStringArr[i10] = new ByteString(aVar.m(aVar.f15098b));
                    } catch (EOFException e4) {
                        throw new AssertionError(e4);
                    }
                }
                return new a((String[]) strArr.clone(), e.b(byteStringArr));
            } catch (IOException e10) {
                throw new AssertionError(e10);
            }
        }
    }

    static {
        for (int i10 = 0; i10 <= 31; i10++) {
            f5314e[i10] = String.format("\\u%04x", Integer.valueOf(i10));
        }
        String[] strArr = f5314e;
        strArr[34] = "\\\"";
        strArr[92] = "\\\\";
        strArr[9] = "\\t";
        strArr[8] = "\\b";
        strArr[10] = "\\n";
        strArr[13] = "\\r";
        strArr[12] = "\\f";
    }

    public abstract double D();

    public abstract int G();

    public abstract String I();

    public abstract Token J();

    public final void M(int i10) {
        int i11 = this.f5315a;
        int[] iArr = this.f5316b;
        if (i11 == iArr.length) {
            if (i11 == 256) {
                throw new JsonDataException("Nesting too deep at " + q());
            }
            this.f5316b = Arrays.copyOf(iArr, iArr.length * 2);
            String[] strArr = this.f5317c;
            this.f5317c = (String[]) Arrays.copyOf(strArr, strArr.length * 2);
            int[] iArr2 = this.d;
            this.d = Arrays.copyOf(iArr2, iArr2.length * 2);
        }
        int[] iArr3 = this.f5316b;
        int i12 = this.f5315a;
        this.f5315a = i12 + 1;
        iArr3[i12] = i10;
    }

    public abstract int N(a aVar);

    public abstract void P();

    public abstract void R();

    public final void S(String str) throws JsonEncodingException {
        StringBuilder sbK = a.a.k(str, " at path ");
        sbK.append(q());
        throw new JsonEncodingException(sbK.toString());
    }

    public abstract void a();

    public abstract void b();

    public abstract void h();

    public abstract void m();

    public final String q() {
        int i10 = this.f5315a;
        int[] iArr = this.f5316b;
        String[] strArr = this.f5317c;
        int[] iArr2 = this.d;
        StringBuilder sb2 = new StringBuilder("$");
        for (int i11 = 0; i11 < i10; i11++) {
            int i12 = iArr[i11];
            if (i12 == 1 || i12 == 2) {
                sb2.append('[');
                sb2.append(iArr2[i11]);
                sb2.append(']');
            } else if (i12 == 3 || i12 == 4 || i12 == 5) {
                sb2.append('.');
                String str = strArr[i11];
                if (str != null) {
                    sb2.append(str);
                }
            }
        }
        return sb2.toString();
    }

    public abstract boolean r();

    public abstract boolean u();
}
