package defpackage;

/* renamed from: lz0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC5709lz0 extends AbstractC0112Bb1 implements OD0 {
    public abstract long Q0(F61 f61, long j);

    public abstract boolean R0();

    @Override // defpackage.OD0
    public int b(InterfaceC5459kz0 interfaceC5459kz0, F61 f61, int i) {
        return f61.d0(i);
    }

    @Override // defpackage.OD0
    public int c(InterfaceC5459kz0 interfaceC5459kz0, F61 f61, int i) {
        return f61.X(i);
    }

    public int g(InterfaceC5459kz0 interfaceC5459kz0, F61 f61, int i) {
        return f61.i0(i);
    }

    @Override // defpackage.OD0
    public final J61 h(K61 k61, F61 f61, long j) {
        long Q0 = Q0(f61, j);
        if (R0()) {
            Q0 = I03.g(j, Q0);
        }
        AbstractC8693xv1 b = f61.b(Q0);
        return k61.o(b.N, b.O, I30.N, new C2189Vb(b, 7));
    }

    public int i(InterfaceC5459kz0 interfaceC5459kz0, F61 f61, int i) {
        return f61.e(i);
    }
}
