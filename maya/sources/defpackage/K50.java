package defpackage;

import java.io.IOException;
import java.net.ProtocolException;

/* loaded from: classes2.dex */
public final class K50 implements InterfaceC4856iZ1 {
    public final InterfaceC4856iZ1 N;
    public final long O;
    public boolean P;
    public long Q;
    public boolean R;
    public final /* synthetic */ M50 S;

    public K50(M50 m50, InterfaceC4856iZ1 interfaceC4856iZ1, long j) {
        this.S = m50;
        this.N = interfaceC4856iZ1;
        this.O = j;
    }

    public final void c() {
        this.N.close();
    }

    @Override // defpackage.InterfaceC4856iZ1, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.R) {
            return;
        }
        this.R = true;
        long j = this.O;
        if (j != -1 && this.Q != j) {
            throw new ProtocolException("unexpected end of stream");
        }
        try {
            c();
            d(null);
        } catch (IOException e) {
            throw d(e);
        }
    }

    public final IOException d(IOException iOException) {
        if (this.P) {
            return iOException;
        }
        this.P = true;
        return this.S.a(false, true, iOException);
    }

    @Override // defpackage.InterfaceC4856iZ1
    public final C3655dm2 f() {
        return this.N.f();
    }

    @Override // defpackage.InterfaceC4856iZ1, java.io.Flushable
    public final void flush() {
        try {
            g();
        } catch (IOException e) {
            throw d(e);
        }
    }

    public final void g() {
        this.N.flush();
    }

    @Override // defpackage.InterfaceC4856iZ1
    public final void j(C1945Ss c1945Ss, long j) {
        if (!(!this.R)) {
            throw new IllegalStateException("closed".toString());
        }
        long j2 = this.O;
        if (j2 != -1 && this.Q + j > j2) {
            StringBuilder f = AbstractC8232w42.f(j2, "expected ", " bytes but received ");
            f.append(this.Q + j);
            throw new ProtocolException(f.toString());
        }
        try {
            this.N.j(c1945Ss, j);
            this.Q += j;
        } catch (IOException e) {
            throw d(e);
        }
    }

    public final String toString() {
        return K50.class.getSimpleName() + '(' + this.N + ')';
    }
}
