package defpackage;

import android.content.Context;

/* loaded from: classes.dex */
public final class LF1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public InterfaceC1367Nd1 R;
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ Context U;
    public final /* synthetic */ InterfaceC1367Nd1 V;
    public final /* synthetic */ InterfaceC1367Nd1 W;
    public final /* synthetic */ InterfaceC1367Nd1 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LF1(CS cs, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, Context context) {
        super(2, cs);
        this.U = context;
        this.V = interfaceC1367Nd1;
        this.W = interfaceC1367Nd12;
        this.X = interfaceC1367Nd13;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((LF1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        LF1 lf1 = new LF1(cs, this.V, this.W, this.X, this.U);
        lf1.T = obj;
        return lf1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x00bf, code lost:
    
        if (((java.lang.Boolean) r6).booleanValue() == false) goto L52;
     */
    /* JADX WARN: Removed duplicated region for block: B:10:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00a5  */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        InterfaceC1367Nd1 interfaceC1367Nd1;
        Object rk1;
        Object rk12;
        Object rk13;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.S;
        Context context = this.U;
        boolean z = true;
        if (i == 0) {
            LX2.c(obj);
            InterfaceC7329sT interfaceC7329sT = (InterfaceC7329sT) this.T;
            InterfaceC1367Nd1 interfaceC1367Nd12 = this.V;
            try {
                C4536hI0 r = C4536hI0.w.r(context);
                this.T = interfaceC7329sT;
                this.R = interfaceC1367Nd12;
                this.S = 1;
                obj = r.b.k(this);
                if (obj == enumC7579tT) {
                    return enumC7579tT;
                }
                interfaceC1367Nd1 = interfaceC1367Nd12;
            } catch (Throwable th) {
                th = th;
                interfaceC1367Nd1 = interfaceC1367Nd12;
                rk1 = new RK1(th);
                Boolean bool = Boolean.FALSE;
                if (rk1 instanceof RK1) {
                }
                interfaceC1367Nd1.setValue((Boolean) rk1);
                rk12 = Boolean.valueOf(C4971j2.f.t(context).i());
                Object obj2 = Boolean.FALSE;
                if (rk12 instanceof RK1) {
                }
                this.W.setValue((Boolean) rk12);
                if (C2313Wg.b.s(context).a.getBoolean("fingerprint", false)) {
                }
                z = false;
                this.X.setValue(Boolean.valueOf(z));
                return C0589Fq2.a;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC1367Nd1 = this.R;
            try {
                LX2.c(obj);
            } catch (Throwable th2) {
                th = th2;
                rk1 = new RK1(th);
                Boolean bool2 = Boolean.FALSE;
                if (rk1 instanceof RK1) {
                }
                interfaceC1367Nd1.setValue((Boolean) rk1);
                rk12 = Boolean.valueOf(C4971j2.f.t(context).i());
                Object obj22 = Boolean.FALSE;
                if (rk12 instanceof RK1) {
                }
                this.W.setValue((Boolean) rk12);
                if (C2313Wg.b.s(context).a.getBoolean("fingerprint", false)) {
                    try {
                        rk13 = Boolean.valueOf(AbstractC4068fQ2.g() == null);
                    } catch (Throwable th3) {
                        rk13 = new RK1(th3);
                    }
                    Object obj3 = Boolean.FALSE;
                    if (rk13 instanceof RK1) {
                    }
                }
                z = false;
                this.X.setValue(Boolean.valueOf(z));
                return C0589Fq2.a;
            }
        }
        rk1 = Boolean.valueOf(!AbstractC2396Xa2.p((CharSequence) obj));
        Boolean bool22 = Boolean.FALSE;
        if (rk1 instanceof RK1) {
            rk1 = bool22;
        }
        interfaceC1367Nd1.setValue((Boolean) rk1);
        try {
            rk12 = Boolean.valueOf(C4971j2.f.t(context).i());
        } catch (Throwable th4) {
            rk12 = new RK1(th4);
        }
        Object obj222 = Boolean.FALSE;
        if (rk12 instanceof RK1) {
            rk12 = obj222;
        }
        this.W.setValue((Boolean) rk12);
        if (C2313Wg.b.s(context).a.getBoolean("fingerprint", false) && AbstractC4068fQ2.c(context) == EnumC4110fb0.N) {
            rk13 = Boolean.valueOf(AbstractC4068fQ2.g() == null);
            Object obj32 = Boolean.FALSE;
            if (rk13 instanceof RK1) {
                rk13 = obj32;
            }
        }
        z = false;
        this.X.setValue(Boolean.valueOf(z));
        return C0589Fq2.a;
    }
}
