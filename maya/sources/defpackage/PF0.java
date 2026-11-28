package defpackage;

/* loaded from: classes.dex */
public final class PF0 implements InterfaceC7024rF0 {
    public final /* synthetic */ QE0 a;

    public PF0(QE0 qe0) {
        this.a = qe0;
    }

    @Override // defpackage.InterfaceC7024rF0
    public final Object a(int i, CS cs) {
        C4275gF2 c4275gF2 = QE0.t;
        QE0 qe0 = this.a;
        qe0.getClass();
        Object e = qe0.e(EnumC2407Xd1.N, new PE0(qe0, i, 0, null), cs);
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        if (e != enumC7579tT) {
            e = c0589Fq2;
        }
        return e == enumC7579tT ? e : c0589Fq2;
    }

    @Override // defpackage.InterfaceC7024rF0
    public final int b() {
        long a;
        QE0 qe0 = this.a;
        if (qe0.g().k == EnumC2135Un1.N) {
            J61 j61 = qe0.g().n;
            a = OX2.a(j61.b(), j61.a()) & 4294967295L;
        } else {
            J61 j612 = qe0.g().n;
            a = OX2.a(j612.b(), j612.a()) >> 32;
        }
        return (int) a;
    }

    @Override // defpackage.InterfaceC7024rF0
    public final float c() {
        QE0 qe0 = this.a;
        return (qe0.b.b.h() * 500) + qe0.b.c.h();
    }

    @Override // defpackage.InterfaceC7024rF0
    public final RK d() {
        return new RK(-1, -1);
    }

    @Override // defpackage.InterfaceC7024rF0
    public final int e() {
        QE0 qe0 = this.a;
        return (-qe0.g().h) + qe0.g().l;
    }

    @Override // defpackage.InterfaceC7024rF0
    public final float f() {
        QE0 qe0 = this.a;
        int h = qe0.b.b.h();
        int h2 = qe0.b.c.h();
        return qe0.c() ? (h * 500) + h2 + 100 : (h * 500) + h2;
    }
}
