package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public final class D0 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ String P;
    public final /* synthetic */ InterfaceC0439Ef0 Q;
    public final /* synthetic */ String R;
    public final /* synthetic */ InterfaceC0439Ef0 S;
    public final /* synthetic */ InterfaceC0439Ef0 T;
    public final /* synthetic */ String U;
    public final /* synthetic */ String V;
    public final /* synthetic */ List W;
    public final /* synthetic */ String X;
    public final /* synthetic */ int Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ D0(String str, C6819qQ0 c6819qQ0, String str2, InterfaceC0439Ef0 interfaceC0439Ef0, InterfaceC0439Ef0 interfaceC0439Ef02, String str3, String str4, List list, String str5, int i, int i2) {
        super(2);
        this.O = i2;
        this.P = str;
        this.Q = c6819qQ0;
        this.R = str2;
        this.S = interfaceC0439Ef0;
        this.T = interfaceC0439Ef02;
        this.U = str3;
        this.V = str4;
        this.W = list;
        this.X = str5;
        this.Y = i;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        switch (this.O) {
            case 0:
                ((Number) obj2).intValue();
                int h = LU2.h(this.Y | 1);
                String str = this.V;
                C6819qQ0 c6819qQ0 = (C6819qQ0) this.Q;
                DQ2.a(this.P, c6819qQ0, this.R, this.S, this.T, this.U, str, this.W, this.X, (TO) obj, h);
                return C0589Fq2.a;
            default:
                ((Number) obj2).intValue();
                int h2 = LU2.h(this.Y | 1);
                String str2 = this.V;
                C6819qQ0 c6819qQ02 = (C6819qQ0) this.Q;
                DQ2.a(this.P, c6819qQ02, this.R, this.S, this.T, this.U, str2, this.W, this.X, (TO) obj, h2);
                return C0589Fq2.a;
        }
    }
}
