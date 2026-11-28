package defpackage;

import android.content.Context;
import com.getmaya.android.agentic.HunterSttNative;

/* renamed from: oh, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6386oh extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public InterfaceC1367Nd1 R;
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ Context U;
    public final /* synthetic */ InterfaceC1367Nd1 V;
    public final /* synthetic */ InterfaceC1367Nd1 W;
    public final /* synthetic */ InterfaceC1367Nd1 X;
    public final /* synthetic */ InterfaceC1367Nd1 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6386oh(Context context, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, InterfaceC1367Nd1 interfaceC1367Nd14, CS cs) {
        super(2, cs);
        this.U = context;
        this.V = interfaceC1367Nd1;
        this.W = interfaceC1367Nd12;
        this.X = interfaceC1367Nd13;
        this.Y = interfaceC1367Nd14;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C6386oh) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C6386oh c6386oh = new C6386oh(this.U, this.V, this.W, this.X, this.Y, cs);
        c6386oh.T = obj;
        return c6386oh;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        InterfaceC1367Nd1 interfaceC1367Nd1;
        Object rk1;
        Object rk12;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.S;
        Context context = this.U;
        if (i == 0) {
            LX2.c(obj);
            InterfaceC7329sT interfaceC7329sT = (InterfaceC7329sT) this.T;
            this.V.setValue(AbstractC4068fQ2.c(context));
            this.T = interfaceC7329sT;
            InterfaceC1367Nd1 interfaceC1367Nd12 = this.W;
            this.R = interfaceC1367Nd12;
            this.S = 1;
            Object h = KX2.h(AbstractC7349sY.b, new C3444cw2(context, null), this);
            if (h == enumC7579tT) {
                return enumC7579tT;
            }
            interfaceC1367Nd1 = interfaceC1367Nd12;
            obj = h;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC1367Nd1 = this.R;
            LX2.c(obj);
        }
        interfaceC1367Nd1.setValue((EnumC2943aw2) obj);
        try {
            rk1 = Boolean.valueOf(HunterSttNative.INSTANCE.getAvailable());
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        Object obj2 = Boolean.FALSE;
        if (rk1 instanceof RK1) {
            rk1 = obj2;
        }
        this.X.setValue((Boolean) rk1);
        try {
            C5751m90 c5751m90 = C5751m90.a;
            C5751m90.e(context);
            rk12 = Boolean.valueOf(C5751m90.d());
        } catch (Throwable th2) {
            rk12 = new RK1(th2);
        }
        Object obj3 = Boolean.FALSE;
        if (rk12 instanceof RK1) {
            rk12 = obj3;
        }
        this.Y.setValue((Boolean) rk12);
        return C0589Fq2.a;
    }
}
