package defpackage;

import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.io.File;
import java.util.Comparator;
import java.util.Map;

/* loaded from: classes.dex */
public final class Z52 implements Comparator {
    public final /* synthetic */ int a;

    public /* synthetic */ Z52(int i) {
        this.a = i;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                return AbstractC6467p03.b((Integer) ((Map.Entry) obj2).getValue(), (Integer) ((Map.Entry) obj).getValue());
            case 1:
                return AbstractC6467p03.b(Long.valueOf(((C3487d62) obj).b), Long.valueOf(((C3487d62) obj2).b));
            case 2:
                return AbstractC6467p03.b(Long.valueOf(((File) obj).lastModified()), Long.valueOf(((File) obj2).lastModified()));
            case 3:
                return AbstractC6467p03.b((Comparable) ((C1727Qp1) obj2).O, (Comparable) ((C1727Qp1) obj).O);
            case 4:
                return AbstractC6467p03.b(Long.valueOf(((C2400Xb2) obj).b), Long.valueOf(((C2400Xb2) obj2).b));
            case 5:
                return AbstractC6467p03.b(Long.valueOf(((C8368wc2) obj2).c), Long.valueOf(((C8368wc2) obj).c));
            case 6:
                return AbstractC6467p03.b(Long.valueOf(((C8368wc2) obj2).c), Long.valueOf(((C8368wc2) obj).c));
            case 7:
                return AbstractC6467p03.b(Integer.valueOf(((C0125Be2) obj).a), Integer.valueOf(((C0125Be2) obj2).a));
            case 8:
                return AbstractC6467p03.b(Long.valueOf(((Z40) obj).a), Long.valueOf(((Z40) obj2).a));
            case 9:
                return AbstractC6467p03.b(Integer.valueOf(AbstractC8195vw.C(((C2128Ul2) obj).b)), Integer.valueOf(AbstractC8195vw.C(((C2128Ul2) obj2).b)));
            case 10:
                return AbstractC6467p03.b(Integer.valueOf(((C7908um2) ((C1727Qp1) obj2).O).a), Integer.valueOf(((C7908um2) ((C1727Qp1) obj).O).a));
            case 11:
                return AbstractC6467p03.b(Integer.valueOf(((C1300Mm2) obj).a), Integer.valueOf(((C1300Mm2) obj2).a));
            case 12:
                return AbstractC6467p03.b((Comparable) ((C1727Qp1) obj2).O, (Comparable) ((C1727Qp1) obj).O);
            case TYPE_UINT32_VALUE:
                return AbstractC6467p03.b(Long.valueOf(((C9162zn2) obj2).a), Long.valueOf(((C9162zn2) obj).a));
            case TYPE_ENUM_VALUE:
                return AbstractC6467p03.b(Long.valueOf(((C4935it2) obj).b), Long.valueOf(((C4935it2) obj2).b));
            case 15:
                return AbstractC6467p03.b(((File) obj).getName(), ((File) obj2).getName());
            case 16:
                return AbstractC6467p03.b(((File) obj).getName(), ((File) obj2).getName());
            case TYPE_SINT32_VALUE:
                return AbstractC6467p03.b(Long.valueOf(((File) obj).lastModified()), Long.valueOf(((File) obj2).lastModified()));
            case TYPE_SINT64_VALUE:
                return AbstractC6467p03.b(Long.valueOf(((C8460wz2) obj).a), Long.valueOf(((C8460wz2) obj2).a));
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                return AbstractC6467p03.b(Long.valueOf(((C8710xz2) obj).c), Long.valueOf(((C8710xz2) obj2).c));
            case 20:
                return AbstractC6467p03.b((Double) ((C1727Qp1) obj2).O, (Double) ((C1727Qp1) obj).O);
            case 21:
                return AbstractC6467p03.b(Long.valueOf(((EA2) obj).a), Long.valueOf(((EA2) obj2).a));
            case 22:
                return AbstractC6467p03.b(Integer.valueOf(((O71) obj2).g), Integer.valueOf(((O71) obj).g));
            case 23:
                return AbstractC6467p03.b(Long.valueOf(((O71) obj).d), Long.valueOf(((O71) obj2).d));
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                return AbstractC6467p03.b((Integer) ((Map.Entry) obj2).getValue(), (Integer) ((Map.Entry) obj).getValue());
            case 25:
                return AbstractC6467p03.b(Long.valueOf(((C4686ht2) obj2).e), Long.valueOf(((C4686ht2) obj).e));
            case 26:
                return AbstractC6467p03.b(Long.valueOf(((O71) obj2).d), Long.valueOf(((O71) obj).d));
            case 27:
                return AbstractC6467p03.b(Float.valueOf(((A70) obj2).a), Float.valueOf(((A70) obj).a));
            default:
                return AbstractC6467p03.b(((C3030bH2) obj).a, ((C3030bH2) obj2).a);
        }
    }
}
