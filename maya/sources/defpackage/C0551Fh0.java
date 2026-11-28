package defpackage;

import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.io.File;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Locale;
import java.util.Set;

/* renamed from: Fh0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0551Fh0 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public static final C0551Fh0 P = new C0551Fh0(1, 0);
    public static final C0551Fh0 Q = new C0551Fh0(1, 1);
    public static final C0551Fh0 R = new C0551Fh0(1, 2);
    public static final C0551Fh0 S = new C0551Fh0(1, 3);
    public static final C0551Fh0 T = new C0551Fh0(1, 4);
    public static final C0551Fh0 U = new C0551Fh0(1, 5);
    public static final C0551Fh0 V = new C0551Fh0(1, 6);
    public static final C0551Fh0 W = new C0551Fh0(1, 7);
    public static final C0551Fh0 X = new C0551Fh0(1, 8);
    public static final C0551Fh0 Y = new C0551Fh0(1, 9);
    public static final C0551Fh0 Z = new C0551Fh0(1, 10);
    public static final C0551Fh0 a0 = new C0551Fh0(1, 11);
    public static final C0551Fh0 b0 = new C0551Fh0(1, 12);
    public static final C0551Fh0 c0 = new C0551Fh0(1, 13);
    public static final C0551Fh0 d0 = new C0551Fh0(1, 14);
    public static final C0551Fh0 e0 = new C0551Fh0(1, 15);
    public static final C0551Fh0 f0 = new C0551Fh0(1, 16);
    public static final C0551Fh0 g0 = new C0551Fh0(1, 17);
    public static final C0551Fh0 h0 = new C0551Fh0(1, 18);
    public static final C0551Fh0 i0 = new C0551Fh0(1, 19);
    public static final C0551Fh0 j0 = new C0551Fh0(1, 20);
    public static final C0551Fh0 k0 = new C0551Fh0(1, 21);
    public static final C0551Fh0 l0 = new C0551Fh0(1, 22);
    public static final C0551Fh0 m0 = new C0551Fh0(1, 23);
    public static final C0551Fh0 n0 = new C0551Fh0(1, 24);
    public static final C0551Fh0 o0 = new C0551Fh0(1, 25);
    public static final C0551Fh0 p0 = new C0551Fh0(1, 26);
    public static final C0551Fh0 q0 = new C0551Fh0(1, 27);
    public static final C0551Fh0 r0 = new C0551Fh0(1, 28);
    public static final C0551Fh0 s0 = new C0551Fh0(1, 29);
    public final /* synthetic */ int O;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0551Fh0(int i, int i2) {
        super(i);
        this.O = i2;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        switch (this.O) {
            case 0:
                return String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(((Number) obj).byteValue())}, 1));
            case 1:
                C5744m71 c5744m71 = C8890yi0.b;
                return q13.r((String) obj);
            case 2:
                return Boolean.valueOf(!AbstractC2396Xa2.m((String) obj, "/", false));
            case 3:
                return ((String) obj).toLowerCase(Locale.ROOT);
            case 4:
                return AbstractC1564Pa2.s0((String) obj).toString();
            case 5:
                return Boolean.valueOf(((String) obj).length() > 0);
            case 6:
                return String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(((Number) obj).byteValue())}, 1));
            case 7:
                File file = (File) obj;
                if (!TX2.b(file.getName(), ".git")) {
                    Set set = C3891ej0.b;
                    if (!(set instanceof Collection) || !set.isEmpty()) {
                        Iterator it = set.iterator();
                        while (it.hasNext()) {
                            if (TX2.b(file.getName(), (String) it.next())) {
                            }
                        }
                    }
                    r1 = true;
                }
                return Boolean.valueOf(r1);
            case 8:
                return Boolean.valueOf(!TX2.b(((File) obj).getName(), ".git"));
            case 9:
                return ((C3390cj0) obj).a;
            case 10:
                return c0589Fq2;
            case 11:
                InterfaceC2712a10.b0((InterfaceC2712a10) obj, ZK.g, 0L, 0L, 0.0f, null, 126);
                return c0589Fq2;
            case 12:
                return ((TC0) obj).b;
            case TYPE_UINT32_VALUE:
                ((Number) obj).intValue();
                return c0589Fq2;
            case TYPE_ENUM_VALUE:
                return String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(((Number) obj).byteValue())}, 1));
            case 15:
                return String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(((Number) obj).byteValue())}, 1));
            case 16:
                return c0589Fq2;
            case TYPE_SINT32_VALUE:
                return c0589Fq2;
            case TYPE_SINT64_VALUE:
                InterfaceC2712a10 interfaceC2712a10 = (InterfaceC2712a10) obj;
                AbstractC4833iT2.i(interfaceC2712a10, 1.0f, 1.0f, 76.0f, 76.0f, 6.0f, C0651Gg0.V);
                AbstractC4833iT2.i(interfaceC2712a10, 7.0f, 7.0f, 64.0f, 64.0f, 3.0f, C0651Gg0.W);
                long j = C0651Gg0.X;
                AbstractC4833iT2.k(interfaceC2712a10, 11.0f, 11.0f, 5.0f, j);
                AbstractC4833iT2.k(interfaceC2712a10, 67.0f, 11.0f, 5.0f, j);
                AbstractC4833iT2.k(interfaceC2712a10, 11.0f, 67.0f, 5.0f, j);
                AbstractC4833iT2.k(interfaceC2712a10, 67.0f, 67.0f, 5.0f, j);
                interfaceC2712a10.D(C0651Gg0.S, 12.0f, (r19 & 4) != 0 ? interfaceC2712a10.Y() : HO2.a(39.0f, 39.0f), 1.0f, (r19 & 16) != 0 ? C1770Ra0.a : new C2500Ya2(1.5f, 0.0f, 0, 0, null, 30), null, 3);
                AbstractC4833iT2.k(interfaceC2712a10, 39.0f, 39.0f, 4.0f, C0651Gg0.Y);
                long j2 = C0651Gg0.Z;
                AbstractC4833iT2.k(interfaceC2712a10, 31.0f, 35.0f, 4.0f, j2);
                AbstractC4833iT2.j(interfaceC2712a10, 47.0f, 35.0f);
                AbstractC4833iT2.j(interfaceC2712a10, 35.0f, 46.0f);
                AbstractC4833iT2.k(interfaceC2712a10, 44.0f, 46.0f, 4.0f, j2);
                AbstractC4833iT2.k(interfaceC2712a10, 39.0f, 62.0f, 5.0f, C0651Gg0.b0);
                return c0589Fq2;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                return c0589Fq2;
            case 20:
                return c0589Fq2;
            case 21:
                return c0589Fq2;
            case 22:
                return c0589Fq2;
            case 23:
                return c0589Fq2;
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                InterfaceC2712a10 interfaceC2712a102 = (InterfaceC2712a10) obj;
                float B = interfaceC2712a102.B(1);
                InterfaceC2712a10.b0(interfaceC2712a102, C0651Gg0.g, HO2.a(0.0f, C5716m02.b(interfaceC2712a102.d()) - B), KZ2.a(C5716m02.d(interfaceC2712a102.d()), B), 0.0f, null, 120);
                return c0589Fq2;
            case 25:
                AbstractC9081zT1.d((C6332oT1) obj);
                return c0589Fq2;
            case 26:
                InterfaceC2712a10 interfaceC2712a103 = (InterfaceC2712a10) obj;
                InterfaceC2712a10.b0(interfaceC2712a103, C0651Gg0.g, 0L, KZ2.a(C5716m02.d(interfaceC2712a103.d()), interfaceC2712a103.B(1)), 0.0f, null, 120);
                return c0589Fq2;
            case 27:
                AbstractC9081zT1.d((C6332oT1) obj);
                return c0589Fq2;
            case 28:
                AbstractC9081zT1.d((C6332oT1) obj);
                return c0589Fq2;
            default:
                C1750Qv0 c1750Qv0 = (C1750Qv0) obj;
                C7402sl0.c(c1750Qv0, C7402sl0.a(12.0f, 12.0f, 9.0f), 2.0f);
                C7402sl0.c(c1750Qv0, "M8.5 14.5c1 1.3 2.2 2 3.5 2s2.5-.7 3.5-2", 2.0f);
                Iterator it2 = TK.m(Float.valueOf(9.0f), Float.valueOf(15.0f)).iterator();
                while (it2.hasNext()) {
                    float floatValue = ((Number) it2.next()).floatValue();
                    C7402sl0.b(c1750Qv0, C7402sl0.a(floatValue, 10.0f, 0.8f));
                    C7402sl0.c(c1750Qv0, C7402sl0.a(floatValue, 10.0f, 0.8f), 2.0f);
                }
                return c0589Fq2;
        }
    }
}
