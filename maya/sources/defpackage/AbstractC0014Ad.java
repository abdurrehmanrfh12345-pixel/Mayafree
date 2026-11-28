package defpackage;

import java.util.ArrayList;
import java.util.List;

/* renamed from: Ad, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0014Ad {
    public static final C9119zd a = new C9119zd(6, "", null);

    public static final ArrayList a(List list, int i, int i2) {
        if (i > i2) {
            throw new IllegalArgumentException(("start (" + i + ") should be less than or equal to end (" + i2 + ')').toString());
        }
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i3 = 0; i3 < size; i3++) {
            Object obj = list.get(i3);
            C8869yd c8869yd = (C8869yd) obj;
            if (c(i, i2, c8869yd.b, c8869yd.c)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size2 = arrayList.size();
        for (int i4 = 0; i4 < size2; i4++) {
            C8869yd c8869yd2 = (C8869yd) arrayList.get(i4);
            arrayList2.add(new C8869yd(c8869yd2.a, Math.max(i, c8869yd2.b) - i, Math.min(i2, c8869yd2.c) - i, c8869yd2.d));
        }
        if (arrayList2.isEmpty()) {
            return null;
        }
        return arrayList2;
    }

    public static final List b(C9119zd c9119zd, int i, int i2) {
        List list;
        if (i == i2 || (list = c9119zd.O) == null) {
            return null;
        }
        if (i == 0 && i2 >= c9119zd.N.length()) {
            return list;
        }
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i3 = 0; i3 < size; i3++) {
            Object obj = list.get(i3);
            C8869yd c8869yd = (C8869yd) obj;
            if (c(i, i2, c8869yd.b, c8869yd.c)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size2 = arrayList.size();
        for (int i4 = 0; i4 < size2; i4++) {
            C8869yd c8869yd2 = (C8869yd) arrayList.get(i4);
            arrayList2.add(new C8869yd(c8869yd2.a, BU2.l(c8869yd2.b, i, i2) - i, BU2.l(c8869yd2.c, i, i2) - i));
        }
        return arrayList2;
    }

    public static final boolean c(int i, int i2, int i3, int i4) {
        if (Math.max(i, i3) < Math.min(i2, i4)) {
            return true;
        }
        if (i <= i3 && i4 <= i2) {
            if (i2 != i4) {
                return true;
            }
            if ((i3 == i4) == (i == i2)) {
                return true;
            }
        }
        if (i3 <= i && i2 <= i4) {
            if (i4 != i2) {
                return true;
            }
            if ((i == i2) == (i3 == i4)) {
                return true;
            }
        }
        return false;
    }
}
