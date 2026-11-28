package defpackage;

import android.content.Context;
import java.util.ArrayList;

/* renamed from: Pg1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1587Pg1 extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ InterfaceC7329sT P;
    public final /* synthetic */ InterfaceC1367Nd1 Q;
    public final /* synthetic */ InterfaceC1367Nd1 R;
    public final /* synthetic */ Context S;
    public final /* synthetic */ InterfaceC1367Nd1 T;
    public final /* synthetic */ InterfaceC1367Nd1 U;
    public final /* synthetic */ InterfaceC1367Nd1 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1587Pg1(AS as, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, Context context, InterfaceC1367Nd1 interfaceC1367Nd13, InterfaceC1367Nd1 interfaceC1367Nd14, InterfaceC1367Nd1 interfaceC1367Nd15, int i) {
        super(0);
        this.O = i;
        this.P = as;
        this.Q = interfaceC1367Nd1;
        this.R = interfaceC1367Nd12;
        this.S = context;
        this.T = interfaceC1367Nd13;
        this.U = interfaceC1367Nd14;
        this.V = interfaceC1367Nd15;
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        InterfaceC7329sT interfaceC7329sT = this.P;
        InterfaceC1367Nd1 interfaceC1367Nd1 = this.Q;
        switch (this.O) {
            case 0:
                interfaceC1367Nd1.setValue(Boolean.TRUE);
                this.R.setValue(Boolean.FALSE);
                KX2.d(interfaceC7329sT, null, 0, new C1483Og1(null, this.T, this.U, this.V, this.S), 3);
                return c0589Fq2;
            default:
                ArrayList arrayList = AbstractC1444Nw2.a;
                interfaceC1367Nd1.setValue(Boolean.TRUE);
                InterfaceC1367Nd1 interfaceC1367Nd12 = this.V;
                KX2.d(interfaceC7329sT, null, 0, new C6949qw2(null, this.R, this.T, this.U, this.Q, interfaceC1367Nd12, this.S), 3);
                return c0589Fq2;
        }
    }
}
