package defpackage;

/* renamed from: Bg0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0131Bg0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ boolean S;
    public final /* synthetic */ long T;
    public final /* synthetic */ InterfaceC1367Nd1 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0131Bg0(boolean z, long j, InterfaceC1367Nd1 interfaceC1367Nd1, CS cs) {
        super(2, cs);
        this.S = z;
        this.T = j;
        this.U = interfaceC1367Nd1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C0131Bg0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C0131Bg0(this.S, this.T, this.U, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            InterfaceC1367Nd1 interfaceC1367Nd1 = this.U;
            boolean booleanValue = ((Boolean) interfaceC1367Nd1.getValue()).booleanValue();
            boolean z = this.S;
            interfaceC1367Nd1.setValue(Boolean.valueOf(z));
            if (z && !booleanValue) {
                long j = this.T;
                if (j > 0) {
                    this.R = 1;
                    if (AbstractC4040fJ2.d(j, this) == enumC7579tT) {
                        return enumC7579tT;
                    }
                }
            }
            return C0589Fq2.a;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        LX2.c(obj);
        C7882ug0.b(C7882ug0.a, EnumC3097bY1.k0, 0.0f, 6);
        return C0589Fq2.a;
    }
}
