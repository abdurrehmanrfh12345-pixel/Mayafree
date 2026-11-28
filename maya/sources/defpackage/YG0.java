package defpackage;

import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.json.JSONArray;

/* loaded from: classes.dex */
public final class YG0 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public static final YG0 P = new YG0(1, 0);
    public static final YG0 Q = new YG0(1, 1);
    public static final YG0 R = new YG0(1, 2);
    public static final YG0 S = new YG0(1, 3);
    public static final YG0 T = new YG0(1, 4);
    public static final YG0 U = new YG0(1, 5);
    public static final YG0 V = new YG0(1, 6);
    public static final YG0 W = new YG0(1, 7);
    public static final YG0 X = new YG0(1, 8);
    public static final YG0 Y = new YG0(1, 9);
    public static final YG0 Z = new YG0(1, 10);
    public static final YG0 a0 = new YG0(1, 11);
    public static final YG0 b0 = new YG0(1, 12);
    public static final YG0 c0 = new YG0(1, 13);
    public static final YG0 d0 = new YG0(1, 14);
    public static final YG0 e0 = new YG0(1, 15);
    public static final YG0 f0 = new YG0(1, 16);
    public static final YG0 g0 = new YG0(1, 17);
    public static final YG0 h0 = new YG0(1, 18);
    public static final YG0 i0 = new YG0(1, 19);
    public static final YG0 j0 = new YG0(1, 20);
    public static final YG0 k0 = new YG0(1, 21);
    public static final YG0 l0 = new YG0(1, 22);
    public static final YG0 m0 = new YG0(1, 23);
    public static final YG0 n0 = new YG0(1, 24);
    public static final YG0 o0 = new YG0(1, 25);
    public static final YG0 p0 = new YG0(1, 26);
    public static final YG0 q0 = new YG0(1, 27);
    public static final YG0 r0 = new YG0(1, 28);
    public static final YG0 s0 = new YG0(1, 29);
    public final /* synthetic */ int O;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ YG0(int i, int i2) {
        super(i);
        this.O = i2;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        switch (this.O) {
            case 0:
                return String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(((Number) obj).byteValue())}, 1));
            case 1:
                return C0589Fq2.a;
            case 2:
                return C0589Fq2.a;
            case 3:
                int i = ((C2374Wv0) obj).a;
                return C0589Fq2.a;
            case 4:
                RL1 rl1 = (RL1) obj;
                String str = rl1.b;
                return AbstractC2396Xa2.p(str) ? rl1.a : str;
            case 5:
                return Boolean.TRUE;
            case 6:
                return Integer.valueOf(((C4628hf0) obj).c.ordinal());
            case 7:
                return ((C4628hf0) obj).b.toLowerCase(Locale.ROOT);
            case 8:
                return Boolean.valueOf(AbstractC2396Xa2.u(AbstractC1564Pa2.w0((String) obj).toString(), "Location:", false));
            case 9:
                C9193zv1 c9193zv1 = (C9193zv1) obj;
                if (c9193zv1.C()) {
                    c9193zv1.O.x0(c9193zv1);
                }
                return C0589Fq2.a;
            case 10:
                ((Number) obj).intValue();
                return C0589Fq2.a;
            case 11:
                KX2.d(KN0.b, null, 0, new C8556xN0(((Number) obj).intValue(), null), 3);
                return C0589Fq2.a;
            case 12:
                return Boolean.valueOf(AbstractC4465h03.b((String) obj) != null);
            case TYPE_UINT32_VALUE:
                new JSONArray((String) obj);
                return Boolean.TRUE;
            case TYPE_ENUM_VALUE:
                ((Number) obj).longValue();
                return C0589Fq2.a;
            case 15:
                return C0589Fq2.a;
            case 16:
                C1727Qp1 c1727Qp1 = (C1727Qp1) obj;
                String str2 = (String) c1727Qp1.N;
                C0272Cp1 c0272Cp1 = (C0272Cp1) c1727Qp1.O;
                String str3 = c0272Cp1.a;
                String R2 = SK.R(c0272Cp1.j, " | ", null, null, null, 62);
                String R3 = SK.R(SK.l0(c0272Cp1.k, 14), " | ", null, null, null, 62);
                String p02 = AbstractC1564Pa2.p0(1200, c0272Cp1.t);
                StringBuilder o = AbstractC8195vw.o("SITE: ", str2, "\nTITLE: ", str3, "\nDESCRIPTION: ");
                AbstractC3637di0.o(o, c0272Cp1.b, "\nH1: ", R2, "\nH2: ");
                return AbstractC5894mj.k(R3, "\nTEXT: ", p02, o);
            case TYPE_SINT32_VALUE:
                Map.Entry entry = (Map.Entry) obj;
                return AbstractC3830eU.j(((DC0) entry.getKey()).name(), ": ", SK.R(SK.l0((List) entry.getValue(), 20), "; ", null, null, null, 62));
            case TYPE_SINT64_VALUE:
                Map.Entry entry2 = (Map.Entry) obj;
                return AbstractC2628Zg2.l(((DC0) entry2.getKey()).name().toLowerCase(Locale.ROOT), ": ", SK.R(SK.l0((List) entry2.getValue(), 3), ", ", null, null, null, 62), ".");
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                String str4 = (String) obj;
                return AbstractC2396Xa2.u(str4, "# ", false) ? "## ".concat(AbstractC1564Pa2.X("# ", str4)) : str4;
            case 20:
                C3358cb0 c3358cb0 = (C3358cb0) obj;
                return AbstractC5894mj.k(c3358cb0.b, ": ", AbstractC1564Pa2.p0(110, c3358cb0.c), new StringBuilder());
            case 21:
                VQ1 vq1 = (VQ1) obj;
                String p03 = AbstractC1564Pa2.p0(220, vq1.c);
                StringBuilder sb = new StringBuilder("- ");
                AbstractC3637di0.o(sb, vq1.a, " | ", p03, " | ");
                sb.append(vq1.b);
                return sb.toString();
            case 22:
                return ((C4168fp2) obj).c;
            case 23:
                C6384og1 c6384og1 = (C6384og1) obj;
                String str5 = c6384og1.b;
                return AbstractC6454oy.g(new StringBuilder("- "), c6384og1.a, AbstractC2396Xa2.p(str5) ^ true ? AbstractC1815Rl1.g(" (", str5, ")") : "");
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                C5377ke2 c5377ke2 = (C5377ke2) obj;
                StringBuilder sb2 = new StringBuilder();
                sb2.append(c5377ke2.a);
                sb2.append(" — ");
                sb2.append(c5377ke2.b);
                sb2.append(" (");
                return AbstractC6454oy.g(sb2, c5377ke2.c, ")");
            case 25:
                return ((VF0) obj).c;
            case 26:
                return ((C4168fp2) obj).c;
            case 27:
                String str6 = (String) obj;
                return AbstractC2396Xa2.u(str6, "- ", false) ? str6 : "- ".concat(str6);
            case 28:
                Map.Entry entry3 = (Map.Entry) obj;
                return entry3.getValue() + " " + entry3.getKey();
            default:
                return ((AbstractC4232g5) obj).a();
        }
    }
}
