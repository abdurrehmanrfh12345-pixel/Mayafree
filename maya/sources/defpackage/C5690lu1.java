package defpackage;

import android.view.accessibility.AccessibilityNodeInfo;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import org.json.JSONArray;

/* renamed from: lu1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5690lu1 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public static final C5690lu1 P = new C5690lu1(1, 0);
    public static final C5690lu1 Q = new C5690lu1(1, 1);
    public static final C5690lu1 R = new C5690lu1(1, 2);
    public static final C5690lu1 S = new C5690lu1(1, 3);
    public static final C5690lu1 T = new C5690lu1(1, 4);
    public static final C5690lu1 U = new C5690lu1(1, 5);
    public static final C5690lu1 V = new C5690lu1(1, 6);
    public static final C5690lu1 W = new C5690lu1(1, 7);
    public static final C5690lu1 X = new C5690lu1(1, 8);
    public static final C5690lu1 Y = new C5690lu1(1, 9);
    public static final C5690lu1 Z = new C5690lu1(1, 10);
    public static final C5690lu1 a0 = new C5690lu1(1, 11);
    public static final C5690lu1 b0 = new C5690lu1(1, 12);
    public static final C5690lu1 c0 = new C5690lu1(1, 13);
    public static final C5690lu1 d0 = new C5690lu1(1, 14);
    public static final C5690lu1 e0 = new C5690lu1(1, 15);
    public static final C5690lu1 f0 = new C5690lu1(1, 16);
    public static final C5690lu1 g0 = new C5690lu1(1, 17);
    public static final C5690lu1 h0 = new C5690lu1(1, 18);
    public static final C5690lu1 i0 = new C5690lu1(1, 19);
    public static final C5690lu1 j0 = new C5690lu1(1, 20);
    public static final C5690lu1 k0 = new C5690lu1(1, 21);
    public static final C5690lu1 l0 = new C5690lu1(1, 22);
    public static final C5690lu1 m0 = new C5690lu1(1, 23);
    public static final C5690lu1 n0 = new C5690lu1(1, 24);
    public static final C5690lu1 o0 = new C5690lu1(1, 25);
    public static final C5690lu1 p0 = new C5690lu1(1, 26);
    public static final C5690lu1 q0 = new C5690lu1(1, 27);
    public static final C5690lu1 r0 = new C5690lu1(1, 28);
    public static final C5690lu1 s0 = new C5690lu1(1, 29);
    public final /* synthetic */ int O;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C5690lu1(int i, int i2) {
        super(i);
        this.O = i2;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        r6 = false;
        boolean z = false;
        switch (this.O) {
            case 0:
                C3067bR c3067bR = (C3067bR) obj;
                StringBuilder sb = new StringBuilder();
                sb.append(c3067bR.a);
                sb.append(" (");
                return AbstractC6454oy.g(sb, c3067bR.b, ")");
            case 1:
                return ((C9127zf) obj).b;
            case 2:
                return ((C9127zf) obj).b;
            case 3:
                C1020Ju1 c1020Ju1 = (C1020Ju1) obj;
                C1227Lu1 c1227Lu1 = c1020Ju1.a;
                String str = c1227Lu1.b;
                List list = c1020Ju1.b;
                int size = list.size();
                String str2 = list.size() == 1 ? "" : "s";
                StringBuilder sb2 = new StringBuilder();
                sb2.append(str);
                sb2.append(" ko ");
                sb2.append(size);
                sb2.append(" photo");
                sb2.append(str2);
                sb2.append(" (WhatsApp: '");
                return AbstractC6454oy.g(sb2, c1227Lu1.c, "')");
            case 4:
                return ((C0916Iu1) obj).b;
            case 5:
                C1020Ju1 c1020Ju12 = (C1020Ju1) obj;
                return AbstractC3830eU.j(c1020Ju12.a.c, "=", SK.R(c1020Ju12.b, "|", null, null, T, 30));
            case 6:
                C1020Ju1 c1020Ju13 = (C1020Ju1) obj;
                return AbstractC4244g8.k(c1020Ju13.a.b, c1020Ju13.b.size(), " ko ");
            case 7:
                return new C2430Xj0(AbstractC2851aZ2.a(3));
            case 8:
                return ((AccessibilityNodeInfo) obj).getParent();
            case 9:
                return c0589Fq2;
            case 10:
                int intValue = ((Number) obj).intValue();
                List list2 = C2954az1.a;
                return C2954az1.p("play.stats", intValue, new C1727Qp1[0]);
            case 11:
                return Long.valueOf(((LY) obj).d);
            case 12:
                return Long.valueOf(((LY) obj).e);
            case TYPE_UINT32_VALUE:
                new JSONArray((String) obj);
                return Boolean.TRUE;
            case TYPE_ENUM_VALUE:
                KX2.d(KE.b, null, 0, new C8269wE(((Number) obj).intValue(), null), 3);
                return c0589Fq2;
            case 15:
                return Boolean.valueOf(JS2.a((String) obj) != null);
            case 16:
                C0623Fz0 c0623Fz0 = (C0623Fz0) obj;
                return XX2.b(c0623Fz0.d.b, c0623Fz0.e);
            case TYPE_SINT32_VALUE:
                C0623Fz0 c0623Fz02 = (C0623Fz0) obj;
                return XX2.b(c0623Fz02.d.b, c0623Fz02.e);
            case TYPE_SINT64_VALUE:
                return ((C4628hf0) obj).b;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                C4628hf0 c4628hf0 = (C4628hf0) obj;
                String str3 = c4628hf0.b;
                return AbstractC2396Xa2.p(str3) ? c4628hf0.a : str3;
            case 20:
                C0623Fz0 c0623Fz03 = (C0623Fz0) obj;
                return XX2.b(c0623Fz03.d.b, c0623Fz03.e);
            case 21:
                return String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(((Number) obj).byteValue())}, 1));
            case 22:
                YA1 ya1 = (YA1) obj;
                if (ya1.isAttachedToWindow()) {
                    ya1.n();
                }
                return c0589Fq2;
            case 23:
                return H30.N;
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                if (((C8763yC1) obj).a() != 1 && (!r10.d.isEmpty())) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 25:
                C2762aD1 c2762aD1 = (C2762aD1) obj;
                String str4 = c2762aD1.b;
                String concat = str4 != null ? "at ".concat(str4) : null;
                String str5 = c2762aD1.c;
                return SK.R(AbstractC6140ni.v(new String[]{c2762aD1.a, concat, str5 != null ? AbstractC1815Rl1.g("(", str5, ")") : null}), " ", null, null, null, 62);
            case 26:
                String str6 = (String) obj;
                if (str6.length() <= 1) {
                    return str6;
                }
                for (int i = 0; i < str6.length(); i++) {
                    char charAt = str6.charAt(i);
                    if (Character.isLetter(charAt) && !Character.isUpperCase(charAt)) {
                        return str6;
                    }
                }
                Locale locale = Locale.ROOT;
                String lowerCase = str6.toLowerCase(locale);
                if (lowerCase.length() <= 0) {
                    return lowerCase;
                }
                return ((Object) String.valueOf(lowerCase.charAt(0)).toUpperCase(locale)) + lowerCase.substring(1);
            case 27:
                return c0589Fq2;
            case 28:
                C5768mD1 c5768mD1 = C5768mD1.d;
                WA0[] wa0Arr = AbstractC9081zT1.a;
                AT1 at1 = C8581xT1.c;
                WA0 wa0 = AbstractC9081zT1.a[1];
                at1.a((C6332oT1) obj, c5768mD1);
                return c0589Fq2;
            default:
                int intValue2 = ((Number) obj).intValue();
                int i2 = intValue2 & 7;
                int i3 = intValue2 >> 3;
                return Integer.valueOf(((12 - (YD1.a(intValue2) * 5)) + ((i2 == i3 || i2 + i3 == 7) ? 6 : 0)) - (i3 == 0 ? 6 : 0));
        }
    }
}
