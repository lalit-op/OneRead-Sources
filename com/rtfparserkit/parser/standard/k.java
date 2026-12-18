package com.rtfparserkit.parser.standard;

import com.rtfparserkit.rtf.Command;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class k implements cf.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final cf.b f10095a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f10097c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f10096b = 1;
    public final ArrayList d = new ArrayList();

    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f10098a;

        static {
            int[] iArr = new int[ParserEventType.values().length];
            f10098a = iArr;
            try {
                iArr[ParserEventType.GROUP_START_EVENT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f10098a[ParserEventType.GROUP_END_EVENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public k(cf.b bVar) {
        this.f10095a = bVar;
    }

    @Override // cf.b
    public final boolean b() {
        return this.f10097c;
    }

    @Override // cf.b
    public final h c() {
        ArrayList arrayList = this.d;
        return (h) arrayList.get(arrayList.size() - 1);
    }

    @Override // cf.b
    public final void d() {
        ArrayList arrayList = this.d;
        arrayList.remove(arrayList.size() - 1);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0025  */
    /* JADX WARN: Code duplicated, block: B:14:0x002c  */
    /* JADX WARN: Code duplicated, block: B:16:0x003a  */
    /* JADX WARN: Code duplicated, block: B:20:0x0048  */
    /* JADX WARN: Code duplicated, block: B:22:0x0057  */
    /* JADX WARN: Code duplicated, block: B:26:0x0062  */
    /* JADX WARN: Code duplicated, block: B:28:0x0076 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x0079  */
    /* JADX WARN: Code duplicated, block: B:31:0x007c  */
    /* JADX WARN: Code duplicated, block: B:35:0x0086 A[ADDED_TO_REGION, LOOP:2: B:35:0x0086->B:36:0x0088, LOOP_START, PHI: r3
  0x0086: PHI (r3v11 int) = (r3v10 int), (r3v12 int) binds: [B:34:0x0084, B:36:0x0088] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:36:0x0088 A[LOOP:2: B:35:0x0086->B:36:0x0088, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:38:0x0099  */
    /* JADX WARN: Code duplicated, block: B:40:0x00a1 A[LOOP:1: B:23:0x005b->B:40:0x00a1, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:41:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:43:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:48:0x00d6 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:49:0x0042 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:51:0x00ca A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:52:0x00ca A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:53:0x0080 A[EDGE_INSN: B:53:0x0080->B:33:0x0080 BREAK  A[LOOP:1: B:23:0x005b->B:40:0x00a1], SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:41:0x00a4, please report this as an issue */
    @Override // cf.b
    public final void e(h hVar) {
        int i10;
        int i11;
        h hVar2;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        ArrayList arrayList = this.d;
        arrayList.add(hVar);
        int i17 = a.f10098a[hVar.getType().ordinal()];
        if (i17 != 1) {
            if (i17 == 2) {
                i10 = this.f10096b - 1;
            }
            if (this.f10096b == 0) {
                for (i11 = 0; i11 != arrayList.size(); i11++) {
                    hVar2 = (h) arrayList.get(i11);
                    if (hVar2.getType() == ParserEventType.COMMAND_EVENT) {
                        if (((b) hVar2).f10079a == Command.f10125ud) {
                            if (i11 != arrayList.size()) {
                                throw new RuntimeException("UPR command: structure not recognised: unable to locate UD command");
                            }
                            i12 = i11 + 1;
                            if (((h) arrayList.get(i12)).getType() == ParserEventType.GROUP_START_EVENT) {
                                throw new RuntimeException("UPR command: expecting group start, found: " + ((h) arrayList.get(i12)).getType());
                            }
                            i13 = i12 + 1;
                            i14 = i13;
                            i15 = 1;
                            while (i14 != arrayList.size()) {
                                i16 = a.f10098a[((h) arrayList.get(i14)).getType().ordinal()];
                                if (i16 != 1) {
                                    i15++;
                                } else if (i16 == 2) {
                                    i15--;
                                }
                                if (i15 == 0) {
                                    break;
                                } else {
                                    i14++;
                                }
                            }
                            if (i13 != arrayList.size()) {
                                throw new RuntimeException("UPR command: structure not recognised: unable to locate UD group end");
                            }
                            while (i13 <= i14) {
                                this.f10095a.e((h) arrayList.get(i13));
                                i13++;
                            }
                            this.f10097c = true;
                            return;
                        }
                    }
                }
                throw new RuntimeException("UPR command: structure not recognised");
            }
        }
        i10 = this.f10096b + 1;
        this.f10096b = i10;
        if (this.f10096b == 0) {
            while (i11 != arrayList.size()) {
                hVar2 = (h) arrayList.get(i11);
                if (hVar2.getType() == ParserEventType.COMMAND_EVENT) {
                    if (((b) hVar2).f10079a == Command.f10125ud) {
                        if (i11 != arrayList.size()) {
                            throw new RuntimeException("UPR command: structure not recognised: unable to locate UD command");
                        }
                        i12 = i11 + 1;
                        if (((h) arrayList.get(i12)).getType() == ParserEventType.GROUP_START_EVENT) {
                            throw new RuntimeException("UPR command: expecting group start, found: " + ((h) arrayList.get(i12)).getType());
                        }
                        i13 = i12 + 1;
                        i14 = i13;
                        i15 = 1;
                        while (i14 != arrayList.size()) {
                            i16 = a.f10098a[((h) arrayList.get(i14)).getType().ordinal()];
                            if (i16 != 1) {
                                i15++;
                            } else if (i16 == 2) {
                                i15--;
                            }
                            if (i15 == 0) {
                                break;
                                break;
                            }
                            i14++;
                        }
                        if (i13 != arrayList.size()) {
                            throw new RuntimeException("UPR command: structure not recognised: unable to locate UD group end");
                        }
                        while (i13 <= i14) {
                            this.f10095a.e((h) arrayList.get(i13));
                            i13++;
                        }
                        this.f10097c = true;
                        return;
                    }
                }
            }
            throw new RuntimeException("UPR command: structure not recognised");
        }
    }
}
