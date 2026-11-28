package defpackage;

/* renamed from: pX1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6598pX1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ IW1 S;
    public final /* synthetic */ InterfaceC1367Nd1 T;
    public final /* synthetic */ InterfaceC1367Nd1 U;
    public final /* synthetic */ InterfaceC1367Nd1 V;
    public final /* synthetic */ InterfaceC1367Nd1 W;
    public final /* synthetic */ InterfaceC1367Nd1 X;
    public final /* synthetic */ InterfaceC1367Nd1 Y;
    public final /* synthetic */ InterfaceC1367Nd1 Z;
    public final /* synthetic */ InterfaceC1367Nd1 a0;
    public final /* synthetic */ InterfaceC1367Nd1 b0;
    public final /* synthetic */ InterfaceC1367Nd1 c0;
    public final /* synthetic */ InterfaceC1367Nd1 d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6598pX1(IW1 iw1, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, InterfaceC1367Nd1 interfaceC1367Nd14, InterfaceC1367Nd1 interfaceC1367Nd15, InterfaceC1367Nd1 interfaceC1367Nd16, InterfaceC1367Nd1 interfaceC1367Nd17, InterfaceC1367Nd1 interfaceC1367Nd18, InterfaceC1367Nd1 interfaceC1367Nd19, InterfaceC1367Nd1 interfaceC1367Nd110, InterfaceC1367Nd1 interfaceC1367Nd111, CS cs) {
        super(2, cs);
        this.S = iw1;
        this.T = interfaceC1367Nd1;
        this.U = interfaceC1367Nd12;
        this.V = interfaceC1367Nd13;
        this.W = interfaceC1367Nd14;
        this.X = interfaceC1367Nd15;
        this.Y = interfaceC1367Nd16;
        this.Z = interfaceC1367Nd17;
        this.a0 = interfaceC1367Nd18;
        this.b0 = interfaceC1367Nd19;
        this.c0 = interfaceC1367Nd110;
        this.d0 = interfaceC1367Nd111;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C6598pX1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C6598pX1(this.S, this.T, this.U, this.V, this.W, this.X, this.Y, this.Z, this.a0, this.b0, this.c0, this.d0, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        IW1 iw1 = this.S;
        if (i == 0) {
            LX2.c(obj);
            this.R = 1;
            obj = AbstractC7070rQ2.i(iw1.f, this);
            if (obj == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        V41 v41 = (V41) obj;
        this.T.setValue(v41.h);
        this.U.setValue(Boolean.valueOf(GD1.a("ownerMode")));
        this.V.setValue(v41.i);
        this.W.setValue(v41.j);
        this.X.setValue(v41.J);
        this.Y.setValue(v41.K);
        this.Z.setValue(iw1.r());
        String E = iw1.E("gemini_api_key_hint");
        if (E == null) {
            E = "";
        }
        this.a0.setValue(E);
        this.b0.setValue(v41.l);
        String E2 = iw1.E("youtube_api_key");
        this.c0.setValue(E2 != null ? E2 : "");
        this.d0.setValue(Boolean.TRUE);
        return C0589Fq2.a;
    }
}
