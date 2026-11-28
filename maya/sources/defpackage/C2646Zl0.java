package defpackage;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.CancellationException;

/* renamed from: Zl0, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C2646Zl0 extends AbstractC5830mT implements InterfaceC6842qW {
    public final Handler O;
    public final String P;
    public final boolean Q;
    public final C2646Zl0 R;

    public C2646Zl0(Handler handler, String str, boolean z) {
        this.O = handler;
        this.P = str;
        this.Q = z;
        this.R = z ? this : new C2646Zl0(handler, str, true);
    }

    @Override // defpackage.InterfaceC6842qW
    public final BY c0(long j, final Runnable runnable, InterfaceC5580lT interfaceC5580lT) {
        if (this.O.postDelayed(runnable, BU2.i(j, 4611686018427387903L))) {
            return new BY() { // from class: Yl0
                @Override // defpackage.BY
                public final void a() {
                    C2646Zl0.this.O.removeCallbacks(runnable);
                }
            };
        }
        v0(interfaceC5580lT, runnable);
        return C0756Hg1.N;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C2646Zl0) {
            C2646Zl0 c2646Zl0 = (C2646Zl0) obj;
            if (c2646Zl0.O == this.O && c2646Zl0.Q == this.Q) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return System.identityHashCode(this.O) ^ (this.Q ? 1231 : 1237);
    }

    @Override // defpackage.AbstractC5830mT
    public final void s0(InterfaceC5580lT interfaceC5580lT, Runnable runnable) {
        if (this.O.post(runnable)) {
            return;
        }
        v0(interfaceC5580lT, runnable);
    }

    @Override // defpackage.AbstractC5830mT
    public final String toString() {
        C2646Zl0 c2646Zl0;
        String str;
        RV rv = AbstractC7349sY.a;
        C2646Zl0 c2646Zl02 = AbstractC5315kP0.a;
        if (this == c2646Zl02) {
            str = "Dispatchers.Main";
        } else {
            try {
                c2646Zl0 = c2646Zl02.R;
            } catch (UnsupportedOperationException unused) {
                c2646Zl0 = null;
            }
            str = this == c2646Zl0 ? "Dispatchers.Main.immediate" : null;
        }
        if (str != null) {
            return str;
        }
        String str2 = this.P;
        if (str2 == null) {
            str2 = this.O.toString();
        }
        return this.Q ? AbstractC5894mj.j(str2, ".immediate") : str2;
    }

    @Override // defpackage.AbstractC5830mT
    public final boolean u0() {
        return (this.Q && TX2.b(Looper.myLooper(), this.O.getLooper())) ? false : true;
    }

    public final void v0(InterfaceC5580lT interfaceC5580lT, Runnable runnable) {
        AbstractC3599dY2.b(interfaceC5580lT, new CancellationException("The task was rejected, the handler underlying the dispatcher '" + this + "' was closed"));
        AbstractC7349sY.b.s0(interfaceC5580lT, runnable);
    }

    @Override // defpackage.InterfaceC6842qW
    public final void w(long j, C1865Ry c1865Ry) {
        RunnableC2622Zf0 runnableC2622Zf0 = new RunnableC2622Zf0(7, c1865Ry, this);
        if (this.O.postDelayed(runnableC2622Zf0, BU2.i(j, 4611686018427387903L))) {
            c1865Ry.y(new C80(6, this, runnableC2622Zf0));
        } else {
            v0(c1865Ry.R, runnableC2622Zf0);
        }
    }

    public C2646Zl0(Handler handler) {
        this(handler, null, false);
    }
}
