package defpackage;

import androidx.security.crypto.MasterKey;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;

/* renamed from: Me, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1265Me implements InterfaceC8641xi1, InterfaceC0705Gt2 {
    public final int N;
    public final int O;
    public final Object P;

    public C1265Me(int i, int i2, int i3) {
        switch (i3) {
            case 2:
                this.P = null;
                this.N = i;
                int i4 = i2 & 7;
                this.O = i4 == 0 ? 8 : i4;
                return;
            default:
                this.N = i;
                this.O = i2;
                this.P = new C3886ei();
                return;
        }
    }

    public synchronized void c(List list) {
        if (list.isEmpty()) {
            return;
        }
        ((C3886ei) this.P).h(list);
        while (true) {
            C3886ei c3886ei = (C3886ei) this.P;
            if (c3886ei.P <= this.N) {
                return;
            } else {
                c3886ei.o();
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0046, code lost:
    
        r2 = r2 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0048, code lost:
    
        if (r2 < 0) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x004b, code lost:
    
        defpackage.TK.r();
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x004f, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0017, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized int d() {
        int i;
        try {
            C3886ei<List> c3886ei = (C3886ei) this.P;
            i = 0;
            if (!(c3886ei instanceof Collection) || !c3886ei.isEmpty()) {
                for (List list : c3886ei) {
                    if (!(list instanceof Collection) || !list.isEmpty()) {
                        Iterator it = list.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            if (((C70) it.next()).b.a != M80.Q) {
                                break;
                            }
                        }
                    }
                }
            }
        } finally {
        }
        return i;
    }

    @Override // defpackage.InterfaceC8641xi1
    public int e(int i) {
        int e = ((InterfaceC8641xi1) this.P).e(i);
        if (i >= 0 && i <= this.O) {
            AbstractC5937mt2.c(e, this.N, i);
        }
        return e;
    }

    @Override // defpackage.InterfaceC0705Gt2
    public int f() {
        return this.O;
    }

    @Override // defpackage.InterfaceC8641xi1
    public int g(int i) {
        int g = ((InterfaceC8641xi1) this.P).g(i);
        if (i >= 0 && i <= this.N) {
            AbstractC5937mt2.b(g, this.O, i);
        }
        return g;
    }

    public synchronized List h() {
        Object obj;
        int i;
        int i2;
        int i3;
        M80 m80;
        try {
            C3886ei c3886ei = (C3886ei) this.P;
            ArrayList arrayList = new ArrayList();
            Iterator it = c3886ei.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                List list = (List) next;
                if (!(list instanceof Collection) || !list.isEmpty()) {
                    Iterator it2 = list.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        if (((C70) it2.next()).b.a != M80.Q) {
                            arrayList.add(next);
                            break;
                        }
                    }
                }
            }
            if (arrayList.isEmpty()) {
                List list2 = (List) ((C3886ei) this.P).m();
                return list2 != null ? SK.l0(list2, 1) : H30.N;
            }
            int size = arrayList.size();
            ArrayList arrayList2 = new ArrayList();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Iterator it3 = arrayList.iterator();
            while (it3.hasNext()) {
                for (C70 c70 : (List) it3.next()) {
                    N80 n80 = c70.b.b;
                    if (n80 != null) {
                        String str = n80.a;
                        Object obj2 = linkedHashMap.get(str);
                        if (obj2 == null) {
                            obj2 = new ArrayList();
                            linkedHashMap.put(str, obj2);
                        }
                        ((List) obj2).add(c70);
                    }
                }
            }
            Iterator it4 = linkedHashMap.entrySet().iterator();
            int i4 = 0;
            while (it4.hasNext()) {
                List list3 = (List) ((Map.Entry) it4.next()).getValue();
                if ((list3 instanceof Collection) && list3.isEmpty()) {
                    i2 = 0;
                } else {
                    Iterator it5 = list3.iterator();
                    i2 = 0;
                    while (it5.hasNext()) {
                        if (((C70) it5.next()).b.a == M80.N && (i2 = i2 + 1) < 0) {
                            TK.r();
                            throw null;
                        }
                    }
                }
                if ((list3 instanceof Collection) && list3.isEmpty()) {
                    i3 = 0;
                } else {
                    Iterator it6 = list3.iterator();
                    i3 = 0;
                    while (it6.hasNext()) {
                        M80 m802 = ((C70) it6.next()).b.a;
                        if (m802 == M80.N || m802 == M80.O) {
                            i3++;
                            if (i3 < 0) {
                                TK.r();
                                throw null;
                            }
                        }
                    }
                }
                Iterator it7 = list3.iterator();
                if (!it7.hasNext()) {
                    throw new NoSuchElementException();
                }
                Object next2 = it7.next();
                if (it7.hasNext()) {
                    float f = ((C70) next2).b.c;
                    do {
                        Object next3 = it7.next();
                        float f2 = ((C70) next3).b.c;
                        if (Float.compare(f, f2) < 0) {
                            next2 = next3;
                            f = f2;
                        }
                    } while (it7.hasNext());
                }
                C70 c702 = (C70) next2;
                if (i2 * 2 > size) {
                    m80 = M80.N;
                } else if (i3 * 2 > size) {
                    m80 = M80.O;
                }
                arrayList2.add(new C70(c702.a, O80.a(c702.b, m80, 14)));
                i4++;
            }
            ArrayList arrayList3 = new ArrayList(UK.t(arrayList, 10));
            Iterator it8 = arrayList.iterator();
            while (it8.hasNext()) {
                List list4 = (List) it8.next();
                if ((list4 instanceof Collection) && list4.isEmpty()) {
                    i = 0;
                } else {
                    Iterator it9 = list4.iterator();
                    i = 0;
                    while (it9.hasNext()) {
                        if (((C70) it9.next()).b.a != M80.Q && (i = i + 1) < 0) {
                            TK.r();
                            throw null;
                        }
                    }
                }
                arrayList3.add(Integer.valueOf(i));
            }
            List j0 = SK.j0(arrayList3);
            int intValue = ((Number) j0.get(j0.size() / 2)).intValue() - i4;
            if (intValue < 0) {
                intValue = 0;
            }
            Iterator it10 = ((Iterable) SK.S(arrayList)).iterator();
            while (true) {
                if (!it10.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it10.next();
                if (((C70) obj).b.a == M80.P) {
                    break;
                }
            }
            C70 c703 = (C70) obj;
            if (c703 == null) {
                c703 = (C70) SK.K((List) SK.S(arrayList));
            }
            for (int i5 = 0; i5 < intValue; i5++) {
                arrayList2.add(new C70(c703.a, new O80(M80.P, null, c703.b.c, 0.0f)));
            }
            return arrayList2;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // defpackage.InterfaceC0601Ft2
    public AbstractC7869ud m(long j, AbstractC7869ud abstractC7869ud, AbstractC7869ud abstractC7869ud2, AbstractC7869ud abstractC7869ud3) {
        return ((C1476Oe2) this.P).m(j, abstractC7869ud, abstractC7869ud2, abstractC7869ud3);
    }

    @Override // defpackage.InterfaceC0705Gt2
    public int n() {
        return this.N;
    }

    @Override // defpackage.InterfaceC0601Ft2
    public AbstractC7869ud o(long j, AbstractC7869ud abstractC7869ud, AbstractC7869ud abstractC7869ud2, AbstractC7869ud abstractC7869ud3) {
        return ((C1476Oe2) this.P).o(j, abstractC7869ud, abstractC7869ud2, abstractC7869ud3);
    }

    public C1265Me(InterfaceC8641xi1 interfaceC8641xi1, int i, int i2) {
        this.P = interfaceC8641xi1;
        this.N = i;
        this.O = i2;
    }

    public C1265Me(int i) {
        switch (i) {
            case 2:
                this.P = new C1265Me[MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE];
                this.N = 0;
                this.O = 0;
                return;
            default:
                this.N = 3;
                this.O = 12;
                this.P = new HashMap();
                return;
        }
    }

    public C1265Me(int i, int i2, InterfaceC0439Ef0 interfaceC0439Ef0) {
        this.N = i;
        this.O = i2;
        this.P = interfaceC0439Ef0;
    }

    public C1265Me(int i, int i2, InterfaceC5223k20 interfaceC5223k20) {
        this.N = i;
        this.O = i2;
        this.P = new C1476Oe2(new C0527Fb0(i, i2, interfaceC5223k20));
    }
}
