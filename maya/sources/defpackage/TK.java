package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

/* loaded from: classes2.dex */
public abstract class TK extends AbstractC4716i03 {
    public static ArrayList i(Object... objArr) {
        return objArr.length == 0 ? new ArrayList() : new ArrayList(new C3636di(objArr, true));
    }

    public static int j(List list, Comparable comparable) {
        int size = list.size();
        int i = 0;
        q(list.size(), 0, size);
        int i2 = size - 1;
        while (i <= i2) {
            int i3 = (i + i2) >>> 1;
            int b = AbstractC6467p03.b((Comparable) list.get(i3), comparable);
            if (b < 0) {
                i = i3 + 1;
            } else {
                if (b <= 0) {
                    return i3;
                }
                i2 = i3 - 1;
            }
        }
        return -(i + 1);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [zy0, xy0] */
    public static C9204zy0 k(Collection collection) {
        return new C8704xy0(0, collection.size() - 1, 1);
    }

    public static int l(List list) {
        return list.size() - 1;
    }

    public static List m(Object... objArr) {
        return objArr.length > 0 ? Arrays.asList(objArr) : H30.N;
    }

    public static List n(Object obj) {
        return obj != null ? Collections.singletonList(obj) : H30.N;
    }

    public static ArrayList o(Object... objArr) {
        return objArr.length == 0 ? new ArrayList() : new ArrayList(new C3636di(objArr, true));
    }

    public static final List p(List list) {
        int size = list.size();
        return size != 0 ? size != 1 ? list : Collections.singletonList(list.get(0)) : H30.N;
    }

    public static final void q(int i, int i2, int i3) {
        if (i2 > i3) {
            throw new IllegalArgumentException(AbstractC6454oy.e(i2, i3, "fromIndex (", ") is greater than toIndex (", ")."));
        }
        if (i2 < 0) {
            throw new IndexOutOfBoundsException(AbstractC5894mj.i("fromIndex (", i2, ") is less than zero."));
        }
        if (i3 > i) {
            throw new IndexOutOfBoundsException(AbstractC6454oy.e(i3, i, "toIndex (", ") is greater than size (", ")."));
        }
    }

    public static void r() {
        throw new ArithmeticException("Count overflow has happened.");
    }

    public static void s() {
        throw new ArithmeticException("Index overflow has happened.");
    }
}
