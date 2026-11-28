package defpackage;

import android.content.Context;
import java.util.Map;

/* renamed from: t4, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7479t4 extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ C6906qm O;
    public final /* synthetic */ boolean P;
    public final /* synthetic */ EnumC2336Wl2 Q;
    public final /* synthetic */ InterfaceC0543Ff0 R;
    public final /* synthetic */ InterfaceC1367Nd1 S;
    public final /* synthetic */ InterfaceC1367Nd1 T;
    public final /* synthetic */ InterfaceC7329sT U;
    public final /* synthetic */ InterfaceC1367Nd1 V;
    public final /* synthetic */ J92 W;
    public final /* synthetic */ InterfaceC1367Nd1 X;
    public final /* synthetic */ Context Y;
    public final /* synthetic */ InterfaceC1367Nd1 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7479t4(C6906qm c6906qm, boolean z, EnumC2336Wl2 enumC2336Wl2, F3 f3, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC7329sT interfaceC7329sT, InterfaceC1367Nd1 interfaceC1367Nd13, InterfaceC1367Nd1 interfaceC1367Nd14, InterfaceC1367Nd1 interfaceC1367Nd15, Context context, InterfaceC1367Nd1 interfaceC1367Nd16) {
        super(0);
        this.O = c6906qm;
        this.P = z;
        this.Q = enumC2336Wl2;
        this.R = f3;
        this.S = interfaceC1367Nd1;
        this.T = interfaceC1367Nd12;
        this.U = interfaceC7329sT;
        this.V = interfaceC1367Nd13;
        this.W = interfaceC1367Nd14;
        this.X = interfaceC1367Nd15;
        this.Y = context;
        this.Z = interfaceC1367Nd16;
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        C6906qm c6906qm = this.O;
        EnumC2336Wl2 w = AbstractC7074rR2.w(c6906qm, this.P, this.Q);
        if (w != null) {
            this.S.setValue(new C1727Qp1(c6906qm.c, w));
        } else {
            InterfaceC0543Ff0 interfaceC0543Ff0 = this.R;
            String str = c6906qm.a;
            interfaceC0543Ff0.l(str);
            if (!TX2.b(((Map) this.T.getValue()).get(str), Boolean.TRUE)) {
                C6906qm c6906qm2 = this.O;
                AbstractC7074rR2.q(this.U, this.V, (InterfaceC1367Nd1) this.W, this.X, this.Y, this.Z, c6906qm2);
            }
        }
        return C0589Fq2.a;
    }
}
