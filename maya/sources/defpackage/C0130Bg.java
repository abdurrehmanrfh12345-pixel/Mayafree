package defpackage;

import android.content.Context;

/* renamed from: Bg, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0130Bg extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ boolean S;
    public final /* synthetic */ InterfaceC1367Nd1 T;
    public final /* synthetic */ Context U;
    public final /* synthetic */ String V;
    public final /* synthetic */ String W;
    public final /* synthetic */ String X;
    public final /* synthetic */ InterfaceC1367Nd1 Y;
    public final /* synthetic */ InterfaceC0259Cm0 Z;
    public final /* synthetic */ InterfaceC7329sT a0;
    public final /* synthetic */ InterfaceC0543Ff0 b0;
    public final /* synthetic */ InterfaceC1367Nd1 c0;
    public final /* synthetic */ Context d0;
    public final /* synthetic */ InterfaceC1367Nd1 e0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0130Bg(boolean z, InterfaceC1367Nd1 interfaceC1367Nd1, Context context, String str, String str2, String str3, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC0259Cm0 interfaceC0259Cm0, AS as, InterfaceC0543Ff0 interfaceC0543Ff0, InterfaceC1367Nd1 interfaceC1367Nd13, Context context2, InterfaceC1367Nd1 interfaceC1367Nd14, CS cs) {
        super(2, cs);
        this.S = z;
        this.T = interfaceC1367Nd1;
        this.U = context;
        this.V = str;
        this.W = str2;
        this.X = str3;
        this.Y = interfaceC1367Nd12;
        this.Z = interfaceC0259Cm0;
        this.a0 = as;
        this.b0 = interfaceC0543Ff0;
        this.c0 = interfaceC1367Nd13;
        this.d0 = context2;
        this.e0 = interfaceC1367Nd14;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C0130Bg) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        InterfaceC1367Nd1 interfaceC1367Nd1 = this.c0;
        return new C0130Bg(this.S, this.T, this.U, this.V, this.W, this.X, this.Y, this.Z, (AS) this.a0, this.b0, interfaceC1367Nd1, this.d0, this.e0, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            if (this.S && ((Boolean) this.T.getValue()).booleanValue()) {
                this.R = 1;
                if (AbstractC4040fJ2.d(400L, this) == enumC7579tT) {
                    return enumC7579tT;
                }
            }
            return C0589Fq2.a;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        LX2.c(obj);
        AS as = (AS) this.a0;
        InterfaceC1367Nd1 interfaceC1367Nd1 = this.Y;
        interfaceC1367Nd1.setValue(null);
        Context context = this.U;
        AbstractC4068fQ2.a(context, this.V, this.W, this.X, new C0858Ig(context, this.Z, as, this.b0, this.c0, this.d0, this.e0, interfaceC1367Nd1));
        return C0589Fq2.a;
    }
}
