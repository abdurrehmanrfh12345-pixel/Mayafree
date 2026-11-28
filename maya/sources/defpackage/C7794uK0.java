package defpackage;

/* renamed from: uK0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7794uK0 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ String P;
    public final /* synthetic */ QG1 Q;
    public final /* synthetic */ InterfaceC1974Sz0 R;
    public final /* synthetic */ C7562tO2 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7794uK0(String str, QG1 qg1, InterfaceC1974Sz0 interfaceC1974Sz0, C7562tO2 c7562tO2, int i) {
        super(1);
        this.O = i;
        this.P = str;
        this.Q = qg1;
        this.R = interfaceC1974Sz0;
        this.S = c7562tO2;
    }

    /* JADX WARN: Type inference failed for: r14v5, types: [java.lang.Object, QG1] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, UG1] */
    /* JADX WARN: Type inference failed for: r1v17, types: [java.lang.Object, UG1] */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.lang.Object, UG1] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.lang.Object, QG1] */
    /* JADX WARN: Type inference failed for: r5v9, types: [java.lang.Object, UG1] */
    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        boolean z;
        String str;
        C6045nK0 c6045nK0;
        C6045nK0 c6045nK02;
        InterfaceC1974Sz0 interfaceC1974Sz0 = this.R;
        QG1 qg1 = this.Q;
        String str2 = this.P;
        switch (this.O) {
            case 0:
                JK1 jk1 = (JK1) obj;
                boolean c = jk1.c();
                YE1 ye1 = jk1.T;
                if (c) {
                    StringBuilder sb = new StringBuilder();
                    ?? obj2 = new Object();
                    obj2.N = "";
                    ?? obj3 = new Object();
                    ?? obj4 = new Object();
                    C8544xK0 c8544xK0 = C8544xK0.a;
                    boolean f = C8544xK0.f(ye1.w(), interfaceC1974Sz0, null, new C7544tK0((QG1) obj4, (UG1) obj3, this.P, sb, this.S, (UG1) obj2));
                    String str3 = (String) obj3.N;
                    if (str3 != null) {
                        return new C6045nK0(str3, AbstractC1564Pa2.x(str3, "overloaded", true), false, false, null, null, 60);
                    }
                    if (TX2.b(obj2.N, "refusal")) {
                        return new C6045nK0("refused by safety filter", false, false, false, null, null, 60);
                    }
                    String sb2 = sb.toString();
                    boolean b = TX2.b(obj2.N, "max_tokens");
                    if (obj4.N) {
                        z = true;
                    } else {
                        z = true;
                        if (!(!AbstractC2396Xa2.p((CharSequence) obj2.N))) {
                            z = false;
                        }
                    }
                    return C8544xK0.c(str2, sb2, b, z, f);
                }
                String y = ye1 != null ? ye1.y() : null;
                str = y != null ? y : "";
                int i = jk1.Q;
                if (i == 429) {
                    C6534pH1 c6534pH1 = FE1.a;
                    String d = jk1.S.d("retry-after");
                    if (d == null) {
                        d = null;
                    }
                    EE1 a = FE1.a(d, str);
                    C8544xK0 c8544xK02 = C8544xK0.a;
                    return new C6295oK0(a, AbstractC3830eU.j(str2, " 429: ", AbstractC1564Pa2.p0(160, C8544xK0.e(str))), null, null, null, 28);
                }
                if (i == 400 && qg1.N && AbstractC1564Pa2.x(str, "thinking", true)) {
                    return new C6045nK0("400 thinking", false, false, false, null, null, 60);
                }
                if (i == 404) {
                    return new C6045nK0(AbstractC5894mj.j(str2, " unavailable (404)"), false, true, false, null, null, 56);
                }
                if (i == 401 || i == 403) {
                    C8544xK0 c8544xK03 = C8544xK0.a;
                    return new C6045nK0(AbstractC3637di0.l(str2, i, " HTTP ", ": ", AbstractC1564Pa2.p0(120, C8544xK0.e(str))), false, false, true, null, null, 52);
                }
                if (i >= 500 || i == 529) {
                    return new C6045nK0(AbstractC4244g8.k(str2, i, " HTTP "), true, false, false, null, null, 60);
                }
                C8544xK0 c8544xK04 = C8544xK0.a;
                return new C6045nK0(AbstractC3637di0.l(str2, i, " HTTP ", ": ", AbstractC1564Pa2.p0(120, C8544xK0.e(str))), false, false, false, null, null, 60);
            default:
                JK1 jk12 = (JK1) obj;
                boolean c2 = jk12.c();
                YE1 ye12 = jk12.T;
                if (c2) {
                    StringBuilder sb3 = new StringBuilder();
                    ?? obj5 = new Object();
                    obj5.N = "";
                    ?? obj6 = new Object();
                    ?? obj7 = new Object();
                    C8544xK0 c8544xK05 = C8544xK0.a;
                    boolean f2 = C8544xK0.f(ye12.w(), interfaceC1974Sz0, null, new C7544tK0((QG1) obj7, this.S, sb3, (UG1) obj6, this.P, (UG1) obj5));
                    String str4 = (String) obj6.N;
                    if (str4 != null) {
                        return new C6045nK0(str4, false, false, false, null, null, 60);
                    }
                    return C8544xK0.c(str2, sb3.toString(), TX2.b(obj5.N, "length"), obj7.N || (AbstractC2396Xa2.p((CharSequence) obj5.N) ^ true), f2);
                }
                String y2 = ye12 != null ? ye12.y() : null;
                str = y2 != null ? y2 : "";
                int i2 = jk12.Q;
                if (i2 == 429) {
                    C6534pH1 c6534pH12 = FE1.a;
                    String d2 = jk12.S.d("Retry-After");
                    if (d2 == null) {
                        d2 = null;
                    }
                    EE1 a2 = FE1.a(d2, str);
                    C8544xK0 c8544xK06 = C8544xK0.a;
                    return new C6295oK0(a2, AbstractC3830eU.j(str2, " 429: ", AbstractC1564Pa2.p0(160, C8544xK0.e(str))), null, null, null, 28);
                }
                if (i2 == 400 && qg1.N && AbstractC1564Pa2.x(str, "reasoning", true)) {
                    return new C6045nK0("400 reasoning", false, false, false, null, null, 60);
                }
                if (i2 != 404 && (i2 != 400 || !AbstractC1564Pa2.x(str, "model", true))) {
                    if (i2 == 401 || i2 == 403) {
                        C8544xK0 c8544xK07 = C8544xK0.a;
                        c6045nK02 = new C6045nK0(AbstractC3637di0.l(str2, i2, " HTTP ", ": ", AbstractC1564Pa2.p0(120, C8544xK0.e(str))), false, false, true, null, null, 52);
                    } else if (i2 >= 500) {
                        c6045nK0 = new C6045nK0(AbstractC4244g8.k(str2, i2, " HTTP "), true, false, false, null, null, 60);
                    } else {
                        C8544xK0 c8544xK08 = C8544xK0.a;
                        c6045nK02 = new C6045nK0(AbstractC3637di0.l(str2, i2, " HTTP ", ": ", AbstractC1564Pa2.p0(120, C8544xK0.e(str))), false, false, false, null, null, 60);
                    }
                    return c6045nK02;
                }
                c6045nK0 = new C6045nK0(IB0.g(i2, str2, " unavailable (", ")"), false, true, false, null, null, 56);
                return c6045nK0;
        }
    }
}
