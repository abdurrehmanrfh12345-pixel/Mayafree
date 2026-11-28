package defpackage;

import android.content.Context;

/* loaded from: classes.dex */
public final class CS0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public C2663Zp1 R;
    public int S;
    public final /* synthetic */ C0204By1 T;
    public final /* synthetic */ boolean U;
    public final /* synthetic */ String V;
    public final /* synthetic */ Context W;
    public final /* synthetic */ C2663Zp1 X;
    public final /* synthetic */ InterfaceC1367Nd1 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CS0(C0204By1 c0204By1, boolean z, String str, Context context, C2663Zp1 c2663Zp1, InterfaceC1367Nd1 interfaceC1367Nd1, CS cs) {
        super(2, cs);
        this.T = c0204By1;
        this.U = z;
        this.V = str;
        this.W = context;
        this.X = c2663Zp1;
        this.Y = interfaceC1367Nd1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((CS0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new CS0(this.T, this.U, this.V, this.W, this.X, this.Y, cs);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0074, code lost:
    
        if (r11.f(r1) == true) goto L27;
     */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        C2663Zp1 c2663Zp1;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.S;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        String str = this.V;
        C2663Zp1 c2663Zp12 = this.X;
        C0204By1 c0204By1 = this.T;
        if (i == 0) {
            LX2.c(obj);
            c0204By1.v();
            LV lv = AbstractC7349sY.b;
            AS0 as0 = new AS0(null, this.W, str);
            this.R = c2663Zp12;
            this.S = 1;
            obj = KX2.h(lv, as0, this);
            if (obj == enumC7579tT) {
                return enumC7579tT;
            }
            c2663Zp1 = c2663Zp12;
        } else {
            if (i != 1) {
                if (i == 2) {
                    LX2.c(obj);
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c2663Zp1 = this.R;
            LX2.c(obj);
        }
        int intValue = ((Number) obj).intValue();
        C4061fP c4061fP = TS0.a;
        c2663Zp1.i(intValue);
        C3299cM1 c3299cM1 = (C3299cM1) c0204By1.i.N.getValue();
        if (c3299cM1 != null) {
            C5756mA1 c5756mA1 = ((C0308Cy1) c0204By1.e.N.getValue()).a;
            String str2 = c5756mA1 != null ? c5756mA1.a : null;
            if (str2 == null) {
                str2 = "";
            }
        }
        if (this.U) {
            this.Y.setValue(Boolean.TRUE);
            int h = c2663Zp12.h();
            this.R = null;
            this.S = 2;
            return c0204By1.q(h, this, str) == enumC7579tT ? enumC7579tT : c0589Fq2;
        }
        return c0589Fq2;
    }
}
