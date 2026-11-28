package defpackage;

import android.content.Context;
import java.time.format.DateTimeFormatter;

/* renamed from: ke1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5376ke1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public InterfaceC1367Nd1 R;
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ Context U;
    public final /* synthetic */ InterfaceC1367Nd1 V;
    public final /* synthetic */ InterfaceC1367Nd1 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5376ke1(CS cs, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, Context context) {
        super(2, cs);
        this.U = context;
        this.V = interfaceC1367Nd1;
        this.W = interfaceC1367Nd12;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C5376ke1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C5376ke1 c5376ke1 = new C5376ke1(cs, this.V, this.W, this.U);
        c5376ke1.T = obj;
        return c5376ke1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x009f A[RETURN] */
    /* JADX WARN: Type inference failed for: r1v11, types: [Nd1] */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v2, types: [Nd1] */
    /* JADX WARN: Type inference failed for: r1v7, types: [Nd1, java.lang.Object] */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        Object rk1;
        ?? r1;
        InterfaceC1367Nd1 interfaceC1367Nd1;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.S;
        InterfaceC1367Nd1 interfaceC1367Nd12 = this.V;
        Context context = this.U;
        try {
        } catch (Throwable th) {
            rk1 = new RK1(th);
            r1 = i;
        }
        if (i == 0) {
            LX2.c(obj);
            InterfaceC7329sT interfaceC7329sT = (InterfaceC7329sT) this.T;
            LV lv = AbstractC7349sY.b;
            C4876ie1 c4876ie1 = new C4876ie1(context, null);
            this.T = interfaceC7329sT;
            this.R = interfaceC1367Nd12;
            this.S = 1;
            obj = KX2.h(lv, c4876ie1, this);
            if (obj == enumC7579tT) {
                return enumC7579tT;
            }
            interfaceC1367Nd1 = interfaceC1367Nd12;
        } else {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    interfaceC1367Nd12 = (InterfaceC1367Nd1) this.T;
                    LX2.c(obj);
                    DateTimeFormatter dateTimeFormatter = AbstractC8375we1.a;
                    interfaceC1367Nd12.setValue((C2933au0) obj);
                    return C0589Fq2.a;
                }
                ?? r12 = (InterfaceC1367Nd1) this.T;
                LX2.c(obj);
                i = r12;
                rk1 = (AbstractC1019Ju0) obj;
                r1 = i;
                Object obj2 = C0915Iu0.a;
                if (rk1 instanceof RK1) {
                    rk1 = obj2;
                }
                DateTimeFormatter dateTimeFormatter2 = AbstractC8375we1.a;
                r1.setValue((AbstractC1019Ju0) rk1);
                LV lv2 = AbstractC7349sY.b;
                C5125je1 c5125je1 = new C5125je1(context, null);
                this.T = interfaceC1367Nd12;
                this.R = null;
                this.S = 3;
                obj = KX2.h(lv2, c5125je1, this);
                if (obj == enumC7579tT) {
                    return enumC7579tT;
                }
                DateTimeFormatter dateTimeFormatter3 = AbstractC8375we1.a;
                interfaceC1367Nd12.setValue((C2933au0) obj);
                return C0589Fq2.a;
            }
            interfaceC1367Nd1 = this.R;
            LX2.c(obj);
        }
        DateTimeFormatter dateTimeFormatter4 = AbstractC8375we1.a;
        interfaceC1367Nd1.setValue((C2933au0) obj);
        ?? r13 = this.W;
        C1538Ou0 c1538Ou0 = C1538Ou0.a;
        this.T = r13;
        this.R = null;
        this.S = 2;
        obj = KX2.h(AbstractC7349sY.b, new C1330Mu0(context, null), this);
        i = r13;
        if (obj == enumC7579tT) {
            return enumC7579tT;
        }
        rk1 = (AbstractC1019Ju0) obj;
        r1 = i;
        Object obj22 = C0915Iu0.a;
        if (rk1 instanceof RK1) {
        }
        DateTimeFormatter dateTimeFormatter22 = AbstractC8375we1.a;
        r1.setValue((AbstractC1019Ju0) rk1);
        LV lv22 = AbstractC7349sY.b;
        C5125je1 c5125je12 = new C5125je1(context, null);
        this.T = interfaceC1367Nd12;
        this.R = null;
        this.S = 3;
        obj = KX2.h(lv22, c5125je12, this);
        if (obj == enumC7579tT) {
        }
        DateTimeFormatter dateTimeFormatter32 = AbstractC8375we1.a;
        interfaceC1367Nd12.setValue((C2933au0) obj);
        return C0589Fq2.a;
    }
}
