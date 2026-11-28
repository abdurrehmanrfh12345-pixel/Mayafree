package defpackage;

import android.content.Context;

/* renamed from: Dg, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0338Dg extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ InterfaceC1367Nd1 P;
    public final /* synthetic */ InterfaceC1367Nd1 Q;
    public final /* synthetic */ InterfaceC7329sT R;
    public final /* synthetic */ InterfaceC1367Nd1 S;
    public final /* synthetic */ Context T;
    public final /* synthetic */ InterfaceC0259Cm0 U;
    public final /* synthetic */ Context V;
    public final /* synthetic */ InterfaceC0543Ff0 W;
    public final /* synthetic */ InterfaceC1367Nd1 X;
    public final /* synthetic */ InterfaceC1367Nd1 Y;
    public final /* synthetic */ C2663Zp1 Z;
    public final /* synthetic */ C2918aq1 a0;
    public final /* synthetic */ InterfaceC1367Nd1 b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0338Dg(int i, AS as, InterfaceC0543Ff0 interfaceC0543Ff0, InterfaceC0259Cm0 interfaceC0259Cm0, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, InterfaceC1367Nd1 interfaceC1367Nd14, InterfaceC1367Nd1 interfaceC1367Nd15, InterfaceC1367Nd1 interfaceC1367Nd16, C2663Zp1 c2663Zp1, C2918aq1 c2918aq1, Context context, Context context2) {
        super(1);
        this.O = i;
        this.P = interfaceC1367Nd1;
        this.Q = interfaceC1367Nd12;
        this.R = as;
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

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        char charValue = ((Character) obj).charValue();
        InterfaceC1367Nd1 interfaceC1367Nd1 = this.P;
        if (((String) interfaceC1367Nd1.getValue()).length() < 6) {
            interfaceC1367Nd1.setValue(((String) interfaceC1367Nd1.getValue()) + charValue);
        }
        this.Q.setValue(null);
        int i = this.O;
        if (4 <= i && i < 7 && ((String) interfaceC1367Nd1.getValue()).length() == i) {
            FT2.i((AS) this.R, this.S, this.Q, this.T, this.U, this.V, this.W, this.X, this.Y, this.Z, interfaceC1367Nd1, this.a0, this.b0, (String) interfaceC1367Nd1.getValue());
        }
        return C0589Fq2.a;
    }
}
