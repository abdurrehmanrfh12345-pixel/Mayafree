package defpackage;

import java.util.Comparator;

/* renamed from: oR1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6324oR1 implements Comparator {
    public final /* synthetic */ int a;
    public final /* synthetic */ Comparator b;

    public /* synthetic */ C6324oR1(Comparator comparator, int i) {
        this.a = i;
        this.b = comparator;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                int compare = this.b.compare(obj, obj2);
                return compare != 0 ? compare : AbstractC6467p03.b(Integer.valueOf(((C6074nR1) obj2).b), Integer.valueOf(((C6074nR1) obj).b));
            case 1:
                int compare2 = this.b.compare(obj, obj2);
                return compare2 != 0 ? compare2 : AbstractC6467p03.b(Integer.valueOf(((C8946yw0) obj).a), Integer.valueOf(((C8946yw0) obj2).a));
            case 2:
                int compare3 = this.b.compare(obj, obj2);
                return compare3 != 0 ? compare3 : AbstractC6467p03.b((Comparable) ((C1727Qp1) obj).N, (Comparable) ((C1727Qp1) obj2).N);
            case 3:
                int compare4 = this.b.compare(obj, obj2);
                return compare4 != 0 ? compare4 : AbstractC6467p03.b(Integer.valueOf(((C2177Uy) obj).e.b), Integer.valueOf(((C2177Uy) obj2).e.b));
            case 4:
                int compare5 = this.b.compare(obj, obj2);
                return compare5 != 0 ? compare5 : AbstractC6467p03.b(Integer.valueOf(((C2177Uy) obj).e.a), Integer.valueOf(((C2177Uy) obj2).e.a));
            case 5:
                int compare6 = this.b.compare(obj, obj2);
                if (compare6 != 0) {
                    return compare6;
                }
                String str = ((C7158rm2) ((C1727Qp1) obj).N).a;
                int i = 0;
                for (int i2 = 0; i2 < str.length(); i2++) {
                    if (str.charAt(i2) == '_') {
                        i++;
                    }
                }
                Integer valueOf = Integer.valueOf(i);
                String str2 = ((C7158rm2) ((C1727Qp1) obj2).N).a;
                int i3 = 0;
                for (int i4 = 0; i4 < str2.length(); i4++) {
                    if (str2.charAt(i4) == '_') {
                        i3++;
                    }
                }
                return AbstractC6467p03.b(valueOf, Integer.valueOf(i3));
            case 6:
                int compare7 = this.b.compare(obj, obj2);
                return compare7 != 0 ? compare7 : AbstractC6467p03.b(((C7158rm2) ((C1727Qp1) obj).N).a, ((C7158rm2) ((C1727Qp1) obj2).N).a);
            case 7:
                int compare8 = this.b.compare(obj, obj2);
                return compare8 != 0 ? compare8 : AbstractC6467p03.b(Integer.valueOf(((C7908um2) ((C1727Qp1) obj2).O).b), Integer.valueOf(((C7908um2) ((C1727Qp1) obj).O).b));
            case 8:
                int compare9 = this.b.compare(obj, obj2);
                return compare9 != 0 ? compare9 : AbstractC6467p03.b(Long.valueOf(((C1612Pm2) ((C1727Qp1) obj2).N).c), Long.valueOf(((C1612Pm2) ((C1727Qp1) obj).N).c));
            default:
                int compare10 = this.b.compare(obj, obj2);
                return compare10 != 0 ? compare10 : AbstractC6467p03.b(Long.valueOf(((O71) obj).a), Long.valueOf(((O71) obj2).a));
        }
    }
}
