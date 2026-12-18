package qb;

import android.os.Process;
import android.os.StrictMode;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public static String f15534a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static int f15535b;

    public static String a() throws Throwable {
        String strTrim;
        if (f15534a == null) {
            int iMyPid = f15535b;
            if (iMyPid == 0) {
                iMyPid = Process.myPid();
                f15535b = iMyPid;
            }
            String str = null;
            BufferedReader bufferedReader = null;
            BufferedReader bufferedReader2 = null;
            if (iMyPid > 0) {
                try {
                    String str2 = "/proc/" + iMyPid + "/cmdline";
                    StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
                    try {
                        BufferedReader bufferedReader3 = new BufferedReader(new FileReader(str2));
                        StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                        try {
                            String line = bufferedReader3.readLine();
                            com.google.android.gms.common.internal.l.h(line);
                            strTrim = line.trim();
                        } catch (IOException unused) {
                            strTrim = null;
                        } catch (Throwable th2) {
                            th = th2;
                            bufferedReader2 = bufferedReader3;
                            g.a(bufferedReader2);
                            throw th;
                        }
                        bufferedReader = bufferedReader3;
                        g.a(bufferedReader);
                        str = strTrim;
                    } catch (Throwable th3) {
                        StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                        throw th3;
                    }
                } catch (IOException unused2) {
                    strTrim = null;
                } catch (Throwable th4) {
                    th = th4;
                }
            }
            f15534a = str;
        }
        return f15534a;
    }
}
