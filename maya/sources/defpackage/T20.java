package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import com.getmaya.android.R;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class T20 extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ int O = 0;
    public final /* synthetic */ Context P;
    public final /* synthetic */ InterfaceC7329sT Q;
    public final /* synthetic */ InterfaceC1367Nd1 R;
    public final /* synthetic */ InterfaceC1367Nd1 S;
    public final /* synthetic */ InterfaceC1367Nd1 T;
    public final /* synthetic */ InterfaceC1367Nd1 U;
    public final /* synthetic */ InterfaceC1367Nd1 V;
    public final /* synthetic */ InterfaceC1367Nd1 W;
    public final /* synthetic */ Object X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ Object a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public T20(S7 s7, Context context, AS as, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, InterfaceC1367Nd1 interfaceC1367Nd14, InterfaceC1367Nd1 interfaceC1367Nd15, InterfaceC1367Nd1 interfaceC1367Nd16, InterfaceC1367Nd1 interfaceC1367Nd17, C3417cq c3417cq, InterfaceC1367Nd1 interfaceC1367Nd18) {
        super(0);
        this.Z = s7;
        this.P = context;
        this.Q = as;
        this.R = interfaceC1367Nd1;
        this.S = interfaceC1367Nd12;
        this.T = interfaceC1367Nd13;
        this.U = interfaceC1367Nd14;
        this.V = interfaceC1367Nd15;
        this.W = interfaceC1367Nd16;
        this.X = interfaceC1367Nd17;
        this.a0 = c3417cq;
        this.Y = interfaceC1367Nd18;
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        InterfaceC1367Nd1 interfaceC1367Nd1 = this.U;
        InterfaceC1367Nd1 interfaceC1367Nd12 = this.T;
        InterfaceC7329sT interfaceC7329sT = this.Q;
        Context context = this.P;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        Object obj = this.Y;
        Object obj2 = this.Z;
        InterfaceC1367Nd1 interfaceC1367Nd13 = this.S;
        InterfaceC1367Nd1 interfaceC1367Nd14 = this.R;
        Object obj3 = this.a0;
        Object obj4 = this.X;
        switch (this.O) {
            case 0:
                interfaceC1367Nd14.setValue(Boolean.TRUE);
                interfaceC1367Nd13.setValue(null);
                AbstractC6563pO2.c((N20) obj3, this.T, this.U, this.V, this.W, (InterfaceC1367Nd1) obj4, (InterfaceC1367Nd1) obj, (InterfaceC1367Nd1) obj2);
                KX2.d(interfaceC7329sT, null, 0, new S20((N20) obj3, this.P, this.S, this.R, null), 3);
                return c0589Fq2;
            case 1:
                String str = (String) obj4;
                if (TX2.b((String) interfaceC1367Nd14.getValue(), str)) {
                    interfaceC1367Nd14.setValue("");
                    interfaceC1367Nd13.setValue(Boolean.TRUE);
                    C1080Kj1 c1080Kj1 = C1080Kj1.a;
                    boolean equals = C1080Kj1.c(context).equals(str);
                    if (equals) {
                        C1080Kj1.b(context, "");
                    }
                    KX2.d(interfaceC7329sT, null, 0, new C0175Br0((C6675pq2) obj, (C5654ll1) obj2, equals, (C8758yB0) ((InterfaceC0439Ef0) obj3), this.P, (String) obj4, this.T, this.S, this.U, this.V, this.W, null), 3);
                } else {
                    interfaceC1367Nd14.setValue(str);
                }
                return c0589Fq2;
            case 2:
                if (AbstractC2396Xa2.p((String) interfaceC1367Nd14.getValue()) || ((String) interfaceC1367Nd13.getValue()).length() < 6) {
                    interfaceC1367Nd12.setValue(AbstractC8320wQ2.h(context, R.string.toolsui_pc_code_and_pw, new Object[0]));
                } else {
                    AbstractC2819aR2.d(interfaceC1367Nd1, true);
                    interfaceC1367Nd12.setValue("");
                    InterfaceC1367Nd1 interfaceC1367Nd15 = (InterfaceC1367Nd1) obj;
                    InterfaceC1367Nd1 interfaceC1367Nd16 = this.T;
                    InterfaceC7329sT interfaceC7329sT2 = this.Q;
                    KX2.d(interfaceC7329sT2, null, 0, new C2671Zr1((C4971j2) obj3, this.P, this.V, this.R, this.S, this.U, this.W, (InterfaceC1367Nd1) obj4, interfaceC1367Nd15, interfaceC1367Nd16, interfaceC7329sT2, (InterfaceC1367Nd1) obj2, null), 3);
                }
                return c0589Fq2;
            default:
                C7198rw2.c(interfaceC1367Nd14, false);
                ArrayList arrayList = AbstractC1444Nw2.a;
                interfaceC1367Nd13.setValue(Boolean.FALSE);
                S7 s7 = (S7) obj2;
                interfaceC1367Nd12.setValue(s7.O);
                String str2 = s7.P;
                interfaceC1367Nd1.setValue(str2);
                AbstractC1444Nw2.k(this.V, false);
                this.W.setValue(null);
                ((InterfaceC1367Nd1) obj4).setValue(null);
                SharedPreferences.Editor e = AbstractC8195vw.e(0, context, "maya_agentic");
                e.putString("llm_base_url", AbstractC1564Pa2.v0(AbstractC1564Pa2.s0(s7.O).toString(), '/'));
                e.putString("llm_model", AbstractC1564Pa2.s0(str2).toString());
                e.remove("llm_stand_in_at");
                e.apply();
                B7.d.a();
                AbstractC1444Nw2.g((InterfaceC0439Ef0) obj3, context, (InterfaceC1367Nd1) obj);
                if (s7 == S7.R) {
                    KX2.d(interfaceC7329sT, null, 0, new C6449ow2(context, null), 3);
                }
                return c0589Fq2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public T20(AS as, N20 n20, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, InterfaceC1367Nd1 interfaceC1367Nd14, InterfaceC1367Nd1 interfaceC1367Nd15, InterfaceC1367Nd1 interfaceC1367Nd16, InterfaceC1367Nd1 interfaceC1367Nd17, InterfaceC1367Nd1 interfaceC1367Nd18, InterfaceC1367Nd1 interfaceC1367Nd19, Context context) {
        super(0);
        this.Q = as;
        this.R = interfaceC1367Nd1;
        this.S = interfaceC1367Nd12;
        this.a0 = n20;
        this.T = interfaceC1367Nd13;
        this.U = interfaceC1367Nd14;
        this.V = interfaceC1367Nd15;
        this.W = interfaceC1367Nd16;
        this.X = interfaceC1367Nd17;
        this.Y = interfaceC1367Nd18;
        this.Z = interfaceC1367Nd19;
        this.P = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public T20(Context context, InterfaceC7329sT interfaceC7329sT, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, InterfaceC1367Nd1 interfaceC1367Nd14, C4971j2 c4971j2, InterfaceC1367Nd1 interfaceC1367Nd15, InterfaceC1367Nd1 interfaceC1367Nd16, InterfaceC1367Nd1 interfaceC1367Nd17, InterfaceC1367Nd1 interfaceC1367Nd18, InterfaceC1367Nd1 interfaceC1367Nd19) {
        super(0);
        this.P = context;
        this.Q = interfaceC7329sT;
        this.R = interfaceC1367Nd1;
        this.S = interfaceC1367Nd12;
        this.T = interfaceC1367Nd13;
        this.U = interfaceC1367Nd14;
        this.a0 = c4971j2;
        this.V = interfaceC1367Nd15;
        this.W = interfaceC1367Nd16;
        this.X = interfaceC1367Nd17;
        this.Y = interfaceC1367Nd18;
        this.Z = interfaceC1367Nd19;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public T20(String str, Context context, AS as, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, C6675pq2 c6675pq2, C5654ll1 c5654ll1, C8758yB0 c8758yB0, InterfaceC1367Nd1 interfaceC1367Nd13, InterfaceC1367Nd1 interfaceC1367Nd14, InterfaceC1367Nd1 interfaceC1367Nd15, InterfaceC1367Nd1 interfaceC1367Nd16) {
        super(0);
        this.X = str;
        this.P = context;
        this.Q = as;
        this.R = interfaceC1367Nd1;
        this.S = interfaceC1367Nd12;
        this.Y = c6675pq2;
        this.Z = c5654ll1;
        this.a0 = c8758yB0;
        this.T = interfaceC1367Nd13;
        this.U = interfaceC1367Nd14;
        this.V = interfaceC1367Nd15;
        this.W = interfaceC1367Nd16;
    }
}
