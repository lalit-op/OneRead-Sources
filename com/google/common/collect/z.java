package com.google.common.collect;

import java.util.Arrays;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
public final class z<K> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public transient Object[] f8377a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public transient int[] f8378b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public transient int f8379c;
    public transient int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public transient int[] f8380e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public transient long[] f8381f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public transient float f8382g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public transient int f8383h;

    public class a extends Multisets.a<K> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final K f8384a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f8385b;

        public a(int i10) {
            this.f8384a = (K) z.this.f8377a[i10];
            this.f8385b = i10;
        }

        @Override // com.google.common.collect.y.a
        public final int getCount() {
            int i10 = this.f8385b;
            z zVar = z.this;
            K k10 = this.f8384a;
            if (i10 == -1 || i10 >= zVar.f8379c || !com.google.common.base.e.a(k10, zVar.f8377a[i10])) {
                this.f8385b = zVar.d(k10);
            }
            int i11 = this.f8385b;
            if (i11 == -1) {
                return 0;
            }
            return zVar.f8378b[i11];
        }

        @Override // com.google.common.collect.y.a
        public final K getElement() {
            return this.f8384a;
        }
    }

    public z() {
        e(3);
    }

    public z(int i10) {
        e(i10);
    }

    public final void a(int i10) {
        if (i10 > this.f8381f.length) {
            i(i10);
        }
        if (i10 >= this.f8383h) {
            j(Math.max(2, Integer.highestOneBit(i10 - 1) << 1));
        }
    }

    public final int b(@CheckForNull Object obj) {
        int iD = d(obj);
        if (iD == -1) {
            return 0;
        }
        return this.f8378b[iD];
    }

    public final int c(int i10) {
        com.google.common.base.f.e(i10, this.f8379c);
        return this.f8378b[i10];
    }

    public final int d(@CheckForNull Object obj) {
        int iB = l.b(obj);
        int[] iArr = this.f8380e;
        int i10 = iArr[(iArr.length - 1) & iB];
        while (i10 != -1) {
            long j10 = this.f8381f[i10];
            if (((int) (j10 >>> 32)) == iB && com.google.common.base.e.a(obj, this.f8377a[i10])) {
                return i10;
            }
            i10 = (int) j10;
        }
        return -1;
    }

    public final void e(int i10) {
        com.google.common.base.f.c("Initial capacity must be non-negative", i10 >= 0);
        int iMax = Math.max(i10, 2);
        int iHighestOneBit = Integer.highestOneBit(iMax);
        if (iMax > ((int) (((double) 1.0f) * ((double) iHighestOneBit)))) {
            int i11 = iHighestOneBit << 1;
            iHighestOneBit = i11 > 0 ? i11 : 1073741824;
        }
        int[] iArr = new int[iHighestOneBit];
        Arrays.fill(iArr, -1);
        this.f8380e = iArr;
        this.f8382g = 1.0f;
        this.f8377a = new Object[i10];
        this.f8378b = new int[i10];
        long[] jArr = new long[i10];
        Arrays.fill(jArr, -1L);
        this.f8381f = jArr;
        this.f8383h = Math.max(1, (int) (iHighestOneBit * 1.0f));
    }

    public final int f(int i10, Object obj) {
        if (i10 <= 0) {
            throw new IllegalArgumentException(alldocumentreader.office.viewer.filereader.utils.d.a(43, "count must be positive but was: ", i10));
        }
        long[] jArr = this.f8381f;
        Object[] objArr = this.f8377a;
        int[] iArr = this.f8378b;
        int iB = l.b(obj);
        int[] iArr2 = this.f8380e;
        int length = (iArr2.length - 1) & iB;
        int i11 = this.f8379c;
        int i12 = iArr2[length];
        if (i12 == -1) {
            iArr2[length] = i11;
        } else {
            while (true) {
                long j10 = jArr[i12];
                if (((int) (j10 >>> 32)) == iB && com.google.common.base.e.a(obj, objArr[i12])) {
                    int i13 = iArr[i12];
                    iArr[i12] = i10;
                    return i13;
                }
                int i14 = (int) j10;
                if (i14 == -1) {
                    jArr[i12] = ((-4294967296L) & j10) | (((long) i11) & 4294967295L);
                    break;
                }
                i12 = i14;
            }
        }
        int i15 = com.google.android.gms.common.api.a.d.API_PRIORITY_OTHER;
        if (i11 == Integer.MAX_VALUE) {
            throw new IllegalStateException("Cannot contain more than Integer.MAX_VALUE elements!");
        }
        int i16 = i11 + 1;
        int length2 = this.f8381f.length;
        if (i16 > length2) {
            int iMax = Math.max(1, length2 >>> 1) + length2;
            if (iMax >= 0) {
                i15 = iMax;
            }
            if (i15 != length2) {
                i(i15);
            }
        }
        this.f8381f[i11] = (((long) iB) << 32) | 4294967295L;
        this.f8377a[i11] = obj;
        this.f8378b[i11] = i10;
        this.f8379c = i16;
        if (i11 >= this.f8383h) {
            j(this.f8380e.length * 2);
        }
        this.d++;
        return 0;
    }

    public final int g(@CheckForNull Object obj, int i10) {
        long[] jArr;
        long j10;
        int[] iArr = this.f8380e;
        int length = (iArr.length - 1) & i10;
        int i11 = iArr[length];
        if (i11 == -1) {
            return 0;
        }
        int i12 = -1;
        while (true) {
            if (((int) (this.f8381f[i11] >>> 32)) == i10 && com.google.common.base.e.a(obj, this.f8377a[i11])) {
                int[] iArr2 = this.f8378b;
                int i13 = iArr2[i11];
                if (i12 == -1) {
                    this.f8380e[length] = (int) this.f8381f[i11];
                } else {
                    long[] jArr2 = this.f8381f;
                    jArr2[i12] = (((long) ((int) jArr2[i11])) & 4294967295L) | (jArr2[i12] & (-4294967296L));
                }
                int i14 = this.f8379c - 1;
                if (i11 < i14) {
                    Object[] objArr = this.f8377a;
                    objArr[i11] = objArr[i14];
                    iArr2[i11] = iArr2[i14];
                    objArr[i14] = null;
                    iArr2[i14] = 0;
                    long[] jArr3 = this.f8381f;
                    long j11 = jArr3[i14];
                    jArr3[i11] = j11;
                    jArr3[i14] = -1;
                    int[] iArr3 = this.f8380e;
                    int length2 = ((int) (j11 >>> 32)) & (iArr3.length - 1);
                    int i15 = iArr3[length2];
                    if (i15 == i14) {
                        iArr3[length2] = i11;
                    } else {
                        while (true) {
                            jArr = this.f8381f;
                            j10 = jArr[i15];
                            int i16 = (int) j10;
                            if (i16 == i14) {
                                break;
                            }
                            i15 = i16;
                        }
                        jArr[i15] = (((long) i11) & 4294967295L) | (j10 & (-4294967296L));
                    }
                } else {
                    this.f8377a[i11] = null;
                    iArr2[i11] = 0;
                    this.f8381f[i11] = -1;
                }
                this.f8379c--;
                this.d++;
                return i13;
            }
            int i17 = (int) this.f8381f[i11];
            if (i17 == -1) {
                return 0;
            }
            i12 = i11;
            i11 = i17;
        }
    }

    public final int h(int i10) {
        return g(this.f8377a[i10], (int) (this.f8381f[i10] >>> 32));
    }

    public final void i(int i10) {
        this.f8377a = Arrays.copyOf(this.f8377a, i10);
        this.f8378b = Arrays.copyOf(this.f8378b, i10);
        long[] jArr = this.f8381f;
        int length = jArr.length;
        long[] jArrCopyOf = Arrays.copyOf(jArr, i10);
        if (i10 > length) {
            Arrays.fill(jArrCopyOf, length, i10, -1L);
        }
        this.f8381f = jArrCopyOf;
    }

    public final void j(int i10) {
        if (this.f8380e.length >= 1073741824) {
            this.f8383h = com.google.android.gms.common.api.a.d.API_PRIORITY_OTHER;
            return;
        }
        int i11 = ((int) (i10 * this.f8382g)) + 1;
        int[] iArr = new int[i10];
        Arrays.fill(iArr, -1);
        long[] jArr = this.f8381f;
        int i12 = i10 - 1;
        for (int i13 = 0; i13 < this.f8379c; i13++) {
            int i14 = (int) (jArr[i13] >>> 32);
            int i15 = i14 & i12;
            int i16 = iArr[i15];
            iArr[i15] = i13;
            jArr[i13] = (((long) i14) << 32) | (((long) i16) & 4294967295L);
        }
        this.f8383h = i11;
        this.f8380e = iArr;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x000d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:14:? A[LOOP:0: B:6:0x0010->B:14:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0012  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:8:0x0026 -> B:4:0x000d). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:12:0x000d
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public z(com.google.common.collect.z<? extends K> r5) {
        /*
            r4 = this;
            r4.<init>()
            int r0 = r5.f8379c
            r4.e(r0)
            int r0 = r5.f8379c
            r1 = -1
            if (r0 != 0) goto Lf
        Ld:
            r0 = -1
            goto L10
        Lf:
            r0 = 0
        L10:
            if (r0 == r1) goto L29
            int r2 = r5.f8379c
            com.google.common.base.f.e(r0, r2)
            java.lang.Object[] r2 = r5.f8377a
            r2 = r2[r0]
            int r3 = r5.c(r0)
            r4.f(r3, r2)
            int r0 = r0 + 1
            int r2 = r5.f8379c
            if (r0 >= r2) goto Ld
            goto L10
        L29:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.common.collect.z.<init>(com.google.common.collect.z):void");
    }
}
