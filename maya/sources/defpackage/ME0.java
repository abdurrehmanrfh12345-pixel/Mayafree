package defpackage;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class ME0 {
    public List a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public final Object g;
    public final Object h;
    public final Object i;

    public ME0(C8270wE0 c8270wE0) {
        this.g = c8270wE0;
        ArrayList arrayList = new ArrayList();
        arrayList.add(new JE0(0, 0));
        this.h = arrayList;
        this.e = -1;
        this.i = new ArrayList();
        this.a = H30.N;
    }

    public static ME0 a(ME0 me0, int i, M50 m50, PJ1 pj1, int i2) {
        if ((i2 & 1) != 0) {
            i = me0.b;
        }
        int i3 = i;
        if ((i2 & 2) != 0) {
            m50 = (M50) me0.h;
        }
        M50 m502 = m50;
        if ((i2 & 4) != 0) {
            pj1 = (PJ1) me0.i;
        }
        int i4 = me0.c;
        int i5 = me0.d;
        int i6 = me0.e;
        return new ME0((TE1) me0.g, me0.a, i3, m502, pj1, i4, i5, i6);
    }

    public int b() {
        return ((int) Math.sqrt((e() * 1.0d) / this.f)) + 1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x00a3, code lost:
    
        if (r9 < r7) goto L34;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public LE0 c(int i) {
        int i2;
        int i3;
        int i4;
        List list;
        boolean z = true;
        if (!((C8270wE0) this.g).c) {
            int i5 = this.f;
            int i6 = i * i5;
            int e = e() - i6;
            if (i5 > e) {
                i5 = e;
            }
            if (i5 < 0) {
                i5 = 0;
            }
            if (i5 == this.a.size()) {
                list = this.a;
            } else {
                ArrayList arrayList = new ArrayList(i5);
                for (int i7 = 0; i7 < i5; i7++) {
                    arrayList.add(new C2430Xj0(AbstractC2851aZ2.a(1)));
                }
                this.a = arrayList;
                list = arrayList;
            }
            return new LE0(i6, list);
        }
        int b = i / b();
        ArrayList arrayList2 = (ArrayList) this.h;
        int min = Math.min(b, arrayList2.size() - 1);
        int b2 = b() * min;
        int i8 = ((JE0) arrayList2.get(min)).a;
        int i9 = ((JE0) arrayList2.get(min)).b;
        int i10 = this.b;
        ArrayList arrayList3 = (ArrayList) this.i;
        if (b2 <= i10 && i10 <= i) {
            i8 = this.c;
            i9 = this.d;
            b2 = i10;
        } else if (min == this.e && (i2 = i - b2) < arrayList3.size()) {
            i8 = ((Number) arrayList3.get(i2)).intValue();
            b2 = i;
            i9 = 0;
        }
        if (b2 % b() == 0) {
            int b3 = b();
            int i11 = i - b2;
            if (2 <= i11) {
            }
        }
        z = false;
        if (z) {
            this.e = min;
            arrayList3.clear();
        }
        if (b2 > i) {
            throw new IllegalStateException("currentLine > lineIndex".toString());
        }
        while (b2 < i && i8 < e()) {
            if (z) {
                arrayList3.add(Integer.valueOf(i8));
            }
            int i12 = 0;
            while (i12 < this.f && i8 < e()) {
                if (i9 == 0) {
                    i4 = i9;
                    i9 = g(i8);
                } else {
                    i4 = 0;
                }
                i12 += i9;
                if (i12 > this.f) {
                    break;
                }
                i8++;
                i9 = i4;
            }
            b2++;
            if (b2 % b() == 0 && i8 < e()) {
                if (arrayList2.size() != b2 / b()) {
                    throw new IllegalStateException("invalid starting point".toString());
                }
                arrayList2.add(new JE0(i8, i9));
            }
        }
        this.b = i;
        this.c = i8;
        this.d = i9;
        ArrayList arrayList4 = new ArrayList();
        int i13 = 0;
        int i14 = i8;
        while (i13 < this.f && i14 < e()) {
            if (i9 == 0) {
                int i15 = i9;
                i9 = g(i14);
                i3 = i15;
            } else {
                i3 = 0;
            }
            i13 += i9;
            if (i13 > this.f) {
                break;
            }
            i14++;
            arrayList4.add(new C2430Xj0(AbstractC2851aZ2.a(i9)));
            i9 = i3;
        }
        return new LE0(i8, arrayList4);
    }

    public int d(int i) {
        int i2;
        if (e() <= 0) {
            return 0;
        }
        if (i >= e()) {
            throw new IllegalArgumentException("ItemIndex > total count".toString());
        }
        if (!((C8270wE0) this.g).c) {
            return i / this.f;
        }
        ArrayList arrayList = (ArrayList) this.h;
        int size = arrayList.size();
        TK.q(arrayList.size(), 0, size);
        int i3 = size - 1;
        int i4 = 0;
        while (true) {
            if (i4 > i3) {
                i2 = -(i4 + 1);
                break;
            }
            i2 = (i4 + i3) >>> 1;
            int i5 = ((JE0) arrayList.get(i2)).a - i;
            if (i5 >= 0) {
                if (i5 <= 0) {
                    break;
                }
                i3 = i2 - 1;
            } else {
                i4 = i2 + 1;
            }
        }
        if (i2 < 0) {
            i2 = (-i2) - 2;
        }
        int b = b() * i2;
        int i6 = ((JE0) arrayList.get(i2)).a;
        if (i6 > i) {
            throw new IllegalArgumentException("currentItemIndex > itemIndex".toString());
        }
        int i7 = 0;
        while (i6 < i) {
            int i8 = i6 + 1;
            int g = g(i6);
            i7 += g;
            int i9 = this.f;
            if (i7 >= i9) {
                if (i7 == i9) {
                    b++;
                    i7 = 0;
                } else {
                    b++;
                    i7 = g;
                }
            }
            if (b % b() == 0 && b / b() >= arrayList.size()) {
                arrayList.add(new JE0(i8 - (i7 > 0 ? 1 : 0), 0));
            }
            i6 = i8;
        }
        return g(i) + i7 > this.f ? b + 1 : b;
    }

    public int e() {
        return ((C8270wE0) this.g).b.O;
    }

    public JK1 f(PJ1 pj1) {
        List list = this.a;
        int size = list.size();
        int i = this.b;
        if (i >= size) {
            throw new IllegalStateException("Check failed.".toString());
        }
        this.f++;
        M50 m50 = (M50) this.h;
        if (m50 != null) {
            C1414Np0 c1414Np0 = pj1.a;
            C1414Np0 c1414Np02 = ((O50) m50.f).b.i;
            if (c1414Np0.e != c1414Np02.e || !TX2.b(c1414Np0.d, c1414Np02.d)) {
                throw new IllegalStateException(("network interceptor " + list.get(i - 1) + " must retain the same host and port").toString());
            }
            if (this.f != 1) {
                throw new IllegalStateException(("network interceptor " + list.get(i - 1) + " must call proceed() exactly once").toString());
            }
        }
        int i2 = i + 1;
        ME0 a = a(this, i2, null, pj1, 58);
        InterfaceC1450Ny0 interfaceC1450Ny0 = (InterfaceC1450Ny0) list.get(i);
        JK1 a2 = interfaceC1450Ny0.a(a);
        if (a2 == null) {
            throw new NullPointerException("interceptor " + interfaceC1450Ny0 + " returned null");
        }
        if (m50 != null && i2 < list.size() && a.f != 1) {
            throw new IllegalStateException(("network interceptor " + interfaceC1450Ny0 + " must call proceed() exactly once").toString());
        }
        if (a2.T != null) {
            return a2;
        }
        throw new IllegalStateException(("interceptor " + interfaceC1450Ny0 + " returned a response with no body").toString());
    }

    public int g(int i) {
        KE0 ke0 = KE0.a;
        C2698Zy0 h = ((C8270wE0) this.g).b.h(i);
        return (int) ((C2430Xj0) ((C7770uE0) h.c).b.j(ke0, Integer.valueOf(i - h.a))).a;
    }

    public ME0(TE1 te1, List list, int i, M50 m50, PJ1 pj1, int i2, int i3, int i4) {
        this.g = te1;
        this.a = list;
        this.b = i;
        this.h = m50;
        this.i = pj1;
        this.c = i2;
        this.d = i3;
        this.e = i4;
    }
}
