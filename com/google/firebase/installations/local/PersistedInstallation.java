package com.google.firebase.installations.local;

import fd.e;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class PersistedInstallation {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public File f8495a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final e f8496b;

    public enum RegistrationStatus {
        ATTEMPT_MIGRATION,
        NOT_GENERATED,
        UNREGISTERED,
        REGISTERED,
        REGISTER_ERROR
    }

    public PersistedInstallation(e eVar) {
        this.f8496b = eVar;
    }

    public final File a() {
        if (this.f8495a == null) {
            synchronized (this) {
                if (this.f8495a == null) {
                    e eVar = this.f8496b;
                    eVar.a();
                    this.f8495a = new File(eVar.f11351a.getFilesDir(), "PersistedInstallation." + this.f8496b.c() + ".json");
                }
            }
        }
        return this.f8495a;
    }

    public final void b(a aVar) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("Fid", aVar.f8498b);
            jSONObject.put("Status", aVar.f8499c.ordinal());
            jSONObject.put("AuthToken", aVar.d);
            jSONObject.put("RefreshToken", aVar.f8500e);
            jSONObject.put("TokenCreationEpochInSecs", aVar.f8502g);
            jSONObject.put("ExpiresInSecs", aVar.f8501f);
            jSONObject.put("FisError", aVar.f8503h);
            e eVar = this.f8496b;
            eVar.a();
            File fileCreateTempFile = File.createTempFile("PersistedInstallation", "tmp", eVar.f11351a.getFilesDir());
            FileOutputStream fileOutputStream = new FileOutputStream(fileCreateTempFile);
            fileOutputStream.write(jSONObject.toString().getBytes("UTF-8"));
            fileOutputStream.close();
            if (fileCreateTempFile.renameTo(a())) {
            } else {
                throw new IOException("unable to rename the tmpfile to PersistedInstallation");
            }
        } catch (IOException | JSONException unused) {
        }
    }

    public final a c() {
        JSONObject jSONObject;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[16384];
        try {
            FileInputStream fileInputStream = new FileInputStream(a());
            while (true) {
                try {
                    int i10 = fileInputStream.read(bArr, 0, 16384);
                    if (i10 < 0) {
                        break;
                    }
                    byteArrayOutputStream.write(bArr, 0, i10);
                } catch (Throwable th2) {
                    try {
                        fileInputStream.close();
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                    }
                    throw th2;
                }
            }
            jSONObject = new JSONObject(byteArrayOutputStream.toString());
            fileInputStream.close();
        } catch (IOException | JSONException unused) {
            jSONObject = new JSONObject();
        }
        String strOptString = jSONObject.optString("Fid", null);
        RegistrationStatus registrationStatus = RegistrationStatus.ATTEMPT_MIGRATION;
        int iOptInt = jSONObject.optInt("Status", registrationStatus.ordinal());
        String strOptString2 = jSONObject.optString("AuthToken", null);
        String strOptString3 = jSONObject.optString("RefreshToken", null);
        long jOptLong = jSONObject.optLong("TokenCreationEpochInSecs", 0L);
        long jOptLong2 = jSONObject.optLong("ExpiresInSecs", 0L);
        String strOptString4 = jSONObject.optString("FisError", null);
        int i11 = b.f8510a;
        a.C0090a c0090a = new a.C0090a();
        c0090a.f8508f = 0L;
        c0090a.b(registrationStatus);
        c0090a.f8507e = 0L;
        c0090a.f8504a = strOptString;
        c0090a.b(RegistrationStatus.values()[iOptInt]);
        c0090a.f8506c = strOptString2;
        c0090a.d = strOptString3;
        c0090a.f8508f = Long.valueOf(jOptLong);
        c0090a.f8507e = Long.valueOf(jOptLong2);
        c0090a.f8509g = strOptString4;
        return c0090a.a();
    }
}
