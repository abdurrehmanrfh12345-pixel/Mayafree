package defpackage;

import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: Ng0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1378Ng0 extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public static final C1378Ng0 P = new C1378Ng0(0, 0);
    public static final C1378Ng0 Q = new C1378Ng0(0, 1);
    public static final C1378Ng0 R = new C1378Ng0(0, 2);
    public static final C1378Ng0 S = new C1378Ng0(0, 3);
    public static final C1378Ng0 T = new C1378Ng0(0, 4);
    public static final C1378Ng0 U = new C1378Ng0(0, 5);
    public static final C1378Ng0 V = new C1378Ng0(0, 6);
    public static final C1378Ng0 W = new C1378Ng0(0, 7);
    public static final C1378Ng0 X = new C1378Ng0(0, 8);
    public static final C1378Ng0 Y = new C1378Ng0(0, 9);
    public static final C1378Ng0 Z = new C1378Ng0(0, 10);
    public static final C1378Ng0 a0 = new C1378Ng0(0, 11);
    public static final C1378Ng0 b0 = new C1378Ng0(0, 12);
    public static final C1378Ng0 c0 = new C1378Ng0(0, 13);
    public static final C1378Ng0 d0 = new C1378Ng0(0, 14);
    public static final C1378Ng0 e0 = new C1378Ng0(0, 15);
    public static final C1378Ng0 f0 = new C1378Ng0(0, 16);
    public static final C1378Ng0 g0 = new C1378Ng0(0, 17);
    public static final C1378Ng0 h0 = new C1378Ng0(0, 18);
    public static final C1378Ng0 i0 = new C1378Ng0(0, 19);
    public static final C1378Ng0 j0 = new C1378Ng0(0, 20);
    public static final C1378Ng0 k0 = new C1378Ng0(0, 21);
    public static final C1378Ng0 l0 = new C1378Ng0(0, 22);
    public static final C1378Ng0 m0 = new C1378Ng0(0, 23);
    public static final C1378Ng0 n0 = new C1378Ng0(0, 24);
    public static final C1378Ng0 o0 = new C1378Ng0(0, 25);
    public static final C1378Ng0 p0 = new C1378Ng0(0, 26);
    public static final C1378Ng0 q0 = new C1378Ng0(0, 27);
    public static final C1378Ng0 r0 = new C1378Ng0(0, 28);
    public static final C1378Ng0 s0 = new C1378Ng0(0, 29);
    public final /* synthetic */ int O;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1378Ng0(int i, int i2) {
        super(i);
        this.O = i2;
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        Object rk1;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        switch (this.O) {
            case 0:
                return Long.valueOf(System.currentTimeMillis());
            case 1:
                AtomicBoolean atomicBoolean = C2002Tg0.c;
                if (atomicBoolean.compareAndSet(false, true)) {
                    try {
                        rk1 = C2002Tg0.b.schedule(new Q9(), 2000L, TimeUnit.MILLISECONDS);
                    } catch (Throwable th) {
                        rk1 = new RK1(th);
                    }
                    if (SK1.a(rk1) != null) {
                        atomicBoolean.set(false);
                    }
                }
                return c0589Fq2;
            case 2:
                C0764Hi1 c0764Hi1 = new C0764Hi1();
                TimeUnit timeUnit = TimeUnit.SECONDS;
                c0764Hi1.b(15L, timeUnit);
                c0764Hi1.d(20L, timeUnit);
                c0764Hi1.a(30L, timeUnit);
                return new C0868Ii1(c0764Hi1);
            case 3:
                C0764Hi1 a = C5637lh0.b.a();
                TimeUnit timeUnit2 = TimeUnit.MILLISECONDS;
                a.a(12000L, timeUnit2);
                return AbstractC8195vw.d(a, 12000L, timeUnit2, a);
            case 4:
                C0764Hi1 c0764Hi12 = new C0764Hi1();
                TimeUnit timeUnit3 = TimeUnit.SECONDS;
                c0764Hi12.b(15L, timeUnit3);
                return AbstractC8195vw.d(c0764Hi12, 60L, timeUnit3, c0764Hi12);
            case 5:
                return Long.valueOf(System.currentTimeMillis());
            case 6:
                return Boolean.FALSE;
            case 7:
                return Boolean.FALSE;
            case 8:
                C0764Hi1 c0764Hi13 = new C0764Hi1();
                TimeUnit timeUnit4 = TimeUnit.SECONDS;
                c0764Hi13.b(15L, timeUnit4);
                return AbstractC8195vw.d(c0764Hi13, 30L, timeUnit4, c0764Hi13);
            case 9:
                C5744m71 c5744m71 = C8890yi0.b;
                C0764Hi1 a2 = q13.a().a();
                a2.h = false;
                a2.i = false;
                return new C0868Ii1(a2);
            case 10:
                C0764Hi1 a3 = C5637lh0.b.a();
                TimeUnit timeUnit5 = TimeUnit.SECONDS;
                a3.b(15L, timeUnit5);
                a3.d(20L, timeUnit5);
                a3.a(35L, timeUnit5);
                a3.h = false;
                a3.i = false;
                return new C0868Ii1(a3);
            case 11:
                C0764Hi1 c0764Hi14 = new C0764Hi1();
                TimeUnit timeUnit6 = TimeUnit.SECONDS;
                c0764Hi14.b(20L, timeUnit6);
                return AbstractC8195vw.d(c0764Hi14, 90L, timeUnit6, c0764Hi14);
            case 12:
                return C0551Fh0.h0;
            case TYPE_UINT32_VALUE:
                return new C80(5, AbstractC4833iT2.h("M29 66h22l-2-6H31z"), AbstractC4833iT2.h("M33 60c1-7 2-11 2-15-3-1-4-4-4-6 0-5 4-9 9-9 6 0 10 4 10 10 0 3-2 5-4 6 0 4 1 8 2 14z"));
            case TYPE_ENUM_VALUE:
                return new C1457Oa(16, TK.m(new C1727Qp1(AbstractC4833iT2.h("M39 39L32 32h14z"), new ZK(C0651Gg0.E)), new C1727Qp1(AbstractC4833iT2.h("M39 39l7-7v14z"), new ZK(C0651Gg0.G)), new C1727Qp1(AbstractC4833iT2.h("M39 39l7 7H32z"), new ZK(C0651Gg0.F)), new C1727Qp1(AbstractC4833iT2.h("M39 39l-7 7V32z"), new ZK(C0651Gg0.D))));
            case 15:
                return new C5480l4(AbstractC4833iT2.h("M1 20h76M1 39h76M1 58h76M20 1v76M39 1v76M58 1v76"), AbstractC4833iT2.h("M18 70L48 14M30 74L60 18"), AbstractC4833iT2.h("M21 63l12 6M25 55l12 6M29 47l12 6M33 39l12 6M37 31l12 6M41 23l12 6"), AbstractC4833iT2.h("M62 10c-12 4 2 14-10 20s-2 18-14 22-10 16-24 16"), 12);
            case 16:
                L62 l62 = C7402sl0.a;
                float f = 24;
                C1750Qv0 c1750Qv0 = new C1750Qv0("gz_back", f, f, 24.0f, 24.0f, 0L, 0, true, 96);
                C7402sl0.c(c1750Qv0, "M15 5l-7 7 7 7", 2.4f);
                return c1750Qv0.b();
            case TYPE_SINT32_VALUE:
                L62 l622 = C7402sl0.a;
                float f2 = 24;
                C1750Qv0 c1750Qv02 = new C1750Qv0("gz_forward", f2, f2, 24.0f, 24.0f, 0L, 0, true, 96);
                C7402sl0.c(c1750Qv02, "M9 5l7 7-7 7", 2.4f);
                return c1750Qv02.b();
            case TYPE_SINT64_VALUE:
                L62 l623 = C7402sl0.a;
                float f3 = 24;
                C1750Qv0 c1750Qv03 = new C1750Qv0("gz_friends", f3, f3, 24.0f, 24.0f, 0L, 0, false, 96);
                C7402sl0.c(c1750Qv03, C7402sl0.a(9.0f, 8.0f, 3.5f), 2.0f);
                C7402sl0.c(c1750Qv03, "M2.5 19c.8-3.4 3.3-5.2 6.5-5.2s5.7 1.8 6.5 5.2", 2.0f);
                C7402sl0.c(c1750Qv03, C7402sl0.a(17.0f, 9.0f, 2.6f), 2.0f);
                C7402sl0.c(c1750Qv03, "M16 13.9c2.6-.2 4.8 1.2 5.5 4.1", 2.0f);
                return c1750Qv03.b();
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                L62 l624 = C7402sl0.a;
                float f4 = 24;
                C1750Qv0 c1750Qv04 = new C1750Qv0("gz_more", f4, f4, 24.0f, 24.0f, 0L, 0, false, 96);
                C7402sl0.b(c1750Qv04, C7402sl0.a(12.0f, 5.0f, 2.0f));
                C7402sl0.b(c1750Qv04, C7402sl0.a(12.0f, 12.0f, 2.0f));
                C7402sl0.b(c1750Qv04, C7402sl0.a(12.0f, 19.0f, 2.0f));
                return c1750Qv04.b();
            case 20:
                L62 l625 = C7402sl0.a;
                float f5 = 24;
                C1750Qv0 c1750Qv05 = new C1750Qv0("gz_play", f5, f5, 24.0f, 24.0f, 0L, 0, false, 96);
                C7402sl0.b(c1750Qv05, "M7 4.5v15l13-7.5z");
                return c1750Qv05.b();
            case 21:
                L62 l626 = C7402sl0.a;
                float f6 = 24;
                C1750Qv0 c1750Qv06 = new C1750Qv0("gz_plus", f6, f6, 24.0f, 24.0f, 0L, 0, false, 96);
                C7402sl0.c(c1750Qv06, "M12 5v14M5 12h14", 2.4f);
                return c1750Qv06.b();
            case 22:
                L62 l627 = C7402sl0.a;
                float f7 = 24;
                C1750Qv0 c1750Qv07 = new C1750Qv0("gz_send", f7, f7, 24.0f, 24.0f, 0L, 0, true, 96);
                C7402sl0.b(c1750Qv07, "M3.5 11.2L20 4l-7.2 16.5-2.1-7.2z");
                return c1750Qv07.b();
            case 23:
                L62 l628 = C7402sl0.a;
                float f8 = 24;
                C1750Qv0 c1750Qv08 = new C1750Qv0("gz_shield", f8, f8, 24.0f, 24.0f, 0L, 0, false, 96);
                C7402sl0.c(c1750Qv08, "M12 3l8 3v6c0 5-3.5 8-8 9-4.5-1-8-4-8-9V6z", 2.0f);
                return c1750Qv08.b();
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                L62 l629 = C7402sl0.a;
                C0551Fh0 c0551Fh0 = C0551Fh0.s0;
                float f9 = 24;
                C1750Qv0 c1750Qv09 = new C1750Qv0("gz_smile", f9, f9, 24.0f, 24.0f, 0L, 0, false, 96);
                c0551Fh0.l(c1750Qv09);
                return c1750Qv09.b();
            case 25:
            case 26:
                return c0589Fq2;
            case 27:
                return H30.N;
            case 28:
                return C1099Ko0.a("O0vTfgGB6GW9WXKsxGM=");
            default:
                return C1099Ko0.a("M17UPQiN5z+3RX+sxmcTmnJByX8Jluw=");
        }
    }
}
