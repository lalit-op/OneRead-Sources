package v8;

/* JADX INFO: loaded from: classes.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String[] f17062a = {"audio/mpeg-L1", "audio/mpeg-L2", "audio/mpeg"};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int[] f17063b = {44100, 48000, 32000};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int[] f17064c = {32000, 64000, 96000, 128000, 160000, 192000, 224000, 256000, 288000, 320000, 352000, 384000, 416000, 448000};
    public static final int[] d = {32000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 144000, 160000, 176000, 192000, 224000, 256000};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int[] f17065e = {32000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 160000, 192000, 224000, 256000, 320000, 384000};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int[] f17066f = {32000, 40000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 160000, 192000, 224000, 256000, 320000};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int[] f17067g = {8000, 16000, 24000, 32000, 40000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 144000, 160000};

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f17068a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f17069b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f17070c;
        public int d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f17071e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f17072f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f17073g;

        /* JADX WARN: Code duplicated, block: B:29:0x004e  */
        /* JADX WARN: Code duplicated, block: B:30:0x0050 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:31:0x0052  */
        /* JADX WARN: Code duplicated, block: B:32:0x0055  */
        /* JADX WARN: Code duplicated, block: B:34:0x005b A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:36:0x005e  */
        /* JADX WARN: Code duplicated, block: B:39:0x0064 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:40:0x0066  */
        /* JADX WARN: Code duplicated, block: B:41:0x006c  */
        /* JADX WARN: Code duplicated, block: B:43:0x007c  */
        /* JADX WARN: Code duplicated, block: B:45:0x0080 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:46:0x0082  */
        /* JADX WARN: Code duplicated, block: B:47:0x0088  */
        /* JADX WARN: Code duplicated, block: B:50:0x0098  */
        /* JADX WARN: Code duplicated, block: B:52:0x00a1  */
        /* JADX WARN: Code duplicated, block: B:56:0x00b0  */
        /* JADX WARN: Instruction removed from duplicated block: B:43:0x007c, please report this as an issue */
        public final boolean a(int i10) {
            int i11;
            int i12;
            int i13;
            int i14;
            int i15;
            int i16;
            int i17;
            int i18;
            int i19;
            int i20;
            if (!((i10 & (-2097152)) == -2097152) || (i11 = (i10 >>> 19) & 3) == 1 || (i12 = (i10 >>> 17) & 3) == 0 || (i13 = (i10 >>> 12) & 15) == 0 || i13 == 15 || (i14 = (i10 >>> 10) & 3) == 3) {
                return false;
            }
            this.f17068a = i11;
            this.f17069b = n.f17062a[3 - i12];
            int i21 = n.f17063b[i14];
            this.d = i21;
            if (i11 != 2) {
                if (i11 == 0) {
                    i15 = i21 / 4;
                }
                i16 = (i10 >>> 9) & 1;
                i17 = 1152;
                if (i12 != 1) {
                    if (i12 != 2) {
                        if (i12 == 3) {
                            throw new IllegalArgumentException();
                        }
                        i17 = 384;
                    }
                } else if (i11 != 3) {
                    i17 = 576;
                }
                this.f17073g = i17;
                if (i12 == 3) {
                    if (i11 == 3) {
                        if (i12 == 2) {
                            i18 = n.f17065e[i13 - 1];
                        } else {
                            i18 = n.f17066f[i13 - 1];
                        }
                        this.f17072f = i18;
                        i19 = ((i18 * 144) / this.d) + i16;
                    } else {
                        int i22 = n.f17067g[i13 - 1];
                        this.f17072f = i22;
                        this.f17070c = (((i12 == 1 ? 72 : 144) * i22) / this.d) + i16;
                    }
                    this.f17071e = ((i10 >> 6) & 3) == 3 ? 1 : 2;
                    return true;
                }
                if (i11 == 3) {
                    i20 = n.f17064c[i13 - 1];
                } else {
                    i20 = n.d[i13 - 1];
                }
                this.f17072f = i20;
                i19 = (((i20 * 12) / this.d) + i16) * 4;
                this.f17070c = i19;
                this.f17071e = ((i10 >> 6) & 3) == 3 ? 1 : 2;
                return true;
            }
            i15 = i21 / 2;
            this.d = i15;
            i16 = (i10 >>> 9) & 1;
            i17 = 1152;
            if (i12 != 1) {
                if (i12 != 2) {
                    if (i12 == 3) {
                        throw new IllegalArgumentException();
                    }
                    i17 = 384;
                }
            } else if (i11 != 3) {
                i17 = 576;
            }
            this.f17073g = i17;
            if (i12 == 3) {
                if (i11 == 3) {
                    if (i12 == 2) {
                        i18 = n.f17065e[i13 - 1];
                    } else {
                        i18 = n.f17066f[i13 - 1];
                    }
                    this.f17072f = i18;
                    i19 = ((i18 * 144) / this.d) + i16;
                } else {
                    int i23 = n.f17067g[i13 - 1];
                    this.f17072f = i23;
                    this.f17070c = (((i12 == 1 ? 72 : 144) * i23) / this.d) + i16;
                }
                this.f17071e = ((i10 >> 6) & 3) == 3 ? 1 : 2;
                return true;
            }
            if (i11 == 3) {
                i20 = n.f17064c[i13 - 1];
            } else {
                i20 = n.d[i13 - 1];
            }
            this.f17072f = i20;
            i19 = (((i20 * 12) / this.d) + i16) * 4;
            this.f17070c = i19;
            this.f17071e = ((i10 >> 6) & 3) == 3 ? 1 : 2;
            return true;
        }
    }

    public static int a(int i10) {
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        if (!((i10 & (-2097152)) == -2097152) || (i11 = (i10 >>> 19) & 3) == 1 || (i12 = (i10 >>> 17) & 3) == 0 || (i13 = (i10 >>> 12) & 15) == 0 || i13 == 15 || (i14 = (i10 >>> 10) & 3) == 3) {
            return -1;
        }
        int i16 = f17063b[i14];
        if (i11 == 2) {
            i16 /= 2;
        } else if (i11 == 0) {
            i16 /= 4;
        }
        int i17 = (i10 >>> 9) & 1;
        if (i12 == 3) {
            return ((((i11 == 3 ? f17064c[i13 - 1] : d[i13 - 1]) * 12) / i16) + i17) * 4;
        }
        if (i11 == 3) {
            i15 = i12 == 2 ? f17065e[i13 - 1] : f17066f[i13 - 1];
        } else {
            i15 = f17067g[i13 - 1];
        }
        if (i11 == 3) {
            return a.j.d(i15, 144, i16, i17);
        }
        return a.j.d(i12 == 1 ? 72 : 144, i15, i16, i17);
    }

    public static int b(int i10) {
        int i11;
        int i12;
        if (!((i10 & (-2097152)) == -2097152) || (i11 = (i10 >>> 19) & 3) == 1 || (i12 = (i10 >>> 17) & 3) == 0) {
            return -1;
        }
        int i13 = (i10 >>> 12) & 15;
        int i14 = (i10 >>> 10) & 3;
        if (i13 == 0 || i13 == 15 || i14 == 3) {
            return -1;
        }
        if (i12 == 1) {
            return i11 == 3 ? 1152 : 576;
        }
        if (i12 == 2) {
            return 1152;
        }
        if (i12 == 3) {
            return 384;
        }
        throw new IllegalArgumentException();
    }
}
