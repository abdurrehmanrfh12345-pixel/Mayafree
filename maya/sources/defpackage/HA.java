package defpackage;

import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;

/* loaded from: classes.dex */
public final class HA extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ InterfaceC1367Nd1 P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ HA(InterfaceC1367Nd1 interfaceC1367Nd1, int i) {
        super(0);
        this.O = i;
        this.P = interfaceC1367Nd1;
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        InterfaceC1367Nd1 interfaceC1367Nd1 = this.P;
        switch (this.O) {
            case 0:
                interfaceC1367Nd1.setValue(Boolean.TRUE);
                return c0589Fq2;
            case 1:
                interfaceC1367Nd1.setValue(Boolean.FALSE);
                return c0589Fq2;
            case 2:
                interfaceC1367Nd1.setValue(Boolean.FALSE);
                return c0589Fq2;
            case 3:
                interfaceC1367Nd1.setValue(Boolean.TRUE);
                return c0589Fq2;
            case 4:
                interfaceC1367Nd1.setValue(Boolean.TRUE);
                return c0589Fq2;
            case 5:
                interfaceC1367Nd1.setValue(Boolean.TRUE);
                return c0589Fq2;
            case 6:
                interfaceC1367Nd1.setValue(Boolean.FALSE);
                return c0589Fq2;
            case 7:
                interfaceC1367Nd1.setValue(Boolean.FALSE);
                return c0589Fq2;
            case 8:
                interfaceC1367Nd1.setValue(Boolean.valueOf(!((Boolean) interfaceC1367Nd1.getValue()).booleanValue()));
                return c0589Fq2;
            case 9:
                interfaceC1367Nd1.setValue(Boolean.TRUE);
                return c0589Fq2;
            case 10:
                interfaceC1367Nd1.setValue(Boolean.TRUE);
                return c0589Fq2;
            case 11:
                interfaceC1367Nd1.setValue(null);
                return c0589Fq2;
            case 12:
                interfaceC1367Nd1.setValue(Boolean.FALSE);
                return c0589Fq2;
            case TYPE_UINT32_VALUE:
                interfaceC1367Nd1.setValue(Boolean.FALSE);
                return c0589Fq2;
            case TYPE_ENUM_VALUE:
                interfaceC1367Nd1.setValue(Boolean.FALSE);
                return c0589Fq2;
            case 15:
                interfaceC1367Nd1.setValue(null);
                return c0589Fq2;
            case 16:
                interfaceC1367Nd1.setValue(Boolean.FALSE);
                return c0589Fq2;
            case TYPE_SINT32_VALUE:
                interfaceC1367Nd1.setValue(Boolean.FALSE);
                C5520lE c5520lE = C5520lE.a;
                C5520lE.i(new C3019bF(1, 1, null));
                return c0589Fq2;
            case TYPE_SINT64_VALUE:
                interfaceC1367Nd1.setValue(Boolean.TRUE);
                return c0589Fq2;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                interfaceC1367Nd1.setValue(Boolean.TRUE);
                return c0589Fq2;
            case 20:
                GZ2.r(interfaceC1367Nd1, true);
                return c0589Fq2;
            case 21:
                interfaceC1367Nd1.setValue(Boolean.FALSE);
                return c0589Fq2;
            case 22:
                interfaceC1367Nd1.setValue(Boolean.FALSE);
                C5520lE c5520lE2 = C5520lE.a;
                C5520lE.i(new C3019bF(1, 2, null));
                return c0589Fq2;
            case 23:
                GZ2.r(interfaceC1367Nd1, true);
                return c0589Fq2;
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                interfaceC1367Nd1.setValue(Boolean.TRUE);
                return c0589Fq2;
            case 25:
                GZ2.r(interfaceC1367Nd1, true);
                return c0589Fq2;
            case 26:
                GZ2.r(interfaceC1367Nd1, true);
                return c0589Fq2;
            case 27:
                GZ2.r(interfaceC1367Nd1, false);
                return c0589Fq2;
            case 28:
                interfaceC1367Nd1.setValue(Boolean.TRUE);
                return c0589Fq2;
            default:
                interfaceC1367Nd1.setValue(Boolean.FALSE);
                return c0589Fq2;
        }
    }
}
