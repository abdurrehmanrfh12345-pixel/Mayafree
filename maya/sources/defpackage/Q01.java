package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import com.getmaya.android.core.MayaForegroundService;

/* loaded from: classes.dex */
public final class Q01 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public q13 R;
    public Context S;
    public int T;
    public final /* synthetic */ MayaForegroundService U;
    public final /* synthetic */ boolean V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Q01(CS cs, MayaForegroundService mayaForegroundService, boolean z) {
        super(2, cs);
        this.U = mayaForegroundService;
        this.V = z;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((Q01) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new Q01(cs, this.U, this.V);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x005b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0063  */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        q13 q13Var;
        Context applicationContext;
        String str;
        AbstractC5032jH0 abstractC5032jH0;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.T;
        MayaForegroundService mayaForegroundService = this.U;
        boolean z = true;
        if (i == 0) {
            LX2.c(obj);
            C4536hI0 r = C4536hI0.w.r(mayaForegroundService.getApplicationContext());
            q13Var = q13.Q;
            applicationContext = mayaForegroundService.getApplicationContext();
            if (!r.s()) {
                str = "";
                this.R = null;
                this.S = null;
                this.T = 2;
                obj = q13Var.f(this, applicationContext, str);
                if (obj == enumC7579tT) {
                    return enumC7579tT;
                }
                abstractC5032jH0 = (AbstractC5032jH0) obj;
                if (!(abstractC5032jH0 instanceof ZG0)) {
                    z = false;
                }
                if (z) {
                }
                return C0589Fq2.a;
            }
            this.R = q13Var;
            this.S = applicationContext;
            this.T = 1;
            obj = r.q(this);
            if (obj == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                LX2.c(obj);
                abstractC5032jH0 = (AbstractC5032jH0) obj;
                if (!(abstractC5032jH0 instanceof ZG0) && !(abstractC5032jH0 instanceof C4281gH0)) {
                    z = false;
                }
                if (z) {
                    SharedPreferences sharedPreferences = mayaForegroundService.getApplicationContext().getSharedPreferences("maya_access_block", 0);
                    String string = sharedPreferences.getString("reason", "");
                    if (string != null && string.length() != 0) {
                        sharedPreferences.edit().remove("reason").remove("at").apply();
                    }
                    C3160bo0 c3160bo0 = MayaForegroundService.p5;
                    C3160bo0.e();
                    W5.c("ACCESS unblocked by server");
                    MayaForegroundService.g3(mayaForegroundService, this.V, false, 2);
                } else if (abstractC5032jH0 instanceof C2777aH0) {
                    SharedPreferences.Editor edit = mayaForegroundService.getApplicationContext().getSharedPreferences("maya_access_block", 0).edit();
                    String str2 = ((C2777aH0) abstractC5032jH0).a;
                    if (AbstractC2396Xa2.p(str2)) {
                        str2 = "Is device par Maya band kar di gayi hai. getmaya.online/contact par baat karo.";
                    }
                    edit.putString("reason", str2).putLong("at", System.currentTimeMillis()).apply();
                    C3160bo0 c3160bo02 = MayaForegroundService.p5;
                    C3160bo0.r(mayaForegroundService.getApplicationContext(), abstractC5032jH0);
                    mayaForegroundService.stopSelf();
                } else {
                    if (abstractC5032jH0 instanceof C3278cH0) {
                        C3160bo0 c3160bo03 = MayaForegroundService.p5;
                        long j = ((C3278cH0) abstractC5032jH0).a;
                        if (j > 0) {
                            MayaForegroundService.S6 = j;
                        }
                    }
                    C3160bo0 c3160bo04 = MayaForegroundService.p5;
                    C3160bo0.r(mayaForegroundService.getApplicationContext(), abstractC5032jH0);
                    mayaForegroundService.stopSelf();
                }
                return C0589Fq2.a;
            }
            applicationContext = this.S;
            q13Var = this.R;
            LX2.c(obj);
        }
        str = (String) obj;
        this.R = null;
        this.S = null;
        this.T = 2;
        obj = q13Var.f(this, applicationContext, str);
        if (obj == enumC7579tT) {
        }
        abstractC5032jH0 = (AbstractC5032jH0) obj;
        if (!(abstractC5032jH0 instanceof ZG0)) {
        }
        if (z) {
        }
        return C0589Fq2.a;
    }
}
