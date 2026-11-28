package defpackage;

import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* loaded from: classes.dex */
public abstract class MZ2 {
    public static final void a(int i, int i2) {
        if (i <= 0 || i2 <= 0) {
            throw new IllegalArgumentException((i != i2 ? AbstractC6454oy.e(i, i2, "Both size ", " and step ", " must be greater than zero.") : AbstractC5894mj.i("size ", i, " must be greater than zero.")).toString());
        }
    }

    public static C1727Qp1 b(int i, List list, Set set) {
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            int size2 = (i + i2) % list.size();
            EnumC7155rm c = c((EnumC7155rm) list.get(size2), set);
            if (c != null && !c.O) {
                return new C1727Qp1(c, Integer.valueOf((size2 + 1) % list.size()));
            }
        }
        return null;
    }

    public static EnumC7155rm c(EnumC7155rm enumC7155rm, Set set) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        while (enumC7155rm != null) {
            String str = enumC7155rm.N;
            if (set.contains(str)) {
                return enumC7155rm;
            }
            if (!linkedHashSet.add(str)) {
                return null;
            }
            String str2 = enumC7155rm.P;
            if (str2 != null) {
                EnumC7155rm.R.getClass();
                enumC7155rm = C0767Hj0.B(str2);
            } else {
                enumC7155rm = null;
            }
        }
        return null;
    }
}
