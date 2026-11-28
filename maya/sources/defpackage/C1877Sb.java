package defpackage;

import androidx.compose.ui.layout.a;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

/* renamed from: Sb, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1877Sb implements I61 {
    public final /* synthetic */ int a;
    public final Object b;
    public final Object c;

    public /* synthetic */ C1877Sb(int i, Object obj, Object obj2) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // defpackage.I61
    public final J61 f(K61 k61, List list, long j) {
        AbstractC8693xv1 abstractC8693xv1;
        AbstractC8693xv1 abstractC8693xv12;
        switch (this.a) {
            case 0:
                ((YA1) this.b).setParentLayoutDirection((HD0) this.c);
                return k61.o(0, 0, I30.N, G1.r0);
            case 1:
                if (((InterfaceC0959Jf0) this.b) != null) {
                    int size = list.size();
                    for (int i = 0; i < size; i++) {
                        F61 f61 = (F61) list.get(i);
                        if (TX2.b(a.a(f61), "text")) {
                            abstractC8693xv1 = f61.b(JQ.b(j, 0, 0, 0, 0, 11));
                        }
                    }
                    throw new NoSuchElementException("Collection contains no element matching the predicate.");
                }
                abstractC8693xv1 = null;
                if (((InterfaceC0959Jf0) this.c) != null) {
                    int size2 = list.size();
                    for (int i2 = 0; i2 < size2; i2++) {
                        F61 f612 = (F61) list.get(i2);
                        if (TX2.b(a.a(f612), "icon")) {
                            abstractC8693xv12 = f612.b(j);
                        }
                    }
                    throw new NoSuchElementException("Collection contains no element matching the predicate.");
                }
                abstractC8693xv12 = null;
                int max = Math.max(abstractC8693xv1 != null ? abstractC8693xv1.N : 0, abstractC8693xv12 != null ? abstractC8693xv12.N : 0);
                int max2 = Math.max(k61.T((abstractC8693xv1 == null || abstractC8693xv12 == null) ? AbstractC3376cf2.a : AbstractC3376cf2.b), k61.J(AbstractC3376cf2.f) + (abstractC8693xv12 != null ? abstractC8693xv12.O : 0) + (abstractC8693xv1 != null ? abstractC8693xv1.O : 0));
                return k61.o(max, max2, I30.N, new C2875af2(abstractC8693xv1, abstractC8693xv12, k61, max, max2, abstractC8693xv1 != null ? Integer.valueOf(abstractC8693xv1.j0(S8.a)) : null, abstractC8693xv1 != null ? Integer.valueOf(abstractC8693xv1.j0(S8.b)) : null));
            default:
                ArrayList arrayList = new ArrayList(list.size());
                int size3 = list.size();
                for (int i3 = 0; i3 < size3; i3++) {
                    Object obj = list.get(i3);
                    if (!(((F61) obj).i() instanceof C5154jl2)) {
                        arrayList.add(obj);
                    }
                }
                List list2 = (List) ((InterfaceC0439Ef0) this.c).a();
                ArrayList arrayList2 = null;
                if (list2 != null) {
                    ArrayList arrayList3 = new ArrayList(list2.size());
                    int size4 = list2.size();
                    for (int i4 = 0; i4 < size4; i4++) {
                        WF1 wf1 = (WF1) list2.get(i4);
                        C1727Qp1 c1727Qp1 = wf1 != null ? new C1727Qp1(((F61) arrayList.get(i4)).b(I03.b((int) Math.floor(wf1.g()), (int) Math.floor(wf1.d()), 5)), new C8454wy0(MX2.a(Math.round(wf1.a), Math.round(wf1.b)))) : null;
                        if (c1727Qp1 != null) {
                            arrayList3.add(c1727Qp1);
                        }
                    }
                    arrayList2 = arrayList3;
                }
                ArrayList arrayList4 = new ArrayList(list.size());
                int size5 = list.size();
                for (int i5 = 0; i5 < size5; i5++) {
                    Object obj2 = list.get(i5);
                    if (((F61) obj2).i() instanceof C5154jl2) {
                        arrayList4.add(obj2);
                    }
                }
                return k61.o(JQ.i(j), JQ.h(j), I30.N, new C6401ok2(2, arrayList2, ZU2.d(arrayList4, (InterfaceC0439Ef0) this.b)));
        }
    }
}
