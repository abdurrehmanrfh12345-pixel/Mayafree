package defpackage;

import android.content.Context;

/* renamed from: Xm, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2441Xm extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ IW1 S;
    public final /* synthetic */ Context T;
    public final /* synthetic */ InterfaceC1367Nd1 U;
    public final /* synthetic */ InterfaceC1367Nd1 V;
    public final /* synthetic */ C2663Zp1 W;
    public final /* synthetic */ InterfaceC1367Nd1 X;
    public final /* synthetic */ InterfaceC1367Nd1 Y;
    public final /* synthetic */ InterfaceC1367Nd1 Z;
    public final /* synthetic */ InterfaceC1367Nd1 a0;
    public final /* synthetic */ InterfaceC1367Nd1 b0;
    public final /* synthetic */ C2663Zp1 c0;
    public final /* synthetic */ InterfaceC1367Nd1 d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2441Xm(IW1 iw1, Context context, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, C2663Zp1 c2663Zp1, InterfaceC1367Nd1 interfaceC1367Nd13, InterfaceC1367Nd1 interfaceC1367Nd14, InterfaceC1367Nd1 interfaceC1367Nd15, InterfaceC1367Nd1 interfaceC1367Nd16, InterfaceC1367Nd1 interfaceC1367Nd17, C2663Zp1 c2663Zp12, InterfaceC1367Nd1 interfaceC1367Nd18, CS cs) {
        super(2, cs);
        this.S = iw1;
        this.T = context;
        this.U = interfaceC1367Nd1;
        this.V = interfaceC1367Nd12;
        this.W = c2663Zp1;
        this.X = interfaceC1367Nd13;
        this.Y = interfaceC1367Nd14;
        this.Z = interfaceC1367Nd15;
        this.a0 = interfaceC1367Nd16;
        this.b0 = interfaceC1367Nd17;
        this.c0 = c2663Zp12;
        this.d0 = interfaceC1367Nd18;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C2441Xm) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C2441Xm(this.S, this.T, this.U, this.V, this.W, this.X, this.Y, this.Z, this.a0, this.b0, this.c0, this.d0, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            this.R = 1;
            obj = AbstractC7070rQ2.i(this.S.f, this);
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
        this.U.setValue(Boolean.valueOf(v41.i0));
        this.V.setValue(v41.j0);
        this.W.i(v41.k0);
        this.X.setValue(Boolean.valueOf(v41.l0));
        this.Y.setValue(Boolean.valueOf(v41.m0));
        this.Z.setValue(Boolean.valueOf(v41.n0));
        this.a0.setValue(Boolean.valueOf(v41.o0));
        this.b0.setValue(Boolean.valueOf(v41.p0));
        this.c0.i(C4526hF2.U.z(this.T).i().size());
        this.d0.setValue(Boolean.TRUE);
        return C0589Fq2.a;
    }
}
