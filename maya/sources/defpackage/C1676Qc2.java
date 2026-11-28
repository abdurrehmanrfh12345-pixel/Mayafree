package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* renamed from: Qc2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1676Qc2 {
    public final ArrayList a = new ArrayList();

    public static void b(ArrayList arrayList, int i, int[] iArr, int i2) {
        if (i2 >= iArr.length) {
            arrayList.add((int[]) iArr.clone());
            return;
        }
        for (int i3 = 0; i3 < i; i3++) {
            int i4 = 0;
            while (true) {
                if (i4 >= i2) {
                    iArr[i2] = i3;
                    b(arrayList, i, iArr, i2 + 1);
                    break;
                } else if (i3 == iArr[i4]) {
                    break;
                } else {
                    i4++;
                }
            }
        }
    }

    public final void a(C1293Ml c1293Ml) {
        this.a.add(c1293Ml);
    }

    public final List c(List list) {
        if (list.isEmpty()) {
            return new ArrayList();
        }
        int size = list.size();
        ArrayList arrayList = this.a;
        if (size != arrayList.size()) {
            return null;
        }
        int size2 = arrayList.size();
        ArrayList arrayList2 = new ArrayList();
        boolean z = false;
        b(arrayList2, size2, new int[size2], 0);
        C1293Ml[] c1293MlArr = new C1293Ml[list.size()];
        Iterator it = arrayList2.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            int[] iArr = (int[]) it.next();
            boolean z2 = true;
            for (int i = 0; i < arrayList.size(); i++) {
                if (iArr[i] < list.size()) {
                    C1293Ml c1293Ml = (C1293Ml) arrayList.get(i);
                    C1293Ml c1293Ml2 = (C1293Ml) list.get(iArr[i]);
                    c1293Ml.getClass();
                    z2 &= c1293Ml2.b.N <= c1293Ml.b.N && c1293Ml2.a == c1293Ml.a;
                    if (!z2) {
                        break;
                    }
                    c1293MlArr[iArr[i]] = (C1293Ml) arrayList.get(i);
                }
            }
            if (z2) {
                z = true;
                break;
            }
        }
        if (z) {
            return Arrays.asList(c1293MlArr);
        }
        return null;
    }
}
