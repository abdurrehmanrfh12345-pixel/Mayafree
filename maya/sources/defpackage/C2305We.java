package defpackage;

import androidx.compose.ui.layout.a;
import java.util.List;
import java.util.NoSuchElementException;

/* renamed from: We, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2305We implements I61 {
    public final /* synthetic */ C1961Sw a;
    public final /* synthetic */ InterfaceC2421Xh b;
    public final /* synthetic */ InterfaceC2629Zh c;
    public final /* synthetic */ int d = 0;

    public C2305We(C1961Sw c1961Sw, InterfaceC2421Xh interfaceC2421Xh, C2317Wh c2317Wh) {
        this.a = c1961Sw;
        this.b = interfaceC2421Xh;
        this.c = c2317Wh;
    }

    @Override // defpackage.I61
    public final J61 f(K61 k61, List list, long j) {
        int i;
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            F61 f61 = (F61) list.get(i2);
            if (TX2.b(a.a(f61), "navigationIcon")) {
                AbstractC8693xv1 b = f61.b(JQ.b(j, 0, 0, 0, 0, 14));
                int size2 = list.size();
                for (int i3 = 0; i3 < size2; i3++) {
                    F61 f612 = (F61) list.get(i3);
                    if (TX2.b(a.a(f612), "actionIcons")) {
                        AbstractC8693xv1 b2 = f612.b(JQ.b(j, 0, 0, 0, 0, 14));
                        if (JQ.i(j) == Integer.MAX_VALUE) {
                            i = JQ.i(j);
                        } else {
                            i = (JQ.i(j) - b.N) - b2.N;
                            if (i < 0) {
                                i = 0;
                            }
                        }
                        int i4 = i;
                        int size3 = list.size();
                        for (int i5 = 0; i5 < size3; i5++) {
                            F61 f613 = (F61) list.get(i5);
                            if (TX2.b(a.a(f613), "title")) {
                                AbstractC8693xv1 b3 = f613.b(JQ.b(j, 0, i4, 0, 0, 12));
                                C0683Go0 c0683Go0 = S8.b;
                                int j0 = b3.j0(c0683Go0) != Integer.MIN_VALUE ? b3.j0(c0683Go0) : 0;
                                getClass();
                                int h = JQ.h(j) == Integer.MAX_VALUE ? JQ.h(j) : JQ.h(j) + (Float.isNaN(0.0f) ? 0 : AbstractC4078fT0.e(0.0f));
                                return k61.o(JQ.i(j), h, I30.N, new C2201Ve(b, h, b3, this.b, j, b2, k61, this.c, this.d, j0));
                            }
                        }
                        throw new NoSuchElementException("Collection contains no element matching the predicate.");
                    }
                }
                throw new NoSuchElementException("Collection contains no element matching the predicate.");
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }
}
