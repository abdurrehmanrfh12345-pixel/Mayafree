package defpackage;

import java.util.ArrayList;
import java.util.List;

/* renamed from: uf1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7879uf1 implements I61 {
    public final /* synthetic */ C5218k10 a;
    public final /* synthetic */ InterfaceC1367Nd1 b;
    public final /* synthetic */ C2559Yp1 c;

    public C7879uf1(C5218k10 c5218k10, InterfaceC1367Nd1 interfaceC1367Nd1, C2559Yp1 c2559Yp1) {
        this.a = c5218k10;
        this.b = interfaceC1367Nd1;
        this.c = c2559Yp1;
    }

    @Override // defpackage.I61
    public final J61 f(K61 k61, List list, long j) {
        Integer valueOf;
        long b = JQ.b(j, 0, 0, 0, 0, 10);
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i = 0; i < size; i++) {
            arrayList.add(((F61) list.get(i)).b(b));
        }
        int i2 = 1;
        Integer num = null;
        if (arrayList.isEmpty()) {
            valueOf = null;
        } else {
            valueOf = Integer.valueOf(((AbstractC8693xv1) arrayList.get(0)).N);
            int l = TK.l(arrayList);
            if (1 <= l) {
                int i3 = 1;
                while (true) {
                    Integer valueOf2 = Integer.valueOf(((AbstractC8693xv1) arrayList.get(i3)).N);
                    if (valueOf2.compareTo(valueOf) > 0) {
                        valueOf = valueOf2;
                    }
                    if (i3 == l) {
                        break;
                    }
                    i3++;
                }
            }
        }
        int intValue = valueOf != null ? valueOf.intValue() : 0;
        if (!arrayList.isEmpty()) {
            num = Integer.valueOf(((AbstractC8693xv1) arrayList.get(0)).O);
            int l2 = TK.l(arrayList);
            if (1 <= l2) {
                while (true) {
                    Integer valueOf3 = Integer.valueOf(((AbstractC8693xv1) arrayList.get(i2)).O);
                    if (valueOf3.compareTo(num) > 0) {
                        num = valueOf3;
                    }
                    if (i2 == l2) {
                        break;
                    }
                    i2++;
                }
            }
        }
        return k61.o(intValue, num != null ? num.intValue() : 0, I30.N, new C7297sL(this.a, intValue, arrayList, this.b, this.c, 2));
    }
}
