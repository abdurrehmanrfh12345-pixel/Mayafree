package defpackage;

import java.util.Comparator;
import java.util.Map;

/* renamed from: Hh, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0758Hh implements Comparator {
    public final /* synthetic */ int a;
    public final /* synthetic */ Comparator b;
    public final /* synthetic */ String c;

    public /* synthetic */ C0758Hh(Comparator comparator, String str, int i) {
        this.a = i;
        this.b = comparator;
        this.c = str;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        String str = this.c;
        Comparator comparator = this.b;
        switch (this.a) {
            case 0:
                int compare = comparator.compare(obj, obj2);
                if (compare != 0) {
                    return compare;
                }
                Map map = AbstractC0862Ih.a;
                return AbstractC6467p03.b((Comparable) AbstractC0862Ih.b((C9127zf) obj, str).P, (Comparable) AbstractC0862Ih.b((C9127zf) obj2, str).P);
            default:
                int compare2 = comparator.compare(obj, obj2);
                if (compare2 != 0) {
                    return compare2;
                }
                Map map2 = AbstractC0862Ih.a;
                return AbstractC6467p03.b((Comparable) AbstractC0862Ih.b((C9127zf) obj2, str).O, (Comparable) AbstractC0862Ih.b((C9127zf) obj, str).O);
        }
    }
}
