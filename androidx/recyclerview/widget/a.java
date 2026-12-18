package androidx.recyclerview.widget;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class a implements q.a {
    public final InterfaceC0028a d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final m4.e f4035a = new m4.e(30);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList<b> f4036b = new ArrayList<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList<b> f4037c = new ArrayList<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f4039f = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final q f4038e = new q(this);

    /* JADX INFO: renamed from: androidx.recyclerview.widget.a$a, reason: collision with other inner class name */
    public interface InterfaceC0028a {
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f4040a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f4041b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Object f4042c;
        public int d;

        public b(int i10, Object obj, int i11, int i12) {
            this.f4040a = i10;
            this.f4041b = i11;
            this.d = i12;
            this.f4042c = obj;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || b.class != obj.getClass()) {
                return false;
            }
            b bVar = (b) obj;
            int i10 = this.f4040a;
            if (i10 != bVar.f4040a) {
                return false;
            }
            if (i10 == 8 && Math.abs(this.d - this.f4041b) == 1 && this.d == bVar.f4041b && this.f4041b == bVar.d) {
                return true;
            }
            if (this.d != bVar.d || this.f4041b != bVar.f4041b) {
                return false;
            }
            Object obj2 = this.f4042c;
            Object obj3 = bVar.f4042c;
            if (obj2 != null) {
                if (!obj2.equals(obj3)) {
                    return false;
                }
            } else if (obj3 != null) {
                return false;
            }
            return true;
        }

        public final int hashCode() {
            return (((this.f4040a * 31) + this.f4041b) * 31) + this.d;
        }

        public final String toString() {
            String str;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(Integer.toHexString(System.identityHashCode(this)));
            sb2.append("[");
            int i10 = this.f4040a;
            if (i10 == 1) {
                str = "add";
            } else if (i10 == 2) {
                str = "rm";
            } else if (i10 != 4) {
                str = i10 != 8 ? "??" : "mv";
            } else {
                str = "up";
            }
            sb2.append(str);
            sb2.append(",s:");
            sb2.append(this.f4041b);
            sb2.append("c:");
            sb2.append(this.d);
            sb2.append(",p:");
            sb2.append(this.f4042c);
            sb2.append("]");
            return sb2.toString();
        }
    }

    public a(RecyclerView.f fVar) {
        this.d = fVar;
    }

    public final boolean a(int i10) {
        ArrayList<b> arrayList = this.f4037c;
        int size = arrayList.size();
        for (int i11 = 0; i11 < size; i11++) {
            b bVar = arrayList.get(i11);
            int i12 = bVar.f4040a;
            if (i12 == 8) {
                if (f(bVar.d, i11 + 1) == i10) {
                    return true;
                }
            } else if (i12 == 1) {
                int i13 = bVar.f4041b;
                int i14 = bVar.d + i13;
                while (i13 < i14) {
                    if (f(i13, i11 + 1) == i10) {
                        return true;
                    }
                    i13++;
                }
            } else {
                continue;
            }
        }
        return false;
    }

    public final void b() {
        ArrayList<b> arrayList = this.f4037c;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((RecyclerView.f) this.d).a(arrayList.get(i10));
        }
        l(arrayList);
        this.f4039f = 0;
    }

    public final void c() {
        b();
        ArrayList<b> arrayList = this.f4036b;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            b bVar = arrayList.get(i10);
            int i11 = bVar.f4040a;
            InterfaceC0028a interfaceC0028a = this.d;
            if (i11 == 1) {
                RecyclerView.f fVar = (RecyclerView.f) interfaceC0028a;
                fVar.a(bVar);
                int i12 = bVar.f4041b;
                int i13 = bVar.d;
                RecyclerView recyclerView = RecyclerView.this;
                recyclerView.offsetPositionRecordsForInsert(i12, i13);
                recyclerView.mItemsAddedOrRemoved = true;
            } else if (i11 == 2) {
                RecyclerView.f fVar2 = (RecyclerView.f) interfaceC0028a;
                fVar2.a(bVar);
                int i14 = bVar.f4041b;
                int i15 = bVar.d;
                RecyclerView recyclerView2 = RecyclerView.this;
                recyclerView2.offsetPositionRecordsForRemove(i14, i15, true);
                recyclerView2.mItemsAddedOrRemoved = true;
                recyclerView2.mState.f3934c += i15;
            } else if (i11 == 4) {
                RecyclerView.f fVar3 = (RecyclerView.f) interfaceC0028a;
                fVar3.a(bVar);
                int i16 = bVar.f4041b;
                int i17 = bVar.d;
                Object obj = bVar.f4042c;
                RecyclerView recyclerView3 = RecyclerView.this;
                recyclerView3.viewRangeUpdate(i16, i17, obj);
                recyclerView3.mItemsChanged = true;
            } else if (i11 == 8) {
                RecyclerView.f fVar4 = (RecyclerView.f) interfaceC0028a;
                fVar4.a(bVar);
                int i18 = bVar.f4041b;
                int i19 = bVar.d;
                RecyclerView recyclerView4 = RecyclerView.this;
                recyclerView4.offsetPositionRecordsForMove(i18, i19);
                recyclerView4.mItemsAddedOrRemoved = true;
            }
        }
        l(arrayList);
        this.f4039f = 0;
    }

    public final void d(b bVar) {
        int i10;
        m4.e eVar;
        int i11 = bVar.f4040a;
        if (i11 == 1 || i11 == 8) {
            throw new IllegalArgumentException("should not dispatch add or move for pre layout");
        }
        int iM = m(bVar.f4041b, i11);
        int i12 = bVar.f4041b;
        int i13 = bVar.f4040a;
        if (i13 == 2) {
            i10 = 0;
        } else {
            if (i13 != 4) {
                throw new IllegalArgumentException("op should be remove or update." + bVar);
            }
            i10 = 1;
        }
        int i14 = 1;
        int i15 = 1;
        while (true) {
            int i16 = bVar.d;
            eVar = this.f4035a;
            if (i14 >= i16) {
                break;
            }
            int iM2 = m((i10 * i14) + bVar.f4041b, bVar.f4040a);
            int i17 = bVar.f4040a;
            if (i17 == 2 ? iM2 == iM : i17 == 4 && iM2 == iM + 1) {
                i15++;
            } else {
                b bVarH = h(i17, bVar.f4042c, iM, i15);
                e(bVarH, i12);
                bVarH.f4042c = null;
                eVar.a(bVarH);
                if (bVar.f4040a == 4) {
                    i12 += i15;
                }
                iM = iM2;
                i15 = 1;
            }
            i14++;
        }
        Object obj = bVar.f4042c;
        bVar.f4042c = null;
        eVar.a(bVar);
        if (i15 > 0) {
            b bVarH2 = h(bVar.f4040a, obj, iM, i15);
            e(bVarH2, i12);
            bVarH2.f4042c = null;
            eVar.a(bVarH2);
        }
    }

    public final void e(b bVar, int i10) {
        RecyclerView.f fVar = (RecyclerView.f) this.d;
        fVar.a(bVar);
        int i11 = bVar.f4040a;
        if (i11 == 2) {
            int i12 = bVar.d;
            RecyclerView recyclerView = RecyclerView.this;
            recyclerView.offsetPositionRecordsForRemove(i10, i12, true);
            recyclerView.mItemsAddedOrRemoved = true;
            recyclerView.mState.f3934c += i12;
            return;
        }
        if (i11 != 4) {
            throw new IllegalArgumentException("only remove and update ops can be dispatched in first pass");
        }
        int i13 = bVar.d;
        Object obj = bVar.f4042c;
        RecyclerView recyclerView2 = RecyclerView.this;
        recyclerView2.viewRangeUpdate(i10, i13, obj);
        recyclerView2.mItemsChanged = true;
    }

    public final int f(int i10, int i11) {
        ArrayList<b> arrayList = this.f4037c;
        int size = arrayList.size();
        while (i11 < size) {
            b bVar = arrayList.get(i11);
            int i12 = bVar.f4040a;
            if (i12 == 8) {
                int i13 = bVar.f4041b;
                if (i13 == i10) {
                    i10 = bVar.d;
                } else {
                    if (i13 < i10) {
                        i10--;
                    }
                    if (bVar.d <= i10) {
                        i10++;
                    }
                }
            } else {
                int i14 = bVar.f4041b;
                if (i14 > i10) {
                    continue;
                } else if (i12 == 2) {
                    int i15 = bVar.d;
                    if (i10 < i14 + i15) {
                        return -1;
                    }
                    i10 -= i15;
                } else if (i12 == 1) {
                    i10 += bVar.d;
                }
            }
            i11++;
        }
        return i10;
    }

    public final boolean g() {
        return this.f4036b.size() > 0;
    }

    public final b h(int i10, Object obj, int i11, int i12) {
        b bVar = (b) this.f4035a.b();
        if (bVar == null) {
            return new b(i10, obj, i11, i12);
        }
        bVar.f4040a = i10;
        bVar.f4041b = i11;
        bVar.d = i12;
        bVar.f4042c = obj;
        return bVar;
    }

    public final void i(b bVar) {
        this.f4037c.add(bVar);
        int i10 = bVar.f4040a;
        InterfaceC0028a interfaceC0028a = this.d;
        if (i10 == 1) {
            int i11 = bVar.f4041b;
            int i12 = bVar.d;
            RecyclerView recyclerView = RecyclerView.this;
            recyclerView.offsetPositionRecordsForInsert(i11, i12);
            recyclerView.mItemsAddedOrRemoved = true;
            return;
        }
        if (i10 == 2) {
            int i13 = bVar.f4041b;
            int i14 = bVar.d;
            RecyclerView recyclerView2 = RecyclerView.this;
            recyclerView2.offsetPositionRecordsForRemove(i13, i14, false);
            recyclerView2.mItemsAddedOrRemoved = true;
            return;
        }
        if (i10 == 4) {
            int i15 = bVar.f4041b;
            int i16 = bVar.d;
            Object obj = bVar.f4042c;
            RecyclerView recyclerView3 = RecyclerView.this;
            recyclerView3.viewRangeUpdate(i15, i16, obj);
            recyclerView3.mItemsChanged = true;
            return;
        }
        if (i10 != 8) {
            throw new IllegalArgumentException("Unknown update op type for " + bVar);
        }
        int i17 = bVar.f4041b;
        int i18 = bVar.d;
        RecyclerView recyclerView4 = RecyclerView.this;
        recyclerView4.offsetPositionRecordsForMove(i17, i18);
        recyclerView4.mItemsAddedOrRemoved = true;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0198  */
    /* JADX WARN: Code duplicated, block: B:103:0x019c  */
    /* JADX WARN: Code duplicated, block: B:200:0x00aa A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:201:0x0135 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:204:0x0121 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:205:0x01a1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:214:0x0009 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:218:0x0009 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:0x006c  */
    /* JADX WARN: Code duplicated, block: B:31:0x0071  */
    /* JADX WARN: Code duplicated, block: B:33:0x0076  */
    /* JADX WARN: Code duplicated, block: B:37:0x0090  */
    /* JADX WARN: Code duplicated, block: B:38:0x0094  */
    /* JADX WARN: Code duplicated, block: B:40:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:74:0x0137  */
    /* JADX WARN: Code duplicated, block: B:75:0x0139  */
    /* JADX WARN: Code duplicated, block: B:77:0x013f  */
    /* JADX WARN: Code duplicated, block: B:80:0x014a  */
    /* JADX WARN: Code duplicated, block: B:83:0x0155  */
    /* JADX WARN: Code duplicated, block: B:87:0x0161  */
    /* JADX WARN: Code duplicated, block: B:88:0x0163  */
    /* JADX WARN: Code duplicated, block: B:90:0x0169  */
    /* JADX WARN: Code duplicated, block: B:93:0x0174  */
    /* JADX WARN: Code duplicated, block: B:96:0x017f  */
    /* JADX WARN: Code duplicated, block: B:99:0x018a A[PHI: r5
  0x018a: PHI (r5v27 int) = (r5v21 int), (r5v31 int) binds: [B:98:0x0188, B:85:0x015e] A[DONT_GENERATE, DONT_INLINE]] */
    public final void j() {
        int i10;
        byte b10;
        int i11;
        int i12;
        boolean z10;
        byte b11;
        b bVarH;
        int i13;
        int i14;
        int i15;
        b bVarH2;
        boolean z11;
        boolean z12;
        boolean z13;
        b bVarH3;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        ArrayList<b> arrayList = this.f4036b;
        q qVar = this.f4038e;
        qVar.getClass();
        while (true) {
            int size = arrayList.size() - 1;
            boolean z14 = false;
            while (true) {
                i10 = 8;
                b10 = -1;
                if (size < 0) {
                    size = -1;
                    break;
                }
                if (arrayList.get(size).f4040a != 8) {
                    z14 = true;
                } else if (z14) {
                    break;
                }
                size--;
            }
            i11 = 4;
            i12 = 2;
            if (size == -1) {
                break;
            }
            int i23 = size + 1;
            b bVar = arrayList.get(size);
            b bVar2 = arrayList.get(i23);
            int i24 = bVar2.f4040a;
            if (i24 != 1) {
                q.a aVar = qVar.f4145a;
                if (i24 == 2) {
                    int i25 = bVar.f4041b;
                    int i26 = bVar.d;
                    int i27 = bVar2.f4041b;
                    if (i25 < i26) {
                        if (i27 == i25 && bVar2.d == i26 - i25) {
                            z13 = false;
                            z12 = z13;
                            z11 = true;
                        } else {
                            z11 = false;
                            z12 = false;
                        }
                    } else if (i27 == i26 + 1 && bVar2.d == i25 - i26) {
                        z13 = true;
                        z12 = z13;
                        z11 = true;
                    } else {
                        z11 = false;
                        z12 = true;
                    }
                    if (i26 < i27) {
                        bVar2.f4041b = i27 - 1;
                    } else {
                        int i28 = bVar2.d;
                        if (i26 < i27 + i28) {
                            bVar2.d = i28 - 1;
                            bVar.f4040a = 2;
                            bVar.d = 1;
                            if (bVar2.d == 0) {
                                arrayList.remove(i23);
                                a aVar2 = (a) aVar;
                                aVar2.getClass();
                                bVar2.f4042c = null;
                                aVar2.f4035a.a(bVar2);
                            }
                        }
                    }
                    int i29 = bVar.f4041b;
                    int i30 = bVar2.f4041b;
                    if (i29 <= i30) {
                        bVar2.f4041b = i30 + 1;
                    } else {
                        int i31 = i30 + bVar2.d;
                        if (i29 < i31) {
                            bVarH3 = ((a) aVar).h(2, null, i29 + 1, i31 - i29);
                            bVar2.d = bVar.f4041b - bVar2.f4041b;
                        }
                        if (z11) {
                            arrayList.set(size, bVar2);
                            arrayList.remove(i23);
                            a aVar3 = (a) aVar;
                            aVar3.getClass();
                            bVar.f4042c = null;
                            aVar3.f4035a.a(bVar);
                        } else {
                            if (z12) {
                                if (bVarH3 != null) {
                                    i21 = bVar.f4041b;
                                    if (i21 > bVarH3.f4041b) {
                                        bVar.f4041b = i21 - bVarH3.d;
                                    }
                                    i22 = bVar.d;
                                    if (i22 > bVarH3.f4041b) {
                                        bVar.d = i22 - bVarH3.d;
                                    }
                                }
                                i20 = bVar.f4041b;
                                if (i20 > bVar2.f4041b) {
                                    bVar.f4041b = i20 - bVar2.d;
                                }
                                i17 = bVar.d;
                                if (i17 > bVar2.f4041b) {
                                    bVar.d = i17 - bVar2.d;
                                }
                            } else {
                                if (bVarH3 != null) {
                                    i18 = bVar.f4041b;
                                    if (i18 >= bVarH3.f4041b) {
                                        bVar.f4041b = i18 - bVarH3.d;
                                    }
                                    i19 = bVar.d;
                                    if (i19 >= bVarH3.f4041b) {
                                        bVar.d = i19 - bVarH3.d;
                                    }
                                }
                                i16 = bVar.f4041b;
                                if (i16 >= bVar2.f4041b) {
                                    bVar.f4041b = i16 - bVar2.d;
                                }
                                i17 = bVar.d;
                                if (i17 >= bVar2.f4041b) {
                                    bVar.d = i17 - bVar2.d;
                                }
                            }
                            arrayList.set(size, bVar2);
                            if (bVar.f4041b != bVar.d) {
                                arrayList.set(i23, bVar);
                            } else {
                                arrayList.remove(i23);
                            }
                            if (bVarH3 != null) {
                                arrayList.add(size, bVarH3);
                            }
                        }
                    }
                    bVarH3 = null;
                    if (z11) {
                        arrayList.set(size, bVar2);
                        arrayList.remove(i23);
                        a aVar4 = (a) aVar;
                        aVar4.getClass();
                        bVar.f4042c = null;
                        aVar4.f4035a.a(bVar);
                    } else {
                        if (z12) {
                            if (bVarH3 != null) {
                                i21 = bVar.f4041b;
                                if (i21 > bVarH3.f4041b) {
                                    bVar.f4041b = i21 - bVarH3.d;
                                }
                                i22 = bVar.d;
                                if (i22 > bVarH3.f4041b) {
                                    bVar.d = i22 - bVarH3.d;
                                }
                            }
                            i20 = bVar.f4041b;
                            if (i20 > bVar2.f4041b) {
                                bVar.f4041b = i20 - bVar2.d;
                            }
                            i17 = bVar.d;
                            if (i17 > bVar2.f4041b) {
                                bVar.d = i17 - bVar2.d;
                            }
                        } else {
                            if (bVarH3 != null) {
                                i18 = bVar.f4041b;
                                if (i18 >= bVarH3.f4041b) {
                                    bVar.f4041b = i18 - bVarH3.d;
                                }
                                i19 = bVar.d;
                                if (i19 >= bVarH3.f4041b) {
                                    bVar.d = i19 - bVarH3.d;
                                }
                            }
                            i16 = bVar.f4041b;
                            if (i16 >= bVar2.f4041b) {
                                bVar.f4041b = i16 - bVar2.d;
                            }
                            i17 = bVar.d;
                            if (i17 >= bVar2.f4041b) {
                                bVar.d = i17 - bVar2.d;
                            }
                        }
                        arrayList.set(size, bVar2);
                        if (bVar.f4041b != bVar.d) {
                            arrayList.set(i23, bVar);
                        } else {
                            arrayList.remove(i23);
                        }
                        if (bVarH3 != null) {
                            arrayList.add(size, bVarH3);
                        }
                    }
                } else if (i24 == 4) {
                    int i32 = bVar.d;
                    int i33 = bVar2.f4041b;
                    if (i32 < i33) {
                        bVar2.f4041b = i33 - 1;
                    } else {
                        int i34 = bVar2.d;
                        if (i32 < i33 + i34) {
                            bVar2.d = i34 - 1;
                            bVarH = ((a) aVar).h(4, bVar2.f4042c, bVar.f4041b, 1);
                        }
                        i13 = bVar.f4041b;
                        i14 = bVar2.f4041b;
                        if (i13 <= i14) {
                            bVar2.f4041b = i14 + 1;
                        } else {
                            i15 = i14 + bVar2.d;
                            if (i13 < i15) {
                                int i35 = i15 - i13;
                                bVarH2 = ((a) aVar).h(4, bVar2.f4042c, i13 + 1, i35);
                                bVar2.d -= i35;
                            }
                            arrayList.set(i23, bVar);
                            if (bVar2.d > 0) {
                                arrayList.set(size, bVar2);
                            } else {
                                arrayList.remove(size);
                                a aVar5 = (a) aVar;
                                aVar5.getClass();
                                bVar2.f4042c = null;
                                aVar5.f4035a.a(bVar2);
                            }
                            if (bVarH != null) {
                                arrayList.add(size, bVarH);
                            }
                            if (bVarH2 != null) {
                                arrayList.add(size, bVarH2);
                            }
                        }
                        bVarH2 = null;
                        arrayList.set(i23, bVar);
                        if (bVar2.d > 0) {
                            arrayList.set(size, bVar2);
                        } else {
                            arrayList.remove(size);
                            a aVar6 = (a) aVar;
                            aVar6.getClass();
                            bVar2.f4042c = null;
                            aVar6.f4035a.a(bVar2);
                        }
                        if (bVarH != null) {
                            arrayList.add(size, bVarH);
                        }
                        if (bVarH2 != null) {
                            arrayList.add(size, bVarH2);
                        }
                    }
                    bVarH = null;
                    i13 = bVar.f4041b;
                    i14 = bVar2.f4041b;
                    if (i13 <= i14) {
                        bVar2.f4041b = i14 + 1;
                    } else {
                        i15 = i14 + bVar2.d;
                        if (i13 < i15) {
                            int i36 = i15 - i13;
                            bVarH2 = ((a) aVar).h(4, bVar2.f4042c, i13 + 1, i36);
                            bVar2.d -= i36;
                        }
                        arrayList.set(i23, bVar);
                        if (bVar2.d > 0) {
                            arrayList.set(size, bVar2);
                        } else {
                            arrayList.remove(size);
                            a aVar7 = (a) aVar;
                            aVar7.getClass();
                            bVar2.f4042c = null;
                            aVar7.f4035a.a(bVar2);
                        }
                        if (bVarH != null) {
                            arrayList.add(size, bVarH);
                        }
                        if (bVarH2 != null) {
                            arrayList.add(size, bVarH2);
                        }
                    }
                    bVarH2 = null;
                    arrayList.set(i23, bVar);
                    if (bVar2.d > 0) {
                        arrayList.set(size, bVar2);
                    } else {
                        arrayList.remove(size);
                        a aVar8 = (a) aVar;
                        aVar8.getClass();
                        bVar2.f4042c = null;
                        aVar8.f4035a.a(bVar2);
                    }
                    if (bVarH != null) {
                        arrayList.add(size, bVarH);
                    }
                    if (bVarH2 != null) {
                        arrayList.add(size, bVarH2);
                    }
                }
            } else {
                int i37 = bVar.d;
                int i38 = bVar2.f4041b;
                int i39 = i37 < i38 ? -1 : 0;
                int i40 = bVar.f4041b;
                if (i40 < i38) {
                    i39++;
                }
                if (i38 <= i40) {
                    bVar.f4041b = i40 + bVar2.d;
                }
                int i41 = bVar2.f4041b;
                if (i41 <= i37) {
                    bVar.d = i37 + bVar2.d;
                }
                bVar2.f4041b = i41 + i39;
                arrayList.set(size, bVar2);
                arrayList.set(i23, bVar);
            }
        }
        int size2 = arrayList.size();
        int i42 = 0;
        while (i42 < size2) {
            b bVarH4 = arrayList.get(i42);
            int i43 = bVarH4.f4040a;
            if (i43 != 1) {
                m4.e eVar = this.f4035a;
                InterfaceC0028a interfaceC0028a = this.d;
                if (i43 == i12) {
                    int i44 = bVarH4.f4041b;
                    int i45 = bVarH4.d + i44;
                    int i46 = i44;
                    int i47 = 0;
                    byte b12 = -1;
                    while (i46 < i45) {
                        RecyclerView recyclerView = RecyclerView.this;
                        RecyclerView.d0 d0VarFindViewHolderForPosition = recyclerView.findViewHolderForPosition(i46, true);
                        if (d0VarFindViewHolderForPosition == null || recyclerView.mChildHelper.k(d0VarFindViewHolderForPosition.itemView)) {
                            d0VarFindViewHolderForPosition = null;
                        }
                        if (d0VarFindViewHolderForPosition != null || a(i46)) {
                            if (b12 == 0) {
                                d(h(2, null, i44, i47));
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            b11 = 1;
                        } else {
                            if (b12 == 1) {
                                i(h(2, null, i44, i47));
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            b11 = 0;
                        }
                        if (z10) {
                            i46 -= i47;
                            i45 -= i47;
                            i47 = 1;
                        } else {
                            i47++;
                        }
                        i46++;
                        b12 = b11;
                    }
                    if (i47 != bVarH4.d) {
                        bVarH4.f4042c = null;
                        eVar.a(bVarH4);
                        bVarH4 = h(2, null, i44, i47);
                    }
                    if (b12 == 0) {
                        d(bVarH4);
                    } else {
                        i(bVarH4);
                    }
                } else if (i43 == i11) {
                    int i48 = bVarH4.f4041b;
                    int i49 = bVarH4.d + i48;
                    int i50 = i48;
                    int i51 = 0;
                    while (i48 < i49) {
                        RecyclerView recyclerView2 = RecyclerView.this;
                        RecyclerView.d0 d0VarFindViewHolderForPosition2 = recyclerView2.findViewHolderForPosition(i48, true);
                        if (d0VarFindViewHolderForPosition2 == null || recyclerView2.mChildHelper.k(d0VarFindViewHolderForPosition2.itemView)) {
                            d0VarFindViewHolderForPosition2 = null;
                        }
                        if (d0VarFindViewHolderForPosition2 != null || a(i48)) {
                            if (b10 == 0) {
                                d(h(4, bVarH4.f4042c, i50, i51));
                                i50 = i48;
                                i51 = 0;
                            }
                            b10 = 1;
                        } else {
                            if (b10 == 1) {
                                i(h(4, bVarH4.f4042c, i50, i51));
                                i50 = i48;
                                i51 = 0;
                            }
                            b10 = 0;
                        }
                        i51++;
                        i48++;
                    }
                    if (i51 != bVarH4.d) {
                        Object obj = bVarH4.f4042c;
                        bVarH4.f4042c = null;
                        eVar.a(bVarH4);
                        bVarH4 = h(4, obj, i50, i51);
                    }
                    if (b10 == 0) {
                        d(bVarH4);
                    } else {
                        i(bVarH4);
                    }
                } else if (i43 == i10) {
                    i(bVarH4);
                }
            } else {
                i(bVarH4);
            }
            i42++;
            i10 = 8;
            b10 = -1;
            i11 = 4;
            i12 = 2;
        }
        arrayList.clear();
    }

    public final void k(b bVar) {
        bVar.f4042c = null;
        this.f4035a.a(bVar);
    }

    public final void l(ArrayList arrayList) {
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            k((b) arrayList.get(i10));
        }
        arrayList.clear();
    }

    /* JADX WARN: Code duplicated, block: B:54:0x0099  */
    public final int m(int i10, int i11) {
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        ArrayList<b> arrayList = this.f4037c;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            b bVar = arrayList.get(size);
            int i18 = bVar.f4040a;
            if (i18 == 8) {
                int i19 = bVar.f4041b;
                int i20 = bVar.d;
                if (i19 < i20) {
                    i14 = i19;
                    i13 = i20;
                } else {
                    i13 = i19;
                    i14 = i20;
                }
                if (i10 < i14 || i10 > i13) {
                    if (i10 < i19) {
                        if (i11 == 1) {
                            bVar.f4041b = i19 + 1;
                            i15 = i20 + 1;
                        } else if (i11 == 2) {
                            bVar.f4041b = i19 - 1;
                            i15 = i20 - 1;
                        }
                        bVar.d = i15;
                    }
                } else if (i14 == i19) {
                    if (i11 == 1) {
                        i17 = i20 + 1;
                    } else {
                        if (i11 == 2) {
                            i17 = i20 - 1;
                        }
                        i10++;
                    }
                    bVar.d = i17;
                    i10++;
                } else {
                    if (i11 == 1) {
                        i16 = i19 + 1;
                    } else {
                        if (i11 == 2) {
                            i16 = i19 - 1;
                        }
                        i10--;
                    }
                    bVar.f4041b = i16;
                    i10--;
                }
            } else {
                int i21 = bVar.f4041b;
                if (i21 > i10) {
                    if (i11 == 1) {
                        i12 = i21 + 1;
                    } else if (i11 == 2) {
                        i12 = i21 - 1;
                    }
                    bVar.f4041b = i12;
                } else if (i18 == 1) {
                    i10 -= bVar.d;
                } else if (i18 == 2) {
                    i10 += bVar.d;
                }
            }
        }
        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
            b bVar2 = arrayList.get(size2);
            if (bVar2.f4040a == 8) {
                int i22 = bVar2.d;
                if (i22 == bVar2.f4041b || i22 < 0) {
                    arrayList.remove(size2);
                    k(bVar2);
                }
            } else if (bVar2.d <= 0) {
                arrayList.remove(size2);
                k(bVar2);
            }
        }
        return i10;
    }
}
