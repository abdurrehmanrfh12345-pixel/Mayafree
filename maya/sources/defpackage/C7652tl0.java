package defpackage;

import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.util.Arrays;
import org.json.JSONObject;

/* renamed from: tl0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7652tl0 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public static final C7652tl0 P = new C7652tl0(1, 0);
    public static final C7652tl0 Q = new C7652tl0(1, 1);
    public static final C7652tl0 R = new C7652tl0(1, 2);
    public static final C7652tl0 S = new C7652tl0(1, 3);
    public static final C7652tl0 T = new C7652tl0(1, 4);
    public static final C7652tl0 U = new C7652tl0(1, 5);
    public static final C7652tl0 V = new C7652tl0(1, 6);
    public static final C7652tl0 W = new C7652tl0(1, 7);
    public static final C7652tl0 X = new C7652tl0(1, 8);
    public static final C7652tl0 Y = new C7652tl0(1, 9);
    public static final C7652tl0 Z = new C7652tl0(1, 10);
    public static final C7652tl0 a0 = new C7652tl0(1, 11);
    public static final C7652tl0 b0 = new C7652tl0(1, 12);
    public static final C7652tl0 c0 = new C7652tl0(1, 13);
    public static final C7652tl0 d0 = new C7652tl0(1, 14);
    public static final C7652tl0 e0 = new C7652tl0(1, 15);
    public static final C7652tl0 f0 = new C7652tl0(1, 16);
    public static final C7652tl0 g0 = new C7652tl0(1, 17);
    public static final C7652tl0 h0 = new C7652tl0(1, 18);
    public static final C7652tl0 i0 = new C7652tl0(1, 19);
    public static final C7652tl0 j0 = new C7652tl0(1, 20);
    public static final C7652tl0 k0 = new C7652tl0(1, 21);
    public static final C7652tl0 l0 = new C7652tl0(1, 22);
    public static final C7652tl0 m0 = new C7652tl0(1, 23);
    public static final C7652tl0 n0 = new C7652tl0(1, 24);
    public static final C7652tl0 o0 = new C7652tl0(1, 25);
    public static final C7652tl0 p0 = new C7652tl0(1, 26);
    public static final C7652tl0 q0 = new C7652tl0(1, 27);
    public static final C7652tl0 r0 = new C7652tl0(1, 28);
    public static final C7652tl0 s0 = new C7652tl0(1, 29);
    public final /* synthetic */ int O;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7652tl0(int i, int i2) {
        super(i);
        this.O = i2;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        long j;
        C4526hF2 c4526hF2;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        switch (this.O) {
            case 0:
                InterfaceC2712a10 interfaceC2712a10 = (InterfaceC2712a10) obj;
                float B = interfaceC2712a10.B(AbstractC0443Eg0.Z);
                float c = (C5716m02.c(interfaceC2712a10.d()) / 2.0f) - (B / 2.0f);
                float max = ((float) (c * 6.283185307179586d)) / Math.max(4, AbstractC4078fT0.e(r5 / (5.0f * B)));
                interfaceC2712a10.D(C0651Gg0.h, c, (r19 & 4) != 0 ? interfaceC2712a10.Y() : HO2.a(C5716m02.d(interfaceC2712a10.d()) / 2.0f, C5716m02.b(interfaceC2712a10.d()) / 2.0f), 1.0f, (r19 & 16) != 0 ? C1770Ra0.a : new C2500Ya2(B, 0.0f, 0, 0, C7562tO2.n(new float[]{0.6f * max, max * 0.4f}), 14), null, 3);
                return c0589Fq2;
            case 1:
                AbstractC9081zT1.d((C6332oT1) obj);
                return c0589Fq2;
            case 2:
                AbstractC9081zT1.d((C6332oT1) obj);
                return c0589Fq2;
            case 3:
                AbstractC9081zT1.d((C6332oT1) obj);
                return c0589Fq2;
            case 4:
                AbstractC9081zT1.d((C6332oT1) obj);
                return c0589Fq2;
            case 5:
                return c0589Fq2;
            case 6:
                AbstractC9081zT1.d((C6332oT1) obj);
                return c0589Fq2;
            case 7:
                AbstractC9081zT1.d((C6332oT1) obj);
                return c0589Fq2;
            case 8:
                WA0[] wa0Arr = AbstractC9081zT1.a;
                AT1 at1 = C8581xT1.j;
                WA0 wa0 = AbstractC9081zT1.a[3];
                at1.a((C6332oT1) obj, new C3040bK0());
                return c0589Fq2;
            case 9:
                return c0589Fq2;
            case 10:
                return c0589Fq2;
            case 11:
                AbstractC9081zT1.d((C6332oT1) obj);
                return c0589Fq2;
            case 12:
                InterfaceC2712a10 interfaceC2712a102 = (InterfaceC2712a10) obj;
                float d = C5716m02.d(interfaceC2712a102.d());
                float b = C5716m02.b(interfaceC2712a102.d());
                C0526Fb a = TS2.a();
                a.i(0.0f, 0.0f);
                a.h(d, 0.0f);
                float f = 0.4f * b;
                a.h(d, f);
                float f2 = 0.58f * b;
                a.h(0.0f, f2);
                a.e();
                C0526Fb a2 = TS2.a();
                a2.i(0.0f, f2);
                a2.h(d, f);
                a2.h(d, b);
                a2.h(0.0f, b);
                a2.e();
                InterfaceC2712a10.O(interfaceC2712a102, a, C0651Gg0.f0, null, 60);
                InterfaceC2712a10.O(interfaceC2712a102, a2, C0651Gg0.g0, null, 60);
                float f3 = b * 0.49f;
                float B2 = interfaceC2712a102.B(AbstractC0443Eg0.x0);
                float B3 = interfaceC2712a102.B(10);
                long a3 = HO2.a(d / 2.0f, f3);
                C4526hF2 F = interfaceC2712a102.F();
                long C = F.C();
                F.t().o();
                try {
                    ((CP) F.O).A(-12.5f, a3);
                    long j2 = C0651Gg0.n;
                    long a4 = HO2.a(-B3, f3 - (B2 / 2.0f));
                    long a5 = KZ2.a((2 * B3) + d, B2);
                    j = C;
                    c4526hF2 = F;
                    try {
                        InterfaceC2712a10.b0(interfaceC2712a102, j2, a4, a5, 0.0f, null, 120);
                        AbstractC5894mj.r(c4526hF2, j);
                        return c0589Fq2;
                    } catch (Throwable th) {
                        th = th;
                        AbstractC5894mj.r(c4526hF2, j);
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    j = C;
                    c4526hF2 = F;
                }
            case TYPE_UINT32_VALUE:
                AbstractC9081zT1.d((C6332oT1) obj);
                return c0589Fq2;
            case TYPE_ENUM_VALUE:
                WA0[] wa0Arr2 = AbstractC9081zT1.a;
                AT1 at12 = C8581xT1.j;
                WA0 wa02 = AbstractC9081zT1.a[3];
                at12.a((C6332oT1) obj, new C3040bK0());
                return c0589Fq2;
            case 15:
                return c0589Fq2;
            case 16:
                C1727Qp1 c1727Qp1 = (C1727Qp1) obj;
                return (((Boolean) c1727Qp1.N).booleanValue() ? "Maya: " : "User: ").concat(AbstractC1564Pa2.p0(220, AbstractC1564Pa2.s0((String) c1727Qp1.O).toString().replace('\n', ' ')));
            case TYPE_SINT32_VALUE:
                return AbstractC2292Wa2.k(10, (String) ((C3577dT0) obj).a().get(1));
            case TYPE_SINT64_VALUE:
                return Boolean.valueOf(((Number) obj).intValue() > 480);
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                return AbstractC2292Wa2.k(10, (String) ((C3577dT0) obj).a().get(1));
            case 20:
                return c0589Fq2;
            case 21:
                return ((C3577dT0) obj).a.group();
            case 22:
                return c0589Fq2;
            case 23:
                return c0589Fq2;
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                return Boolean.valueOf(new JSONObject((String) obj).getInt("v") == 1);
            case 25:
                C1727Qp1 c1727Qp12 = (C1727Qp1) obj;
                return c1727Qp12.N + ": " + ((C0495Et0) c1727Qp12.O).a;
            case 26:
                AbstractC3184bu0.a((String) obj);
                return Boolean.TRUE;
            case 27:
                return c0589Fq2;
            case 28:
                return ((C8610xa2) obj).b;
            default:
                return String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(((Number) obj).byteValue())}, 1));
        }
    }
}
