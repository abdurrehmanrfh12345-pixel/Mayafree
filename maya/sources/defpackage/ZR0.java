package defpackage;

import android.view.accessibility.AccessibilityNodeInfo;
import com.getmaya.android.core.MayaForegroundService;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;

/* loaded from: classes.dex */
public final class ZR0 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public static final ZR0 P = new ZR0(1, 0);
    public static final ZR0 Q = new ZR0(1, 1);
    public static final ZR0 R = new ZR0(1, 2);
    public static final ZR0 S = new ZR0(1, 3);
    public static final ZR0 T = new ZR0(1, 4);
    public static final ZR0 U = new ZR0(1, 5);
    public static final ZR0 V = new ZR0(1, 6);
    public static final ZR0 W = new ZR0(1, 7);
    public static final ZR0 X = new ZR0(1, 8);
    public static final ZR0 Y = new ZR0(1, 9);
    public static final ZR0 Z = new ZR0(1, 10);
    public static final ZR0 a0 = new ZR0(1, 11);
    public static final ZR0 b0 = new ZR0(1, 12);
    public static final ZR0 c0 = new ZR0(1, 13);
    public static final ZR0 d0 = new ZR0(1, 14);
    public static final ZR0 e0 = new ZR0(1, 15);
    public static final ZR0 f0 = new ZR0(1, 16);
    public static final ZR0 g0 = new ZR0(1, 17);
    public static final ZR0 h0 = new ZR0(1, 18);
    public static final ZR0 i0 = new ZR0(1, 19);
    public static final ZR0 j0 = new ZR0(1, 20);
    public static final ZR0 k0 = new ZR0(1, 21);
    public static final ZR0 l0 = new ZR0(1, 22);
    public static final ZR0 m0 = new ZR0(1, 23);
    public static final ZR0 n0 = new ZR0(1, 24);
    public static final ZR0 o0 = new ZR0(1, 25);
    public static final ZR0 p0 = new ZR0(1, 26);
    public static final ZR0 q0 = new ZR0(1, 27);
    public static final ZR0 r0 = new ZR0(1, 28);
    public static final ZR0 s0 = new ZR0(1, 29);
    public final /* synthetic */ int O;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ZR0(int i, int i2) {
        super(i);
        this.O = i2;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        switch (this.O) {
            case 0:
                C7571tR c7571tR = (C7571tR) obj;
                return AbstractC2628Zg2.l(c7571tR.b(), " (", c7571tR.n.O, ")");
            case 1:
                return " ".concat((String) obj);
            case 2:
                return " ".concat((String) obj);
            case 3:
                return ((C8683xt) obj).b;
            case 4:
                RL1 rl1 = (RL1) obj;
                String str = rl1.b;
                return AbstractC2396Xa2.p(str) ? rl1.a : str;
            case 5:
                AccessibilityNodeInfo accessibilityNodeInfo = (AccessibilityNodeInfo) obj;
                return Boolean.valueOf(accessibilityNodeInfo.isClickable() || accessibilityNodeInfo.isLongClickable() || accessibilityNodeInfo.isEditable());
            case 6:
                return Boolean.valueOf(((AccessibilityNodeInfo) obj).isEditable());
            case 7:
                return Boolean.valueOf(((AccessibilityNodeInfo) obj).isScrollable());
            case 8:
                ((C6630pf1) obj).b = true;
                return C0589Fq2.a;
            case 9:
                return C0589Fq2.a;
            case 10:
                C6630pf1 c6630pf1 = (C6630pf1) obj;
                c6630pf1.a("play_match/{game}");
                c6630pf1.c = -1;
                c6630pf1.e = true;
                c6630pf1.f = false;
                c6630pf1.b = true;
                return C0589Fq2.a;
            case 11:
                C0030Ah.N.h((String) obj);
                return C0589Fq2.a;
            case 12:
                return "• " + ((O71) obj).b;
            case TYPE_UINT32_VALUE:
                ((C6630pf1) obj).b = true;
                return C0589Fq2.a;
            case TYPE_ENUM_VALUE:
                ((C6630pf1) obj).b = true;
                return C0589Fq2.a;
            case 15:
                return String.format(Locale.ROOT, "%02x", Arrays.copyOf(new Object[]{Integer.valueOf(((Number) obj).byteValue() & 255)}, 1));
            case 16:
                C6363ob0 c6363ob0 = (C6363ob0) obj;
                C7013rC1 c7013rC1 = c6363ob0.a;
                String str2 = c7013rC1.b;
                String str3 = c7013rC1.d ? "upar" : "neeche";
                double d = c7013rC1.e;
                String str4 = "?";
                String format = (Double.isNaN(d) || Double.isInfinite(d)) ? "?" : String.format(Locale.US, "%.2f", Arrays.copyOf(new Object[]{Double.valueOf(d)}, 1));
                double d2 = c6363ob0.b;
                if (!Double.isNaN(d2) && !Double.isInfinite(d2)) {
                    str4 = String.format(Locale.US, "%.2f", Arrays.copyOf(new Object[]{Double.valueOf(d2)}, 1));
                }
                String str5 = c7013rC1.f;
                return AbstractC5894mj.n(AbstractC8232w42.h(str2, " ", str3, " nikal gaya — ", format), " ka level, abhi ", str4, " pe hai", AbstractC2396Xa2.p(str5) ^ true ? AbstractC1815Rl1.g(" (note: ", str5, ")") : "");
            case TYPE_SINT32_VALUE:
                return ((EX) obj).a.N;
            case TYPE_SINT64_VALUE:
                return ((W82) obj).a;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                return ((C8610xa2) obj).b;
            case 20:
                C8610xa2 c8610xa2 = (C8610xa2) obj;
                return AbstractC5894mj.n(new StringBuilder(), c8610xa2.b, " (", PP2.h(c8610xa2.c), ")");
            case 21:
                return ((C8610xa2) obj).b;
            case 22:
                return ((QO0) obj).b;
            case 23:
                return ((QO0) obj).b;
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                return q13.H(600, (String) obj);
            case 25:
                C6252o91 c6252o91 = (C6252o91) obj;
                String str6 = c6252o91.b ? "WhatsApp Business" : "WhatsApp";
                List list = c6252o91.c;
                String i = list.size() > 1 ? AbstractC5894mj.i(" (", list.size(), " message)") : "";
                String H = q13.H(80, c6252o91.a);
                String R2 = SK.R(c6252o91.c, " / ", null, null, n0, 30);
                StringBuilder h = AbstractC8232w42.h(str6, " pe ", H, i, ": ");
                h.append(R2);
                return h.toString();
            case 26:
                return AbstractC6454oy.g(new StringBuilder("'"), ((C6252o91) obj).a, "'");
            case 27:
                MayaForegroundService.p6.i((T5) obj);
                return C0589Fq2.a;
            case 28:
                MayaForegroundService.p6.i((T5) obj);
                return C0589Fq2.a;
            default:
                return q13.H(160, (String) obj);
        }
    }
}
