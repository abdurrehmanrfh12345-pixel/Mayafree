package defpackage;

import android.content.Context;

/* renamed from: Eg, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0442Eg extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ Context P;
    public final /* synthetic */ String Q;
    public final /* synthetic */ String R;
    public final /* synthetic */ String S;
    public final /* synthetic */ InterfaceC1367Nd1 T;
    public final /* synthetic */ InterfaceC0259Cm0 U;
    public final /* synthetic */ InterfaceC7329sT V;
    public final /* synthetic */ InterfaceC0543Ff0 W;
    public final /* synthetic */ InterfaceC1367Nd1 X;
    public final /* synthetic */ Context Y;
    public final /* synthetic */ InterfaceC1367Nd1 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0442Eg(Context context, String str, String str2, String str3, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC0259Cm0 interfaceC0259Cm0, AS as, InterfaceC0543Ff0 interfaceC0543Ff0, InterfaceC1367Nd1 interfaceC1367Nd12, Context context2, InterfaceC1367Nd1 interfaceC1367Nd13, int i) {
        super(0);
        this.O = i;
        this.P = context;
        this.Q = str;
        this.R = str2;
        this.S = str3;
        this.T = interfaceC1367Nd1;
        this.U = interfaceC0259Cm0;
        this.V = as;
        this.W = interfaceC0543Ff0;
        this.X = interfaceC1367Nd12;
        this.Y = context2;
        this.Z = interfaceC1367Nd13;
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        switch (this.O) {
            case 0:
                AS as = (AS) this.V;
                InterfaceC1367Nd1 interfaceC1367Nd1 = this.T;
                interfaceC1367Nd1.setValue(null);
                Context context = this.P;
                AbstractC4068fQ2.a(context, this.Q, this.R, this.S, new C0858Ig(context, this.U, as, this.W, this.X, this.Y, this.Z, interfaceC1367Nd1));
                return C0589Fq2.a;
            default:
                AS as2 = (AS) this.V;
                InterfaceC1367Nd1 interfaceC1367Nd12 = this.T;
                interfaceC1367Nd12.setValue(null);
                Context context2 = this.P;
                AbstractC4068fQ2.a(context2, this.Q, this.R, this.S, new C0858Ig(context2, this.U, as2, this.W, this.X, this.Y, this.Z, interfaceC1367Nd12));
                return C0589Fq2.a;
        }
    }
}
