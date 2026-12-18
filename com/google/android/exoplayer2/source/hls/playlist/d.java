package com.google.android.exoplayer2.source.hls.playlist;

import android.net.Uri;
import com.google.android.exoplayer2.j0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class d extends x9.c {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final d f6743n = new d("", Collections.emptyList(), Collections.emptyList(), Collections.emptyList(), Collections.emptyList(), Collections.emptyList(), Collections.emptyList(), null, Collections.emptyList(), false, Collections.emptyMap(), Collections.emptyList());
    public final List<Uri> d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List<b> f6744e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final List<a> f6745f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final List<a> f6746g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final List<a> f6747h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final List<a> f6748i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final j0 f6749j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final List<j0> f6750k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Map<String, String> f6751l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final List<com.google.android.exoplayer2.drm.b> f6752m;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Uri f6753a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final j0 f6754b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f6755c;

        public a(Uri uri, j0 j0Var, String str) {
            this.f6753a = uri;
            this.f6754b = j0Var;
            this.f6755c = str;
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Uri f6756a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final j0 f6757b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f6758c;
        public final String d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final String f6759e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final String f6760f;

        public b(Uri uri, j0 j0Var, String str, String str2, String str3, String str4) {
            this.f6756a = uri;
            this.f6757b = j0Var;
            this.f6758c = str;
            this.d = str2;
            this.f6759e = str3;
            this.f6760f = str4;
        }
    }

    public d(String str, List<String> list, List<b> list2, List<a> list3, List<a> list4, List<a> list5, List<a> list6, j0 j0Var, List<j0> list7, boolean z10, Map<String, String> map, List<com.google.android.exoplayer2.drm.b> list8) {
        super(list, str, z10);
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < list2.size(); i10++) {
            Uri uri = list2.get(i10).f6756a;
            if (!arrayList.contains(uri)) {
                arrayList.add(uri);
            }
        }
        b(list3, arrayList);
        b(list4, arrayList);
        b(list5, arrayList);
        b(list6, arrayList);
        this.d = Collections.unmodifiableList(arrayList);
        this.f6744e = Collections.unmodifiableList(list2);
        this.f6745f = Collections.unmodifiableList(list3);
        this.f6746g = Collections.unmodifiableList(list4);
        this.f6747h = Collections.unmodifiableList(list5);
        this.f6748i = Collections.unmodifiableList(list6);
        this.f6749j = j0Var;
        this.f6750k = list7 != null ? Collections.unmodifiableList(list7) : null;
        this.f6751l = Collections.unmodifiableMap(map);
        this.f6752m = Collections.unmodifiableList(list8);
    }

    public static void b(List list, ArrayList arrayList) {
        for (int i10 = 0; i10 < list.size(); i10++) {
            Uri uri = ((a) list.get(i10)).f6753a;
            if (uri != null && !arrayList.contains(uri)) {
                arrayList.add(uri);
            }
        }
    }

    public static ArrayList c(List list, int i10, List list2) {
        ArrayList arrayList = new ArrayList(list2.size());
        for (int i11 = 0; i11 < list.size(); i11++) {
            Object obj = list.get(i11);
            for (int i12 = 0; i12 < list2.size(); i12++) {
                t9.c cVar = (t9.c) list2.get(i12);
                if (cVar.f16288b == i10 && cVar.f16289c == i11) {
                    arrayList.add(obj);
                    break;
                }
            }
        }
        return arrayList;
    }

    @Override // t9.a
    public final x9.c a(List list) {
        return new d(this.f18742a, this.f18743b, c(this.f6744e, 0, list), Collections.emptyList(), c(this.f6746g, 1, list), c(this.f6747h, 2, list), Collections.emptyList(), this.f6749j, this.f6750k, this.f18744c, this.f6751l, this.f6752m);
    }
}
