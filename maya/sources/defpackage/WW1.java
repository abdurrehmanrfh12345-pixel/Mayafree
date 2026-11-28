package defpackage;

import android.content.Context;
import java.util.List;

/* loaded from: classes.dex */
public final class WW1 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ InterfaceC1367Nd1 O;
    public final /* synthetic */ boolean P;
    public final /* synthetic */ J92 Q;
    public final /* synthetic */ InterfaceC1367Nd1 R;
    public final /* synthetic */ InterfaceC1367Nd1 S;
    public final /* synthetic */ InterfaceC1367Nd1 T;
    public final /* synthetic */ InterfaceC7329sT U;
    public final /* synthetic */ Context V;
    public final /* synthetic */ I62 W;
    public final /* synthetic */ InterfaceC0543Ff0 X;
    public final /* synthetic */ InterfaceC1367Nd1 Y;
    public final /* synthetic */ InterfaceC0543Ff0 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WW1(InterfaceC1367Nd1 interfaceC1367Nd1, boolean z, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, InterfaceC1367Nd1 interfaceC1367Nd14, InterfaceC1367Nd1 interfaceC1367Nd15, AS as, Context context, I62 i62, BU0 bu0, InterfaceC1367Nd1 interfaceC1367Nd16, BU0 bu02) {
        super(1);
        this.O = interfaceC1367Nd1;
        this.P = z;
        this.Q = interfaceC1367Nd12;
        this.R = interfaceC1367Nd13;
        this.S = interfaceC1367Nd14;
        this.T = interfaceC1367Nd15;
        this.U = as;
        this.V = context;
        this.W = i62;
        this.X = bu0;
        this.Y = interfaceC1367Nd16;
        this.Z = bu02;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        C9024zF0 c9024zF0 = (C9024zF0) obj;
        List list = (List) this.O.getValue();
        c9024zF0.p(list.size(), new MR0(25, list), new MR0(26, list), new C5802mM(new FU0(list, this.P, (InterfaceC1367Nd1) this.Q, this.R, this.S, this.T, (AS) this.U, this.V, this.W, (BU0) this.X, this.Y), true, -632812321));
        int i = 21;
        C9024zF0.o(c9024zF0, "ask", new C5802mM(new C3726e4(i, (BU0) this.Z, this.R), true, 1559082502), 2);
        return C0589Fq2.a;
    }
}
