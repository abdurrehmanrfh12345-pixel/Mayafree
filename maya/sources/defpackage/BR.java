package defpackage;

import com.getmaya.android.automation.MayaAccessibilityService;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.util.Locale;

/* loaded from: classes.dex */
public final class BR extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public static final BR P = new BR(1, 0);
    public static final BR Q = new BR(1, 1);
    public static final BR R = new BR(1, 2);
    public static final BR S = new BR(1, 3);
    public static final BR T = new BR(1, 4);
    public static final BR U = new BR(1, 5);
    public static final BR V = new BR(1, 6);
    public static final BR W = new BR(1, 7);
    public static final BR X = new BR(1, 8);
    public static final BR Y = new BR(1, 9);
    public static final BR Z = new BR(1, 10);
    public static final BR a0 = new BR(1, 11);
    public static final BR b0 = new BR(1, 12);
    public static final BR c0 = new BR(1, 13);
    public static final BR d0 = new BR(1, 14);
    public static final BR e0 = new BR(1, 15);
    public static final BR f0 = new BR(1, 16);
    public static final BR g0 = new BR(1, 17);
    public static final BR h0 = new BR(1, 18);
    public static final BR i0 = new BR(1, 19);
    public static final BR j0 = new BR(1, 20);
    public static final BR k0 = new BR(1, 21);
    public static final BR l0 = new BR(1, 22);
    public static final BR m0 = new BR(1, 23);
    public static final BR n0 = new BR(1, 24);
    public static final BR o0 = new BR(1, 25);
    public static final BR p0 = new BR(1, 26);
    public static final BR q0 = new BR(1, 27);
    public static final BR r0 = new BR(1, 28);
    public static final BR s0 = new BR(1, 29);
    public final /* synthetic */ int O;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ BR(int i, int i2) {
        super(i);
        this.O = i2;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        switch (this.O) {
            case 0:
                return Long.valueOf(((C7571tR) obj).a);
            case 1:
                return ((C7571tR) obj).b();
            case 2:
                return AbstractC1564Pa2.p0(60, (String) obj);
            case 3:
                HS hs = (HS) obj;
                return (hs.a ? "User: " : "Maya: ").concat(AbstractC1564Pa2.s0(hs.b).toString().replace('\n', ' '));
            case 4:
                return AbstractC1815Rl1.g("\"", (String) obj, "\"");
            case 5:
                return c0589Fq2;
            case 6:
                float[] fArr = ((C4329gT0) obj).a;
                return c0589Fq2;
            case 7:
                float[] fArr2 = ((C4329gT0) obj).a;
                return c0589Fq2;
            case 8:
                C3577dT0 c3577dT0 = (C3577dT0) obj;
                Integer valueOf = Integer.valueOf(c3577dT0.b().N);
                C6534pH1 c6534pH1 = AbstractC5588lV.a;
                return new C1727Qp1(valueOf, AbstractC5588lV.a((String) ((C3076bT0) c3577dT0.a()).get(1)));
            case 9:
                return Boolean.valueOf(((MayaAccessibilityService) obj).performGlobalAction(2));
            case 10:
                return Boolean.valueOf(((MayaAccessibilityService) obj).performGlobalAction(1));
            case 11:
                return Boolean.valueOf(((MayaAccessibilityService) obj).performGlobalAction(3));
            case 12:
                C2177Uy c2177Uy = ((RO1) obj).a;
                String c = c2177Uy.c();
                C1937Sq c1937Sq = c2177Uy.e;
                return AbstractC5894mj.m(AbstractC5894mj.q("\"", c1937Sq.d(), c, "\" at (", ", "), c1937Sq.e(), ")");
            case TYPE_UINT32_VALUE:
                return AbstractC1815Rl1.g("\"", (String) obj, "\"");
            case TYPE_ENUM_VALUE:
                return Boolean.valueOf(AbstractC5543lJ2.a(obj));
            case 15:
                C3577dT0 c3577dT02 = (C3577dT0) obj;
                return c3577dT02.a().get(1) + " " + c3577dT02.a().get(2) + " XXXX" + c3577dT02.a().get(4);
            case 16:
                return "XXXX XXXX XXXX " + ((C3577dT0) obj).a().get(1);
            case TYPE_SINT32_VALUE:
                return "XXXX XXXX " + ((C3577dT0) obj).a().get(3);
            case TYPE_SINT64_VALUE:
                C3577dT0 c3577dT03 = (C3577dT0) obj;
                return "XXXXX" + AbstractC1564Pa2.U(AbstractC1564Pa2.q0(2, (String) c3577dT03.a().get(2)), 4, 'X') + c3577dT03.a().get(3);
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                String str = (String) obj;
                if (AbstractC2396Xa2.u(str, "ppt/slides/slide", false) && AbstractC2396Xa2.m(str, ".xml", false)) {
                    r6 = true;
                }
                return Boolean.valueOf(r6);
            case 20:
                String str2 = (String) obj;
                return Boolean.valueOf(str2.equals("xl/sharedStrings.xml") || AbstractC2396Xa2.u(str2, "xl/worksheets/", false));
            case 21:
                String X2 = AbstractC1564Pa2.X("# ", AbstractC1564Pa2.X("## ", AbstractC1564Pa2.X("- ", (String) obj)));
                if (X2.length() > 80) {
                    X2 = AbstractC5894mj.j(AbstractC1564Pa2.u0(AbstractC1564Pa2.p0(77, X2)).toString(), "...");
                }
                return AbstractC1815Rl1.g("'", X2, "'");
            case 22:
                return AbstractC1564Pa2.s0((String) obj).toString();
            case 23:
                return QJ2.d(QJ2.f((String) obj));
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                return (CharSequence) ((C1727Qp1) obj).O;
            case 25:
                return (CharSequence) ((C1727Qp1) obj).O;
            case 26:
                return "• ".concat((String) obj);
            case 27:
                return SN2.a();
            case 28:
                String str3 = (String) obj;
                StringBuilder sb = new StringBuilder(str3.length());
                String lowerCase = AbstractC1564Pa2.s0(str3).toString().toLowerCase(Locale.ROOT);
                int length = lowerCase.length();
                boolean z = true;
                for (int i = 0; i < length; i++) {
                    char charAt = lowerCase.charAt(i);
                    if (Character.isLetterOrDigit(charAt)) {
                        sb.append(charAt);
                        z = false;
                    } else if (!z) {
                        sb.append(' ');
                        z = true;
                    }
                }
                return AbstractC4244g8.l(sb);
            default:
                return Boolean.TRUE;
        }
    }
}
