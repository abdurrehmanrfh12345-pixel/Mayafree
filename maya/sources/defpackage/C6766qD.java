package defpackage;

/* renamed from: qD, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6766qD extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ boolean T;
    public final /* synthetic */ J92 U;
    public final /* synthetic */ J92 V;
    public final /* synthetic */ C2663Zp1 W;
    public final /* synthetic */ InterfaceC1367Nd1 X;
    public final /* synthetic */ C2663Zp1 Y;
    public final /* synthetic */ InterfaceC1367Nd1 Z;
    public final /* synthetic */ C2663Zp1 a0;
    public final /* synthetic */ J92 b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6766qD(boolean z, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, C2663Zp1 c2663Zp1, InterfaceC1367Nd1 interfaceC1367Nd13, C2663Zp1 c2663Zp12, InterfaceC1367Nd1 interfaceC1367Nd14, C2663Zp1 c2663Zp13, InterfaceC1367Nd1 interfaceC1367Nd15, CS cs) {
        super(2, cs);
        this.T = z;
        this.U = interfaceC1367Nd1;
        this.V = interfaceC1367Nd12;
        this.W = c2663Zp1;
        this.X = interfaceC1367Nd13;
        this.Y = c2663Zp12;
        this.Z = interfaceC1367Nd14;
        this.a0 = c2663Zp13;
        this.b0 = interfaceC1367Nd15;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C6766qD) r((CS) obj2, (C0329Dd2) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C6766qD c6766qD = new C6766qD(this.T, (InterfaceC1367Nd1) this.U, (InterfaceC1367Nd1) this.V, this.W, this.X, this.Y, this.Z, this.a0, (InterfaceC1367Nd1) this.b0, cs);
        c6766qD.S = obj;
        return c6766qD;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            C0329Dd2 c0329Dd2 = (C0329Dd2) this.S;
            C6516pD c6516pD = new C6516pD(this.T, (InterfaceC1367Nd1) this.U, (InterfaceC1367Nd1) this.V, this.W, this.X, this.Y, this.Z, this.a0, (InterfaceC1367Nd1) this.b0, null);
            this.R = 1;
            if (AbstractC4574hR2.b(c0329Dd2, c6516pD, this) == enumC7579tT) {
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
