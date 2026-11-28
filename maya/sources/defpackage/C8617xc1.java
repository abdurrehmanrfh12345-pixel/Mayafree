package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.json.JSONObject;

/* renamed from: xc1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8617xc1 implements E72 {
    public final InterfaceC7329sT N;
    public final String O;
    public final C2258Vs0 P;
    public final InterfaceC0959Jf0 Q;
    public final InterfaceC0543Ff0 R;
    public final InterfaceC0543Ff0 S;
    public final InterfaceC0439Ef0 T;
    public final C5117jc1 U;
    public final C3874ef V;
    public final C4625he1 W;
    public volatile C4868ic1 X;
    public volatile boolean Y;
    public final String Z;
    public String a0;
    public int b0;
    public volatile long c0;
    public volatile String d0;

    public C8617xc1(InterfaceC7329sT interfaceC7329sT, String str, C2258Vs0 c2258Vs0, K8 k8, InterfaceC0543Ff0 interfaceC0543Ff0) {
        P31 p31 = P31.U;
        C2862ac1 c2862ac1 = C2862ac1.V;
        C5117jc1 c5117jc1 = new C5117jc1();
        C3874ef c3874ef = new C3874ef(2, (byte) 0);
        this.N = interfaceC7329sT;
        this.O = "Aoede";
        this.P = c2258Vs0;
        this.Q = k8;
        this.R = interfaceC0543Ff0;
        this.S = p31;
        this.T = c2862ac1;
        this.U = c5117jc1;
        this.V = c3874ef;
        this.W = SN2.a();
        this.Z = str;
        this.a0 = str;
        this.d0 = "";
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0088, code lost:
    
        if ((r6 / r0.size()) < 0.3d) goto L27;
     */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00dd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(String str, String str2, C4868ic1 c4868ic1) {
        String i;
        int i2;
        String obj = AbstractC1564Pa2.s0(str).toString();
        String obj2 = AbstractC1564Pa2.s0(str2).toString();
        if (obj2.length() != 0) {
            if (obj2.length() <= (obj.length() * 2.2d) + 40) {
                ArrayList d = AbstractC8292wJ2.d(obj);
                if (d.size() >= 4) {
                    Set t0 = SK.t0(AbstractC8292wJ2.d(obj2));
                    if (!t0.isEmpty()) {
                        if (d.isEmpty()) {
                            i2 = 0;
                        } else {
                            Iterator it = d.iterator();
                            i2 = 0;
                            while (it.hasNext()) {
                                if (t0.contains((String) it.next()) && (i2 = i2 + 1) < 0) {
                                    TK.r();
                                    throw null;
                                }
                            }
                        }
                    }
                }
            }
            this.b0++;
            this.S.l(AT0.i("MOUTH did not read the line as written. given=\"", AbstractC1564Pa2.p0(120, str), "\" said=\"", AbstractC1564Pa2.p0(120, str2), "\""));
            C3874ef c3874ef = this.V;
            EnumC8867yc1 enumC8867yc1 = c4868ic1.a;
            c3874ef.getClass();
            if (enumC8867yc1 == EnumC8867yc1.FAST) {
                int i3 = c3874ef.O + 1;
                c3874ef.O = i3;
                if (i3 >= 2) {
                    i = c3874ef.i(enumC8867yc1, "did not read the line twice in a row");
                    f(i);
                    if (c4868ic1.f < 25 || ((Number) c4868ic1.m.T.a()).longValue() - c4868ic1.d > 480000 || c4868ic1.j || this.b0 >= 2 || c4868ic1.a != this.V.k()) {
                        this.b0 = 0;
                        KX2.d(this.N, null, 0, new C6368oc1(this, c4868ic1, null), 3);
                    }
                    return;
                }
            }
            i = null;
            f(i);
            if (c4868ic1.f < 25) {
            }
            this.b0 = 0;
            KX2.d(this.N, null, 0, new C6368oc1(this, c4868ic1, null), 3);
        }
        this.b0 = 0;
        C3874ef c3874ef2 = this.V;
        EnumC8867yc1 enumC8867yc12 = c4868ic1.a;
        c3874ef2.getClass();
        if (enumC8867yc12 == EnumC8867yc1.FAST) {
            c3874ef2.O = 0;
        }
        if (c4868ic1.f < 25) {
        }
        this.b0 = 0;
        KX2.d(this.N, null, 0, new C6368oc1(this, c4868ic1, null), 3);
    }

    @Override // defpackage.E72
    public final void b() {
        if (this.Y) {
            return;
        }
        KX2.d(this.N, null, 0, new C8367wc1(this, null), 3);
    }

    public final void c(long j, String str) {
        if (!TX2.b(d(), str)) {
            this.S.l("MOUTH standing down for " + (j / 1000) + "s: " + str);
        }
        this.c0 = ((Number) this.T.a()).longValue() + j;
        this.d0 = str;
    }

    @Override // defpackage.E72
    public final void close() {
        this.Y = true;
        C4868ic1 c4868ic1 = this.X;
        if (c4868ic1 != null) {
            e(c4868ic1);
        }
    }

    public final String d() {
        return ((Number) this.T.a()).longValue() < this.c0 ? this.d0 : "";
    }

    public final void e(C4868ic1 c4868ic1) {
        c4868ic1.g = true;
        try {
            C0116Bc1 c0116Bc1 = c4868ic1.e;
            if (c0116Bc1 == null) {
                c0116Bc1 = null;
            }
            c0116Bc1.f = true;
            c0116Bc1.g = false;
            try {
                CB2 cb2 = c0116Bc1.e;
                if (cb2 != null) {
                    ((C3271cF1) cb2).c(1000, "client");
                }
            } catch (Throwable unused) {
            }
            c0116Bc1.e = null;
        } catch (Throwable unused2) {
        }
        if (this.X == c4868ic1) {
            this.X = null;
        }
    }

    public final void f(String str) {
        if (str != null) {
            this.S.l(AT0.i("MOUTH fell back to ", AbstractC1564Pa2.X("models/", EnumC8867yc1.EXPRESSIVE.P.N), " (", str, ")"));
        }
    }

    @Override // defpackage.E72
    public final void g() {
        C4868ic1 c4868ic1 = this.X;
        if (c4868ic1 == null) {
            return;
        }
        c4868ic1.g = true;
        c4868ic1.b.o(C3113bc1.b);
        KX2.d(this.N, null, 0, new C6618pc1(this, c4868ic1, null), 3);
    }

    public final void h(C3363cc1 c3363cc1, EnumC8867yc1 enumC8867yc1) {
        List list = AbstractC3110bb2.a;
        boolean z = c3363cc1.d;
        String str = c3363cc1.b;
        int i = c3363cc1.c;
        int a = AbstractC3110bb2.a(str, i, z);
        String str2 = enumC8867yc1.N;
        String p0 = AbstractC1564Pa2.p0(100, str);
        StringBuilder g = AbstractC8232w42.g("MOUTH lost model=", str2, " code=");
        int i2 = c3363cc1.a;
        AbstractC8195vw.x(g, i2, " http=", i, " cause=");
        g.append(AbstractC2628Zg2.D(a));
        g.append(" reason=");
        g.append(p0);
        String sb = g.toString();
        InterfaceC0543Ff0 interfaceC0543Ff0 = this.S;
        interfaceC0543Ff0.l(sb);
        if (enumC8867yc1 == EnumC8867yc1.FAST) {
            int C = AbstractC8195vw.C(a);
            C3874ef c3874ef = this.V;
            if (C == 0) {
                c3874ef.getClass();
                f(c3874ef.i(enumC8867yc1, "the session was lost (code " + i2 + ")"));
                return;
            }
            if (C == 1) {
                f(c3874ef.i(enumC8867yc1, "refused at the handshake"));
                return;
            } else if (C == 2) {
                f(c3874ef.i(enumC8867yc1, "its quota is spent"));
                return;
            } else {
                if (C != 3) {
                    return;
                }
                c(20000L, "the voice server could not be reached");
                return;
            }
        }
        int C2 = AbstractC8195vw.C(a);
        if (C2 != 1) {
            if (C2 == 2) {
                c(120000L, "the Gemini key's quota is spent for now");
                return;
            } else {
                if (C2 != 3) {
                    return;
                }
                c(20000L, "the voice server could not be reached");
                return;
            }
        }
        String str3 = this.a0;
        String str4 = this.O;
        if (TX2.b(str3, str4)) {
            c(600000L, "the voice server refused this key or model");
            return;
        }
        interfaceC0543Ff0.l("MOUTH handshake refused with voice=" + this.a0 + " — retrying with " + str4);
        this.a0 = str4;
    }

    public final C4868ic1 i(EnumC8867yc1 enumC8867yc1) {
        String str = enumC8867yc1 == EnumC8867yc1.FAST ? this.Z : this.a0;
        C4868ic1 c4868ic1 = new C4868ic1(this, str, enumC8867yc1);
        c4868ic1.e = (C0116Bc1) this.Q.j(str, c4868ic1);
        this.X = c4868ic1;
        C0116Bc1 c0116Bc1 = c4868ic1.e;
        if (c0116Bc1 == null) {
            c0116Bc1 = null;
        }
        c0116Bc1.getClass();
        YJ0 yj0 = enumC8867yc1.P;
        yj0.getClass();
        OJ1 oj1 = new OJ1();
        oj1.f("wss://generativelanguage.googleapis.com/ws/google.ai.generativelanguage.v1beta.GenerativeService.BidiGenerateContent?key=" + c0116Bc1.a);
        c0116Bc1.e = C5637lh0.b.c(oj1.a(), new C0012Ac1(yj0, c0116Bc1));
        return c4868ic1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:95:0x0277, code lost:
    
        if (r6.d().length() <= 0) goto L118;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Path cross not found for [B:34:0x01b3, B:83:0x023d], limit reached: 131 */
    /* JADX WARN: Removed duplicated region for block: B:117:0x00b0 A[Catch: all -> 0x0054, TryCatch #1 {all -> 0x0054, blocks: (B:13:0x0042, B:15:0x0172, B:18:0x017a, B:20:0x0186, B:25:0x018a, B:26:0x0195, B:28:0x019d, B:30:0x01a4, B:31:0x01a7, B:32:0x01ab, B:34:0x01b3, B:37:0x020b, B:39:0x0210, B:40:0x0221, B:42:0x022c, B:46:0x00e2, B:49:0x00e9, B:53:0x0115, B:55:0x0119, B:61:0x0131, B:64:0x013a, B:67:0x0142, B:72:0x014b, B:77:0x02b1, B:78:0x0230, B:79:0x01fa, B:81:0x0205, B:83:0x023d, B:85:0x0245, B:88:0x025b, B:94:0x026f, B:97:0x0284, B:99:0x028e, B:100:0x02ab, B:115:0x00ac, B:117:0x00b0, B:118:0x00b9, B:122:0x00c7, B:123:0x00cf), top: B:7:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:118:0x00b9 A[Catch: all -> 0x0054, TryCatch #1 {all -> 0x0054, blocks: (B:13:0x0042, B:15:0x0172, B:18:0x017a, B:20:0x0186, B:25:0x018a, B:26:0x0195, B:28:0x019d, B:30:0x01a4, B:31:0x01a7, B:32:0x01ab, B:34:0x01b3, B:37:0x020b, B:39:0x0210, B:40:0x0221, B:42:0x022c, B:46:0x00e2, B:49:0x00e9, B:53:0x0115, B:55:0x0119, B:61:0x0131, B:64:0x013a, B:67:0x0142, B:72:0x014b, B:77:0x02b1, B:78:0x0230, B:79:0x01fa, B:81:0x0205, B:83:0x023d, B:85:0x0245, B:88:0x025b, B:94:0x026f, B:97:0x0284, B:99:0x028e, B:100:0x02ab, B:115:0x00ac, B:117:0x00b0, B:118:0x00b9, B:122:0x00c7, B:123:0x00cf), top: B:7:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x017a A[Catch: all -> 0x0054, TRY_ENTER, TryCatch #1 {all -> 0x0054, blocks: (B:13:0x0042, B:15:0x0172, B:18:0x017a, B:20:0x0186, B:25:0x018a, B:26:0x0195, B:28:0x019d, B:30:0x01a4, B:31:0x01a7, B:32:0x01ab, B:34:0x01b3, B:37:0x020b, B:39:0x0210, B:40:0x0221, B:42:0x022c, B:46:0x00e2, B:49:0x00e9, B:53:0x0115, B:55:0x0119, B:61:0x0131, B:64:0x013a, B:67:0x0142, B:72:0x014b, B:77:0x02b1, B:78:0x0230, B:79:0x01fa, B:81:0x0205, B:83:0x023d, B:85:0x0245, B:88:0x025b, B:94:0x026f, B:97:0x0284, B:99:0x028e, B:100:0x02ab, B:115:0x00ac, B:117:0x00b0, B:118:0x00b9, B:122:0x00c7, B:123:0x00cf), top: B:7:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0195 A[Catch: all -> 0x0054, TryCatch #1 {all -> 0x0054, blocks: (B:13:0x0042, B:15:0x0172, B:18:0x017a, B:20:0x0186, B:25:0x018a, B:26:0x0195, B:28:0x019d, B:30:0x01a4, B:31:0x01a7, B:32:0x01ab, B:34:0x01b3, B:37:0x020b, B:39:0x0210, B:40:0x0221, B:42:0x022c, B:46:0x00e2, B:49:0x00e9, B:53:0x0115, B:55:0x0119, B:61:0x0131, B:64:0x013a, B:67:0x0142, B:72:0x014b, B:77:0x02b1, B:78:0x0230, B:79:0x01fa, B:81:0x0205, B:83:0x023d, B:85:0x0245, B:88:0x025b, B:94:0x026f, B:97:0x0284, B:99:0x028e, B:100:0x02ab, B:115:0x00ac, B:117:0x00b0, B:118:0x00b9, B:122:0x00c7, B:123:0x00cf), top: B:7:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00e2 A[Catch: all -> 0x0054, TryCatch #1 {all -> 0x0054, blocks: (B:13:0x0042, B:15:0x0172, B:18:0x017a, B:20:0x0186, B:25:0x018a, B:26:0x0195, B:28:0x019d, B:30:0x01a4, B:31:0x01a7, B:32:0x01ab, B:34:0x01b3, B:37:0x020b, B:39:0x0210, B:40:0x0221, B:42:0x022c, B:46:0x00e2, B:49:0x00e9, B:53:0x0115, B:55:0x0119, B:61:0x0131, B:64:0x013a, B:67:0x0142, B:72:0x014b, B:77:0x02b1, B:78:0x0230, B:79:0x01fa, B:81:0x0205, B:83:0x023d, B:85:0x0245, B:88:0x025b, B:94:0x026f, B:97:0x0284, B:99:0x028e, B:100:0x02ab, B:115:0x00ac, B:117:0x00b0, B:118:0x00b9, B:122:0x00c7, B:123:0x00cf), top: B:7:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0119 A[Catch: all -> 0x0054, TryCatch #1 {all -> 0x0054, blocks: (B:13:0x0042, B:15:0x0172, B:18:0x017a, B:20:0x0186, B:25:0x018a, B:26:0x0195, B:28:0x019d, B:30:0x01a4, B:31:0x01a7, B:32:0x01ab, B:34:0x01b3, B:37:0x020b, B:39:0x0210, B:40:0x0221, B:42:0x022c, B:46:0x00e2, B:49:0x00e9, B:53:0x0115, B:55:0x0119, B:61:0x0131, B:64:0x013a, B:67:0x0142, B:72:0x014b, B:77:0x02b1, B:78:0x0230, B:79:0x01fa, B:81:0x0205, B:83:0x023d, B:85:0x0245, B:88:0x025b, B:94:0x026f, B:97:0x0284, B:99:0x028e, B:100:0x02ab, B:115:0x00ac, B:117:0x00b0, B:118:0x00b9, B:122:0x00c7, B:123:0x00cf), top: B:7:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x014b A[Catch: all -> 0x0054, TryCatch #1 {all -> 0x0054, blocks: (B:13:0x0042, B:15:0x0172, B:18:0x017a, B:20:0x0186, B:25:0x018a, B:26:0x0195, B:28:0x019d, B:30:0x01a4, B:31:0x01a7, B:32:0x01ab, B:34:0x01b3, B:37:0x020b, B:39:0x0210, B:40:0x0221, B:42:0x022c, B:46:0x00e2, B:49:0x00e9, B:53:0x0115, B:55:0x0119, B:61:0x0131, B:64:0x013a, B:67:0x0142, B:72:0x014b, B:77:0x02b1, B:78:0x0230, B:79:0x01fa, B:81:0x0205, B:83:0x023d, B:85:0x0245, B:88:0x025b, B:94:0x026f, B:97:0x0284, B:99:0x028e, B:100:0x02ab, B:115:0x00ac, B:117:0x00b0, B:118:0x00b9, B:122:0x00c7, B:123:0x00cf), top: B:7:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x02b1 A[Catch: all -> 0x0054, TRY_LEAVE, TryCatch #1 {all -> 0x0054, blocks: (B:13:0x0042, B:15:0x0172, B:18:0x017a, B:20:0x0186, B:25:0x018a, B:26:0x0195, B:28:0x019d, B:30:0x01a4, B:31:0x01a7, B:32:0x01ab, B:34:0x01b3, B:37:0x020b, B:39:0x0210, B:40:0x0221, B:42:0x022c, B:46:0x00e2, B:49:0x00e9, B:53:0x0115, B:55:0x0119, B:61:0x0131, B:64:0x013a, B:67:0x0142, B:72:0x014b, B:77:0x02b1, B:78:0x0230, B:79:0x01fa, B:81:0x0205, B:83:0x023d, B:85:0x0245, B:88:0x025b, B:94:0x026f, B:97:0x0284, B:99:0x028e, B:100:0x02ab, B:115:0x00ac, B:117:0x00b0, B:118:0x00b9, B:122:0x00c7, B:123:0x00cf), top: B:7:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0028  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:74:0x0169 -> B:15:0x0172). Please report as a decompilation issue!!! */
    @Override // defpackage.E72
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object j(String str, CS cs) {
        C7617tc1 c7617tc1;
        int i;
        String str2;
        InterfaceC3872ee1 interfaceC3872ee1;
        C8617xc1 c8617xc1;
        String str3;
        String str4;
        EnumC8867yc1 enumC8867yc1;
        int i2;
        int i3;
        C4366gc1 c4366gc1;
        Object c4366gc12;
        String str5;
        int i4;
        int i5;
        String str6;
        C4868ic1 c4868ic1;
        int i6;
        String i7;
        try {
            if (cs instanceof C7617tc1) {
                c7617tc1 = (C7617tc1) cs;
                int i8 = c7617tc1.c0;
                if ((i8 & Integer.MIN_VALUE) != 0) {
                    c7617tc1.c0 = i8 - Integer.MIN_VALUE;
                    Object obj = c7617tc1.a0;
                    Object obj2 = EnumC7579tT.N;
                    i = c7617tc1.c0;
                    C4868ic1 c4868ic12 = null;
                    int i9 = 1;
                    if (i != 0) {
                        LX2.c(obj);
                        C4625he1 c4625he1 = this.W;
                        c7617tc1.Q = this;
                        str2 = str;
                        c7617tc1.R = str2;
                        c7617tc1.S = c4625he1;
                        c7617tc1.c0 = 1;
                        if (c4625he1.d(c7617tc1, null) == obj2) {
                            return obj2;
                        }
                        interfaceC3872ee1 = c4625he1;
                        c8617xc1 = this;
                    } else if (i == 1) {
                        InterfaceC3872ee1 interfaceC3872ee12 = c7617tc1.S;
                        String str7 = c7617tc1.R;
                        C8617xc1 c8617xc12 = c7617tc1.Q;
                        LX2.c(obj);
                        interfaceC3872ee1 = interfaceC3872ee12;
                        str2 = str7;
                        c8617xc1 = c8617xc12;
                    } else {
                        if (i != 2) {
                            if (i != 3) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            int i10 = c7617tc1.Z;
                            int i11 = c7617tc1.Y;
                            int i12 = c7617tc1.X;
                            C4868ic1 c4868ic13 = c7617tc1.W;
                            String str8 = c7617tc1.V;
                            String str9 = c7617tc1.U;
                            String str10 = c7617tc1.T;
                            interfaceC3872ee1 = c7617tc1.S;
                            String str11 = c7617tc1.R;
                            C8617xc1 c8617xc13 = c7617tc1.Q;
                            LX2.c(obj);
                            i4 = i10;
                            str2 = str11;
                            c8617xc1 = c8617xc13;
                            str3 = str10;
                            String str12 = str8;
                            i3 = i11;
                            i2 = i12;
                            AbstractC6118nc1 abstractC6118nc1 = (AbstractC6118nc1) obj;
                            boolean z = abstractC6118nc1 instanceof C5618lc1;
                            C4115fc1 c4115fc1 = C4115fc1.c;
                            if (z) {
                                if (TX2.b(abstractC6118nc1, C5368kc1.a)) {
                                    c8617xc1.e(c4868ic13);
                                    if (!c8617xc1.Y) {
                                        c8617xc1.k();
                                    }
                                    c4366gc12 = C4115fc1.a;
                                } else if (TX2.b(abstractC6118nc1, C5368kc1.b)) {
                                    c8617xc1.e(c4868ic13);
                                    c8617xc1.S.l("MOUTH no audio for a " + str2.length() + "-char line (try " + i3 + ", " + c4868ic13.a.N + ")");
                                    C3874ef c3874ef = c8617xc1.V;
                                    EnumC8867yc1 enumC8867yc12 = c4868ic13.a;
                                    c3874ef.getClass();
                                    EnumC8867yc1 enumC8867yc13 = EnumC8867yc1.FAST;
                                    if (enumC8867yc12 != enumC8867yc13) {
                                        i7 = null;
                                        i6 = 1;
                                    } else {
                                        i6 = 1;
                                        int i13 = c3874ef.O + 1;
                                        c3874ef.O = i13;
                                        i7 = i13 >= 2 ? c3874ef.i(enumC8867yc12, "silent twice in a row") : null;
                                    }
                                    c8617xc1.f(i7);
                                    if (i4 != 0) {
                                        KX2.d(c8617xc1.N, null, 0, new C6868qc1(c8617xc1, null), 3);
                                        c4366gc12 = C4115fc1.b;
                                    } else {
                                        C3874ef c3874ef2 = c8617xc1.V;
                                        EnumC8867yc1 enumC8867yc14 = c4868ic13.a;
                                        c3874ef2.getClass();
                                        enumC8867yc1 = enumC8867yc14 == enumC8867yc13 ? EnumC8867yc1.EXPRESSIVE : c3874ef2.k();
                                        str4 = str3;
                                        i9 = i6;
                                        c4868ic12 = null;
                                        if (i3 >= i2) {
                                            c4366gc12 = new C4366gc1("gave up");
                                        } else {
                                            i4 = i3 == i2 + (-1) ? i9 : 0;
                                            int i14 = i3 + 1;
                                            str5 = (String) c8617xc1.V.Q;
                                            c7617tc1.Q = c8617xc1;
                                            c7617tc1.R = str2;
                                            c7617tc1.S = interfaceC3872ee1;
                                            c7617tc1.T = str4;
                                            c7617tc1.U = str3;
                                            c7617tc1.V = str5;
                                            c7617tc1.W = c4868ic12;
                                            c7617tc1.X = i2;
                                            c7617tc1.Y = i14;
                                            c7617tc1.Z = i4;
                                            c7617tc1.c0 = 2;
                                            Object l = c8617xc1.l(enumC8867yc1, c7617tc1);
                                            if (l == obj2) {
                                                return obj2;
                                            }
                                            str6 = str4;
                                            obj = l;
                                            i5 = i14;
                                            c8617xc1 = c8617xc1;
                                            c4868ic1 = (C4868ic1) obj;
                                            if (c4868ic1 != null) {
                                                String d = c8617xc1.d();
                                                if (TX2.b((String) c8617xc1.V.Q, str5) || i2 != 2) {
                                                    if (d.length() <= 0 && i4 == 0) {
                                                        str4 = str6;
                                                        i3 = i5;
                                                        enumC8867yc1 = c4868ic12;
                                                    }
                                                    if (d.length() == 0) {
                                                        d = "could not connect";
                                                    }
                                                    c4366gc1 = new C4366gc1(d);
                                                    c4366gc12 = c4366gc1;
                                                } else {
                                                    str4 = str6;
                                                    i3 = i5;
                                                    i2 = 3;
                                                    enumC8867yc1 = c4868ic12;
                                                }
                                                if (i3 >= i2) {
                                                }
                                            } else {
                                                c7617tc1.Q = c8617xc1;
                                                c7617tc1.R = str2;
                                                c7617tc1.S = interfaceC3872ee1;
                                                c7617tc1.T = str6;
                                                c7617tc1.U = str3;
                                                c7617tc1.V = str5;
                                                c7617tc1.W = c4868ic1;
                                                c7617tc1.X = i2;
                                                c7617tc1.Y = i5;
                                                c7617tc1.Z = i4;
                                                c7617tc1.c0 = 3;
                                                Object m = c8617xc1.m(c4868ic1, str3, c7617tc1);
                                                if (m == obj2) {
                                                    return obj2;
                                                }
                                                int i15 = i5;
                                                c4868ic13 = c4868ic1;
                                                obj = m;
                                                str12 = str5;
                                                str9 = str3;
                                                str3 = str6;
                                                i3 = i15;
                                                c8617xc1 = c8617xc1;
                                                AbstractC6118nc1 abstractC6118nc12 = (AbstractC6118nc1) obj;
                                                boolean z2 = abstractC6118nc12 instanceof C5618lc1;
                                                C4115fc1 c4115fc12 = C4115fc1.c;
                                                if (z2) {
                                                    c4868ic13.f += i9;
                                                    if (((C5618lc1) abstractC6118nc12).b) {
                                                        c8617xc1.a(str2, ((C5618lc1) abstractC6118nc12).a, c4868ic13);
                                                    } else {
                                                        c8617xc1.e(c4868ic13);
                                                    }
                                                }
                                            }
                                        }
                                    }
                                } else {
                                    int i16 = i9;
                                    if (abstractC6118nc12 instanceof C5868mc1) {
                                        c8617xc1.e(c4868ic13);
                                        c8617xc1.h(((C5868mc1) abstractC6118nc12).a, c4868ic13.a);
                                        if (!((C5868mc1) abstractC6118nc12).b) {
                                            if (!TX2.b((String) c8617xc1.V.Q, str12) && i2 == 2) {
                                                i2 = 3;
                                            }
                                            String d2 = c8617xc1.d();
                                            if (d2.length() == 0) {
                                                d2 = "lost: " + AbstractC1564Pa2.p0(80, ((C5868mc1) abstractC6118nc12).a.b);
                                            }
                                            c4366gc12 = new C4366gc1(d2);
                                        }
                                    }
                                    str4 = str3;
                                    str3 = str9;
                                    i9 = i16;
                                    c4868ic12 = null;
                                    enumC8867yc1 = 0;
                                    if (i3 >= i2) {
                                    }
                                }
                                ((C4625he1) interfaceC3872ee1).f(null);
                                return c4366gc12;
                            }
                            c4366gc12 = c4115fc12;
                            ((C4625he1) interfaceC3872ee1).f(null);
                            return c4366gc12;
                        }
                        int i17 = c7617tc1.Z;
                        int i18 = c7617tc1.Y;
                        int i19 = c7617tc1.X;
                        String str13 = c7617tc1.V;
                        String str14 = c7617tc1.U;
                        str6 = c7617tc1.T;
                        InterfaceC3872ee1 interfaceC3872ee13 = c7617tc1.S;
                        String str15 = c7617tc1.R;
                        C8617xc1 c8617xc14 = c7617tc1.Q;
                        try {
                            LX2.c(obj);
                            i4 = i17;
                            str2 = str15;
                            i5 = i18;
                            str3 = str14;
                            i2 = i19;
                            c8617xc1 = c8617xc14;
                            str5 = str13;
                            interfaceC3872ee1 = interfaceC3872ee13;
                            c4868ic1 = (C4868ic1) obj;
                            if (c4868ic1 != null) {
                            }
                        } catch (Throwable th) {
                            th = th;
                            ((C4625he1) interfaceC3872ee13).f(null);
                            throw th;
                        }
                    }
                    if (!c8617xc1.Y) {
                        c4366gc12 = new C4366gc1("closed");
                        ((C4625he1) interfaceC3872ee1).f(null);
                        return c4366gc12;
                    }
                    String d3 = c8617xc1.d();
                    if (d3.length() <= 0) {
                        d3 = null;
                    }
                    if (d3 != null) {
                        c4366gc1 = new C4366gc1(d3);
                        c4366gc12 = c4366gc1;
                        ((C4625he1) interfaceC3872ee1).f(null);
                        return c4366gc12;
                    }
                    C1727Qp1 u = c8617xc1.P.u(str2);
                    str3 = (String) u.N;
                    str4 = (String) u.O;
                    enumC8867yc1 = 0;
                    i2 = 2;
                    i3 = 0;
                    if (i3 >= i2) {
                    }
                }
            }
            if (i != 0) {
            }
            if (!c8617xc1.Y) {
            }
        } catch (Throwable th2) {
            th = th2;
        }
        c7617tc1 = new C7617tc1(this, cs);
        Object obj3 = c7617tc1.a0;
        Object obj22 = EnumC7579tT.N;
        i = c7617tc1.c0;
        C4868ic1 c4868ic122 = null;
        int i92 = 1;
    }

    public final void k() {
        if (this.X == null && d().length() == 0) {
            i(this.V.k());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0095 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object l(EnumC8867yc1 enumC8867yc1, CS cs) {
        C7117rc1 c7117rc1;
        Object obj;
        int i;
        C4868ic1 c4868ic1;
        C8617xc1 c8617xc1;
        C3363cc1 c3363cc1;
        if (cs instanceof C7117rc1) {
            c7117rc1 = (C7117rc1) cs;
            int i2 = c7117rc1.U;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c7117rc1.U = i2 - Integer.MIN_VALUE;
                obj = c7117rc1.S;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c7117rc1.U;
                if (i != 0) {
                    LX2.c(obj);
                    C4868ic1 c4868ic12 = this.X;
                    if (c4868ic12 != null) {
                        if (n(c4868ic12, enumC8867yc1 == null ? this.V.k() : enumC8867yc1, false) != null) {
                            e(c4868ic12);
                            if (c4868ic12.i && c4868ic12.a == EnumC8867yc1.FAST && (c3363cc1 = c4868ic12.k) != null) {
                                h(c3363cc1, c4868ic12.a);
                            }
                        }
                    }
                    C4868ic1 c4868ic13 = this.X;
                    if (c4868ic13 == null) {
                        if (enumC8867yc1 == null) {
                            enumC8867yc1 = this.V.k();
                        }
                        c4868ic1 = i(enumC8867yc1);
                    } else {
                        c4868ic1 = c4868ic13;
                    }
                    long j = this.U.d;
                    C7367sc1 c7367sc1 = new C7367sc1(c4868ic1, null);
                    c7117rc1.Q = this;
                    c7117rc1.R = c4868ic1;
                    c7117rc1.U = 1;
                    obj = AbstractC6067nP2.e(j, c7367sc1, c7117rc1);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c8617xc1 = this;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c4868ic1 = c7117rc1.R;
                    c8617xc1 = c7117rc1.Q;
                    LX2.c(obj);
                }
                if (!TX2.b((Boolean) obj, Boolean.TRUE)) {
                    return c4868ic1;
                }
                c8617xc1.e(c4868ic1);
                C3363cc1 c3363cc12 = c4868ic1.k;
                if (c3363cc12 != null) {
                    c8617xc1.h(c3363cc12, c4868ic1.a);
                } else {
                    InterfaceC0543Ff0 interfaceC0543Ff0 = c8617xc1.S;
                    StringBuilder m = AbstractC8195vw.m("MOUTH connect timed out after ", c8617xc1.U.d, "ms (", c4868ic1.a.N);
                    m.append(")");
                    interfaceC0543Ff0.l(m.toString());
                    c8617xc1.c(20000L, "the voice server did not answer");
                }
                return null;
            }
        }
        c7117rc1 = new C7117rc1(this, cs);
        obj = c7117rc1.S;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c7117rc1.U;
        if (i != 0) {
        }
        if (!TX2.b((Boolean) obj, Boolean.TRUE)) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00f0 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002e  */
    /* JADX WARN: Type inference failed for: r11v0 */
    /* JADX WARN: Type inference failed for: r11v1, types: [int, boolean] */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v16, types: [int] */
    /* JADX WARN: Type inference failed for: r5v24 */
    /* JADX WARN: Type inference failed for: r5v25 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x00f1 -> B:10:0x00f6). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m(C4868ic1 c4868ic1, String str, CS cs) {
        C7867uc1 c7867uc1;
        int i;
        String str2;
        boolean j;
        long longValue;
        C8617xc1 c8617xc1;
        StringBuilder sb;
        ?? r5;
        int i2;
        Object e;
        int i3;
        C8617xc1 c8617xc12 = this;
        C4868ic1 c4868ic12 = c4868ic1;
        if (cs instanceof C7867uc1) {
            c7867uc1 = (C7867uc1) cs;
            int i4 = c7867uc1.Z;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c7867uc1.Z = i4 - Integer.MIN_VALUE;
                Object obj = c7867uc1.X;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c7867uc1.Z;
                C5368kc1 c5368kc1 = C5368kc1.a;
                C3113bc1 c3113bc1 = C3113bc1.b;
                C3113bc1 c3113bc12 = C3113bc1.d;
                ?? r11 = 0;
                if (i == 0) {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    long j2 = c7867uc1.W;
                    int i5 = c7867uc1.V;
                    int i6 = c7867uc1.U;
                    StringBuilder sb2 = c7867uc1.T;
                    String str3 = c7867uc1.S;
                    C4868ic1 c4868ic13 = c7867uc1.R;
                    c8617xc1 = c7867uc1.Q;
                    LX2.c(obj);
                    int i7 = i5;
                    C5368kc1 c5368kc12 = c5368kc1;
                    c4868ic12 = c4868ic13;
                    sb = sb2;
                    str2 = str3;
                    longValue = j2;
                    int i8 = i6;
                    AbstractC3864ec1 abstractC3864ec1 = (AbstractC3864ec1) obj;
                    C5368kc1 c5368kc13 = C5368kc1.b;
                    if (abstractC3864ec1 != null) {
                        C7867uc1 c7867uc12 = c7867uc1;
                        EnumC7579tT enumC7579tT2 = enumC7579tT;
                        if (((Number) c8617xc1.T.a()).longValue() - longValue <= c8617xc1.U.c) {
                            if (abstractC3864ec1.equals(C3113bc1.a)) {
                                if (i7 == 0) {
                                    InterfaceC0543Ff0 interfaceC0543Ff0 = c8617xc1.S;
                                    String str4 = c4868ic12.l;
                                    long longValue2 = ((Number) c8617xc1.T.a()).longValue() - longValue;
                                    int length = str2.length();
                                    StringBuilder n = AbstractC8195vw.n("MOUTH model=", str4, " first_audio_ms=", longValue2);
                                    n.append(" chars=");
                                    n.append(length);
                                    interfaceC0543Ff0.l(n.toString());
                                    c7867uc1 = c7867uc12;
                                    c5368kc1 = c5368kc12;
                                    enumC7579tT = enumC7579tT2;
                                    i2 = 1;
                                    r5 = i8;
                                    if (i2 == 0) {
                                    }
                                    c5368kc12 = c5368kc1;
                                    C8117vc1 c8117vc1 = new C8117vc1(c4868ic12, null);
                                    c7867uc1.Q = c8617xc1;
                                    c7867uc1.R = c4868ic12;
                                    c7867uc1.S = str2;
                                    c7867uc1.T = sb;
                                    c7867uc1.U = r5;
                                    c7867uc1.V = i2;
                                    c7867uc1.W = longValue;
                                    c7867uc1.Z = 1;
                                    e = AbstractC6067nP2.e(r11, c8117vc1, c7867uc1);
                                    if (e != enumC7579tT) {
                                    }
                                }
                            } else if (abstractC3864ec1 instanceof C3614dc1) {
                                sb.append(((C3614dc1) abstractC3864ec1).a);
                            } else {
                                if (abstractC3864ec1.equals(C3113bc1.c)) {
                                    return i7 != 0 ? new C5618lc1(sb.toString(), true) : c5368kc13;
                                }
                                if (abstractC3864ec1.equals(c3113bc12)) {
                                    if (i8 == 0 || i7 != 0) {
                                        c4868ic12.h = false;
                                        return i7 != 0 ? new C5618lc1(sb.toString(), true) : c5368kc13;
                                    }
                                    sb.setLength(0);
                                    c7867uc1 = c7867uc12;
                                    i3 = 0;
                                    c5368kc1 = c5368kc12;
                                    enumC7579tT = enumC7579tT2;
                                    i2 = i7;
                                    r5 = i3;
                                    if (i2 == 0) {
                                    }
                                    c5368kc12 = c5368kc1;
                                    C8117vc1 c8117vc12 = new C8117vc1(c4868ic12, null);
                                    c7867uc1.Q = c8617xc1;
                                    c7867uc1.R = c4868ic12;
                                    c7867uc1.S = str2;
                                    c7867uc1.T = sb;
                                    c7867uc1.U = r5;
                                    c7867uc1.V = i2;
                                    c7867uc1.W = longValue;
                                    c7867uc1.Z = 1;
                                    e = AbstractC6067nP2.e(r11, c8117vc12, c7867uc1);
                                    if (e != enumC7579tT) {
                                    }
                                } else {
                                    if (abstractC3864ec1.equals(c3113bc1)) {
                                        return c5368kc12;
                                    }
                                    if (abstractC3864ec1 instanceof C3363cc1) {
                                        return new C5868mc1((C3363cc1) abstractC3864ec1, i7 != 0);
                                    }
                                    c7867uc1 = c7867uc12;
                                    i2 = i7;
                                    c5368kc1 = c5368kc12;
                                    enumC7579tT = enumC7579tT2;
                                    i3 = i8;
                                    r5 = i3;
                                    long j3 = i2 == 0 ? c8617xc1.U.b : c8617xc1.U.a;
                                    c5368kc12 = c5368kc1;
                                    C8117vc1 c8117vc122 = new C8117vc1(c4868ic12, null);
                                    c7867uc1.Q = c8617xc1;
                                    c7867uc1.R = c4868ic12;
                                    c7867uc1.S = str2;
                                    c7867uc1.T = sb;
                                    c7867uc1.U = r5;
                                    c7867uc1.V = i2;
                                    c7867uc1.W = longValue;
                                    c7867uc1.Z = 1;
                                    e = AbstractC6067nP2.e(j3, c8117vc122, c7867uc1);
                                    if (e != enumC7579tT) {
                                        return enumC7579tT;
                                    }
                                    int i9 = i2;
                                    obj = e;
                                    i7 = i9;
                                    i8 = r5;
                                    AbstractC3864ec1 abstractC3864ec12 = (AbstractC3864ec1) obj;
                                    C5368kc1 c5368kc132 = C5368kc1.b;
                                    if (abstractC3864ec12 != null) {
                                    }
                                }
                            }
                            c7867uc1 = c7867uc12;
                            i2 = i7;
                            c5368kc1 = c5368kc12;
                            enumC7579tT = enumC7579tT2;
                            i3 = i8;
                            r5 = i3;
                            if (i2 == 0) {
                            }
                            c5368kc12 = c5368kc1;
                            C8117vc1 c8117vc1222 = new C8117vc1(c4868ic12, null);
                            c7867uc1.Q = c8617xc1;
                            c7867uc1.R = c4868ic12;
                            c7867uc1.S = str2;
                            c7867uc1.T = sb;
                            c7867uc1.U = r5;
                            c7867uc1.V = i2;
                            c7867uc1.W = longValue;
                            c7867uc1.Z = 1;
                            e = AbstractC6067nP2.e(j3, c8117vc1222, c7867uc1);
                            if (e != enumC7579tT) {
                            }
                        }
                    }
                    if (i7 == 0) {
                        return c5368kc132;
                    }
                    c8617xc1.S.l("MOUTH went quiet mid-line — keeping what played");
                    return new C5618lc1(sb.toString(), false);
                }
                LX2.c(obj);
                while (true) {
                    AbstractC3864ec1 abstractC3864ec13 = (AbstractC3864ec1) C9011zC.a(c4868ic12.b.n());
                    if (abstractC3864ec13 == null) {
                        boolean z = c4868ic12.h;
                        C0116Bc1 c0116Bc1 = c4868ic12.e;
                        if (c0116Bc1 == null) {
                            c0116Bc1 = null;
                        }
                        CB2 cb2 = c0116Bc1.e;
                        if (cb2 != null && c0116Bc1.g) {
                            str2 = str;
                            j = ((C3271cF1) cb2).j(new JSONObject().put("realtimeInput", new JSONObject().put("text", str2)).toString());
                        } else {
                            str2 = str;
                            j = r11;
                        }
                        if (!j) {
                            return new C5868mc1(new C3363cc1(r11, r11, "the line could not be sent", true), r11);
                        }
                        c4868ic12.h = true;
                        StringBuilder sb3 = new StringBuilder();
                        longValue = ((Number) c8617xc12.T.a()).longValue();
                        c8617xc1 = c8617xc12;
                        sb = sb3;
                        r5 = z;
                        i2 = r11;
                    } else {
                        EnumC7579tT enumC7579tT3 = enumC7579tT;
                        C5368kc1 c5368kc14 = c5368kc1;
                        boolean z2 = r11;
                        if (abstractC3864ec13.equals(c3113bc12)) {
                            c4868ic12.h = z2;
                        } else {
                            if (abstractC3864ec13.equals(c3113bc1)) {
                                return c5368kc14;
                            }
                            if (abstractC3864ec13 instanceof C3363cc1) {
                                return new C5868mc1((C3363cc1) abstractC3864ec13, z2);
                            }
                        }
                        c8617xc12 = this;
                        r11 = z2;
                        c5368kc1 = c5368kc14;
                        enumC7579tT = enumC7579tT3;
                    }
                }
            }
        }
        c7867uc1 = new C7867uc1(c8617xc12, cs);
        Object obj2 = c7867uc1.X;
        EnumC7579tT enumC7579tT4 = EnumC7579tT.N;
        i = c7867uc1.Z;
        C5368kc1 c5368kc15 = C5368kc1.a;
        C3113bc1 c3113bc13 = C3113bc1.b;
        C3113bc1 c3113bc122 = C3113bc1.d;
        ?? r112 = 0;
        if (i == 0) {
        }
    }

    public final String n(C4868ic1 c4868ic1, EnumC8867yc1 enumC8867yc1, boolean z) {
        if (c4868ic1.i) {
            return "dead";
        }
        if (c4868ic1.g) {
            return "cut";
        }
        if (c4868ic1.j) {
            return "goaway";
        }
        if (c4868ic1.f >= 25 - (z ? 5 : 0)) {
            return "lines";
        }
        if (((Number) this.T.a()).longValue() - c4868ic1.d > 480000 - (z ? 60000L : 0L)) {
            return "age";
        }
        if (c4868ic1.a != enumC8867yc1) {
            return "model";
        }
        return null;
    }
}
