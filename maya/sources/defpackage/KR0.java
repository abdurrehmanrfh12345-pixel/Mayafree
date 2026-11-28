package defpackage;

import android.content.Context;
import android.widget.Toast;
import com.getmaya.android.R;
import java.util.Map;

/* loaded from: classes.dex */
public final class KR0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ Context T;
    public final /* synthetic */ InterfaceC0543Ff0 U;
    public final /* synthetic */ S03 V;
    public final /* synthetic */ String W;
    public final /* synthetic */ InterfaceC1367Nd1 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KR0(Context context, C8036vI0 c8036vI0, S03 s03, String str, InterfaceC1367Nd1 interfaceC1367Nd1, CS cs) {
        super(2, cs);
        this.T = context;
        this.U = c8036vI0;
        this.V = s03;
        this.W = str;
        this.X = interfaceC1367Nd1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((KR0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        S03 s03 = this.V;
        KR0 kr0 = new KR0(this.T, (C8036vI0) this.U, s03, this.W, this.X, cs);
        kr0.S = obj;
        return kr0;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        Object rk1;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        Context context = this.T;
        try {
            if (i == 0) {
                LX2.c(obj);
                S03 s03 = this.V;
                String str = this.W;
                C7571tR c7571tR = ((SR) s03).a;
                this.R = 1;
                obj = KX2.h(AbstractC7349sY.a, new HR(c7571tR, context, str, null), this);
                if (obj == enumC7579tT) {
                    return enumC7579tT;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                LX2.c(obj);
            }
            rk1 = (C7571tR) obj;
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        C7571tR c7571tR2 = (C7571tR) (rk1 instanceof RK1 ? null : rk1);
        if (c7571tR2 == null) {
            String h = AbstractC8320wQ2.h(context, R.string.toolsui_mkt_no_picture, new Object[0]);
            Map map = WR0.a;
            Toast.makeText(context, h, 0).show();
        } else {
            this.U.l(c7571tR2);
        }
        Map map2 = WR0.a;
        this.X.setValue(Boolean.FALSE);
        return C0589Fq2.a;
    }
}
