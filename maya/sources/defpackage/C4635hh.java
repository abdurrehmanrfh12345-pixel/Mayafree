package defpackage;

import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.time.format.DateTimeFormatter;

/* renamed from: hh, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4635hh extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ C2663Zp1 P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C4635hh(int i, C2663Zp1 c2663Zp1) {
        super(0);
        this.O = i;
        this.P = c2663Zp1;
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        boolean z = false;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        C2663Zp1 c2663Zp1 = this.P;
        switch (this.O) {
            case 0:
                AbstractC4244g8.o(1, c2663Zp1);
                return c0589Fq2;
            case 1:
                c2663Zp1.i(3);
                return c0589Fq2;
            case 2:
                JT2.j(c2663Zp1);
                return c0589Fq2;
            case 3:
                AbstractC4244g8.o(1, c2663Zp1);
                return c0589Fq2;
            case 4:
                GZ2.m(0, c2663Zp1);
                return c0589Fq2;
            case 5:
                if (c2663Zp1.h() != 0) {
                    GZ2.m(0, c2663Zp1);
                    z = true;
                }
                return Boolean.valueOf(z);
            case 6:
                GZ2.m(2, c2663Zp1);
                return c0589Fq2;
            case 7:
                GZ2.m(3, c2663Zp1);
                return c0589Fq2;
            case 8:
                GZ2.m(2, c2663Zp1);
                return c0589Fq2;
            case 9:
                GZ2.m(3, c2663Zp1);
                return c0589Fq2;
            case 10:
                c2663Zp1.i(0);
                return c0589Fq2;
            case 11:
                c2663Zp1.i(1);
                return c0589Fq2;
            case 12:
                c2663Zp1.i(2);
                return c0589Fq2;
            case TYPE_UINT32_VALUE:
                c2663Zp1.i(3);
                return c0589Fq2;
            case TYPE_ENUM_VALUE:
                AbstractC2961b03.b(c2663Zp1.h() + 1, c2663Zp1);
                return c0589Fq2;
            case 15:
                AbstractC5967n03.f(0, c2663Zp1);
                return c0589Fq2;
            case 16:
                AbstractC5967n03.f(1, c2663Zp1);
                return c0589Fq2;
            case TYPE_SINT32_VALUE:
                AbstractC5967n03.f(0, c2663Zp1);
                return c0589Fq2;
            case TYPE_SINT64_VALUE:
                DateTimeFormatter dateTimeFormatter = AbstractC8375we1.a;
                AbstractC4244g8.o(1, c2663Zp1);
                return c0589Fq2;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                AbstractC4244g8.o(1, c2663Zp1);
                return c0589Fq2;
            case 20:
                AbstractC7074rR2.s(c2663Zp1.h() + 1, c2663Zp1);
                return c0589Fq2;
            case 21:
                AbstractC7074rR2.s(c2663Zp1.h() + 1, c2663Zp1);
                return c0589Fq2;
            case 22:
                float f = AbstractC2842aX1.a;
                AbstractC4244g8.o(1, c2663Zp1);
                return c0589Fq2;
            case 23:
                AbstractC4244g8.o(1, c2663Zp1);
                return c0589Fq2;
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                AbstractC4244g8.o(1, c2663Zp1);
                return c0589Fq2;
            case 25:
                AbstractC4244g8.o(-1, c2663Zp1);
                return c0589Fq2;
            case 26:
                C9169zp1 c9169zp1 = AbstractC5466l02.a;
                AbstractC4244g8.o(1, c2663Zp1);
                return c0589Fq2;
            case 27:
                C9169zp1 c9169zp12 = AbstractC5466l02.a;
                AbstractC5466l02.f(c2663Zp1.h() + 1, c2663Zp1);
                return c0589Fq2;
            case 28:
                AbstractC5466l02.f(c2663Zp1.h() + 1, c2663Zp1);
                return c0589Fq2;
            default:
                C9169zp1 c9169zp13 = AbstractC5466l02.a;
                AbstractC5466l02.f(c2663Zp1.h() + 1, c2663Zp1);
                return c0589Fq2;
        }
    }
}
