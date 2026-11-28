package defpackage;

import java.util.Comparator;
import java.util.Map;

/* loaded from: classes.dex */
public final class FQ0 implements Comparator {
    public final /* synthetic */ int a;
    public final /* synthetic */ Map b;

    public /* synthetic */ FQ0(Map map, int i) {
        this.a = i;
        this.b = map;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        Double a;
        Double a2;
        switch (this.a) {
            case 0:
                String str = ((C4757iA2) obj2).a;
                Map map = this.b;
                U42 u42 = (U42) map.get(str);
                double d = 0.0d;
                Double valueOf = Double.valueOf(Math.abs((u42 == null || (a2 = u42.a()) == null) ? 0.0d : a2.doubleValue()));
                U42 u422 = (U42) map.get(((C4757iA2) obj).a);
                if (u422 != null && (a = u422.a()) != null) {
                    d = a.doubleValue();
                }
                return AbstractC6467p03.b(valueOf, Double.valueOf(Math.abs(d)));
            default:
                String str2 = ((O71) obj).f;
                Map map2 = this.b;
                Integer num = (Integer) map2.get(str2);
                if (num == null) {
                    num = Integer.valueOf(map2.size());
                }
                Integer num2 = (Integer) map2.get(((O71) obj2).f);
                if (num2 == null) {
                    num2 = Integer.valueOf(map2.size());
                }
                return AbstractC6467p03.b(num, num2);
        }
    }
}
