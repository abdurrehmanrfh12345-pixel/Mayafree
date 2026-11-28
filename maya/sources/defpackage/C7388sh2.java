package defpackage;

/* renamed from: sh2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7388sh2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ int S;
    public final /* synthetic */ JF0 T;
    public final /* synthetic */ InterfaceC1367Nd1 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7388sh2(int i, JF0 jf0, InterfaceC1367Nd1 interfaceC1367Nd1, CS cs) {
        super(2, cs);
        this.S = i;
        this.T = jf0;
        this.U = interfaceC1367Nd1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C7388sh2) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C7388sh2(this.S, this.T, this.U, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        int i;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i2 = this.R;
        if (i2 == 0) {
            LX2.c(obj);
            C0341Dg2 c0341Dg2 = AbstractC1073Kh2.a;
            if (((Boolean) this.U.getValue()).booleanValue() && (i = this.S) > 0) {
                this.R = 1;
                if (this.T.j(i - 1, 100000, this) == enumC7579tT) {
                    return enumC7579tT;
                }
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        return C0589Fq2.a;
    }
}
