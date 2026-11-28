package defpackage;

import android.util.Log;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public abstract class YZ2 {
    public static int a = 3;

    public static boolean a(int i, String str) {
        return a <= i || Log.isLoggable(str, i);
    }

    public static ArrayList b(C3857ea2 c3857ea2, A42 a42) {
        ArrayList arrayList = new ArrayList();
        int C = AbstractC8195vw.C(c3857ea2.f);
        int i = c3857ea2.d;
        int i2 = c3857ea2.e;
        if (C == 1) {
            arrayList.add(EnumC1255Mb1.P);
            if (i2 - i >= 30) {
                arrayList.add(EnumC1255Mb1.Q);
            }
        } else if (C == 2) {
            arrayList.add(EnumC1255Mb1.N);
            if (i - i2 >= 30) {
                arrayList.add(EnumC1255Mb1.O);
            }
        }
        int C2 = AbstractC8195vw.C(c3857ea2.g);
        if (C2 == 1) {
            arrayList.add(EnumC1255Mb1.T);
        } else if (C2 == 2) {
            arrayList.add(EnumC1255Mb1.S);
        }
        if (c3857ea2.i) {
            arrayList.add(EnumC1255Mb1.X);
            return arrayList;
        }
        if (c3857ea2.h) {
            arrayList.add(EnumC1255Mb1.R);
        }
        if (i2 >= 90) {
            arrayList.add(EnumC1255Mb1.U);
        }
        Integer c = c(a42.b);
        Integer c2 = c(c3857ea2.j.b);
        int i3 = c3857ea2.a;
        if (c2 != null && c2.intValue() == i3 && ((c == null || c.intValue() != i3) && i2 > 0)) {
            arrayList.add(EnumC1255Mb1.V);
        }
        if (c != null && c.intValue() == i3 && (c2 == null || c2.intValue() != i3)) {
            arrayList.add(EnumC1255Mb1.W);
        }
        return arrayList;
    }

    public static Integer c(List list) {
        Integer num = (Integer) SK.U(list);
        if (num == null) {
            return null;
        }
        int intValue = num.intValue();
        C9204zy0 k = TK.k(list);
        ArrayList arrayList = new ArrayList();
        C8954yy0 it = k.iterator();
        while (it.P) {
            Object next = it.next();
            if (((Number) list.get(((Number) next).intValue())).intValue() == intValue) {
                arrayList.add(next);
            }
        }
        return (Integer) SK.i0(arrayList);
    }
}
