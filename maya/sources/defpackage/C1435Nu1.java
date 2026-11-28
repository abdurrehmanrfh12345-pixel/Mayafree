package defpackage;

import android.content.Context;

/* renamed from: Nu1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1435Nu1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ Context R;
    public final /* synthetic */ String S;
    public final /* synthetic */ String T;
    public final /* synthetic */ InterfaceC1367Nd1 U;
    public final /* synthetic */ InterfaceC1367Nd1 V;
    public final /* synthetic */ InterfaceC1367Nd1 W;
    public final /* synthetic */ C2663Zp1 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1435Nu1(CS cs, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, C2663Zp1 c2663Zp1, Context context, String str, String str2) {
        super(2, cs);
        this.R = context;
        this.S = str;
        this.T = str2;
        this.U = interfaceC1367Nd1;
        this.V = interfaceC1367Nd12;
        this.W = interfaceC1367Nd13;
        this.X = c2663Zp1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        C1435Nu1 c1435Nu1 = (C1435Nu1) r((CS) obj2, (InterfaceC7329sT) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        c1435Nu1.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C1435Nu1(cs, this.U, this.V, this.W, this.X, this.R, this.S, this.T);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        C5751m90 c5751m90 = C5751m90.a;
        Context context = this.R;
        C5751m90.e(context);
        String str = this.S;
        C8610xa2 a = C5751m90.a(str);
        String str2 = a != null ? a.b : null;
        if (str2 == null) {
            str2 = "";
        }
        this.U.setValue(str2);
        int i = 0;
        C2663Zp1 c2663Zp1 = this.X;
        InterfaceC1367Nd1 interfaceC1367Nd1 = this.V;
        InterfaceC1367Nd1 interfaceC1367Nd12 = this.W;
        String str3 = this.T;
        if (str3 != null) {
            interfaceC1367Nd12.setValue(((Boolean) interfaceC1367Nd1.getValue()).booleanValue() ? AbstractC3867ed0.b(context, str3) : H30.N);
            c2663Zp1.i(0);
        } else {
            interfaceC1367Nd12.setValue(QJ2.j(context, str));
            if (((Boolean) interfaceC1367Nd1.getValue()).booleanValue()) {
                C6383og0 c6383og0 = C6383og0.a;
                i = C6383og0.d(context);
            }
            c2663Zp1.i(i);
        }
        return C0589Fq2.a;
    }
}
