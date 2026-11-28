package defpackage;

import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.io.File;
import java.util.Comparator;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public final class IT implements Comparator {
    public final /* synthetic */ int a;

    public /* synthetic */ IT(int i) {
        this.a = i;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                return AbstractC6467p03.b(Long.valueOf(((GT) obj2).b), Long.valueOf(((GT) obj).b));
            case 1:
                Map.Entry entry = (Map.Entry) obj2;
                C6534pH1 c6534pH1 = WT.a;
                Map.Entry entry2 = (Map.Entry) obj;
                return AbstractC6467p03.b(Double.valueOf(WT.c(((VT) entry.getValue()).a, ((VT) entry.getValue()).b) + ((TT) entry.getKey()).f), Double.valueOf(WT.c(((VT) entry2.getValue()).a, ((VT) entry2.getValue()).b) + ((TT) entry2.getKey()).f));
            case 2:
                return AbstractC6467p03.b((Double) ((C1727Qp1) obj2).O, (Double) ((C1727Qp1) obj).O);
            case 3:
                return AbstractC6467p03.b(Integer.valueOf(((C3577dT0) obj).b().N), Integer.valueOf(((C3577dT0) obj2).b().N));
            case 4:
                return AbstractC6467p03.b((Integer) ((C1727Qp1) obj).N, (Integer) ((C1727Qp1) obj2).N);
            case 5:
                return AbstractC6467p03.b(Integer.valueOf(((IW) obj2).d), Integer.valueOf(((IW) obj).d));
            case 6:
                UD0 ud0 = (UD0) obj;
                UD0 ud02 = (UD0) obj2;
                int c = TX2.c(ud0.X, ud02.X);
                return c != 0 ? c : TX2.c(ud0.hashCode(), ud02.hashCode());
            case 7:
                return AbstractC6467p03.b(Long.valueOf(((TY) obj2).b), Long.valueOf(((TY) obj).b));
            case 8:
                return AbstractC6467p03.b(Long.valueOf(((File) obj2).lastModified()), Long.valueOf(((File) obj).lastModified()));
            case 9:
                return AbstractC6467p03.b(Integer.valueOf(QJ2.k((String) obj)), Integer.valueOf(QJ2.k((String) obj2)));
            case 10:
                return AbstractC6467p03.b(Long.valueOf(((C7958uz0) obj2).b), Long.valueOf(((C7958uz0) obj).b));
            case 11:
                A70 a70 = (A70) obj2;
                A70 a702 = (A70) obj;
                return AbstractC6467p03.b(Float.valueOf(a70.d * a70.e), Float.valueOf(a702.d * a702.e));
            case 12:
                return AbstractC6467p03.b(Integer.valueOf(((List) obj).size()), Integer.valueOf(((List) obj2).size()));
            case TYPE_UINT32_VALUE:
                return AbstractC6467p03.b(Integer.valueOf(((C4369gd0) obj2).d), Integer.valueOf(((C4369gd0) obj).d));
            case TYPE_ENUM_VALUE:
                return AbstractC6467p03.b(Integer.valueOf(((C4369gd0) obj2).d), Integer.valueOf(((C4369gd0) obj).d));
            case 15:
                return AbstractC6467p03.b((Integer) ((C7420sp2) obj2).P, (Integer) ((C7420sp2) obj).P);
            case 16:
                return AbstractC6467p03.b(Boolean.valueOf(((C2306We0) obj).e), Boolean.valueOf(((C2306We0) obj2).e));
            case TYPE_SINT32_VALUE:
                return AbstractC6467p03.b((Long) ((Map.Entry) obj).getValue(), (Long) ((Map.Entry) obj2).getValue());
            case TYPE_SINT64_VALUE:
                return AbstractC6467p03.b((Float) ((C1727Qp1) obj2).O, (Float) ((C1727Qp1) obj).O);
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                return AbstractC6467p03.b(Integer.valueOf(((C0518Ez) obj).a), Integer.valueOf(((C0518Ez) obj2).a));
            case 20:
                return AbstractC6467p03.b(Long.valueOf(((YT) obj).a), Long.valueOf(((YT) obj2).a));
            case 21:
                return AbstractC6467p03.b(Float.valueOf(((YT) obj2).c), Float.valueOf(((YT) obj).c));
            case 22:
                return AbstractC6467p03.b(Long.valueOf(((YT) obj).a), Long.valueOf(((YT) obj2).a));
            case 23:
                return AbstractC6467p03.b(Long.valueOf(((C3390cj0) obj2).d), Long.valueOf(((C3390cj0) obj).d));
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                return AbstractC6467p03.b((Integer) ((C1727Qp1) obj2).O, (Integer) ((C1727Qp1) obj).O);
            case 25:
                return AbstractC6467p03.b(Long.valueOf(((C2338Wm0) obj).a), Long.valueOf(((C2338Wm0) obj2).a));
            case 26:
                return AbstractC6467p03.b(Long.valueOf(((AbstractC2054Tt0) obj2).a()), Long.valueOf(((AbstractC2054Tt0) obj).a()));
            case 27:
                return AbstractC6467p03.b(Long.valueOf(((C7958uz0) obj).b), Long.valueOf(((C7958uz0) obj2).b));
            case 28:
                return AbstractC6467p03.b(Integer.valueOf(((String) obj2).length()), Integer.valueOf(((String) obj).length()));
            default:
                return AbstractC6467p03.b((Comparable) ((C7420sp2) obj2).O, (Comparable) ((C7420sp2) obj).O);
        }
    }
}
