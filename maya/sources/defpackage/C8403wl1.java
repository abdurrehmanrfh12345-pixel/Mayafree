package defpackage;

import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.io.File;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

/* renamed from: wl1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8403wl1 implements Comparator {
    public final /* synthetic */ int a;

    public /* synthetic */ C8403wl1(int i) {
        this.a = i;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                return AbstractC6467p03.b(((File) obj).getName(), ((File) obj2).getName());
            case 1:
                return AbstractC6467p03.b(((File) obj).getName(), ((File) obj2).getName());
            case 2:
                return AbstractC6467p03.b(Integer.valueOf(((O71) obj2).g), Integer.valueOf(((O71) obj).g));
            case 3:
                C3677ds1 c3677ds1 = (C3677ds1) obj;
                C3677ds1 c3677ds12 = (C3677ds1) obj2;
                return AbstractC6467p03.b(Long.valueOf(Math.max(c3677ds1.h, c3677ds1.g)), Long.valueOf(Math.max(c3677ds12.h, c3677ds12.g)));
            case 4:
                return AbstractC6467p03.b(Long.valueOf(((C3677ds1) obj2).f), Long.valueOf(((C3677ds1) obj).f));
            case 5:
                return AbstractC6467p03.b(Long.valueOf(((C6432os1) obj).s), Long.valueOf(((C6432os1) obj2).s));
            case 6:
                return AbstractC6467p03.b(Long.valueOf(((C6432os1) obj2).r), Long.valueOf(((C6432os1) obj).r));
            case 7:
                return AbstractC6467p03.b(Integer.valueOf(((String) ((C1727Qp1) obj2).N).length()), Integer.valueOf(((String) ((C1727Qp1) obj).N).length()));
            case 8:
                return AbstractC6467p03.b(Integer.valueOf(((C1020Ju1) obj2).b.size()), Integer.valueOf(((C1020Ju1) obj).b.size()));
            case 9:
                return AbstractC6467p03.b(Integer.valueOf(((OL1) obj).a), Integer.valueOf(((OL1) obj2).a));
            case 10:
                return AbstractC6467p03.b(Integer.valueOf(((C0832Hz1) obj).b.b), Integer.valueOf(((C0832Hz1) obj2).b.b));
            case 11:
                NB1 nb1 = ((C4628hf0) obj).c;
                NB1 nb12 = NB1.P;
                int i = 2;
                Integer valueOf = Integer.valueOf(nb1 == nb12 ? 0 : nb1 == NB1.Q ? 1 : 2);
                NB1 nb13 = ((C4628hf0) obj2).c;
                if (nb13 == nb12) {
                    i = 0;
                } else if (nb13 == NB1.Q) {
                    i = 1;
                }
                return AbstractC6467p03.b(valueOf, Integer.valueOf(i));
            case 12:
                return AbstractC6467p03.b((Comparable) ((C1727Qp1) obj2).O, (Comparable) ((C1727Qp1) obj).O);
            case TYPE_UINT32_VALUE:
                return AbstractC6467p03.b(Long.valueOf(((C8763yC1) obj2).h), Long.valueOf(((C8763yC1) obj).h));
            case TYPE_ENUM_VALUE:
                C8763yC1 c8763yC1 = (C8763yC1) obj;
                C8763yC1 c8763yC12 = (C8763yC1) obj2;
                return AbstractC6467p03.b(Integer.valueOf(c8763yC1.e - c8763yC1.f), Integer.valueOf(c8763yC12.e - c8763yC12.f));
            case 15:
                return AbstractC6467p03.b(Long.valueOf(((DD1) obj).c), Long.valueOf(((DD1) obj2).c));
            case 16:
                return AbstractC6467p03.b(Long.valueOf(((O71) obj).d), Long.valueOf(((O71) obj2).d));
            case TYPE_SINT32_VALUE:
                return AbstractC6467p03.b(Long.valueOf(((DD1) obj).c), Long.valueOf(((DD1) obj2).c));
            case TYPE_SINT64_VALUE:
                long j = ((KI1) obj).c;
                if (j == 0) {
                    j = Long.MAX_VALUE;
                }
                Long valueOf2 = Long.valueOf(j);
                long j2 = ((KI1) obj2).c;
                return AbstractC6467p03.b(valueOf2, Long.valueOf(j2 != 0 ? j2 : Long.MAX_VALUE));
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                return AbstractC6467p03.b(Long.valueOf(((C4059fO1) obj2).b()), Long.valueOf(((C4059fO1) obj).b()));
            case 20:
                return AbstractC6467p03.b(Long.valueOf(((C8811yO1) obj).d), Long.valueOf(((C8811yO1) obj2).d));
            case 21:
                C8811yO1 c8811yO1 = (C8811yO1) obj;
                C8811yO1 c8811yO12 = (C8811yO1) obj2;
                return AbstractC6467p03.b(Long.valueOf(Math.max(c8811yO1.g, c8811yO1.d)), Long.valueOf(Math.max(c8811yO12.g, c8811yO12.d)));
            case 22:
                return AbstractC6467p03.b(Integer.valueOf(((C6074nR1) obj).a), Integer.valueOf(((C6074nR1) obj2).a));
            case 23:
                return AbstractC6467p03.b(Integer.valueOf(((C6574pR1) obj2).a.length()), Integer.valueOf(((C6574pR1) obj).a.length()));
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                return AbstractC6467p03.b(Integer.valueOf(((C9204zy0) obj).N), Integer.valueOf(((C9204zy0) obj2).N));
            case 25:
                return AbstractC6467p03.b(Float.valueOf(((OU1) ((C8946yw0) obj2).b).b), Float.valueOf(((OU1) ((C8946yw0) obj).b).b));
            case 26:
                List list = (List) ((C1727Qp1) obj2).N;
                Iterator it = list.iterator();
                int i2 = 0;
                int i3 = 0;
                while (it.hasNext()) {
                    i3 += ((String) it.next()).length();
                }
                Integer valueOf3 = Integer.valueOf(list.size() + i3);
                List list2 = (List) ((C1727Qp1) obj).N;
                Iterator it2 = list2.iterator();
                while (it2.hasNext()) {
                    i2 += ((String) it2.next()).length();
                }
                return AbstractC6467p03.b(valueOf3, Integer.valueOf(list2.size() + i2));
            case 27:
                return AbstractC6467p03.b((Float) ((C7420sp2) obj2).P, (Float) ((C7420sp2) obj).P);
            case 28:
                return AbstractC6467p03.b(Integer.valueOf(((C8720y12) obj).b), Integer.valueOf(((C8720y12) obj2).b));
            default:
                return AbstractC6467p03.b(Integer.valueOf(((OL1) obj).a), Integer.valueOf(((OL1) obj2).a));
        }
    }
}
