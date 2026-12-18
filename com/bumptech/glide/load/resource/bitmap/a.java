package com.bumptech.glide.load.resource.bitmap;

import a.m;
import a7.e;
import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.ColorSpace;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.os.Build;
import android.os.SystemClock;
import android.util.DisplayMetrics;
import android.util.Log;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import com.bumptech.glide.load.DecodeFormat;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.PreferredColorSpace;
import j7.l;
import j7.r;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Collections;
import java.util.EnumSet;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.locks.Lock;
import w7.f;
import w7.j;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a7.d<DecodeFormat> f5570f = a7.d.a(DecodeFormat.DEFAULT, "com.bumptech.glide.load.resource.bitmap.Downsampler.DecodeFormat");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final a7.d<PreferredColorSpace> f5571g = a7.d.a(PreferredColorSpace.SRGB, "com.bumptech.glide.load.resource.bitmap.Downsampler.PreferredColorSpace");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final a7.d<Boolean> f5572h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final a7.d<Boolean> f5573i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final Set<String> f5574j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final C0051a f5575k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final ArrayDeque f5576l;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d7.c f5577a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final DisplayMetrics f5578b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d7.b f5579c;
    public final List<ImageHeaderParser> d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final l f5580e;

    /* JADX INFO: renamed from: com.bumptech.glide.load.resource.bitmap.a$a, reason: collision with other inner class name */
    public class C0051a implements b {
        @Override // com.bumptech.glide.load.resource.bitmap.a.b
        public final void a(Bitmap bitmap, d7.c cVar) {
        }

        @Override // com.bumptech.glide.load.resource.bitmap.a.b
        public final void b() {
        }
    }

    public interface b {
        void a(Bitmap bitmap, d7.c cVar);

        void b();
    }

    static {
        DownsampleStrategy.e eVar = DownsampleStrategy.f5553a;
        Boolean bool = Boolean.FALSE;
        f5572h = a7.d.a(bool, "com.bumptech.glide.load.resource.bitmap.Downsampler.FixBitmapSize");
        f5573i = a7.d.a(bool, "com.bumptech.glide.load.resource.bitmap.Downsampler.AllowHardwareDecode");
        f5574j = Collections.unmodifiableSet(new HashSet(Arrays.asList("image/vnd.wap.wbmp", "image/x-ico")));
        f5575k = new C0051a();
        Collections.unmodifiableSet(EnumSet.of(ImageHeaderParser.ImageType.JPEG, ImageHeaderParser.ImageType.PNG_A, ImageHeaderParser.ImageType.PNG));
        char[] cArr = j.f17576a;
        f5576l = new ArrayDeque(0);
    }

    public a(List<ImageHeaderParser> list, DisplayMetrics displayMetrics, d7.c cVar, d7.b bVar) {
        if (l.f12902j == null) {
            synchronized (l.class) {
                if (l.f12902j == null) {
                    l.f12902j = new l();
                }
            }
        }
        this.f5580e = l.f12902j;
        this.d = list;
        m.q(displayMetrics);
        this.f5578b = displayMetrics;
        m.q(cVar);
        this.f5577a = cVar;
        m.q(bVar);
        this.f5579c = bVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:?, code lost:
    
        throw r1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static android.graphics.Bitmap c(com.bumptech.glide.load.resource.bitmap.b r5, android.graphics.BitmapFactory.Options r6, com.bumptech.glide.load.resource.bitmap.a.b r7, d7.c r8) {
        /*
            java.lang.String r0 = "Downsampler"
            boolean r1 = r6.inJustDecodeBounds
            if (r1 != 0) goto Lc
            r7.b()
            r5.c()
        Lc:
            int r1 = r6.outWidth
            int r2 = r6.outHeight
            java.lang.String r3 = r6.outMimeType
            java.util.concurrent.locks.Lock r4 = j7.r.f12918b
            r4.lock()
            android.graphics.Bitmap r5 = r5.b(r6)     // Catch: java.lang.Throwable -> L1f java.lang.IllegalArgumentException -> L21
            r4.unlock()
            return r5
        L1f:
            r5 = move-exception
            goto L48
        L21:
            r4 = move-exception
            java.io.IOException r1 = e(r4, r1, r2, r3, r6)     // Catch: java.lang.Throwable -> L1f
            r2 = 3
            boolean r2 = android.util.Log.isLoggable(r0, r2)     // Catch: java.lang.Throwable -> L1f
            if (r2 == 0) goto L32
            java.lang.String r2 = "Failed to decode with inBitmap, trying again without Bitmap re-use"
            android.util.Log.d(r0, r2, r1)     // Catch: java.lang.Throwable -> L1f
        L32:
            android.graphics.Bitmap r0 = r6.inBitmap     // Catch: java.lang.Throwable -> L1f
            if (r0 == 0) goto L47
            r8.d(r0)     // Catch: java.lang.Throwable -> L1f java.io.IOException -> L46
            r0 = 0
            r6.inBitmap = r0     // Catch: java.lang.Throwable -> L1f java.io.IOException -> L46
            android.graphics.Bitmap r5 = c(r5, r6, r7, r8)     // Catch: java.lang.Throwable -> L1f java.io.IOException -> L46
            java.util.concurrent.locks.Lock r6 = j7.r.f12918b
            r6.unlock()
            return r5
        L46:
            throw r1     // Catch: java.lang.Throwable -> L1f
        L47:
            throw r1     // Catch: java.lang.Throwable -> L1f
        L48:
            java.util.concurrent.locks.Lock r6 = j7.r.f12918b
            r6.unlock()
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.resource.bitmap.a.c(com.bumptech.glide.load.resource.bitmap.b, android.graphics.BitmapFactory$Options, com.bumptech.glide.load.resource.bitmap.a$b, d7.c):android.graphics.Bitmap");
    }

    @TargetApi(19)
    public static String d(Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        return "[" + bitmap.getWidth() + "x" + bitmap.getHeight() + "] " + bitmap.getConfig() + (" (" + bitmap.getAllocationByteCount() + ")");
    }

    public static IOException e(IllegalArgumentException illegalArgumentException, int i10, int i11, String str, BitmapFactory.Options options) {
        StringBuilder sbJ = a.a.j("Exception decoding bitmap, outWidth: ", i10, ", outHeight: ", i11, ", outMimeType: ");
        sbJ.append(str);
        sbJ.append(", inBitmap: ");
        sbJ.append(d(options.inBitmap));
        return new IOException(sbJ.toString(), illegalArgumentException);
    }

    public static void f(BitmapFactory.Options options) {
        g(options);
        ArrayDeque arrayDeque = f5576l;
        synchronized (arrayDeque) {
            arrayDeque.offer(options);
        }
    }

    public static void g(BitmapFactory.Options options) {
        options.inTempStorage = null;
        options.inDither = false;
        options.inScaled = false;
        options.inSampleSize = 1;
        options.inPreferredConfig = null;
        options.inJustDecodeBounds = false;
        options.inDensity = 0;
        options.inTargetDensity = 0;
        if (Build.VERSION.SDK_INT >= 26) {
            options.inPreferredColorSpace = null;
            options.outColorSpace = null;
            options.outConfig = null;
        }
        options.outWidth = 0;
        options.outHeight = 0;
        options.outMimeType = null;
        options.inBitmap = null;
        options.inMutable = true;
    }

    public final j7.d a(com.bumptech.glide.load.resource.bitmap.b bVar, int i10, int i11, e eVar, b bVar2) {
        BitmapFactory.Options options;
        BitmapFactory.Options options2;
        byte[] bArr = (byte[]) this.f5579c.c(65536, byte[].class);
        synchronized (a.class) {
            ArrayDeque arrayDeque = f5576l;
            synchronized (arrayDeque) {
                options = (BitmapFactory.Options) arrayDeque.poll();
            }
            if (options == null) {
                options = new BitmapFactory.Options();
                g(options);
            }
            options2 = options;
        }
        options2.inTempStorage = bArr;
        DecodeFormat decodeFormat = (DecodeFormat) eVar.c(f5570f);
        PreferredColorSpace preferredColorSpace = (PreferredColorSpace) eVar.c(f5571g);
        DownsampleStrategy downsampleStrategy = (DownsampleStrategy) eVar.c(DownsampleStrategy.d);
        boolean zBooleanValue = ((Boolean) eVar.c(f5572h)).booleanValue();
        a7.d<Boolean> dVar = f5573i;
        try {
            return j7.d.a(b(bVar, options2, downsampleStrategy, decodeFormat, preferredColorSpace, eVar.c(dVar) != null && ((Boolean) eVar.c(dVar)).booleanValue(), i10, i11, zBooleanValue, bVar2), this.f5577a);
        } finally {
            f(options2);
            this.f5579c.put(bArr);
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x018c  */
    /* JADX WARN: Code duplicated, block: B:106:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:107:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:110:0x01db  */
    /* JADX WARN: Code duplicated, block: B:111:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:114:0x01ee A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:117:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:119:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:120:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:123:0x0209  */
    /* JADX WARN: Code duplicated, block: B:124:0x0270  */
    /* JADX WARN: Code duplicated, block: B:79:0x0129  */
    /* JADX WARN: Code duplicated, block: B:81:0x0142  */
    /* JADX WARN: Code duplicated, block: B:82:0x0145  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final Bitmap b(com.bumptech.glide.load.resource.bitmap.b bVar, BitmapFactory.Options options, DownsampleStrategy downsampleStrategy, DecodeFormat decodeFormat, PreferredColorSpace preferredColorSpace, boolean z10, int i10, int i11, boolean z11, b bVar2) {
        int i12;
        boolean z12;
        int i13;
        int i14;
        int i15;
        String str;
        int i16;
        String str2;
        int i17;
        int i18;
        String str3;
        String str4;
        String str5;
        boolean zHasAlpha;
        int iRound;
        int iRound2;
        String str6;
        int i19;
        boolean z13;
        Bitmap bitmap;
        Bitmap.Config config;
        int i20;
        int i21;
        int iMax;
        int iFloor;
        int iFloor2;
        int i22;
        int i23;
        double dB;
        double d;
        int i24;
        int i25;
        double d10;
        int i26;
        boolean z14;
        int i27;
        int i28 = f.f17566b;
        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        options.inJustDecodeBounds = true;
        d7.c cVar = this.f5577a;
        c(bVar, options, bVar2, cVar);
        options.inJustDecodeBounds = false;
        int i29 = options.outWidth;
        int i30 = options.outHeight;
        String str7 = options.outMimeType;
        boolean z15 = (i29 == -1 || i30 == -1) ? false : z10;
        int iA = bVar.a();
        switch (iA) {
            case 3:
            case 4:
                i12 = ShapeTypes.MATH_EQUAL;
                break;
            case 5:
            case 6:
                i12 = 90;
                break;
            case 7:
            case 8:
                i12 = 270;
                break;
            default:
                i12 = 0;
                break;
        }
        switch (iA) {
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
                z12 = true;
                break;
            default:
                z12 = false;
                break;
        }
        if (i10 == Integer.MIN_VALUE) {
            i13 = i12 == 90 || i12 == 270 ? i30 : i29;
        } else {
            i13 = i10;
        }
        if (i11 == Integer.MIN_VALUE) {
            i14 = i12 == 90 || i12 == 270 ? i29 : i30;
        } else {
            i14 = i11;
        }
        ImageHeaderParser.ImageType imageTypeD = bVar.d();
        boolean z16 = z12;
        boolean z17 = z15;
        if (i29 <= 0 || i30 <= 0) {
            i15 = i29;
            str = "Downsampler";
            i16 = i14;
            str2 = "x";
            i17 = i30;
            i18 = i13;
            str3 = ", density: ";
            str4 = ", target density: ";
            if (Log.isLoggable(str, 3)) {
                Log.d(str, "Unable to determine dimensions for: " + imageTypeD + " with target [" + i18 + str2 + i16 + "]");
            }
        } else {
            if (i12 == 90 || i12 == 270) {
                i21 = i29;
                i20 = i30;
            } else {
                i20 = i29;
                i21 = i30;
            }
            float fB = downsampleStrategy.b(i20, i21, i13, i14);
            if (fB <= 0.0f) {
                throw new IllegalArgumentException("Cannot scale with factor: " + fB + " from: " + downsampleStrategy + ", source: [" + i29 + "x" + i30 + "], target: [" + i13 + "x" + i14 + "]");
            }
            int i31 = i12;
            DownsampleStrategy.SampleSizeRounding sampleSizeRoundingA = downsampleStrategy.a(i20, i21, i13, i14);
            if (sampleSizeRoundingA == null) {
                throw new IllegalArgumentException("Cannot round with null rounding");
            }
            float f10 = i20;
            float f11 = i21;
            i18 = i13;
            int i32 = i20 / ((int) (((double) (fB * f10)) + 0.5d));
            int i33 = i21 / ((int) (((double) (fB * f11)) + 0.5d));
            DownsampleStrategy.SampleSizeRounding sampleSizeRounding = DownsampleStrategy.SampleSizeRounding.MEMORY;
            int iMax2 = sampleSizeRoundingA == sampleSizeRounding ? Math.max(i32, i33) : Math.min(i32, i33);
            int i34 = Build.VERSION.SDK_INT;
            if (i34 <= 23) {
                i16 = i14;
                if (f5574j.contains(options.outMimeType)) {
                    iMax = 1;
                }
                options.inSampleSize = iMax;
                if (imageTypeD == ImageHeaderParser.ImageType.JPEG) {
                    float fMin = Math.min(iMax, 8);
                    iFloor = (int) Math.ceil(f10 / fMin);
                    iFloor2 = (int) Math.ceil(f11 / fMin);
                    i27 = iMax / 8;
                    if (i27 > 0) {
                        iFloor /= i27;
                        iFloor2 /= i27;
                    }
                } else {
                    if (imageTypeD != ImageHeaderParser.ImageType.PNG || imageTypeD == ImageHeaderParser.ImageType.PNG_A) {
                        float f12 = iMax;
                        iFloor = (int) Math.floor(f10 / f12);
                        iFloor2 = (int) Math.floor(f11 / f12);
                    } else if (imageTypeD == ImageHeaderParser.ImageType.WEBP || imageTypeD == ImageHeaderParser.ImageType.WEBP_A) {
                        if (i34 >= 24) {
                            float f13 = iMax;
                            iFloor = Math.round(f10 / f13);
                            iFloor2 = Math.round(f11 / f13);
                        } else {
                            float f14 = iMax;
                            iFloor = (int) Math.floor(f10 / f14);
                            iFloor2 = (int) Math.floor(f11 / f14);
                        }
                    } else if (i20 % iMax == 0 && i21 % iMax == 0) {
                        int i35 = i21 / iMax;
                        iFloor = i20 / iMax;
                        iFloor2 = i35;
                    } else {
                        options.inJustDecodeBounds = true;
                        c(bVar, options, bVar2, cVar);
                        options.inJustDecodeBounds = false;
                        i22 = options.outWidth;
                        i23 = options.outHeight;
                    }
                    dB = downsampleStrategy.b(i22, i23, i18, i16);
                    if (dB <= 1.0d) {
                        d = dB;
                    } else {
                        d = 1.0d / dB;
                    }
                    int iRound3 = (int) Math.round(d * 2.147483647E9d);
                    int i36 = (int) ((((double) iRound3) * dB) + 0.5d);
                    i24 = iMax;
                    i25 = i22;
                    options.inTargetDensity = (int) (((dB / ((double) (i36 / iRound3))) * ((double) i36)) + 0.5d);
                    if (dB <= 1.0d) {
                        d10 = dB;
                    } else {
                        d10 = 1.0d / dB;
                    }
                    int iRound4 = (int) Math.round(d10 * 2.147483647E9d);
                    options.inDensity = iRound4;
                    i26 = options.inTargetDensity;
                    if (i26 > 0 || iRound4 <= 0 || i26 == iRound4) {
                        z14 = false;
                    } else {
                        z14 = true;
                    }
                    if (z14) {
                        options.inScaled = true;
                    } else {
                        options.inTargetDensity = 0;
                        options.inDensity = 0;
                    }
                    str = "Downsampler";
                    if (Log.isLoggable(str, 2)) {
                        str2 = "x";
                        i15 = i29;
                        i17 = i30;
                        StringBuilder sbJ = a.a.j("Calculate scaling, source: [", i15, str2, i17, "], degreesToRotate: ");
                        sbJ.append(i31);
                        sbJ.append(", target: [");
                        sbJ.append(i18);
                        sbJ.append(str2);
                        sbJ.append(i16);
                        sbJ.append("], power of two scaled: [");
                        sbJ.append(i25);
                        sbJ.append(str2);
                        sbJ.append(i23);
                        sbJ.append("], exact scale factor: ");
                        sbJ.append(fB);
                        sbJ.append(", power of 2 sample size: ");
                        sbJ.append(i24);
                        sbJ.append(", adjusted scale factor: ");
                        sbJ.append(dB);
                        str4 = ", target density: ";
                        sbJ.append(str4);
                        sbJ.append(options.inTargetDensity);
                        str3 = ", density: ";
                        sbJ.append(str3);
                        sbJ.append(options.inDensity);
                        Log.v(str, sbJ.toString());
                    } else {
                        str3 = ", density: ";
                        str4 = ", target density: ";
                        str2 = "x";
                        i15 = i29;
                        i17 = i30;
                    }
                }
                int i37 = iFloor;
                i23 = iFloor2;
                i22 = i37;
                dB = downsampleStrategy.b(i22, i23, i18, i16);
                if (dB <= 1.0d) {
                    d = dB;
                } else {
                    d = 1.0d / dB;
                }
                int iRound5 = (int) Math.round(d * 2.147483647E9d);
                int i38 = (int) ((((double) iRound5) * dB) + 0.5d);
                i24 = iMax;
                i25 = i22;
                options.inTargetDensity = (int) (((dB / ((double) (i38 / iRound5))) * ((double) i38)) + 0.5d);
                if (dB <= 1.0d) {
                    d10 = dB;
                } else {
                    d10 = 1.0d / dB;
                }
                int iRound6 = (int) Math.round(d10 * 2.147483647E9d);
                options.inDensity = iRound6;
                i26 = options.inTargetDensity;
                if (i26 > 0) {
                    z14 = false;
                } else {
                    z14 = false;
                }
                if (z14) {
                    options.inScaled = true;
                } else {
                    options.inTargetDensity = 0;
                    options.inDensity = 0;
                }
                str = "Downsampler";
                if (Log.isLoggable(str, 2)) {
                    str2 = "x";
                    i15 = i29;
                    i17 = i30;
                    StringBuilder sbJ2 = a.a.j("Calculate scaling, source: [", i15, str2, i17, "], degreesToRotate: ");
                    sbJ2.append(i31);
                    sbJ2.append(", target: [");
                    sbJ2.append(i18);
                    sbJ2.append(str2);
                    sbJ2.append(i16);
                    sbJ2.append("], power of two scaled: [");
                    sbJ2.append(i25);
                    sbJ2.append(str2);
                    sbJ2.append(i23);
                    sbJ2.append("], exact scale factor: ");
                    sbJ2.append(fB);
                    sbJ2.append(", power of 2 sample size: ");
                    sbJ2.append(i24);
                    sbJ2.append(", adjusted scale factor: ");
                    sbJ2.append(dB);
                    str4 = ", target density: ";
                    sbJ2.append(str4);
                    sbJ2.append(options.inTargetDensity);
                    str3 = ", density: ";
                    sbJ2.append(str3);
                    sbJ2.append(options.inDensity);
                    Log.v(str, sbJ2.toString());
                } else {
                    str3 = ", density: ";
                    str4 = ", target density: ";
                    str2 = "x";
                    i15 = i29;
                    i17 = i30;
                }
            } else {
                i16 = i14;
            }
            iMax = Math.max(1, Integer.highestOneBit(iMax2));
            if (sampleSizeRoundingA == sampleSizeRounding && iMax < 1.0f / fB) {
                iMax <<= 1;
            }
            options.inSampleSize = iMax;
            if (imageTypeD == ImageHeaderParser.ImageType.JPEG) {
                float fMin2 = Math.min(iMax, 8);
                iFloor = (int) Math.ceil(f10 / fMin2);
                iFloor2 = (int) Math.ceil(f11 / fMin2);
                i27 = iMax / 8;
                if (i27 > 0) {
                    iFloor /= i27;
                    iFloor2 /= i27;
                }
            } else {
                if (imageTypeD != ImageHeaderParser.ImageType.PNG) {
                    float f15 = iMax;
                    iFloor = (int) Math.floor(f10 / f15);
                    iFloor2 = (int) Math.floor(f11 / f15);
                } else {
                    float f16 = iMax;
                    iFloor = (int) Math.floor(f10 / f16);
                    iFloor2 = (int) Math.floor(f11 / f16);
                }
                dB = downsampleStrategy.b(i22, i23, i18, i16);
                if (dB <= 1.0d) {
                    d = dB;
                } else {
                    d = 1.0d / dB;
                }
                int iRound7 = (int) Math.round(d * 2.147483647E9d);
                int i39 = (int) ((((double) iRound7) * dB) + 0.5d);
                i24 = iMax;
                i25 = i22;
                options.inTargetDensity = (int) (((dB / ((double) (i39 / iRound7))) * ((double) i39)) + 0.5d);
                if (dB <= 1.0d) {
                    d10 = dB;
                } else {
                    d10 = 1.0d / dB;
                }
                int iRound8 = (int) Math.round(d10 * 2.147483647E9d);
                options.inDensity = iRound8;
                i26 = options.inTargetDensity;
                if (i26 > 0) {
                    z14 = false;
                } else {
                    z14 = false;
                }
                if (z14) {
                    options.inScaled = true;
                } else {
                    options.inTargetDensity = 0;
                    options.inDensity = 0;
                }
                str = "Downsampler";
                if (Log.isLoggable(str, 2)) {
                    str2 = "x";
                    i15 = i29;
                    i17 = i30;
                    StringBuilder sbJ3 = a.a.j("Calculate scaling, source: [", i15, str2, i17, "], degreesToRotate: ");
                    sbJ3.append(i31);
                    sbJ3.append(", target: [");
                    sbJ3.append(i18);
                    sbJ3.append(str2);
                    sbJ3.append(i16);
                    sbJ3.append("], power of two scaled: [");
                    sbJ3.append(i25);
                    sbJ3.append(str2);
                    sbJ3.append(i23);
                    sbJ3.append("], exact scale factor: ");
                    sbJ3.append(fB);
                    sbJ3.append(", power of 2 sample size: ");
                    sbJ3.append(i24);
                    sbJ3.append(", adjusted scale factor: ");
                    sbJ3.append(dB);
                    str4 = ", target density: ";
                    sbJ3.append(str4);
                    sbJ3.append(options.inTargetDensity);
                    str3 = ", density: ";
                    sbJ3.append(str3);
                    sbJ3.append(options.inDensity);
                    Log.v(str, sbJ3.toString());
                } else {
                    str3 = ", density: ";
                    str4 = ", target density: ";
                    str2 = "x";
                    i15 = i29;
                    i17 = i30;
                }
            }
            int i310 = iFloor;
            i23 = iFloor2;
            i22 = i310;
            dB = downsampleStrategy.b(i22, i23, i18, i16);
            if (dB <= 1.0d) {
                d = dB;
            } else {
                d = 1.0d / dB;
            }
            int iRound9 = (int) Math.round(d * 2.147483647E9d);
            int i311 = (int) ((((double) iRound9) * dB) + 0.5d);
            i24 = iMax;
            i25 = i22;
            options.inTargetDensity = (int) (((dB / ((double) (i311 / iRound9))) * ((double) i311)) + 0.5d);
            if (dB <= 1.0d) {
                d10 = dB;
            } else {
                d10 = 1.0d / dB;
            }
            int iRound10 = (int) Math.round(d10 * 2.147483647E9d);
            options.inDensity = iRound10;
            i26 = options.inTargetDensity;
            if (i26 > 0) {
                z14 = false;
            } else {
                z14 = false;
            }
            if (z14) {
                options.inScaled = true;
            } else {
                options.inTargetDensity = 0;
                options.inDensity = 0;
            }
            str = "Downsampler";
            if (Log.isLoggable(str, 2)) {
                str2 = "x";
                i15 = i29;
                i17 = i30;
                StringBuilder sbJ4 = a.a.j("Calculate scaling, source: [", i15, str2, i17, "], degreesToRotate: ");
                sbJ4.append(i31);
                sbJ4.append(", target: [");
                sbJ4.append(i18);
                sbJ4.append(str2);
                sbJ4.append(i16);
                sbJ4.append("], power of two scaled: [");
                sbJ4.append(i25);
                sbJ4.append(str2);
                sbJ4.append(i23);
                sbJ4.append("], exact scale factor: ");
                sbJ4.append(fB);
                sbJ4.append(", power of 2 sample size: ");
                sbJ4.append(i24);
                sbJ4.append(", adjusted scale factor: ");
                sbJ4.append(dB);
                str4 = ", target density: ";
                sbJ4.append(str4);
                sbJ4.append(options.inTargetDensity);
                str3 = ", density: ";
                sbJ4.append(str3);
                sbJ4.append(options.inDensity);
                Log.v(str, sbJ4.toString());
            } else {
                str3 = ", density: ";
                str4 = ", target density: ";
                str2 = "x";
                i15 = i29;
                i17 = i30;
            }
        }
        boolean zA = this.f5580e.a(i18, i16, z17, z16);
        if (zA) {
            options.inPreferredConfig = Bitmap.Config.HARDWARE;
            options.inMutable = false;
        }
        if (zA) {
            str5 = str3;
        } else {
            str5 = str3;
            if (decodeFormat != DecodeFormat.PREFER_ARGB_8888) {
                try {
                    zHasAlpha = bVar.d().hasAlpha();
                } catch (IOException e4) {
                    if (Log.isLoggable(str, 3)) {
                        Log.d(str, "Cannot determine whether the image has alpha or not from header, format " + decodeFormat, e4);
                    }
                    zHasAlpha = false;
                }
                Bitmap.Config config2 = zHasAlpha ? Bitmap.Config.ARGB_8888 : Bitmap.Config.RGB_565;
                options.inPreferredConfig = config2;
                if (config2 == Bitmap.Config.RGB_565) {
                    options.inDither = true;
                }
            } else {
                options.inPreferredConfig = Bitmap.Config.ARGB_8888;
            }
        }
        int i40 = Build.VERSION.SDK_INT;
        int i41 = options.inSampleSize;
        if (i15 < 0 || i17 < 0 || !z11) {
            int i42 = options.inTargetDensity;
            float f17 = i42 > 0 && (i19 = options.inDensity) > 0 && i42 != i19 ? i42 / options.inDensity : 1.0f;
            float f18 = i41;
            String str8 = str5;
            int iCeil = (int) Math.ceil(i15 / f18);
            int iCeil2 = (int) Math.ceil(i17 / f18);
            iRound = Math.round(iCeil * f17);
            iRound2 = Math.round(iCeil2 * f17);
            if (Log.isLoggable(str, 2)) {
                StringBuilder sbJ5 = a.a.j("Calculated target [", iRound, str2, iRound2, "] for source [");
                sbJ5.append(i15);
                sbJ5.append(str2);
                sbJ5.append(i17);
                sbJ5.append("], sampleSize: ");
                sbJ5.append(i41);
                sbJ5.append(", targetDensity: ");
                sbJ5.append(options.inTargetDensity);
                str6 = str8;
                sbJ5.append(str6);
                sbJ5.append(options.inDensity);
                sbJ5.append(", density multiplier: ");
                sbJ5.append(f17);
                Log.v(str, sbJ5.toString());
            } else {
                str6 = str8;
            }
        } else {
            str6 = str5;
            iRound2 = i16;
            iRound = i18;
        }
        Bitmap bitmap2 = null;
        if (iRound > 0 && iRound2 > 0) {
            if (i40 < 26) {
                config = null;
            } else if (options.inPreferredConfig != Bitmap.Config.HARDWARE) {
                config = options.outConfig;
            }
            if (config == null) {
                config = options.inPreferredConfig;
            }
            options.inBitmap = cVar.c(iRound, iRound2, config);
        }
        if (i40 >= 28) {
            options.inPreferredColorSpace = ColorSpace.get(preferredColorSpace == PreferredColorSpace.DISPLAY_P3 && options.outColorSpace != null && options.outColorSpace.isWideGamut() ? ColorSpace.Named.DISPLAY_P3 : ColorSpace.Named.SRGB);
        } else if (i40 >= 26) {
            options.inPreferredColorSpace = ColorSpace.get(ColorSpace.Named.SRGB);
        }
        Bitmap bitmapC = c(bVar, options, bVar2, cVar);
        bVar2.a(bitmapC, cVar);
        if (Log.isLoggable(str, 2)) {
            Log.v(str, "Decoded " + d(bitmapC) + " from [" + i15 + str2 + i17 + "] " + str7 + " with inBitmap " + d(options.inBitmap) + " for [" + i10 + str2 + i11 + "], sample size: " + options.inSampleSize + str6 + options.inDensity + str4 + options.inTargetDensity + ", thread: " + Thread.currentThread().getName() + ", duration: " + f.a(jElapsedRealtimeNanos));
        }
        if (bitmapC != null) {
            bitmapC.setDensity(this.f5578b.densityDpi);
            switch (iA) {
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                    z13 = true;
                    break;
                default:
                    z13 = false;
                    break;
            }
            if (z13) {
                Matrix matrix = new Matrix();
                switch (iA) {
                    case 2:
                        matrix.setScale(-1.0f, 1.0f);
                        break;
                    case 3:
                        matrix.setRotate(180.0f);
                        break;
                    case 4:
                        matrix.setRotate(180.0f);
                        matrix.postScale(-1.0f, 1.0f);
                        break;
                    case 5:
                        matrix.setRotate(90.0f);
                        matrix.postScale(-1.0f, 1.0f);
                        break;
                    case 6:
                        matrix.setRotate(90.0f);
                        break;
                    case 7:
                        matrix.setRotate(-90.0f);
                        matrix.postScale(-1.0f, 1.0f);
                        break;
                    case 8:
                        matrix.setRotate(-90.0f);
                        break;
                }
                RectF rectF = new RectF(0.0f, 0.0f, bitmapC.getWidth(), bitmapC.getHeight());
                matrix.mapRect(rectF);
                Bitmap bitmapE = cVar.e(Math.round(rectF.width()), Math.round(rectF.height()), bitmapC.getConfig() != null ? bitmapC.getConfig() : Bitmap.Config.ARGB_8888);
                matrix.postTranslate(-rectF.left, -rectF.top);
                bitmapE.setHasAlpha(bitmapC.hasAlpha());
                Lock lock = r.f12918b;
                lock.lock();
                try {
                    Canvas canvas = new Canvas(bitmapE);
                    canvas.drawBitmap(bitmapC, matrix, r.f12917a);
                    canvas.setBitmap(null);
                    lock.unlock();
                    bitmap = bitmapE;
                } catch (Throwable th2) {
                    lock.unlock();
                    throw th2;
                }
            } else {
                bitmap = bitmapC;
            }
            boolean zEquals = bitmapC.equals(bitmap);
            bitmap2 = bitmap;
            if (!zEquals) {
                cVar.d(bitmapC);
                bitmap2 = bitmap;
            }
        }
        return bitmap2;
    }
}
