package defpackage;

import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;

/* renamed from: cQ1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3315cQ1 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public static final C3315cQ1 P = new C3315cQ1(1, 0);
    public static final C3315cQ1 Q = new C3315cQ1(1, 1);
    public static final C3315cQ1 R = new C3315cQ1(1, 2);
    public static final C3315cQ1 S = new C3315cQ1(1, 3);
    public static final C3315cQ1 T = new C3315cQ1(1, 4);
    public static final C3315cQ1 U = new C3315cQ1(1, 5);
    public static final C3315cQ1 V = new C3315cQ1(1, 6);
    public static final C3315cQ1 W = new C3315cQ1(1, 7);
    public static final C3315cQ1 X = new C3315cQ1(1, 8);
    public static final C3315cQ1 Y = new C3315cQ1(1, 9);
    public static final C3315cQ1 Z = new C3315cQ1(1, 10);
    public static final C3315cQ1 a0 = new C3315cQ1(1, 11);
    public static final C3315cQ1 b0 = new C3315cQ1(1, 12);
    public static final C3315cQ1 c0 = new C3315cQ1(1, 13);
    public static final C3315cQ1 d0 = new C3315cQ1(1, 14);
    public static final C3315cQ1 e0 = new C3315cQ1(1, 15);
    public static final C3315cQ1 f0 = new C3315cQ1(1, 16);
    public static final C3315cQ1 g0 = new C3315cQ1(1, 17);
    public static final C3315cQ1 h0 = new C3315cQ1(1, 18);
    public static final C3315cQ1 i0 = new C3315cQ1(1, 19);
    public static final C3315cQ1 j0 = new C3315cQ1(1, 20);
    public static final C3315cQ1 k0 = new C3315cQ1(1, 21);
    public static final C3315cQ1 l0 = new C3315cQ1(1, 22);
    public static final C3315cQ1 m0 = new C3315cQ1(1, 23);
    public static final C3315cQ1 n0 = new C3315cQ1(1, 24);
    public static final C3315cQ1 o0 = new C3315cQ1(1, 25);
    public static final C3315cQ1 p0 = new C3315cQ1(1, 26);
    public static final C3315cQ1 q0 = new C3315cQ1(1, 27);
    public static final C3315cQ1 r0 = new C3315cQ1(1, 28);
    public static final C3315cQ1 s0 = new C3315cQ1(1, 29);
    public final /* synthetic */ int O;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3315cQ1(int i, int i2) {
        super(i);
        this.O = i2;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        Integer num = null;
        C3315cQ1 c3315cQ1 = g0;
        switch (this.O) {
            case 0:
                return new C3816eQ1(((Number) obj).intValue());
            case 1:
                return Boolean.valueOf(!AbstractC5333kT2.j(((OA1) obj).i, 2));
            case 2:
                C4919ip1 c4919ip1 = (C4919ip1) obj;
                return c4919ip1.a + ":" + c4919ip1.b + ":" + c4919ip1.c + ":" + c4919ip1.d + ":" + c4919ip1.e;
            case 3:
                return String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(((Number) obj).byteValue())}, 1));
            case 4:
                C6574pR1 c6574pR1 = (C6574pR1) obj;
                StringBuilder g = AbstractC8232w42.g("(?<![A-Za-z0-9_])", Pattern.quote(c6574pR1.a), "[");
                g.append(c6574pR1.c);
                g.append("]{");
                return AbstractC5894mj.m(g, c6574pR1.b, ",}");
            case 5:
                C3577dT0 c3577dT0 = (C3577dT0) obj;
                List list = C6824qR1.a;
                String group = c3577dT0.a.group();
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : C6824qR1.a) {
                    if (AbstractC2396Xa2.u(group, ((C6574pR1) obj2).a, false)) {
                        arrayList.add(obj2);
                    }
                }
                Iterator it = arrayList.iterator();
                if (it.hasNext()) {
                    num = Integer.valueOf(((C6574pR1) it.next()).a.length());
                    while (it.hasNext()) {
                        Integer valueOf = Integer.valueOf(((C6574pR1) it.next()).a.length());
                        if (num.compareTo(valueOf) < 0) {
                            num = valueOf;
                        }
                    }
                }
                return new C6074nR1(c3577dT0.b().N + (num != null ? num.intValue() : 0), "••••••••", c3577dT0.b().O + 1);
            case 6:
                return XT1.m(new C0893Io2(C6534pH1.c(C6824qR1.b, (String) obj), U));
            case 7:
                C3577dT0 c3577dT02 = (C3577dT0) obj;
                return new C6074nR1(c3577dT02.b().N + 3, "••••••••", c3577dT02.b().O + 1);
            case 8:
                return XT1.m(new C0893Io2(C6534pH1.c(C6824qR1.c, (String) obj), W));
            case 9:
                return XT1.m(XT1.j(C6534pH1.c(C6824qR1.d, (String) obj), new C7981v41(c3315cQ1)));
            case 10:
                return XT1.m(XT1.j(C6534pH1.c(C6824qR1.e, (String) obj), new C7981v41(c3315cQ1)));
            case 11:
                return XT1.m(XT1.j(C6534pH1.c(C6824qR1.f, (String) obj), new C7981v41(c3315cQ1)));
            case 12:
                return Boolean.valueOf(!C6824qR1.b((String) obj));
            case TYPE_UINT32_VALUE:
                List list2 = C6824qR1.a;
                return XT1.m(XT1.j(C6534pH1.c(C6824qR1.g, (String) obj), new C7981v41(b0)));
            case TYPE_ENUM_VALUE:
                return C6824qR1.a(C6824qR1.h, (String) obj);
            case 15:
                return C6824qR1.a(C6824qR1.i, (String) obj);
            case 16:
                return C6824qR1.a(C6824qR1.j, (String) obj);
            case TYPE_SINT32_VALUE:
                return Boolean.TRUE;
            case TYPE_SINT64_VALUE:
                C3577dT0 c3577dT03 = (C3577dT0) obj;
                C8576xS0 e = c3577dT03.c.e(2);
                if (e == null) {
                    return null;
                }
                List list3 = C6824qR1.a;
                if (!C6824qR1.c((String) ((C3076bT0) c3577dT03.a()).get(1)) || C6824qR1.b(e.a)) {
                    return null;
                }
                C9204zy0 c9204zy0 = e.b;
                return new C6074nR1(c9204zy0.N, "••••••••", c9204zy0.O + 1);
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                WA0[] wa0Arr = AbstractC9081zT1.a;
                AT1 at1 = C8581xT1.e;
                C0589Fq2 c0589Fq2 = C0589Fq2.a;
                ((C6332oT1) obj).f(at1, c0589Fq2);
                return c0589Fq2;
            case 20:
                long j = ((C7891ui1) obj).a;
                return HO2.f(j) ? new C7119rd(C7891ui1.e(j), C7891ui1.f(j)) : AbstractC7577tS1.a;
            case 21:
                C7119rd c7119rd = (C7119rd) obj;
                return new C7891ui1(HO2.a(c7119rd.a, c7119rd.b));
            case 22:
                return new DS1(((Number) obj).longValue());
            case 23:
                YI0 yi0 = (YI0) obj;
                int i = yi0.b;
                return AbstractC5894mj.n(new StringBuilder(), yi0.a, " (", i != -1 ? i != 0 ? AbstractC4244g8.j("HTTP ", i) : "no response" : "private/local address - check nahi kiya", ")");
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                YI0 yi02 = (YI0) obj;
                int i2 = yi02.b;
                return AbstractC5894mj.n(new StringBuilder(), yi02.a, " (", i2 != -1 ? i2 != 0 ? AbstractC4244g8.j("HTTP ", i2) : "no response" : "private/local address - check nahi kiya", ")");
            case 25:
                return ((VT1) obj).iterator();
            case 26:
            case 27:
                return obj;
            case 28:
                return Boolean.valueOf(obj == null);
            default:
                return (CharSequence) ((C1727Qp1) obj).N;
        }
    }
}
