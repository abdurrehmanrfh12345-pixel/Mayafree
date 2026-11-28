package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

/* renamed from: Xm0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC2442Xm0 {
    public static volatile InterfaceC0543Ff0 a;
    public static final C2026Tm0 b = new C2026Tm0(0.0f, 0, 0.0f, 16383);
    public static final C6534pH1 c = new C6534pH1("^(?:h+[aeiou]+h*n?|[aeiou]h+|ह[ाेीोुैौ]?[ँं]?ह?)+$");
    public static final C6534pH1 d = new C6534pH1("h+[aeiou]+|ह");
    public static final C7700tx0 e = new C7700tx0(8);

    /* JADX WARN: Removed duplicated region for block: B:151:0x0313  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0316  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C2130Um0 a(List list, boolean z, boolean z2, C2026Tm0 c2026Tm0) {
        float f;
        float f2;
        float f3;
        EnumC2234Vm0 enumC2234Vm0;
        float f4;
        int i;
        float f5;
        int i2;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            f = c2026Tm0.h;
            if (!hasNext) {
                break;
            }
            Object next = it.next();
            if (((C2338Wm0) next).e >= f) {
                arrayList.add(next);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : list) {
            if (((C2338Wm0) obj).e >= f) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator it2 = arrayList2.iterator();
        while (true) {
            boolean hasNext2 = it2.hasNext();
            f2 = c2026Tm0.a;
            if (!hasNext2) {
                break;
            }
            Object next2 = it2.next();
            if (((C2338Wm0) next2).b >= f2) {
                arrayList3.add(next2);
            }
        }
        float f6 = c2026Tm0.i;
        if (!Float.isNaN(f6)) {
            List k0 = SK.k0(list, new IT(25));
            ArrayList arrayList4 = new ArrayList();
            int i3 = 0;
            while (i3 < k0.size()) {
                C2338Wm0 c2338Wm0 = (C2338Wm0) k0.get(i3);
                if (c2338Wm0.e < f || c2338Wm0.f < f6) {
                    f5 = f;
                    i3++;
                } else {
                    int i4 = i3;
                    while (true) {
                        i2 = i4 + 1;
                        if (i2 >= k0.size()) {
                            break;
                        }
                        C2338Wm0 c2338Wm02 = (C2338Wm0) k0.get(i2);
                        if (c2338Wm02.e < f || c2338Wm02.f < f6) {
                            break;
                        }
                        f5 = f;
                        if (((C2338Wm0) k0.get(i2)).a - ((C2338Wm0) k0.get(i4)).a >= 600) {
                            break;
                        }
                        i4 = i2;
                        f = f5;
                    }
                    f5 = f;
                    List subList = k0.subList(i3, i2);
                    if (subList.size() < c2026Tm0.j) {
                        if (!subList.isEmpty()) {
                            Iterator it3 = subList.iterator();
                            while (it3.hasNext()) {
                                if (((C2338Wm0) it3.next()).f >= c2026Tm0.k) {
                                }
                            }
                        }
                        i3 = i2;
                    }
                    arrayList4.addAll(subList);
                    i3 = i2;
                }
                f = f5;
            }
            ArrayList arrayList5 = new ArrayList();
            Iterator it4 = arrayList2.iterator();
            while (it4.hasNext()) {
                Object next3 = it4.next();
                C2338Wm0 c2338Wm03 = (C2338Wm0) next3;
                if (!arrayList3.isEmpty()) {
                    Iterator it5 = arrayList3.iterator();
                    while (it5.hasNext()) {
                        if (((C2338Wm0) it5.next()) == c2338Wm03) {
                            break;
                        }
                    }
                }
                if (!arrayList4.isEmpty()) {
                    Iterator it6 = arrayList4.iterator();
                    while (it6.hasNext()) {
                        if (((C2338Wm0) it6.next()) == c2338Wm03) {
                            arrayList5.add(next3);
                            break;
                        }
                    }
                }
            }
            arrayList3 = arrayList5;
        }
        Iterator it7 = arrayList.iterator();
        if (!it7.hasNext()) {
            throw new NoSuchElementException();
        }
        float f7 = ((C2338Wm0) it7.next()).b;
        while (it7.hasNext()) {
            f7 = Math.max(f7, ((C2338Wm0) it7.next()).b);
        }
        boolean z3 = !arrayList3.isEmpty();
        EnumC2234Vm0 enumC2234Vm02 = EnumC2234Vm0.O;
        EnumC2234Vm0 enumC2234Vm03 = EnumC2234Vm0.Q;
        if (!z3) {
            ArrayList arrayList6 = new ArrayList();
            Iterator it8 = arrayList.iterator();
            while (it8.hasNext()) {
                Object next4 = it8.next();
                if (((C2338Wm0) next4).c >= c2026Tm0.f) {
                    arrayList6.add(next4);
                }
            }
            Iterator it9 = arrayList.iterator();
            if (!it9.hasNext()) {
                throw new NoSuchElementException();
            }
            float f8 = ((C2338Wm0) it9.next()).c;
            while (it9.hasNext()) {
                f8 = Math.max(f8, ((C2338Wm0) it9.next()).c);
            }
            if (f8 < c2026Tm0.e || arrayList6.size() < c2026Tm0.g || z2) {
                return null;
            }
            return new C2130Um0(2, z ? enumC2234Vm02 : enumC2234Vm03, f8, arrayList6.size(), false, 0, 0.0f, 112);
        }
        if (z2) {
            enumC2234Vm0 = EnumC2234Vm0.R;
            f3 = f7;
        } else if (z) {
            ArrayList arrayList7 = new ArrayList();
            Iterator it10 = arrayList.iterator();
            while (it10.hasNext()) {
                Object next5 = it10.next();
                C2338Wm0 c2338Wm04 = (C2338Wm0) next5;
                if (c2338Wm04.d >= c2026Tm0.l) {
                    if (!arrayList3.isEmpty()) {
                        Iterator it11 = arrayList3.iterator();
                        while (it11.hasNext()) {
                            if (((C2338Wm0) it11.next()) == c2338Wm04) {
                                break;
                            }
                        }
                    }
                    arrayList7.add(next5);
                }
            }
            if (arrayList7.isEmpty()) {
                f3 = f7;
            } else {
                Iterator it12 = arrayList3.iterator();
                if (!it12.hasNext()) {
                    throw new NoSuchElementException();
                }
                long j = ((C2338Wm0) it12.next()).a;
                while (it12.hasNext()) {
                    long j2 = ((C2338Wm0) it12.next()).a;
                    if (j > j2) {
                        j = j2;
                    }
                }
                Iterator it13 = arrayList3.iterator();
                if (!it13.hasNext()) {
                    throw new NoSuchElementException();
                }
                long j3 = ((C2338Wm0) it13.next()).a;
                while (it13.hasNext()) {
                    long j4 = ((C2338Wm0) it13.next()).a;
                    if (j3 < j4) {
                        j3 = j4;
                    }
                }
                Iterator it14 = arrayList7.iterator();
                if (!it14.hasNext()) {
                    throw new NoSuchElementException();
                }
                long j5 = ((C2338Wm0) it14.next()).a;
                while (it14.hasNext()) {
                    long j6 = j;
                    long j7 = ((C2338Wm0) it14.next()).a;
                    if (j5 > j7) {
                        j5 = j7;
                    }
                    j = j6;
                }
                long j8 = j;
                Iterator it15 = arrayList7.iterator();
                if (!it15.hasNext()) {
                    throw new NoSuchElementException();
                }
                long j9 = ((C2338Wm0) it15.next()).a;
                while (it15.hasNext()) {
                    float f9 = f7;
                    long j10 = ((C2338Wm0) it15.next()).a;
                    if (j9 < j10) {
                        j9 = j10;
                    }
                    f7 = f9;
                }
                f3 = f7;
                if (j3 < j5) {
                    enumC2234Vm02 = EnumC2234Vm0.N;
                } else if (j8 > j9) {
                    enumC2234Vm02 = EnumC2234Vm0.P;
                }
            }
            enumC2234Vm0 = enumC2234Vm02;
        } else {
            f3 = f7;
            enumC2234Vm0 = enumC2234Vm03;
        }
        if (!Float.isNaN(f6) && !arrayList.isEmpty()) {
            Iterator it16 = arrayList.iterator();
            while (it16.hasNext()) {
                if (!Float.isNaN(((C2338Wm0) it16.next()).f)) {
                    Iterator it17 = arrayList.iterator();
                    if (!it17.hasNext()) {
                        throw new NoSuchElementException();
                    }
                    C2338Wm0 c2338Wm05 = (C2338Wm0) it17.next();
                    float f10 = Float.isNaN(c2338Wm05.f) ? 0.0f : c2338Wm05.f;
                    while (it17.hasNext()) {
                        C2338Wm0 c2338Wm06 = (C2338Wm0) it17.next();
                        f10 = Math.max(f10, Float.isNaN(c2338Wm06.f) ? 0.0f : c2338Wm06.f);
                    }
                    f4 = f10;
                    int size = arrayList3.size();
                    if (arrayList3.isEmpty()) {
                        Iterator it18 = arrayList3.iterator();
                        int i5 = 0;
                        while (it18.hasNext()) {
                            if (((C2338Wm0) it18.next()).b < f2 && (i5 = i5 + 1) < 0) {
                                TK.r();
                                throw null;
                            }
                        }
                        i = i5;
                    } else {
                        i = 0;
                    }
                    return new C2130Um0(1, enumC2234Vm0, f3, size, false, i, f4, 16);
                }
            }
        }
        f4 = Float.NaN;
        int size2 = arrayList3.size();
        if (arrayList3.isEmpty()) {
        }
        return new C2130Um0(1, enumC2234Vm0, f3, size2, false, i, f4, 16);
    }
}
