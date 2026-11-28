package defpackage;

import android.app.ActivityManager;
import android.content.Context;
import android.net.ConnectivityManager;
import android.os.Build;
import com.getmaya.android.core.MayaForegroundService;
import java.io.File;
import java.util.List;

/* renamed from: d81, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3494d81 {
    public static final C3494d81 a = new Object();
    public static final AS b = AbstractC5815mP0.a(AbstractC6588pV.c(AbstractC5565lP0.a(), AbstractC7349sY.b));
    public static volatile C7680ts0 c;
    public static volatile boolean d;

    public static int a(Context context, Long l) {
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        activityManager.getMemoryInfo(memoryInfo);
        List K = AbstractC6140ni.K(Build.SUPPORTED_ABIS);
        long j = memoryInfo.totalMem;
        boolean isLowRamDevice = activityManager.isLowRamDevice();
        if (!K.contains("arm64-v8a")) {
            return 2;
        }
        if (isLowRamDevice) {
            return 4;
        }
        if (1 > j || j >= 5500000000L) {
            return (l == null || l.longValue() <= 400) ? 1 : 5;
        }
        return 3;
    }

    public static EnumC7743u71 b(int i, Context context, boolean z, boolean z2) {
        Context applicationContext = context.getApplicationContext();
        C71 c71 = C71.o;
        if (c71.g(applicationContext)) {
            File c2 = c71.c(applicationContext);
            if (new File(c2, "model.onnx").isFile() && new File(c2, "model.onnx_data").isFile() && new File(c2, "tokenizer.bin").isFile() && !d) {
                d = true;
                c71.d(applicationContext, false, C7294sK0.q0);
            }
        }
        EnumC5732m41 enumC5732m41 = (EnumC5732m41) MayaForegroundService.E5.N.getValue();
        boolean z3 = (enumC5732m41 == EnumC5732m41.N || enumC5732m41 == EnumC5732m41.R) ? false : true;
        Object systemService = applicationContext.getSystemService("connectivity");
        ConnectivityManager connectivityManager = systemService instanceof ConnectivityManager ? (ConnectivityManager) systemService : null;
        boolean isActiveNetworkMetered = connectivityManager != null ? connectivityManager.isActiveNetworkMetered() : true;
        int a2 = a(applicationContext, null);
        boolean z4 = d(applicationContext) != null;
        boolean z5 = applicationContext.getSharedPreferences("memsearch", 0).getBoolean("fetched_slow", false);
        EnumC7743u71 enumC7743u71 = EnumC7743u71.FETCH;
        EnumC7743u71 enumC7743u712 = z4 ? EnumC7743u71.HAVE_IT : a2 != 1 ? EnumC7743u71.DEVICE : z5 ? EnumC7743u71.SLOW_BEFORE : !z ? EnumC7743u71.FREE : z3 ? EnumC7743u71.IN_SESSION : (z2 || i >= 12) ? enumC7743u71 : EnumC7743u71.FEW_ITEMS;
        if (enumC7743u712 == enumC7743u71) {
            File file = W5.a;
            W5.c("MEMSEARCH fetch start items=" + i + " user=" + z2 + " metered=" + isActiveNetworkMetered);
            c71.d(applicationContext, z2, new C5982n41(2, c71, applicationContext));
        } else if (z2) {
            File file2 = W5.a;
            YK1.d("MEMSEARCH fetch refused verdict=", enumC7743u712.N);
        }
        return enumC7743u712;
    }

    public static Long c(Context context) {
        long j = context.getSharedPreferences("memsearch", 0).getLong("warm_ms", -1L);
        Long valueOf = Long.valueOf(j);
        if (j >= 0) {
            String string = context.getSharedPreferences("memsearch", 0).getString("warm_tag", null);
            File d2 = d(context);
            if (TX2.b(string, d2 != null ? AbstractC7062rO2.j(d2) : null)) {
                return valueOf;
            }
        }
        return null;
    }

    public static File d(Context context) {
        File externalFilesDir = context.getApplicationContext().getExternalFilesDir(null);
        if (externalFilesDir == null) {
            externalFilesDir = context.getApplicationContext().getFilesDir();
        }
        File file = new File(externalFilesDir, "memsearch");
        if (AbstractC7062rO2.b(file)) {
            return file;
        }
        C71 c71 = C71.o;
        if (c71.g(context) && AbstractC7062rO2.b(c71.c(context))) {
            return c71.c(context);
        }
        return null;
    }
}
