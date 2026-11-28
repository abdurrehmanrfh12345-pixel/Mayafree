package defpackage;

/* loaded from: classes.dex */
public final class HX0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ C5100jY0 S;
    public final /* synthetic */ long T;
    public final /* synthetic */ boolean U;
    public final /* synthetic */ String V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HX0(C5100jY0 c5100jY0, long j, boolean z, String str, CS cs) {
        super(2, cs);
        this.S = c5100jY0;
        this.T = j;
        this.U = z;
        this.V = str;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((HX0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new HX0(this.S, this.T, this.U, this.V, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            String obj2 = this.U ? "" : AbstractC1564Pa2.s0(this.V).toString();
            this.R = 1;
            if (C5100jY0.a(this.S, this.T, obj2, this) == enumC7579tT) {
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
