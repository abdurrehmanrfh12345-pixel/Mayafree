package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.ArrayList;

/* renamed from: Gg, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0650Gg extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ InterfaceC1367Nd1 P;
    public final /* synthetic */ InterfaceC7329sT Q;
    public final /* synthetic */ InterfaceC1367Nd1 R;
    public final /* synthetic */ InterfaceC1367Nd1 S;
    public final /* synthetic */ Context T;
    public final /* synthetic */ Object U;
    public final /* synthetic */ Object V;
    public final /* synthetic */ Object W;
    public final /* synthetic */ InterfaceC1367Nd1 X;
    public final /* synthetic */ InterfaceC1367Nd1 Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ InterfaceC1367Nd1 a0;
    public final /* synthetic */ InterfaceC1367Nd1 b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0650Gg(int i, AS as, InterfaceC0543Ff0 interfaceC0543Ff0, InterfaceC0259Cm0 interfaceC0259Cm0, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, InterfaceC1367Nd1 interfaceC1367Nd14, InterfaceC1367Nd1 interfaceC1367Nd15, InterfaceC1367Nd1 interfaceC1367Nd16, C2663Zp1 c2663Zp1, C2918aq1 c2918aq1, Context context, Context context2) {
        super(0);
        this.O = i;
        this.P = interfaceC1367Nd1;
        this.Q = as;
        this.R = interfaceC1367Nd12;
        this.S = interfaceC1367Nd13;
        this.T = context;
        this.U = interfaceC0259Cm0;
        this.V = context2;
        this.W = interfaceC0543Ff0;
        this.X = interfaceC1367Nd14;
        this.Y = interfaceC1367Nd15;
        this.Z = c2663Zp1;
        this.a0 = c2918aq1;
        this.b0 = interfaceC1367Nd16;
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        InterfaceC7329sT interfaceC7329sT = this.Q;
        InterfaceC1367Nd1 interfaceC1367Nd1 = this.a0;
        Object obj = this.Z;
        Object obj2 = this.U;
        Object obj3 = this.V;
        Object obj4 = this.W;
        switch (this.O) {
            case 0:
                InterfaceC1367Nd1 interfaceC1367Nd12 = this.P;
                FT2.i((AS) interfaceC7329sT, this.R, this.S, this.T, (InterfaceC0259Cm0) obj2, (Context) obj3, (InterfaceC0543Ff0) obj4, this.X, this.Y, (C2663Zp1) obj, interfaceC1367Nd12, (C2918aq1) interfaceC1367Nd1, this.b0, (String) interfaceC1367Nd12.getValue());
                return c0589Fq2;
            case 1:
                InterfaceC1367Nd1 interfaceC1367Nd13 = this.P;
                FT2.i((AS) interfaceC7329sT, this.R, this.S, this.T, (InterfaceC0259Cm0) obj2, (Context) obj3, (InterfaceC0543Ff0) obj4, this.X, this.Y, (C2663Zp1) obj, interfaceC1367Nd13, (C2918aq1) interfaceC1367Nd1, this.b0, (String) interfaceC1367Nd13.getValue());
                return c0589Fq2;
            default:
                C7198rw2.c(this.P, false);
                InterfaceC1367Nd1 interfaceC1367Nd14 = (InterfaceC1367Nd1) obj4;
                InterfaceC1367Nd1 interfaceC1367Nd15 = this.b0;
                InterfaceC1367Nd1 interfaceC1367Nd16 = this.Y;
                InterfaceC1367Nd1 interfaceC1367Nd17 = this.X;
                InterfaceC1367Nd1 interfaceC1367Nd18 = this.S;
                InterfaceC1367Nd1 interfaceC1367Nd19 = this.R;
                S7 s7 = (S7) obj3;
                if (s7 != null) {
                    ArrayList arrayList = AbstractC1444Nw2.a;
                    interfaceC1367Nd19.setValue(Boolean.FALSE);
                    String str = s7.O;
                    interfaceC1367Nd18.setValue(str);
                    String str2 = s7.P;
                    interfaceC1367Nd17.setValue(str2);
                    AbstractC1444Nw2.k(interfaceC1367Nd16, false);
                    interfaceC1367Nd15.setValue(null);
                    interfaceC1367Nd14.setValue(null);
                    Context context = this.T;
                    SharedPreferences.Editor e = AbstractC8195vw.e(0, context, "maya_agentic");
                    e.putString("llm_base_url", AbstractC1564Pa2.v0(AbstractC1564Pa2.s0(str).toString(), '/'));
                    e.putString("llm_model", AbstractC1564Pa2.s0(str2).toString());
                    e.remove("llm_stand_in_at");
                    e.apply();
                    B7.d.a();
                    AbstractC1444Nw2.g((InterfaceC0439Ef0) obj, context, interfaceC1367Nd1);
                    if (s7 == S7.R) {
                        KX2.d(interfaceC7329sT, null, 0, new C6199nw2(context, null), 3);
                    }
                } else if (((S7) obj2) != null) {
                    ArrayList arrayList2 = AbstractC1444Nw2.a;
                    interfaceC1367Nd19.setValue(Boolean.TRUE);
                    interfaceC1367Nd18.setValue("");
                    interfaceC1367Nd17.setValue("");
                    AbstractC1444Nw2.k(interfaceC1367Nd16, false);
                    interfaceC1367Nd15.setValue(null);
                    interfaceC1367Nd14.setValue(null);
                }
                return c0589Fq2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0650Gg(S7 s7, S7 s72, Context context, AS as, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, InterfaceC1367Nd1 interfaceC1367Nd14, InterfaceC1367Nd1 interfaceC1367Nd15, InterfaceC1367Nd1 interfaceC1367Nd16, InterfaceC1367Nd1 interfaceC1367Nd17, C3417cq c3417cq, InterfaceC1367Nd1 interfaceC1367Nd18) {
        super(0);
        this.O = 2;
        this.V = s7;
        this.U = s72;
        this.T = context;
        this.Q = as;
        this.P = interfaceC1367Nd1;
        this.R = interfaceC1367Nd12;
        this.S = interfaceC1367Nd13;
        this.X = interfaceC1367Nd14;
        this.Y = interfaceC1367Nd15;
        this.b0 = interfaceC1367Nd16;
        this.W = interfaceC1367Nd17;
        this.Z = c3417cq;
        this.a0 = interfaceC1367Nd18;
    }
}
