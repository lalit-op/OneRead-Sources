package com.google.common.base;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.common.base.a f8170a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b f8171b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f8172c;

    public static abstract class a extends AbstractIterator<String> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final CharSequence f8173c;
        public final com.google.common.base.a d;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f8176g;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f8175f = 0;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final boolean f8174e = false;

        public a(j jVar, CharSequence charSequence) {
            this.d = jVar.f8170a;
            this.f8176g = jVar.f8172c;
            this.f8173c = charSequence;
        }

        @Override // com.google.common.base.AbstractIterator
        @CheckForNull
        public final String a() {
            int i10;
            int iA;
            CharSequence charSequence;
            com.google.common.base.a aVar;
            do {
                i10 = this.f8175f;
                while (true) {
                    int i11 = this.f8175f;
                    if (i11 == -1) {
                        this.f8151a = AbstractIterator.State.DONE;
                        return null;
                    }
                    h hVar = (h) this;
                    iA = hVar.f8168h.f8169a.a(i11, hVar.f8173c);
                    charSequence = this.f8173c;
                    if (iA == -1) {
                        iA = charSequence.length();
                        this.f8175f = -1;
                    } else {
                        this.f8175f = iA + 1;
                    }
                    int i12 = this.f8175f;
                    if (i12 == i10) {
                        int i13 = i12 + 1;
                        this.f8175f = i13;
                        if (i13 > charSequence.length()) {
                            this.f8175f = -1;
                        }
                    }
                }
                while (true) {
                    aVar = this.d;
                    if (i10 >= iA || !aVar.b(charSequence.charAt(i10))) {
                        break;
                    }
                    i10++;
                }
                while (iA > i10) {
                    int i14 = iA - 1;
                    if (!aVar.b(charSequence.charAt(i14))) {
                        break;
                    }
                    iA = i14;
                }
                if (!this.f8174e) {
                    break;
                }
            } while (i10 == iA);
            int i15 = this.f8176g;
            if (i15 == 1) {
                iA = charSequence.length();
                this.f8175f = -1;
                while (iA > i10) {
                    int i16 = iA - 1;
                    if (!aVar.b(charSequence.charAt(i16))) {
                        break;
                    }
                    iA = i16;
                }
            } else {
                this.f8176g = i15 - 1;
            }
            return charSequence.subSequence(i10, iA).toString();
        }
    }

    public interface b {
    }

    public j(i iVar) {
        com.google.common.base.a.d dVar = com.google.common.base.a.d.f8157b;
        this.f8171b = iVar;
        this.f8170a = dVar;
        this.f8172c = com.google.android.gms.common.api.a.d.API_PRIORITY_OTHER;
    }

    public final List<String> a(CharSequence charSequence) {
        charSequence.getClass();
        i iVar = (i) this.f8171b;
        iVar.getClass();
        h hVar = new h(iVar, this, charSequence);
        ArrayList arrayList = new ArrayList();
        while (hVar.hasNext()) {
            arrayList.add(hVar.next());
        }
        return Collections.unmodifiableList(arrayList);
    }
}
