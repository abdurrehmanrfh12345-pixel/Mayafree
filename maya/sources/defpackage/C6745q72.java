package defpackage;

import android.content.Context;
import java.io.InputStream;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: q72, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6745q72 {
    public static volatile Context d;
    public static volatile String e;
    public static volatile C1905Si f;
    public static volatile AD0 g;
    public static volatile int i;
    public static final C6745q72 a = new Object();
    public static final int[] b = {13, 14, 15, 16, 17, 18};
    public static final int[] c = {19, 20, 21, 22};
    public static final AtomicInteger h = new AtomicInteger(0);
    public static final ExecutorService j = Executors.newSingleThreadExecutor(new ThreadFactoryC2720a3(12));

    public static AD0 a(Context context, InterfaceC0543Ff0 interfaceC0543Ff0) {
        try {
            InputStream open = context.getAssets().open("hasi/laugh_head.bin");
            try {
                byte[] bArr = AD0.h;
                AD0 c2 = FY2.c(TX2.g(open));
                PZ2.s(open, null);
                return c2;
            } finally {
            }
        } catch (Throwable th) {
            String simpleName = th.getClass().getSimpleName();
            String message = th.getMessage();
            if (message == null) {
                message = "";
            }
            interfaceC0543Ff0.l("HASI head unavailable: " + simpleName + ": " + AbstractC1564Pa2.p0(120, message));
            return null;
        }
    }

    public static Future b(final long j2, final float[] fArr) {
        AtomicInteger atomicInteger = h;
        if (atomicInteger.incrementAndGet() > 6) {
            atomicInteger.decrementAndGet();
            i++;
            return null;
        }
        try {
            return j.submit(new Callable() { // from class: n72
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    float[] fArr2 = fArr;
                    long j3 = j2;
                    C2338Wm0 c2338Wm0 = null;
                    try {
                        C1905Si c1905Si = C6745q72.f;
                        if (c1905Si != null) {
                            c2338Wm0 = c1905Si.d(j3, fArr2);
                        }
                    } catch (Throwable unused) {
                    }
                    C6745q72.h.decrementAndGet();
                    return c2338Wm0;
                }
            });
        } catch (Throwable unused) {
            h.decrementAndGet();
            return null;
        }
    }
}
