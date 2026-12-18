package h9;

/* JADX INFO: loaded from: classes.dex */
public final class u extends y8.a {

    public static final class a implements y8.a.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ka.w f12145a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final ka.q f12146b = new ka.q();

        public a(ka.w wVar) {
            this.f12145a = wVar;
        }

        /* JADX WARN: Code duplicated, block: B:48:0x00e2  */
        @Override // y8.a.f
        public final y8.a.e a(y8.i iVar, long j10) {
            int i10;
            int i11;
            int iD;
            long j11;
            long position = iVar.getPosition();
            int iMin = (int) Math.min(20000L, iVar.getLength() - position);
            ka.q qVar = this.f12146b;
            qVar.y(iMin);
            iVar.a(0, iMin, qVar.f13436a);
            int i12 = -1;
            long j12 = -9223372036854775807L;
            int i13 = -1;
            while (true) {
                int i14 = qVar.f13438c;
                int i15 = qVar.f13437b;
                if (i14 - i15 < 4) {
                    return j12 != -9223372036854775807L ? new y8.a.e(-2, j12, position + ((long) i12)) : y8.a.e.d;
                }
                if (u.d(i15, qVar.f13436a) != 442) {
                    qVar.C(1);
                } else {
                    qVar.C(4);
                    long jC = v.c(qVar);
                    if (jC != -9223372036854775807L) {
                        long jB = this.f12145a.b(jC);
                        if (jB > j10) {
                            if (j12 == -9223372036854775807L) {
                                return new y8.a.e(-1, jB, position);
                            }
                            j11 = i13;
                        } else if (100000 + jB > j10) {
                            j11 = qVar.f13437b;
                        } else {
                            i13 = qVar.f13437b;
                            j12 = jB;
                        }
                        return y8.a.e.a(position + j11);
                    }
                    int i16 = qVar.f13438c;
                    if (i16 - qVar.f13437b >= 10) {
                        qVar.C(9);
                        int iR = qVar.r() & 7;
                        if (qVar.f13438c - qVar.f13437b >= iR) {
                            qVar.C(iR);
                            int i17 = qVar.f13438c;
                            int i18 = qVar.f13437b;
                            if (i17 - i18 < 4) {
                                qVar.B(i16);
                                break;
                            }
                            if (u.d(i18, qVar.f13436a) == 443) {
                                qVar.C(4);
                                int iW = qVar.w();
                                if (qVar.f13438c - qVar.f13437b < iW) {
                                    qVar.B(i16);
                                    break;
                                }
                                qVar.C(iW);
                                while (true) {
                                    i10 = qVar.f13438c;
                                    i11 = qVar.f13437b;
                                    if (i10 - i11 < 4 || (iD = u.d(i11, qVar.f13436a)) == 442 || iD == 441 || (iD >>> 8) != 1) {
                                        break;
                                    }
                                    qVar.C(4);
                                    if (qVar.f13438c - qVar.f13437b < 2) {
                                        qVar.B(i16);
                                        break;
                                    }
                                    qVar.B(Math.min(qVar.f13438c, qVar.f13437b + qVar.w()));
                                }
                            } else {
                                while (true) {
                                    i10 = qVar.f13438c;
                                    i11 = qVar.f13437b;
                                    if (i10 - i11 < 4) {
                                        break;
                                    }
                                    break;
                                    qVar.B(Math.min(qVar.f13438c, qVar.f13437b + qVar.w()));
                                }
                            }
                        } else {
                            qVar.B(i16);
                            break;
                        }
                    } else {
                        qVar.B(i16);
                        break;
                    }
                    i12 = qVar.f13437b;
                }
            }
        }

        @Override // y8.a.f
        public final void b() {
            byte[] bArr = ka.z.f13460f;
            ka.q qVar = this.f12146b;
            qVar.getClass();
            qVar.z(bArr.length, bArr);
        }
    }

    public u(ka.w wVar, long j10, long j11) {
        super(new y8.a.b(), new a(wVar), j10, j10 + 1, 0L, j11, 188L, 1000);
    }

    public static int d(int i10, byte[] bArr) {
        return (bArr[i10 + 3] & 255) | ((bArr[i10] & 255) << 24) | ((bArr[i10 + 1] & 255) << 16) | ((bArr[i10 + 2] & 255) << 8);
    }
}
