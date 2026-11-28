package defpackage;

import android.view.accessibility.AccessibilityNodeInfo;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import org.json.JSONObject;

/* renamed from: hC2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4514hC2 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public static final C4514hC2 P = new C4514hC2(1, 0);
    public static final C4514hC2 Q = new C4514hC2(1, 1);
    public static final C4514hC2 R = new C4514hC2(1, 2);
    public static final C4514hC2 S = new C4514hC2(1, 3);
    public static final C4514hC2 T = new C4514hC2(1, 4);
    public static final C4514hC2 U = new C4514hC2(1, 5);
    public static final C4514hC2 V = new C4514hC2(1, 6);
    public static final C4514hC2 W = new C4514hC2(1, 7);
    public static final C4514hC2 X = new C4514hC2(1, 8);
    public static final C4514hC2 Y = new C4514hC2(1, 9);
    public static final C4514hC2 Z = new C4514hC2(1, 10);
    public static final C4514hC2 a0 = new C4514hC2(1, 11);
    public static final C4514hC2 b0 = new C4514hC2(1, 12);
    public static final C4514hC2 c0 = new C4514hC2(1, 13);
    public static final C4514hC2 d0 = new C4514hC2(1, 14);
    public static final C4514hC2 e0 = new C4514hC2(1, 15);
    public static final C4514hC2 f0 = new C4514hC2(1, 16);
    public static final C4514hC2 g0 = new C4514hC2(1, 17);
    public static final C4514hC2 h0 = new C4514hC2(1, 18);
    public static final C4514hC2 i0 = new C4514hC2(1, 19);
    public static final C4514hC2 j0 = new C4514hC2(1, 20);
    public static final C4514hC2 k0 = new C4514hC2(1, 21);
    public static final C4514hC2 l0 = new C4514hC2(1, 22);
    public static final C4514hC2 m0 = new C4514hC2(1, 23);
    public static final C4514hC2 n0 = new C4514hC2(1, 24);
    public static final C4514hC2 o0 = new C4514hC2(1, 25);
    public static final C4514hC2 p0 = new C4514hC2(1, 26);
    public static final C4514hC2 q0 = new C4514hC2(1, 27);
    public final /* synthetic */ int O;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C4514hC2(int i, int i2) {
        super(i);
        this.O = i2;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        String str;
        String obj2;
        String obj3;
        CharSequence text;
        CharSequence className;
        String obj4;
        String str2;
        Object obj5;
        Object obj6;
        str = "";
        boolean z = false;
        r3 = false;
        r3 = false;
        r3 = false;
        r3 = false;
        r3 = false;
        boolean z2 = false;
        r3 = false;
        boolean z3 = false;
        z = false;
        z = false;
        z = false;
        z = false;
        switch (this.O) {
            case 0:
                return Boolean.valueOf(((AccessibilityNodeInfo) obj).isEditable());
            case 1:
                AccessibilityNodeInfo accessibilityNodeInfo = (AccessibilityNodeInfo) obj;
                if (accessibilityNodeInfo.isClickable() && accessibilityNodeInfo.isEnabled()) {
                    Set set = LW.a;
                    CharSequence contentDescription = accessibilityNodeInfo.getContentDescription();
                    if (contentDescription == null || (obj3 = contentDescription.toString()) == null) {
                        CharSequence text2 = accessibilityNodeInfo.getText();
                        obj2 = text2 != null ? text2.toString() : null;
                        if (obj2 != null) {
                            str = obj2;
                        }
                    } else {
                        str = obj3;
                    }
                    String e = LW.e(str);
                    if (e.length() > 0) {
                        Set set2 = LW.e;
                        if (!(set2 instanceof Collection) || !set2.isEmpty()) {
                            Iterator it = set2.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    if (e.equals((String) it.next())) {
                                        z = true;
                                    }
                                }
                            }
                        }
                    }
                }
                return Boolean.valueOf(z);
            case 2:
                AccessibilityNodeInfo accessibilityNodeInfo2 = (AccessibilityNodeInfo) obj;
                if (accessibilityNodeInfo2.isClickable() && accessibilityNodeInfo2.isEnabled()) {
                    z3 = true;
                }
                return Boolean.valueOf(z3);
            case 3:
                AccessibilityNodeInfo accessibilityNodeInfo3 = (AccessibilityNodeInfo) obj;
                if (!accessibilityNodeInfo3.isEditable() && (text = accessibilityNodeInfo3.getText()) != null && !AbstractC2396Xa2.p(text) && (className = accessibilityNodeInfo3.getClassName()) != null && (obj4 = className.toString()) != null && AbstractC1564Pa2.x(obj4, "TextView", false)) {
                    z2 = true;
                }
                return Boolean.valueOf(z2);
            case 4:
                Map.Entry entry = (Map.Entry) obj;
                return entry.getKey() + ": " + entry.getValue();
            case 5:
                return Boolean.valueOf(((C7018rD2) obj).g != 1);
            case 6:
                return ((C7018rD2) obj).h;
            case 7:
                C1727Qp1 c1727Qp1 = (C1727Qp1) obj;
                return AbstractC3830eU.k("- `", ((DD2) c1727Qp1.N).a.N, "` — ", (String) c1727Qp1.O);
            case 8:
                return ((ED2) obj).N;
            case 9:
                return ((String) obj).toLowerCase(Locale.ROOT);
            case 10:
                return "- ".concat((String) obj);
            case 11:
                return "- ".concat((String) obj);
            case 12:
                C8763yC1 c8763yC1 = (C8763yC1) obj;
                int C = AbstractC8195vw.C(c8763yC1.a());
                if (C == 0) {
                    str2 = "seekh rahi hoon";
                } else if (C == 1) {
                    str2 = "pakka";
                } else {
                    if (C != 2) {
                        throw new RuntimeException();
                    }
                    str2 = "shaky - haal me fail hua";
                }
                int size = c8763yC1.d.size();
                StringBuilder sb = new StringBuilder("- ");
                sb.append(c8763yC1.b);
                sb.append(" (");
                AbstractC8195vw.t(c8763yC1.e, " baar chala, ", str2, ", ", sb);
                return AbstractC5894mj.m(sb, size, " step)");
            case TYPE_UINT32_VALUE:
                C3731e50 c3731e50 = (C3731e50) obj;
                EnumC2447Xn1 enumC2447Xn1 = c3731e50.h;
                obj2 = enumC2447Xn1 != null ? " — ".concat(enumC2447Xn1.name().toLowerCase(Locale.ROOT)) : null;
                return AbstractC6454oy.g(AbstractC1815Rl1.i(HD2.c.format(new Date(c3731e50.b)), "  "), c3731e50.d, obj2 != null ? obj2 : "");
            case TYPE_ENUM_VALUE:
                HE2 he2 = (HE2) obj;
                return he2.a + "." + he2.b + "." + (he2.c ? 1 : 0);
            case 15:
                return ((BQ) obj).getClass().getSimpleName();
            case 16:
                return Boolean.valueOf(((String) obj).equals("favourite"));
            case TYPE_SINT32_VALUE:
                return Boolean.valueOf(((String) obj).equals("email"));
            case TYPE_SINT64_VALUE:
                return Boolean.valueOf(((String) obj).equals("phone"));
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                return Boolean.valueOf(((String) obj).equals("birthday"));
            case 20:
                return ((C3577dT0) obj).a.group();
            case 21:
                return ((C3577dT0) obj).a.group();
            case 22:
                return ((C3577dT0) obj).a.group();
            case 23:
                return ((C3577dT0) obj).a.group();
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                return Boolean.valueOf(((O71) obj).r);
            case 25:
                return Long.valueOf(((O71) obj).a);
            case 26:
                String group = ((C3577dT0) obj).a.group();
                StringBuilder sb2 = new StringBuilder();
                int length = group.length();
                for (int i = 0; i < length; i++) {
                    char charAt = group.charAt(i);
                    if (Character.isLetterOrDigit(charAt)) {
                        sb2.append(charAt);
                    }
                }
                return sb2.toString().toLowerCase(Locale.ROOT);
            case 27:
                return Boolean.valueOf(((String) obj).length() >= 3);
            case 28:
                try {
                    obj5 = new JSONObject((String) obj);
                } catch (Throwable th) {
                    obj5 = new RK1(th);
                }
                return Boolean.valueOf(!(obj5 instanceof RK1));
            default:
                try {
                    obj6 = new JSONObject((String) obj);
                } catch (Throwable th2) {
                    obj6 = new RK1(th2);
                }
                return Boolean.valueOf(!(obj6 instanceof RK1));
        }
    }
}
