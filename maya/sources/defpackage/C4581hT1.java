package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;

/* renamed from: hT1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4581hT1 {
    public final long a;
    public long b;
    public long c;
    public final HashMap d;
    public Object e;

    public C4581hT1(long j) {
        this.a = j;
        this.b = Long.MIN_VALUE;
        this.d = new HashMap();
    }

    public InterfaceC3828eT1 a(ArrayList arrayList, int i, int i2, float f, float f2, long j) {
        Object next;
        if (j - this.a >= 20000) {
            return C3327cT1.a;
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object next2 = it.next();
            if (((A70) next2).a >= 0.8f) {
                arrayList2.add(next2);
            }
        }
        boolean isEmpty = arrayList2.isEmpty();
        EnumC4330gT1 enumC4330gT1 = EnumC4330gT1.O;
        if (isEmpty) {
            if (f >= 40.0f) {
                enumC4330gT1 = EnumC4330gT1.N;
            }
            return c(enumC4330gT1, null);
        }
        Iterator it2 = arrayList2.iterator();
        if (it2.hasNext()) {
            next = it2.next();
            if (it2.hasNext()) {
                A70 a70 = (A70) next;
                float f3 = a70.d * a70.e;
                do {
                    Object next3 = it2.next();
                    A70 a702 = (A70) next3;
                    float f4 = a702.d * a702.e;
                    if (Float.compare(f3, f4) < 0) {
                        next = next3;
                        f3 = f4;
                    }
                } while (it2.hasNext());
            }
        } else {
            next = null;
        }
        A70 a703 = (A70) next;
        Iterator it3 = arrayList2.iterator();
        if (!it3.hasNext()) {
            throw new NoSuchElementException();
        }
        float f5 = ((A70) it3.next()).b;
        while (it3.hasNext()) {
            f5 = Math.min(f5, ((A70) it3.next()).b);
        }
        Iterator it4 = arrayList2.iterator();
        if (!it4.hasNext()) {
            throw new NoSuchElementException();
        }
        float f6 = ((A70) it4.next()).c;
        while (it4.hasNext()) {
            f6 = Math.min(f6, ((A70) it4.next()).c);
        }
        Iterator it5 = arrayList2.iterator();
        if (!it5.hasNext()) {
            throw new NoSuchElementException();
        }
        A70 a704 = (A70) it5.next();
        float f7 = a704.b + a704.d;
        while (it5.hasNext()) {
            A70 a705 = (A70) it5.next();
            f7 = Math.max(f7, a705.b + a705.d);
        }
        Iterator it6 = arrayList2.iterator();
        if (!it6.hasNext()) {
            throw new NoSuchElementException();
        }
        A70 a706 = (A70) it6.next();
        float f8 = a706.c + a706.e;
        while (it6.hasNext()) {
            A70 a707 = (A70) it6.next();
            f8 = Math.max(f8, a707.c + a707.e);
        }
        float f9 = i;
        float f10 = ((f5 + f7) / 2.0f) / f9;
        float f11 = i2;
        float f12 = ((f6 + f8) / 2.0f) / f11;
        float f13 = f7 - f5;
        float f14 = f13 / f9;
        float f15 = (f8 - f6) / f11;
        C4079fT1 c4079fT1 = new C4079fT1(f10, f12, f14, f15);
        float min = Math.min(i, i2);
        if (f2 >= 55.0f) {
            float f16 = 0.2f * min;
            float f17 = a703.d;
            if (f17 < f16) {
                enumC4330gT1 = EnumC4330gT1.P;
            } else if (f17 > min * 0.9f || f13 > f9 * 0.92f) {
                enumC4330gT1 = EnumC4330gT1.Q;
            } else if (f12 < 0.24f) {
                enumC4330gT1 = EnumC4330gT1.S;
            } else if (f12 > 0.64f) {
                enumC4330gT1 = EnumC4330gT1.R;
            } else if (f10 < 0.32f || f10 > 0.68f) {
                enumC4330gT1 = EnumC4330gT1.T;
            } else {
                int i3 = J70.j;
                if (Math.abs(AbstractC8816yP2.b(a703).a) > 0.18f) {
                    enumC4330gT1 = EnumC4330gT1.U;
                } else {
                    float[] fArr = a703.f;
                    enumC4330gT1 = Math.abs((float) Math.toDegrees((double) ((float) Math.atan2((double) (fArr[3] - fArr[1]), (double) (fArr[2] - fArr[0]))))) > 12.0f ? EnumC4330gT1.V : null;
                }
            }
        }
        if (enumC4330gT1 != null) {
            return c(enumC4330gT1, c4079fT1);
        }
        C4079fT1 c4079fT12 = (C4079fT1) this.e;
        boolean z = c4079fT12 == null || j - this.c > 1000 || Math.abs(f10 - c4079fT12.a) > f14 * 0.08f || Math.abs(f12 - c4079fT12.b) > f15 * 0.08f || Math.abs(f14 - c4079fT12.c) > f14 * 0.12f;
        this.e = c4079fT1;
        this.c = j;
        if (z || this.b == Long.MIN_VALUE) {
            this.b = j;
        }
        float k = BU2.k(((float) (j - this.b)) / ((float) 700), 0.0f, 1.0f);
        return k >= 1.0f ? new C3578dT1(c4079fT1) : new C3077bT1(k, c4079fT1);
    }

    /* JADX WARN: Code restructure failed: missing block: B:113:0x0028, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public DA2 b(ArrayList arrayList, long j, boolean z) {
        int i;
        int i2;
        int i3;
        C3886ei c3886ei = (C3886ei) this.e;
        c3886ei.h(arrayList);
        while (true) {
            i = c3886ei.P;
            if (i <= 3) {
                break;
            }
            c3886ei.o();
        }
        int i4 = 2;
        if (i < 2) {
            return null;
        }
        if (c3886ei.isEmpty()) {
            i2 = 0;
        } else {
            Iterator it = c3886ei.iterator();
            i2 = 0;
            while (it.hasNext()) {
                List list = (List) it.next();
                if (!(list instanceof Collection) || !list.isEmpty()) {
                    Iterator it2 = list.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        if (((FA2) it2.next()).a == M80.P) {
                            i2++;
                            if (i2 < 0) {
                                TK.r();
                                throw null;
                            }
                        }
                    }
                }
            }
        }
        boolean z2 = i2 >= 2 && j - this.c >= this.a;
        ArrayList arrayList2 = new ArrayList();
        if (z) {
            ArrayList arrayList3 = new ArrayList();
            Iterator it3 = c3886ei.iterator();
            while (it3.hasNext()) {
                List list2 = (List) it3.next();
                ArrayList arrayList4 = new ArrayList();
                for (Object obj : list2) {
                    FA2 fa2 = (FA2) obj;
                    if (fa2.a == M80.N && fa2.b != null && !TX2.b(fa2.d, "boss")) {
                        arrayList4.add(obj);
                    }
                }
                ArrayList arrayList5 = new ArrayList(UK.t(arrayList4, 10));
                Iterator it4 = arrayList4.iterator();
                while (it4.hasNext()) {
                    FA2 fa22 = (FA2) it4.next();
                    arrayList5.add(new C1727Qp1(fa22.b, fa22.c));
                }
                YK.w(SK.E(arrayList5), arrayList3);
            }
            for (C1727Qp1 c1727Qp1 : SK.E(arrayList3)) {
                String str = (String) c1727Qp1.N;
                String str2 = (String) c1727Qp1.O;
                if (arrayList3.isEmpty()) {
                    i3 = 0;
                } else {
                    Iterator it5 = arrayList3.iterator();
                    i3 = 0;
                    while (it5.hasNext()) {
                        if (TX2.b(((C1727Qp1) it5.next()).N, str) && (i3 = i3 + 1) < 0) {
                            TK.r();
                            throw null;
                        }
                    }
                }
                if (i3 >= i4) {
                    HashMap hashMap = this.d;
                    Long l = (Long) hashMap.get(str);
                    if (l == null) {
                        l = -4611686018427387904L;
                    }
                    if (j - l.longValue() >= this.b) {
                        arrayList2.add(str2);
                        hashMap.put(str, Long.valueOf(j));
                    }
                    i4 = 2;
                }
            }
        }
        if (!z2 && arrayList2.isEmpty()) {
            return null;
        }
        if (z2) {
            this.c = j;
        }
        return new DA2(arrayList2, z2);
    }

    public C2826aT1 c(EnumC4330gT1 enumC4330gT1, C4079fT1 c4079fT1) {
        HashMap hashMap = this.d;
        Integer num = (Integer) hashMap.get(enumC4330gT1);
        if (num == null) {
            num = 0;
        }
        hashMap.put(enumC4330gT1, Integer.valueOf(num.intValue() + 1));
        this.b = Long.MIN_VALUE;
        this.e = null;
        return new C2826aT1(enumC4330gT1, c4079fT1);
    }

    public EnumC4330gT1 d() {
        Object next;
        Iterator it = this.d.entrySet().iterator();
        if (it.hasNext()) {
            next = it.next();
            if (it.hasNext()) {
                int intValue = ((Number) ((Map.Entry) next).getValue()).intValue();
                do {
                    Object next2 = it.next();
                    int intValue2 = ((Number) ((Map.Entry) next2).getValue()).intValue();
                    if (intValue < intValue2) {
                        next = next2;
                        intValue = intValue2;
                    }
                } while (it.hasNext());
            }
        } else {
            next = null;
        }
        Map.Entry entry = (Map.Entry) next;
        if (entry != null) {
            return (EnumC4330gT1) entry.getKey();
        }
        return null;
    }

    public C4581hT1() {
        this.a = 60000L;
        this.b = 600000L;
        this.e = new C3886ei();
        this.c = -4611686018427387904L;
        this.d = new HashMap();
    }
}
