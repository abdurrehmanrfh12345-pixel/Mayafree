package defpackage;

/* loaded from: classes.dex */
public final class RT1 {
    public static ST1 a(String str) {
        ST1 st1;
        ST1[] values = ST1.values();
        int length = values.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                st1 = null;
                break;
            }
            st1 = values[i];
            if (AbstractC2396Xa2.o(st1.name(), str)) {
                break;
            }
            i++;
        }
        return st1 == null ? ST1.BALANCED : st1;
    }
}
