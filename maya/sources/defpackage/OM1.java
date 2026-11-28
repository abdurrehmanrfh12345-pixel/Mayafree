package defpackage;

/* loaded from: classes2.dex */
public final class OM1 extends DS implements InterfaceC1151Lb0 {
    public final InterfaceC1151Lb0 Q;
    public final InterfaceC5580lT R;
    public final int S;
    public InterfaceC5580lT T;
    public CS U;

    public OM1(InterfaceC1151Lb0 interfaceC1151Lb0, InterfaceC5580lT interfaceC5580lT) {
        super(QL.P, F30.N);
        this.Q = interfaceC1151Lb0;
        this.R = interfaceC5580lT;
        this.S = ((Number) interfaceC5580lT.D(0, MF0.e0)).intValue();
    }

    @Override // defpackage.AbstractC8163vo, defpackage.InterfaceC7829uT
    public final InterfaceC7829uT e() {
        CS cs = this.U;
        if (cs instanceof InterfaceC7829uT) {
            return (InterfaceC7829uT) cs;
        }
        return null;
    }

    @Override // defpackage.DS, defpackage.CS
    public final InterfaceC5580lT h() {
        InterfaceC5580lT interfaceC5580lT = this.T;
        return interfaceC5580lT == null ? F30.N : interfaceC5580lT;
    }

    @Override // defpackage.InterfaceC1151Lb0
    public final Object n(Object obj, CS cs) {
        try {
            Object x = x(cs, obj);
            return x == EnumC7579tT.N ? x : C0589Fq2.a;
        } catch (Throwable th) {
            this.T = new KZ(cs.h(), th);
            throw th;
        }
    }

    @Override // defpackage.AbstractC8163vo
    public final StackTraceElement s() {
        return null;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        Throwable a = SK1.a(obj);
        if (a != null) {
            this.T = new KZ(h(), a);
        }
        CS cs = this.U;
        if (cs != null) {
            cs.k(obj);
        }
        return EnumC7579tT.N;
    }

    public final Object x(CS cs, Object obj) {
        InterfaceC5580lT h = cs.h();
        AbstractC3599dY2.d(h);
        InterfaceC5580lT interfaceC5580lT = this.T;
        if (interfaceC5580lT != h) {
            if (interfaceC5580lT instanceof KZ) {
                throw new IllegalStateException(AbstractC1668Qa2.h("\n            Flow exception transparency is violated:\n                Previous 'emit' call has thrown exception " + ((KZ) interfaceC5580lT).N + ", but then emission attempt of value '" + obj + "' has been detected.\n                Emissions from 'catch' blocks are prohibited in order to avoid unspecified behaviour, 'Flow.catch' operator can be used instead.\n                For a more detailed explanation, please refer to Flow documentation.\n            ").toString());
            }
            if (((Number) h.D(0, new RM1(this, 0))).intValue() != this.S) {
                throw new IllegalStateException(("Flow invariant is violated:\n\t\tFlow was collected in " + this.R + ",\n\t\tbut emission happened in " + h + ".\n\t\tPlease refer to 'flow' documentation or use 'flowOn' instead").toString());
            }
            this.T = h;
        }
        this.U = cs;
        Object i = QM1.a.i(this.Q, obj, this);
        if (!TX2.b(i, EnumC7579tT.N)) {
            this.U = null;
        }
        return i;
    }
}
