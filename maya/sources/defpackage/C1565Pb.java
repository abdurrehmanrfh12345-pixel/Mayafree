package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* renamed from: Pb, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1565Pb implements InterfaceC8849yY {
    public final /* synthetic */ int a;

    public /* synthetic */ C1565Pb(int i) {
        this.a = i;
    }

    private final void b() {
    }

    private final void c() {
    }

    private final void d() {
    }

    private final void e() {
    }

    private final void f() {
    }

    @Override // defpackage.InterfaceC8849yY
    public final void a() {
        C3699dy c3699dy;
        HN1 hn1;
        switch (this.a) {
            case 0:
                return;
            case 1:
                AbstractC8106vZ2.a = null;
                return;
            case 2:
            case 3:
            case 4:
                return;
            case 5:
                C3160bo0 c3160bo0 = MayaForegroundService.p5;
                MayaForegroundService.c6 = false;
                M92 m92 = MayaForegroundService.X5;
                Boolean bool = Boolean.FALSE;
                m92.getClass();
                m92.j(null, bool);
                MayaForegroundService mayaForegroundService = MayaForegroundService.V5;
                if (mayaForegroundService != null && (hn1 = mayaForegroundService.G4) != null) {
                    synchronized (hn1) {
                        hn1.a = Long.MIN_VALUE;
                        hn1.e = null;
                        hn1.i = null;
                    }
                }
                MayaForegroundService mayaForegroundService2 = MayaForegroundService.V5;
                if (mayaForegroundService2 != null && (c3699dy = mayaForegroundService2.S) != null) {
                    c3699dy.o = null;
                    ZB1 zb1 = c3699dy.i;
                    if (zb1 != null) {
                        zb1.E(null);
                    }
                }
                MayaForegroundService mayaForegroundService3 = MayaForegroundService.V5;
                if (mayaForegroundService3 != null) {
                    mayaForegroundService3.T2();
                    return;
                }
                return;
            default:
                return;
        }
    }
}
