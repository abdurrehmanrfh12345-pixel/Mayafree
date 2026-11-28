package defpackage;

import java.io.Closeable;

/* renamed from: lN1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5558lN1 implements InterfaceC8286wI0, Closeable {
    public final String N;
    public final C5308kN1 O;
    public boolean P;

    public C5558lN1(String str, C5308kN1 c5308kN1) {
        this.N = str;
        this.O = c5308kN1;
    }

    public final void c(H50 h50, BI0 bi0) {
        if (!(!this.P)) {
            throw new IllegalStateException("Already attached to lifecycleOwner".toString());
        }
        this.P = true;
        bi0.a(this);
        h50.e(this.N, this.O.e);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }

    @Override // defpackage.InterfaceC8286wI0
    public final void w(InterfaceC9036zI0 interfaceC9036zI0, EnumC5787mI0 enumC5787mI0) {
        if (enumC5787mI0 == EnumC5787mI0.ON_DESTROY) {
            this.P = false;
            interfaceC9036zI0.f().f(this);
        }
    }
}
