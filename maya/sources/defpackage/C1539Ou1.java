package defpackage;

import android.content.Context;

/* renamed from: Ou1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1539Ou1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ String T;
    public final /* synthetic */ InterfaceC1367Nd1 U;
    public final /* synthetic */ Context V;
    public final /* synthetic */ String W;
    public final /* synthetic */ InterfaceC1367Nd1 X;
    public final /* synthetic */ InterfaceC1367Nd1 Y;
    public final /* synthetic */ C2663Zp1 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1539Ou1(CS cs, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, C2663Zp1 c2663Zp1, Context context, String str, String str2) {
        super(2, cs);
        this.T = str;
        this.U = interfaceC1367Nd1;
        this.V = context;
        this.W = str2;
        this.X = interfaceC1367Nd12;
        this.Y = interfaceC1367Nd13;
        this.Z = c2663Zp1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C1539Ou1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        InterfaceC1367Nd1 interfaceC1367Nd1 = this.Y;
        C2663Zp1 c2663Zp1 = this.Z;
        String str = this.T;
        C1539Ou1 c1539Ou1 = new C1539Ou1(cs, this.U, this.X, interfaceC1367Nd1, c2663Zp1, this.V, str, this.W);
        c1539Ou1.S = obj;
        return c1539Ou1;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        if (i == 0) {
            LX2.c(obj);
            String str = this.T;
            if (str == null) {
                this.U.setValue(H30.N);
                return c0589Fq2;
            }
            LV lv = AbstractC7349sY.b;
            C1435Nu1 c1435Nu1 = new C1435Nu1(null, this.X, this.Y, this.U, this.Z, this.V, str, this.W);
            this.R = 1;
            if (KX2.h(lv, c1435Nu1, this) == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        return c0589Fq2;
    }
}
