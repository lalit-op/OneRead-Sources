package com.google.android.gms.dynamite;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.ProviderInfo;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Log;
import com.google.android.gms.common.internal.k;
import com.google.android.gms.common.internal.l;
import com.google.android.gms.common.util.DynamiteApi;
import com.google.android.gms.internal.common.zzc;
import dalvik.system.DelegateLastClassLoader;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import javax.annotation.concurrent.GuardedBy;
import tb.f;
import tb.g;
import tb.h;

/* JADX INFO: loaded from: classes.dex */
public final class DynamiteModule {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @GuardedBy("DynamiteModule.class")
    public static Boolean f7367e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @GuardedBy("DynamiteModule.class")
    public static String f7368f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @GuardedBy("DynamiteModule.class")
    public static boolean f7369g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @GuardedBy("DynamiteModule.class")
    public static int f7370h = -1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @GuardedBy("DynamiteModule.class")
    public static Boolean f7371i;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @GuardedBy("DynamiteModule.class")
    public static g f7375m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @GuardedBy("DynamiteModule.class")
    public static h f7376n;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f7377a;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final ThreadLocal f7372j = new ThreadLocal();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final tb.d f7373k = new tb.d();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final com.google.android.gms.dynamite.a f7374l = new com.google.android.gms.dynamite.a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final b f7365b = new b();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final c f7366c = new c();
    public static final d d = new d();

    @DynamiteApi
    public static class DynamiteLoaderClassLoader {

        @GuardedBy("DynamiteLoaderClassLoader.class")
        public static ClassLoader sClassLoader;
    }

    public static class LoadingException extends Exception {
        public /* synthetic */ LoadingException(String str, Throwable th2, f fVar) {
            super(str, th2);
        }

        public /* synthetic */ LoadingException(String str, f fVar) {
            super(str);
        }
    }

    public interface a {

        /* JADX INFO: renamed from: com.google.android.gms.dynamite.DynamiteModule$a$a, reason: collision with other inner class name */
        public interface InterfaceC0073a {
            int a(Context context, String str, boolean z10);

            int b(Context context, String str);
        }

        public static class b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f7378a = 0;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public int f7379b = 0;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public int f7380c = 0;
        }

        b a(Context context, String str, InterfaceC0073a interfaceC0073a);
    }

    public DynamiteModule(Context context) {
        l.h(context);
        this.f7377a = context;
    }

    public static int a(Context context, String str) {
        try {
            Class<?> clsLoadClass = context.getApplicationContext().getClassLoader().loadClass("com.google.android.gms.dynamite.descriptors." + str + ".ModuleDescriptor");
            Field declaredField = clsLoadClass.getDeclaredField("MODULE_ID");
            Field declaredField2 = clsLoadClass.getDeclaredField("MODULE_VERSION");
            if (k.a(declaredField.get(null), str)) {
                return declaredField2.getInt(null);
            }
            Log.e("DynamiteModule", "Module descriptor id '" + String.valueOf(declaredField.get(null)) + "' didn't match expected id '" + str + "'");
            return 0;
        } catch (ClassNotFoundException unused) {
            Log.w("DynamiteModule", "Local module descriptor class for " + str + " not found.");
            return 0;
        } catch (Exception e4) {
            Log.e("DynamiteModule", "Failed to load module descriptor class: ".concat(String.valueOf(e4.getMessage())));
            return 0;
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0225 A[Catch: all -> 0x0133, LoadingException -> 0x024f, RemoteException -> 0x0251, TryCatch #7 {RemoteException -> 0x0251, LoadingException -> 0x024f, all -> 0x0133, blocks: (B:28:0x00ba, B:34:0x00c6, B:36:0x00cc, B:37:0x00e7, B:41:0x00ed, B:43:0x00f5, B:45:0x00f9, B:46:0x0107, B:53:0x0117, B:55:0x011d, B:59:0x014b, B:61:0x0153, B:62:0x015a, B:63:0x0162, B:58:0x0136, B:66:0x0165, B:67:0x0166, B:68:0x016e, B:69:0x016f, B:70:0x0177, B:73:0x017a, B:74:0x017b, B:76:0x019a, B:78:0x01ad, B:80:0x01b5, B:87:0x01f3, B:89:0x01f9, B:99:0x021c, B:100:0x0224, B:81:0x01c6, B:82:0x01ce, B:85:0x01d2, B:86:0x01e3, B:101:0x0225, B:102:0x022d, B:103:0x022e, B:104:0x0236, B:109:0x0242), top: B:155:0x00ba }] */
    /* JADX WARN: Code duplicated, block: B:103:0x022e A[Catch: all -> 0x0133, LoadingException -> 0x024f, RemoteException -> 0x0251, TryCatch #7 {RemoteException -> 0x0251, LoadingException -> 0x024f, all -> 0x0133, blocks: (B:28:0x00ba, B:34:0x00c6, B:36:0x00cc, B:37:0x00e7, B:41:0x00ed, B:43:0x00f5, B:45:0x00f9, B:46:0x0107, B:53:0x0117, B:55:0x011d, B:59:0x014b, B:61:0x0153, B:62:0x015a, B:63:0x0162, B:58:0x0136, B:66:0x0165, B:67:0x0166, B:68:0x016e, B:69:0x016f, B:70:0x0177, B:73:0x017a, B:74:0x017b, B:76:0x019a, B:78:0x01ad, B:80:0x01b5, B:87:0x01f3, B:89:0x01f9, B:99:0x021c, B:100:0x0224, B:81:0x01c6, B:82:0x01ce, B:85:0x01d2, B:86:0x01e3, B:101:0x0225, B:102:0x022d, B:103:0x022e, B:104:0x0236, B:109:0x0242), top: B:155:0x00ba }] */
    /* JADX WARN: Code duplicated, block: B:105:0x0237 A[Catch: all -> 0x0240, TRY_ENTER, TryCatch #0 {, blocks: (B:29:0x00bb, B:31:0x00c1, B:32:0x00c3, B:105:0x0237, B:106:0x023f), top: B:148:0x00bb }] */
    /* JADX WARN: Code duplicated, block: B:134:0x02c7 A[Catch: all -> 0x030a, TryCatch #7 {all -> 0x030a, blocks: (B:3:0x002d, B:7:0x0076, B:12:0x007e, B:15:0x0084, B:26:0x00b6, B:110:0x0243, B:111:0x024e, B:113:0x0250, B:115:0x0252, B:116:0x025a, B:134:0x02c7, B:135:0x02db, B:118:0x025c, B:120:0x027a, B:122:0x028a, B:132:0x02be, B:133:0x02c6, B:136:0x02dc, B:137:0x0309), top: B:154:0x002d, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:148:0x00bb A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:149:0x00b6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:152:0x00e8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:15:0x0084 A[Catch: all -> 0x030a, TRY_LEAVE, TryCatch #7 {all -> 0x030a, blocks: (B:3:0x002d, B:7:0x0076, B:12:0x007e, B:15:0x0084, B:26:0x00b6, B:110:0x0243, B:111:0x024e, B:113:0x0250, B:115:0x0252, B:116:0x025a, B:134:0x02c7, B:135:0x02db, B:118:0x025c, B:120:0x027a, B:122:0x028a, B:132:0x02be, B:133:0x02c6, B:136:0x02dc, B:137:0x0309), top: B:154:0x002d, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:18:0x009e  */
    /* JADX WARN: Code duplicated, block: B:19:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:22:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:25:0x00b4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:31:0x00c1 A[Catch: all -> 0x0240, TryCatch #0 {, blocks: (B:29:0x00bb, B:31:0x00c1, B:32:0x00c3, B:105:0x0237, B:106:0x023f), top: B:148:0x00bb }] */
    /* JADX WARN: Code duplicated, block: B:34:0x00c6 A[Catch: all -> 0x0133, LoadingException -> 0x024f, RemoteException -> 0x0251, TRY_ENTER, TryCatch #7 {RemoteException -> 0x0251, LoadingException -> 0x024f, all -> 0x0133, blocks: (B:28:0x00ba, B:34:0x00c6, B:36:0x00cc, B:37:0x00e7, B:41:0x00ed, B:43:0x00f5, B:45:0x00f9, B:46:0x0107, B:53:0x0117, B:55:0x011d, B:59:0x014b, B:61:0x0153, B:62:0x015a, B:63:0x0162, B:58:0x0136, B:66:0x0165, B:67:0x0166, B:68:0x016e, B:69:0x016f, B:70:0x0177, B:73:0x017a, B:74:0x017b, B:76:0x019a, B:78:0x01ad, B:80:0x01b5, B:87:0x01f3, B:89:0x01f9, B:99:0x021c, B:100:0x0224, B:81:0x01c6, B:82:0x01ce, B:85:0x01d2, B:86:0x01e3, B:101:0x0225, B:102:0x022d, B:103:0x022e, B:104:0x0236, B:109:0x0242), top: B:155:0x00ba }] */
    /* JADX WARN: Code duplicated, block: B:36:0x00cc A[Catch: all -> 0x0133, LoadingException -> 0x024f, RemoteException -> 0x0251, TryCatch #7 {RemoteException -> 0x0251, LoadingException -> 0x024f, all -> 0x0133, blocks: (B:28:0x00ba, B:34:0x00c6, B:36:0x00cc, B:37:0x00e7, B:41:0x00ed, B:43:0x00f5, B:45:0x00f9, B:46:0x0107, B:53:0x0117, B:55:0x011d, B:59:0x014b, B:61:0x0153, B:62:0x015a, B:63:0x0162, B:58:0x0136, B:66:0x0165, B:67:0x0166, B:68:0x016e, B:69:0x016f, B:70:0x0177, B:73:0x017a, B:74:0x017b, B:76:0x019a, B:78:0x01ad, B:80:0x01b5, B:87:0x01f3, B:89:0x01f9, B:99:0x021c, B:100:0x0224, B:81:0x01c6, B:82:0x01ce, B:85:0x01d2, B:86:0x01e3, B:101:0x0225, B:102:0x022d, B:103:0x022e, B:104:0x0236, B:109:0x0242), top: B:155:0x00ba }] */
    /* JADX WARN: Code duplicated, block: B:41:0x00ed A[Catch: all -> 0x0133, LoadingException -> 0x024f, RemoteException -> 0x0251, TRY_ENTER, TryCatch #7 {RemoteException -> 0x0251, LoadingException -> 0x024f, all -> 0x0133, blocks: (B:28:0x00ba, B:34:0x00c6, B:36:0x00cc, B:37:0x00e7, B:41:0x00ed, B:43:0x00f5, B:45:0x00f9, B:46:0x0107, B:53:0x0117, B:55:0x011d, B:59:0x014b, B:61:0x0153, B:62:0x015a, B:63:0x0162, B:58:0x0136, B:66:0x0165, B:67:0x0166, B:68:0x016e, B:69:0x016f, B:70:0x0177, B:73:0x017a, B:74:0x017b, B:76:0x019a, B:78:0x01ad, B:80:0x01b5, B:87:0x01f3, B:89:0x01f9, B:99:0x021c, B:100:0x0224, B:81:0x01c6, B:82:0x01ce, B:85:0x01d2, B:86:0x01e3, B:101:0x0225, B:102:0x022d, B:103:0x022e, B:104:0x0236, B:109:0x0242), top: B:155:0x00ba }] */
    /* JADX WARN: Code duplicated, block: B:69:0x016f A[Catch: all -> 0x0133, LoadingException -> 0x024f, RemoteException -> 0x0251, TryCatch #7 {RemoteException -> 0x0251, LoadingException -> 0x024f, all -> 0x0133, blocks: (B:28:0x00ba, B:34:0x00c6, B:36:0x00cc, B:37:0x00e7, B:41:0x00ed, B:43:0x00f5, B:45:0x00f9, B:46:0x0107, B:53:0x0117, B:55:0x011d, B:59:0x014b, B:61:0x0153, B:62:0x015a, B:63:0x0162, B:58:0x0136, B:66:0x0165, B:67:0x0166, B:68:0x016e, B:69:0x016f, B:70:0x0177, B:73:0x017a, B:74:0x017b, B:76:0x019a, B:78:0x01ad, B:80:0x01b5, B:87:0x01f3, B:89:0x01f9, B:99:0x021c, B:100:0x0224, B:81:0x01c6, B:82:0x01ce, B:85:0x01d2, B:86:0x01e3, B:101:0x0225, B:102:0x022d, B:103:0x022e, B:104:0x0236, B:109:0x0242), top: B:155:0x00ba }] */
    /* JADX WARN: Code duplicated, block: B:74:0x017b A[Catch: all -> 0x0133, LoadingException -> 0x024f, RemoteException -> 0x0251, TryCatch #7 {RemoteException -> 0x0251, LoadingException -> 0x024f, all -> 0x0133, blocks: (B:28:0x00ba, B:34:0x00c6, B:36:0x00cc, B:37:0x00e7, B:41:0x00ed, B:43:0x00f5, B:45:0x00f9, B:46:0x0107, B:53:0x0117, B:55:0x011d, B:59:0x014b, B:61:0x0153, B:62:0x015a, B:63:0x0162, B:58:0x0136, B:66:0x0165, B:67:0x0166, B:68:0x016e, B:69:0x016f, B:70:0x0177, B:73:0x017a, B:74:0x017b, B:76:0x019a, B:78:0x01ad, B:80:0x01b5, B:87:0x01f3, B:89:0x01f9, B:99:0x021c, B:100:0x0224, B:81:0x01c6, B:82:0x01ce, B:85:0x01d2, B:86:0x01e3, B:101:0x0225, B:102:0x022d, B:103:0x022e, B:104:0x0236, B:109:0x0242), top: B:155:0x00ba }] */
    /* JADX WARN: Code duplicated, block: B:76:0x019a A[Catch: all -> 0x0133, LoadingException -> 0x024f, RemoteException -> 0x0251, TryCatch #7 {RemoteException -> 0x0251, LoadingException -> 0x024f, all -> 0x0133, blocks: (B:28:0x00ba, B:34:0x00c6, B:36:0x00cc, B:37:0x00e7, B:41:0x00ed, B:43:0x00f5, B:45:0x00f9, B:46:0x0107, B:53:0x0117, B:55:0x011d, B:59:0x014b, B:61:0x0153, B:62:0x015a, B:63:0x0162, B:58:0x0136, B:66:0x0165, B:67:0x0166, B:68:0x016e, B:69:0x016f, B:70:0x0177, B:73:0x017a, B:74:0x017b, B:76:0x019a, B:78:0x01ad, B:80:0x01b5, B:87:0x01f3, B:89:0x01f9, B:99:0x021c, B:100:0x0224, B:81:0x01c6, B:82:0x01ce, B:85:0x01d2, B:86:0x01e3, B:101:0x0225, B:102:0x022d, B:103:0x022e, B:104:0x0236, B:109:0x0242), top: B:155:0x00ba }] */
    /* JADX WARN: Code duplicated, block: B:78:0x01ad A[Catch: all -> 0x0133, LoadingException -> 0x024f, RemoteException -> 0x0251, TryCatch #7 {RemoteException -> 0x0251, LoadingException -> 0x024f, all -> 0x0133, blocks: (B:28:0x00ba, B:34:0x00c6, B:36:0x00cc, B:37:0x00e7, B:41:0x00ed, B:43:0x00f5, B:45:0x00f9, B:46:0x0107, B:53:0x0117, B:55:0x011d, B:59:0x014b, B:61:0x0153, B:62:0x015a, B:63:0x0162, B:58:0x0136, B:66:0x0165, B:67:0x0166, B:68:0x016e, B:69:0x016f, B:70:0x0177, B:73:0x017a, B:74:0x017b, B:76:0x019a, B:78:0x01ad, B:80:0x01b5, B:87:0x01f3, B:89:0x01f9, B:99:0x021c, B:100:0x0224, B:81:0x01c6, B:82:0x01ce, B:85:0x01d2, B:86:0x01e3, B:101:0x0225, B:102:0x022d, B:103:0x022e, B:104:0x0236, B:109:0x0242), top: B:155:0x00ba }] */
    /* JADX WARN: Code duplicated, block: B:80:0x01b5 A[Catch: all -> 0x0133, LoadingException -> 0x024f, RemoteException -> 0x0251, TryCatch #7 {RemoteException -> 0x0251, LoadingException -> 0x024f, all -> 0x0133, blocks: (B:28:0x00ba, B:34:0x00c6, B:36:0x00cc, B:37:0x00e7, B:41:0x00ed, B:43:0x00f5, B:45:0x00f9, B:46:0x0107, B:53:0x0117, B:55:0x011d, B:59:0x014b, B:61:0x0153, B:62:0x015a, B:63:0x0162, B:58:0x0136, B:66:0x0165, B:67:0x0166, B:68:0x016e, B:69:0x016f, B:70:0x0177, B:73:0x017a, B:74:0x017b, B:76:0x019a, B:78:0x01ad, B:80:0x01b5, B:87:0x01f3, B:89:0x01f9, B:99:0x021c, B:100:0x0224, B:81:0x01c6, B:82:0x01ce, B:85:0x01d2, B:86:0x01e3, B:101:0x0225, B:102:0x022d, B:103:0x022e, B:104:0x0236, B:109:0x0242), top: B:155:0x00ba }] */
    /* JADX WARN: Code duplicated, block: B:81:0x01c6 A[Catch: all -> 0x0133, LoadingException -> 0x024f, RemoteException -> 0x0251, TryCatch #7 {RemoteException -> 0x0251, LoadingException -> 0x024f, all -> 0x0133, blocks: (B:28:0x00ba, B:34:0x00c6, B:36:0x00cc, B:37:0x00e7, B:41:0x00ed, B:43:0x00f5, B:45:0x00f9, B:46:0x0107, B:53:0x0117, B:55:0x011d, B:59:0x014b, B:61:0x0153, B:62:0x015a, B:63:0x0162, B:58:0x0136, B:66:0x0165, B:67:0x0166, B:68:0x016e, B:69:0x016f, B:70:0x0177, B:73:0x017a, B:74:0x017b, B:76:0x019a, B:78:0x01ad, B:80:0x01b5, B:87:0x01f3, B:89:0x01f9, B:99:0x021c, B:100:0x0224, B:81:0x01c6, B:82:0x01ce, B:85:0x01d2, B:86:0x01e3, B:101:0x0225, B:102:0x022d, B:103:0x022e, B:104:0x0236, B:109:0x0242), top: B:155:0x00ba }] */
    /* JADX WARN: Code duplicated, block: B:83:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:85:0x01d2 A[Catch: all -> 0x0133, LoadingException -> 0x024f, RemoteException -> 0x0251, TryCatch #7 {RemoteException -> 0x0251, LoadingException -> 0x024f, all -> 0x0133, blocks: (B:28:0x00ba, B:34:0x00c6, B:36:0x00cc, B:37:0x00e7, B:41:0x00ed, B:43:0x00f5, B:45:0x00f9, B:46:0x0107, B:53:0x0117, B:55:0x011d, B:59:0x014b, B:61:0x0153, B:62:0x015a, B:63:0x0162, B:58:0x0136, B:66:0x0165, B:67:0x0166, B:68:0x016e, B:69:0x016f, B:70:0x0177, B:73:0x017a, B:74:0x017b, B:76:0x019a, B:78:0x01ad, B:80:0x01b5, B:87:0x01f3, B:89:0x01f9, B:99:0x021c, B:100:0x0224, B:81:0x01c6, B:82:0x01ce, B:85:0x01d2, B:86:0x01e3, B:101:0x0225, B:102:0x022d, B:103:0x022e, B:104:0x0236, B:109:0x0242), top: B:155:0x00ba }] */
    /* JADX WARN: Code duplicated, block: B:86:0x01e3 A[Catch: all -> 0x0133, LoadingException -> 0x024f, RemoteException -> 0x0251, TryCatch #7 {RemoteException -> 0x0251, LoadingException -> 0x024f, all -> 0x0133, blocks: (B:28:0x00ba, B:34:0x00c6, B:36:0x00cc, B:37:0x00e7, B:41:0x00ed, B:43:0x00f5, B:45:0x00f9, B:46:0x0107, B:53:0x0117, B:55:0x011d, B:59:0x014b, B:61:0x0153, B:62:0x015a, B:63:0x0162, B:58:0x0136, B:66:0x0165, B:67:0x0166, B:68:0x016e, B:69:0x016f, B:70:0x0177, B:73:0x017a, B:74:0x017b, B:76:0x019a, B:78:0x01ad, B:80:0x01b5, B:87:0x01f3, B:89:0x01f9, B:99:0x021c, B:100:0x0224, B:81:0x01c6, B:82:0x01ce, B:85:0x01d2, B:86:0x01e3, B:101:0x0225, B:102:0x022d, B:103:0x022e, B:104:0x0236, B:109:0x0242), top: B:155:0x00ba }] */
    /* JADX WARN: Code duplicated, block: B:89:0x01f9 A[Catch: all -> 0x0133, LoadingException -> 0x024f, RemoteException -> 0x0251, TRY_LEAVE, TryCatch #7 {RemoteException -> 0x0251, LoadingException -> 0x024f, all -> 0x0133, blocks: (B:28:0x00ba, B:34:0x00c6, B:36:0x00cc, B:37:0x00e7, B:41:0x00ed, B:43:0x00f5, B:45:0x00f9, B:46:0x0107, B:53:0x0117, B:55:0x011d, B:59:0x014b, B:61:0x0153, B:62:0x015a, B:63:0x0162, B:58:0x0136, B:66:0x0165, B:67:0x0166, B:68:0x016e, B:69:0x016f, B:70:0x0177, B:73:0x017a, B:74:0x017b, B:76:0x019a, B:78:0x01ad, B:80:0x01b5, B:87:0x01f3, B:89:0x01f9, B:99:0x021c, B:100:0x0224, B:81:0x01c6, B:82:0x01ce, B:85:0x01d2, B:86:0x01e3, B:101:0x0225, B:102:0x022d, B:103:0x022e, B:104:0x0236, B:109:0x0242), top: B:155:0x00ba }] */
    /* JADX WARN: Code duplicated, block: B:92:0x0206  */
    /* JADX WARN: Code duplicated, block: B:93:0x020a  */
    /* JADX WARN: Code duplicated, block: B:96:0x0215  */
    /* JADX WARN: Code duplicated, block: B:99:0x021c A[Catch: all -> 0x0133, LoadingException -> 0x024f, RemoteException -> 0x0251, TRY_ENTER, TryCatch #7 {RemoteException -> 0x0251, LoadingException -> 0x024f, all -> 0x0133, blocks: (B:28:0x00ba, B:34:0x00c6, B:36:0x00cc, B:37:0x00e7, B:41:0x00ed, B:43:0x00f5, B:45:0x00f9, B:46:0x0107, B:53:0x0117, B:55:0x011d, B:59:0x014b, B:61:0x0153, B:62:0x015a, B:63:0x0162, B:58:0x0136, B:66:0x0165, B:67:0x0166, B:68:0x016e, B:69:0x016f, B:70:0x0177, B:73:0x017a, B:74:0x017b, B:76:0x019a, B:78:0x01ad, B:80:0x01b5, B:87:0x01f3, B:89:0x01f9, B:99:0x021c, B:100:0x0224, B:81:0x01c6, B:82:0x01ce, B:85:0x01d2, B:86:0x01e3, B:101:0x0225, B:102:0x022d, B:103:0x022e, B:104:0x0236, B:109:0x0242), top: B:155:0x00ba }] */
    /* JADX WARN: Instruction removed from duplicated block: B:134:0x02c7, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:36:0x00cc, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:74:0x017b, please report this as an issue */
    public static DynamiteModule c(Context context, a aVar, String str) {
        int i10;
        Boolean bool;
        g gVarH;
        int i11;
        sb.a aVarR;
        Object objI;
        DynamiteModule dynamiteModule;
        tb.e eVar;
        Cursor cursor;
        h hVar;
        tb.e eVar2;
        Boolean boolValueOf;
        sb.a aVarR2;
        Cursor cursor2;
        ThreadLocal threadLocal = f7372j;
        tb.e eVar3 = (tb.e) threadLocal.get();
        tb.e eVar4 = new tb.e(0);
        threadLocal.set(eVar4);
        tb.d dVar = f7373k;
        long jLongValue = ((Long) dVar.get()).longValue();
        try {
            dVar.set(Long.valueOf(SystemClock.elapsedRealtime()));
            a.b bVarA = aVar.a(context, str, f7374l);
            Log.i("DynamiteModule", "Considering local module " + str + ":" + bVarA.f7378a + " and remote module " + str + ":" + bVarA.f7379b);
            int i12 = bVarA.f7380c;
            if (i12 != 0) {
                if (i12 != -1) {
                    if (i12 == 1 || bVarA.f7379b != 0) {
                        if (i12 == -1) {
                            Log.i("DynamiteModule", "Selected local version of ".concat(str));
                            DynamiteModule dynamiteModule2 = new DynamiteModule(context.getApplicationContext());
                            if (jLongValue == 0) {
                                dVar.remove();
                            } else {
                                dVar.set(Long.valueOf(jLongValue));
                            }
                            cursor2 = eVar4.f16295a;
                            if (cursor2 != null) {
                                cursor2.close();
                            }
                            threadLocal.set(eVar3);
                            return dynamiteModule2;
                        }
                        if (i12 == 1) {
                            throw new LoadingException("VersionPolicy returned invalid code:" + i12, null);
                        }
                        try {
                            i10 = bVarA.f7379b;
                            try {
                                synchronized (DynamiteModule.class) {
                                    if (g(context)) {
                                        throw new LoadingException("Remote loading disabled", null);
                                    }
                                    bool = f7367e;
                                }
                                if (bool != null) {
                                    throw new LoadingException("Failed to determine which loading route to use.", null);
                                }
                                if (bool.booleanValue()) {
                                    Log.i("DynamiteModule", "Selected remote version of " + str + ", version >= " + i10);
                                    synchronized (DynamiteModule.class) {
                                        hVar = f7376n;
                                    }
                                    if (hVar != null) {
                                        throw new LoadingException("DynamiteLoaderV2 was not cached.", null);
                                    }
                                    eVar2 = (tb.e) threadLocal.get();
                                    if (eVar2 != null || eVar2.f16295a == null) {
                                        throw new LoadingException("No result cursor", null);
                                    }
                                    Context applicationContext = context.getApplicationContext();
                                    Cursor cursor3 = eVar2.f16295a;
                                    new sb.b(null);
                                    synchronized (DynamiteModule.class) {
                                        boolValueOf = Boolean.valueOf(f7370h >= 2);
                                    }
                                    if (boolValueOf.booleanValue()) {
                                        Log.v("DynamiteModule", "Dynamite loader version >= 2, using loadModule2NoCrashUtils");
                                        aVarR2 = hVar.I(new sb.b(applicationContext), str, i10, new sb.b(cursor3));
                                    } else {
                                        Log.w("DynamiteModule", "Dynamite loader version < 2, falling back to loadModule2");
                                        aVarR2 = hVar.r(new sb.b(applicationContext), str, i10, new sb.b(cursor3));
                                    }
                                    Context context2 = (Context) sb.b.I(aVarR2);
                                    if (context2 == null) {
                                        throw new LoadingException("Failed to get module context", null);
                                    }
                                    dynamiteModule = new DynamiteModule(context2);
                                } else {
                                    Log.i("DynamiteModule", "Selected remote version of " + str + ", version >= " + i10);
                                    gVarH = h(context);
                                    if (gVarH != null) {
                                        throw new LoadingException("Failed to create IDynamiteLoader.", null);
                                    }
                                    Parcel parcelZzB = gVarH.zzB(6, gVarH.zza());
                                    i11 = parcelZzB.readInt();
                                    parcelZzB.recycle();
                                    if (i11 >= 3) {
                                        eVar = (tb.e) threadLocal.get();
                                        if (eVar != null) {
                                            throw new LoadingException("No cached result cursor holder", null);
                                        }
                                        aVarR = gVarH.I(new sb.b(context), str, i10, new sb.b(eVar.f16295a));
                                    } else if (i11 == 2) {
                                        Log.w("DynamiteModule", "IDynamite loader version = 2");
                                        aVarR = gVarH.J(new sb.b(context), str, i10);
                                    } else {
                                        Log.w("DynamiteModule", "Dynamite loader version < 2, falling back to createModuleContext");
                                        aVarR = gVarH.r(new sb.b(context), str, i10);
                                    }
                                    objI = sb.b.I(aVarR);
                                    if (objI != null) {
                                        throw new LoadingException("Failed to load remote module.", null);
                                    }
                                    dynamiteModule = new DynamiteModule((Context) objI);
                                }
                                if (jLongValue == 0) {
                                    dVar.remove();
                                } else {
                                    dVar.set(Long.valueOf(jLongValue));
                                }
                                cursor = eVar4.f16295a;
                                if (cursor != null) {
                                    cursor.close();
                                }
                                threadLocal.set(eVar3);
                                return dynamiteModule;
                            } catch (RemoteException e4) {
                                throw new LoadingException("Failed to load remote module.", e4, null);
                            } catch (LoadingException e10) {
                                throw e10;
                            } catch (Throwable th2) {
                                qb.d.a(context, th2);
                                throw new LoadingException("Failed to load remote module.", th2, null);
                            }
                        } catch (LoadingException e11) {
                            Log.w("DynamiteModule", "Failed to load remote module: " + e11.getMessage());
                            int i13 = bVarA.f7378a;
                            if (i13 == 0 || aVar.a(context, str, new e(i13)).f7380c != -1) {
                                throw new LoadingException("Remote load failed. No local fallback found.", e11, null);
                            }
                            Log.i("DynamiteModule", "Selected local version of ".concat(str));
                            DynamiteModule dynamiteModule3 = new DynamiteModule(context.getApplicationContext());
                            tb.d dVar2 = f7373k;
                            if (jLongValue == 0) {
                                dVar2.remove();
                            } else {
                                dVar2.set(Long.valueOf(jLongValue));
                            }
                            Cursor cursor4 = eVar4.f16295a;
                            if (cursor4 != null) {
                                cursor4.close();
                            }
                            f7372j.set(eVar3);
                            return dynamiteModule3;
                        }
                    }
                } else if (bVarA.f7378a != 0) {
                    i12 = -1;
                    if (i12 == 1) {
                    }
                    if (i12 == -1) {
                        Log.i("DynamiteModule", "Selected local version of ".concat(str));
                        DynamiteModule dynamiteModule4 = new DynamiteModule(context.getApplicationContext());
                        if (jLongValue == 0) {
                            dVar.remove();
                        } else {
                            dVar.set(Long.valueOf(jLongValue));
                        }
                        cursor2 = eVar4.f16295a;
                        if (cursor2 != null) {
                            cursor2.close();
                        }
                        threadLocal.set(eVar3);
                        return dynamiteModule4;
                    }
                    if (i12 == 1) {
                        throw new LoadingException("VersionPolicy returned invalid code:" + i12, null);
                    }
                    i10 = bVarA.f7379b;
                    synchronized (DynamiteModule.class) {
                        if (g(context)) {
                            throw new LoadingException("Remote loading disabled", null);
                        }
                        bool = f7367e;
                        if (bool != null) {
                            throw new LoadingException("Failed to determine which loading route to use.", null);
                        }
                        if (bool.booleanValue()) {
                            Log.i("DynamiteModule", "Selected remote version of " + str + ", version >= " + i10);
                            synchronized (DynamiteModule.class) {
                                hVar = f7376n;
                                if (hVar != null) {
                                    throw new LoadingException("DynamiteLoaderV2 was not cached.", null);
                                }
                                eVar2 = (tb.e) threadLocal.get();
                                if (eVar2 != null) {
                                }
                                throw new LoadingException("No result cursor", null);
                            }
                        }
                        Log.i("DynamiteModule", "Selected remote version of " + str + ", version >= " + i10);
                        gVarH = h(context);
                        if (gVarH != null) {
                            throw new LoadingException("Failed to create IDynamiteLoader.", null);
                        }
                        Parcel parcelZzB2 = gVarH.zzB(6, gVarH.zza());
                        i11 = parcelZzB2.readInt();
                        parcelZzB2.recycle();
                        if (i11 >= 3) {
                            eVar = (tb.e) threadLocal.get();
                            if (eVar != null) {
                                throw new LoadingException("No cached result cursor holder", null);
                            }
                            aVarR = gVarH.I(new sb.b(context), str, i10, new sb.b(eVar.f16295a));
                        } else if (i11 == 2) {
                            Log.w("DynamiteModule", "IDynamite loader version = 2");
                            aVarR = gVarH.J(new sb.b(context), str, i10);
                        } else {
                            Log.w("DynamiteModule", "Dynamite loader version < 2, falling back to createModuleContext");
                            aVarR = gVarH.r(new sb.b(context), str, i10);
                        }
                        objI = sb.b.I(aVarR);
                        if (objI != null) {
                            throw new LoadingException("Failed to load remote module.", null);
                        }
                        dynamiteModule = new DynamiteModule((Context) objI);
                        if (jLongValue == 0) {
                            dVar.remove();
                        } else {
                            dVar.set(Long.valueOf(jLongValue));
                        }
                        cursor = eVar4.f16295a;
                        if (cursor != null) {
                            cursor.close();
                        }
                        threadLocal.set(eVar3);
                        return dynamiteModule;
                    }
                }
            }
            throw new LoadingException("No acceptable module " + str + " found. Local version is " + bVarA.f7378a + " and remote version is " + bVarA.f7379b + ".", null);
        } catch (Throwable th3) {
            tb.d dVar3 = f7373k;
            if (jLongValue == 0) {
                dVar3.remove();
            } else {
                dVar3.set(Long.valueOf(jLongValue));
            }
            Cursor cursor5 = eVar4.f16295a;
            if (cursor5 != null) {
                cursor5.close();
            }
            f7372j.set(eVar3);
            throw th3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00a3 A[Catch: all -> 0x00ac, TryCatch #7 {all -> 0x00ac, blocks: (B:9:0x0027, B:13:0x0037, B:15:0x003e, B:17:0x0044, B:20:0x0047, B:22:0x004b, B:25:0x0054, B:27:0x005c, B:30:0x0063, B:37:0x008d, B:38:0x0095, B:33:0x006a, B:35:0x0070, B:36:0x007f, B:41:0x0098, B:44:0x009b, B:45:0x009f, B:46:0x00a3, B:14:0x003a, B:48:0x00aa, B:47:0x00a8), top: B:138:0x0027, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:96:0x016b  */
    public static int d(Context context, String str, boolean z10) {
        ClassLoader systemClassLoader;
        Throwable th2;
        Cursor cursor;
        RemoteException e4;
        int i10;
        Cursor cursor2;
        try {
            synchronized (DynamiteModule.class) {
                Boolean bool = f7367e;
                boolean z11 = true;
                Cursor cursor3 = null;
                if (bool == null) {
                    try {
                        Field declaredField = context.getApplicationContext().getClassLoader().loadClass(DynamiteLoaderClassLoader.class.getName()).getDeclaredField("sClassLoader");
                        synchronized (declaredField.getDeclaringClass()) {
                            try {
                                ClassLoader classLoader = (ClassLoader) declaredField.get(null);
                                if (classLoader == ClassLoader.getSystemClassLoader()) {
                                    bool = Boolean.FALSE;
                                } else if (classLoader != null) {
                                    try {
                                        f(classLoader);
                                    } catch (LoadingException unused) {
                                    }
                                    bool = Boolean.TRUE;
                                } else {
                                    if (!g(context)) {
                                        return 0;
                                    }
                                    if (f7369g) {
                                        systemClassLoader = ClassLoader.getSystemClassLoader();
                                    } else {
                                        Boolean bool2 = Boolean.TRUE;
                                        if (bool2.equals(null)) {
                                            systemClassLoader = ClassLoader.getSystemClassLoader();
                                        } else {
                                            try {
                                                int iE = e(str, context, z10, true);
                                                String str2 = f7368f;
                                                if (str2 != null && !str2.isEmpty()) {
                                                    ClassLoader classLoaderA = tb.b.a();
                                                    if (classLoaderA == null) {
                                                        if (Build.VERSION.SDK_INT >= 29) {
                                                            String str3 = f7368f;
                                                            l.h(str3);
                                                            classLoaderA = new DelegateLastClassLoader(str3, ClassLoader.getSystemClassLoader());
                                                        } else {
                                                            String str4 = f7368f;
                                                            l.h(str4);
                                                            classLoaderA = new tb.c(str4, ClassLoader.getSystemClassLoader());
                                                        }
                                                    }
                                                    f(classLoaderA);
                                                    declaredField.set(null, classLoaderA);
                                                    f7367e = bool2;
                                                    return iE;
                                                }
                                                return iE;
                                            } catch (LoadingException unused2) {
                                                systemClassLoader = ClassLoader.getSystemClassLoader();
                                            }
                                        }
                                    }
                                    declaredField.set(null, systemClassLoader);
                                    bool = Boolean.FALSE;
                                }
                                f7367e = bool;
                            } catch (Throwable th3) {
                                throw th3;
                            }
                        }
                    } catch (ClassNotFoundException | IllegalAccessException | NoSuchFieldException e10) {
                        Log.w("DynamiteModule", "Failed to load module via V2: " + e10.toString());
                        bool = Boolean.FALSE;
                    }
                }
                if (bool.booleanValue()) {
                    try {
                        return e(str, context, z10, false);
                    } catch (LoadingException e11) {
                        Log.w("DynamiteModule", "Failed to retrieve remote module version: " + e11.getMessage());
                        return 0;
                    }
                }
                g gVarH = h(context);
                try {
                    if (gVarH == null) {
                        return 0;
                    }
                    try {
                        Parcel parcelZzB = gVarH.zzB(6, gVarH.zza());
                        int i11 = parcelZzB.readInt();
                        parcelZzB.recycle();
                        if (i11 >= 3) {
                            ThreadLocal threadLocal = f7372j;
                            tb.e eVar = (tb.e) threadLocal.get();
                            if (eVar != null && (cursor2 = eVar.f16295a) != null) {
                                return cursor2.getInt(0);
                            }
                            cursor = (Cursor) sb.b.I(gVarH.K(new sb.b(context), str, z10, ((Long) f7373k.get()).longValue()));
                            if (cursor != null) {
                                try {
                                    if (cursor.moveToFirst()) {
                                        i10 = cursor.getInt(0);
                                        if (i10 > 0) {
                                            tb.e eVar2 = (tb.e) threadLocal.get();
                                            if (eVar2 == null || eVar2.f16295a != null) {
                                                z11 = false;
                                            } else {
                                                eVar2.f16295a = cursor;
                                            }
                                            cursor3 = z11 ? null : cursor;
                                        }
                                        if (cursor3 != null) {
                                            cursor3.close();
                                        }
                                    }
                                } catch (RemoteException e12) {
                                    e4 = e12;
                                    cursor3 = cursor;
                                    Log.w("DynamiteModule", "Failed to retrieve remote module version: " + e4.getMessage());
                                    if (cursor3 == null) {
                                        return 0;
                                    }
                                    cursor3.close();
                                    return 0;
                                } catch (Throwable th4) {
                                    th2 = th4;
                                    if (cursor != null) {
                                        cursor.close();
                                    }
                                    throw th2;
                                }
                            }
                            Log.w("DynamiteModule", "Failed to retrieve remote module version.");
                            if (cursor == null) {
                                return 0;
                            }
                            cursor.close();
                            return 0;
                        }
                        if (i11 == 2) {
                            Log.w("DynamiteModule", "IDynamite loader version = 2, no high precision latency measurement.");
                            sb.b bVar = new sb.b(context);
                            Parcel parcelZza = gVarH.zza();
                            zzc.zzf(parcelZza, bVar);
                            parcelZza.writeString(str);
                            zzc.zzc(parcelZza, z10);
                            Parcel parcelZzB2 = gVarH.zzB(5, parcelZza);
                            i10 = parcelZzB2.readInt();
                            parcelZzB2.recycle();
                        } else {
                            Log.w("DynamiteModule", "IDynamite loader version < 2, falling back to getModuleVersion2");
                            sb.b bVar2 = new sb.b(context);
                            Parcel parcelZza2 = gVarH.zza();
                            zzc.zzf(parcelZza2, bVar2);
                            parcelZza2.writeString(str);
                            zzc.zzc(parcelZza2, z10);
                            Parcel parcelZzB3 = gVarH.zzB(3, parcelZza2);
                            i10 = parcelZzB3.readInt();
                            parcelZzB3.recycle();
                        }
                        return i10;
                    } catch (RemoteException e13) {
                        e4 = e13;
                    }
                } catch (Throwable th5) {
                    th2 = th5;
                    cursor = null;
                }
            }
        } catch (Throwable th6) {
            qb.d.a(context, th6);
            throw th6;
        }
    }

    /* JADX WARN: Code duplicated, block: B:64:0x00da  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    public static int e(String str, Context context, boolean z10, boolean z11) throws Throwable {
        Exception e4;
        boolean z12;
        ?? r0 = 0;
        ?? r3 = 0;
        ?? r10 = 0;
        ?? r11 = 0;
        try {
            try {
                boolean z13 = true;
                Cursor cursorQuery = context.getContentResolver().query(new Uri.Builder().scheme("content").authority("com.google.android.gms.chimera").path(true != z10 ? "api" : "api_force_staging").appendPath(str).appendQueryParameter("requestStartTime", String.valueOf(((Long) f7373k.get()).longValue())).build(), null, null, null, null);
                if (cursorQuery != null) {
                    try {
                        if (cursorQuery.moveToFirst()) {
                            boolean z14 = false;
                            int i10 = cursorQuery.getInt(0);
                            if (i10 > 0) {
                                synchronized (DynamiteModule.class) {
                                    f7368f = cursorQuery.getString(2);
                                    int columnIndex = cursorQuery.getColumnIndex("loaderVersion");
                                    if (columnIndex >= 0) {
                                        f7370h = cursorQuery.getInt(columnIndex);
                                    }
                                    int columnIndex2 = cursorQuery.getColumnIndex("disableStandaloneDynamiteLoader2");
                                    if (columnIndex2 >= 0) {
                                        z12 = cursorQuery.getInt(columnIndex2) != 0;
                                        f7369g = z12;
                                    } else {
                                        z12 = false;
                                    }
                                }
                                tb.e eVar = (tb.e) f7372j.get();
                                if (eVar == null || eVar.f16295a != null) {
                                    z13 = false;
                                } else {
                                    eVar.f16295a = cursorQuery;
                                }
                                if (z13) {
                                    cursorQuery = null;
                                }
                                z14 = z12;
                            }
                            if (z11 && z14) {
                                throw new LoadingException("forcing fallback to container DynamiteLoader impl", r10 == true ? 1 : 0);
                            }
                            if (cursorQuery != null) {
                                cursorQuery.close();
                            }
                            return i10;
                        }
                    } catch (Exception e10) {
                        e4 = e10;
                        if (e4 instanceof LoadingException) {
                            throw e4;
                        }
                        throw new LoadingException("V2 version check failed", e4, r3 == true ? 1 : 0);
                    }
                }
                Log.w("DynamiteModule", "Failed to retrieve remote module version.");
                throw new LoadingException("Failed to connect to dynamite module ContentResolver.", r11 == true ? 1 : 0);
            } catch (Exception e11) {
                e4 = e11;
            } catch (Throwable th2) {
                th = th2;
                if (r0 != 0) {
                    r0.close();
                }
                throw th;
            }
        } catch (Throwable th3) {
            r0 = str;
            th = th3;
            if (r0 != 0) {
                r0.close();
            }
            throw th;
        }
    }

    @GuardedBy("DynamiteModule.class")
    public static void f(ClassLoader classLoader) throws LoadingException {
        h hVar;
        f fVar = null;
        try {
            IBinder iBinder = (IBinder) classLoader.loadClass("com.google.android.gms.dynamiteloader.DynamiteLoaderV2").getConstructor(new Class[0]).newInstance(new Object[0]);
            if (iBinder == null) {
                hVar = null;
            } else {
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamite.IDynamiteLoaderV2");
                hVar = iInterfaceQueryLocalInterface instanceof h ? (h) iInterfaceQueryLocalInterface : new h(iBinder);
            }
            f7376n = hVar;
        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException e4) {
            throw new LoadingException("Failed to instantiate dynamite loader", e4, fVar);
        }
    }

    @GuardedBy("DynamiteModule.class")
    public static boolean g(Context context) {
        ApplicationInfo applicationInfo;
        Boolean bool = Boolean.TRUE;
        if (bool.equals(null) || bool.equals(f7371i)) {
            return true;
        }
        boolean zBooleanValue = false;
        if (f7371i == null) {
            ProviderInfo providerInfoResolveContentProvider = context.getPackageManager().resolveContentProvider("com.google.android.gms.chimera", 0);
            if (lb.f.f13924b.c(context, 10000000) == 0 && providerInfoResolveContentProvider != null && "com.google.android.gms".equals(providerInfoResolveContentProvider.packageName)) {
                zBooleanValue = true;
            }
            Boolean boolValueOf = Boolean.valueOf(zBooleanValue);
            f7371i = boolValueOf;
            zBooleanValue = boolValueOf.booleanValue();
            if (zBooleanValue && providerInfoResolveContentProvider != null && (applicationInfo = providerInfoResolveContentProvider.applicationInfo) != null && (applicationInfo.flags & 129) == 0) {
                Log.i("DynamiteModule", "Non-system-image GmsCore APK, forcing V1");
                f7369g = true;
            }
        }
        if (!zBooleanValue) {
            Log.e("DynamiteModule", "Invalid GmsCore APK, remote loading disabled.");
        }
        return zBooleanValue;
    }

    public static g h(Context context) {
        g gVar;
        synchronized (DynamiteModule.class) {
            g gVar2 = f7375m;
            if (gVar2 != null) {
                return gVar2;
            }
            try {
                IBinder iBinder = (IBinder) context.createPackageContext("com.google.android.gms", 3).getClassLoader().loadClass("com.google.android.gms.chimera.container.DynamiteLoaderImpl").newInstance();
                if (iBinder == null) {
                    gVar = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamite.IDynamiteLoader");
                    gVar = iInterfaceQueryLocalInterface instanceof g ? (g) iInterfaceQueryLocalInterface : new g(iBinder);
                }
                if (gVar != null) {
                    f7375m = gVar;
                    return gVar;
                }
            } catch (Exception e4) {
                Log.e("DynamiteModule", "Failed to load IDynamiteLoader from GmsCore: " + e4.getMessage());
            }
            return null;
        }
    }

    public final IBinder b(String str) throws LoadingException {
        try {
            return (IBinder) this.f7377a.getClassLoader().loadClass(str).newInstance();
        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException e4) {
            throw new LoadingException("Failed to instantiate module class: ".concat(String.valueOf(str)), e4, null);
        }
    }
}
