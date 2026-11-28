package defpackage;

import android.content.Context;
import java.io.File;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public abstract class W5 {
    public static File a;
    public static final ConcurrentLinkedQueue b = new ConcurrentLinkedQueue();
    public static final AtomicInteger c = new AtomicInteger(0);
    public static final AtomicBoolean d = new AtomicBoolean(false);
    public static final AS e;

    static {
        C2192Vb2 a2 = AbstractC5565lP0.a();
        AbstractC7349sY.b.getClass();
        e = AbstractC5815mP0.a(AbstractC6588pV.c(a2, C0901Iq2.O.v0(1)));
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [vd2, Jf0] */
    public static void a() {
        if (d.compareAndSet(false, true)) {
            KX2.d(e, null, 0, new AbstractC8122vd2(2, null), 3);
        }
    }

    public static void b(Context context) {
        if (a == null) {
            a = new File(context.getExternalFilesDir(null), "agent_trace.log");
        }
    }

    public static void c(String str) {
        if (a == null) {
            return;
        }
        AtomicInteger atomicInteger = c;
        if (atomicInteger.get() >= 4000) {
            return;
        }
        b.add((System.currentTimeMillis() % 1000000) + " " + str + "\n");
        atomicInteger.incrementAndGet();
        a();
    }
}
