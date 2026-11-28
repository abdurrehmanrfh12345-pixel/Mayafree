package defpackage;

import android.content.Context;

/* renamed from: y71, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8743y71 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ InterfaceC1367Nd1 S;
    public final /* synthetic */ InterfaceC1367Nd1 T;
    public final /* synthetic */ Context U;
    public final /* synthetic */ InterfaceC1367Nd1 V;
    public final /* synthetic */ InterfaceC1367Nd1 W;
    public final /* synthetic */ InterfaceC1367Nd1 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8743y71(CS cs, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, InterfaceC1367Nd1 interfaceC1367Nd14, InterfaceC1367Nd1 interfaceC1367Nd15, Context context) {
        super(2, cs);
        this.S = interfaceC1367Nd1;
        this.T = interfaceC1367Nd12;
        this.U = context;
        this.V = interfaceC1367Nd13;
        this.W = interfaceC1367Nd14;
        this.X = interfaceC1367Nd15;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C8743y71) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        InterfaceC1367Nd1 interfaceC1367Nd1 = this.W;
        InterfaceC1367Nd1 interfaceC1367Nd12 = this.X;
        return new C8743y71(cs, this.S, this.T, this.V, interfaceC1367Nd1, interfaceC1367Nd12, this.U);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        InterfaceC1367Nd1 interfaceC1367Nd1 = this.T;
        InterfaceC1367Nd1 interfaceC1367Nd12 = this.S;
        if (i == 0) {
            LX2.c(obj);
            if (!((Boolean) interfaceC1367Nd12.getValue()).booleanValue()) {
                return c0589Fq2;
            }
            this.R = 1;
            if (AbstractC4040fJ2.d(300L, this) == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1 && i != 2) {
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                LX2.c(obj);
                boolean booleanValue = ((Boolean) obj).booleanValue();
                interfaceC1367Nd1.setValue(null);
                Boolean bool = Boolean.FALSE;
                interfaceC1367Nd12.setValue(bool);
                InterfaceC1367Nd1 interfaceC1367Nd13 = this.V;
                this.W.setValue(Boolean.valueOf(booleanValue && !((Boolean) interfaceC1367Nd13.getValue()).booleanValue()));
                interfaceC1367Nd13.setValue(bool);
                InterfaceC1367Nd1 interfaceC1367Nd14 = this.X;
                interfaceC1367Nd14.setValue(Integer.valueOf(((Number) interfaceC1367Nd14.getValue()).intValue() + 1));
                return c0589Fq2;
            }
            LX2.c(obj);
        }
        do {
            C71 c71 = C71.o;
            if (!c71.i.get()) {
                LV lv = AbstractC7349sY.b;
                C8493x71 c8493x71 = new C8493x71(this.U, null);
                this.R = 3;
                obj = KX2.h(lv, c8493x71, this);
                if (obj == enumC7579tT) {
                    return enumC7579tT;
                }
                boolean booleanValue2 = ((Boolean) obj).booleanValue();
                interfaceC1367Nd1.setValue(null);
                Boolean bool2 = Boolean.FALSE;
                interfaceC1367Nd12.setValue(bool2);
                InterfaceC1367Nd1 interfaceC1367Nd132 = this.V;
                this.W.setValue(Boolean.valueOf(booleanValue2 && !((Boolean) interfaceC1367Nd132.getValue()).booleanValue()));
                interfaceC1367Nd132.setValue(bool2);
                InterfaceC1367Nd1 interfaceC1367Nd142 = this.X;
                interfaceC1367Nd142.setValue(Integer.valueOf(((Number) interfaceC1367Nd142.getValue()).intValue() + 1));
                return c0589Fq2;
            }
            interfaceC1367Nd1.setValue(c71.h());
            this.R = 2;
        } while (AbstractC4040fJ2.d(500L, this) != enumC7579tT);
        return enumC7579tT;
    }
}
