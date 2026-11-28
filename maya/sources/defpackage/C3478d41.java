package defpackage;

import android.content.Context;

/* renamed from: d41, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3478d41 extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ int O = 1;
    public final /* synthetic */ Object P;
    public final /* synthetic */ Object Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ Object T;
    public final /* synthetic */ Object U;
    public final /* synthetic */ Object V;
    public final /* synthetic */ Object W;
    public final /* synthetic */ Object X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ Object a0;
    public final /* synthetic */ Object b0;
    public final /* synthetic */ Object c0;
    public final /* synthetic */ Object d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3478d41(Context context, AS as, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, InterfaceC1367Nd1 interfaceC1367Nd14, InterfaceC1367Nd1 interfaceC1367Nd15, InterfaceC1367Nd1 interfaceC1367Nd16, InterfaceC1367Nd1 interfaceC1367Nd17, InterfaceC1367Nd1 interfaceC1367Nd18, InterfaceC1367Nd1 interfaceC1367Nd19, IW1 iw1, InterfaceC1367Nd1 interfaceC1367Nd110, InterfaceC1367Nd1 interfaceC1367Nd111, InterfaceC1367Nd1 interfaceC1367Nd112) {
        super(0);
        this.P = context;
        this.Q = as;
        this.R = interfaceC1367Nd1;
        this.S = interfaceC1367Nd12;
        this.T = interfaceC1367Nd13;
        this.U = interfaceC1367Nd14;
        this.V = interfaceC1367Nd15;
        this.W = interfaceC1367Nd16;
        this.X = interfaceC1367Nd17;
        this.Y = interfaceC1367Nd18;
        this.Z = interfaceC1367Nd19;
        this.a0 = iw1;
        this.b0 = interfaceC1367Nd110;
        this.c0 = interfaceC1367Nd111;
        this.d0 = interfaceC1367Nd112;
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        switch (this.O) {
            case 0:
                return U41.b((EnumC0392Dt1) this.Y, (V41) this.Z, (U41) this.a0, (String) this.Q, (C7266sD0) this.b0, (String) this.R, (String) this.S, (String) this.T, (String) this.U, (String) this.V, (String) this.W, (String) this.X, (InterfaceC0439Ef0) this.c0, (C2824aT) ((InterfaceC0439Ef0) this.d0), (String) this.P, true, false, true);
            default:
                ((InterfaceC1367Nd1) this.R).setValue(EnumC7975v3.O);
                boolean booleanValue = ((Boolean) ((InterfaceC1367Nd1) this.S).getValue()).booleanValue();
                InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) this.T;
                QX2 d = RX2.d(EnumC4457gz0.P, new C3454cz0(booleanValue, ((Boolean) interfaceC1367Nd1.getValue()).booleanValue(), ((Boolean) ((InterfaceC1367Nd1) this.U).getValue()).booleanValue(), ((Boolean) ((InterfaceC1367Nd1) this.V).getValue()).booleanValue(), ((Boolean) ((InterfaceC1367Nd1) this.W).getValue()).booleanValue(), ((Number) ((InterfaceC1367Nd1) this.X).getValue()).intValue(), SX2.d((Context) this.P)));
                if (d instanceof C2953az0) {
                    KY2.c((InterfaceC1367Nd1) this.Y, true);
                    KY2.b((InterfaceC1367Nd1) this.Z, true);
                    KX2.d((InterfaceC7329sT) this.Q, null, 0, new C8323wR1((IW1) this.a0, null), 3);
                } else if (d instanceof C3203bz0) {
                    EnumC3704dz0 enumC3704dz0 = ((C3203bz0) d).a;
                    int ordinal = enumC3704dz0.ordinal();
                    InterfaceC1367Nd1 interfaceC1367Nd12 = (InterfaceC1367Nd1) this.c0;
                    if (ordinal == 1 || ordinal == 2 || ordinal == 3 || ordinal == 4 || ordinal == 5) {
                        interfaceC1367Nd12.setValue(!((Boolean) ((InterfaceC1367Nd1) this.b0).getValue()).booleanValue() ? EnumC7725u3.N : !((Boolean) interfaceC1367Nd1.getValue()).booleanValue() ? EnumC7725u3.O : EnumC7725u3.P);
                    } else {
                        ((InterfaceC1367Nd1) this.d0).setValue(enumC3704dz0);
                        interfaceC1367Nd12.setValue(EnumC7725u3.R);
                    }
                }
                return C0589Fq2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3478d41(String str, EnumC0392Dt1 enumC0392Dt1, V41 v41, U41 u41, String str2, C7266sD0 c7266sD0, String str3, String str4, String str5, String str6, String str7, String str8, String str9, InterfaceC0439Ef0 interfaceC0439Ef0, C2824aT c2824aT) {
        super(0);
        this.P = str;
        this.Y = enumC0392Dt1;
        this.Z = v41;
        this.a0 = u41;
        this.Q = str2;
        this.b0 = c7266sD0;
        this.R = str3;
        this.S = str4;
        this.T = str5;
        this.U = str6;
        this.V = str7;
        this.W = str8;
        this.X = str9;
        this.c0 = interfaceC0439Ef0;
        this.d0 = c2824aT;
    }
}
