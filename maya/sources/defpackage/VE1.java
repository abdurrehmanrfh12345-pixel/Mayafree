package defpackage;

import java.io.Closeable;

/* loaded from: classes2.dex */
public final class VE1 implements Closeable {
    public final InterfaceC5434kt N;
    public final InterfaceC5183jt O;
    public final /* synthetic */ M50 P;

    public VE1(PE1 pe1, OE1 oe1, M50 m50) {
        this.P = m50;
        this.N = pe1;
        this.O = oe1;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.P.a(true, true, null);
    }
}
