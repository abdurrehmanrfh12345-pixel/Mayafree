package defpackage;

import android.app.NotificationManager;
import android.content.Context;
import com.getmaya.android.core.MayaForegroundService;
import java.io.File;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

/* renamed from: uY0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7850uY0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ Context T;
    public final /* synthetic */ MayaForegroundService U;
    public final /* synthetic */ String V;
    public final /* synthetic */ U41 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7850uY0(Context context, MayaForegroundService mayaForegroundService, String str, U41 u41, CS cs) {
        super(2, cs);
        this.T = context;
        this.U = mayaForegroundService;
        this.V = str;
        this.W = u41;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C7850uY0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C7850uY0 c7850uY0 = new C7850uY0(this.T, this.U, this.V, this.W, cs);
        c7850uY0.S = obj;
        return c7850uY0;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x01a2  */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        Object rk1;
        Throwable a;
        String str;
        String b;
        String str2;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        try {
            if (i == 0) {
                LX2.c(obj);
                MayaForegroundService mayaForegroundService = this.U;
                String str3 = this.V;
                U41 u41 = this.W;
                long currentTimeMillis = System.currentTimeMillis();
                ZoneId systemDefault = ZoneId.systemDefault();
                C4195fw1 c4195fw1 = ((C5197jw1) C1543Ov1.c.N.getValue()).b;
                C7640ti0 c = AbstractC7890ui0.c(c4195fw1, currentTimeMillis, systemDefault);
                Context context = this.T;
                if (c == null) {
                    if (c4195fw1 != null) {
                        DateTimeFormatter dateTimeFormatter = AbstractC7140ri0.a;
                        try {
                            ((NotificationManager) context.getApplicationContext().getSystemService("notification")).cancel(7315);
                        } catch (Throwable unused) {
                        }
                    }
                    return c0589Fq2;
                }
                int i2 = c.a;
                try {
                    C7390si0 a2 = AbstractC7890ui0.a(C1779Rc1.R.o(context), c4195fw1, currentTimeMillis, systemDefault);
                    int i3 = a2.c;
                    File file = W5.a;
                    String p = AbstractC3637di0.p(i2);
                    Locale locale = Locale.ROOT;
                    W5.c("GIFT ending left=" + p.toLowerCase(locale) + " replies=" + i3 + " tasks=" + a2.b + " min=" + a2.d);
                    long j = context.getApplicationContext().getSharedPreferences("maya_agentic_gift", 0).getLong("told_for_until", 0L);
                    boolean z = i3 == 0;
                    long j2 = c.b;
                    if (!z && j != j2) {
                        context.getApplicationContext().getSharedPreferences("maya_agentic_gift", 0).edit().putLong("told_for_until", j2).apply();
                        AbstractC7140ri0.a(context, c, a2);
                        W5.c("GIFT notice posted left=".concat(AbstractC3637di0.p(i2).toLowerCase(locale)));
                    }
                    long j3 = context.getApplicationContext().getSharedPreferences("maya_agentic_gift", 0).getLong("said_for_until", 0L);
                    if (!(i3 == 0) && j3 != j2) {
                        String d = AbstractC7890ui0.d(a2);
                        if (d == null) {
                            return c0589Fq2;
                        }
                        C3160bo0 c3160bo0 = MayaForegroundService.p5;
                        mayaForegroundService.getClass();
                        C1727Qp1 c1727Qp1 = new C1727Qp1("callName", AbstractC9182zs2.b(str3));
                        int C = AbstractC8195vw.C(c.a);
                        if (C != 0) {
                            long j4 = c.b;
                            if (C == 1) {
                                b = AbstractC7890ui0.b(j4, systemDefault);
                                str2 = "kal ";
                            } else {
                                if (C != 2) {
                                    throw new RuntimeException();
                                }
                                b = AbstractC7890ui0.b(j4, systemDefault);
                                str2 = "aaj ";
                            }
                            str = AbstractC5894mj.s(str2, b);
                        } else {
                            str = "2 din me";
                        }
                        String r2 = MayaForegroundService.r2("serviceAgenticGiftEnding", c1727Qp1, new C1727Qp1("when", str), new C1727Qp1("account", d));
                        if (r2 == null) {
                            return c0589Fq2;
                        }
                        C2646Zl0 c2646Zl0 = AbstractC5315kP0.a;
                        C7600tY0 c7600tY0 = new C7600tY0(mayaForegroundService, u41, r2, c, null);
                        try {
                            this.R = 1;
                            if (KX2.h(c2646Zl0, c7600tY0, this) == enumC7579tT) {
                                return enumC7579tT;
                            }
                        } catch (Throwable th) {
                            th = th;
                            rk1 = new RK1(th);
                            a = SK1.a(rk1);
                            if (a != null) {
                            }
                            return c0589Fq2;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                LX2.c(obj);
            }
            rk1 = c0589Fq2;
        } catch (Throwable th3) {
            th = th3;
        }
        a = SK1.a(rk1);
        if (a != null) {
            File file2 = W5.a;
            W5.c("GIFT check failed: ".concat(a.getClass().getSimpleName()));
        }
        return c0589Fq2;
    }
}
