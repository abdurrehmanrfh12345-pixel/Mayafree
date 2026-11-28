package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;

/* renamed from: pI0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6537pI0 implements InterfaceC8786yI0, InterfaceC2689Zw {
    public final InterfaceC9036zI0 O;
    public final C0306Cy P;
    public final Object N = new Object();
    public boolean Q = false;

    public C6537pI0(InterfaceC9036zI0 interfaceC9036zI0, C0306Cy c0306Cy) {
        this.O = interfaceC9036zI0;
        this.P = c0306Cy;
        if (interfaceC9036zI0.f().d.a(EnumC6037nI0.Q)) {
            c0306Cy.o();
        } else {
            c0306Cy.t();
        }
        interfaceC9036zI0.f().a(this);
    }

    @Override // defpackage.InterfaceC2689Zw
    public final InterfaceC0822Hx a() {
        return this.P.d0;
    }

    public final void c(InterfaceC7449sx interfaceC7449sx) {
        C0306Cy c0306Cy = this.P;
        synchronized (c0306Cy.X) {
            try {
                C4804iM1 c4804iM1 = AbstractC7699tx.a;
                if (!c0306Cy.R.isEmpty() && !((C5151jl) ((C4804iM1) c0306Cy.W).O).equals((C5151jl) c4804iM1.O)) {
                    throw new IllegalStateException("Need to unbind all use cases before binding with extension enabled");
                }
                c0306Cy.W = c4804iM1;
                AbstractC8232w42.l(c4804iM1.d(InterfaceC7449sx.c, null));
                c0306Cy.c0.getClass();
                c0306Cy.N.c(c0306Cy.W);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void o(List list) {
        synchronized (this.N) {
            C0306Cy c0306Cy = this.P;
            synchronized (c0306Cy.X) {
                LinkedHashSet linkedHashSet = new LinkedHashSet(c0306Cy.R);
                linkedHashSet.addAll(list);
                try {
                    c0306Cy.A(linkedHashSet, false);
                } catch (IllegalArgumentException e) {
                    throw new Exception(e.getMessage());
                }
            }
        }
    }

    @InterfaceC0360Dl1(EnumC5787mI0.ON_DESTROY)
    public void onDestroy(InterfaceC9036zI0 interfaceC9036zI0) {
        synchronized (this.N) {
            C0306Cy c0306Cy = this.P;
            c0306Cy.y((ArrayList) c0306Cy.w());
        }
    }

    @InterfaceC0360Dl1(EnumC5787mI0.ON_PAUSE)
    public void onPause(InterfaceC9036zI0 interfaceC9036zI0) {
        this.P.N.b(false);
    }

    @InterfaceC0360Dl1(EnumC5787mI0.ON_RESUME)
    public void onResume(InterfaceC9036zI0 interfaceC9036zI0) {
        this.P.N.b(true);
    }

    @InterfaceC0360Dl1(EnumC5787mI0.ON_START)
    public void onStart(InterfaceC9036zI0 interfaceC9036zI0) {
        synchronized (this.N) {
            try {
                if (!this.Q) {
                    this.P.o();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @InterfaceC0360Dl1(EnumC5787mI0.ON_STOP)
    public void onStop(InterfaceC9036zI0 interfaceC9036zI0) {
        synchronized (this.N) {
            try {
                if (!this.Q) {
                    this.P.t();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final InterfaceC9036zI0 p() {
        InterfaceC9036zI0 interfaceC9036zI0;
        synchronized (this.N) {
            interfaceC9036zI0 = this.O;
        }
        return interfaceC9036zI0;
    }

    public final List q() {
        List unmodifiableList;
        synchronized (this.N) {
            unmodifiableList = Collections.unmodifiableList(this.P.w());
        }
        return unmodifiableList;
    }

    public final void r() {
        synchronized (this.N) {
            try {
                if (this.Q) {
                    return;
                }
                onStop(this.O);
                this.Q = true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void s() {
        synchronized (this.N) {
            try {
                if (this.Q) {
                    this.Q = false;
                    if (this.O.f().d.a(EnumC6037nI0.Q)) {
                        onStart(this.O);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
