package defpackage;

import android.content.Context;

/* renamed from: j1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4966j1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public InterfaceC1367Nd1 R;
    public int S;
    public final /* synthetic */ Context T;
    public final /* synthetic */ InterfaceC1367Nd1 U;
    public final /* synthetic */ InterfaceC1367Nd1 V;
    public final /* synthetic */ InterfaceC1367Nd1 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4966j1(CS cs, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, Context context) {
        super(2, cs);
        this.T = context;
        this.U = interfaceC1367Nd1;
        this.V = interfaceC1367Nd12;
        this.W = interfaceC1367Nd13;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C4966j1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C4966j1(cs, this.U, this.V, this.W, this.T);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC3958f enumC3958f;
        InterfaceC1367Nd1 interfaceC1367Nd1;
        InterfaceC1367Nd1 interfaceC1367Nd12;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.S;
        if (i == 0) {
            LX2.c(obj);
            C3707e c3707e = C3707e.a;
            Context context = this.T;
            EnumC6462p l = C3707e.l(context);
            InterfaceC1367Nd1 interfaceC1367Nd13 = this.U;
            interfaceC1367Nd13.setValue(l);
            this.V.setValue(Boolean.valueOf(context.checkSelfPermission("android.permission.WRITE_SECURE_SETTINGS") == 0));
            EnumC6462p enumC6462p = (EnumC6462p) interfaceC1367Nd13.getValue();
            EnumC6462p enumC6462p2 = EnumC6462p.P;
            enumC3958f = null;
            interfaceC1367Nd1 = this.W;
            if (enumC6462p == enumC6462p2) {
                LV lv = AbstractC7349sY.b;
                C4717i1 c4717i1 = new C4717i1(context, null);
                this.R = interfaceC1367Nd1;
                this.S = 1;
                obj = KX2.h(lv, c4717i1, this);
                if (obj == enumC7579tT) {
                    return enumC7579tT;
                }
                interfaceC1367Nd12 = interfaceC1367Nd1;
            }
            interfaceC1367Nd1.setValue(enumC3958f);
            return C0589Fq2.a;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        interfaceC1367Nd12 = this.R;
        LX2.c(obj);
        enumC3958f = (EnumC3958f) obj;
        interfaceC1367Nd1 = interfaceC1367Nd12;
        interfaceC1367Nd1.setValue(enumC3958f);
        return C0589Fq2.a;
    }
}
