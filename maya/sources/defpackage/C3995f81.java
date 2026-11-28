package defpackage;

import android.net.Uri;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.util.List;
import java.util.Map;

/* renamed from: f81, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3995f81 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public static final C3995f81 P = new C3995f81(1, 0);
    public static final C3995f81 Q = new C3995f81(1, 1);
    public static final C3995f81 R = new C3995f81(1, 2);
    public static final C3995f81 S = new C3995f81(1, 3);
    public static final C3995f81 T = new C3995f81(1, 4);
    public static final C3995f81 U = new C3995f81(1, 5);
    public static final C3995f81 V = new C3995f81(1, 6);
    public static final C3995f81 W = new C3995f81(1, 7);
    public static final C3995f81 X = new C3995f81(1, 8);
    public static final C3995f81 Y = new C3995f81(1, 9);
    public static final C3995f81 Z = new C3995f81(1, 10);
    public static final C3995f81 a0 = new C3995f81(1, 11);
    public static final C3995f81 b0 = new C3995f81(1, 12);
    public static final C3995f81 c0 = new C3995f81(1, 13);
    public static final C3995f81 d0 = new C3995f81(1, 14);
    public static final C3995f81 e0 = new C3995f81(1, 15);
    public static final C3995f81 f0 = new C3995f81(1, 16);
    public static final C3995f81 g0 = new C3995f81(1, 17);
    public static final C3995f81 h0 = new C3995f81(1, 18);
    public static final C3995f81 i0 = new C3995f81(1, 19);
    public static final C3995f81 j0 = new C3995f81(1, 20);
    public static final C3995f81 k0 = new C3995f81(1, 21);
    public static final C3995f81 l0 = new C3995f81(1, 22);
    public static final C3995f81 m0 = new C3995f81(1, 23);
    public static final C3995f81 n0 = new C3995f81(1, 24);
    public static final C3995f81 o0 = new C3995f81(1, 25);
    public static final C3995f81 p0 = new C3995f81(1, 26);
    public static final C3995f81 q0 = new C3995f81(1, 27);
    public static final C3995f81 r0 = new C3995f81(1, 28);
    public static final C3995f81 s0 = new C3995f81(1, 29);
    public final /* synthetic */ int O;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3995f81(int i, int i2) {
        super(i);
        this.O = i2;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        boolean z = true;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        switch (this.O) {
            case 0:
                return "- " + ((C3522dF1) obj).a;
            case 1:
                O71 o71 = (O71) obj;
                return "- [" + o71.c + "] " + o71.b;
            case 2:
                List list = ZC1.a;
                return ZC1.a((String) obj);
            case 3:
                HE1.a((String) obj);
                return Boolean.TRUE;
            case 4:
                C8233w5 c8233w5 = (C8233w5) obj;
                int C = AbstractC8195vw.C(c8233w5.c);
                String str = C != 1 ? C != 2 ? C != 3 ? "pending" : "failed" : "done" : "current";
                StringBuilder sb = new StringBuilder();
                AbstractC8195vw.t(c8233w5.a, ". [", str, "] ", sb);
                sb.append(c8233w5.b);
                return sb.toString();
            case 5:
                return ((C8233w5) obj).b;
            case 6:
                return "- ".concat((String) obj);
            case 7:
                C0108Ba1 c0108Ba1 = (C0108Ba1) obj;
                String str2 = c0108Ba1.d ? "✅" : "❌";
                String p02 = AbstractC1564Pa2.p0(80, c0108Ba1.e.replace('\n', ' '));
                StringBuilder sb2 = new StringBuilder("#");
                sb2.append(c0108Ba1.a);
                sb2.append(" ");
                AbstractC3637di0.o(sb2, c0108Ba1.b, " -> ", str2, " ");
                sb2.append(p02);
                return sb2.toString();
            case 8:
                AbstractC9081zT1.g((C6332oT1) obj);
                return c0589Fq2;
            case 9:
                return Boolean.TRUE;
            case 10:
                WA0[] wa0Arr = AbstractC9081zT1.a;
                ((C6332oT1) obj).f(C8581xT1.r, c0589Fq2);
                return c0589Fq2;
            case 11:
                return c0589Fq2;
            case 12:
                return c0589Fq2;
            case TYPE_UINT32_VALUE:
                return AbstractC5894mj.s("https://music.youtube.com/search?q=", Uri.encode((String) obj));
            case TYPE_ENUM_VALUE:
                return AbstractC5894mj.s("https://music.youtube.com/search?q=", Uri.encode((String) obj));
            case 15:
                return AbstractC5894mj.s("spotify:search:", Uri.encode((String) obj));
            case 16:
                return AbstractC5894mj.s("https://open.spotify.com/search/", Uri.encode((String) obj));
            case TYPE_SINT32_VALUE:
                return AbstractC5894mj.s("https://gaana.com/search/", Uri.encode((String) obj));
            case TYPE_SINT64_VALUE:
                return AbstractC5894mj.s("https://gaana.com/search/", Uri.encode((String) obj));
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                return AbstractC5894mj.s("https://www.youtube.com/results?search_query=", Uri.encode((String) obj));
            case 20:
                return AbstractC5894mj.s("https://www.youtube.com/results?search_query=", Uri.encode((String) obj));
            case 21:
                Map.Entry entry = (Map.Entry) obj;
                Object value = entry.getValue();
                return AbstractC5894mj.k(((C7259sB1) entry.getKey()).a, " = ", value instanceof byte[] ? AbstractC6140ni.y((byte[]) value, ", ", "[", "]", null, 56) : String.valueOf(entry.getValue()), new StringBuilder("  "));
            case 22:
                return new C2430Xj0(AbstractC2851aZ2.a(2));
            case 23:
                return new C2430Xj0(AbstractC2851aZ2.a(2));
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                return new C2430Xj0(AbstractC2851aZ2.a(2));
            case 25:
                return AbstractC1564Pa2.s0((String) obj).toString();
            case 26:
                String str3 = (String) obj;
                if (str3.length() >= 3) {
                    for (int i = 0; i < str3.length(); i++) {
                        char charAt = str3.charAt(i);
                        if (!AbstractC5857mZ2.c(charAt)) {
                            CC cc = new CC((char) 55296, (char) 57343);
                            if (TX2.c(55296, charAt) > 0 || TX2.c(charAt, cc.O) > 0) {
                            }
                        }
                    }
                    return Boolean.valueOf(z);
                }
                z = false;
                return Boolean.valueOf(z);
            case 27:
                return ((C0540Fe1) obj).b;
            case 28:
                return ((C0540Fe1) obj).c;
            default:
                return ((C0540Fe1) obj).c;
        }
    }
}
