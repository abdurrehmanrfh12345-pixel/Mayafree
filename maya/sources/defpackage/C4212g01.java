package defpackage;

import com.getmaya.android.core.MayaForegroundService;
import java.io.File;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* renamed from: g01, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4212g01 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public C3534dI1 R;
    public String S;
    public String T;
    public String U;
    public String V;
    public int W;
    public final /* synthetic */ String X;
    public final /* synthetic */ MayaForegroundService Y;
    public final /* synthetic */ boolean Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4212g01(CS cs, MayaForegroundService mayaForegroundService, String str, boolean z) {
        super(2, cs);
        this.X = str;
        this.Y = mayaForegroundService;
        this.Z = z;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C4212g01) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C4212g01(cs, this.Y, this.X, this.Z);
    }

    /* JADX WARN: Code restructure failed: missing block: B:43:0x024e, code lost:
    
        if (r1 != null) goto L145;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x02b0  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x01ef  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x01f8  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0267  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x026c  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x025a  */
    /* JADX WARN: Type inference failed for: r8v28, types: [vd2, Jf0] */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        C3534dI1 v;
        String str;
        C6192nv c6192nv;
        String str2;
        C6192nv c6192nv2;
        C6192nv c6192nv3;
        C6192nv c6192nv4;
        String str3;
        C3534dI1 c3534dI1;
        U41 u41;
        U41 u412;
        String r2;
        String r22;
        U41 u413;
        String str4;
        String r23;
        String str5;
        String str6;
        String str7;
        String str8;
        C6192nv c6192nv5;
        U41 u414;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.W;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        if (i == 0) {
            LX2.c(obj);
            if (this.X.length() > 0 && TX2.b(this.X, this.Y.j3)) {
                return c0589Fq2;
            }
            this.Y.j3 = this.X;
            v = C3534dI1.X.v(this.Y.getApplicationContext());
            String str9 = this.Y.Q2;
            if (str9 == null && (str9 = this.Y.P2) == null) {
                str9 = "Aoede";
            }
            Map map = P10.a;
            this.Y.getClass();
            AbstractC4100fY2 abstractC4100fY2 = v.B;
            C0918Iv c0918Iv = abstractC4100fY2 instanceof C0918Iv ? (C0918Iv) abstractC4100fY2 : null;
            String str10 = (c0918Iv == null || (c6192nv4 = c0918Iv.d) == null) ? null : c6192nv4.c;
            if (str10 == null) {
                str10 = "";
            }
            if (str10.length() > 0) {
                List d0 = AbstractC1564Pa2.d0(str10, new char[]{':'}, 0, 6);
                String str11 = (String) SK.N(0, d0);
                String str12 = str11 == null ? "" : str11;
                Locale locale = Locale.ROOT;
                String lowerCase = str12.toLowerCase(locale);
                String str13 = (String) SK.N(1, d0);
                if (str13 == null) {
                    str13 = "";
                }
                String lowerCase2 = str13.toLowerCase(locale);
                if (TX2.b(lowerCase, "gemini")) {
                    String str14 = (String) SK.N(1, AbstractC1564Pa2.d0(str10, new char[]{':'}, 0, 6));
                    if (str14 != null) {
                        if (str14.length() <= 0) {
                            str14 = null;
                        }
                        if (str14 != null) {
                            lowerCase2 = str14;
                        }
                    }
                    str = lowerCase2;
                } else {
                    str = "-";
                }
            } else {
                AbstractC4100fY2 abstractC4100fY22 = v.B;
                C0918Iv c0918Iv2 = abstractC4100fY22 instanceof C0918Iv ? (C0918Iv) abstractC4100fY22 : null;
                str = (c0918Iv2 == null || (c6192nv = c0918Iv2.d) == null) ? null : c6192nv.b;
                if (str == null) {
                    str = "";
                }
                if (str.length() == 0) {
                    str = null;
                }
            }
            List list = AbstractC0600Ft1.a;
            String a = P10.a(str9, str, AbstractC0600Ft1.b(this.Y.J2));
            this.Y.R2 = a;
            if (a == null) {
                a = str9;
            }
            File file = W5.a;
            AbstractC4100fY2 abstractC4100fY23 = v.B;
            C0918Iv c0918Iv3 = abstractC4100fY23 instanceof C0918Iv ? (C0918Iv) abstractC4100fY23 : null;
            String str15 = (c0918Iv3 == null || (c6192nv3 = c0918Iv3.d) == null) ? null : c6192nv3.c;
            if (str15 == null) {
                str15 = "";
            }
            if (str15.length() == 0) {
                AbstractC4100fY2 abstractC4100fY24 = v.B;
                C0918Iv c0918Iv4 = abstractC4100fY24 instanceof C0918Iv ? (C0918Iv) abstractC4100fY24 : null;
                str15 = (c0918Iv4 == null || (c6192nv2 = c0918Iv4.d) == null) ? null : c6192nv2.b;
                if (str15 == null) {
                    str15 = "";
                }
                if (str15.length() == 0) {
                    str15 = "?";
                }
            }
            StringBuilder sb = new StringBuilder("DUET voice peer=");
            sb.append((Object) str15);
            sb.append(" base=");
            sb.append(str9);
            sb.append(" -> ");
            AbstractC8195vw.y(sb, a);
            MayaForegroundService mayaForegroundService = this.Y;
            U41 u415 = mayaForegroundService.O;
            if (u415 == null) {
                MayaForegroundService.g3(mayaForegroundService, false, false, 3);
            } else if (!a.equalsIgnoreCase(mayaForegroundService.P2)) {
                if (!u415.I()) {
                    F82 v0 = MayaForegroundService.v0(this.Y, "duet");
                    if (v0 != null) {
                        this.R = v;
                        this.S = a;
                        this.W = 1;
                        if (v0.r0(this) == enumC7579tT) {
                            return enumC7579tT;
                        }
                    }
                } else if (u415.c0(a)) {
                    this.Y.P2 = a;
                }
            }
            str2 = a;
        } else {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    str8 = this.V;
                    str5 = this.U;
                    str7 = this.T;
                    str6 = this.S;
                    c3534dI1 = this.R;
                    LX2.c(obj);
                    r23 = str8;
                    str4 = str5;
                    r22 = str7;
                    r2 = str6;
                    if ((c3534dI1.B instanceof C0918Iv) && c3534dI1.r().equals("duet") && (u414 = this.Y.O) != null) {
                        U41.V(u414, AT0.i("[DUET START]", r22, r2, str4, r23), false, false, 6);
                    }
                    return c0589Fq2;
                }
                str2 = this.S;
                C3534dI1 c3534dI12 = this.R;
                LX2.c(obj);
                c3534dI1 = c3534dI12;
                str3 = null;
                if ((c3534dI1.B instanceof C0918Iv) && (TX2.b(c3534dI1.o(), this.X) || this.X.length() <= 0)) {
                    u41 = this.Y.O;
                    if (u41 != null) {
                        u41.U();
                    }
                    u412 = this.Y.O;
                    if (u412 != null) {
                        u412.M();
                    }
                    MayaForegroundService mayaForegroundService2 = this.Y;
                    mayaForegroundService2.z3(mayaForegroundService2.j5);
                    MayaForegroundService mayaForegroundService3 = this.Y;
                    C1727Qp1[] c1727Qp1Arr = {new C1727Qp1("voice", str2)};
                    mayaForegroundService3.getClass();
                    r2 = MayaForegroundService.r2("serviceDuetIdentity", c1727Qp1Arr);
                    if (r2 != null || (r22 = MayaForegroundService.r2("serviceDuetCommon", new C1727Qp1("lang", this.Y.q3()))) == null) {
                        return c0589Fq2;
                    }
                    u413 = this.Y.O;
                    if (u413 != null && u413.I()) {
                        this.Y.getClass();
                        str4 = MayaForegroundService.r2("serviceDuetAgenticRules", new C1727Qp1[0]);
                    }
                    str4 = "";
                    MayaForegroundService mayaForegroundService4 = this.Y;
                    String str16 = !this.Z ? "serviceDuetInitiator" : "serviceDuetPeer";
                    mayaForegroundService4.getClass();
                    r23 = MayaForegroundService.r2(str16, new C1727Qp1[0]);
                    if (r23 == null) {
                        r23 = "";
                    }
                    if (this.Z) {
                        AbstractC4100fY2 abstractC4100fY25 = c3534dI1.B;
                        C0918Iv c0918Iv5 = abstractC4100fY25 instanceof C0918Iv ? (C0918Iv) abstractC4100fY25 : str3;
                        if (c0918Iv5 != 0 && (c6192nv5 = c0918Iv5.d) != null) {
                            str3 = c6192nv5.d;
                        }
                        long j = (str3 != null ? str3 : "").equals("agentic") ? 5000L : 3500L;
                        this.R = c3534dI1;
                        this.S = r2;
                        this.T = r22;
                        this.U = str4;
                        this.V = r23;
                        this.W = 3;
                        if (AbstractC4040fJ2.d(j, this) == enumC7579tT) {
                            return enumC7579tT;
                        }
                        str5 = str4;
                        str6 = r2;
                        str7 = r22;
                        str8 = r23;
                        r23 = str8;
                        str4 = str5;
                        r22 = str7;
                        r2 = str6;
                    }
                    if (c3534dI1.B instanceof C0918Iv) {
                        U41.V(u414, AT0.i("[DUET START]", r22, r2, str4, r23), false, false, 6);
                    }
                }
                return c0589Fq2;
            }
            str2 = this.S;
            v = this.R;
            LX2.c(obj);
        }
        str3 = null;
        ?? abstractC8122vd2 = new AbstractC8122vd2(2, null);
        this.R = v;
        this.S = str2;
        this.W = 2;
        if (AbstractC6067nP2.e(15000L, abstractC8122vd2, this) == enumC7579tT) {
            return enumC7579tT;
        }
        c3534dI1 = v;
        if (c3534dI1.B instanceof C0918Iv) {
            u41 = this.Y.O;
            if (u41 != null) {
            }
            u412 = this.Y.O;
            if (u412 != null) {
            }
            MayaForegroundService mayaForegroundService22 = this.Y;
            mayaForegroundService22.z3(mayaForegroundService22.j5);
            MayaForegroundService mayaForegroundService32 = this.Y;
            C1727Qp1[] c1727Qp1Arr2 = {new C1727Qp1("voice", str2)};
            mayaForegroundService32.getClass();
            r2 = MayaForegroundService.r2("serviceDuetIdentity", c1727Qp1Arr2);
            if (r2 != null) {
                return c0589Fq2;
            }
            u413 = this.Y.O;
            if (u413 != null) {
                this.Y.getClass();
                str4 = MayaForegroundService.r2("serviceDuetAgenticRules", new C1727Qp1[0]);
            }
            str4 = "";
            MayaForegroundService mayaForegroundService42 = this.Y;
            if (!this.Z) {
            }
            mayaForegroundService42.getClass();
            r23 = MayaForegroundService.r2(str16, new C1727Qp1[0]);
            if (r23 == null) {
            }
            if (this.Z) {
            }
            if (c3534dI1.B instanceof C0918Iv) {
            }
        }
        return c0589Fq2;
    }
}
