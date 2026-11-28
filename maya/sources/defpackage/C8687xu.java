package defpackage;

import java.io.File;

/* renamed from: xu, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8687xu extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public UG1 R;
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ C0082Au U;
    public final /* synthetic */ InterfaceC0543Ff0 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8687xu(C0082Au c0082Au, C6343oW0 c6343oW0, CS cs) {
        super(2, cs);
        this.U = c0082Au;
        this.V = c6343oW0;
    }

    public static final M82 x(SG1 sg1, String str) {
        int i = sg1.N + 1;
        sg1.N = i;
        File file = W5.a;
        W5.c("CALL " + str + " — passed over, still listening (n=" + i + ")");
        return sg1.N >= 8 ? M82.P : M82.O;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C8687xu) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C8687xu c8687xu = new C8687xu(this.U, (C6343oW0) this.V, cs);
        c8687xu.T = obj;
        return c8687xu;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(14:1|(1:(1:(1:(2:11|12)(2:8|9))(9:13|14|15|16|17|18|(3:20|(1:22)|23)|24|(1:26)(3:27|(2:29|(1:31))(2:32|(2:34|(1:36))(2:37|(2:39|(1:41))))|12)))(1:48))(2:58|(1:60))|49|50|(1:52)|53|54|55|(1:57)|17|18|(0)|24|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x008f, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:20:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00b2 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00b3  */
    /* JADX WARN: Type inference failed for: r11v1, types: [java.lang.Object, SG1] */
    /* JADX WARN: Type inference failed for: r12v0, types: [java.lang.Object, UG1] */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r12v6 */
    /* JADX WARN: Type inference failed for: r12v7 */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        InterfaceC7329sT interfaceC7329sT;
        InterfaceC7329sT interfaceC7329sT2;
        ?? obj2;
        Object c;
        Object rk1;
        UG1 ug1;
        Throwable a;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.S;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        if (i == 0) {
            LX2.c(obj);
            interfaceC7329sT = (InterfaceC7329sT) this.T;
            this.T = interfaceC7329sT;
            this.S = 1;
            if (AbstractC4040fJ2.d(250L, this) == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3 && i != 4 && i != 5) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj);
                    return c0589Fq2;
                }
                UG1 ug12 = this.R;
                interfaceC7329sT2 = (InterfaceC7329sT) this.T;
                try {
                    LX2.c(obj);
                    c = obj;
                    obj2 = ug12;
                    rk1 = (L82) c;
                    ug1 = obj2;
                } catch (Throwable th) {
                    Throwable th2 = th;
                    obj2 = ug12;
                    rk1 = new RK1(th2);
                    ug1 = obj2;
                    a = SK1.a(rk1);
                    if (a != null) {
                    }
                    L82 l82 = (L82) rk1;
                    if (AbstractC5815mP0.d(interfaceC7329sT2)) {
                    }
                }
                a = SK1.a(rk1);
                if (a != null) {
                    String message = a.getMessage();
                    if (message == null) {
                        message = "threw";
                    }
                    rk1 = new K82(message);
                }
                L82 l822 = (L82) rk1;
                if (AbstractC5815mP0.d(interfaceC7329sT2)) {
                    return c0589Fq2;
                }
                if (l822 instanceof K82) {
                    File file = W5.a;
                    AbstractC8195vw.v("CALL ears unavailable (", ((K82) l822).a, ") — platform recogniser");
                    C2646Zl0 c2646Zl0 = AbstractC5315kP0.a;
                    C7687tu c7687tu = new C7687tu(this.U, (C6343oW0) this.V, null);
                    this.T = null;
                    this.R = null;
                    this.S = 3;
                    if (KX2.h(c2646Zl0, c7687tu, this) == enumC7579tT) {
                        return enumC7579tT;
                    }
                } else if (l822 instanceof J82) {
                    this.U.j = true;
                    RV rv = AbstractC7349sY.a;
                    C2646Zl0 c2646Zl02 = AbstractC5315kP0.a;
                    C7937uu c7937uu = new C7937uu(this.U, (C6343oW0) this.V, null);
                    this.T = null;
                    this.R = null;
                    this.S = 4;
                    if (KX2.h(c2646Zl02, c7937uu, this) == enumC7579tT) {
                        return enumC7579tT;
                    }
                } else if (l822 instanceof I82) {
                    RV rv2 = AbstractC7349sY.a;
                    C2646Zl0 c2646Zl03 = AbstractC5315kP0.a;
                    C8187vu c8187vu = new C8187vu(this.U, (C6343oW0) this.V, ug1, null);
                    this.T = null;
                    this.R = null;
                    this.S = 5;
                    if (KX2.h(c2646Zl03, c8187vu, this) == enumC7579tT) {
                        return enumC7579tT;
                    }
                }
                return c0589Fq2;
            }
            interfaceC7329sT = (InterfaceC7329sT) this.T;
            LX2.c(obj);
        }
        interfaceC7329sT2 = interfaceC7329sT;
        S82 s82 = this.U.r;
        if (s82 == null) {
            s82 = new S82(this.U.a);
        }
        this.U.r = null;
        ?? obj3 = new Object();
        obj2 = new Object();
        obj2.N = EnumC6938qu.P;
        C8437wu c8437wu = new C8437wu(this.U, obj2, obj3, null);
        this.T = interfaceC7329sT2;
        this.R = obj2;
        this.S = 2;
        c = S82.c(s82, 28000L, c8437wu, this);
        obj2 = obj2;
        if (c == enumC7579tT) {
            return enumC7579tT;
        }
        rk1 = (L82) c;
        ug1 = obj2;
        a = SK1.a(rk1);
        if (a != null) {
        }
        L82 l8222 = (L82) rk1;
        if (AbstractC5815mP0.d(interfaceC7329sT2)) {
        }
    }
}
