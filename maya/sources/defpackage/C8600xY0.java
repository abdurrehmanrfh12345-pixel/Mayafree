package defpackage;

import android.content.Context;
import com.getmaya.android.core.MayaForegroundService;

/* renamed from: xY0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8600xY0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ MayaForegroundService T;
    public final /* synthetic */ Context U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8600xY0(MayaForegroundService mayaForegroundService, Context context, CS cs) {
        super(2, cs);
        this.T = mayaForegroundService;
        this.U = context;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C8600xY0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C8600xY0 c8600xY0 = new C8600xY0(this.T, this.U, cs);
        c8600xY0.S = obj;
        return c8600xY0;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        Object rk1;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        MayaForegroundService mayaForegroundService = this.T;
        try {
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (i == 0) {
            LX2.c(obj);
            C5843mW0 c5843mW0 = mayaForegroundService.W4;
            this.R = 1;
            obj = c5843mW0.a(this);
            if (obj == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                if (i == 2) {
                    LX2.c(obj);
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        rk1 = (String) obj;
        if (rk1 instanceof RK1) {
            rk1 = null;
        }
        String str = (String) rk1;
        if (str == null) {
            return c0589Fq2;
        }
        RV rv = AbstractC7349sY.a;
        C8350wY0 c8350wY0 = new C8350wY0(str, this.U, mayaForegroundService, null);
        this.R = 2;
        return KX2.h(rv, c8350wY0, this) == enumC7579tT ? enumC7579tT : c0589Fq2;
    }
}
