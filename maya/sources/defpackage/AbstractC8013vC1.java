package defpackage;

import android.util.SparseArray;
import java.util.HashMap;

/* renamed from: vC1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC8013vC1 {
    public static final SparseArray a = new SparseArray();
    public static final HashMap b;

    static {
        HashMap hashMap = new HashMap();
        b = hashMap;
        hashMap.put(EnumC7763uC1.N, 0);
        hashMap.put(EnumC7763uC1.O, 1);
        hashMap.put(EnumC7763uC1.P, 2);
        for (EnumC7763uC1 enumC7763uC1 : hashMap.keySet()) {
            a.append(((Integer) b.get(enumC7763uC1)).intValue(), enumC7763uC1);
        }
    }

    public static int a(EnumC7763uC1 enumC7763uC1) {
        Integer num = (Integer) b.get(enumC7763uC1);
        if (num != null) {
            return num.intValue();
        }
        throw new IllegalStateException("PriorityMapping is missing known Priority value " + enumC7763uC1);
    }

    public static EnumC7763uC1 b(int i) {
        EnumC7763uC1 enumC7763uC1 = (EnumC7763uC1) a.get(i);
        if (enumC7763uC1 != null) {
            return enumC7763uC1;
        }
        throw new IllegalArgumentException(AbstractC4244g8.j("Unknown Priority for value ", i));
    }
}
