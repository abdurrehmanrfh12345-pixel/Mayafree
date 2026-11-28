package defpackage;

import java.util.ArrayList;
import java.util.List;

/* renamed from: hM1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4553hM1 extends SD0 {
    public static final C4553hM1 c = new C4553hM1("Undefined intrinsics block and it is required", 0);
    public final /* synthetic */ int b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C4553hM1(String str, int i) {
        super(str);
        this.b = i;
    }

    @Override // defpackage.I61
    public final J61 f(K61 k61, List list, long j) {
        switch (this.b) {
            case 0:
                boolean isEmpty = list.isEmpty();
                I30 i30 = I30.N;
                if (isEmpty) {
                    return k61.o(JQ.k(j), JQ.j(j), i30, XD1.h0);
                }
                if (list.size() == 1) {
                    AbstractC8693xv1 b = ((F61) list.get(0)).b(j);
                    return k61.o(I03.i(b.N, j), I03.h(b.O, j), i30, new C2189Vb(b, 9));
                }
                ArrayList arrayList = new ArrayList(list.size());
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    arrayList.add(((F61) list.get(i)).b(j));
                }
                int size2 = arrayList.size();
                int i2 = 0;
                int i3 = 0;
                for (int i4 = 0; i4 < size2; i4++) {
                    AbstractC8693xv1 abstractC8693xv1 = (AbstractC8693xv1) arrayList.get(i4);
                    i2 = Math.max(abstractC8693xv1.N, i2);
                    i3 = Math.max(abstractC8693xv1.O, i3);
                }
                return k61.o(I03.i(i2, j), I03.h(i3, j), i30, new MR0(22, arrayList));
            default:
                throw new IllegalStateException("Undefined measure and it is required".toString());
        }
    }
}
