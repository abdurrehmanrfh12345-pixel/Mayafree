package defpackage;

import android.view.accessibility.AccessibilityNodeInfo;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;

/* renamed from: Fy0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0619Fy0 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public static final C0619Fy0 P = new C0619Fy0(1, 0);
    public static final C0619Fy0 Q = new C0619Fy0(1, 1);
    public static final C0619Fy0 R = new C0619Fy0(1, 2);
    public static final C0619Fy0 S = new C0619Fy0(1, 3);
    public static final C0619Fy0 T = new C0619Fy0(1, 4);
    public static final C0619Fy0 U = new C0619Fy0(1, 5);
    public static final C0619Fy0 V = new C0619Fy0(1, 6);
    public static final C0619Fy0 W = new C0619Fy0(1, 7);
    public static final C0619Fy0 X = new C0619Fy0(1, 8);
    public static final C0619Fy0 Y = new C0619Fy0(1, 9);
    public static final C0619Fy0 Z = new C0619Fy0(1, 10);
    public static final C0619Fy0 a0 = new C0619Fy0(1, 11);
    public static final C0619Fy0 b0 = new C0619Fy0(1, 12);
    public static final C0619Fy0 c0 = new C0619Fy0(1, 13);
    public static final C0619Fy0 d0 = new C0619Fy0(1, 14);
    public static final C0619Fy0 e0 = new C0619Fy0(1, 15);
    public static final C0619Fy0 f0 = new C0619Fy0(1, 16);
    public static final C0619Fy0 g0 = new C0619Fy0(1, 17);
    public static final C0619Fy0 h0 = new C0619Fy0(1, 18);
    public static final C0619Fy0 i0 = new C0619Fy0(1, 19);
    public static final C0619Fy0 j0 = new C0619Fy0(1, 20);
    public static final C0619Fy0 k0 = new C0619Fy0(1, 21);
    public static final C0619Fy0 l0 = new C0619Fy0(1, 22);
    public static final C0619Fy0 m0 = new C0619Fy0(1, 23);
    public static final C0619Fy0 n0 = new C0619Fy0(1, 24);
    public static final C0619Fy0 o0 = new C0619Fy0(1, 25);
    public static final C0619Fy0 p0 = new C0619Fy0(1, 26);
    public static final C0619Fy0 q0 = new C0619Fy0(1, 27);
    public static final C0619Fy0 r0 = new C0619Fy0(1, 28);
    public static final C0619Fy0 s0 = new C0619Fy0(1, 29);
    public final /* synthetic */ int O;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0619Fy0(int i, int i2) {
        super(i);
        this.O = i2;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        switch (this.O) {
            case 0:
                return String.format("%02X", Arrays.copyOf(new Object[]{Byte.valueOf(((Number) obj).byteValue())}, 1));
            case 1:
                return Boolean.valueOf(VX2.a((String) obj) != null);
            case 2:
                AccessibilityNodeInfo accessibilityNodeInfo = (AccessibilityNodeInfo) obj;
                if (accessibilityNodeInfo.isEditable() && accessibilityNodeInfo.isEnabled()) {
                    r4 = true;
                }
                return Boolean.valueOf(r4);
            case 3:
                AccessibilityNodeInfo accessibilityNodeInfo2 = (AccessibilityNodeInfo) obj;
                if (accessibilityNodeInfo2.isEditable() && accessibilityNodeInfo2.isEnabled()) {
                    r4 = true;
                }
                return Boolean.valueOf(r4);
            case 4:
                return Integer.valueOf(((C1937Sq) ((C1727Qp1) obj).O).b / 24);
            case 5:
                return Integer.valueOf(((C1937Sq) ((C1727Qp1) obj).O).a);
            case 6:
                return (AbstractC2396Xa2.u(((C3577dT0) obj).a.group(), "AIza", false) ? "AIza" : "AQ.").concat("[key-hidden]");
            case 7:
                return ((C3577dT0) obj).a().get(1) + "[key-hidden]";
            case 8:
                return String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(((Number) obj).byteValue())}, 1));
            case 9:
                return 0;
            case 10:
                ((Number) obj).longValue();
                return Boolean.FALSE;
            case 11:
                return AbstractC8195vw.h((String) obj, 20);
            case 12:
                return AbstractC1564Pa2.t0((String) obj, '\r', ' ', '\t');
            case TYPE_UINT32_VALUE:
                return Boolean.valueOf(!AbstractC2396Xa2.p((String) obj));
            case TYPE_ENUM_VALUE:
                return ((XC0) obj).O;
            case 15:
                SC0 sc0 = (SC0) obj;
                String str = sc0.c.O;
                double d = sc0.d;
                Double valueOf = Double.valueOf(d);
                String format = (!TX2.a(valueOf, Math.floor(d)) || d >= 1.0E12d) ? String.format(Locale.ENGLISH, "%,.1f", Arrays.copyOf(new Object[]{valueOf}, 1)) : String.format(Locale.ENGLISH, "%,d", Arrays.copyOf(new Object[]{Long.valueOf((long) d)}, 1));
                List list = RC0.a;
                StringBuilder h = AbstractC8232w42.h(str, " ", format, " (", RC0.a(sc0.f, sc0.g));
                h.append(")");
                return h.toString();
            case 16:
                return Boolean.valueOf(!((C2177Uy) obj).b());
            case TYPE_SINT32_VALUE:
                return Long.valueOf(((C2177Uy) obj).e.c());
            case TYPE_SINT64_VALUE:
                return ((VQ1) obj).a();
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                return c0589Fq2;
            case 20:
                List list2 = (List) obj;
                return new QE0(((Number) list2.get(0)).intValue(), ((Number) list2.get(1)).intValue());
            case 21:
                ((Number) obj).intValue();
                return H30.N;
            case 22:
                return c0589Fq2;
            case 23:
                ((Number) obj).intValue();
                return null;
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                List list3 = (List) obj;
                return new JF0(((Number) list3.get(0)).intValue(), ((Number) list3.get(1)).intValue());
            case 25:
                return ((VF0) obj).c;
            case 26:
                return ((WF0) obj).b;
            case 27:
                return ((WF0) obj).b;
            case 28:
                VF0 vf0 = (VF0) obj;
                String str2 = vf0.d;
                if (AbstractC2396Xa2.p(str2)) {
                    str2 = vf0.g;
                }
                return vf0.c + " (" + ((Object) str2) + ")";
            default:
                C8251w91 c8251w91 = (C8251w91) obj;
                String str3 = c8251w91.f ? "" : " [tumhara]";
                StringBuilder sb = new StringBuilder();
                sb.append(c8251w91.b);
                sb.append(" (");
                return AbstractC5894mj.k(c8251w91.c, ")", str3, sb);
        }
    }
}
