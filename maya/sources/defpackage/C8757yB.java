package defpackage;

/* renamed from: yB, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8757yB extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ int T;
    public final /* synthetic */ J92 U;
    public final /* synthetic */ C2663Zp1 V;
    public final /* synthetic */ InterfaceC1367Nd1 W;
    public final /* synthetic */ C2663Zp1 X;
    public final /* synthetic */ C2663Zp1 Y;
    public final /* synthetic */ J92 Z;
    public final /* synthetic */ J92 a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8757yB(int i, InterfaceC1367Nd1 interfaceC1367Nd1, C2663Zp1 c2663Zp1, InterfaceC1367Nd1 interfaceC1367Nd12, C2663Zp1 c2663Zp12, C2663Zp1 c2663Zp13, InterfaceC1367Nd1 interfaceC1367Nd13, InterfaceC1367Nd1 interfaceC1367Nd14, CS cs) {
        super(2, cs);
        this.T = i;
        this.U = interfaceC1367Nd1;
        this.V = c2663Zp1;
        this.W = interfaceC1367Nd12;
        this.X = c2663Zp12;
        this.Y = c2663Zp13;
        this.Z = interfaceC1367Nd13;
        this.a0 = interfaceC1367Nd14;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C8757yB) r((CS) obj2, (C0329Dd2) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C8757yB c8757yB = new C8757yB(this.T, (InterfaceC1367Nd1) this.U, this.V, this.W, this.X, this.Y, (InterfaceC1367Nd1) this.Z, (InterfaceC1367Nd1) this.a0, cs);
        c8757yB.S = obj;
        return c8757yB;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            C0329Dd2 c0329Dd2 = (C0329Dd2) this.S;
            C8507xB c8507xB = new C8507xB(this.T, (InterfaceC1367Nd1) this.U, this.V, this.W, this.X, this.Y, (InterfaceC1367Nd1) this.Z, (InterfaceC1367Nd1) this.a0, null);
            this.R = 1;
            if (AbstractC4574hR2.b(c0329Dd2, c8507xB, this) == enumC7579tT) {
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
