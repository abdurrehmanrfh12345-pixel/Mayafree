package defpackage;

import android.os.Handler;
import java.util.LinkedHashMap;
import java.util.concurrent.TimeUnit;

/* renamed from: Or1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1527Or1 {
    public final long a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public C1527Or1(C4804iM1 c4804iM1, C4275gF2 c4275gF2) {
        long millis = TimeUnit.MINUTES.toMillis(90L);
        this.b = c4804iM1;
        this.c = c4275gF2;
        this.a = millis;
        this.d = new Object();
        this.e = new LinkedHashMap();
    }

    public void a(C92 c92) {
        Runnable runnable;
        synchronized (this.d) {
            runnable = (Runnable) ((LinkedHashMap) this.e).remove(c92);
        }
        if (runnable != null) {
            ((Handler) ((C4804iM1) this.b).O).removeCallbacks(runnable);
        }
    }

    public void b(C92 c92) {
        RunnableC3154bm2 runnableC3154bm2 = new RunnableC3154bm2(0, this, c92);
        synchronized (this.d) {
        }
        C4804iM1 c4804iM1 = (C4804iM1) this.b;
        ((Handler) c4804iM1.O).postDelayed(runnableC3154bm2, this.a);
    }

    public C1527Or1(C6432os1 c6432os1, TG1 tg1, C1631Pr1 c1631Pr1) {
        this.d = c6432os1;
        this.e = c1631Pr1;
        this.b = c6432os1.c;
        this.a = tg1.N;
        String str = c6432os1.e;
        this.c = AbstractC2396Xa2.p(str) ? "application/octet-stream" : str;
    }
}
