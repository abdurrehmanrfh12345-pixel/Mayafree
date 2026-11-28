package defpackage;

import java.io.IOException;
import java.net.SocketTimeoutException;

/* renamed from: Gp0, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C0687Gp0 extends C0554Fi {
    public final /* synthetic */ C0791Hp0 m;

    public C0687Gp0(C0791Hp0 c0791Hp0) {
        this.m = c0791Hp0;
    }

    @Override // defpackage.C0554Fi
    public final IOException k(IOException iOException) {
        SocketTimeoutException socketTimeoutException = new SocketTimeoutException("timeout");
        if (iOException != null) {
            socketTimeoutException.initCause(iOException);
        }
        return socketTimeoutException;
    }

    @Override // defpackage.C0554Fi
    public final void l() {
        this.m.e(9);
        C0063Ap0 c0063Ap0 = this.m.b;
        synchronized (c0063Ap0) {
            long j = c0063Ap0.c0;
            long j2 = c0063Ap0.b0;
            if (j < j2) {
                return;
            }
            c0063Ap0.b0 = j2 + 1;
            c0063Ap0.d0 = System.nanoTime() + 1000000000;
            c0063Ap0.V.c(new C8668xp0(AbstractC6454oy.g(new StringBuilder(), c0063Ap0.Q, " ping"), 0, c0063Ap0), 0L);
        }
    }

    public final void m() {
        if (j()) {
            throw k(null);
        }
    }
}
