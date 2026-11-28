package defpackage;

import android.view.accessibility.AccessibilityNodeInfo;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.io.File;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* loaded from: classes.dex */
public final class P31 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public static final P31 P = new P31(1, 0);
    public static final P31 Q = new P31(1, 1);
    public static final P31 R = new P31(1, 2);
    public static final P31 S = new P31(1, 3);
    public static final P31 T = new P31(1, 4);
    public static final P31 U = new P31(1, 5);
    public static final P31 V = new P31(1, 6);
    public static final P31 W = new P31(1, 7);
    public static final P31 X = new P31(1, 8);
    public static final P31 Y = new P31(1, 9);
    public static final P31 Z = new P31(1, 10);
    public static final P31 a0 = new P31(1, 11);
    public static final P31 b0 = new P31(1, 12);
    public static final P31 c0 = new P31(1, 13);
    public static final P31 d0 = new P31(1, 14);
    public static final P31 e0 = new P31(1, 15);
    public static final P31 f0 = new P31(1, 16);
    public static final P31 g0 = new P31(1, 17);
    public static final P31 h0 = new P31(1, 18);
    public static final P31 i0 = new P31(1, 19);
    public static final P31 j0 = new P31(1, 20);
    public static final P31 k0 = new P31(1, 21);
    public static final P31 l0 = new P31(1, 22);
    public static final P31 m0 = new P31(1, 23);
    public static final P31 n0 = new P31(1, 24);
    public static final P31 o0 = new P31(1, 25);
    public static final P31 p0 = new P31(1, 26);
    public static final P31 q0 = new P31(1, 27);
    public static final P31 r0 = new P31(1, 28);
    public static final P31 s0 = new P31(1, 29);
    public final /* synthetic */ int O;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ P31(int i, int i2) {
        super(i);
        this.O = i2;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        String str;
        String b;
        String obj2;
        boolean z = false;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        switch (this.O) {
            case 0:
                return AbstractC5894mj.s("\n\n", AbstractC1564Pa2.s0((String) obj).toString());
            case 1:
                W5.c((String) obj);
                return c0589Fq2;
            case 2:
                W5.c((String) obj);
                return c0589Fq2;
            case 3:
                W5.c((String) obj);
                return c0589Fq2;
            case 4:
                String str2 = (String) obj;
                String F = AbstractC2442Xm0.e.F(System.currentTimeMillis(), str2, true);
                if (F != null) {
                    C6909qm2 c6909qm2 = C6909qm2.a;
                    str = C6909qm2.c("heardSoundsNote", new C1727Qp1("sounds", F));
                } else {
                    str = null;
                }
                String a = AbstractC1775Rb1.a.a(F, str2, true, S);
                C4138fi0 a2 = C2885ai0.a(AbstractC4389gi0.b, F, str2, true, 1, R);
                if (a2 != null && a2.b) {
                    a = null;
                }
                String R2 = SK.R(AbstractC6140ni.v(new String[]{str, a, a2 != null ? a2.a : null}), "\n\n", null, null, null, 62);
                if (R2.length() == 0) {
                    return null;
                }
                return R2;
            case 5:
                W5.c((String) obj);
                return c0589Fq2;
            case 6:
                return AbstractC5749m82.e((String) obj);
            case 7:
                W5.c((String) obj);
                return c0589Fq2;
            case 8:
                W5.c((String) obj);
                return c0589Fq2;
            case 9:
                W5.c((String) obj);
                return c0589Fq2;
            case 10:
                File file = W5.a;
                W5.c("TOOLTEXT fault ".concat(((Throwable) obj).getClass().getSimpleName()));
                return c0589Fq2;
            case 11:
                W5.c((String) obj);
                return c0589Fq2;
            case 12:
                C2981b51 c2981b51 = (C2981b51) obj;
                String str3 = (String) SK.M(SK.F(c2981b51.b, 1));
                String str4 = c2981b51.a;
                if (str3 == null) {
                    return str4;
                }
                String l = !TX2.b(AbstractC6236o51.c(str3), AbstractC6236o51.c(str4)) ? AbstractC2628Zg2.l(str4, " (", str3, ")") : str4;
                return l != null ? l : str4;
            case TYPE_UINT32_VALUE:
                return ((C4234g51) obj).b;
            case TYPE_ENUM_VALUE:
                return ((C3231c51) obj).b;
            case 15:
                return ((C7935ut1) obj).b;
            case 16:
                return ((C4234g51) obj).a;
            case TYPE_SINT32_VALUE:
                return ((C2981b51) obj).a;
            case TYPE_SINT64_VALUE:
                C2981b51 c2981b512 = (C2981b51) obj;
                List list = c2981b512.b;
                return (CharSequence) (1 <= TK.l(list) ? list.get(1) : c2981b512.a);
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                return ((C4234g51) obj).a;
            case 20:
                return (String) ((C3577dT0) obj).a().get(1);
            case 21:
                return (String) ((C3577dT0) obj).a().get(1);
            case 22:
                E51 e51 = (E51) obj;
                int i = e51.a;
                StringBuilder i2 = AbstractC1815Rl1.i(i == 1 ? "1 mahine ka" : AbstractC8195vw.f(i, " mahine ka"), " ₹");
                i2.append(e51.b);
                return i2.toString();
            case 23:
                AccessibilityNodeInfo accessibilityNodeInfo = (AccessibilityNodeInfo) obj;
                Set set = U2.a;
                String viewIdResourceName = accessibilityNodeInfo.getViewIdResourceName();
                if (viewIdResourceName != null && (obj2 = AbstractC1564Pa2.s0(viewIdResourceName).toString()) != null) {
                    String lowerCase = obj2.toLowerCase(Locale.ROOT);
                    if (lowerCase.length() != 0) {
                        List d02 = AbstractC1564Pa2.d0(AbstractC1564Pa2.j0(lowerCase, '/', lowerCase), new char[]{'_', '-', '.', ':'}, 0, 6);
                        if (!d02.isEmpty()) {
                            Iterator it = d02.iterator();
                            while (it.hasNext()) {
                                if (U2.a.contains((String) it.next())) {
                                    return Boolean.TRUE;
                                }
                            }
                        }
                    }
                }
                Set set2 = T2.a;
                CharSequence text = accessibilityNodeInfo.getText();
                if (text == null) {
                    text = accessibilityNodeInfo.getContentDescription();
                }
                String obj3 = text != null ? text.toString() : null;
                if (T2.a(obj3) || ((b = T2.b(obj3)) != null && (AbstractC2396Xa2.u(b, "skip ad", false) || AbstractC2396Xa2.u(b, "ad ·", false) || AbstractC2396Xa2.u(b, "ad •", false)))) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                AccessibilityNodeInfo accessibilityNodeInfo2 = (AccessibilityNodeInfo) obj;
                String viewIdResourceName2 = accessibilityNodeInfo2.getViewIdResourceName();
                String lowerCase2 = viewIdResourceName2 != null ? viewIdResourceName2.toLowerCase(Locale.ROOT) : null;
                if (lowerCase2 == null) {
                    lowerCase2 = "";
                }
                if (AbstractC1564Pa2.x(lowerCase2, "skip_ad", false)) {
                    return Boolean.TRUE;
                }
                Set set3 = T2.a;
                CharSequence contentDescription = accessibilityNodeInfo2.getContentDescription();
                if (contentDescription == null) {
                    contentDescription = accessibilityNodeInfo2.getText();
                }
                String b2 = T2.b(contentDescription != null ? contentDescription.toString() : null);
                if (b2 != null && (b2.equals("skip") || AbstractC2396Xa2.u(b2, "skip ad", false) || AbstractC2396Xa2.u(b2, "skip ads", false))) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 25:
                ((Number) obj).longValue();
                return "?";
            case 26:
                return "mime_type=?";
            case 27:
                return ((C2742a81) obj).a;
            case 28:
                W5.c((String) obj);
                return c0589Fq2;
            default:
                return "- " + ((O71) obj).b;
        }
    }
}
