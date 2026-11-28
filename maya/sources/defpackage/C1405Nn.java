package defpackage;

import android.content.Context;
import android.content.Intent;
import com.getmaya.android.R;

/* renamed from: Nn, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1405Nn extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ Context T;
    public final /* synthetic */ InterfaceC1367Nd1 U;
    public final /* synthetic */ InterfaceC1367Nd1 V;
    public final /* synthetic */ InterfaceC1367Nd1 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1405Nn(CS cs, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, Context context) {
        super(2, cs);
        this.T = context;
        this.U = interfaceC1367Nd1;
        this.V = interfaceC1367Nd12;
        this.W = interfaceC1367Nd13;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C1405Nn) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C1405Nn c1405Nn = new C1405Nn(cs, this.U, this.V, this.W, this.T);
        c1405Nn.S = obj;
        return c1405Nn;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        Object rk1;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        InterfaceC1367Nd1 interfaceC1367Nd1 = this.U;
        Context context = this.T;
        try {
            if (i == 0) {
                LX2.c(obj);
                InterfaceC7329sT interfaceC7329sT = (InterfaceC7329sT) this.S;
                LV lv = AbstractC7349sY.b;
                C0652Gg1 c0652Gg1 = C0652Gg1.O;
                lv.getClass();
                InterfaceC5580lT c = AbstractC6588pV.c(lv, c0652Gg1);
                C1301Mn c1301Mn = new C1301Mn(context, null);
                this.S = interfaceC7329sT;
                this.R = 1;
                obj = KX2.h(c, c1301Mn, this);
                if (obj == enumC7579tT) {
                    return enumC7579tT;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                LX2.c(obj);
            }
            C1727Qp1 c1727Qp1 = (C1727Qp1) obj;
            interfaceC1367Nd1.setValue(null);
            C0589Fq2 c0589Fq2 = C0589Fq2.a;
            InterfaceC1367Nd1 interfaceC1367Nd12 = this.W;
            InterfaceC1367Nd1 interfaceC1367Nd13 = this.V;
            if (c1727Qp1 == null) {
                VU2.b(interfaceC1367Nd13, true);
                interfaceC1367Nd12.setValue(AbstractC8320wQ2.h(context, R.string.settings_safety_backup_prepare_failed, new Object[0]));
            } else {
                VU2.b(interfaceC1367Nd13, false);
                C0990Jn c0990Jn = (C0990Jn) c1727Qp1.O;
                int i2 = c0990Jn.a + c0990Jn.b + c0990Jn.c;
                interfaceC1367Nd12.setValue(AbstractC8320wQ2.g(context, R.plurals.settings_safety_backup_sharing, i2, String.valueOf(i2)));
                try {
                    context.startActivity((Intent) c1727Qp1.N);
                    rk1 = c0589Fq2;
                } catch (Throwable th) {
                    rk1 = new RK1(th);
                }
                if (SK1.a(rk1) != null) {
                    interfaceC1367Nd13.setValue(Boolean.TRUE);
                    interfaceC1367Nd12.setValue(AbstractC8320wQ2.h(context, R.string.settings_safety_backup_no_share_app, new Object[0]));
                }
            }
            return c0589Fq2;
        } catch (Throwable th2) {
            interfaceC1367Nd1.setValue(null);
            throw th2;
        }
    }
}
