package defpackage;

import android.content.Context;

/* renamed from: Uz2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2184Uz2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ Context S;
    public final /* synthetic */ InterfaceC9036zI0 T;
    public final /* synthetic */ InterfaceC0439Ef0 U;
    public final /* synthetic */ InterfaceC1367Nd1 V;
    public final /* synthetic */ InterfaceC1367Nd1 W;
    public final /* synthetic */ InterfaceC1367Nd1 X;
    public final /* synthetic */ C2663Zp1 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2184Uz2(Context context, InterfaceC9036zI0 interfaceC9036zI0, C3417cq c3417cq, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, C2663Zp1 c2663Zp1, CS cs) {
        super(2, cs);
        this.S = context;
        this.T = interfaceC9036zI0;
        this.U = c3417cq;
        this.V = interfaceC1367Nd1;
        this.W = interfaceC1367Nd12;
        this.X = interfaceC1367Nd13;
        this.Y = c2663Zp1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C2184Uz2) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        InterfaceC1367Nd1 interfaceC1367Nd1 = this.W;
        return new C2184Uz2(this.S, this.T, (C3417cq) this.U, this.V, interfaceC1367Nd1, this.X, this.Y, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        InterfaceC1367Nd1 interfaceC1367Nd1 = this.X;
        C2663Zp1 c2663Zp1 = this.Y;
        try {
            if (i == 0) {
                LX2.c(obj);
                C1248Lz2 c1248Lz2 = C1248Lz2.a;
                Context context = this.S;
                this.R = 1;
                obj = c1248Lz2.d(context, this);
                if (obj == enumC7579tT) {
                    return enumC7579tT;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                LX2.c(obj);
            }
            C0313Cz2 c0313Cz2 = (C0313Cz2) obj;
            boolean z = c0313Cz2.b;
            if (z && this.T.f().d.a(EnumC6037nI0.R)) {
                this.U.a();
            }
            this.V.setValue(Boolean.valueOf(z));
            this.W.setValue(!c0313Cz2.a ? EnumC1456Nz2.P : z ? EnumC1456Nz2.O : EnumC1456Nz2.N);
            interfaceC1367Nd1.setValue(Boolean.FALSE);
            AbstractC4244g8.o(1, c2663Zp1);
            return C0589Fq2.a;
        } catch (Throwable th) {
            interfaceC1367Nd1.setValue(Boolean.FALSE);
            AbstractC4244g8.o(1, c2663Zp1);
            throw th;
        }
    }
}
