package defpackage;

import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.io.ByteArrayOutputStream;
import java.util.List;

/* loaded from: classes.dex */
public final class MR0 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ List P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ MR0(int i, List list) {
        super(1);
        this.O = i;
        this.P = list;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        switch (this.O) {
            case 0:
                this.P.get(((Number) obj).intValue());
                return null;
            case 1:
                return Long.valueOf(((R31) this.P.get(((Number) obj).intValue())).a);
            case 2:
                this.P.get(((Number) obj).intValue());
                return null;
            case 3:
                return ((C9127zf) this.P.get(((Number) obj).intValue())).a;
            case 4:
                this.P.get(((Number) obj).intValue());
                return null;
            case 5:
                return ((AbstractC2054Tt0) this.P.get(((Number) obj).intValue())).b();
            case 6:
                this.P.get(((Number) obj).intValue());
                return null;
            case 7:
                return (CharSequence) this.P.get(((Number) obj).intValue());
            case 8:
                C1371Ne1 c1371Ne1 = (C1371Ne1) obj;
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(96000);
                D72 d72 = B72.a;
                for (C1291Mk1 c1291Mk1 : this.P) {
                    d72 = c1371Ne1.b(c1291Mk1.a, c1291Mk1.b, new K(byteArrayOutputStream, 26));
                    if (!(d72 instanceof C8994z72) && !(d72 instanceof A72)) {
                    }
                    return new C1727Qp1(d72, byteArrayOutputStream.toByteArray());
                    break;
                }
                return new C1727Qp1(d72, byteArrayOutputStream.toByteArray());
            case 9:
                this.P.get(((Number) obj).intValue());
                return null;
            case 10:
                return ((EnumC0587Fq0) this.P.get(((Number) obj).intValue())).N;
            case 11:
                this.P.get(((Number) obj).intValue());
                return null;
            case 12:
                return ((EnumC0576Fn1) this.P.get(((Number) obj).intValue())).N;
            case TYPE_UINT32_VALUE:
                this.P.get(((Number) obj).intValue());
                return null;
            case TYPE_ENUM_VALUE:
                return ((EnumC1719Qn1) this.P.get(((Number) obj).intValue())).N;
            case 15:
                this.P.get(((Number) obj).intValue());
                return null;
            case 16:
                return Long.valueOf(((Number) this.P.get(((Number) obj).intValue())).longValue());
            case TYPE_SINT32_VALUE:
                this.P.get(((Number) obj).intValue());
                return null;
            case TYPE_SINT64_VALUE:
                int intValue = ((Number) obj).intValue();
                Integer valueOf = Integer.valueOf(intValue);
                Object obj2 = this.P.get(intValue);
                LY ly = (LY) obj2;
                return ly.b + ":" + ly.e + ":" + valueOf.intValue();
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                this.P.get(((Number) obj).intValue());
                return null;
            case 20:
                C9024zF0 c9024zF0 = (C9024zF0) obj;
                List list = this.P;
                if (list.isEmpty()) {
                    C9024zF0.o(c9024zF0, null, HN.a, 3);
                }
                c9024zF0.p(list.size(), new MR0(18, list), new MR0(19, list), new C5802mM(new C5157jm1(2, list), true, -1091073711));
                return C0589Fq2.a;
            case 21:
                this.P.get(((Number) obj).intValue());
                return null;
            case 22:
                AbstractC8443wv1 abstractC8443wv1 = (AbstractC8443wv1) obj;
                List list2 = this.P;
                int size = list2.size();
                for (int i = 0; i < size; i++) {
                    AbstractC8443wv1.g(abstractC8443wv1, (AbstractC8693xv1) list2.get(i), 0, 0);
                }
                return C0589Fq2.a;
            case 23:
                return "r:".concat((String) this.P.get(((Number) obj).intValue()));
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                this.P.get(((Number) obj).intValue());
                return null;
            case 25:
                return ((OU1) this.P.get(((Number) obj).intValue())).a;
            case 26:
                this.P.get(((Number) obj).intValue());
                return null;
            case 27:
                AbstractC8443wv1 abstractC8443wv12 = (AbstractC8443wv1) obj;
                List list3 = this.P;
                int size2 = list3.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    AbstractC8443wv1.d(abstractC8443wv12, (AbstractC8693xv1) list3.get(i2), 0, 0);
                }
                return C0589Fq2.a;
            case 28:
                return Long.valueOf(((UJ0) this.P.get(((Number) obj).intValue())).a);
            default:
                this.P.get(((Number) obj).intValue());
                return null;
        }
    }
}
