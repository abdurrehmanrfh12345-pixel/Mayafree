package defpackage;

import android.speech.tts.Voice;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* renamed from: i10, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4718i10 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public static final C4718i10 P = new C4718i10(1, 0);
    public static final C4718i10 Q = new C4718i10(1, 1);
    public static final C4718i10 R = new C4718i10(1, 2);
    public static final C4718i10 S = new C4718i10(1, 3);
    public static final C4718i10 T = new C4718i10(1, 4);
    public static final C4718i10 U = new C4718i10(1, 5);
    public static final C4718i10 V = new C4718i10(1, 6);
    public static final C4718i10 W = new C4718i10(1, 7);
    public static final C4718i10 X = new C4718i10(1, 8);
    public static final C4718i10 Y = new C4718i10(1, 9);
    public static final C4718i10 Z = new C4718i10(1, 10);
    public static final C4718i10 a0 = new C4718i10(1, 11);
    public static final C4718i10 b0 = new C4718i10(1, 12);
    public static final C4718i10 c0 = new C4718i10(1, 13);
    public static final C4718i10 d0 = new C4718i10(1, 14);
    public static final C4718i10 e0 = new C4718i10(1, 15);
    public static final C4718i10 f0 = new C4718i10(1, 16);
    public static final C4718i10 g0 = new C4718i10(1, 17);
    public static final C4718i10 h0 = new C4718i10(1, 18);
    public static final C4718i10 i0 = new C4718i10(1, 19);
    public static final C4718i10 j0 = new C4718i10(1, 20);
    public static final C4718i10 k0 = new C4718i10(1, 21);
    public static final C4718i10 l0 = new C4718i10(1, 22);
    public static final C4718i10 m0 = new C4718i10(1, 23);
    public static final C4718i10 n0 = new C4718i10(1, 24);
    public static final C4718i10 o0 = new C4718i10(1, 25);
    public static final C4718i10 p0 = new C4718i10(1, 26);
    public static final C4718i10 q0 = new C4718i10(1, 27);
    public static final C4718i10 r0 = new C4718i10(1, 28);
    public static final C4718i10 s0 = new C4718i10(1, 29);
    public final /* synthetic */ int O;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C4718i10(int i, int i2) {
        super(i);
        this.O = i2;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        String str;
        str = "";
        switch (this.O) {
            case 0:
                float floatValue = ((Number) obj).floatValue();
                float f = AbstractC8629xf1.a;
                return Float.valueOf(floatValue * 0.5f);
            case 1:
                QQ qq = (QQ) obj;
                String str2 = qq.c;
                return "- " + qq.a + (str2.length() != 0 ? AbstractC1815Rl1.g(" (", str2, ")") : "") + ": " + qq.b;
            case 2:
                return String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(((Number) obj).byteValue())}, 1));
            case 3:
                return C0589Fq2.a;
            case 4:
                long j = ((C0269Co2) obj).a;
                return new C7119rd(C0269Co2.b(j), C0269Co2.c(j));
            case 5:
                C7119rd c7119rd = (C7119rd) obj;
                return new C0269Co2(PP2.a(c7119rd.a, c7119rd.b));
            case 6:
                return AbstractC4833iT2.o(0.0f, 0.0f, null, 7);
            case 7:
                long j2 = ((C0411Dy0) obj).a;
                return new C0411Dy0(OX2.a(0, 0));
            case 8:
                ((Number) obj).intValue();
                return 0;
            case 9:
                long j3 = ((C0411Dy0) obj).a;
                return new C0411Dy0(OX2.a(0, 0));
            case 10:
                ((Number) obj).intValue();
                return 0;
            case 11:
                return S40.c;
            case 12:
                Map.Entry entry = (Map.Entry) obj;
                String str3 = (String) entry.getKey();
                String str4 = (String) entry.getValue();
                List list = AbstractC4484h50.a;
                String lowerCase = str3.toLowerCase(Locale.ROOT);
                StringBuilder sb = new StringBuilder();
                int length = lowerCase.length();
                for (int i = 0; i < length; i++) {
                    char charAt = lowerCase.charAt(i);
                    if (('a' <= charAt && charAt < '{') || ('0' <= charAt && charAt < ':')) {
                        sb.append(charAt);
                    }
                }
                String sb2 = sb.toString();
                if (sb2.length() != 0) {
                    List list2 = AbstractC4484h50.a;
                    if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                        Iterator it = list2.iterator();
                        while (it.hasNext()) {
                            if (AbstractC1564Pa2.x(sb2, (String) it.next(), false)) {
                            }
                        }
                    }
                    if (!AbstractC4484h50.c.contains(sb2)) {
                        List list3 = AbstractC4484h50.b;
                        if (!(list3 instanceof Collection) || !list3.isEmpty()) {
                            Iterator it2 = list3.iterator();
                            while (it2.hasNext()) {
                                if (AbstractC1564Pa2.x(sb2, (String) it2.next(), false)) {
                                }
                            }
                        }
                    }
                    String obj2 = AbstractC1564Pa2.s0(str4).toString();
                    if (obj2.length() != 0) {
                        if (obj2.length() > 48) {
                            obj2 = AbstractC5894mj.j(AbstractC1564Pa2.u0(AbstractC1564Pa2.p0(48, obj2)).toString(), "…");
                        }
                        r1 = obj2.replace('\n', ' ').replace('\r', ' ');
                    }
                }
                return r1 == null ? str3.concat("=…") : AbstractC3830eU.j(str3, "=", r1);
            case TYPE_UINT32_VALUE:
                return Boolean.valueOf(((C3731e50) obj).j);
            case TYPE_ENUM_VALUE:
                return Long.valueOf(((C3731e50) obj).a);
            case 15:
                return Boolean.valueOf(!((C3731e50) obj).j);
            case 16:
                EX ex = (EX) obj;
                String obj3 = AbstractC1564Pa2.s0(ex.b).toString();
                r1 = obj3.length() != 0 ? obj3 : null;
                int ordinal = ex.a.ordinal();
                int i2 = ex.c;
                switch (ordinal) {
                    case 0:
                        if (i2 >= 0 && i2 < 101) {
                            str = AbstractC5894mj.i(", ", i2, " percent");
                        }
                        return AbstractC5894mj.s("charger laga diya gaya hai", str);
                    case 1:
                        if (i2 >= 0 && i2 < 101) {
                            str = AbstractC5894mj.i(", ", i2, " percent");
                        }
                        return AbstractC5894mj.s("charger nikal diya gaya hai", str);
                    case 2:
                        return "battery 100% full ho chuki hai, charger lagi hui hai";
                    case 3:
                        return AbstractC5894mj.i("battery sirf ", i2, "% bachi hai aur charger nahi laga");
                    case 4:
                        return AbstractC5894mj.i("battery critical hai, sirf ", i2, "% bacha, phone band ho sakta hai");
                    case 5:
                        return "battery saver on ho gaya";
                    case 6:
                        return "battery saver off ho gaya";
                    case 7:
                        return "wired headphone lag gaya";
                    case 8:
                        return "wired headphone nikal gaya";
                    case 9:
                        if (r1 == null) {
                            r1 = "(naam nahi mila)";
                        }
                        return AbstractC1815Rl1.g("bluetooth device ", r1, " connect ho gaya");
                    case 10:
                        if (r1 == null) {
                            r1 = "(naam nahi mila)";
                        }
                        return AbstractC1815Rl1.g("bluetooth device ", r1, " disconnect ho gaya");
                    case 11:
                        return "wi-fi se connect ho gaya";
                    case 12:
                        return "wi-fi chala gaya, ab mobile data hai";
                    case TYPE_UINT32_VALUE:
                        return "airplane mode on ho gaya";
                    case TYPE_ENUM_VALUE:
                        return "airplane mode off ho gaya";
                    case 15:
                        return "phone silent/vibrate pe chala gaya";
                    case 16:
                        return "phone ka ringer wapas on ho gaya";
                    case TYPE_SINT32_VALUE:
                        if (r1 == null) {
                            r1 = "naam nahi mila";
                        }
                        return "nayi app install hui: ".concat(r1);
                    case TYPE_SINT64_VALUE:
                        if (r1 == null) {
                            r1 = "naam nahi mila";
                        }
                        return "app uninstall hui: ".concat(r1);
                    default:
                        throw new RuntimeException();
                }
            case TYPE_SINT32_VALUE:
                return TX2.b(((Voice) obj).getLocale().getCountry(), "IN") ? 1 : 0;
            case TYPE_SINT64_VALUE:
                return Integer.valueOf(((Voice) obj).getQuality());
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                return AbstractC1564Pa2.x(((Voice) obj).getName().toLowerCase(Locale.ROOT), "female", false) ? 1 : 0;
            case 20:
                return ((EnumC6735q50) obj).O;
            case 21:
                return ((EnumC6735q50) obj).O;
            case 22:
                return ((EnumC6735q50) obj).O;
            case 23:
                return Boolean.TRUE;
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                return Boolean.TRUE;
            case 25:
                return ((C1381Nh) obj).b.toLowerCase(Locale.ROOT);
            case 26:
                N80 n80 = ((C70) obj).b.b;
                return AbstractC5894mj.n(new StringBuilder(), n80.b, " (", PP2.h(n80.c), ")");
            case 27:
                return ((C70) obj).b.b.b;
            case 28:
                N80 n802 = ((C70) obj).b.b;
                return AbstractC5894mj.n(new StringBuilder(), n802.b, " (", PP2.h(n802.c), ")");
            default:
                return ((C70) obj).b.b.b;
        }
    }
}
