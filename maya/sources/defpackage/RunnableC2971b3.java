package defpackage;

import android.content.Context;
import java.io.File;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: b3, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC2971b3 implements Runnable {
    public final /* synthetic */ int N;
    public final /* synthetic */ Context O;

    public /* synthetic */ RunnableC2971b3(Context context, int i) {
        this.N = i;
        this.O = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = 5;
        switch (this.N) {
            case 0:
                Context context = this.O;
                C3973f3 c3973f3 = C3973f3.o;
                if (!c3973f3.g(context)) {
                    c3973f3.d(context, false, new E0(context, 4));
                    return;
                }
                String f = c3973f3.f(context);
                C3472d3 c3472d3 = C3722e3.b;
                if (!TX2.b(c3472d3 != null ? c3472d3.b : null, f)) {
                    AtomicBoolean atomicBoolean = C3722e3.c;
                    if (atomicBoolean.compareAndSet(false, true)) {
                        try {
                            C3722e3 c3722e3 = C3722e3.a;
                            C3722e3.a(context);
                            atomicBoolean.set(false);
                        } catch (Throwable th) {
                            C3722e3.c.set(false);
                            throw th;
                        }
                    }
                }
                c3973f3.d(context, false, new E0(context, i));
                return;
            case 1:
                try {
                    C2313Wg.b.s(this.O).a.edit().putInt("voice_strikes", 0).commit();
                    return;
                } catch (Throwable unused) {
                    return;
                }
            case 2:
                Context context2 = this.O;
                synchronized (C0767Hj0.W) {
                    C3923er0 c3923er0 = C3923er0.o;
                    C5427kr0 c5427kr0 = C5427kr0.o;
                    if (c3923er0 == c5427kr0) {
                        return;
                    }
                    if (C0767Hj0.Y == 0 || C0767Hj0.a0 != c5427kr0) {
                        if (c3923er0.g(context2)) {
                            File c = c5427kr0.c(context2);
                            if (c.exists()) {
                                AbstractC1250Ma0.f(c);
                            }
                            return;
                        }
                        return;
                    }
                    return;
                }
            case 3:
                Context context3 = this.O;
                C5744m71 c5744m71 = C2586Yw0.a;
                try {
                    C2586Yw0.m(context3, YO2.g("V+VWCrcycZxjsgD7OczieEv8QwOlJjHdfb4C/w=="));
                    return;
                } catch (Throwable unused2) {
                    return;
                }
            case 4:
                new ThreadPoolExecutor(0, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue()).execute(new RunnableC2971b3(this.O, i));
                return;
            case 5:
                HO2.l(this.O, new ExecutorC2109Uh(1), HO2.a, false);
                return;
            default:
                Context context4 = this.O;
                C9170zp2 c9170zp2 = C9170zp2.o;
                if (!c9170zp2.g(context4)) {
                    c9170zp2.d(context4, false, new XX1(context4, 10));
                    return;
                }
                String f2 = c9170zp2.f(context4);
                C3472d3 c3472d32 = C8170vp2.O;
                if (!TX2.b(c3472d32 != null ? c3472d32.b : null, f2)) {
                    AtomicBoolean atomicBoolean2 = C8170vp2.P;
                    if (atomicBoolean2.compareAndSet(false, true)) {
                        try {
                            C8170vp2 c8170vp2 = C8170vp2.N;
                            C8170vp2.d(context4);
                            atomicBoolean2.set(false);
                        } catch (Throwable th2) {
                            C8170vp2.P.set(false);
                            throw th2;
                        }
                    }
                }
                c9170zp2.d(context4, false, new XX1(context4, 11));
                return;
        }
    }
}
