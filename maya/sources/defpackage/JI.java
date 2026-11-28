package defpackage;

import android.content.Context;
import android.widget.Toast;
import com.getmaya.android.R;

/* loaded from: classes.dex */
public final class JI extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ C5540lJ S;
    public final /* synthetic */ FI T;
    public final /* synthetic */ Context U;
    public final /* synthetic */ C2663Zp1 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JI(C5540lJ c5540lJ, FI fi, Context context, C2663Zp1 c2663Zp1, CS cs) {
        super(2, cs);
        this.S = c5540lJ;
        this.T = fi;
        this.U = context;
        this.V = c2663Zp1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((JI) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new JI(this.S, this.T, this.U, this.V, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            this.R = 1;
            obj = this.S.j(this.T, this);
            if (obj == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        if (!((Boolean) obj).booleanValue()) {
            Context context = this.U;
            Toast.makeText(context, AbstractC8320wQ2.h(context, R.string.toolsui_code_share_failed, new Object[0]), 0).show();
            C2663Zp1 c2663Zp1 = this.V;
            AbstractC2961b03.b(c2663Zp1.h() + 1, c2663Zp1);
        }
        return C0589Fq2.a;
    }
}
