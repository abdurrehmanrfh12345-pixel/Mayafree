package defpackage;

import android.view.Surface;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public final class NM1 implements InterfaceC7688tu0 {
    public final InterfaceC7688tu0 Q;
    public final Surface R;
    public InterfaceC7374se0 S;
    public final Object N = new Object();
    public int O = 0;
    public boolean P = false;
    public final C2362Ws0 T = new C2362Ws0(this, 1);

    public NM1(InterfaceC7688tu0 interfaceC7688tu0) {
        this.Q = interfaceC7688tu0;
        this.R = interfaceC7688tu0.f();
    }

    @Override // defpackage.InterfaceC7688tu0
    public final int a() {
        int a;
        synchronized (this.N) {
            a = this.Q.a();
        }
        return a;
    }

    @Override // defpackage.InterfaceC7688tu0
    public final int b() {
        int b;
        synchronized (this.N) {
            b = this.Q.b();
        }
        return b;
    }

    public final void c() {
        synchronized (this.N) {
            try {
                this.P = true;
                this.Q.p();
                if (this.O == 0) {
                    close();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.InterfaceC7688tu0
    public final void close() {
        synchronized (this.N) {
            try {
                Surface surface = this.R;
                if (surface != null) {
                    surface.release();
                }
                this.Q.close();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.InterfaceC7688tu0
    public final Surface f() {
        Surface f;
        synchronized (this.N) {
            f = this.Q.f();
        }
        return f;
    }

    @Override // defpackage.InterfaceC7688tu0
    public final InterfaceC7188ru0 k() {
        C2466Xs0 c2466Xs0;
        synchronized (this.N) {
            InterfaceC7188ru0 k = this.Q.k();
            if (k != null) {
                this.O++;
                c2466Xs0 = new C2466Xs0(k);
                c2466Xs0.c(this.T);
            } else {
                c2466Xs0 = null;
            }
        }
        return c2466Xs0;
    }

    @Override // defpackage.InterfaceC7688tu0
    public final int m() {
        int m;
        synchronized (this.N) {
            m = this.Q.m();
        }
        return m;
    }

    @Override // defpackage.InterfaceC7688tu0
    public final void p() {
        synchronized (this.N) {
            this.Q.p();
        }
    }

    @Override // defpackage.InterfaceC7688tu0
    public final void q(InterfaceC7438su0 interfaceC7438su0, Executor executor) {
        synchronized (this.N) {
            this.Q.q(new C0922Iw(5, this, interfaceC7438su0), executor);
        }
    }

    @Override // defpackage.InterfaceC7688tu0
    public final int u() {
        int u;
        synchronized (this.N) {
            u = this.Q.u();
        }
        return u;
    }

    @Override // defpackage.InterfaceC7688tu0
    public final InterfaceC7188ru0 x() {
        C2466Xs0 c2466Xs0;
        synchronized (this.N) {
            InterfaceC7188ru0 x = this.Q.x();
            if (x != null) {
                this.O++;
                c2466Xs0 = new C2466Xs0(x);
                c2466Xs0.c(this.T);
            } else {
                c2466Xs0 = null;
            }
        }
        return c2466Xs0;
    }
}
