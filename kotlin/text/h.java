package kotlin.text;

/* JADX INFO: loaded from: classes2.dex */
public class h extends g {
    /* JADX WARN: Code duplicated, block: B:26:0x004d  */
    /* JADX WARN: Code duplicated, block: B:29:0x0058  */
    /* JADX WARN: Code duplicated, block: B:31:0x005c  */
    /* JADX WARN: Code duplicated, block: B:33:0x0060  */
    /* JADX WARN: Code duplicated, block: B:36:0x0068 A[PHI: r12
  0x0068: PHI (r12v2 long) = (r12v1 long), (r12v4 long) binds: [B:30:0x005a, B:34:0x0065] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:39:0x0074 A[LOOP:0: B:25:0x004b->B:39:0x0074, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:41:0x007a  */
    /* JADX WARN: Code duplicated, block: B:42:0x007f  */
    /* JADX WARN: Code duplicated, block: B:46:0x0072 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:47:0x0072 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:48:0x0072 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:50:0x0072 A[SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x003a, code lost:
    
        if (r3 == '+') goto L23;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Long V(java.lang.String r18) {
        /*
            r0 = r18
            ph.c r1 = new ph.c
            r2 = 2
            r3 = 36
            r1.<init>(r2, r3)
            r4 = 10
            boolean r1 = r1.a(r4)
            if (r1 == 0) goto L85
            int r1 = r18.length()
            if (r1 != 0) goto L19
            goto L72
        L19:
            r2 = 0
            char r3 = r0.charAt(r2)
            r5 = 1
            r6 = 48
            if (r3 >= r6) goto L25
            r6 = -1
            goto L2a
        L25:
            if (r3 != r6) goto L29
            r6 = 0
            goto L2a
        L29:
            r6 = 1
        L2a:
            if (r6 >= 0) goto L3d
            if (r1 != r5) goto L2f
            goto L72
        L2f:
            r6 = 45
            if (r3 != r6) goto L38
            r2 = -9223372036854775808
            r6 = r2
            r2 = 1
            goto L43
        L38:
            r6 = 43
            if (r3 != r6) goto L72
            goto L3e
        L3d:
            r5 = 0
        L3e:
            r6 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
        L43:
            r8 = -256204778801521550(0xfc71c71c71c71c72, double:-2.772000429909333E291)
            r10 = 0
            r12 = r8
        L4b:
            if (r5 >= r1) goto L78
            char r3 = r0.charAt(r5)
            int r3 = java.lang.Character.digit(r3, r4)
            if (r3 >= 0) goto L58
            goto L72
        L58:
            int r14 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r14 >= 0) goto L68
            int r14 = (r12 > r8 ? 1 : (r12 == r8 ? 0 : -1))
            if (r14 != 0) goto L72
            long r12 = (long) r4
            long r12 = r6 / r12
            int r14 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r14 >= 0) goto L68
            goto L72
        L68:
            long r14 = (long) r4
            long r10 = r10 * r14
            long r14 = (long) r3
            long r16 = r6 + r14
            int r3 = (r10 > r16 ? 1 : (r10 == r16 ? 0 : -1))
            if (r3 >= 0) goto L74
        L72:
            r0 = 0
            goto L84
        L74:
            long r10 = r10 - r14
            int r5 = r5 + 1
            goto L4b
        L78:
            if (r2 == 0) goto L7f
            java.lang.Long r0 = java.lang.Long.valueOf(r10)
            goto L84
        L7f:
            long r0 = -r10
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
        L84:
            return r0
        L85:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r4 = "radix 10 was not in valid range "
            r1.<init>(r4)
            ph.c r4 = new ph.c
            r4.<init>(r2, r3)
            r1.append(r4)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.text.h.V(java.lang.String):java.lang.Long");
    }
}
