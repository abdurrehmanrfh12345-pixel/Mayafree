package defpackage;

import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.util.List;

/* loaded from: classes.dex */
public final class A71 extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ InterfaceC1367Nd1 P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ A71(InterfaceC1367Nd1 interfaceC1367Nd1, int i) {
        super(0);
        this.O = i;
        this.P = interfaceC1367Nd1;
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        F82 f82;
        switch (this.O) {
            case 0:
                this.P.setValue(Boolean.TRUE);
                C3494d81 c3494d81 = C3494d81.a;
                C71 c71 = C71.o;
                if (c71.i.get() && (f82 = c71.k) != null) {
                    f82.g(null);
                }
                return C0589Fq2.a;
            case 1:
                this.P.setValue(Boolean.TRUE);
                return C0589Fq2.a;
            case 2:
                this.P.setValue(Boolean.FALSE);
                return C0589Fq2.a;
            case 3:
                this.P.setValue(null);
                return C0589Fq2.a;
            case 4:
                this.P.setValue(Boolean.FALSE);
                return C0589Fq2.a;
            case 5:
                this.P.setValue(Boolean.FALSE);
                return C0589Fq2.a;
            case 6:
                List list = AbstractC2111Uh1.a;
                this.P.setValue(Boolean.TRUE);
                return C0589Fq2.a;
            case 7:
                this.P.setValue(Boolean.FALSE);
                return C0589Fq2.a;
            case 8:
                this.P.setValue(null);
                return C0589Fq2.a;
            case 9:
                this.P.setValue(0);
                return C0589Fq2.a;
            case 10:
                this.P.setValue(Boolean.valueOf(!((Boolean) r0.getValue()).booleanValue()));
                return C0589Fq2.a;
            case 11:
                this.P.setValue(1);
                return C0589Fq2.a;
            case 12:
                this.P.setValue(Boolean.TRUE);
                return C0589Fq2.a;
            case TYPE_UINT32_VALUE:
                this.P.setValue(Boolean.FALSE);
                return C0589Fq2.a;
            case TYPE_ENUM_VALUE:
                this.P.setValue(0);
                return C0589Fq2.a;
            case 15:
                this.P.setValue(Boolean.FALSE);
                return C0589Fq2.a;
            case 16:
                this.P.setValue(Boolean.FALSE);
                return C0589Fq2.a;
            case TYPE_SINT32_VALUE:
                this.P.setValue(Boolean.TRUE);
                return C0589Fq2.a;
            case TYPE_SINT64_VALUE:
                this.P.setValue(Boolean.TRUE);
                return C0589Fq2.a;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                InterfaceC1367Nd1 interfaceC1367Nd1 = this.P;
                interfaceC1367Nd1.setValue(TX2.b((String) interfaceC1367Nd1.getValue(), "back") ? "front" : "back");
                return C0589Fq2.a;
            case 20:
                this.P.setValue(null);
                return C0589Fq2.a;
            case 21:
                this.P.setValue(Boolean.valueOf(!((Boolean) r0.getValue()).booleanValue()));
                return C0589Fq2.a;
            case 22:
                this.P.setValue(null);
                return C0589Fq2.a;
            case 23:
                this.P.setValue(Boolean.FALSE);
                return C0589Fq2.a;
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                this.P.setValue(Boolean.FALSE);
                return C0589Fq2.a;
            case 25:
                this.P.setValue(Boolean.TRUE);
                return C0589Fq2.a;
            case 26:
                this.P.setValue(Boolean.valueOf(!((Boolean) r0.getValue()).booleanValue()));
                return C0589Fq2.a;
            case 27:
                this.P.setValue(Boolean.valueOf(!AbstractC6357oZ2.k(r0)));
                return C0589Fq2.a;
            case 28:
                this.P.setValue(Boolean.valueOf(!AbstractC6357oZ2.k(r0)));
                return C0589Fq2.a;
            default:
                this.P.setValue(Boolean.valueOf(!AbstractC6357oZ2.k(r0)));
                return C0589Fq2.a;
        }
    }
}
