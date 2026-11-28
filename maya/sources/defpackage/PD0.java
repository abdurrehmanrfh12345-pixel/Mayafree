package defpackage;

/* loaded from: classes.dex */
public final class PD0 extends AbstractC8552xM0 {
    public final /* synthetic */ QD0 e0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PD0(QD0 qd0) {
        super(qd0);
        this.e0 = qd0;
    }

    @Override // defpackage.F61
    public final int X(int i) {
        QD0 qd0 = this.e0;
        return qd0.y0.c(this, qd0.a0.X0(), i);
    }

    @Override // defpackage.F61
    public final AbstractC8693xv1 b(long j) {
        s0(j);
        new JQ(j);
        QD0 qd0 = this.e0;
        qd0.getClass();
        AbstractC8552xM0.N0(this, qd0.y0.h(this, qd0.a0.X0(), j));
        return this;
    }

    @Override // defpackage.F61
    public final int d0(int i) {
        QD0 qd0 = this.e0;
        return qd0.y0.b(this, qd0.a0.X0(), i);
    }

    @Override // defpackage.F61
    public final int e(int i) {
        QD0 qd0 = this.e0;
        return qd0.y0.i(this, qd0.a0.X0(), i);
    }

    @Override // defpackage.F61
    public final int i0(int i) {
        QD0 qd0 = this.e0;
        return qd0.y0.g(this, qd0.a0.X0(), i);
    }

    @Override // defpackage.AbstractC8052vM0
    public final int t0(C0683Go0 c0683Go0) {
        int a = JY2.a(this, c0683Go0);
        this.d0.put(c0683Go0, Integer.valueOf(a));
        return a;
    }
}
