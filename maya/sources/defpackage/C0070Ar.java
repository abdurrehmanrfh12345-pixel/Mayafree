package defpackage;

import java.util.HashSet;
import java.util.Locale;
import org.tensorflow.lite.nnapi.NnApiDelegate;

/* renamed from: Ar, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0070Ar {
    public final String a;
    public final String b;
    public final InterfaceC0959Jf0 c;
    public final C3625df0 d;
    public final InterfaceC0543Ff0 e;
    public final InterfaceC0543Ff0 f;
    public final C4526hF2 g;
    public final InterfaceC0439Ef0 h;
    public volatile int i;
    public volatile O7 j;
    public volatile Boolean k;
    public volatile EnumC2873af0 l;
    public InterfaceC7329sT m;
    public C5842mW n;
    public final HashSet o;
    public int p;
    public volatile String q;
    public volatile long r;
    public volatile String s;
    public volatile long t;
    public volatile boolean u;
    public volatile boolean v;

    public C0070Ar(String str, String str2, InterfaceC0959Jf0 interfaceC0959Jf0, C3625df0 c3625df0, C4230g41 c4230g41, C4526hF2 c4526hF2, int i) {
        Object rk1;
        P31 p31 = P31.U;
        c4526hF2 = (i & 64) != 0 ? null : c4526hF2;
        C6676pr c6676pr = C6676pr.V;
        this.a = str;
        this.b = str2;
        this.c = interfaceC0959Jf0;
        this.d = c3625df0;
        this.e = c4230g41;
        this.f = p31;
        this.g = c4526hF2;
        this.h = c6676pr;
        boolean p = AbstractC2396Xa2.p(str2);
        boolean z = true;
        this.i = p ? 2 : 1;
        this.o = new HashSet();
        this.s = "";
        if (this.i == 1 && c4526hF2 != null) {
            long longValue = ((Number) c6676pr.a()).longValue();
            try {
                rk1 = Long.valueOf(((Number) ((InterfaceC0439Ef0) c4526hF2.P).a()).longValue());
            } catch (Throwable th) {
                rk1 = new RK1(th);
            }
            long longValue2 = ((Number) (rk1 instanceof RK1 ? 0L : rk1)).longValue();
            if (longValue2 > 0) {
                long j = longValue - longValue2;
                if (0 <= j && j < 21600000) {
                    this.i = 3;
                    this.u = true;
                    this.j = (O7) this.c.j((String) c4526hF2.O, Boolean.FALSE);
                    this.f.l(AT0.i("AGENTIC brain ", this.b, " rested - starting on ", (String) c4526hF2.O, "; the saved model is untouched"));
                    return;
                }
            }
        }
        if (this.i != 1) {
            C3625df0 c3625df02 = this.d;
            C0142Bj h = c3625df02 != null ? c3625df02.h() : null;
            this.j = h != null ? (O7) this.c.j(h.a, Boolean.TRUE) : null;
            this.k = h != null ? Boolean.valueOf(h.c) : Boolean.FALSE;
            return;
        }
        InterfaceC0959Jf0 interfaceC0959Jf02 = this.c;
        String str3 = this.b;
        if (!AbstractC2396Xa2.m(str3, ":free", false) && !str3.equals("openrouter/free")) {
            z = false;
        }
        this.j = (O7) interfaceC0959Jf02.j(str3, Boolean.valueOf(z));
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(CS cs) {
        C8175vr c8175vr;
        int i;
        InterfaceC5592lW i2;
        C0070Ar c0070Ar;
        if (cs instanceof C8175vr) {
            c8175vr = (C8175vr) cs;
            int i3 = c8175vr.T;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c8175vr.T = i3 - Integer.MIN_VALUE;
                Object obj = c8175vr.R;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c8175vr.T;
                if (i != 0) {
                    LX2.c(obj);
                    O7 o7 = this.j;
                    if (o7 != null) {
                        return o7;
                    }
                    if (this.i == 1 || (i2 = i()) == null) {
                        return null;
                    }
                    C8425wr c8425wr = new C8425wr(i2, null);
                    c8175vr.Q = this;
                    c8175vr.T = 1;
                    if (AbstractC6067nP2.e(15000L, c8425wr, c8175vr) == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c0070Ar = this;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c0070Ar = c8175vr.Q;
                    LX2.c(obj);
                }
                return c0070Ar.j;
            }
        }
        c8175vr = new C8175vr(this, cs);
        Object obj2 = c8175vr.R;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c8175vr.T;
        if (i != 0) {
        }
        return c0070Ar.j;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(H7 h7, CS cs) {
        C8675xr c8675xr;
        int i;
        C0142Bj h;
        C0070Ar c0070Ar;
        Object obj;
        String str;
        String str2;
        C3124bf0 c3124bf0;
        if (cs instanceof C8675xr) {
            c8675xr = (C8675xr) cs;
            int i2 = c8675xr.U;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c8675xr.U = i2 - Integer.MIN_VALUE;
                Object obj2 = c8675xr.S;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c8675xr.U;
                C0142Bj c0142Bj = null;
                if (i != 0) {
                    LX2.c(obj2);
                    C3625df0 c3625df0 = this.d;
                    if (c3625df0 == null) {
                        return f(h7);
                    }
                    h = c3625df0.h();
                    if (h != null) {
                        c0070Ar = this;
                        if (h != null) {
                        }
                        InterfaceC0543Ff0 interfaceC0543Ff0 = c0070Ar.f;
                        String str3 = c0070Ar.b;
                        obj = c0070Ar.l;
                        if (obj == null) {
                        }
                        interfaceC0543Ff0.l("AGENTIC brain credit ran out on " + str3 + " and no free model works (" + obj + ") - as before");
                        return c0070Ar.f(h7);
                    }
                    this.f.l("AGENTIC brain credit ran out on " + this.b + " - no free pick on record, looking for one");
                    InterfaceC5592lW i3 = i();
                    if (i3 == null) {
                        c0070Ar = this;
                        h = c0142Bj;
                        if (h != null || AbstractC2396Xa2.p(h.a)) {
                            InterfaceC0543Ff0 interfaceC0543Ff02 = c0070Ar.f;
                            String str32 = c0070Ar.b;
                            obj = c0070Ar.l;
                            if (obj == null) {
                                obj = "none found";
                            }
                            interfaceC0543Ff02.l("AGENTIC brain credit ran out on " + str32 + " and no free model works (" + obj + ") - as before");
                            return c0070Ar.f(h7);
                        }
                        c0070Ar.i = 3;
                        c0070Ar.j = (O7) c0070Ar.c.j(h.a, Boolean.TRUE);
                        c0070Ar.k = Boolean.valueOf(h.c);
                        String str4 = c0070Ar.b;
                        String str5 = h.a;
                        C6534pH1 c6534pH1 = EnumC5044jK0.N;
                        String lowerCase = h7.e.toLowerCase(Locale.ROOT);
                        int i4 = (AbstractC1564Pa2.x(lowerCase, "openrouter_key_limit", false) || AbstractC1564Pa2.x(lowerCase, "key limit", false) || AbstractC1564Pa2.x(lowerCase, "limit for this key", false)) ? 2 : 1;
                        int C = AbstractC8195vw.C(i4);
                        if (C == 0) {
                            str = "OpenRouter account me credit khatam ho gaya";
                        } else {
                            if (C != 1) {
                                throw new RuntimeException();
                            }
                            str = "Is API key ki kharch limit poori ho gayi";
                        }
                        int C2 = AbstractC8195vw.C(i4);
                        if (C2 == 0) {
                            str2 = "credit daalne ke baad";
                        } else {
                            if (C2 != 1) {
                                throw new RuntimeException();
                            }
                            str2 = "OpenRouter me key ki limit badhane ke baad";
                        }
                        c0070Ar.q = AbstractC5894mj.k(" laga diya hai - jawab thode kamzor ya dheeme ho sakte hain, aur free model ki din ki limit hoti hai. Tumhara chuna hua model Settings me waisa hi save hai: ", str2, " agle session se wahi chalega.", AbstractC8232w42.h(str, ", isliye ", str4, " abhi nahi chal raha. Is session ke liye free model ", str5));
                        c0070Ar.f.l(AT0.i("AGENTIC brain credit ran out on ", c0070Ar.b, " - free model ", h.a, " for this session; the saved model is untouched"));
                        return new C7175rr(false);
                    }
                    C8925yr c8925yr = new C8925yr(i3, null);
                    c8675xr.Q = this;
                    c8675xr.R = h7;
                    c8675xr.U = 1;
                    obj2 = AbstractC6067nP2.e(15000L, c8925yr, c8675xr);
                    if (obj2 == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c0070Ar = this;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    h7 = c8675xr.R;
                    c0070Ar = c8675xr.Q;
                    LX2.c(obj2);
                }
                c3124bf0 = (C3124bf0) obj2;
                if (c3124bf0 != null) {
                    c0142Bj = c3124bf0.a;
                }
                h = c0142Bj;
                if (h != null) {
                }
                InterfaceC0543Ff0 interfaceC0543Ff022 = c0070Ar.f;
                String str322 = c0070Ar.b;
                obj = c0070Ar.l;
                if (obj == null) {
                }
                interfaceC0543Ff022.l("AGENTIC brain credit ran out on " + str322 + " and no free model works (" + obj + ") - as before");
                return c0070Ar.f(h7);
            }
        }
        c8675xr = new C8675xr(this, cs);
        Object obj22 = c8675xr.S;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c8675xr.U;
        C0142Bj c0142Bj2 = null;
        if (i != 0) {
        }
        c3124bf0 = (C3124bf0) obj22;
        if (c3124bf0 != null) {
        }
        h = c0142Bj2;
        if (h != null) {
        }
        InterfaceC0543Ff0 interfaceC0543Ff0222 = c0070Ar.f;
        String str3222 = c0070Ar.b;
        obj = c0070Ar.l;
        if (obj == null) {
        }
        interfaceC0543Ff0222.l("AGENTIC brain credit ran out on " + str3222 + " and no free model works (" + obj + ") - as before");
        return c0070Ar.f(h7);
    }

    public final String c() {
        String str;
        String str2;
        String str3;
        String str4;
        O7 o7 = this.j;
        if (o7 == null || (str = o7.b) == null) {
            str = "none";
        }
        int C = AbstractC8195vw.C(this.i);
        if (C == 0) {
            str2 = "";
        } else if (C == 1) {
            str2 = " (auto free)";
        } else {
            if (C != 2) {
                throw new RuntimeException();
            }
            if (this.u) {
                str3 = this.b;
                str4 = " (standing in for ";
            } else {
                str3 = this.b;
                str4 = " (free, standing in for ";
            }
            str2 = AbstractC1815Rl1.g(str4, str3, ")");
        }
        return AbstractC5894mj.j(str, str2);
    }

    public final boolean d() {
        return this.i == 1 && this.g != null;
    }

    public final String e() {
        String str;
        if (this.i != 1 && !this.u) {
            return null;
        }
        S7 c = YR2.c(this.a);
        return (c == null || (str = c.N) == null) ? "LLM" : str;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0058, code lost:
    
        if (r0 == null) goto L19;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C6926qr f(H7 h7) {
        String a;
        this.q = null;
        boolean z = this.i != 1 && h7.a == EnumC5044jK0.P;
        String e = e();
        if (e != null) {
            EnumC5044jK0 enumC5044jK0 = h7.a;
            enumC5044jK0.getClass();
            String str = "Tumhara " + e + " ka model";
            int ordinal = enumC5044jK0.ordinal();
            if (ordinal != 4) {
                switch (ordinal) {
                    case 8:
                        a = AbstractC5894mj.j(str, " abhi jawab nahi de raha. Ek baar phir bolo.");
                        break;
                    case 9:
                        a = AbstractC5894mj.j(str, " abhi bahut der laga raha hai. Ek baar phir bolo, ya Settings me Voice engine se tez model chuno.");
                        break;
                    case 10:
                        a = AbstractC5894mj.j(str, " ne khaali jawab diya. Ek baar phir bolo.");
                        break;
                    default:
                        a = enumC5044jK0.a();
                        break;
                }
            } else {
                a = AbstractC5894mj.j(str, " ne abhi rate limit laga di hai. Thodi der me phir bolo.");
            }
        }
        a = h7.a.a();
        if (z) {
            a = "OpenRouter ne free model ke liye bhi mana kar diya - account ka balance zero se neeche hai, ya is key ki limit poori ho gayi. Thoda credit daalo, ya OpenRouter me key ki limit dekho.";
        }
        return new C6926qr(h7, a);
    }

    public final C6926qr g() {
        EnumC5044jK0 enumC5044jK0;
        EnumC2873af0 enumC2873af0 = this.l;
        switch (enumC2873af0 == null ? -1 : AbstractC7925ur.a[enumC2873af0.ordinal()]) {
            case NnApiDelegate.Options.EXECUTION_PREFERENCE_UNDEFINED /* -1 */:
            case 7:
            case 8:
                enumC5044jK0 = EnumC5044jK0.W;
                break;
            case 0:
            default:
                throw new RuntimeException();
            case 1:
                enumC5044jK0 = EnumC5044jK0.T;
                break;
            case 2:
                enumC5044jK0 = EnumC5044jK0.S;
                break;
            case 3:
                enumC5044jK0 = EnumC5044jK0.P;
                break;
            case 4:
                enumC5044jK0 = EnumC5044jK0.O;
                break;
            case 5:
            case 6:
                enumC5044jK0 = EnumC5044jK0.V;
                break;
        }
        Object obj = enumC2873af0;
        if (enumC2873af0 == null) {
            obj = "still looking";
        }
        return new C6926qr(new H7(enumC5044jK0, "no free model to ask (" + obj + ")", null, 0, null, null, 60), enumC5044jK0 == EnumC5044jK0.P ? "OpenRouter ne free model ke liye bhi mana kar diya - account ka balance zero se neeche hai, ya is key ki limit poori ho gayi. Thoda credit daalo, ya OpenRouter me key ki limit dekho." : enumC5044jK0.a());
    }

    public final Object h(H7 h7, boolean z, boolean z2, CS cs) {
        boolean z3;
        Object obj;
        int j = AbstractC5325kR2.j(h7.d, h7.e);
        synchronized (this) {
            z3 = this.p >= 3;
        }
        int i = this.i;
        EnumC5044jK0 enumC5044jK0 = h7.a;
        int i2 = h7.d;
        boolean z4 = this.d != null;
        boolean z5 = z || z3;
        boolean z6 = this.g != null;
        if (i == 1 && z6 && (enumC5044jK0 == EnumC5044jK0.X || enumC5044jK0 == EnumC5044jK0.S || enumC5044jK0 == EnumC5044jK0.T || enumC5044jK0 == EnumC5044jK0.U || (enumC5044jK0 == EnumC5044jK0.W && i2 >= 500))) {
            obj = C1525Or.e;
        } else {
            C1525Or c1525Or = C1525Or.b;
            if (i == 1) {
                if (enumC5044jK0 == EnumC5044jK0.P && z4) {
                    obj = C1525Or.c;
                }
                obj = c1525Or;
            } else {
                EnumC5044jK0 enumC5044jK02 = EnumC5044jK0.S;
                if (enumC5044jK0 == enumC5044jK02 && j == 3) {
                    if (!z2) {
                        obj = new Object();
                    }
                    obj = c1525Or;
                } else {
                    if ((enumC5044jK0 == enumC5044jK02 || enumC5044jK0 == EnumC5044jK0.Q || enumC5044jK0 == EnumC5044jK0.R || enumC5044jK0 == EnumC5044jK0.X || (enumC5044jK0 == EnumC5044jK0.W && i2 >= 500)) && !z5) {
                        obj = C1525Or.d;
                    }
                    obj = c1525Or;
                }
            }
        }
        if (obj.equals(C1525Or.b)) {
            return f(h7);
        }
        if (obj.equals(C1525Or.e)) {
            C4526hF2 c4526hF2 = this.g;
            if (c4526hF2 == null) {
                return f(h7);
            }
            this.i = 3;
            this.u = true;
            this.j = (O7) this.c.j((String) c4526hF2.O, Boolean.FALSE);
            this.v = true;
            this.q = AT0.i("Tumhara Gemini ka model (", this.b, ") abhi time pe jawab nahi de raha, ya uski limit khatam ho gayi hai, isliye abhi ", (String) c4526hF2.O, " se baat ho rahi hai. Tumhara chuna hua model Settings me waisa hi save hai, kuch ghante baad app use phir try karega.");
            this.f.l("AGENTIC brain " + this.b + " failed (" + h7.a + " http=" + h7.d + ") - " + ((String) c4526hF2.O) + " takes over; the saved model is untouched");
            return new C7175rr(false);
        }
        if (obj instanceof C1629Pr) {
            this.f.l("AGENTIC brain free requests for this minute are spent - waiting 6000 ms, once");
            return new Object();
        }
        if (obj.equals(C1525Or.c)) {
            return b(h7, cs);
        }
        if (!obj.equals(C1525Or.d)) {
            throw new RuntimeException();
        }
        C3625df0 c3625df0 = this.d;
        if (c3625df0 == null) {
            return f(h7);
        }
        O7 o7 = this.j;
        C0038Aj c0038Aj = null;
        String str = o7 != null ? o7.b : null;
        if (str == null) {
            str = "";
        }
        synchronized (this) {
            this.o.add(str);
            try {
                c3625df0.b(str);
            } catch (Throwable unused) {
            }
            C0038Aj e = c3625df0.e(str, this.o);
            if (e != null) {
                this.p++;
                c0038Aj = e;
            }
        }
        if (c0038Aj == null) {
            this.f.l("AGENTIC brain free model " + str + " failed (" + h7.a + ") and the list has no other");
            return f(h7);
        }
        this.j = (O7) this.c.j(c0038Aj.a, Boolean.TRUE);
        this.k = Boolean.valueOf(c0038Aj.b);
        this.f.l("AGENTIC brain free model " + str + " failed (" + h7.a + " http=" + h7.d + ") - trying " + c0038Aj.a + ", once");
        return new C7175rr(true);
    }

    public final synchronized InterfaceC5592lW i() {
        C3625df0 c3625df0 = this.d;
        if (c3625df0 == null) {
            return null;
        }
        InterfaceC7329sT interfaceC7329sT = this.m;
        if (interfaceC7329sT == null) {
            return null;
        }
        C5842mW c5842mW = this.n;
        if (c5842mW != null) {
            if (!c5842mW.c()) {
                c5842mW = null;
            }
            if (c5842mW != null) {
                return c5842mW;
            }
        }
        C5842mW b = KX2.b(interfaceC7329sT, AbstractC7349sY.b, new C9175zr(c3625df0, this, null), 2);
        this.n = b;
        return b;
    }

    public final void j() {
        O7 o7;
        String str;
        if (this.i == 1 || (o7 = this.j) == null || (str = o7.b) == null) {
            return;
        }
        long currentTimeMillis = System.currentTimeMillis();
        if (!str.equals(this.s) || currentTimeMillis - this.t >= 60000) {
            this.s = str;
            this.t = currentTimeMillis;
            try {
                C3625df0 c3625df0 = this.d;
                if (c3625df0 != null) {
                    c3625df0.g(str);
                }
            } catch (Throwable unused) {
            }
        }
        String str2 = this.q;
        if (str2 != null) {
            this.q = null;
            this.e.l(str2);
        }
        if (this.v) {
            this.v = false;
            C4526hF2 c4526hF2 = this.g;
            if (c4526hF2 != null) {
                try {
                    ((InterfaceC0543Ff0) c4526hF2.Q).l(this.h.a());
                } catch (Throwable unused2) {
                }
            }
        }
    }
}
