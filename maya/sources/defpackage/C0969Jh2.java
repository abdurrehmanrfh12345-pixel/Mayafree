package defpackage;

/* renamed from: Jh2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0969Jh2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public InterfaceC1367Nd1 R;
    public int S;
    public final /* synthetic */ boolean T;
    public final /* synthetic */ InterfaceC1367Nd1 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0969Jh2(boolean z, InterfaceC1367Nd1 interfaceC1367Nd1, CS cs) {
        super(2, cs);
        this.T = z;
        this.U = interfaceC1367Nd1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C0969Jh2) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C0969Jh2(this.T, this.U, cs);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0046 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0026  */
    /* JADX WARN: Type inference failed for: r1v1, types: [vd2, Jf0] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0047 -> B:6:0x0048). Please report as a decompilation issue!!! */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.S;
        if (i == 0) {
            LX2.c(obj);
            if (this.T) {
            }
        } else if (i == 1) {
            LX2.c(obj);
            RV rv = AbstractC7349sY.a;
            ?? abstractC8122vd2 = new AbstractC8122vd2(2, null);
            InterfaceC1367Nd1 interfaceC1367Nd1 = this.U;
            this.R = interfaceC1367Nd1;
            this.S = 2;
            obj = KX2.h(rv, abstractC8122vd2, this);
            if (obj != enumC7579tT) {
            }
        } else {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            InterfaceC1367Nd1 interfaceC1367Nd12 = this.R;
            LX2.c(obj);
            C0341Dg2 c0341Dg2 = AbstractC1073Kh2.a;
            interfaceC1367Nd12.setValue((C1727Qp1) obj);
            if (this.T) {
                this.R = null;
                this.S = 1;
                if (AbstractC4040fJ2.d(1000L, this) == enumC7579tT) {
                    return enumC7579tT;
                }
                RV rv2 = AbstractC7349sY.a;
                ?? abstractC8122vd22 = new AbstractC8122vd2(2, null);
                InterfaceC1367Nd1 interfaceC1367Nd13 = this.U;
                this.R = interfaceC1367Nd13;
                this.S = 2;
                obj = KX2.h(rv2, abstractC8122vd22, this);
                if (obj != enumC7579tT) {
                    return enumC7579tT;
                }
                interfaceC1367Nd12 = interfaceC1367Nd13;
                C0341Dg2 c0341Dg22 = AbstractC1073Kh2.a;
                interfaceC1367Nd12.setValue((C1727Qp1) obj);
                if (this.T) {
                    return C0589Fq2.a;
                }
            }
        }
    }
}
