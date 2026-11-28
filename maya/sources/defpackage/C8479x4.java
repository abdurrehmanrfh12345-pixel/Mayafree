package defpackage;

import android.content.Context;

/* renamed from: x4, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8479x4 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ C6906qm S;
    public final /* synthetic */ Context T;
    public final /* synthetic */ InterfaceC1367Nd1 U;
    public final /* synthetic */ InterfaceC1367Nd1 V;
    public final /* synthetic */ InterfaceC1367Nd1 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8479x4(C6906qm c6906qm, CS cs, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, Context context) {
        super(2, cs);
        this.S = c6906qm;
        this.T = context;
        this.U = interfaceC1367Nd1;
        this.V = interfaceC1367Nd12;
        this.W = interfaceC1367Nd13;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C8479x4) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        InterfaceC1367Nd1 interfaceC1367Nd1 = this.V;
        InterfaceC1367Nd1 interfaceC1367Nd12 = this.W;
        return new C8479x4(this.S, cs, this.U, interfaceC1367Nd1, interfaceC1367Nd12, this.T);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        Object c;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        InterfaceC1367Nd1 interfaceC1367Nd1 = this.U;
        Context context = this.T;
        C6906qm c6906qm = this.S;
        if (i == 0) {
            LX2.c(obj);
            C0362Dm c0362Dm = C0362Dm.a;
            String str = c6906qm.a;
            C8229w4 c8229w4 = new C8229w4(context, c6906qm, interfaceC1367Nd1, null, 0);
            this.R = 1;
            c = c0362Dm.c(str, c8229w4, this);
            if (c == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                LX2.c(obj);
                this.V.setValue(null);
                InterfaceC1367Nd1 interfaceC1367Nd12 = this.W;
                interfaceC1367Nd12.setValue(Integer.valueOf(((Number) interfaceC1367Nd12.getValue()).intValue() + 1));
                return C0589Fq2.a;
            }
            LX2.c(obj);
            c = obj;
        }
        InterfaceC1090Km interfaceC1090Km = (InterfaceC1090Km) c;
        if (interfaceC1090Km != null) {
            interfaceC1367Nd1.setValue(interfaceC1090Km);
            if (interfaceC1090Km instanceof C0778Hm) {
                LV lv = AbstractC7349sY.b;
                C7979v4 c7979v4 = new C7979v4(c6906qm, null, context);
                this.R = 2;
                if (KX2.h(lv, c7979v4, this) == enumC7579tT) {
                    return enumC7579tT;
                }
            }
        }
        this.V.setValue(null);
        InterfaceC1367Nd1 interfaceC1367Nd122 = this.W;
        interfaceC1367Nd122.setValue(Integer.valueOf(((Number) interfaceC1367Nd122.getValue()).intValue() + 1));
        return C0589Fq2.a;
    }
}
