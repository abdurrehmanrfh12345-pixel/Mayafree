package defpackage;

import com.getmaya.android.core.MayaForegroundService;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.security.SecureRandom;
import java.util.concurrent.TimeUnit;

/* renamed from: ws, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8429ws extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public static final C8429ws P = new C8429ws(0, 0);
    public static final C8429ws Q = new C8429ws(0, 1);
    public static final C8429ws R = new C8429ws(0, 2);
    public static final C8429ws S = new C8429ws(0, 3);
    public static final C8429ws T = new C8429ws(0, 4);
    public static final C8429ws U = new C8429ws(0, 5);
    public static final C8429ws V = new C8429ws(0, 6);
    public static final C8429ws W = new C8429ws(0, 7);
    public static final C8429ws X = new C8429ws(0, 8);
    public static final C8429ws Y = new C8429ws(0, 9);
    public static final C8429ws Z = new C8429ws(0, 10);
    public static final C8429ws a0 = new C8429ws(0, 11);
    public static final C8429ws b0 = new C8429ws(0, 12);
    public static final C8429ws c0 = new C8429ws(0, 13);
    public static final C8429ws d0 = new C8429ws(0, 14);
    public static final C8429ws e0 = new C8429ws(0, 15);
    public static final C8429ws f0 = new C8429ws(0, 16);
    public static final C8429ws g0 = new C8429ws(0, 17);
    public static final C8429ws h0 = new C8429ws(0, 18);
    public static final C8429ws i0 = new C8429ws(0, 19);
    public static final C8429ws j0 = new C8429ws(0, 20);
    public static final C8429ws k0 = new C8429ws(0, 21);
    public static final C8429ws l0 = new C8429ws(0, 22);
    public static final C8429ws m0 = new C8429ws(0, 23);
    public static final C8429ws n0 = new C8429ws(0, 24);
    public static final C8429ws o0 = new C8429ws(0, 25);
    public static final C8429ws p0 = new C8429ws(0, 26);
    public static final C8429ws q0 = new C8429ws(0, 27);
    public static final C8429ws r0 = new C8429ws(0, 28);
    public static final C8429ws s0 = new C8429ws(0, 29);
    public final /* synthetic */ int O;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C8429ws(int i, int i2) {
        super(i);
        this.O = i2;
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        int i = 1;
        int i2 = 0;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        CS cs = null;
        switch (this.O) {
            case 0:
                MV0.d.i(null);
                return c0589Fq2;
            case 1:
                return AbstractC6217o03.g("", C7562tO2.d0);
            case 2:
                return AbstractC6217o03.g(Boolean.FALSE, C7562tO2.d0);
            case 3:
                return AbstractC6217o03.g(Boolean.FALSE, C7562tO2.d0);
            case 4:
                C0764Hi1 c0764Hi1 = new C0764Hi1();
                c0764Hi1.b(2L, TimeUnit.SECONDS);
                c0764Hi1.a(3000L, TimeUnit.MILLISECONDS);
                return new C0868Ii1(c0764Hi1);
            case 5:
                int i3 = AbstractC1333Mv.a;
                byte[] bArr = new byte[6];
                new SecureRandom().nextBytes(bArr);
                return AbstractC6140ni.y(bArr, "", null, null, C2908ao.e0, 30);
            case 6:
                return Long.valueOf(C2748aA.g.g(0, 600) + 700);
            case 7:
                return new C3606da1(16);
            case 8:
                return new C3606da1(17);
            case 9:
                return new C3606da1(16);
            case 10:
                return new C3606da1(16);
            case 11:
                return AbstractC5717m03.i(0);
            case 12:
                C5520lE c5520lE = C5520lE.a;
                F82 f82 = C5520lE.r;
                if (f82 != null) {
                    f82.g(null);
                }
                c5520lE.B(C8265wD.a);
                return c0589Fq2;
            case TYPE_UINT32_VALUE:
                C5520lE c5520lE2 = C5520lE.a;
                C5520lE.i(new C3019bF(i, i2, cs));
                return c0589Fq2;
            case TYPE_ENUM_VALUE:
                C5520lE c5520lE3 = C5520lE.a;
                C5520lE.i(new C3019bF(i, 3, cs));
                return c0589Fq2;
            case 15:
                C5520lE c5520lE4 = C5520lE.a;
                C5520lE.i(new C3019bF(i, 4, cs));
                return c0589Fq2;
            case 16:
                return Boolean.FALSE;
            case TYPE_SINT32_VALUE:
                return AbstractC4798iL.e();
            case TYPE_SINT64_VALUE:
                return Boolean.TRUE;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                C3160bo0 c3160bo0 = MayaForegroundService.p5;
                M92 m92 = MayaForegroundService.X6;
                H30 h30 = H30.N;
                m92.getClass();
                m92.j(null, h30);
                return c0589Fq2;
            case 20:
                return new UD0(2, 0, true);
            case 21:
            case 22:
                return null;
            case 23:
                AbstractC3560dP.b("LocalAutofillTree");
                throw null;
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                AbstractC3560dP.b("LocalClipboardManager");
                throw null;
            case 25:
                AbstractC3560dP.b("LocalDensity");
                throw null;
            case 26:
                AbstractC3560dP.b("LocalFocusManager");
                throw null;
            case 27:
                AbstractC3560dP.b("LocalFontFamilyResolver");
                throw null;
            case 28:
                AbstractC3560dP.b("LocalFontLoader");
                throw null;
            default:
                AbstractC3560dP.b("LocalGraphicsContext");
                throw null;
        }
    }
}
