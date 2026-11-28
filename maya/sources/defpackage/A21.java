package defpackage;

import android.content.Context;
import com.getmaya.android.core.MayaForegroundService;

/* loaded from: classes.dex */
public final class A21 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ MayaForegroundService T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public A21(MayaForegroundService mayaForegroundService, CS cs) {
        super(2, cs);
        this.T = mayaForegroundService;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((A21) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        A21 a21 = new A21(this.T, cs);
        a21.S = obj;
        return a21;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x006c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x006d A[PHI: r8
      0x006d: PHI (r8v8 java.lang.Object) = (r8v5 java.lang.Object), (r8v0 java.lang.Object) binds: [B:15:0x006a, B:7:0x0012] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v9 */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        String str;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        C4536hI0 c4536hI0 = this.R;
        MayaForegroundService mayaForegroundService = this.T;
        if (c4536hI0 == 0) {
            LX2.c(obj);
            C4536hI0 r = C4536hI0.w.r(mayaForegroundService.getApplicationContext());
            this.S = r;
            this.R = 1;
            Object H = r.H(this);
            c4536hI0 = r;
            if (H == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (c4536hI0 != 1) {
                if (c4536hI0 != 2) {
                    if (c4536hI0 == 3) {
                        LX2.c(obj);
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                LX2.c(obj);
                str = (String) obj;
                q13 q13Var = q13.Q;
                Context applicationContext = mayaForegroundService.getApplicationContext();
                this.S = null;
                this.R = 3;
                obj = q13Var.f(this, applicationContext, str);
                return obj == enumC7579tT ? enumC7579tT : obj;
            }
            C4536hI0 c4536hI02 = (C4536hI0) this.S;
            LX2.c(obj);
            c4536hI0 = c4536hI02;
        }
        if (c4536hI0.s()) {
            this.S = null;
            this.R = 2;
            obj = c4536hI0.q(this);
            if (obj == enumC7579tT) {
                return enumC7579tT;
            }
            str = (String) obj;
            q13 q13Var2 = q13.Q;
            Context applicationContext2 = mayaForegroundService.getApplicationContext();
            this.S = null;
            this.R = 3;
            obj = q13Var2.f(this, applicationContext2, str);
            if (obj == enumC7579tT) {
            }
        } else {
            str = "";
            q13 q13Var22 = q13.Q;
            Context applicationContext22 = mayaForegroundService.getApplicationContext();
            this.S = null;
            this.R = 3;
            obj = q13Var22.f(this, applicationContext22, str);
            if (obj == enumC7579tT) {
            }
        }
    }
}
