package defpackage;

/* renamed from: ic0, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C4867ic0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ InterfaceC1047Kb0 T;
    public final /* synthetic */ InterfaceC1160Ld1 U;
    public final /* synthetic */ Object V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4867ic0(InterfaceC1047Kb0 interfaceC1047Kb0, InterfaceC1160Ld1 interfaceC1160Ld1, Object obj, CS cs) {
        super(2, cs);
        this.T = interfaceC1047Kb0;
        this.U = interfaceC1160Ld1;
        this.V = obj;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C4867ic0) r((CS) obj2, (BY1) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C4867ic0 c4867ic0 = new C4867ic0(this.T, this.U, this.V, cs);
        c4867ic0.S = obj;
        return c4867ic0;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            int ordinal = ((BY1) this.S).ordinal();
            InterfaceC1160Ld1 interfaceC1160Ld1 = this.U;
            if (ordinal == 0) {
                this.R = 1;
                if (this.T.a(interfaceC1160Ld1, this) == enumC7579tT) {
                    return enumC7579tT;
                }
            } else if (ordinal == 2) {
                R50 r50 = AbstractC4315gP2.a;
                Object obj2 = this.V;
                if (obj2 == r50) {
                    interfaceC1160Ld1.m();
                } else {
                    interfaceC1160Ld1.o(obj2);
                }
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        return C0589Fq2.a;
    }
}
