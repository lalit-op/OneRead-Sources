package z6;

import android.graphics.Bitmap;
import android.util.Log;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.FunctionEval;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class e implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int[] f19788a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a.InterfaceC0242a f19790c;
    public ByteBuffer d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public byte[] f19791e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public short[] f19792f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public byte[] f19793g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public byte[] f19794h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public byte[] f19795i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int[] f19796j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f19797k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public c f19798l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Bitmap f19799m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f19800n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f19801o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f19802p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f19803q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f19804r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public Boolean f19805s;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int[] f19789b = new int[256];
    public Bitmap.Config t = Bitmap.Config.ARGB_8888;

    public e(n7.b bVar, c cVar, ByteBuffer byteBuffer, int i10) {
        this.f19790c = bVar;
        this.f19798l = new c();
        synchronized (this) {
            try {
                if (i10 <= 0) {
                    throw new IllegalArgumentException("Sample size must be >=0, not: " + i10);
                }
                int iHighestOneBit = Integer.highestOneBit(i10);
                this.f19801o = 0;
                this.f19798l = cVar;
                this.f19797k = -1;
                ByteBuffer byteBufferAsReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
                this.d = byteBufferAsReadOnlyBuffer;
                byteBufferAsReadOnlyBuffer.position(0);
                this.d.order(ByteOrder.LITTLE_ENDIAN);
                this.f19800n = false;
                Iterator it = cVar.f19778e.iterator();
                while (it.hasNext()) {
                    if (((b) it.next()).f19770g == 3) {
                        this.f19800n = true;
                        break;
                    }
                }
                this.f19802p = iHighestOneBit;
                int i11 = cVar.f19779f;
                this.f19804r = i11 / iHighestOneBit;
                int i12 = cVar.f19780g;
                this.f19803q = i12 / iHighestOneBit;
                int i13 = i11 * i12;
                d7.b bVar2 = ((n7.b) this.f19790c).f14808b;
                this.f19795i = bVar2 == null ? new byte[i13] : (byte[]) bVar2.c(i13, byte[].class);
                a.InterfaceC0242a interfaceC0242a = this.f19790c;
                int i14 = this.f19804r * this.f19803q;
                d7.b bVar3 = ((n7.b) interfaceC0242a).f14808b;
                this.f19796j = bVar3 == null ? new int[i14] : (int[]) bVar3.c(i14, int[].class);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // z6.a
    public final synchronized Bitmap a() {
        if (this.f19798l.f19777c <= 0 || this.f19797k < 0) {
            if (Log.isLoggable("e", 3)) {
                Log.d("e", "Unable to decode frame, frameCount=" + this.f19798l.f19777c + ", framePointer=" + this.f19797k);
            }
            this.f19801o = 1;
        }
        int i10 = this.f19801o;
        if (i10 != 1 && i10 != 2) {
            this.f19801o = 0;
            if (this.f19791e == null) {
                d7.b bVar = ((n7.b) this.f19790c).f14808b;
                this.f19791e = bVar == null ? new byte[FunctionEval.FunctionID.EXTERNAL_FUNC] : (byte[]) bVar.c(FunctionEval.FunctionID.EXTERNAL_FUNC, byte[].class);
            }
            b bVar2 = (b) this.f19798l.f19778e.get(this.f19797k);
            int i11 = this.f19797k - 1;
            b bVar3 = i11 >= 0 ? (b) this.f19798l.f19778e.get(i11) : null;
            int[] iArr = bVar2.f19774k;
            if (iArr == null) {
                iArr = this.f19798l.f19775a;
            }
            this.f19788a = iArr;
            if (iArr == null) {
                if (Log.isLoggable("e", 3)) {
                    Log.d("e", "No valid color table found for frame #" + this.f19797k);
                }
                this.f19801o = 1;
                return null;
            }
            if (bVar2.f19769f) {
                System.arraycopy(iArr, 0, this.f19789b, 0, iArr.length);
                int[] iArr2 = this.f19789b;
                this.f19788a = iArr2;
                iArr2[bVar2.f19771h] = 0;
                if (bVar2.f19770g == 2 && this.f19797k == 0) {
                    this.f19805s = Boolean.TRUE;
                }
            }
            return i(bVar2, bVar3);
        }
        if (Log.isLoggable("e", 3)) {
            Log.d("e", "Unable to decode frame, status=" + this.f19801o);
        }
        return null;
    }

    @Override // z6.a
    public final void b() {
        this.f19797k = (this.f19797k + 1) % this.f19798l.f19777c;
    }

    @Override // z6.a
    public final int c() {
        return this.f19798l.f19777c;
    }

    @Override // z6.a
    public final void clear() {
        d7.b bVar;
        d7.b bVar2;
        d7.b bVar3;
        this.f19798l = null;
        byte[] bArr = this.f19795i;
        a.InterfaceC0242a interfaceC0242a = this.f19790c;
        if (bArr != null && (bVar3 = ((n7.b) interfaceC0242a).f14808b) != null) {
            bVar3.put(bArr);
        }
        int[] iArr = this.f19796j;
        if (iArr != null && (bVar2 = ((n7.b) interfaceC0242a).f14808b) != null) {
            bVar2.put(iArr);
        }
        Bitmap bitmap = this.f19799m;
        if (bitmap != null) {
            ((n7.b) interfaceC0242a).f14807a.d(bitmap);
        }
        this.f19799m = null;
        this.d = null;
        this.f19805s = null;
        byte[] bArr2 = this.f19791e;
        if (bArr2 == null || (bVar = ((n7.b) interfaceC0242a).f14808b) == null) {
            return;
        }
        bVar.put(bArr2);
    }

    @Override // z6.a
    public final int d() {
        int i10;
        c cVar = this.f19798l;
        int i11 = cVar.f19777c;
        if (i11 <= 0 || (i10 = this.f19797k) < 0) {
            return 0;
        }
        if (i10 < 0 || i10 >= i11) {
            return -1;
        }
        return ((b) cVar.f19778e.get(i10)).f19772i;
    }

    @Override // z6.a
    public final int e() {
        return this.f19797k;
    }

    @Override // z6.a
    public final int f() {
        return (this.f19796j.length * 4) + this.d.limit() + this.f19795i.length;
    }

    public final Bitmap g() {
        Boolean bool = this.f19805s;
        Bitmap bitmapC = ((n7.b) this.f19790c).f14807a.c(this.f19804r, this.f19803q, (bool == null || bool.booleanValue()) ? Bitmap.Config.ARGB_8888 : this.t);
        bitmapC.setHasAlpha(true);
        return bitmapC;
    }

    @Override // z6.a
    public final ByteBuffer getData() {
        return this.d;
    }

    public final void h(Bitmap.Config config) {
        if (config == Bitmap.Config.ARGB_8888 || config == Bitmap.Config.RGB_565) {
            this.t = config;
            return;
        }
        throw new IllegalArgumentException("Unsupported format: " + config + ", must be one of " + Bitmap.Config.ARGB_8888 + " or " + Bitmap.Config.RGB_565);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0048  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v25 */
    /* JADX WARN: Type inference failed for: r5v26 */
    /* JADX WARN: Type inference failed for: r5v27 */
    /* JADX WARN: Type inference failed for: r5v31, types: [short] */
    /* JADX WARN: Type inference failed for: r5v33 */
    public final Bitmap i(b bVar, b bVar2) {
        Boolean bool;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        short s10;
        int i18;
        int i19;
        Bitmap bitmap;
        int i20;
        int[] iArr = this.f19796j;
        a.InterfaceC0242a interfaceC0242a = this.f19790c;
        if (bVar2 == null) {
            Bitmap bitmap2 = this.f19799m;
            if (bitmap2 != null) {
                ((n7.b) interfaceC0242a).f14807a.d(bitmap2);
            }
            this.f19799m = null;
            Arrays.fill(iArr, 0);
        }
        if (bVar2 != null && bVar2.f19770g == 3 && this.f19799m == null) {
            Arrays.fill(iArr, 0);
        }
        if (bVar2 != null && (i19 = bVar2.f19770g) > 0) {
            if (i19 == 2) {
                if (bVar.f19769f) {
                    i20 = 0;
                } else {
                    c cVar = this.f19798l;
                    i20 = cVar.f19784k;
                    if (bVar.f19774k != null && cVar.f19783j == bVar.f19771h) {
                        i20 = 0;
                    }
                }
                int i21 = bVar2.d;
                int i22 = this.f19802p;
                int i23 = i21 / i22;
                int i24 = bVar2.f19766b / i22;
                int i25 = bVar2.f19767c / i22;
                int i26 = bVar2.f19765a / i22;
                int i27 = this.f19804r;
                int i28 = (i24 * i27) + i26;
                int i29 = (i23 * i27) + i28;
                while (i28 < i29) {
                    int i30 = i28 + i25;
                    for (int i31 = i28; i31 < i30; i31++) {
                        iArr[i31] = i20;
                    }
                    i28 += this.f19804r;
                }
            } else if (i19 == 3 && (bitmap = this.f19799m) != null) {
                int i32 = this.f19804r;
                bitmap.getPixels(iArr, 0, i32, 0, 0, i32, this.f19803q);
            }
        }
        this.d.position(bVar.f19773j);
        int i33 = bVar.f19767c * bVar.d;
        byte[] bArr = this.f19795i;
        if (bArr == null || bArr.length < i33) {
            d7.b bVar3 = ((n7.b) interfaceC0242a).f14808b;
            this.f19795i = bVar3 == null ? new byte[i33] : (byte[]) bVar3.c(i33, byte[].class);
        }
        byte[] bArr2 = this.f19795i;
        if (this.f19792f == null) {
            this.f19792f = new short[4096];
        }
        short[] sArr = this.f19792f;
        if (this.f19793g == null) {
            this.f19793g = new byte[4096];
        }
        byte[] bArr3 = this.f19793g;
        if (this.f19794h == null) {
            this.f19794h = new byte[4097];
        }
        byte[] bArr4 = this.f19794h;
        int i34 = this.d.get() & 255;
        int i35 = 1 << i34;
        int i36 = i35 + 1;
        int i37 = i35 + 2;
        int i38 = i34 + 1;
        int i39 = (1 << i38) - 1;
        for (int i40 = 0; i40 < i35; i40++) {
            sArr[i40] = 0;
            bArr3[i40] = (byte) i40;
        }
        byte[] bArr5 = this.f19791e;
        e eVar = this;
        int i41 = i38;
        int i42 = i37;
        int i43 = i39;
        int i44 = 0;
        int i45 = -1;
        int i46 = 0;
        int i47 = 0;
        int i48 = 0;
        int i49 = 0;
        int i50 = 0;
        int i51 = 0;
        int i52 = 0;
        while (true) {
            if (i44 >= i33) {
                iArr = iArr;
                break;
            }
            if (i46 == 0) {
                int i53 = this.d.get() & 255;
                if (i53 > 0) {
                    ByteBuffer byteBuffer = eVar.d;
                    byteBuffer.get(eVar.f19791e, 0, Math.min(i53, byteBuffer.remaining()));
                }
                if (i53 <= 0) {
                    eVar.f19801o = 3;
                    break;
                }
                i46 = i53;
                i47 = 0;
            } else {
                i44 = i44;
                iArr = iArr;
                i45 = i45;
            }
            i49 += (bArr5[i47] & 255) << i48;
            i47++;
            i46--;
            int i54 = i48 + 8;
            int i55 = i42;
            int i56 = i41;
            i44 = i44;
            i45 = i45;
            byte[] bArr6 = bArr5;
            int i57 = i50;
            while (true) {
                if (i54 < i56) {
                    eVar = this;
                    break;
                }
                e eVar2 = eVar;
                int i58 = i49 & i43;
                i49 >>= i56;
                i54 -= i56;
                if (i58 == i35) {
                    i55 = i37;
                    i43 = i39;
                    eVar = eVar2;
                    i56 = i38;
                    i45 = -1;
                } else {
                    if (i58 == i36) {
                        eVar = eVar2;
                        break;
                    }
                    if (i45 == -1) {
                        bArr2[i51] = bArr3[i58];
                        i51++;
                        i44++;
                        i18 = i58;
                    } else {
                        if (i58 >= i55) {
                            bArr4[i52] = (byte) i57;
                            i52++;
                            s10 = i45;
                        } else {
                            s10 = i58;
                        }
                        while (s10 >= i35) {
                            bArr4[i52] = bArr3[s10];
                            i52++;
                            s10 = sArr[s10];
                        }
                        int i59 = bArr3[s10] & 255;
                        byte b10 = (byte) i59;
                        bArr2[i51] = b10;
                        while (true) {
                            i51++;
                            i44++;
                            if (i52 <= 0) {
                                break;
                            }
                            i52--;
                            bArr2[i51] = bArr4[i52];
                        }
                        i18 = i59;
                        if (i55 < 4096) {
                            sArr[i55] = (short) i45;
                            bArr3[i55] = b10;
                            i55++;
                            if ((i55 & i43) == 0 && i55 < 4096) {
                                i56++;
                                i43 += i55;
                            }
                        }
                    }
                    i45 = i58;
                    i57 = i18;
                    i54 = i54;
                    eVar = this;
                }
            }
            i41 = i56;
            bArr5 = bArr6;
            i50 = i57;
            i38 = i38;
            i48 = i54;
            i42 = i55;
            iArr = iArr;
        }
        Arrays.fill(bArr2, i51, i33, (byte) 0);
        if (bVar.f19768e || this.f19802p != 1) {
            int[] iArr2 = this.f19796j;
            int i60 = bVar.d;
            int i61 = this.f19802p;
            int i62 = i60 / i61;
            int i63 = bVar.f19766b / i61;
            int i64 = bVar.f19767c / i61;
            int i65 = bVar.f19765a / i61;
            boolean z10 = this.f19797k == 0;
            int i66 = this.f19804r;
            int i67 = this.f19803q;
            byte[] bArr7 = this.f19795i;
            int[] iArr3 = this.f19788a;
            Boolean bool2 = this.f19805s;
            int i68 = 0;
            int i69 = 0;
            int i70 = 1;
            int i71 = 8;
            while (true) {
                bool = bool2;
                if (i68 >= i62) {
                    break;
                }
                if (bVar.f19768e) {
                    if (i69 >= i62) {
                        int i72 = i70 + 1;
                        i10 = i62;
                        if (i72 == 2) {
                            i70 = i72;
                            i69 = 4;
                        } else if (i72 != 3) {
                            i70 = i72;
                            if (i72 == 4) {
                                i69 = 1;
                                i71 = 2;
                            }
                        } else {
                            i70 = i72;
                            i69 = 2;
                            i71 = 4;
                        }
                    } else {
                        i10 = i62;
                    }
                    i11 = i69 + i71;
                } else {
                    i10 = i62;
                    i11 = i69;
                    i69 = i68;
                }
                int i73 = i69 + i63;
                boolean z11 = i61 == 1;
                if (i73 < i67) {
                    int i74 = i73 * i66;
                    int i75 = i74 + i65;
                    int i76 = i75 + i64;
                    int i77 = i74 + i66;
                    if (i77 < i76) {
                        i76 = i77;
                    }
                    int i78 = i68 * i61 * bVar.f19767c;
                    if (z11) {
                        bool2 = bool;
                        int i79 = i75;
                        while (true) {
                            i12 = i64;
                            if (i79 >= i76) {
                                break;
                            }
                            int i80 = iArr3[bArr7[i78] & 255];
                            if (i80 != 0) {
                                iArr2[i79] = i80;
                            } else if (z10 && bool2 == null) {
                                bool2 = Boolean.TRUE;
                            }
                            i78 += i61;
                            i79++;
                            i64 = i12;
                        }
                    } else {
                        i12 = i64;
                        int i81 = ((i76 - i75) * i61) + i78;
                        bool2 = bool;
                        int i82 = i75;
                        while (i82 < i76) {
                            int i83 = i76;
                            int i84 = bVar.f19767c;
                            int i85 = i65;
                            int i86 = i66;
                            int i87 = i78;
                            int i88 = 0;
                            int i89 = 0;
                            int i90 = 0;
                            int i91 = 0;
                            int i92 = 0;
                            while (true) {
                                if (i87 >= this.f19802p + i78) {
                                    i16 = i67;
                                    break;
                                }
                                byte[] bArr8 = this.f19795i;
                                i16 = i67;
                                if (i87 >= bArr8.length || i87 >= i81) {
                                    break;
                                }
                                int i93 = this.f19788a[bArr8[i87] & 255];
                                if (i93 != 0) {
                                    i88 += (i93 >> 24) & FunctionEval.FunctionID.EXTERNAL_FUNC;
                                    i89 += (i93 >> 16) & FunctionEval.FunctionID.EXTERNAL_FUNC;
                                    i90 += (i93 >> 8) & FunctionEval.FunctionID.EXTERNAL_FUNC;
                                    i91 += i93 & FunctionEval.FunctionID.EXTERNAL_FUNC;
                                    i92++;
                                }
                                i87++;
                                i67 = i16;
                            }
                            int i94 = i84 + i78;
                            for (int i95 = i94; i95 < this.f19802p + i94; i95++) {
                                byte[] bArr9 = this.f19795i;
                                if (i95 >= bArr9.length || i95 >= i81) {
                                    break;
                                }
                                int i96 = this.f19788a[bArr9[i95] & 255];
                                if (i96 != 0) {
                                    i88 += (i96 >> 24) & FunctionEval.FunctionID.EXTERNAL_FUNC;
                                    i89 += (i96 >> 16) & FunctionEval.FunctionID.EXTERNAL_FUNC;
                                    i90 += (i96 >> 8) & FunctionEval.FunctionID.EXTERNAL_FUNC;
                                    i91 += i96 & FunctionEval.FunctionID.EXTERNAL_FUNC;
                                    i92++;
                                }
                            }
                            int i97 = i92 == 0 ? 0 : ((i88 / i92) << 24) | ((i89 / i92) << 16) | ((i90 / i92) << 8) | (i91 / i92);
                            if (i97 != 0) {
                                iArr2[i82] = i97;
                            } else if (z10 && bool2 == null) {
                                bool2 = Boolean.TRUE;
                            }
                            i78 += i61;
                            i82++;
                            i76 = i83;
                            i65 = i85;
                            i66 = i86;
                            i67 = i16;
                        }
                    }
                    i13 = i65;
                    i14 = i66;
                    i15 = i67;
                } else {
                    i12 = i64;
                    i13 = i65;
                    i14 = i66;
                    i15 = i67;
                    bool2 = bool;
                }
                i68++;
                i62 = i10;
                i69 = i11;
                i63 = i63;
                i64 = i12;
                i65 = i13;
                i66 = i14;
                i67 = i15;
            }
            if (this.f19805s == null) {
                this.f19805s = Boolean.valueOf(bool == null ? false : bool.booleanValue());
            }
        } else {
            int[] iArr4 = this.f19796j;
            int i98 = bVar.d;
            int i99 = bVar.f19766b;
            int i100 = bVar.f19767c;
            int i101 = bVar.f19765a;
            boolean z12 = this.f19797k == 0;
            int i102 = this.f19804r;
            byte[] bArr10 = this.f19795i;
            int[] iArr5 = this.f19788a;
            byte b11 = -1;
            for (int i103 = 0; i103 < i98; i103++) {
                int i104 = (i103 + i99) * i102;
                int i105 = i104 + i101;
                int i106 = i105 + i100;
                int i107 = i104 + i102;
                if (i107 < i106) {
                    i106 = i107;
                }
                int i108 = bVar.f19767c * i103;
                while (true) {
                    int i109 = i98;
                    if (i105 < i106) {
                        byte b12 = bArr10[i108];
                        int i110 = i99;
                        int i111 = b12 & 255;
                        if (i111 != b11) {
                            int i112 = iArr5[i111];
                            if (i112 != 0) {
                                iArr4[i105] = i112;
                            } else {
                                b11 = b12;
                            }
                        }
                        i108++;
                        i105++;
                        i98 = i109;
                        i99 = i110;
                    }
                }
            }
            Boolean bool3 = this.f19805s;
            this.f19805s = Boolean.valueOf((bool3 != null && bool3.booleanValue()) || (this.f19805s == null && z12 && b11 != -1));
        }
        if (this.f19800n && ((i17 = bVar.f19770g) == 0 || i17 == 1)) {
            if (this.f19799m == null) {
                this.f19799m = g();
            }
            Bitmap bitmap3 = this.f19799m;
            int i113 = this.f19804r;
            bitmap3.setPixels(iArr, 0, i113, 0, 0, i113, this.f19803q);
        }
        Bitmap bitmapG = g();
        int i114 = this.f19804r;
        bitmapG.setPixels(iArr, 0, i114, 0, 0, i114, this.f19803q);
        return bitmapG;
    }
}
