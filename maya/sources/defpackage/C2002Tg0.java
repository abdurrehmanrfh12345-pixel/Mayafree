package defpackage;

import android.content.Context;
import java.io.File;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* renamed from: Tg0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2002Tg0 {
    public static final C2002Tg0 a = new Object();
    public static final ScheduledExecutorService b = Executors.newSingleThreadScheduledExecutor(new ThreadFactoryC2720a3(5));
    public static final AtomicBoolean c = new AtomicBoolean(false);
    public static final AtomicBoolean d = new AtomicBoolean(false);
    public static volatile File e;
    public static volatile boolean f;
    public static volatile boolean g;

    public final void a(Context context) {
        if (f) {
            return;
        }
        try {
            File file = new File(context.getFilesDir(), "gemini_budget.json");
            e = file;
            C1074Ki c2 = T03.c(file, new C3071bS(1, 1));
            g = T03.d(c2);
            String str = c2.a;
            if (str != null) {
                C1898Sg0.d.d(new JSONObject(str), System.currentTimeMillis());
            }
        } catch (Throwable unused) {
        }
        f = true;
    }
}
