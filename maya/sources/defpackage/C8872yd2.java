package defpackage;

/* renamed from: yd2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8872yd2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ long S;
    public final /* synthetic */ C0017Ad2 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8872yd2(long j, CS cs, C0017Ad2 c0017Ad2) {
        super(2, cs);
        this.S = j;
        this.T = c0017Ad2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C8872yd2) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C8872yd2(this.S, cs, this.T);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x003d  */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        InterfaceC1761Qy interfaceC1761Qy;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        long j = this.S;
        if (i == 0) {
            LX2.c(obj);
            this.R = 1;
            if (AbstractC4040fJ2.d(j - 1, this) == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                LX2.c(obj);
                interfaceC1761Qy = this.T.P;
                if (interfaceC1761Qy != null) {
                    interfaceC1761Qy.k(new RK1(new JA1(j)));
                }
                return C0589Fq2.a;
            }
            LX2.c(obj);
        }
        this.R = 2;
        if (AbstractC4040fJ2.d(1L, this) == enumC7579tT) {
            return enumC7579tT;
        }
        interfaceC1761Qy = this.T.P;
        if (interfaceC1761Qy != null) {
        }
        return C0589Fq2.a;
    }
}
