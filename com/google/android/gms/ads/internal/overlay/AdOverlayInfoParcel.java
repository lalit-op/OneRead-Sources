package com.google.android.gms.ads.internal.overlay;

import a.m;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.internal.ads.zzbar;
import com.google.android.gms.internal.ads.zzbgi;
import com.google.android.gms.internal.ads.zzbgk;
import com.google.android.gms.internal.ads.zzbzg;
import com.google.android.gms.internal.ads.zzcei;
import com.google.android.gms.internal.ads.zzcvb;
import com.google.android.gms.internal.ads.zzdcc;
import com.google.android.gms.internal.ads.zzddt;
import com.google.android.gms.internal.ads.zzdpi;
import com.google.android.gms.internal.ads.zzeaf;
import com.google.android.gms.internal.ads.zzfdk;
import va.i;
import wa.u;
import xa.g;
import xa.j;
import xa.k;
import xa.r;
import ya.h0;

/* JADX INFO: loaded from: classes.dex */
public final class AdOverlayInfoParcel extends nb.a implements ReflectedParcelable {
    public static final Parcelable.Creator<AdOverlayInfoParcel> CREATOR = new j();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g f7033a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final wa.a f7034b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final k f7035c;
    public final zzcei d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final zzbgk f7036e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f7037f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f7038g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f7039h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final r f7040i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f7041j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f7042k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f7043l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final zzbzg f7044m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final String f7045n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final i f7046o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final zzbgi f7047p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final String f7048q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final zzeaf f7049r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final zzdpi f7050s;
    public final zzfdk t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final h0 f7051u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final String f7052v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final String f7053w;
    public final zzcvb x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final zzdcc f7054y;

    public AdOverlayInfoParcel(zzcei zzceiVar, zzbzg zzbzgVar, h0 h0Var, zzeaf zzeafVar, zzdpi zzdpiVar, zzfdk zzfdkVar, String str, String str2) {
        this.f7033a = null;
        this.f7034b = null;
        this.f7035c = null;
        this.d = zzceiVar;
        this.f7047p = null;
        this.f7036e = null;
        this.f7037f = null;
        this.f7038g = false;
        this.f7039h = null;
        this.f7040i = null;
        this.f7041j = 14;
        this.f7042k = 5;
        this.f7043l = null;
        this.f7044m = zzbzgVar;
        this.f7045n = null;
        this.f7046o = null;
        this.f7048q = str;
        this.f7052v = str2;
        this.f7049r = zzeafVar;
        this.f7050s = zzdpiVar;
        this.t = zzfdkVar;
        this.f7051u = h0Var;
        this.f7053w = null;
        this.x = null;
        this.f7054y = null;
    }

    public AdOverlayInfoParcel(zzddt zzddtVar, zzcei zzceiVar, int i10, zzbzg zzbzgVar, String str, i iVar, String str2, String str3, String str4, zzcvb zzcvbVar) {
        this.f7033a = null;
        this.f7034b = null;
        this.f7035c = zzddtVar;
        this.d = zzceiVar;
        this.f7047p = null;
        this.f7036e = null;
        this.f7038g = false;
        if (((Boolean) u.d.f17802c.zzb(zzbar.zzaC)).booleanValue()) {
            this.f7037f = null;
            this.f7039h = null;
        } else {
            this.f7037f = str2;
            this.f7039h = str3;
        }
        this.f7040i = null;
        this.f7041j = i10;
        this.f7042k = 1;
        this.f7043l = null;
        this.f7044m = zzbzgVar;
        this.f7045n = str;
        this.f7046o = iVar;
        this.f7048q = null;
        this.f7052v = null;
        this.f7049r = null;
        this.f7050s = null;
        this.t = null;
        this.f7051u = null;
        this.f7053w = str4;
        this.x = zzcvbVar;
        this.f7054y = null;
    }

    public AdOverlayInfoParcel(wa.a aVar, k kVar, zzbgi zzbgiVar, zzbgk zzbgkVar, r rVar, zzcei zzceiVar, boolean z10, int i10, String str, zzbzg zzbzgVar, zzdcc zzdccVar) {
        this.f7033a = null;
        this.f7034b = aVar;
        this.f7035c = kVar;
        this.d = zzceiVar;
        this.f7047p = zzbgiVar;
        this.f7036e = zzbgkVar;
        this.f7037f = null;
        this.f7038g = z10;
        this.f7039h = null;
        this.f7040i = rVar;
        this.f7041j = i10;
        this.f7042k = 3;
        this.f7043l = str;
        this.f7044m = zzbzgVar;
        this.f7045n = null;
        this.f7046o = null;
        this.f7048q = null;
        this.f7052v = null;
        this.f7049r = null;
        this.f7050s = null;
        this.t = null;
        this.f7051u = null;
        this.f7053w = null;
        this.x = null;
        this.f7054y = zzdccVar;
    }

    public AdOverlayInfoParcel(wa.a aVar, k kVar, zzbgi zzbgiVar, zzbgk zzbgkVar, r rVar, zzcei zzceiVar, boolean z10, int i10, String str, String str2, zzbzg zzbzgVar, zzdcc zzdccVar) {
        this.f7033a = null;
        this.f7034b = aVar;
        this.f7035c = kVar;
        this.d = zzceiVar;
        this.f7047p = zzbgiVar;
        this.f7036e = zzbgkVar;
        this.f7037f = str2;
        this.f7038g = z10;
        this.f7039h = str;
        this.f7040i = rVar;
        this.f7041j = i10;
        this.f7042k = 3;
        this.f7043l = null;
        this.f7044m = zzbzgVar;
        this.f7045n = null;
        this.f7046o = null;
        this.f7048q = null;
        this.f7052v = null;
        this.f7049r = null;
        this.f7050s = null;
        this.t = null;
        this.f7051u = null;
        this.f7053w = null;
        this.x = null;
        this.f7054y = zzdccVar;
    }

    public AdOverlayInfoParcel(wa.a aVar, k kVar, r rVar, zzcei zzceiVar, boolean z10, int i10, zzbzg zzbzgVar, zzdcc zzdccVar) {
        this.f7033a = null;
        this.f7034b = aVar;
        this.f7035c = kVar;
        this.d = zzceiVar;
        this.f7047p = null;
        this.f7036e = null;
        this.f7037f = null;
        this.f7038g = z10;
        this.f7039h = null;
        this.f7040i = rVar;
        this.f7041j = i10;
        this.f7042k = 2;
        this.f7043l = null;
        this.f7044m = zzbzgVar;
        this.f7045n = null;
        this.f7046o = null;
        this.f7048q = null;
        this.f7052v = null;
        this.f7049r = null;
        this.f7050s = null;
        this.t = null;
        this.f7051u = null;
        this.f7053w = null;
        this.x = null;
        this.f7054y = zzdccVar;
    }

    public AdOverlayInfoParcel(g gVar, IBinder iBinder, IBinder iBinder2, IBinder iBinder3, IBinder iBinder4, String str, boolean z10, String str2, IBinder iBinder5, int i10, int i11, String str3, zzbzg zzbzgVar, String str4, i iVar, IBinder iBinder6, String str5, IBinder iBinder7, IBinder iBinder8, IBinder iBinder9, IBinder iBinder10, String str6, String str7, IBinder iBinder11, IBinder iBinder12) {
        this.f7033a = gVar;
        this.f7034b = (wa.a) sb.b.I(sb.a.AbstractBinderC0195a.r(iBinder));
        this.f7035c = (k) sb.b.I(sb.a.AbstractBinderC0195a.r(iBinder2));
        this.d = (zzcei) sb.b.I(sb.a.AbstractBinderC0195a.r(iBinder3));
        this.f7047p = (zzbgi) sb.b.I(sb.a.AbstractBinderC0195a.r(iBinder6));
        this.f7036e = (zzbgk) sb.b.I(sb.a.AbstractBinderC0195a.r(iBinder4));
        this.f7037f = str;
        this.f7038g = z10;
        this.f7039h = str2;
        this.f7040i = (r) sb.b.I(sb.a.AbstractBinderC0195a.r(iBinder5));
        this.f7041j = i10;
        this.f7042k = i11;
        this.f7043l = str3;
        this.f7044m = zzbzgVar;
        this.f7045n = str4;
        this.f7046o = iVar;
        this.f7048q = str5;
        this.f7052v = str6;
        this.f7049r = (zzeaf) sb.b.I(sb.a.AbstractBinderC0195a.r(iBinder7));
        this.f7050s = (zzdpi) sb.b.I(sb.a.AbstractBinderC0195a.r(iBinder8));
        this.t = (zzfdk) sb.b.I(sb.a.AbstractBinderC0195a.r(iBinder9));
        this.f7051u = (h0) sb.b.I(sb.a.AbstractBinderC0195a.r(iBinder10));
        this.f7053w = str7;
        this.x = (zzcvb) sb.b.I(sb.a.AbstractBinderC0195a.r(iBinder11));
        this.f7054y = (zzdcc) sb.b.I(sb.a.AbstractBinderC0195a.r(iBinder12));
    }

    public AdOverlayInfoParcel(g gVar, wa.a aVar, k kVar, r rVar, zzbzg zzbzgVar, zzcei zzceiVar, zzdcc zzdccVar) {
        this.f7033a = gVar;
        this.f7034b = aVar;
        this.f7035c = kVar;
        this.d = zzceiVar;
        this.f7047p = null;
        this.f7036e = null;
        this.f7037f = null;
        this.f7038g = false;
        this.f7039h = null;
        this.f7040i = rVar;
        this.f7041j = -1;
        this.f7042k = 4;
        this.f7043l = null;
        this.f7044m = zzbzgVar;
        this.f7045n = null;
        this.f7046o = null;
        this.f7048q = null;
        this.f7052v = null;
        this.f7049r = null;
        this.f7050s = null;
        this.t = null;
        this.f7051u = null;
        this.f7053w = null;
        this.x = null;
        this.f7054y = zzdccVar;
    }

    public AdOverlayInfoParcel(k kVar, zzcei zzceiVar, zzbzg zzbzgVar) {
        this.f7035c = kVar;
        this.d = zzceiVar;
        this.f7041j = 1;
        this.f7044m = zzbzgVar;
        this.f7033a = null;
        this.f7034b = null;
        this.f7047p = null;
        this.f7036e = null;
        this.f7037f = null;
        this.f7038g = false;
        this.f7039h = null;
        this.f7040i = null;
        this.f7042k = 1;
        this.f7043l = null;
        this.f7045n = null;
        this.f7046o = null;
        this.f7048q = null;
        this.f7052v = null;
        this.f7049r = null;
        this.f7050s = null;
        this.t = null;
        this.f7051u = null;
        this.f7053w = null;
        this.x = null;
        this.f7054y = null;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iQ0 = m.Q0(parcel, 20293);
        m.K0(parcel, 2, this.f7033a, i10);
        m.H0(parcel, 3, new sb.b(this.f7034b).asBinder());
        m.H0(parcel, 4, new sb.b(this.f7035c).asBinder());
        m.H0(parcel, 5, new sb.b(this.d).asBinder());
        m.H0(parcel, 6, new sb.b(this.f7036e).asBinder());
        m.L0(parcel, 7, this.f7037f);
        m.E0(parcel, 8, this.f7038g);
        m.L0(parcel, 9, this.f7039h);
        m.H0(parcel, 10, new sb.b(this.f7040i).asBinder());
        m.I0(parcel, 11, this.f7041j);
        m.I0(parcel, 12, this.f7042k);
        m.L0(parcel, 13, this.f7043l);
        m.K0(parcel, 14, this.f7044m, i10);
        m.L0(parcel, 16, this.f7045n);
        m.K0(parcel, 17, this.f7046o, i10);
        m.H0(parcel, 18, new sb.b(this.f7047p).asBinder());
        m.L0(parcel, 19, this.f7048q);
        m.H0(parcel, 20, new sb.b(this.f7049r).asBinder());
        m.H0(parcel, 21, new sb.b(this.f7050s).asBinder());
        m.H0(parcel, 22, new sb.b(this.t).asBinder());
        m.H0(parcel, 23, new sb.b(this.f7051u).asBinder());
        m.L0(parcel, 24, this.f7052v);
        m.L0(parcel, 25, this.f7053w);
        m.H0(parcel, 26, new sb.b(this.x).asBinder());
        m.H0(parcel, 27, new sb.b(this.f7054y).asBinder());
        m.T0(parcel, iQ0);
    }
}
