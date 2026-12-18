package a8;

import android.os.Environment;
import android.os.StatFs;

/* JADX INFO: loaded from: classes.dex */
public final class d {
    public static long a() {
        try {
            StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
            long availableBlocksLong = statFs.getAvailableBlocksLong() * statFs.getBlockSizeLong();
            if (availableBlocksLong > 0) {
                return availableBlocksLong;
            }
            return 100L;
        } catch (Error e4) {
            e4.printStackTrace();
            return 100L;
        } catch (Exception e10) {
            e10.printStackTrace();
            return 100L;
        }
    }
}
