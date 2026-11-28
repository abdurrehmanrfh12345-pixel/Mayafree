package defpackage;

import java.io.File;

/* renamed from: Id0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0847Id0 extends N implements InterfaceC6080nT {
    public final /* synthetic */ int O = 1;

    public /* synthetic */ C0847Id0(InterfaceC5330kT interfaceC5330kT) {
        super(interfaceC5330kT);
    }

    private final void s0(InterfaceC5580lT interfaceC5580lT, Throwable th) {
    }

    @Override // defpackage.InterfaceC6080nT
    public final void R(InterfaceC5580lT interfaceC5580lT, Throwable th) {
        switch (this.O) {
            case 0:
                return;
            default:
                try {
                    File file = W5.a;
                    String simpleName = th.getClass().getSimpleName();
                    String message = th.getMessage();
                    W5.c("AUDIO coroutine died " + simpleName + ": " + (message != null ? AbstractC1564Pa2.p0(120, message) : null));
                    return;
                } catch (Throwable unused) {
                    return;
                }
        }
    }

    public C0847Id0(C1552Ox2 c1552Ox2) {
        super(C7562tO2.Q);
    }
}
