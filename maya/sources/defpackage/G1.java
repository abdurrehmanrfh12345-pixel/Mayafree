package defpackage;

import android.content.Context;
import android.content.ContextWrapper;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Locale;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class G1 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public static final G1 P = new G1(1, 0);
    public static final G1 Q = new G1(1, 1);
    public static final G1 R = new G1(1, 2);
    public static final G1 S = new G1(1, 3);
    public static final G1 T = new G1(1, 4);
    public static final G1 U = new G1(1, 5);
    public static final G1 V = new G1(1, 6);
    public static final G1 W = new G1(1, 7);
    public static final G1 X = new G1(1, 8);
    public static final G1 Y = new G1(1, 9);
    public static final G1 Z = new G1(1, 10);
    public static final G1 a0 = new G1(1, 11);
    public static final G1 b0 = new G1(1, 12);
    public static final G1 c0 = new G1(1, 13);
    public static final G1 d0 = new G1(1, 14);
    public static final G1 e0 = new G1(1, 15);
    public static final G1 f0 = new G1(1, 16);
    public static final G1 g0 = new G1(1, 17);
    public static final G1 h0 = new G1(1, 18);
    public static final G1 i0 = new G1(1, 19);
    public static final G1 j0 = new G1(1, 20);
    public static final G1 k0 = new G1(1, 21);
    public static final G1 l0 = new G1(1, 22);
    public static final G1 m0 = new G1(1, 23);
    public static final G1 n0 = new G1(1, 24);
    public static final G1 o0 = new G1(1, 25);
    public static final G1 p0 = new G1(1, 26);
    public static final G1 q0 = new G1(1, 27);
    public static final G1 r0 = new G1(1, 28);
    public static final G1 s0 = new G1(1, 29);
    public final /* synthetic */ int O;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ G1(int i, int i2) {
        super(i);
        this.O = i2;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        Object obj2;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        switch (this.O) {
            case 0:
                return c0589Fq2;
            case 1:
                Context context = (Context) obj;
                if (context instanceof ContextWrapper) {
                    return ((ContextWrapper) context).getBaseContext();
                }
                return null;
            case 2:
                C6906qm c6906qm = (C6906qm) obj;
                Iterator it = EnumC0392Dt1.V.iterator();
                while (true) {
                    if (it.hasNext()) {
                        obj2 = it.next();
                        if (TX2.b(((EnumC0392Dt1) obj2).N, c6906qm.b)) {
                        }
                    } else {
                        obj2 = null;
                    }
                }
                EnumC0392Dt1 enumC0392Dt1 = (EnumC0392Dt1) obj2;
                if (enumC0392Dt1 != null) {
                    return AbstractC0600Ft1.a(enumC0392Dt1).b;
                }
                return null;
            case 3:
                return Integer.valueOf(((C6906qm) obj).l);
            case 4:
                return ((C6906qm) obj).c;
            case 5:
                return Integer.valueOf(((Number) obj).intValue() / 2);
            case 6:
                return Integer.valueOf(((Number) obj).intValue() / 2);
            case 7:
                C8233w5 c8233w5 = (C8233w5) obj;
                String lowerCase = AbstractC8232w42.n(c8233w5.c).toLowerCase(Locale.ROOT);
                StringBuilder sb = new StringBuilder();
                AbstractC8195vw.t(c8233w5.a, ". [", lowerCase, "] ", sb);
                sb.append(c8233w5.b);
                return sb.toString();
            case 8:
                int ordinal = ((EnumC8733y5) obj).ordinal();
                if (ordinal == 0) {
                    return "screen dekhi";
                }
                if (ordinal == 1) {
                    return "back/re-open kiya";
                }
                if (ordinal == 2) {
                    return "plan badla";
                }
                throw new RuntimeException();
            case 9:
                return "- " + ((C8233w5) obj).b;
            case 10:
                return ((C5260kB1) obj).a;
            case 11:
                return Boolean.TRUE;
            case 12:
                return Boolean.valueOf(((C6488p6) obj).c == 2);
            case TYPE_UINT32_VALUE:
                return ((JSONObject) obj).optString("content");
            case TYPE_ENUM_VALUE:
                return c0589Fq2;
            case 15:
                W5.c((String) obj);
                return c0589Fq2;
            case 16:
                return String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(((Number) obj).byteValue())}, 1));
            case TYPE_SINT32_VALUE:
                return ((EnumC8867yc1) obj).O;
            case TYPE_SINT64_VALUE:
                return C8811yO1.a((C8811yO1) obj, 0L, 0L, 0L, 0, "cancelled with the alarm", 0L, 0L, 0L, false, false, 27903);
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                C4369gd0 c4369gd0 = (C4369gd0) obj;
                return c4369gd0.b + " (" + c4369gd0.d + " photos, " + AbstractC1564Pa2.v0(c4369gd0.c, '/') + ")";
            case 20:
                return AbstractC5749m82.h(AbstractC5749m82.e((String) obj));
            case 21:
                C6363ob0 c6363ob0 = (C6363ob0) obj;
                String str = c6363ob0.a.b;
                double d = c6363ob0.b;
                return AbstractC3830eU.j(str, "@", (Double.isNaN(d) || Double.isInfinite(d)) ? "?" : String.format(Locale.US, "%.2f", Arrays.copyOf(new Object[]{Double.valueOf(d)}, 1)));
            case 22:
                return c0589Fq2;
            case 23:
                return Boolean.TRUE;
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                return Boolean.FALSE;
            case 25:
                WA0[] wa0Arr = AbstractC9081zT1.a;
                ((C6332oT1) obj).f(C8581xT1.r, c0589Fq2);
                return c0589Fq2;
            case 26:
                ((Number) obj).longValue();
                return c0589Fq2;
            case 27:
                ((Number) obj).longValue();
                return c0589Fq2;
            case 28:
                return c0589Fq2;
            default:
                WA0[] wa0Arr2 = AbstractC9081zT1.a;
                ((C6332oT1) obj).f(C8581xT1.q, c0589Fq2);
                return c0589Fq2;
        }
    }
}
