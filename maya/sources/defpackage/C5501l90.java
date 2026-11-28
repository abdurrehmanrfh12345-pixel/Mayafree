package defpackage;

import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: l90, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5501l90 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public static final C5501l90 P = new C5501l90(1, 0);
    public static final C5501l90 Q = new C5501l90(1, 1);
    public static final C5501l90 R = new C5501l90(1, 2);
    public static final C5501l90 S = new C5501l90(1, 3);
    public static final C5501l90 T = new C5501l90(1, 4);
    public static final C5501l90 U = new C5501l90(1, 5);
    public static final C5501l90 V = new C5501l90(1, 6);
    public static final C5501l90 W = new C5501l90(1, 7);
    public static final C5501l90 X = new C5501l90(1, 8);
    public static final C5501l90 Y = new C5501l90(1, 9);
    public static final C5501l90 Z = new C5501l90(1, 10);
    public static final C5501l90 a0 = new C5501l90(1, 11);
    public static final C5501l90 b0 = new C5501l90(1, 12);
    public static final C5501l90 c0 = new C5501l90(1, 13);
    public static final C5501l90 d0 = new C5501l90(1, 14);
    public static final C5501l90 e0 = new C5501l90(1, 15);
    public static final C5501l90 f0 = new C5501l90(1, 16);
    public static final C5501l90 g0 = new C5501l90(1, 17);
    public static final C5501l90 h0 = new C5501l90(1, 18);
    public static final C5501l90 i0 = new C5501l90(1, 19);
    public static final C5501l90 j0 = new C5501l90(1, 20);
    public static final C5501l90 k0 = new C5501l90(1, 21);
    public static final C5501l90 l0 = new C5501l90(1, 22);
    public static final C5501l90 m0 = new C5501l90(1, 23);
    public static final C5501l90 n0 = new C5501l90(1, 24);
    public static final C5501l90 o0 = new C5501l90(1, 25);
    public static final C5501l90 p0 = new C5501l90(1, 26);
    public static final C5501l90 q0 = new C5501l90(1, 27);
    public static final C5501l90 r0 = new C5501l90(1, 28);
    public static final C5501l90 s0 = new C5501l90(1, 29);
    public final /* synthetic */ int O;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C5501l90(int i, int i2) {
        super(i);
        this.O = i2;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        Object rk1;
        switch (this.O) {
            case 0:
                return Boolean.valueOf(q13.o((String) obj) != null);
            case 1:
                return Boolean.valueOf(!TX2.b(((C8610xa2) obj).c, "boss"));
            case 2:
                return ((C8610xa2) obj).b.toLowerCase(Locale.ROOT);
            case 3:
                return Integer.valueOf(((V90) obj).d);
            case 4:
                return ((V90) obj).b.toLowerCase(Locale.ROOT);
            case 5:
                return ((V90) obj).b;
            case 6:
                new JSONArray((String) obj);
                return Boolean.TRUE;
            case 7:
                return ((V90) obj).b;
            case 8:
                return Integer.valueOf(((V90) obj).d);
            case 9:
                return ((V90) obj).b.toLowerCase(Locale.ROOT);
            case 10:
                return "• " + ((C4242g71) obj).a;
            case 11:
                return obj;
            case 12:
                return C0589Fq2.a;
            case TYPE_UINT32_VALUE:
                return C0589Fq2.a;
            case TYPE_ENUM_VALUE:
                ((InterfaceC0947Jc0) obj).b(false);
                return C0589Fq2.a;
            case 15:
                int i = ((C8866yc0) obj).a;
                return C1466Oc0.b;
            case 16:
                int i2 = ((C8866yc0) obj).a;
                return C1466Oc0.b;
            case TYPE_SINT32_VALUE:
                return Boolean.valueOf(NQ2.i((C1882Sc0) obj));
            case TYPE_SINT64_VALUE:
                return Boolean.valueOf(NQ2.i((C1882Sc0) obj));
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                return Boolean.valueOf(HR2.d((String) obj) != null);
            case 20:
                return C0589Fq2.a;
            case 21:
                return AbstractC1815Rl1.g("`", (String) obj, "`");
            case 22:
                return Integer.valueOf(((C4628hf0) obj).c.ordinal());
            case 23:
                return ((C4628hf0) obj).b.toLowerCase(Locale.ROOT);
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                RL1 rl1 = (RL1) obj;
                String str = rl1.b;
                return AbstractC2396Xa2.p(str) ? rl1.a : str;
            case 25:
                return Boolean.valueOf(HR2.d((String) obj) != null);
            case 26:
                return C0589Fq2.a;
            case 27:
                return Integer.valueOf(((C4628hf0) obj).c.ordinal());
            case 28:
                return ((C4628hf0) obj).b.toLowerCase(Locale.ROOT);
            default:
                String str2 = (String) obj;
                C2210Vg0 c2210Vg0 = C6887qh0.a;
                try {
                    rk1 = new JSONObject(str2);
                } catch (Throwable th) {
                    rk1 = new RK1(th);
                }
                return Boolean.valueOf(!(rk1 instanceof RK1));
        }
    }
}
