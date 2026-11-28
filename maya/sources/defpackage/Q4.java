package defpackage;

import android.content.Context;
import java.util.List;

/* loaded from: classes.dex */
public final class Q4 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public InterfaceC1367Nd1 R;
    public UU1 S;
    public int T;
    public final /* synthetic */ Context U;
    public final /* synthetic */ InterfaceC0543Ff0 V;
    public final /* synthetic */ InterfaceC1367Nd1 W;
    public final /* synthetic */ InterfaceC1367Nd1 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Q4(Context context, InterfaceC0543Ff0 interfaceC0543Ff0, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, CS cs) {
        super(2, cs);
        this.U = context;
        this.V = interfaceC0543Ff0;
        this.W = interfaceC1367Nd1;
        this.X = interfaceC1367Nd12;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((Q4) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new Q4(this.U, this.V, this.W, this.X, cs);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x00bc A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00ae A[RETURN] */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        UU1 uu1;
        InterfaceC1367Nd1 interfaceC1367Nd1;
        Object i;
        Object a;
        InterfaceC1367Nd1 interfaceC1367Nd12;
        Object a2;
        InterfaceC1367Nd1 interfaceC1367Nd13;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i2 = this.T;
        InterfaceC0543Ff0 interfaceC0543Ff0 = this.V;
        InterfaceC1367Nd1 interfaceC1367Nd14 = this.X;
        Context context = this.U;
        if (i2 == 0) {
            LX2.c(obj);
            uu1 = IW1.g;
            IW1 d = uu1.d(context);
            interfaceC1367Nd1 = this.W;
            this.R = interfaceC1367Nd1;
            this.S = uu1;
            this.T = 1;
            i = AbstractC7070rQ2.i(d.f, this);
            if (i == enumC7579tT) {
                return enumC7579tT;
            }
        } else if (i2 == 1) {
            uu1 = this.S;
            InterfaceC1367Nd1 interfaceC1367Nd15 = this.R;
            LX2.c(obj);
            interfaceC1367Nd1 = interfaceC1367Nd15;
            i = obj;
        } else {
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    interfaceC1367Nd13 = this.R;
                    LX2.c(obj);
                    a2 = obj;
                    interfaceC1367Nd13.setValue((List) a2);
                    interfaceC0543Ff0.l((List) interfaceC1367Nd14.getValue());
                    return C0589Fq2.a;
                }
                LX2.c(obj);
                C6656pm c6656pm = C6656pm.a;
                this.R = interfaceC1367Nd14;
                this.T = 4;
                a2 = c6656pm.a(context, this);
                if (a2 == enumC7579tT) {
                    return enumC7579tT;
                }
                interfaceC1367Nd13 = interfaceC1367Nd14;
                interfaceC1367Nd13.setValue((List) a2);
                interfaceC0543Ff0.l((List) interfaceC1367Nd14.getValue());
                return C0589Fq2.a;
            }
            InterfaceC1367Nd1 interfaceC1367Nd16 = this.R;
            LX2.c(obj);
            a = obj;
            interfaceC1367Nd12 = interfaceC1367Nd16;
            interfaceC1367Nd12.setValue((List) a);
            interfaceC0543Ff0.l((List) interfaceC1367Nd14.getValue());
            C6656pm c6656pm2 = C6656pm.a;
            this.R = null;
            this.T = 3;
            if (KX2.h(AbstractC7349sY.b, new C6406om(context, null), this) == enumC7579tT) {
                return enumC7579tT;
            }
            C6656pm c6656pm3 = C6656pm.a;
            this.R = interfaceC1367Nd14;
            this.T = 4;
            a2 = c6656pm3.a(context, this);
            if (a2 == enumC7579tT) {
            }
        }
        V41 v41 = (V41) i;
        uu1.getClass();
        interfaceC1367Nd1.setValue(Boolean.valueOf((v41.q || v41.p > 0) && v41.r > 0));
        C6656pm c6656pm4 = C6656pm.a;
        this.R = interfaceC1367Nd14;
        this.S = null;
        this.T = 2;
        a = c6656pm4.a(context, this);
        if (a == enumC7579tT) {
            return enumC7579tT;
        }
        interfaceC1367Nd12 = interfaceC1367Nd14;
        interfaceC1367Nd12.setValue((List) a);
        interfaceC0543Ff0.l((List) interfaceC1367Nd14.getValue());
        C6656pm c6656pm22 = C6656pm.a;
        this.R = null;
        this.T = 3;
        if (KX2.h(AbstractC7349sY.b, new C6406om(context, null), this) == enumC7579tT) {
        }
        C6656pm c6656pm32 = C6656pm.a;
        this.R = interfaceC1367Nd14;
        this.T = 4;
        a2 = c6656pm32.a(context, this);
        if (a2 == enumC7579tT) {
        }
    }
}
