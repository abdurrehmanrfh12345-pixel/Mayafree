package defpackage;

import androidx.compose.ui.layout.a;
import java.util.List;
import java.util.NoSuchElementException;

/* renamed from: hJ0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4540hJ0 implements I61 {
    public final /* synthetic */ int a;
    public final Object b;

    public /* synthetic */ C4540hJ0(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // defpackage.I61
    public final J61 f(K61 k61, List list, long j) {
        switch (this.a) {
            case 0:
                return k61.o(JQ.i(j), JQ.h(j), I30.N, new C80(11, list, this));
            default:
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    F61 f61 = (F61) list.get(i);
                    if (a.a(f61) == S02.N) {
                        AbstractC8693xv1 b = f61.b(j);
                        int size2 = list.size();
                        for (int i2 = 0; i2 < size2; i2++) {
                            F61 f612 = (F61) list.get(i2);
                            if (a.a(f612) == S02.O) {
                                AbstractC8693xv1 b2 = f612.b(JQ.b(I03.n(-b.N, 0, 2, j), 0, 0, 0, 0, 11));
                                int i3 = b.N + b2.N;
                                int max = Math.max(b2.O, b.O);
                                float f = b2.O;
                                C3967f12 c3967f12 = (C3967f12) this.b;
                                c3967f12.V.i(f);
                                c3967f12.T.i(i3);
                                return k61.o(i3, max, I30.N, new C2714a12(b2, b.N / 2, (max - b2.O) / 2, b, AbstractC4078fT0.e(c3967f12.c() * b2.N), (max - b.O) / 2));
                            }
                        }
                        throw new NoSuchElementException("Collection contains no element matching the predicate.");
                    }
                }
                throw new NoSuchElementException("Collection contains no element matching the predicate.");
        }
    }
}
