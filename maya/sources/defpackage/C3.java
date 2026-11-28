package defpackage;

import android.content.Context;
import java.util.List;

/* loaded from: classes.dex */
public final class C3 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public InterfaceC1367Nd1 R;
    public int S;
    public final /* synthetic */ IW1 T;
    public final /* synthetic */ Context U;
    public final /* synthetic */ InterfaceC1367Nd1 V;
    public final /* synthetic */ InterfaceC1367Nd1 W;
    public final /* synthetic */ InterfaceC1367Nd1 X;
    public final /* synthetic */ InterfaceC1367Nd1 Y;
    public final /* synthetic */ InterfaceC1367Nd1 Z;
    public final /* synthetic */ InterfaceC1367Nd1 a0;
    public final /* synthetic */ InterfaceC1367Nd1 b0;
    public final /* synthetic */ InterfaceC1367Nd1 c0;
    public final /* synthetic */ InterfaceC1367Nd1 d0;
    public final /* synthetic */ InterfaceC1367Nd1 e0;
    public final /* synthetic */ InterfaceC1367Nd1 f0;
    public final /* synthetic */ InterfaceC1367Nd1 g0;
    public final /* synthetic */ InterfaceC1367Nd1 h0;
    public final /* synthetic */ InterfaceC1367Nd1 i0;
    public final /* synthetic */ InterfaceC1367Nd1 j0;
    public final /* synthetic */ InterfaceC1367Nd1 k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3(IW1 iw1, Context context, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, InterfaceC1367Nd1 interfaceC1367Nd14, InterfaceC1367Nd1 interfaceC1367Nd15, InterfaceC1367Nd1 interfaceC1367Nd16, InterfaceC1367Nd1 interfaceC1367Nd17, InterfaceC1367Nd1 interfaceC1367Nd18, InterfaceC1367Nd1 interfaceC1367Nd19, InterfaceC1367Nd1 interfaceC1367Nd110, InterfaceC1367Nd1 interfaceC1367Nd111, InterfaceC1367Nd1 interfaceC1367Nd112, InterfaceC1367Nd1 interfaceC1367Nd113, InterfaceC1367Nd1 interfaceC1367Nd114, InterfaceC1367Nd1 interfaceC1367Nd115, InterfaceC1367Nd1 interfaceC1367Nd116, CS cs) {
        super(2, cs);
        this.T = iw1;
        this.U = context;
        this.V = interfaceC1367Nd1;
        this.W = interfaceC1367Nd12;
        this.X = interfaceC1367Nd13;
        this.Y = interfaceC1367Nd14;
        this.Z = interfaceC1367Nd15;
        this.a0 = interfaceC1367Nd16;
        this.b0 = interfaceC1367Nd17;
        this.c0 = interfaceC1367Nd18;
        this.d0 = interfaceC1367Nd19;
        this.e0 = interfaceC1367Nd110;
        this.f0 = interfaceC1367Nd111;
        this.g0 = interfaceC1367Nd112;
        this.h0 = interfaceC1367Nd113;
        this.i0 = interfaceC1367Nd114;
        this.j0 = interfaceC1367Nd115;
        this.k0 = interfaceC1367Nd116;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C3) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C3(this.T, this.U, this.V, this.W, this.X, this.Y, this.Z, this.a0, this.b0, this.c0, this.d0, this.e0, this.f0, this.g0, this.h0, this.i0, this.j0, this.k0, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC1719Qn1 enumC1719Qn1;
        InterfaceC1367Nd1 interfaceC1367Nd1;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.S;
        if (i == 0) {
            LX2.c(obj);
            this.S = 1;
            obj = AbstractC7070rQ2.i(this.T.f, this);
            if (obj == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                interfaceC1367Nd1 = this.R;
                LX2.c(obj);
                interfaceC1367Nd1.setValue((List) obj);
                this.k0.setValue(Boolean.TRUE);
                return C0589Fq2.a;
            }
            LX2.c(obj);
        }
        V41 v41 = (V41) obj;
        this.V.setValue(AbstractC5821mQ2.b(v41.M));
        EnumC1719Qn1[] values = EnumC1719Qn1.values();
        int length = values.length;
        int i2 = 0;
        while (true) {
            if (i2 >= length) {
                enumC1719Qn1 = null;
                break;
            }
            enumC1719Qn1 = values[i2];
            if (TX2.b(enumC1719Qn1.N, v41.N)) {
                break;
            }
            i2++;
        }
        if (enumC1719Qn1 == null) {
            enumC1719Qn1 = EnumC1719Qn1.S;
        }
        this.W.setValue(enumC1719Qn1);
        this.X.setValue(AbstractC6087nU2.b(v41.P, v41.Q, new Integer(v41.R), Boolean.valueOf(v41.S)));
        this.Y.setValue(Integer.valueOf(v41.O));
        this.Z.setValue(Integer.valueOf(v41.T));
        this.a0.setValue(Boolean.valueOf(v41.U));
        this.b0.setValue(Boolean.valueOf(v41.X));
        this.c0.setValue(Boolean.valueOf(v41.L));
        this.d0.setValue(v41.W);
        this.e0.setValue(Boolean.valueOf(v41.Y));
        this.f0.setValue(Boolean.valueOf(v41.Z));
        this.g0.setValue(v41.V);
        String str = v41.n;
        if (AbstractC2396Xa2.p(str)) {
            str = "maya";
        }
        this.h0.setValue(str);
        IW1.g.getClass();
        this.i0.setValue(Boolean.valueOf((v41.q || v41.p > 0) && v41.r > 0));
        C6656pm c6656pm = C6656pm.a;
        InterfaceC1367Nd1 interfaceC1367Nd12 = this.j0;
        this.R = interfaceC1367Nd12;
        this.S = 2;
        obj = c6656pm.a(this.U, this);
        if (obj == enumC7579tT) {
            return enumC7579tT;
        }
        interfaceC1367Nd1 = interfaceC1367Nd12;
        interfaceC1367Nd1.setValue((List) obj);
        this.k0.setValue(Boolean.TRUE);
        return C0589Fq2.a;
    }
}
