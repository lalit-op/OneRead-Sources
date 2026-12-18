package com.facebook.ads.redexgen.X;

import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.4I, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C4I {
    public static String[] A01 = {"1CU3iw4Trc3qggngkxP7P26jEGLrLZaR", "qcH7HKgKdAybLTWn0rmK7JyCE0S9C8rn", "oNJ0dA1Zpt4CixMfeWT18n5RxX88Y0E3", "FZ8N3xW3PfzdZjJWrErZ2QIuE13XuJtD", "DvPOKoiXqOiYMgjx6IqCziqOSBLzEcJY", "MpMZeZ7xc490HXAXJonG5r1KTyiIoUHH", "NGMd8PbmdSzgSLgNcWdVjgLa", "jY1Ixh6DMe9BpV8yAbg842YJP45AQ2Eb"};
    public final C4H A00;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 6 out of bounds for length 6
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    private int A00(List<C03433u> list) {
        boolean z10 = false;
        for (int size = list.size() - 1; size >= 0; size--) {
            if (list.get(size).A00 != 8) {
                z10 = true;
            } else if (z10) {
                return size;
            }
        }
        return -1;
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 4 out of bounds for length 4
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public final void A05(List<C03433u> list) {
        while (true) {
            int iA00 = A00(list);
            if (iA00 == -1) {
                return;
            } else {
                A01(list, iA00, iA00 + 1);
            }
        }
    }

    public C4I(C4H c4h) {
        this.A00 = c4h;
    }

    private void A01(List<C03433u> list, int i10, int i11) {
        C03433u c03433u = list.get(i10);
        C03433u nextOp = list.get(i11);
        int i12 = nextOp.A00;
        if (i12 != 1) {
            if (i12 == 2) {
                A03(list, i10, c03433u, i11, nextOp);
                return;
            } else {
                if (i12 == 4) {
                    A04(list, i10, c03433u, i11, nextOp);
                    return;
                }
                return;
            }
        }
        String[] strArr = A01;
        if (strArr[1].charAt(7) == strArr[5].charAt(7)) {
            throw new RuntimeException();
        }
        String[] strArr2 = A01;
        strArr2[0] = "aUQhN9RPINWHdtDS2haQB24BMlUHbr4B";
        strArr2[7] = "XOFwSchhjWWz78nEYYkf12AsjhBhdKRi";
        A02(list, i10, c03433u, i11, nextOp);
    }

    private void A02(List<C03433u> list, int i10, C03433u c03433u, int i11, C03433u c03433u2) {
        int i12 = 0;
        int i13 = c03433u.A01;
        int offset = c03433u2.A02;
        if (i13 < offset) {
            i12 = 0 - 1;
        }
        int i14 = c03433u.A02;
        int offset2 = c03433u2.A02;
        if (i14 < offset2) {
            i12++;
        }
        int i15 = c03433u2.A02;
        int offset3 = c03433u.A02;
        if (i15 <= offset3) {
            int i16 = c03433u.A02;
            int offset4 = c03433u2.A01;
            c03433u.A02 = i16 + offset4;
        }
        int i17 = c03433u2.A02;
        int offset5 = c03433u.A01;
        if (i17 <= offset5) {
            int i18 = c03433u.A01;
            int offset6 = c03433u2.A01;
            c03433u.A01 = i18 + offset6;
        }
        int offset7 = c03433u2.A02;
        c03433u2.A02 = offset7 + i12;
        list.set(i10, c03433u2);
        list.set(i11, c03433u);
    }

    private final void A03(List<C03433u> list, int i10, C03433u c03433u, int i11, C03433u c03433u2) {
        boolean z10;
        C03433u c03433uA9z = null;
        boolean z11 = false;
        if (c03433u.A02 < c03433u.A01) {
            z10 = false;
            if (c03433u2.A02 == c03433u.A02 && c03433u2.A01 == c03433u.A01 - c03433u.A02) {
                z11 = true;
            }
        } else {
            z10 = true;
            if (c03433u2.A02 == c03433u.A01 + 1) {
                int remaining = c03433u2.A01;
                if (remaining == c03433u.A02 - c03433u.A01) {
                    z11 = true;
                }
            }
        }
        if (c03433u.A01 < c03433u2.A02) {
            c03433u2.A02--;
        } else {
            int remaining2 = c03433u.A01;
            if (remaining2 < c03433u2.A02 + c03433u2.A01) {
                c03433u2.A01--;
                c03433u.A00 = 2;
                c03433u.A01 = 1;
                int remaining3 = c03433u2.A01;
                if (A01[6].length() == 11) {
                    throw new RuntimeException();
                }
                String[] strArr = A01;
                strArr[2] = "8AUTweiK2qHuqKAjuAP9RAHRjtqC9cI5";
                strArr[3] = "fxjAamJyQJjVOLb9u9QxKoC9co41mLuZ";
                if (remaining3 == 0) {
                    list.remove(i11);
                    this.A00.ADz(c03433u2);
                    return;
                }
                return;
            }
        }
        if (c03433u.A02 <= c03433u2.A02) {
            c03433u2.A02++;
        } else if (c03433u.A02 < c03433u2.A02 + c03433u2.A01) {
            int remaining4 = (c03433u2.A02 + c03433u2.A01) - c03433u.A02;
            c03433uA9z = this.A00.A9z(2, c03433u.A02 + 1, remaining4, null);
            c03433u2.A01 = c03433u.A02 - c03433u2.A02;
        }
        if (z11) {
            list.set(i10, c03433u2);
            list.remove(i11);
            this.A00.ADz(c03433u);
            return;
        }
        if (z10) {
            if (c03433uA9z != null) {
                if (c03433u.A02 > c03433uA9z.A02) {
                    c03433u.A02 -= c03433uA9z.A01;
                }
                if (c03433u.A01 > c03433uA9z.A02) {
                    c03433u.A01 -= c03433uA9z.A01;
                }
            }
            if (c03433u.A02 > c03433u2.A02) {
                c03433u.A02 -= c03433u2.A01;
            }
            if (c03433u.A01 > c03433u2.A02) {
                c03433u.A01 -= c03433u2.A01;
            }
        } else {
            if (c03433uA9z != null) {
                if (c03433u.A02 >= c03433uA9z.A02) {
                    c03433u.A02 -= c03433uA9z.A01;
                }
                if (c03433u.A01 >= c03433uA9z.A02) {
                    c03433u.A01 -= c03433uA9z.A01;
                }
            }
            if (c03433u.A02 >= c03433u2.A02) {
                c03433u.A02 -= c03433u2.A01;
            }
            if (c03433u.A01 >= c03433u2.A02) {
                c03433u.A01 -= c03433u2.A01;
            }
        }
        list.set(i10, c03433u2);
        String[] strArr2 = A01;
        if (strArr2[1].charAt(7) == strArr2[5].charAt(7)) {
            throw new RuntimeException();
        }
        String[] strArr3 = A01;
        strArr3[1] = "R1vl9Esi4EQuoIO0IEs3BYKA9Bp2yfIo";
        strArr3[5] = "ll7MLLjNdpT1F8Cd0W3dCYnGe1w6KT9M";
        if (c03433u.A02 != c03433u.A01) {
            list.set(i11, c03433u);
        } else {
            list.remove(i11);
        }
        if (c03433uA9z != null) {
            list.add(i10, c03433uA9z);
        }
    }

    private final void A04(List<C03433u> list, int i10, C03433u c03433u, int i11, C03433u c03433u2) {
        C03433u c03433uA9z = null;
        C03433u c03433uA9z2 = null;
        if (c03433u.A01 < c03433u2.A02) {
            c03433u2.A02--;
        } else {
            int remaining = c03433u.A01;
            if (remaining < c03433u2.A02 + c03433u2.A01) {
                c03433u2.A01--;
                c03433uA9z = this.A00.A9z(4, c03433u.A02, 1, c03433u2.A03);
            }
        }
        if (c03433u.A02 <= c03433u2.A02) {
            c03433u2.A02++;
        } else if (c03433u.A02 < c03433u2.A02 + c03433u2.A01) {
            int i12 = (c03433u2.A02 + c03433u2.A01) - c03433u.A02;
            c03433uA9z2 = this.A00.A9z(4, c03433u.A02 + 1, i12, c03433u2.A03);
            c03433u2.A01 -= i12;
        }
        list.set(i11, c03433u);
        if (c03433u2.A01 > 0) {
            list.set(i10, c03433u2);
        } else {
            list.remove(i10);
            this.A00.ADz(c03433u2);
        }
        if (c03433uA9z != null) {
            list.add(i10, c03433uA9z);
        }
        if (c03433uA9z2 != null) {
            list.add(i10, c03433uA9z2);
        }
    }
}
