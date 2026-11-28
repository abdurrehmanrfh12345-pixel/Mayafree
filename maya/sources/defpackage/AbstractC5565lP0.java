package defpackage;

import android.os.Handler;
import android.os.Looper;

/* renamed from: lP0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC5565lP0 {
    public static volatile Handler a;
    public static final R50 b = new R50("NO_DECISION", 2);

    /* JADX WARN: Type inference failed for: r0v0, types: [Vb2, Xz0] */
    public static C2192Vb2 a() {
        return new C2494Xz0(null);
    }

    public static Handler b() {
        if (a != null) {
            return a;
        }
        synchronized (AbstractC5565lP0.class) {
            try {
                if (a == null) {
                    a = DT2.b(Looper.getMainLooper());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return a;
    }

    public static final void c(InterfaceC5580lT interfaceC5580lT, Throwable th) {
        try {
            InterfaceC6080nT interfaceC6080nT = (InterfaceC6080nT) interfaceC5580lT.P(C7562tO2.Q);
            if (interfaceC6080nT != null) {
                interfaceC6080nT.R(interfaceC5580lT, th);
            } else {
                AbstractC4508hB0.m(interfaceC5580lT, th);
            }
        } catch (Throwable th2) {
            if (th != th2) {
                RuntimeException runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th2);
                AbstractC4817iP2.c(runtimeException, th);
                th = runtimeException;
            }
            AbstractC4508hB0.m(interfaceC5580lT, th);
        }
    }

    public static final Object d(InterfaceC0959Jf0 interfaceC0959Jf0, CS cs) {
        C1254Mb0 c1254Mb0 = new C1254Mb0(cs.h(), cs, 1);
        return DQ2.j(c1254Mb0, c1254Mb0, interfaceC0959Jf0);
    }
}
