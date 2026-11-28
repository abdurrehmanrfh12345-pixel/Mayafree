package defpackage;

import android.content.Context;
import android.widget.Toast;
import com.getmaya.android.R;
import java.util.Map;

/* loaded from: classes.dex */
public final class ER0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ C1221Lt S;
    public final /* synthetic */ String T;
    public final /* synthetic */ Context U;
    public final /* synthetic */ InterfaceC1367Nd1 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ER0(C1221Lt c1221Lt, String str, Context context, InterfaceC1367Nd1 interfaceC1367Nd1, CS cs) {
        super(2, cs);
        this.S = c1221Lt;
        this.T = str;
        this.U = context;
        this.V = interfaceC1367Nd1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((ER0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new ER0(this.S, this.T, this.U, this.V, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            this.R = 1;
            obj = this.S.c(this.T, this);
            if (obj == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        C8683xt c8683xt = (C8683xt) obj;
        if (c8683xt == null) {
            Context context = this.U;
            Toast.makeText(context, AbstractC8320wQ2.h(context, R.string.toolsui_mkt_limit, "25"), 1).show();
        } else {
            Map map = WR0.a;
            this.V.setValue(c8683xt);
        }
        return C0589Fq2.a;
    }
}
