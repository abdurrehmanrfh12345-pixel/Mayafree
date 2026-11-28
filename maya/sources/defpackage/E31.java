package defpackage;

import android.content.Context;
import com.getmaya.android.R;

/* loaded from: classes.dex */
public final class E31 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ C2723a32 S;
    public final /* synthetic */ C8970z12 T;
    public final /* synthetic */ Context U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public E31(C2723a32 c2723a32, C8970z12 c8970z12, Context context, CS cs) {
        super(2, cs);
        this.S = c2723a32;
        this.T = c8970z12;
        this.U = context;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((E31) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new E31(this.S, this.T, this.U, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            String str = this.T.a;
            this.R = 1;
            obj = this.S.y(str, this);
            if (obj == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        boolean booleanValue = ((Boolean) obj).booleanValue();
        Context context = this.U;
        L03.h(context, booleanValue ? AbstractC8320wQ2.h(context, R.string.toolsui_home_blinking, new Object[0]) : AbstractC8320wQ2.h(context, R.string.toolsui_home_not_reachable, new Object[0]));
        return C0589Fq2.a;
    }
}
