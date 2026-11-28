package defpackage;

/* renamed from: eT, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3826eT extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ C0329Dd2 S;
    public final /* synthetic */ C8900yk2 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3826eT(C0329Dd2 c0329Dd2, C8900yk2 c8900yk2, CS cs) {
        super(2, cs);
        this.S = c0329Dd2;
        this.T = c8900yk2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C3826eT) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C3826eT(this.S, this.T, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            OS os = new OS(this.T, 1);
            this.R = 1;
            if (AbstractC3380cg2.d(this.S, null, os, this, 7) == enumC7579tT) {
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
