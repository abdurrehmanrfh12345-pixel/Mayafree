package defpackage;

import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.time.LocalDate;
import java.util.LinkedHashMap;

/* renamed from: cP, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3309cP extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public static final C3309cP P = new C3309cP(0, 0);
    public static final C3309cP Q = new C3309cP(0, 1);
    public static final C3309cP R = new C3309cP(0, 2);
    public static final C3309cP S = new C3309cP(0, 3);
    public static final C3309cP T = new C3309cP(0, 4);
    public static final C3309cP U = new C3309cP(0, 5);
    public static final C3309cP V = new C3309cP(0, 6);
    public static final C3309cP W = new C3309cP(0, 7);
    public static final C3309cP X = new C3309cP(0, 8);
    public static final C3309cP Y = new C3309cP(0, 9);
    public static final C3309cP Z = new C3309cP(0, 10);
    public static final C3309cP a0 = new C3309cP(0, 11);
    public static final C3309cP b0 = new C3309cP(0, 12);
    public static final C3309cP c0 = new C3309cP(0, 13);
    public static final C3309cP d0 = new C3309cP(0, 14);
    public static final C3309cP e0 = new C3309cP(0, 15);
    public static final C3309cP f0 = new C3309cP(0, 16);
    public static final C3309cP g0 = new C3309cP(0, 17);
    public static final C3309cP h0 = new C3309cP(0, 18);
    public static final C3309cP i0 = new C3309cP(0, 19);
    public static final C3309cP j0 = new C3309cP(0, 20);
    public static final C3309cP k0 = new C3309cP(0, 21);
    public static final C3309cP l0 = new C3309cP(0, 22);
    public static final C3309cP m0 = new C3309cP(0, 23);
    public static final C3309cP n0 = new C3309cP(0, 24);
    public static final C3309cP o0 = new C3309cP(0, 25);
    public static final C3309cP p0 = new C3309cP(0, 26);
    public static final C3309cP q0 = new C3309cP(0, 27);
    public static final C3309cP r0 = new C3309cP(0, 28);
    public static final C3309cP s0 = new C3309cP(0, 29);
    public final /* synthetic */ int O;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3309cP(int i, int i2) {
        super(i);
        this.O = i2;
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        switch (this.O) {
            case 0:
                AbstractC3560dP.b("LocalHapticFeedback");
                throw null;
            case 1:
                AbstractC3560dP.b("LocalInputManager");
                throw null;
            case 2:
                AbstractC3560dP.b("LocalLayoutDirection");
                throw null;
            case 3:
                return null;
            case 4:
                return Boolean.FALSE;
            case 5:
            case 6:
                return null;
            case 7:
                AbstractC3560dP.b("LocalTextToolbar");
                throw null;
            case 8:
                AbstractC3560dP.b("LocalUriHandler");
                throw null;
            case 9:
                AbstractC3560dP.b("LocalViewConfiguration");
                throw null;
            case 10:
                AbstractC3560dP.b("LocalWindowInfo");
                throw null;
            case 11:
                ZE2.d("Unexpected call to default provider");
                throw null;
            case 12:
                return new ZK(ZK.b);
            case TYPE_UINT32_VALUE:
                return Boolean.FALSE;
            case TYPE_ENUM_VALUE:
                return Boolean.FALSE;
            case 15:
                return new LinkedHashMap();
            case 16:
                return Long.valueOf(System.currentTimeMillis());
            case TYPE_SINT32_VALUE:
                return Boolean.TRUE;
            case TYPE_SINT64_VALUE:
                C0021Ae2 c0021Ae2 = AbstractC4723i20.a;
                byte[] bArr = new byte[8640];
                double d = 0.0d;
                for (int i = 0; i < 4320; i++) {
                    double d2 = i / 4320;
                    d += (((d2 * 80.0d) + 480.0d) * 6.283185307179586d) / 24000;
                    int l = BU2.l((int) ((((Math.sin(2.0d * d) * 0.22d) + Math.sin(d)) / 1.22d) * (0.5d - (Math.cos(d2 * 6.283185307179586d) * 0.5d)) * 0.1d * 32767), -32768, 32767);
                    int i2 = i * 2;
                    bArr[i2] = (byte) (l & 255);
                    bArr[i2 + 1] = (byte) ((l >> 8) & 255);
                }
                return bArr;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                return Boolean.TRUE;
            case 20:
                C6383og0 c6383og0 = C6383og0.a;
                C6383og0.b();
                return C0589Fq2.a;
            case 21:
                return Boolean.FALSE;
            case 22:
                return C0589Fq2.a;
            case 23:
                synchronized (C8246w80.a) {
                    C8246w80.e(Long.MAX_VALUE, "settings");
                }
                return C0589Fq2.a;
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                Y80.a();
                return C0589Fq2.a;
            case 25:
                return null;
            case 26:
                return Boolean.FALSE;
            case 27:
                return C0589Fq2.a;
            case 28:
                return LocalDate.now().toString();
            default:
                return AbstractC6217o03.g("ludo", C7562tO2.d0);
        }
    }
}
