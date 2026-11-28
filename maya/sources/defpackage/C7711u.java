package defpackage;

import android.os.Looper;
import android.view.Choreographer;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

/* renamed from: u, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7711u extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public static final C7711u P = new C7711u(0, 0);
    public static final C7711u Q = new C7711u(0, 1);
    public static final C7711u R = new C7711u(0, 2);
    public static final C7711u S = new C7711u(0, 3);
    public static final C7711u T = new C7711u(0, 4);
    public static final C7711u U = new C7711u(0, 5);
    public static final C7711u V = new C7711u(0, 6);
    public static final C7711u W = new C7711u(0, 7);
    public static final C7711u X = new C7711u(0, 8);
    public static final C7711u Y = new C7711u(0, 9);
    public static final C7711u Z = new C7711u(0, 10);
    public static final C7711u a0 = new C7711u(0, 11);
    public static final C7711u b0 = new C7711u(0, 12);
    public static final C7711u c0 = new C7711u(0, 13);
    public static final C7711u d0 = new C7711u(0, 14);
    public static final C7711u e0 = new C7711u(0, 15);
    public static final C7711u f0 = new C7711u(0, 16);
    public static final C7711u g0 = new C7711u(0, 17);
    public static final C7711u h0 = new C7711u(0, 18);
    public static final C7711u i0 = new C7711u(0, 19);
    public static final C7711u j0 = new C7711u(0, 20);
    public static final C7711u k0 = new C7711u(0, 21);
    public static final C7711u l0 = new C7711u(0, 22);
    public static final C7711u m0 = new C7711u(0, 23);
    public static final C7711u n0 = new C7711u(0, 24);
    public static final C7711u o0 = new C7711u(0, 25);
    public static final C7711u p0 = new C7711u(0, 26);
    public static final C7711u q0 = new C7711u(0, 27);
    public static final C7711u r0 = new C7711u(0, 28);
    public static final C7711u s0 = new C7711u(0, 29);
    public final /* synthetic */ int O;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7711u(int i, int i2) {
        super(i);
        this.O = i2;
    }

    /* JADX WARN: Type inference failed for: r1v12, types: [vd2, Jf0] */
    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        Choreographer choreographer;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        switch (this.O) {
            case 0:
                return AbstractC6217o03.g(Boolean.FALSE, C7562tO2.d0);
            case 1:
                return AbstractC6217o03.g(Boolean.FALSE, C7562tO2.d0);
            case 2:
                return c0589Fq2;
            case 3:
                DE1.N.getClass();
                return Integer.valueOf(DE1.O.f(2147418112) + 65536);
            case 4:
                return UUID.randomUUID().toString();
            case 5:
                return c0589Fq2;
            case 6:
                return Long.valueOf(System.currentTimeMillis());
            case 7:
                return Executors.newSingleThreadScheduledExecutor(new ThreadFactoryC2720a3(1));
            case 8:
                C0764Hi1 c0764Hi1 = new C0764Hi1();
                TimeUnit timeUnit = TimeUnit.SECONDS;
                c0764Hi1.b(20L, timeUnit);
                c0764Hi1.d(45L, timeUnit);
                c0764Hi1.e(60L, timeUnit);
                return new C0868Ii1(c0764Hi1);
            case 9:
                List list = O7.q;
                C0764Hi1 a = LR2.e().a();
                a.a(8000L, TimeUnit.MILLISECONDS);
                return new C0868Ii1(a);
            case 10:
                C5744m71 c5744m71 = C2586Yw0.a;
                C0764Hi1 a2 = C2586Yw0.c().a();
                TimeUnit timeUnit2 = TimeUnit.MILLISECONDS;
                a2.b(15000L, timeUnit2);
                a2.d(15000L, timeUnit2);
                a2.e(15000L, timeUnit2);
                a2.a(15000L, timeUnit2);
                a2.f = false;
                return new C0868Ii1(a2);
            case 11:
                AndroidCompositionLocals_androidKt.b("LocalConfiguration");
                throw null;
            case 12:
                AndroidCompositionLocals_androidKt.b("LocalContext");
                throw null;
            case TYPE_UINT32_VALUE:
                AndroidCompositionLocals_androidKt.b("LocalImageVectorCache");
                throw null;
            case TYPE_ENUM_VALUE:
                AndroidCompositionLocals_androidKt.b("LocalResourceIdCache");
                throw null;
            case 15:
                AndroidCompositionLocals_androidKt.b("LocalSavedStateRegistryOwner");
                throw null;
            case 16:
                AndroidCompositionLocals_androidKt.b("LocalView");
                throw null;
            case TYPE_SINT32_VALUE:
                return UUID.randomUUID();
            case TYPE_SINT64_VALUE:
                return "DEFAULT_TEST_TAG";
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                return UUID.randomUUID();
            case 20:
                if (Looper.myLooper() == Looper.getMainLooper()) {
                    choreographer = Choreographer.getInstance();
                } else {
                    RV rv = AbstractC7349sY.a;
                    choreographer = (Choreographer) KX2.f(AbstractC5315kP0.a, new AbstractC8122vd2(2, null));
                }
                C7365sc c7365sc = new C7365sc(choreographer, DT2.b(Looper.getMainLooper()));
                return AbstractC6588pV.c(c7365sc, c7365sc.X);
            case 25:
                C0030Ah.N.f("settings");
            case 21:
            case 22:
            case 23:
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                return c0589Fq2;
            case 26:
                C0764Hi1 c0764Hi12 = new C0764Hi1();
                TimeUnit timeUnit3 = TimeUnit.SECONDS;
                c0764Hi12.b(12L, timeUnit3);
                return AbstractC8195vw.d(c0764Hi12, 20L, timeUnit3, c0764Hi12);
            case 27:
                C0764Hi1 c0764Hi13 = new C0764Hi1();
                TimeUnit timeUnit4 = TimeUnit.SECONDS;
                c0764Hi13.b(20L, timeUnit4);
                return AbstractC8195vw.d(c0764Hi13, 60L, timeUnit4, c0764Hi13);
            case 28:
                C0764Hi1 c0764Hi14 = new C0764Hi1();
                TimeUnit timeUnit5 = TimeUnit.SECONDS;
                c0764Hi14.b(10L, timeUnit5);
                return AbstractC8195vw.d(c0764Hi14, 15L, timeUnit5, c0764Hi14);
            default:
                return null;
        }
    }
}
