package defpackage;

import java.util.ArrayList;
import java.util.List;

/* renamed from: Fg2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0549Fg2 {
    public final List a;
    public final int b;
    public final List c;
    public final int d;
    public final int e;

    public C0549Fg2(ArrayList arrayList, int i, ArrayList arrayList2, int i2, int i3) {
        this.a = arrayList;
        this.b = i;
        this.c = arrayList2;
        this.d = i2;
        this.e = i3;
    }

    public final int a() {
        return this.c.size() + this.b;
    }

    public final String b() {
        String str;
        int a = a();
        do {
            a--;
            if (-1 >= a) {
                return "";
            }
            str = c(a).a;
        } while (!(!AbstractC2396Xa2.p(str)));
        return str;
    }

    public final C0341Dg2 c(int i) {
        int i2 = this.b;
        if (i >= i2) {
            return (C0341Dg2) this.c.get(i - i2);
        }
        int i3 = i;
        for (List list : this.a) {
            if (i3 < list.size()) {
                return (C0341Dg2) list.get(i3);
            }
            i3 -= list.size();
        }
        throw new IndexOutOfBoundsException(String.valueOf(i));
    }
}
