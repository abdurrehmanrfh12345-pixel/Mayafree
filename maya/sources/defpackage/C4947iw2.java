package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.ArrayList;

/* renamed from: iw2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4947iw2 extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ Context O;
    public final /* synthetic */ boolean P;
    public final /* synthetic */ InterfaceC7329sT Q;
    public final /* synthetic */ InterfaceC1367Nd1 R;
    public final /* synthetic */ InterfaceC1367Nd1 S;
    public final /* synthetic */ InterfaceC1367Nd1 T;
    public final /* synthetic */ InterfaceC1367Nd1 U;
    public final /* synthetic */ InterfaceC1367Nd1 V;
    public final /* synthetic */ InterfaceC0439Ef0 W;
    public final /* synthetic */ InterfaceC1367Nd1 X;
    public final /* synthetic */ InterfaceC1367Nd1 Y;
    public final /* synthetic */ InterfaceC1367Nd1 Z;
    public final /* synthetic */ C6675pq2 a0;
    public final /* synthetic */ IW1 b0;
    public final /* synthetic */ InterfaceC1367Nd1 c0;
    public final /* synthetic */ C3233c6 d0;
    public final /* synthetic */ InterfaceC1367Nd1 e0;
    public final /* synthetic */ InterfaceC1367Nd1 f0;
    public final /* synthetic */ InterfaceC1367Nd1 g0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4947iw2(Context context, boolean z, AS as, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, InterfaceC1367Nd1 interfaceC1367Nd14, InterfaceC1367Nd1 interfaceC1367Nd15, C3417cq c3417cq, InterfaceC1367Nd1 interfaceC1367Nd16, InterfaceC1367Nd1 interfaceC1367Nd17, InterfaceC1367Nd1 interfaceC1367Nd18, C6675pq2 c6675pq2, IW1 iw1, InterfaceC1367Nd1 interfaceC1367Nd19, C3233c6 c3233c6, InterfaceC1367Nd1 interfaceC1367Nd110, InterfaceC1367Nd1 interfaceC1367Nd111, InterfaceC1367Nd1 interfaceC1367Nd112) {
        super(0);
        this.O = context;
        this.P = z;
        this.Q = as;
        this.R = interfaceC1367Nd1;
        this.S = interfaceC1367Nd12;
        this.T = interfaceC1367Nd13;
        this.U = interfaceC1367Nd14;
        this.V = interfaceC1367Nd15;
        this.W = c3417cq;
        this.X = interfaceC1367Nd16;
        this.Y = interfaceC1367Nd17;
        this.Z = interfaceC1367Nd18;
        this.a0 = c6675pq2;
        this.b0 = iw1;
        this.c0 = interfaceC1367Nd19;
        this.d0 = c3233c6;
        this.e0 = interfaceC1367Nd110;
        this.f0 = interfaceC1367Nd111;
        this.g0 = interfaceC1367Nd112;
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        ArrayList arrayList = AbstractC1444Nw2.a;
        String str = (String) this.R.getValue();
        String str2 = (String) this.S.getValue();
        Context context = this.O;
        SharedPreferences.Editor e = AbstractC8195vw.e(0, context, "maya_agentic");
        e.putString("llm_base_url", AbstractC1564Pa2.v0(AbstractC1564Pa2.s0(str).toString(), '/'));
        e.putString("llm_model", AbstractC1564Pa2.s0(str2).toString());
        e.remove("llm_stand_in_at");
        e.apply();
        B7.d.a();
        this.T.setValue(null);
        InterfaceC1367Nd1 interfaceC1367Nd1 = this.U;
        boolean p = AbstractC2396Xa2.p((String) interfaceC1367Nd1.getValue());
        InterfaceC7329sT interfaceC7329sT = this.Q;
        InterfaceC0439Ef0 interfaceC0439Ef0 = this.W;
        if (p) {
            AbstractC1444Nw2.k(this.V, true);
            AbstractC1444Nw2.g(interfaceC0439Ef0, context, this.X);
            boolean z = this.P;
            if (z) {
                AbstractC1444Nw2.i((AS) interfaceC7329sT, this.Y, this.Z, this.a0, this.b0, this.O, this.U, this.R, this.c0, this.X, false);
            } else {
                AbstractC1444Nw2.h(z, (AS) interfaceC7329sT, this.R, this.S, this.d0, this.O, this.U, (C3417cq) interfaceC0439Ef0, this.X, null);
            }
        } else {
            String str3 = (String) interfaceC1367Nd1.getValue();
            this.e0.setValue(Boolean.TRUE);
            this.g0.setValue(KX2.d(interfaceC7329sT, null, 0, new C4698hw2(this.O, str3, this.a0, this.P, this.e0, this.b0, this.f0, this.U, this.V, this.T, (C3417cq) interfaceC0439Ef0, this.X, (AS) interfaceC7329sT, this.Y, this.Z, this.R, this.c0, this.S, this.d0, null), 3));
        }
        return C0589Fq2.a;
    }
}
