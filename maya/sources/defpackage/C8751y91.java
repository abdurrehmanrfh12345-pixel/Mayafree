package defpackage;

import android.content.Context;
import java.util.List;

/* renamed from: y91, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8751y91 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ Context T;
    public final /* synthetic */ InterfaceC1367Nd1 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8751y91(CS cs, InterfaceC1367Nd1 interfaceC1367Nd1, Context context) {
        super(2, cs);
        this.T = context;
        this.U = interfaceC1367Nd1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C8751y91) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C8751y91 c8751y91 = new C8751y91(cs, this.U, this.T);
        c8751y91.S = obj;
        return c8751y91;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x004e  */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        InterfaceC1367Nd1 interfaceC1367Nd1;
        Throwable th;
        Object rk1;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            InterfaceC1367Nd1 interfaceC1367Nd12 = this.U;
            try {
                C2876ag q = C2876ag.i.q(this.T);
                this.S = interfaceC1367Nd12;
                this.R = 1;
                Object b = q.b(this);
                if (b == enumC7579tT) {
                    return enumC7579tT;
                }
                interfaceC1367Nd1 = interfaceC1367Nd12;
                obj = b;
            } catch (Throwable th2) {
                interfaceC1367Nd1 = interfaceC1367Nd12;
                th = th2;
                rk1 = new RK1(th);
                H30 h30 = H30.N;
                if (rk1 instanceof RK1) {
                }
                interfaceC1367Nd1.setValue((List) rk1);
                return C0589Fq2.a;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC1367Nd1 = (InterfaceC1367Nd1) this.S;
            try {
                LX2.c(obj);
            } catch (Throwable th3) {
                th = th3;
                rk1 = new RK1(th);
                H30 h302 = H30.N;
                if (rk1 instanceof RK1) {
                }
                interfaceC1367Nd1.setValue((List) rk1);
                return C0589Fq2.a;
            }
        }
        rk1 = (List) obj;
        H30 h3022 = H30.N;
        if (rk1 instanceof RK1) {
            rk1 = h3022;
        }
        interfaceC1367Nd1.setValue((List) rk1);
        return C0589Fq2.a;
    }
}
