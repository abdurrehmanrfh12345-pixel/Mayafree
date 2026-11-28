package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import com.getmaya.android.core.MayaForegroundService;
import java.io.File;

/* loaded from: classes.dex */
public final class R11 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public AbstractC5032jH0 R;
    public q13 S;
    public Context T;
    public int U;
    public long V;
    public int W;
    public /* synthetic */ Object X;
    public final /* synthetic */ AbstractC5032jH0 Y;
    public final /* synthetic */ MayaForegroundService Z;
    public final /* synthetic */ String a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public R11(CS cs, AbstractC5032jH0 abstractC5032jH0, MayaForegroundService mayaForegroundService, String str) {
        super(2, cs);
        this.Y = abstractC5032jH0;
        this.Z = mayaForegroundService;
        this.a0 = str;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((R11) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        R11 r11 = new R11(cs, this.Y, this.Z, this.a0);
        r11.X = obj;
        return r11;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:2:0x000b. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0259  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x025f  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x02ae A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x02af  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x02ba A[RETURN] */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v3, types: [int, boolean] */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:40:0x02af -> B:7:0x02b3). Please report as a decompilation issue!!! */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        AbstractC5032jH0 abstractC5032jH0;
        InterfaceC7329sT interfaceC7329sT;
        int i;
        AbstractC5032jH0 abstractC5032jH02;
        long j;
        long j2;
        AbstractC5032jH0 abstractC5032jH03;
        AbstractC5032jH0 abstractC5032jH04;
        Context context;
        q13 q13Var;
        AbstractC5032jH0 abstractC5032jH05;
        InterfaceC7329sT interfaceC7329sT2;
        Object obj2;
        String str;
        Object f;
        long j3;
        long j4;
        long j5;
        long j6;
        Long l;
        U41 u41;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i2 = this.W;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        ?? r7 = 0;
        switch (i2) {
            case 0:
                LX2.c(obj);
                InterfaceC7329sT interfaceC7329sT3 = (InterfaceC7329sT) this.X;
                abstractC5032jH0 = this.Y;
                interfaceC7329sT = interfaceC7329sT3;
                i = 0;
                abstractC5032jH02 = null;
                j = 0;
                if (!AbstractC5815mP0.d(interfaceC7329sT)) {
                    return c0589Fq2;
                }
                boolean z = abstractC5032jH0 instanceof C4281gH0;
                if (z || (abstractC5032jH0 instanceof ZG0)) {
                    j = System.currentTimeMillis();
                    abstractC5032jH02 = abstractC5032jH0;
                }
                if (z) {
                    SharedPreferences sharedPreferences = this.Z.getApplicationContext().getSharedPreferences("maya_access_block", r7);
                    String string = sharedPreferences.getString("reason", "");
                    if (string != null && string.length() != 0) {
                        sharedPreferences.edit().remove("reason").remove("at").apply();
                    }
                    C3160bo0 c3160bo0 = MayaForegroundService.p5;
                    MayaForegroundService.S6 = 0L;
                    C3160bo0 c3160bo02 = MayaForegroundService.p5;
                    C3160bo0.e();
                    M92 m92 = MayaForegroundService.K6;
                    Long l2 = new Long(-1L);
                    m92.getClass();
                    m92.j(null, l2);
                    long j7 = ((C4281gH0) abstractC5032jH0).a;
                    this.X = interfaceC7329sT;
                    this.R = abstractC5032jH02;
                    this.U = i;
                    this.V = j;
                    this.W = 1;
                    if (AbstractC4040fJ2.d(j7, this) == enumC7579tT) {
                        return enumC7579tT;
                    }
                } else if (abstractC5032jH0 instanceof ZG0) {
                    SharedPreferences sharedPreferences2 = this.Z.getApplicationContext().getSharedPreferences("maya_access_block", r7);
                    String string2 = sharedPreferences2.getString("reason", "");
                    if (string2 != null && string2.length() != 0) {
                        sharedPreferences2.edit().remove("reason").remove("at").apply();
                    }
                    C3160bo0 c3160bo03 = MayaForegroundService.p5;
                    MayaForegroundService.S6 = 0L;
                    C3160bo0 c3160bo04 = MayaForegroundService.p5;
                    C3160bo0.e();
                    M92 m922 = MayaForegroundService.K6;
                    ZG0 zg0 = (ZG0) abstractC5032jH0;
                    Long l3 = new Long(zg0.b);
                    m922.getClass();
                    m922.j(null, l3);
                    if (C4536hI0.w.r(this.Z.getApplicationContext()).s()) {
                        File file = W5.a;
                        W5.c("LEASE metered-despite-proof left=" + zg0.b);
                    }
                    if (i == 0) {
                        long j8 = zg0.b;
                        if (1 <= j8 && j8 < 60001) {
                            MayaForegroundService mayaForegroundService = this.Z;
                            String str2 = this.a0;
                            mayaForegroundService.getClass();
                            String r2 = MayaForegroundService.r2("serviceFreeEnding", new C1727Qp1("callName", AbstractC9182zs2.b(str2)));
                            if (r2 != null && (u41 = this.Z.O) != null) {
                                U41.V(u41, r2, r7, r7, 6);
                            }
                            i = 1;
                        }
                    }
                    long j9 = zg0.c;
                    this.X = interfaceC7329sT;
                    this.R = abstractC5032jH02;
                    this.U = i;
                    this.V = j;
                    this.W = 2;
                    if (AbstractC4040fJ2.d(j9, this) == enumC7579tT) {
                        return enumC7579tT;
                    }
                } else {
                    long currentTimeMillis = System.currentTimeMillis() - j;
                    if ((abstractC5032jH0 instanceof C4532hH0) || (abstractC5032jH0 instanceof C3779eH0) || (abstractC5032jH0 instanceof C3028bH0)) {
                        if (abstractC5032jH02 instanceof C4281gH0) {
                            j6 = 0;
                            j5 = 7200000;
                            j4 = currentTimeMillis;
                        } else {
                            if (abstractC5032jH02 instanceof ZG0) {
                                j4 = currentTimeMillis;
                                j5 = ((ZG0) abstractC5032jH02).a;
                            } else {
                                j4 = currentTimeMillis;
                                j5 = 0;
                            }
                            j6 = 0;
                        }
                        l = (j6 > j4 || j4 >= j5) ? null : 60000L;
                    } else {
                        l = null;
                    }
                    if (l == null) {
                        MayaForegroundService mayaForegroundService2 = this.Z;
                        String str3 = this.a0;
                        this.X = null;
                        this.R = null;
                        this.W = 3;
                        return MayaForegroundService.t(this, abstractC5032jH0, mayaForegroundService2, str3) == enumC7579tT ? enumC7579tT : c0589Fq2;
                    }
                    File file2 = W5.a;
                    W5.c("LEASE check failed (" + C0493Es2.a(abstractC5032jH0) + ") mid-session — keeping it, retry in " + l + "ms");
                    long longValue = l.longValue();
                    this.X = interfaceC7329sT;
                    this.R = abstractC5032jH02;
                    this.U = i;
                    this.V = j;
                    this.W = 4;
                    if (AbstractC4040fJ2.d(longValue, this) == enumC7579tT) {
                        return enumC7579tT;
                    }
                    abstractC5032jH04 = abstractC5032jH02;
                    j2 = j;
                    abstractC5032jH05 = abstractC5032jH04;
                    interfaceC7329sT2 = interfaceC7329sT;
                    if (!this.Z.d0) {
                        W5.c("LEASE loop stopped: asleep");
                        return c0589Fq2;
                    }
                    C4536hI0 r = C4536hI0.w.r(this.Z.getApplicationContext());
                    q13Var = q13.Q;
                    context = this.Z.getApplicationContext();
                    if (r.s()) {
                        this.X = interfaceC7329sT2;
                        this.R = abstractC5032jH05;
                        this.S = q13Var;
                        this.T = context;
                        this.U = i;
                        this.V = j2;
                        this.W = 5;
                        obj2 = r.q(this);
                        if (obj2 == enumC7579tT) {
                            return enumC7579tT;
                        }
                        str = (String) obj2;
                        q13 q13Var2 = q13Var;
                        InterfaceC7329sT interfaceC7329sT4 = interfaceC7329sT2;
                        Context context2 = context;
                        AbstractC5032jH0 abstractC5032jH06 = abstractC5032jH05;
                        this.X = interfaceC7329sT4;
                        this.R = abstractC5032jH06;
                        this.S = null;
                        this.T = null;
                        this.U = i;
                        this.V = j2;
                        this.W = 6;
                        f = q13Var2.f(this, context2, str);
                        if (f == enumC7579tT) {
                            return enumC7579tT;
                        }
                        j3 = j2;
                        abstractC5032jH02 = abstractC5032jH06;
                        interfaceC7329sT = interfaceC7329sT4;
                        abstractC5032jH0 = (AbstractC5032jH0) f;
                        j = j3;
                        r7 = 0;
                        if (!AbstractC5815mP0.d(interfaceC7329sT)) {
                        }
                    } else {
                        str = "";
                        q13 q13Var22 = q13Var;
                        InterfaceC7329sT interfaceC7329sT42 = interfaceC7329sT2;
                        Context context22 = context;
                        AbstractC5032jH0 abstractC5032jH062 = abstractC5032jH05;
                        this.X = interfaceC7329sT42;
                        this.R = abstractC5032jH062;
                        this.S = null;
                        this.T = null;
                        this.U = i;
                        this.V = j2;
                        this.W = 6;
                        f = q13Var22.f(this, context22, str);
                        if (f == enumC7579tT) {
                        }
                    }
                }
                abstractC5032jH03 = abstractC5032jH02;
                j2 = j;
                abstractC5032jH05 = abstractC5032jH03;
                interfaceC7329sT2 = interfaceC7329sT;
                if (!this.Z.d0) {
                }
                break;
            case 1:
            case 2:
                j2 = this.V;
                i = this.U;
                abstractC5032jH03 = this.R;
                interfaceC7329sT = (InterfaceC7329sT) this.X;
                LX2.c(obj);
                abstractC5032jH05 = abstractC5032jH03;
                interfaceC7329sT2 = interfaceC7329sT;
                if (!this.Z.d0) {
                }
                break;
            case 3:
                LX2.c(obj);
            case 4:
                j2 = this.V;
                i = this.U;
                abstractC5032jH04 = this.R;
                interfaceC7329sT = (InterfaceC7329sT) this.X;
                LX2.c(obj);
                abstractC5032jH05 = abstractC5032jH04;
                interfaceC7329sT2 = interfaceC7329sT;
                if (!this.Z.d0) {
                }
                break;
            case 5:
                j2 = this.V;
                i = this.U;
                context = this.T;
                q13Var = this.S;
                abstractC5032jH05 = this.R;
                interfaceC7329sT2 = (InterfaceC7329sT) this.X;
                LX2.c(obj);
                obj2 = obj;
                str = (String) obj2;
                q13 q13Var222 = q13Var;
                InterfaceC7329sT interfaceC7329sT422 = interfaceC7329sT2;
                Context context222 = context;
                AbstractC5032jH0 abstractC5032jH0622 = abstractC5032jH05;
                this.X = interfaceC7329sT422;
                this.R = abstractC5032jH0622;
                this.S = null;
                this.T = null;
                this.U = i;
                this.V = j2;
                this.W = 6;
                f = q13Var222.f(this, context222, str);
                if (f == enumC7579tT) {
                }
                break;
            case 6:
                long j10 = this.V;
                i = this.U;
                AbstractC5032jH0 abstractC5032jH07 = this.R;
                InterfaceC7329sT interfaceC7329sT5 = (InterfaceC7329sT) this.X;
                LX2.c(obj);
                f = obj;
                j3 = j10;
                abstractC5032jH02 = abstractC5032jH07;
                interfaceC7329sT = interfaceC7329sT5;
                abstractC5032jH0 = (AbstractC5032jH0) f;
                j = j3;
                r7 = 0;
                if (!AbstractC5815mP0.d(interfaceC7329sT)) {
                }
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
