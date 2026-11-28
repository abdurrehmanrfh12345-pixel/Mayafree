package defpackage;

import android.os.Handler;
import java.util.concurrent.Executor;

/* renamed from: Hy, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0826Hy implements InterfaceC5134jg2 {
    public static final C2641Zk O = new C2641Zk(null, "camerax.core.appConfig.cameraFactoryProvider", C1961Sw.class);
    public static final C2641Zk P = new C2641Zk(null, "camerax.core.appConfig.deviceSurfaceManagerProvider", C2065Tw.class);
    public static final C2641Zk Q = new C2641Zk(null, "camerax.core.appConfig.useCaseConfigFactoryProvider", C1961Sw.class);
    public static final C2641Zk R = new C2641Zk(null, "camerax.core.appConfig.cameraExecutor", Executor.class);
    public static final C2641Zk S = new C2641Zk(null, "camerax.core.appConfig.schedulerHandler", Handler.class);
    public static final C2641Zk T = new C2641Zk(null, "camerax.core.appConfig.minimumLoggingLevel", Integer.TYPE);
    public static final C2641Zk U = new C2641Zk(null, "camerax.core.appConfig.availableCamerasLimiter", C6204ny.class);
    public final C7411sn1 N;

    public C0826Hy(C7411sn1 c7411sn1) {
        this.N = c7411sn1;
    }

    @Override // defpackage.JE1
    public final InterfaceC5814mP c() {
        return this.N;
    }

    public final C6204ny e() {
        Object obj;
        C2641Zk c2641Zk = U;
        C7411sn1 c7411sn1 = this.N;
        c7411sn1.getClass();
        try {
            obj = c7411sn1.h(c2641Zk);
        } catch (IllegalArgumentException unused) {
            obj = null;
        }
        return (C6204ny) obj;
    }

    public final C1961Sw g() {
        Object obj;
        C2641Zk c2641Zk = O;
        C7411sn1 c7411sn1 = this.N;
        c7411sn1.getClass();
        try {
            obj = c7411sn1.h(c2641Zk);
        } catch (IllegalArgumentException unused) {
            obj = null;
        }
        return (C1961Sw) obj;
    }

    public final C2065Tw m() {
        Object obj;
        C2641Zk c2641Zk = P;
        C7411sn1 c7411sn1 = this.N;
        c7411sn1.getClass();
        try {
            obj = c7411sn1.h(c2641Zk);
        } catch (IllegalArgumentException unused) {
            obj = null;
        }
        return (C2065Tw) obj;
    }

    public final C1961Sw o() {
        Object obj;
        C2641Zk c2641Zk = Q;
        C7411sn1 c7411sn1 = this.N;
        c7411sn1.getClass();
        try {
            obj = c7411sn1.h(c2641Zk);
        } catch (IllegalArgumentException unused) {
            obj = null;
        }
        return (C1961Sw) obj;
    }
}
