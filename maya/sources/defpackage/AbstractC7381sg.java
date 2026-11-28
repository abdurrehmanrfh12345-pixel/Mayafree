package defpackage;

import android.content.Context;
import android.os.SystemClock;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* renamed from: sg, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC7381sg {
    public static volatile String a;
    public static volatile String b;
    public static volatile long c;
    public static volatile String d;
    public static volatile long f;
    public static volatile Set e = M30.N;
    public static final ExecutorService g = Executors.newSingleThreadExecutor(new ThreadFactoryC2720a3(3));

    public static void a(Context context, String str, boolean z) {
        if (str.equals(context.getPackageName()) || z) {
            return;
        }
        C7996v80 F = C7996v80.b.F(context);
        EnumC7496t80 b2 = F.b();
        String str2 = a;
        if (str2 != null && !str2.equals(str)) {
            C8246w80 c8246w80 = C8246w80.a;
            Set set = AbstractC7746u80.a;
            c8246w80.c("app:".concat(str2), b2);
        }
        a = str;
        if (F.a.getBoolean("app_lock_on", false) && F.a().contains(str)) {
            Set set2 = AbstractC7746u80.a;
            String concat = "app:".concat(str);
            C8246w80 c8246w802 = C8246w80.a;
            if (c8246w802.b(concat)) {
                c8246w802.a(concat);
                return;
            }
            if (TX2.b(d, str)) {
                return;
            }
            long elapsedRealtime = SystemClock.elapsedRealtime();
            if (!TX2.b(b, str) || elapsedRealtime - c >= 700) {
                b = str;
                c = elapsedRealtime;
                g.execute(new D7(3, context.getApplicationContext(), str));
            }
        }
    }
}
