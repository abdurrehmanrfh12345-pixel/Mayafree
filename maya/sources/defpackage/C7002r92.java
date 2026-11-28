package defpackage;

import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import org.json.JSONObject;

/* renamed from: r92, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7002r92 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public static final C7002r92 P = new C7002r92(1, 0);
    public static final C7002r92 Q = new C7002r92(1, 1);
    public static final C7002r92 R = new C7002r92(1, 2);
    public static final C7002r92 S = new C7002r92(1, 3);
    public static final C7002r92 T = new C7002r92(1, 4);
    public static final C7002r92 U = new C7002r92(1, 5);
    public static final C7002r92 V = new C7002r92(1, 6);
    public static final C7002r92 W = new C7002r92(1, 7);
    public static final C7002r92 X = new C7002r92(1, 8);
    public static final C7002r92 Y = new C7002r92(1, 9);
    public static final C7002r92 Z = new C7002r92(1, 10);
    public static final C7002r92 a0 = new C7002r92(1, 11);
    public static final C7002r92 b0 = new C7002r92(1, 12);
    public static final C7002r92 c0 = new C7002r92(1, 13);
    public static final C7002r92 d0 = new C7002r92(1, 14);
    public static final C7002r92 e0 = new C7002r92(1, 15);
    public static final C7002r92 f0 = new C7002r92(1, 16);
    public static final C7002r92 g0 = new C7002r92(1, 17);
    public static final C7002r92 h0 = new C7002r92(1, 18);
    public static final C7002r92 i0 = new C7002r92(1, 19);
    public static final C7002r92 j0 = new C7002r92(1, 20);
    public static final C7002r92 k0 = new C7002r92(1, 21);
    public static final C7002r92 l0 = new C7002r92(1, 22);
    public static final C7002r92 m0 = new C7002r92(1, 23);
    public static final C7002r92 n0 = new C7002r92(1, 24);
    public static final C7002r92 o0 = new C7002r92(1, 25);
    public static final C7002r92 p0 = new C7002r92(1, 26);
    public static final C7002r92 q0 = new C7002r92(1, 27);
    public static final C7002r92 r0 = new C7002r92(1, 28);
    public static final C7002r92 s0 = new C7002r92(1, 29);
    public final /* synthetic */ int O;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7002r92(int i, int i2) {
        super(i);
        this.O = i2;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        switch (this.O) {
            case 0:
                W5.c((String) obj);
                return c0589Fq2;
            case 1:
                W5.c((String) obj);
                return c0589Fq2;
            case 2:
                ((Number) obj).longValue();
                return c0589Fq2;
            case 3:
                return Boolean.valueOf(C1310Mp0.t((String) obj) != null);
            case 4:
                C1727Qp1 c1727Qp1 = (C1727Qp1) obj;
                return c1727Qp1.N + " " + c1727Qp1.O;
            case 5:
                W5.c((String) obj);
                return c0589Fq2;
            case 6:
                return Boolean.TRUE;
            case 7:
                W5.c((String) obj);
                return c0589Fq2;
            case 8:
                WA0[] wa0Arr = AbstractC9081zT1.a;
                AT1 at1 = C8581xT1.l;
                WA0 wa0 = AbstractC9081zT1.a[5];
                at1.a((C6332oT1) obj, Boolean.TRUE);
                return c0589Fq2;
            case 9:
                return c0589Fq2;
            case 10:
                return Boolean.valueOf(((C0849Id2) obj).b == null);
            case 11:
                return Integer.valueOf(((C0849Id2) obj).d);
            case 12:
                new JSONObject((String) obj);
                return Boolean.TRUE;
            case TYPE_UINT32_VALUE:
                return Integer.valueOf(((C2177Uy) obj).e.e());
            case TYPE_ENUM_VALUE:
                return Integer.valueOf(((C2177Uy) obj).e.d());
            case 15:
                return Integer.valueOf(((C2177Uy) obj).e.b);
            case 16:
                return Integer.valueOf(((C2177Uy) obj).e.a);
            case TYPE_SINT32_VALUE:
                RO1 ro1 = (RO1) obj;
                if (ro1.b != 7 && !ro1.a.e.i()) {
                    r0 = true;
                }
                return Boolean.valueOf(r0);
            case TYPE_SINT64_VALUE:
                return Integer.valueOf(AbstractC8195vw.C(((RO1) obj).b));
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                return Boolean.valueOf(!((RO1) obj).a.h);
            case 20:
                return Boolean.valueOf(!((RO1) obj).a.b());
            case 21:
                return Long.valueOf(((RO1) obj).a.e.c());
            case 22:
                return Integer.valueOf(((RO1) obj).a.e.b);
            case 23:
                return Integer.valueOf(((RO1) obj).a.e.a);
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                return Long.valueOf(((Number) obj).longValue());
            case 25:
                return Long.valueOf(((Number) obj).longValue());
            case 26:
                return AbstractC4244g8.j("l", ((Number) obj).intValue());
            case 27:
                return Boolean.valueOf(KZ2.b((String) obj) != null);
            case 28:
                return Long.valueOf(((Number) obj).longValue());
            default:
                ((Number) obj).longValue();
                return c0589Fq2;
        }
    }
}
