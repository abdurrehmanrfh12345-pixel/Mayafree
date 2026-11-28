package defpackage;

import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.util.Arrays;
import java.util.Locale;

/* renamed from: Io1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0892Io1 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public static final C0892Io1 P = new C0892Io1(1, 0);
    public static final C0892Io1 Q = new C0892Io1(1, 1);
    public static final C0892Io1 R = new C0892Io1(1, 2);
    public static final C0892Io1 S = new C0892Io1(1, 3);
    public static final C0892Io1 T = new C0892Io1(1, 4);
    public static final C0892Io1 U = new C0892Io1(1, 5);
    public static final C0892Io1 V = new C0892Io1(1, 6);
    public static final C0892Io1 W = new C0892Io1(1, 7);
    public static final C0892Io1 X = new C0892Io1(1, 8);
    public static final C0892Io1 Y = new C0892Io1(1, 9);
    public static final C0892Io1 Z = new C0892Io1(1, 10);
    public static final C0892Io1 a0 = new C0892Io1(1, 11);
    public static final C0892Io1 b0 = new C0892Io1(1, 12);
    public static final C0892Io1 c0 = new C0892Io1(1, 13);
    public static final C0892Io1 d0 = new C0892Io1(1, 14);
    public static final C0892Io1 e0 = new C0892Io1(1, 15);
    public static final C0892Io1 f0 = new C0892Io1(1, 16);
    public static final C0892Io1 g0 = new C0892Io1(1, 17);
    public static final C0892Io1 h0 = new C0892Io1(1, 18);
    public static final C0892Io1 i0 = new C0892Io1(1, 19);
    public static final C0892Io1 j0 = new C0892Io1(1, 20);
    public static final C0892Io1 k0 = new C0892Io1(1, 21);
    public static final C0892Io1 l0 = new C0892Io1(1, 22);
    public static final C0892Io1 m0 = new C0892Io1(1, 23);
    public static final C0892Io1 n0 = new C0892Io1(1, 24);
    public static final C0892Io1 o0 = new C0892Io1(1, 25);
    public static final C0892Io1 p0 = new C0892Io1(1, 26);
    public static final C0892Io1 q0 = new C0892Io1(1, 27);
    public static final C0892Io1 r0 = new C0892Io1(1, 28);
    public static final C0892Io1 s0 = new C0892Io1(1, 29);
    public final /* synthetic */ int O;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0892Io1(int i, int i2) {
        super(i);
        this.O = i2;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        switch (this.O) {
            case 0:
                W5.c((String) obj);
                return C0589Fq2.a;
            case 1:
                UD0 ud0 = (UD0) obj;
                if (ud0.E()) {
                    ud0.T(false);
                }
                return C0589Fq2.a;
            case 2:
                UD0 ud02 = (UD0) obj;
                if (ud02.E()) {
                    ud02.T(false);
                }
                return C0589Fq2.a;
            case 3:
                UD0 ud03 = (UD0) obj;
                if (ud03.E()) {
                    ud03.R(false);
                }
                return C0589Fq2.a;
            case 4:
                UD0 ud04 = (UD0) obj;
                if (ud04.E()) {
                    ud04.R(false);
                }
                return C0589Fq2.a;
            case 5:
                UD0 ud05 = (UD0) obj;
                if (ud05.E()) {
                    UD0.S(ud05, false, 7);
                }
                return C0589Fq2.a;
            case 6:
                UD0 ud06 = (UD0) obj;
                if (ud06.E()) {
                    UD0.U(ud06, false, 7);
                }
                return C0589Fq2.a;
            case 7:
                UD0 ud07 = (UD0) obj;
                if (ud07.E()) {
                    ud07.B();
                }
                return C0589Fq2.a;
            case 8:
                C7706ty2 c7706ty2 = (C7706ty2) obj;
                String str = c7706ty2.a == 1 ? "pk" : "hs";
                long j = (long) c7706ty2.b;
                Locale locale = Locale.US;
                String format = String.format(locale, "%+.1f", Arrays.copyOf(new Object[]{Double.valueOf(c7706ty2.c)}, 1));
                String format2 = String.format(locale, "%.2f", Arrays.copyOf(new Object[]{Double.valueOf(c7706ty2.d)}, 1));
                StringBuilder sb = new StringBuilder();
                sb.append(str);
                sb.append("@");
                sb.append(j);
                sb.append(":");
                return AbstractC5894mj.k(format, "/", format2, sb);
            case 9:
                return String.valueOf(((Number) obj).intValue() + 1);
            case 10:
                return C6432os1.a((C6432os1) obj, 0L, null, null, 0, 0L, null, null, null, null, null, null, 0L, true, false, false, false, 7864319);
            case 11:
                return C6432os1.a((C6432os1) obj, 0L, null, null, 0, 0L, null, null, null, null, null, null, 0L, true, false, false, false, 7864319);
            case 12:
                return C6432os1.a((C6432os1) obj, 0L, null, null, 6, 0L, null, null, null, null, null, null, 0L, false, false, false, false, 8387967);
            case TYPE_UINT32_VALUE:
                return C6432os1.a((C6432os1) obj, 0L, null, null, 7, 0L, null, "", null, null, null, null, 0L, false, false, false, false, 8386943);
            case TYPE_ENUM_VALUE:
                return C6432os1.a((C6432os1) obj, 0L, null, null, 0, 0L, null, null, null, null, null, null, 0L, false, true, false, false, 7340031);
            case 15:
                return C6432os1.a((C6432os1) obj, 0L, null, null, 0, 0L, null, null, null, null, null, null, 0L, false, false, false, true, 4194303);
            case 16:
                return C6432os1.a((C6432os1) obj, 0L, null, null, 0, 0L, null, null, null, null, null, null, 0L, false, true, false, false, 7340031);
            case TYPE_SINT32_VALUE:
                return C6432os1.a((C6432os1) obj, 0L, null, null, 0, 0L, null, null, null, null, null, null, 0L, false, false, true, false, 6291455);
            case TYPE_SINT64_VALUE:
                return Boolean.valueOf(AbstractC5325kR2.h((String) obj) != null);
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                return C6432os1.a((C6432os1) obj, 0L, null, null, 4, 0L, null, null, null, null, null, null, 0L, false, false, false, false, 8388479);
            case 20:
                return C6432os1.a((C6432os1) obj, 0L, null, null, 3, 0L, null, null, null, null, null, null, 0L, false, false, false, false, 8388479);
            case 21:
                return C6432os1.a((C6432os1) obj, 0L, null, null, 7, 0L, null, null, null, null, null, null, 0L, false, false, false, false, 7863679);
            case 22:
                return C6432os1.a((C6432os1) obj, 0L, null, null, 9, 0L, EnumC6109na0.j0, null, null, null, null, null, 0L, true, false, true, false, 5766527);
            case 23:
                return C6432os1.a((C6432os1) obj, 0L, null, null, 1, 0L, null, "", null, null, null, null, 0L, false, false, false, false, 5765503);
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                Thread.sleep(((Number) obj).longValue());
                return C0589Fq2.a;
            case 25:
                return Boolean.valueOf(AbstractC3571dR2.b((String) obj) != null);
            case 26:
                W5.c((String) obj);
                return C0589Fq2.a;
            case 27:
                C3067bR c3067bR = (C3067bR) ((C1727Qp1) obj).N;
                return AbstractC3830eU.j(c3067bR.a, ": ", c3067bR.b);
            case 28:
                return ((C3067bR) obj).a;
            default:
                return ((EnumC1040Jz1) obj).name().toLowerCase(Locale.ROOT);
        }
    }
}
