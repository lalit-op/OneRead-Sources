package com.airbnb.lottie.parser.moshi;

import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import java.io.EOFException;
import okio.ByteString;
import okio.b;
import okio.f;
import okio.j;

/* JADX INFO: loaded from: classes.dex */
public final class a extends JsonReader {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final ByteString f5321l = ByteString.encodeUtf8("'\\");

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final ByteString f5322m = ByteString.encodeUtf8("\"\\");

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final ByteString f5323n = ByteString.encodeUtf8("{}[]:, \n\t\r\f/\\;#=");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final b f5324f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final okio.a f5325g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f5326h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f5327i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f5328j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public String f5329k;

    static {
        ByteString.encodeUtf8("\n\r");
        ByteString.encodeUtf8("*/");
    }

    public a(f fVar) {
        this.f5324f = fVar;
        this.f5325g = fVar.f15104a;
        M(6);
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    public final double D() throws JsonEncodingException, EOFException {
        String strD0;
        ByteString byteString;
        double d;
        int iX = this.f5326h;
        if (iX == 0) {
            iX = X();
        }
        if (iX == 16) {
            this.f5326h = 0;
            int[] iArr = this.d;
            int i10 = this.f5315a - 1;
            iArr[i10] = iArr[i10] + 1;
            return this.f5327i;
        }
        try {
            if (iX == 17) {
                strD0 = this.f5325g.r(this.f5328j);
            } else {
                if (iX != 9) {
                    if (iX == 8) {
                        byteString = f5321l;
                    } else if (iX == 10) {
                        strD0 = d0();
                    } else if (iX != 11) {
                        throw new JsonDataException("Expected a double but was " + J() + " at path " + q());
                    }
                    this.f5326h = 11;
                    d = Double.parseDouble(this.f5329k);
                    if (!Double.isNaN(d) || Double.isInfinite(d)) {
                        throw new JsonEncodingException("JSON forbids NaN and infinities: " + d + " at path " + q());
                    }
                    this.f5329k = null;
                    this.f5326h = 0;
                    int[] iArr2 = this.d;
                    int i11 = this.f5315a - 1;
                    iArr2[i11] = iArr2[i11] + 1;
                    return d;
                }
                byteString = f5322m;
                strD0 = c0(byteString);
            }
            d = Double.parseDouble(this.f5329k);
            if (Double.isNaN(d)) {
            }
            throw new JsonEncodingException("JSON forbids NaN and infinities: " + d + " at path " + q());
        } catch (NumberFormatException unused) {
            throw new JsonDataException("Expected a double but was " + this.f5329k + " at path " + q());
        }
        this.f5329k = strD0;
        this.f5326h = 11;
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    public final int G() throws JsonEncodingException, EOFException {
        int iX = this.f5326h;
        if (iX == 0) {
            iX = X();
        }
        if (iX == 16) {
            long j10 = this.f5327i;
            int i10 = (int) j10;
            if (j10 == i10) {
                this.f5326h = 0;
                int[] iArr = this.d;
                int i11 = this.f5315a - 1;
                iArr[i11] = iArr[i11] + 1;
                return i10;
            }
            throw new JsonDataException("Expected an int but was " + this.f5327i + " at path " + q());
        }
        if (iX == 17) {
            this.f5329k = this.f5325g.r(this.f5328j);
        } else if (iX == 9 || iX == 8) {
            String strC0 = c0(iX == 9 ? f5322m : f5321l);
            this.f5329k = strC0;
            try {
                int i12 = Integer.parseInt(strC0);
                this.f5326h = 0;
                int[] iArr2 = this.d;
                int i13 = this.f5315a - 1;
                iArr2[i13] = iArr2[i13] + 1;
                return i12;
            } catch (NumberFormatException unused) {
            }
        } else if (iX != 11) {
            throw new JsonDataException("Expected an int but was " + J() + " at path " + q());
        }
        this.f5326h = 11;
        try {
            double d = Double.parseDouble(this.f5329k);
            int i14 = (int) d;
            if (i14 != d) {
                throw new JsonDataException("Expected an int but was " + this.f5329k + " at path " + q());
            }
            this.f5329k = null;
            this.f5326h = 0;
            int[] iArr3 = this.d;
            int i15 = this.f5315a - 1;
            iArr3[i15] = iArr3[i15] + 1;
            return i14;
        } catch (NumberFormatException unused2) {
            throw new JsonDataException("Expected an int but was " + this.f5329k + " at path " + q());
        }
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    public final String I() throws JsonEncodingException, EOFException {
        String strR;
        ByteString byteString;
        int iX = this.f5326h;
        if (iX == 0) {
            iX = X();
        }
        if (iX == 10) {
            strR = d0();
        } else {
            if (iX == 9) {
                byteString = f5322m;
            } else if (iX == 8) {
                byteString = f5321l;
            } else if (iX == 11) {
                strR = this.f5329k;
                this.f5329k = null;
            } else if (iX == 16) {
                strR = Long.toString(this.f5327i);
            } else {
                if (iX != 17) {
                    throw new JsonDataException("Expected a string but was " + J() + " at path " + q());
                }
                strR = this.f5325g.r(this.f5328j);
            }
            strR = c0(byteString);
        }
        this.f5326h = 0;
        int[] iArr = this.d;
        int i10 = this.f5315a - 1;
        iArr[i10] = iArr[i10] + 1;
        return strR;
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    public final JsonReader.Token J() throws JsonEncodingException, EOFException {
        int iX = this.f5326h;
        if (iX == 0) {
            iX = X();
        }
        switch (iX) {
            case 1:
                return JsonReader.Token.BEGIN_OBJECT;
            case 2:
                return JsonReader.Token.END_OBJECT;
            case 3:
                return JsonReader.Token.BEGIN_ARRAY;
            case 4:
                return JsonReader.Token.END_ARRAY;
            case 5:
            case 6:
                return JsonReader.Token.BOOLEAN;
            case 7:
                return JsonReader.Token.NULL;
            case 8:
            case 9:
            case 10:
            case 11:
                return JsonReader.Token.STRING;
            case 12:
            case 13:
            case 14:
            case 15:
                return JsonReader.Token.NAME;
            case 16:
            case 17:
                return JsonReader.Token.NUMBER;
            case 18:
                return JsonReader.Token.END_DOCUMENT;
            default:
                throw new AssertionError();
        }
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    public final int N(JsonReader.a aVar) throws JsonEncodingException, EOFException {
        int iX = this.f5326h;
        if (iX == 0) {
            iX = X();
        }
        if (iX < 12 || iX > 15) {
            return -1;
        }
        if (iX == 15) {
            return Y(this.f5329k, aVar);
        }
        int iV = this.f5324f.V(aVar.f5320b);
        if (iV != -1) {
            this.f5326h = 0;
            this.f5317c[this.f5315a - 1] = aVar.f5319a[iV];
            return iV;
        }
        String str = this.f5317c[this.f5315a - 1];
        String strA0 = a0();
        int iY = Y(strA0, aVar);
        if (iY == -1) {
            this.f5326h = 15;
            this.f5329k = strA0;
            this.f5317c[this.f5315a - 1] = str;
        }
        return iY;
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    public final void P() throws JsonEncodingException, EOFException {
        ByteString byteString;
        int iX = this.f5326h;
        if (iX == 0) {
            iX = X();
        }
        if (iX == 14) {
            long jO = this.f5324f.o(f5323n);
            okio.a aVar = this.f5325g;
            if (jO == -1) {
                jO = aVar.f15098b;
            }
            aVar.D(jO);
        } else {
            if (iX == 13) {
                byteString = f5322m;
            } else if (iX == 12) {
                byteString = f5321l;
            } else if (iX != 15) {
                throw new JsonDataException("Expected a name but was " + J() + " at path " + q());
            }
            f0(byteString);
        }
        this.f5326h = 0;
        this.f5317c[this.f5315a - 1] = "null";
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    public final void R() throws JsonEncodingException, EOFException {
        ByteString byteString;
        int i10 = 0;
        do {
            int iX = this.f5326h;
            if (iX == 0) {
                iX = X();
            }
            if (iX == 3) {
                M(1);
            } else {
                if (iX == 1) {
                    M(3);
                } else {
                    if (iX == 4) {
                        i10--;
                        if (i10 < 0) {
                            throw new JsonDataException("Expected a value but was " + J() + " at path " + q());
                        }
                    } else if (iX == 2) {
                        i10--;
                        if (i10 < 0) {
                            throw new JsonDataException("Expected a value but was " + J() + " at path " + q());
                        }
                    } else {
                        okio.a aVar = this.f5325g;
                        if (iX == 14 || iX == 10) {
                            long jO = this.f5324f.o(f5323n);
                            if (jO == -1) {
                                jO = aVar.f15098b;
                            }
                            aVar.D(jO);
                        } else {
                            if (iX == 9 || iX == 13) {
                                byteString = f5322m;
                            } else if (iX == 8 || iX == 12) {
                                byteString = f5321l;
                            } else if (iX == 17) {
                                aVar.D(this.f5328j);
                            } else if (iX == 18) {
                                throw new JsonDataException("Expected a value but was " + J() + " at path " + q());
                            }
                            f0(byteString);
                        }
                    }
                    this.f5315a--;
                }
                this.f5326h = 0;
            }
            i10++;
            this.f5326h = 0;
        } while (i10 != 0);
        int[] iArr = this.d;
        int i11 = this.f5315a;
        int i12 = i11 - 1;
        iArr[i12] = iArr[i12] + 1;
        this.f5317c[i11 - 1] = "null";
    }

    public final void W() throws JsonEncodingException {
        S("Use JsonReader.setLenient(true) to accept malformed JSON");
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:137:0x0194 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:148:0x01b3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:149:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:164:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:166:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:169:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:175:0x01f3 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:176:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:178:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:180:0x0205  */
    /* JADX WARN: Code duplicated, block: B:182:0x020a  */
    /* JADX WARN: Code duplicated, block: B:184:0x0210 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:185:0x0212  */
    /* JADX WARN: Code duplicated, block: B:186:0x0218  */
    /* JADX WARN: Code duplicated, block: B:194:0x0230  */
    /* JADX WARN: Code duplicated, block: B:196:0x0235  */
    /* JADX WARN: Code duplicated, block: B:232:0x01f0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:233:0x0192 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:242:0x00f2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:243:0x0106 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:42:0x0085  */
    /* JADX WARN: Code duplicated, block: B:44:0x0089  */
    /* JADX WARN: Code duplicated, block: B:48:0x0091 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:49:0x0093  */
    /* JADX WARN: Code duplicated, block: B:51:0x0097  */
    /* JADX WARN: Code duplicated, block: B:67:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:70:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:73:0x00db  */
    /* JADX WARN: Code duplicated, block: B:81:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:86:0x0110 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:87:0x0111  */
    /* JADX WARN: Code duplicated, block: B:91:0x0121  */
    /* JADX WARN: Code duplicated, block: B:93:0x012a  */
    /* JADX WARN: Code duplicated, block: B:95:0x012e  */
    public final int X() throws JsonEncodingException, EOFException {
        int i10;
        int iB0;
        byte bA;
        b bVar;
        int i11;
        String str;
        String str2;
        int length;
        int i12;
        int i13;
        char cA;
        int i14;
        char c4;
        int i15;
        int i16;
        byte bA2;
        int[] iArr = this.f5316b;
        int i17 = this.f5315a;
        int i18 = iArr[i17 - 1];
        okio.a aVar = this.f5325g;
        if (i18 == 1) {
            iArr[i17 - 1] = 2;
        } else {
            if (i18 != 2) {
                if (i18 == 3 || i18 == 5) {
                    iArr[i17 - 1] = 4;
                    if (i18 == 5) {
                        int iB1 = b0(true);
                        aVar.h();
                        if (iB1 != 44) {
                            if (iB1 == 59) {
                                W();
                                throw null;
                            }
                            if (iB1 == 125) {
                                this.f5326h = 2;
                                return 2;
                            }
                            S("Unterminated object");
                            throw null;
                        }
                    }
                    int iB2 = b0(true);
                    if (iB2 != 34) {
                        if (iB2 == 39) {
                            aVar.h();
                            W();
                            throw null;
                        }
                        if (iB2 != 125) {
                            W();
                            throw null;
                        }
                        if (i18 == 5) {
                            S("Expected name");
                            throw null;
                        }
                        aVar.h();
                        this.f5326h = 2;
                        return 2;
                    }
                    aVar.h();
                    i10 = 13;
                } else if (i18 == 4) {
                    iArr[i17 - 1] = 5;
                    int iB3 = b0(true);
                    aVar.h();
                    if (iB3 != 58) {
                        if (iB3 != 61) {
                            S("Expected ':'");
                            throw null;
                        }
                        W();
                        throw null;
                    }
                } else if (i18 == 6) {
                    iArr[i17 - 1] = 7;
                } else if (i18 != 7) {
                    if (i18 == 8) {
                        throw new IllegalStateException("JsonReader is closed");
                    }
                    iB0 = b0(true);
                    if (iB0 != 34) {
                        if (iB0 != 39) {
                            W();
                            throw null;
                        }
                        if (iB0 != 44 && iB0 != 59) {
                            if (iB0 != 91) {
                                aVar.h();
                                i10 = 3;
                            } else {
                                if (iB0 != 93) {
                                    if (iB0 != 123) {
                                        aVar.h();
                                        this.f5326h = 1;
                                        return 1;
                                    }
                                    bA = aVar.a(0L);
                                    bVar = this.f5324f;
                                    if (bA != 116 || bA == 84) {
                                        i11 = 5;
                                        str2 = "true";
                                        str = "TRUE";
                                    } else {
                                        if (bA != 102 && bA != 70) {
                                            if (bA != 110 && bA != 78) {
                                                i11 = 0;
                                                break;
                                            }
                                            i11 = 7;
                                            str2 = "null";
                                            str = "NULL";
                                            if (i11 != 0) {
                                                return i11;
                                            }
                                            long j10 = 0;
                                            i14 = 0;
                                            c4 = 0;
                                            boolean z10 = true;
                                            boolean z11 = false;
                                            while (true) {
                                                i15 = i14 + 1;
                                                if (bVar.B(i15)) {
                                                    bA2 = aVar.a(i14);
                                                    if (bA2 != 43) {
                                                        if (bA2 != 69 || bA2 == 101) {
                                                            if (c4 != 2 || c4 == 4) {
                                                                c4 = 5;
                                                                i14 = i15;
                                                            } else {
                                                                i16 = 0;
                                                            }
                                                        } else if (bA2 == 45) {
                                                            if (c4 == 0) {
                                                                c4 = 1;
                                                                z11 = true;
                                                            } else {
                                                                if (c4 != 5) {
                                                                    i16 = 0;
                                                                }
                                                                c4 = 6;
                                                            }
                                                            i14 = i15;
                                                        } else if (bA2 != 46) {
                                                            if (bA2 >= 48 && bA2 <= 57) {
                                                                if (c4 == 1 || c4 == 0) {
                                                                    j10 = -(bA2 - 48);
                                                                    c4 = 2;
                                                                } else if (c4 == 2) {
                                                                    if (j10 != 0) {
                                                                        long j11 = (10 * j10) - ((long) (bA2 - 48));
                                                                        z10 = (j10 > -922337203685477580L || (j10 == -922337203685477580L && j11 < j10)) & z10;
                                                                        j10 = j11;
                                                                    }
                                                                } else if (c4 == 3) {
                                                                    c4 = 4;
                                                                } else if (c4 == 5 || c4 == 6) {
                                                                    c4 = 7;
                                                                }
                                                                i14 = i15;
                                                            } else if (!Z(bA2)) {
                                                            }
                                                            i16 = 0;
                                                        } else if (c4 == 2) {
                                                            c4 = 3;
                                                            i14 = i15;
                                                        } else {
                                                            i16 = 0;
                                                        }
                                                        if (i16 != 0) {
                                                            return i16;
                                                        }
                                                        if (Z(aVar.a(0L))) {
                                                            W();
                                                            throw null;
                                                        }
                                                        S("Expected value");
                                                        throw null;
                                                    }
                                                    if (c4 != 5) {
                                                        i16 = 0;
                                                        if (i16 != 0) {
                                                            return i16;
                                                        }
                                                        if (Z(aVar.a(0L))) {
                                                            S("Expected value");
                                                            throw null;
                                                        }
                                                        W();
                                                        throw null;
                                                    }
                                                    c4 = 6;
                                                    i14 = i15;
                                                }
                                                if (c4 == 2 || !z10 || ((j10 == Long.MIN_VALUE && !z11) || (j10 == 0 && z11))) {
                                                    if (c4 != 2 || c4 == 4 || c4 == 7) {
                                                        this.f5328j = i14;
                                                        i16 = 17;
                                                    } else {
                                                        i16 = 0;
                                                    }
                                                    if (i16 != 0) {
                                                        return i16;
                                                    }
                                                    if (Z(aVar.a(0L))) {
                                                        S("Expected value");
                                                        throw null;
                                                    }
                                                    W();
                                                    throw null;
                                                }
                                                if (!z11) {
                                                    j10 = -j10;
                                                }
                                                this.f5327i = j10;
                                                aVar.D(i14);
                                                i16 = 16;
                                                this.f5326h = i16;
                                                if (i16 != 0) {
                                                    return i16;
                                                }
                                                if (Z(aVar.a(0L))) {
                                                    S("Expected value");
                                                    throw null;
                                                }
                                                W();
                                                throw null;
                                            }
                                        }
                                        i11 = 6;
                                        str2 = "false";
                                        str = "FALSE";
                                    }
                                    length = str2.length();
                                    i12 = 1;
                                    while (true) {
                                        if (i12 >= length) {
                                            if (bVar.B(length + 1) || !Z(aVar.a(length))) {
                                                aVar.D(length);
                                                this.f5326h = i11;
                                                break;
                                            }
                                        } else {
                                            i13 = i12 + 1;
                                            if (!bVar.B(i13) && ((cA = aVar.a(i12)) == str2.charAt(i12) || cA == str.charAt(i12))) {
                                                i12 = i13;
                                            }
                                        }
                                        i11 = 0;
                                        break;
                                    }
                                    if (i11 != 0) {
                                        return i11;
                                    }
                                    long j12 = 0;
                                    i14 = 0;
                                    c4 = 0;
                                    boolean z12 = true;
                                    boolean z13 = false;
                                    while (true) {
                                        i15 = i14 + 1;
                                        if (bVar.B(i15)) {
                                            bA2 = aVar.a(i14);
                                            if (bA2 != 43) {
                                                if (bA2 != 69) {
                                                    if (c4 != 2) {
                                                    }
                                                    c4 = 5;
                                                    i14 = i15;
                                                } else {
                                                    if (c4 != 2) {
                                                    }
                                                    c4 = 5;
                                                    i14 = i15;
                                                }
                                                if (i16 != 0) {
                                                    return i16;
                                                }
                                                if (Z(aVar.a(0L))) {
                                                    S("Expected value");
                                                    throw null;
                                                }
                                                W();
                                                throw null;
                                            }
                                            if (c4 != 5) {
                                                i16 = 0;
                                                if (i16 != 0) {
                                                    return i16;
                                                }
                                                if (Z(aVar.a(0L))) {
                                                    S("Expected value");
                                                    throw null;
                                                }
                                                W();
                                                throw null;
                                            }
                                            c4 = 6;
                                            i14 = i15;
                                        }
                                        if (c4 == 2) {
                                            if (c4 != 2) {
                                            }
                                            this.f5328j = i14;
                                            i16 = 17;
                                        } else {
                                            if (c4 != 2) {
                                            }
                                            this.f5328j = i14;
                                            i16 = 17;
                                        }
                                        this.f5326h = i16;
                                        if (i16 != 0) {
                                            return i16;
                                        }
                                        if (Z(aVar.a(0L))) {
                                            S("Expected value");
                                            throw null;
                                        }
                                        W();
                                        throw null;
                                    }
                                }
                                if (i18 == 1) {
                                    aVar.h();
                                    i10 = 4;
                                }
                            }
                        }
                        if (i18 != 1 || i18 == 2) {
                            W();
                            throw null;
                        }
                        S("Unexpected value");
                        throw null;
                    }
                    aVar.h();
                    i10 = 9;
                } else {
                    if (b0(false) != -1) {
                        W();
                        throw null;
                    }
                    i10 = 18;
                }
                this.f5326h = i10;
                return i10;
            }
            int iB4 = b0(true);
            aVar.h();
            if (iB4 != 44) {
                if (iB4 == 59) {
                    W();
                    throw null;
                }
                if (iB4 == 93) {
                    this.f5326h = 4;
                    return 4;
                }
                S("Unterminated array");
                throw null;
            }
        }
        iB0 = b0(true);
        if (iB0 != 34) {
            if (iB0 != 39) {
                W();
                throw null;
            }
            if (iB0 != 44) {
                if (iB0 != 91) {
                    aVar.h();
                    i10 = 3;
                } else {
                    if (iB0 != 93) {
                        if (iB0 != 123) {
                            aVar.h();
                            this.f5326h = 1;
                            return 1;
                        }
                        bA = aVar.a(0L);
                        bVar = this.f5324f;
                        if (bA != 116) {
                            i11 = 5;
                            str2 = "true";
                            str = "TRUE";
                            length = str2.length();
                            i12 = 1;
                            while (true) {
                                if (i12 >= length) {
                                    if (bVar.B(length + 1)) {
                                    }
                                    aVar.D(length);
                                    this.f5326h = i11;
                                    break;
                                }
                                i13 = i12 + 1;
                                if (!bVar.B(i13)) {
                                    i12 = i13;
                                }
                            }
                            if (i11 != 0) {
                                return i11;
                            }
                            long j13 = 0;
                            i14 = 0;
                            c4 = 0;
                            boolean z14 = true;
                            boolean z15 = false;
                            while (true) {
                                i15 = i14 + 1;
                                if (bVar.B(i15)) {
                                    bA2 = aVar.a(i14);
                                    if (bA2 != 43) {
                                        if (bA2 != 69) {
                                            if (c4 != 2) {
                                            }
                                            c4 = 5;
                                            i14 = i15;
                                        } else {
                                            if (c4 != 2) {
                                            }
                                            c4 = 5;
                                            i14 = i15;
                                        }
                                        if (i16 != 0) {
                                            return i16;
                                        }
                                        if (Z(aVar.a(0L))) {
                                            S("Expected value");
                                            throw null;
                                        }
                                        W();
                                        throw null;
                                    }
                                    if (c4 != 5) {
                                        i16 = 0;
                                        if (i16 != 0) {
                                            return i16;
                                        }
                                        if (Z(aVar.a(0L))) {
                                            S("Expected value");
                                            throw null;
                                        }
                                        W();
                                        throw null;
                                    }
                                    c4 = 6;
                                    i14 = i15;
                                }
                                if (c4 == 2) {
                                    if (c4 != 2) {
                                    }
                                    this.f5328j = i14;
                                    i16 = 17;
                                } else {
                                    if (c4 != 2) {
                                    }
                                    this.f5328j = i14;
                                    i16 = 17;
                                }
                                this.f5326h = i16;
                                if (i16 != 0) {
                                    return i16;
                                }
                                if (Z(aVar.a(0L))) {
                                    S("Expected value");
                                    throw null;
                                }
                                W();
                                throw null;
                            }
                        }
                        i11 = 5;
                        str2 = "true";
                        str = "TRUE";
                        length = str2.length();
                        i12 = 1;
                        while (true) {
                            if (i12 >= length) {
                                if (bVar.B(length + 1)) {
                                }
                                aVar.D(length);
                                this.f5326h = i11;
                                break;
                            }
                            i13 = i12 + 1;
                            if (!bVar.B(i13)) {
                                i12 = i13;
                            }
                        }
                        if (i11 != 0) {
                            return i11;
                        }
                        long j14 = 0;
                        i14 = 0;
                        c4 = 0;
                        boolean z16 = true;
                        boolean z17 = false;
                        while (true) {
                            i15 = i14 + 1;
                            if (bVar.B(i15)) {
                                bA2 = aVar.a(i14);
                                if (bA2 != 43) {
                                    if (bA2 != 69) {
                                        if (c4 != 2) {
                                        }
                                        c4 = 5;
                                        i14 = i15;
                                    } else {
                                        if (c4 != 2) {
                                        }
                                        c4 = 5;
                                        i14 = i15;
                                    }
                                    if (i16 != 0) {
                                        return i16;
                                    }
                                    if (Z(aVar.a(0L))) {
                                        S("Expected value");
                                        throw null;
                                    }
                                    W();
                                    throw null;
                                }
                                if (c4 != 5) {
                                    i16 = 0;
                                    if (i16 != 0) {
                                        return i16;
                                    }
                                    if (Z(aVar.a(0L))) {
                                        S("Expected value");
                                        throw null;
                                    }
                                    W();
                                    throw null;
                                }
                                c4 = 6;
                                i14 = i15;
                            }
                            if (c4 == 2) {
                                if (c4 != 2) {
                                }
                                this.f5328j = i14;
                                i16 = 17;
                            } else {
                                if (c4 != 2) {
                                }
                                this.f5328j = i14;
                                i16 = 17;
                            }
                            this.f5326h = i16;
                            if (i16 != 0) {
                                return i16;
                            }
                            if (Z(aVar.a(0L))) {
                                S("Expected value");
                                throw null;
                            }
                            W();
                            throw null;
                        }
                        i11 = 0;
                        if (i11 != 0) {
                            return i11;
                        }
                        long j15 = 0;
                        i14 = 0;
                        c4 = 0;
                        boolean z18 = true;
                        boolean z19 = false;
                        while (true) {
                            i15 = i14 + 1;
                            if (bVar.B(i15)) {
                                bA2 = aVar.a(i14);
                                if (bA2 != 43) {
                                    if (bA2 != 69) {
                                        if (c4 != 2) {
                                        }
                                        c4 = 5;
                                        i14 = i15;
                                    } else {
                                        if (c4 != 2) {
                                        }
                                        c4 = 5;
                                        i14 = i15;
                                    }
                                    if (i16 != 0) {
                                        return i16;
                                    }
                                    if (Z(aVar.a(0L))) {
                                        S("Expected value");
                                        throw null;
                                    }
                                    W();
                                    throw null;
                                }
                                if (c4 != 5) {
                                    i16 = 0;
                                    if (i16 != 0) {
                                        return i16;
                                    }
                                    if (Z(aVar.a(0L))) {
                                        S("Expected value");
                                        throw null;
                                    }
                                    W();
                                    throw null;
                                }
                                c4 = 6;
                                i14 = i15;
                            }
                            if (c4 == 2) {
                                if (c4 != 2) {
                                }
                                this.f5328j = i14;
                                i16 = 17;
                            } else {
                                if (c4 != 2) {
                                }
                                this.f5328j = i14;
                                i16 = 17;
                            }
                            this.f5326h = i16;
                            if (i16 != 0) {
                                return i16;
                            }
                            if (Z(aVar.a(0L))) {
                                S("Expected value");
                                throw null;
                            }
                            W();
                            throw null;
                        }
                    }
                    if (i18 == 1) {
                        aVar.h();
                        i10 = 4;
                    }
                }
            }
            if (i18 != 1) {
            }
            W();
            throw null;
        }
        aVar.h();
        i10 = 9;
        this.f5326h = i10;
        return i10;
    }

    public final int Y(String str, JsonReader.a aVar) {
        int length = aVar.f5319a.length;
        for (int i10 = 0; i10 < length; i10++) {
            if (str.equals(aVar.f5319a[i10])) {
                this.f5326h = 0;
                this.f5317c[this.f5315a - 1] = str;
                return i10;
            }
        }
        return -1;
    }

    public final boolean Z(int i10) throws JsonEncodingException {
        if (i10 == 9 || i10 == 10 || i10 == 12 || i10 == 13 || i10 == 32) {
            return false;
        }
        if (i10 != 35) {
            if (i10 == 44) {
                return false;
            }
            if (i10 != 47 && i10 != 61) {
                if (i10 == 123 || i10 == 125 || i10 == 58) {
                    return false;
                }
                if (i10 != 59) {
                    switch (i10) {
                        case 91:
                        case ShapeTypes.RIGHT_BRACE /* 93 */:
                            return false;
                        case 92:
                            break;
                        default:
                            return true;
                    }
                }
            }
        }
        W();
        throw null;
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    public final void a() throws JsonEncodingException, EOFException {
        int iX = this.f5326h;
        if (iX == 0) {
            iX = X();
        }
        if (iX == 3) {
            M(1);
            this.d[this.f5315a - 1] = 0;
            this.f5326h = 0;
        } else {
            throw new JsonDataException("Expected BEGIN_ARRAY but was " + J() + " at path " + q());
        }
    }

    public final String a0() throws JsonEncodingException, EOFException {
        String strC0;
        ByteString byteString;
        int iX = this.f5326h;
        if (iX == 0) {
            iX = X();
        }
        if (iX == 14) {
            strC0 = d0();
        } else {
            if (iX == 13) {
                byteString = f5322m;
            } else if (iX == 12) {
                byteString = f5321l;
            } else {
                if (iX != 15) {
                    throw new JsonDataException("Expected a name but was " + J() + " at path " + q());
                }
                strC0 = this.f5329k;
            }
            strC0 = c0(byteString);
        }
        this.f5326h = 0;
        this.f5317c[this.f5315a - 1] = strC0;
        return strC0;
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    public final void b() throws JsonEncodingException, EOFException {
        int iX = this.f5326h;
        if (iX == 0) {
            iX = X();
        }
        if (iX == 1) {
            M(3);
            this.f5326h = 0;
        } else {
            throw new JsonDataException("Expected BEGIN_OBJECT but was " + J() + " at path " + q());
        }
    }

    public final int b0(boolean z10) throws JsonEncodingException, EOFException {
        int i10 = 0;
        while (true) {
            int i11 = i10 + 1;
            b bVar = this.f5324f;
            if (!bVar.B(i11)) {
                if (z10) {
                    throw new EOFException("End of input");
                }
                return -1;
            }
            long j10 = i10;
            okio.a aVar = this.f5325g;
            byte bA = aVar.a(j10);
            if (bA != 10 && bA != 32 && bA != 13 && bA != 9) {
                aVar.D(i11 - 1);
                if (bA == 47) {
                    if (!bVar.B(2L)) {
                        return bA;
                    }
                    W();
                    throw null;
                }
                if (bA != 35) {
                    return bA;
                }
                W();
                throw null;
            }
            i10 = i11;
        }
    }

    public final String c0(ByteString byteString) throws JsonEncodingException {
        StringBuilder sb2 = null;
        while (true) {
            long jO = this.f5324f.o(byteString);
            if (jO == -1) {
                S("Unterminated string");
                throw null;
            }
            okio.a aVar = this.f5325g;
            if (aVar.a(jO) != 92) {
                String strR = aVar.r(jO);
                if (sb2 == null) {
                    aVar.h();
                    return strR;
                }
                sb2.append(strR);
                aVar.h();
                return sb2.toString();
            }
            if (sb2 == null) {
                sb2 = new StringBuilder();
            }
            sb2.append(aVar.r(jO));
            aVar.h();
            sb2.append(e0());
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f5326h = 0;
        this.f5316b[0] = 8;
        this.f5315a = 1;
        okio.a aVar = this.f5325g;
        aVar.getClass();
        try {
            aVar.D(aVar.f15098b);
            this.f5324f.close();
        } catch (EOFException e4) {
            throw new AssertionError(e4);
        }
    }

    public final String d0() {
        long jO = this.f5324f.o(f5323n);
        okio.a aVar = this.f5325g;
        if (jO != -1) {
            return aVar.r(jO);
        }
        aVar.getClass();
        try {
            return aVar.q(aVar.f15098b, j.f15115a);
        } catch (EOFException e4) {
            throw new AssertionError(e4);
        }
    }

    public final char e0() throws JsonEncodingException, EOFException {
        int i10;
        int i11;
        b bVar = this.f5324f;
        if (!bVar.B(1L)) {
            S("Unterminated escape sequence");
            throw null;
        }
        okio.a aVar = this.f5325g;
        byte bH = aVar.h();
        if (bH == 10 || bH == 34 || bH == 39 || bH == 47 || bH == 92) {
            return (char) bH;
        }
        if (bH == 98) {
            return '\b';
        }
        if (bH == 102) {
            return '\f';
        }
        if (bH == 110) {
            return '\n';
        }
        if (bH == 114) {
            return '\r';
        }
        if (bH == 116) {
            return '\t';
        }
        if (bH != 117) {
            S("Invalid escape sequence: \\" + ((char) bH));
            throw null;
        }
        if (!bVar.B(4L)) {
            throw new EOFException("Unterminated escape sequence at path " + q());
        }
        char c4 = 0;
        for (int i12 = 0; i12 < 4; i12++) {
            byte bA = aVar.a(i12);
            char c10 = (char) (c4 << 4);
            if (bA < 48 || bA > 57) {
                if (bA >= 97 && bA <= 102) {
                    i10 = bA - 97;
                } else {
                    if (bA < 65 || bA > 70) {
                        S("\\u".concat(aVar.r(4L)));
                        throw null;
                    }
                    i10 = bA - 65;
                }
                i11 = i10 + 10;
            } else {
                i11 = bA - 48;
            }
            c4 = (char) (i11 + c10);
        }
        aVar.D(4L);
        return c4;
    }

    public final void f0(ByteString byteString) throws JsonEncodingException, EOFException {
        while (true) {
            long jO = this.f5324f.o(byteString);
            if (jO == -1) {
                S("Unterminated string");
                throw null;
            }
            okio.a aVar = this.f5325g;
            byte bA = aVar.a(jO);
            aVar.D(jO + 1);
            if (bA != 92) {
                return;
            } else {
                e0();
            }
        }
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    public final void h() throws JsonEncodingException, EOFException {
        int iX = this.f5326h;
        if (iX == 0) {
            iX = X();
        }
        if (iX != 4) {
            throw new JsonDataException("Expected END_ARRAY but was " + J() + " at path " + q());
        }
        int i10 = this.f5315a - 1;
        this.f5315a = i10;
        int[] iArr = this.d;
        int i11 = i10 - 1;
        iArr[i11] = iArr[i11] + 1;
        this.f5326h = 0;
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    public final void m() throws JsonEncodingException, EOFException {
        int iX = this.f5326h;
        if (iX == 0) {
            iX = X();
        }
        if (iX != 2) {
            throw new JsonDataException("Expected END_OBJECT but was " + J() + " at path " + q());
        }
        int i10 = this.f5315a - 1;
        this.f5315a = i10;
        this.f5317c[i10] = null;
        int[] iArr = this.d;
        int i11 = i10 - 1;
        iArr[i11] = iArr[i11] + 1;
        this.f5326h = 0;
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    public final boolean r() throws JsonEncodingException, EOFException {
        int iX = this.f5326h;
        if (iX == 0) {
            iX = X();
        }
        return (iX == 2 || iX == 4 || iX == 18) ? false : true;
    }

    public final String toString() {
        return "JsonReader(" + this.f5324f + ")";
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    public final boolean u() throws JsonEncodingException, EOFException {
        int iX = this.f5326h;
        if (iX == 0) {
            iX = X();
        }
        if (iX == 5) {
            this.f5326h = 0;
            int[] iArr = this.d;
            int i10 = this.f5315a - 1;
            iArr[i10] = iArr[i10] + 1;
            return true;
        }
        if (iX == 6) {
            this.f5326h = 0;
            int[] iArr2 = this.d;
            int i11 = this.f5315a - 1;
            iArr2[i11] = iArr2[i11] + 1;
            return false;
        }
        throw new JsonDataException("Expected a boolean but was " + J() + " at path " + q());
    }
}
