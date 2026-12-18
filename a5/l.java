package a5;

import android.content.Context;
import com.google.android.gms.internal.measurement.zzo;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.security.SecureRandom;
import java.util.Map;
import net.lingala.zip4j.exception.ZipException;
import wb.f4;
import wb.u6;

/* JADX INFO: loaded from: classes.dex */
public final class l implements d5.d, l8.b, bb.d, zzo, ai.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f128a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f129b;

    public /* synthetic */ l() {
        this.f128a = new ByteArrayOutputStream(512);
        this.f129b = new DataOutputStream((ByteArrayOutputStream) this.f128a);
    }

    public /* synthetic */ l(Object obj, Object obj2) {
        this.f128a = obj;
        this.f129b = obj2;
    }

    public /* synthetic */ l(f4 f4Var, String str) {
        this.f129b = f4Var;
        this.f128a = str;
    }

    public /* synthetic */ l(u6 u6Var) {
        this.f129b = u6Var;
    }

    @Override // d5.d
    public final void a(d5.c cVar) {
        double dFloatValue;
        long jLongValue;
        int iIntValue;
        Object[] objArr = (Object[]) this.f129b;
        if (objArr == null) {
            return;
        }
        int length = objArr.length;
        int i10 = 0;
        while (i10 < length) {
            Object obj = objArr[i10];
            i10++;
            if (obj == null) {
                cVar.E(i10);
            } else if (obj instanceof byte[]) {
                cVar.x(i10, (byte[]) obj);
            } else {
                if (obj instanceof Float) {
                    dFloatValue = ((Float) obj).floatValue();
                } else if (obj instanceof Double) {
                    dFloatValue = ((Double) obj).doubleValue();
                } else {
                    if (obj instanceof Long) {
                        jLongValue = ((Long) obj).longValue();
                    } else {
                        if (obj instanceof Integer) {
                            iIntValue = ((Integer) obj).intValue();
                        } else if (obj instanceof Short) {
                            iIntValue = ((Short) obj).shortValue();
                        } else if (obj instanceof Byte) {
                            iIntValue = ((Byte) obj).byteValue();
                        } else if (obj instanceof String) {
                            cVar.j(i10, (String) obj);
                        } else {
                            if (!(obj instanceof Boolean)) {
                                throw new IllegalArgumentException("Cannot bind " + obj + " at index " + i10 + " Supported types: null, byte[], float, double, long, int, short, byte, string");
                            }
                            jLongValue = ((Boolean) obj).booleanValue() ? 1L : 0L;
                        }
                        jLongValue = iIntValue;
                    }
                    cVar.s(i10, jLongValue);
                }
                cVar.C(dFloatValue, i10);
            }
        }
    }

    @Override // ai.d
    public final int b(int i10, int i11, byte[] bArr) throws ZipException {
        if (i11 < 0) {
            throw new ZipException("invalid length specified to decrpyt data");
        }
        for (int i12 = i10; i12 < i10 + i11; i12++) {
            byte b10 = bArr[i12];
            byte bA = (byte) ((((bi.b) this.f128a).a() & 255) ^ b10);
            ((bi.b) this.f128a).c(b10);
            bArr[i12] = bA;
        }
        return i11;
    }

    @Override // dh.a
    public final Object get() {
        return new k8.i((Context) ((dh.a) this.f128a).get(), (k8.g) ((dh.a) this.f129b).get());
    }

    @Override // d5.d
    public final String h() {
        return (String) this.f128a;
    }

    @Override // com.google.android.gms.internal.measurement.zzo
    public final String zza(String str) {
        Map map = (Map) ((f4) this.f129b).d.getOrDefault((String) this.f128a, null);
        if (map == null || !map.containsKey(str)) {
            return null;
        }
        return (String) map.get(str);
    }

    public l(char[] cArr, long j10) throws ZipException {
        bi.b bVar = new bi.b();
        this.f128a = bVar;
        if (cArr == null || cArr.length <= 0) {
            throw new ZipException("input password is null or empty, cannot initialize standard encrypter");
        }
        bVar.b(cArr);
        byte[] bArr = new byte[12];
        SecureRandom secureRandom = new SecureRandom();
        for (int i10 = 0; i10 < 12; i10++) {
            byte bNextInt = (byte) secureRandom.nextInt(256);
            byte bA = (byte) ((((bi.b) this.f128a).a() & 255) ^ bNextInt);
            ((bi.b) this.f128a).c(bNextInt);
            bArr[i10] = bA;
        }
        this.f129b = bArr;
        ((bi.b) this.f128a).b(cArr);
        byte[] bArr2 = (byte[]) this.f129b;
        bArr2[11] = (byte) (j10 >>> 24);
        bArr2[10] = (byte) (j10 >>> 16);
        b(0, bArr2.length, bArr2);
    }
}
