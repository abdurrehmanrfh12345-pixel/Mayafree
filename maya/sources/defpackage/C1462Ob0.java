package defpackage;

/* renamed from: Ob0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1462Ob0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ InterfaceC1047Kb0 S;
    public final /* synthetic */ RC1 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1462Ob0(InterfaceC1047Kb0 interfaceC1047Kb0, RC1 rc1, CS cs) {
        super(2, cs);
        this.S = interfaceC1047Kb0;
        this.T = rc1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C1462Ob0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C1462Ob0(this.S, this.T, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            C1358Nb0 c1358Nb0 = new C1358Nb0(this.T, 1);
            this.R = 1;
            if (this.S.a(c1358Nb0, this) == enumC7579tT) {
                return enumC7579tT;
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
