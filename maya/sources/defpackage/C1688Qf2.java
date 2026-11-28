package defpackage;

/* renamed from: Qf2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1688Qf2 extends QK1 implements InterfaceC0959Jf0 {
    public int P;
    public /* synthetic */ Object Q;

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C1688Qf2) r((CS) obj2, (C0017Ad2) obj)).u(C0589Fq2.a);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [CS, QK1, Qf2] */
    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        ?? qk1 = new QK1(cs);
        qk1.Q = obj;
        return qk1;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.P;
        if (i == 0) {
            LX2.c(obj);
            C0017Ad2 c0017Ad2 = (C0017Ad2) this.Q;
            this.P = 1;
            obj = AbstractC3380cg2.e(c0017Ad2, IA1.O, this);
            if (obj == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        return obj;
    }
}
