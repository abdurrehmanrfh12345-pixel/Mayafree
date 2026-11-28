package defpackage;

import android.content.Context;
import java.util.List;

/* renamed from: Sg, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1897Sg extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ Context T;
    public final /* synthetic */ InterfaceC0259Cm0 U;
    public final /* synthetic */ InterfaceC0439Ef0 V;
    public final /* synthetic */ DE1 W;
    public final /* synthetic */ InterfaceC1367Nd1 X;
    public final /* synthetic */ InterfaceC1367Nd1 Y;
    public final /* synthetic */ InterfaceC1367Nd1 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1897Sg(Context context, InterfaceC0259Cm0 interfaceC0259Cm0, InterfaceC0439Ef0 interfaceC0439Ef0, DE1 de1, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, CS cs) {
        super(2, cs);
        this.T = context;
        this.U = interfaceC0259Cm0;
        this.V = interfaceC0439Ef0;
        this.W = de1;
        this.X = interfaceC1367Nd1;
        this.Y = interfaceC1367Nd12;
        this.Z = interfaceC1367Nd13;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C1897Sg) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C1897Sg c1897Sg = new C1897Sg(this.T, this.U, this.V, this.W, this.X, this.Y, this.Z, cs);
        c1897Sg.S = obj;
        return c1897Sg;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        InterfaceC1974Sz0 interfaceC1974Sz0;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        InterfaceC1367Nd1 interfaceC1367Nd1 = this.Y;
        InterfaceC1367Nd1 interfaceC1367Nd12 = this.X;
        if (i == 0) {
            LX2.c(obj);
            F82 d = KX2.d((InterfaceC7329sT) this.S, null, 0, new C1793Rg(interfaceC1367Nd12, null), 3);
            C4009fC c4009fC = (C4009fC) interfaceC1367Nd1.getValue();
            this.S = d;
            this.R = 1;
            Object h = KX2.h(AbstractC7349sY.b, new C3194bw2(this.T, c4009fC, null), this);
            if (h == enumC7579tT) {
                return enumC7579tT;
            }
            interfaceC1974Sz0 = d;
            obj = h;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC1974Sz0 = (InterfaceC1974Sz0) this.S;
            LX2.c(obj);
        }
        EnumC8456wy2 enumC8456wy2 = (EnumC8456wy2) obj;
        interfaceC1974Sz0.g(null);
        interfaceC1367Nd12.setValue(0);
        if (enumC8456wy2 == EnumC8456wy2.N) {
            ((C7447sw1) this.U).a(0);
            this.V.a();
        } else {
            this.Z.setValue(enumC8456wy2);
            List list = AbstractC4260gC.a;
            interfaceC1367Nd1.setValue(AbstractC4260gC.d(this.W, (C4009fC) interfaceC1367Nd1.getValue()));
        }
        return C0589Fq2.a;
    }
}
