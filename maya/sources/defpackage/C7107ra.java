package defpackage;

import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.NoSuchElementException;

/* renamed from: ra, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7107ra implements Comparator {
    public final /* synthetic */ int a;
    public final /* synthetic */ Comparator b;

    public C7107ra(Comparator comparator) {
        this.a = 0;
        this.b = comparator;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                int compare = this.b.compare(obj, obj2);
                if (compare != 0) {
                    return compare;
                }
                return UD0.y0.compare(((C7581tT1) obj).c, ((C7581tT1) obj2).c);
            case 1:
                int compare2 = this.b.compare(obj, obj2);
                return compare2 != 0 ? compare2 : AbstractC6467p03.b(Integer.valueOf(((C7581tT1) obj).g), Integer.valueOf(((C7581tT1) obj2).g));
            case 2:
                int compare3 = this.b.compare(obj, obj2);
                return compare3 != 0 ? compare3 : AbstractC6467p03.b(Long.valueOf(((O71) obj2).j), Long.valueOf(((O71) obj).j));
            case 3:
                int compare4 = this.b.compare(obj, obj2);
                return compare4 != 0 ? compare4 : AbstractC6467p03.b(Integer.valueOf(((Number) obj).intValue()), Integer.valueOf(((Number) obj2).intValue()));
            case 4:
                int compare5 = this.b.compare(obj, obj2);
                return compare5 != 0 ? compare5 : AbstractC6467p03.b((Comparable) ((C1727Qp1) obj).O, (Comparable) ((C1727Qp1) obj2).O);
            case 5:
                int compare6 = this.b.compare(obj, obj2);
                return compare6 != 0 ? compare6 : AbstractC6467p03.b((Comparable) ((C1727Qp1) obj).N, (Comparable) ((C1727Qp1) obj2).N);
            case 6:
                int compare7 = this.b.compare(obj, obj2);
                if (compare7 != 0) {
                    return compare7;
                }
                Iterator it = ((List) obj).iterator();
                if (!it.hasNext()) {
                    throw new NoSuchElementException();
                }
                Long valueOf = Long.valueOf(((C2853aa0) it.next()).b);
                while (it.hasNext()) {
                    Long valueOf2 = Long.valueOf(((C2853aa0) it.next()).b);
                    if (valueOf.compareTo(valueOf2) < 0) {
                        valueOf = valueOf2;
                    }
                }
                Iterator it2 = ((List) obj2).iterator();
                if (!it2.hasNext()) {
                    throw new NoSuchElementException();
                }
                Long valueOf3 = Long.valueOf(((C2853aa0) it2.next()).b);
                while (it2.hasNext()) {
                    Long valueOf4 = Long.valueOf(((C2853aa0) it2.next()).b);
                    if (valueOf3.compareTo(valueOf4) < 0) {
                        valueOf3 = valueOf4;
                    }
                }
                return AbstractC6467p03.b(valueOf, valueOf3);
            case 7:
                int compare8 = this.b.compare(obj, obj2);
                return compare8 != 0 ? compare8 : AbstractC6467p03.b(((C2306We0) obj).a, ((C2306We0) obj2).a);
            case 8:
                int compare9 = this.b.compare(obj, obj2);
                return compare9 != 0 ? compare9 : AbstractC6467p03.b(Double.valueOf(((C2306We0) obj2).d), Double.valueOf(((C2306We0) obj).d));
            case 9:
                int compare10 = this.b.compare(obj, obj2);
                return compare10 != 0 ? compare10 : AbstractC6467p03.b(Integer.valueOf(((Number) obj).intValue()), Integer.valueOf(((Number) obj2).intValue()));
            case 10:
                int compare11 = this.b.compare(obj, obj2);
                return compare11 != 0 ? compare11 : AbstractC6467p03.b((Comparable) ((C7420sp2) obj).P, (Comparable) ((C7420sp2) obj2).P);
            case 11:
                int compare12 = this.b.compare(obj, obj2);
                return compare12 != 0 ? compare12 : AbstractC6467p03.b(Long.valueOf(((VF0) ((C1727Qp1) obj2).N).a), Long.valueOf(((VF0) ((C1727Qp1) obj).N).a));
            case 12:
                int compare13 = this.b.compare(obj, obj2);
                return compare13 != 0 ? compare13 : AbstractC6467p03.b(Integer.valueOf(((YF0) ((C1727Qp1) obj2).O).a), Integer.valueOf(((YF0) ((C1727Qp1) obj).O).a));
            case TYPE_UINT32_VALUE:
                int compare14 = this.b.compare(obj, obj2);
                return compare14 != 0 ? compare14 : AbstractC6467p03.b(Long.valueOf(((VF0) ((C1727Qp1) obj2).N).a), Long.valueOf(((VF0) ((C1727Qp1) obj).N).a));
            case TYPE_ENUM_VALUE:
                int compare15 = this.b.compare(obj, obj2);
                return compare15 != 0 ? compare15 : AbstractC6467p03.b(Long.valueOf(((QO0) ((C1727Qp1) obj).N).f), Long.valueOf(((QO0) ((C1727Qp1) obj2).N).f));
            case 15:
                int compare16 = this.b.compare(obj, obj2);
                return compare16 != 0 ? compare16 : AbstractC6467p03.b(Long.valueOf(((C4242g71) ((C1727Qp1) obj2).N).e), Long.valueOf(((C4242g71) ((C1727Qp1) obj).N).e));
            case 16:
                int compare17 = this.b.compare(obj, obj2);
                return compare17 != 0 ? compare17 : AbstractC6467p03.b(Long.valueOf(((O71) obj2).d), Long.valueOf(((O71) obj).d));
            case TYPE_SINT32_VALUE:
                int compare18 = this.b.compare(obj, obj2);
                return compare18 != 0 ? compare18 : AbstractC6467p03.b(Long.valueOf(((C2742a81) obj2).a.d), Long.valueOf(((C2742a81) obj).a.d));
            case TYPE_SINT64_VALUE:
                int compare19 = this.b.compare(obj, obj2);
                if (compare19 != 0) {
                    return compare19;
                }
                String str = ((C9127zf) obj).b;
                Locale locale = Locale.ROOT;
                return AbstractC6467p03.b(str.toLowerCase(locale), ((C9127zf) obj2).b.toLowerCase(locale));
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                int compare20 = this.b.compare(obj, obj2);
                return compare20 != 0 ? compare20 : AbstractC6467p03.b(Integer.valueOf(((C0844Ic1) obj).a), Integer.valueOf(((C0844Ic1) obj2).a));
            case 20:
                int compare21 = this.b.compare(obj, obj2);
                if (compare21 != 0) {
                    return compare21;
                }
                String str2 = ((C1020Ju1) obj).a.b;
                Locale locale2 = Locale.ROOT;
                return AbstractC6467p03.b(str2.toLowerCase(locale2), ((C1020Ju1) obj2).a.b.toLowerCase(locale2));
            case 21:
                int compare22 = this.b.compare(obj, obj2);
                if (compare22 != 0) {
                    return compare22;
                }
                Object obj3 = ((C1727Qp1) obj2).N;
                Integer valueOf5 = Integer.valueOf(((C8763yC1) obj3).e - ((C8763yC1) obj3).f);
                Object obj4 = ((C1727Qp1) obj).N;
                return AbstractC6467p03.b(valueOf5, Integer.valueOf(((C8763yC1) obj4).e - ((C8763yC1) obj4).f));
            case 22:
                int compare23 = this.b.compare(obj, obj2);
                return compare23 != 0 ? compare23 : AbstractC6467p03.b(Long.valueOf(((C8763yC1) obj).h), Long.valueOf(((C8763yC1) obj2).h));
            case 23:
                int compare24 = this.b.compare(obj, obj2);
                return compare24 != 0 ? compare24 : AbstractC6467p03.b(Long.valueOf(((DD1) obj).a), Long.valueOf(((DD1) obj2).a));
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                int compare25 = this.b.compare(obj, obj2);
                return compare25 != 0 ? compare25 : AbstractC6467p03.b(Long.valueOf(((O71) obj).a), Long.valueOf(((O71) obj2).a));
            case 25:
                int compare26 = this.b.compare(obj, obj2);
                return compare26 != 0 ? compare26 : AbstractC6467p03.b(Long.valueOf(((DD1) obj).a), Long.valueOf(((DD1) obj2).a));
            case 26:
                int compare27 = this.b.compare(obj, obj2);
                return compare27 != 0 ? compare27 : AbstractC6467p03.b(Long.valueOf(((O71) obj).a), Long.valueOf(((O71) obj2).a));
            case 27:
                int compare28 = this.b.compare(obj, obj2);
                return compare28 != 0 ? compare28 : AbstractC6467p03.b(Long.valueOf(((O71) obj).d), Long.valueOf(((O71) obj2).d));
            case 28:
                int compare29 = this.b.compare(obj, obj2);
                return compare29 != 0 ? compare29 : AbstractC6467p03.b(Long.valueOf(((O71) obj).a), Long.valueOf(((O71) obj2).a));
            default:
                int compare30 = this.b.compare(obj, obj2);
                return compare30 != 0 ? compare30 : AbstractC6467p03.b(Integer.valueOf(((C4059fO1) obj2).d), Integer.valueOf(((C4059fO1) obj).d));
        }
    }

    public /* synthetic */ C7107ra(Comparator comparator, int i) {
        this.a = i;
        this.b = comparator;
    }
}
