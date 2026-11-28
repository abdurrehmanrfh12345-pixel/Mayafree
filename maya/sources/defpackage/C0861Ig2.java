package defpackage;

import androidx.security.crypto.MasterKey;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* renamed from: Ig2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0861Ig2 {
    public static final C0757Hg2 t = new C0757Hg2(0, 0, false, false, false, false, false);
    public int g;
    public int h;
    public int j;
    public int k;
    public int l;
    public int m;
    public long p;
    public long q;
    public final int a = 5000;
    public final int b = 2000;
    public final int c = 32;
    public final long d = 300;
    public final ArrayList e = new ArrayList();
    public ArrayList f = new ArrayList(MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE);
    public final ArrayList i = new ArrayList();
    public C0757Hg2 n = t;
    public final C8655xm o = new Object();
    public int r = 1;
    public final StringBuilder s = new StringBuilder();

    public static final int a(ArrayList arrayList) {
        Integer num = (Integer) SK.N(0, arrayList);
        int intValue = num != null ? num.intValue() : 1;
        if (intValue <= 0) {
            return 1;
        }
        return intValue;
    }

    public static C0341Dg2 h(C0445Eg2 c0445Eg2, C8655xm c8655xm, int i) {
        Object obj;
        ArrayList arrayList;
        int i2;
        String sb = c0445Eg2.b.toString();
        if (i > 0) {
            sb = AbstractC1564Pa2.B(i, sb);
        }
        List b = JY2.b(sb, c8655xm);
        ArrayList arrayList2 = new ArrayList(sb.length() + 8);
        StringBuilder sb2 = new StringBuilder(sb.length() + 8);
        Iterator it = b.iterator();
        int i3 = 0;
        while (true) {
            boolean hasNext = it.hasNext();
            obj = t;
            arrayList = c0445Eg2.c;
            if (!hasNext) {
                break;
            }
            C6074nR1 c6074nR1 = (C6074nR1) it.next();
            int i4 = c6074nR1.a;
            while (i3 < i4) {
                sb2.append(sb.charAt(i3));
                arrayList2.add(arrayList.get(i3));
                i3++;
            }
            int i5 = c6074nR1.a;
            if (i5 >= 0 && i5 <= TK.l(arrayList)) {
                obj = arrayList.get(i5);
            }
            C0757Hg2 c0757Hg2 = (C0757Hg2) obj;
            String str = c6074nR1.c;
            int length = str.length();
            for (int i6 = 0; i6 < length; i6++) {
                sb2.append(str.charAt(i6));
                arrayList2.add(c0757Hg2);
            }
            i3 = c6074nR1.b;
        }
        int length2 = sb.length();
        while (i3 < length2) {
            sb2.append(sb.charAt(i3));
            arrayList2.add(arrayList.get(i3));
            i3++;
        }
        if (c0445Eg2.d && i == 0) {
            sb2.append((char) 8230);
            arrayList2.add(obj);
        }
        String sb3 = sb2.toString();
        ArrayList arrayList3 = new ArrayList();
        for (int i7 = 0; i7 < arrayList2.size(); i7 = i2) {
            C0757Hg2 c0757Hg22 = (C0757Hg2) arrayList2.get(i7);
            i2 = i7 + 1;
            while (i2 < arrayList2.size() && TX2.b(arrayList2.get(i2), c0757Hg22)) {
                i2++;
            }
            if (!c0757Hg22.equals(obj)) {
                arrayList3.add(new C0653Gg2(i7, i2, c0757Hg22));
            }
        }
        return new C0341Dg2(c0445Eg2.a, sb3, arrayList3);
    }

    public final C0445Eg2 b() {
        ArrayList arrayList = this.i;
        if (arrayList.isEmpty()) {
            arrayList.add(new C0445Eg2(this.q));
        }
        int l = BU2.l(this.j, 0, arrayList.size() - 1);
        this.j = l;
        return (C0445Eg2) arrayList.get(l);
    }

    public final void c(int i) {
        C0445Eg2 b = b();
        ArrayList arrayList = b.c;
        StringBuilder sb = b.b;
        if (i == 0) {
            if (this.k < sb.length()) {
                sb.setLength(this.k);
                while (arrayList.size() > this.k) {
                    arrayList.remove(arrayList.size() - 1);
                }
                b.d = false;
                return;
            }
            return;
        }
        if (i != 1) {
            if (i != 2) {
                return;
            }
            sb.setLength(0);
            arrayList.clear();
            b.d = false;
            return;
        }
        int min = Math.min(this.k + 1, sb.length());
        for (int i2 = 0; i2 < min; i2++) {
            sb.setCharAt(i2, ' ');
            arrayList.set(i2, t);
        }
    }

    public final void d(long j, String str) {
        char c;
        int i;
        int i2;
        int i3;
        int i4;
        Integer num;
        Integer num2;
        int i5;
        C0757Hg2 c0757Hg2;
        int intValue;
        boolean z;
        int i6;
        int i7;
        char c2 = '\\';
        int i8 = 4;
        int i9 = 3;
        int i10 = 1;
        this.q = j;
        ArrayList arrayList = this.i;
        if (arrayList.isEmpty()) {
            arrayList.add(new C0445Eg2(j));
        }
        int length = str.length();
        int i11 = 0;
        while (i11 < length) {
            char charAt = str.charAt(i11);
            int C = AbstractC8195vw.C(this.r);
            StringBuilder sb = this.s;
            if (C != 0) {
                C0757Hg2 c0757Hg22 = t;
                if (C != i10) {
                    if (C != 2) {
                        if (C != i9) {
                            if (C == i8) {
                                this.r = charAt == c2 ? i10 : i8;
                            } else if (C == 5) {
                                this.r = i10;
                            }
                        } else if (charAt == 7) {
                            this.r = i10;
                        } else if (charAt == 27) {
                            this.r = 5;
                        }
                        c = c2;
                        i = i8;
                        i2 = i9;
                        i3 = i10;
                    } else {
                        int i12 = 48;
                        if (('0' > charAt || charAt >= '@') && (' ' > charAt || charAt >= '0')) {
                            String sb2 = sb.toString();
                            if (!AbstractC2396Xa2.u(sb2, "?", false) && !AbstractC2396Xa2.u(sb2, ">", false)) {
                                for (int i13 = 0; i13 < sb2.length(); i13 += i10) {
                                    char charAt2 = sb2.charAt(i13);
                                    if (' ' > charAt2 || charAt2 >= '0') {
                                    }
                                }
                                char[] cArr = new char[i10];
                                cArr[0] = ';';
                                List d0 = AbstractC1564Pa2.d0(sb2, cArr, 0, 6);
                                ArrayList arrayList2 = new ArrayList(UK.t(d0, 10));
                                Iterator it = d0.iterator();
                                while (it.hasNext()) {
                                    arrayList2.add(AbstractC2292Wa2.k(10, (String) it.next()));
                                }
                                if (charAt == 'm') {
                                    if (arrayList2.isEmpty()) {
                                        this.n = c0757Hg22;
                                    } else {
                                        int i14 = 0;
                                        while (i14 < arrayList2.size()) {
                                            Integer num3 = (Integer) arrayList2.get(i14);
                                            int intValue2 = num3 != null ? num3.intValue() : 0;
                                            if (intValue2 == 0) {
                                                this.n = c0757Hg22;
                                            } else if (intValue2 == i10) {
                                                this.n = C0757Hg2.a(this.n, 0, 0, true, false, false, false, false, 123);
                                            } else if (intValue2 == 2) {
                                                this.n = C0757Hg2.a(this.n, 0, 0, false, true, false, false, false, 119);
                                            } else if (intValue2 == i9) {
                                                this.n = C0757Hg2.a(this.n, 0, 0, false, false, true, false, false, 111);
                                            } else if (intValue2 == i8) {
                                                this.n = C0757Hg2.a(this.n, 0, 0, false, false, false, true, false, 95);
                                            } else if (intValue2 == 7) {
                                                this.n = C0757Hg2.a(this.n, 0, 0, false, false, false, false, true, 63);
                                            } else if (intValue2 == 21 || intValue2 == 22) {
                                                this.n = C0757Hg2.a(this.n, 0, 0, false, false, false, false, false, 115);
                                            } else if (intValue2 == 23) {
                                                this.n = C0757Hg2.a(this.n, 0, 0, false, false, false, false, false, 111);
                                            } else if (intValue2 == 24) {
                                                this.n = C0757Hg2.a(this.n, 0, 0, false, false, false, false, false, 95);
                                            } else if (intValue2 == 27) {
                                                this.n = C0757Hg2.a(this.n, 0, 0, false, false, false, false, false, 63);
                                            } else {
                                                int[] iArr = HP2.a;
                                                if (30 <= intValue2 && intValue2 < 38) {
                                                    this.n = C0757Hg2.a(this.n, iArr[BU2.l(intValue2 - 30, 0, 15)], 0, false, false, false, false, false, 126);
                                                } else if (90 <= intValue2 && intValue2 < 98) {
                                                    this.n = C0757Hg2.a(this.n, iArr[BU2.l(intValue2 - 82, 0, 15)], 0, false, false, false, false, false, 126);
                                                } else if (40 > intValue2 || intValue2 >= i12) {
                                                    if (100 <= intValue2 && intValue2 < 108) {
                                                        this.n = C0757Hg2.a(this.n, 0, iArr[BU2.l(intValue2 - 92, 0, 15)], false, false, false, false, false, 125);
                                                    } else if (intValue2 == 39) {
                                                        this.n = C0757Hg2.a(this.n, 0, 0, false, false, false, false, false, 126);
                                                    } else if (intValue2 == 49) {
                                                        this.n = C0757Hg2.a(this.n, 0, 0, false, false, false, false, false, 125);
                                                    } else if (intValue2 == 38 || intValue2 == i12) {
                                                        Integer num4 = (Integer) SK.N(i14 + 1, arrayList2);
                                                        if (num4 != null && num4.intValue() == 5) {
                                                            i14 += 2;
                                                            Integer num5 = (Integer) SK.N(i14, arrayList2);
                                                            if (num5 != null) {
                                                                int intValue3 = num5.intValue();
                                                                if (intValue3 < 0) {
                                                                    i5 = 0;
                                                                } else if (intValue3 < 16) {
                                                                    i5 = HP2.g(intValue3);
                                                                } else if (intValue3 < 232) {
                                                                    int i15 = intValue3 - 16;
                                                                    int[] iArr2 = {0, 95, 135, 175, 215, 255};
                                                                    i5 = HP2.j(iArr2[i15 / 36], iArr2[(i15 / 6) % 6], iArr2[i15 % 6]);
                                                                } else {
                                                                    if (intValue3 < 256) {
                                                                        int i16 = ((intValue3 - 232) * 10) + 8;
                                                                        i5 = HP2.j(i16, i16, i16);
                                                                    } else {
                                                                        i5 = 0;
                                                                    }
                                                                    num = Integer.valueOf(i5);
                                                                }
                                                                num = Integer.valueOf(i5);
                                                            } else {
                                                                num = null;
                                                            }
                                                            num2 = num;
                                                        } else {
                                                            if (num4 != null && num4.intValue() == 2) {
                                                                Integer num6 = (Integer) SK.N(i14 + 2, arrayList2);
                                                                Integer num7 = (Integer) SK.N(i14 + 3, arrayList2);
                                                                i14 += 4;
                                                                Integer num8 = (Integer) SK.N(i14, arrayList2);
                                                                if (num6 != null && num7 != null && num8 != null) {
                                                                    num2 = Integer.valueOf((BU2.l(num6.intValue(), 0, 255) << 16) | (-16777216) | (BU2.l(num7.intValue(), 0, 255) << 8) | BU2.l(num8.intValue(), 0, 255));
                                                                }
                                                            }
                                                            num2 = null;
                                                        }
                                                        if (num2 != null) {
                                                            if (intValue2 == 38) {
                                                                c0757Hg2 = this.n;
                                                                i7 = num2.intValue();
                                                                z = false;
                                                                i6 = 126;
                                                                intValue = 0;
                                                            } else {
                                                                c0757Hg2 = this.n;
                                                                intValue = num2.intValue();
                                                                z = false;
                                                                i6 = 125;
                                                                i7 = 0;
                                                            }
                                                            this.n = C0757Hg2.a(c0757Hg2, i7, intValue, false, false, z, false, false, i6);
                                                        }
                                                        i14++;
                                                        i10 = 1;
                                                        i8 = 4;
                                                        i9 = 3;
                                                        i12 = 48;
                                                    }
                                                    i14++;
                                                    i10 = 1;
                                                    i8 = 4;
                                                    i9 = 3;
                                                    i12 = 48;
                                                } else {
                                                    this.n = C0757Hg2.a(this.n, 0, iArr[BU2.l(intValue2 - 40, 0, 15)], false, false, false, false, false, 125);
                                                }
                                            }
                                            i14++;
                                            i10 = 1;
                                            i8 = 4;
                                            i9 = 3;
                                            i12 = 48;
                                        }
                                    }
                                    c = '\\';
                                } else {
                                    c = '\\';
                                    if (charAt == 'K') {
                                        Integer num9 = (Integer) SK.N(0, arrayList2);
                                        c(num9 != null ? num9.intValue() : 0);
                                    } else {
                                        int i17 = this.b;
                                        if (charAt == 'G') {
                                            this.k = BU2.l(a(arrayList2) - 1, 0, i17);
                                        } else if (charAt == 'C') {
                                            int a = a(arrayList2) + this.k;
                                            if (a <= i17) {
                                                i17 = a;
                                            }
                                            this.k = i17;
                                        } else if (charAt == 'D') {
                                            int a2 = this.k - a(arrayList2);
                                            if (a2 < 0) {
                                                a2 = 0;
                                            }
                                            this.k = a2;
                                        } else if (charAt == 'A') {
                                            int a3 = this.j - a(arrayList2);
                                            if (a3 < 0) {
                                                a3 = 0;
                                            }
                                            this.j = a3;
                                        } else if (charAt == 'B') {
                                            int a4 = a(arrayList2) + this.j;
                                            int size = arrayList.size() - 1;
                                            if (a4 > size) {
                                                a4 = size;
                                            }
                                            this.j = a4;
                                        } else if (charAt == 'E') {
                                            int a5 = a(arrayList2) + this.j;
                                            int size2 = arrayList.size() - 1;
                                            if (a5 > size2) {
                                                a5 = size2;
                                            }
                                            this.j = a5;
                                            this.k = 0;
                                        } else if (charAt == 'F') {
                                            int a6 = this.j - a(arrayList2);
                                            if (a6 < 0) {
                                                a6 = 0;
                                            }
                                            this.j = a6;
                                            this.k = 0;
                                        } else if (charAt == 's') {
                                            this.l = this.j;
                                            this.m = this.k;
                                        } else if (charAt == 'u') {
                                            this.j = BU2.l(this.l, 0, arrayList.size() - 1);
                                            this.k = this.m;
                                        } else if (charAt == 'J') {
                                            Integer num10 = (Integer) SK.N(0, arrayList2);
                                            int intValue4 = num10 != null ? num10.intValue() : 0;
                                            if (intValue4 == 0) {
                                                c(0);
                                                while (true) {
                                                    i4 = 1;
                                                    if (arrayList.size() - 1 > this.j) {
                                                        arrayList.remove(arrayList.size() - 1);
                                                    } else {
                                                        this.r = i4;
                                                        i3 = i4;
                                                        i2 = 3;
                                                        i = 4;
                                                    }
                                                }
                                            } else if (intValue4 == 2 || intValue4 == 3) {
                                                if ((!arrayList.isEmpty()) && ((C0445Eg2) SK.S(arrayList)).b.length() == 0) {
                                                    arrayList.remove(arrayList.size() - 1);
                                                }
                                                for (boolean z2 = true; arrayList.isEmpty() ^ z2; z2 = true) {
                                                    e((C0445Eg2) arrayList.remove(0));
                                                }
                                                arrayList.add(new C0445Eg2(this.q));
                                                this.j = 0;
                                                this.k = 0;
                                            }
                                        }
                                    }
                                }
                                i4 = 1;
                                this.r = i4;
                                i3 = i4;
                                i2 = 3;
                                i = 4;
                            }
                            i4 = i10;
                            c = '\\';
                            this.r = i4;
                            i3 = i4;
                            i2 = 3;
                            i = 4;
                        } else {
                            if (sb.length() < 64) {
                                sb.append(charAt);
                            }
                            i = i8;
                            i2 = i9;
                            i3 = i10;
                            c = '\\';
                        }
                    }
                    i11 += i3;
                    i8 = i;
                    i10 = i3;
                    c2 = c;
                    i9 = i2;
                } else {
                    c = c2;
                    this.r = i10;
                    if (charAt == '[') {
                        i2 = 3;
                        this.r = 3;
                        sb.setLength(0);
                        i = 4;
                    } else {
                        i2 = 3;
                        if (charAt == ']') {
                            i = 4;
                            this.r = 4;
                        } else {
                            i = 4;
                            if (charAt == '(' || charAt == ')' || charAt == '*' || charAt == '+') {
                                this.r = 6;
                            } else if (charAt == '7') {
                                this.l = this.j;
                                this.m = this.k;
                            } else if (charAt == '8') {
                                this.j = BU2.l(this.l, 0, arrayList.size() - 1);
                                this.k = this.m;
                            } else if (charAt == 'E') {
                                f();
                            } else if (charAt == 'c') {
                                this.n = c0757Hg22;
                            }
                        }
                    }
                }
            } else {
                c = c2;
                i = i8;
                i2 = i9;
                if (charAt == '\r') {
                    this.k = 0;
                } else if (charAt != 27) {
                    switch (charAt) {
                        case '\b':
                            int i18 = this.k;
                            if (i18 > 0) {
                                this.k = i18 - 1;
                                break;
                            }
                            break;
                        case '\t':
                            int i19 = ((this.k / 8) + 1) * 8;
                            while (this.k < i19) {
                                g(' ');
                            }
                            break;
                        case '\n':
                            f();
                            break;
                        default:
                            if (charAt >= ' ' && charAt != 127) {
                                g(charAt);
                                break;
                            }
                            break;
                    }
                } else {
                    this.r = 2;
                    sb.setLength(0);
                }
                i3 = 1;
                i11 += i3;
                i8 = i;
                i10 = i3;
                c2 = c;
                i9 = i2;
            }
            i3 = 1;
            i11 += i3;
            i8 = i;
            i10 = i3;
            c2 = c;
            i9 = i2;
        }
    }

    public final void e(C0445Eg2 c0445Eg2) {
        this.f.add(h(c0445Eg2, this.o, 0));
        this.g++;
        int size = this.f.size();
        ArrayList arrayList = this.e;
        if (size >= 256) {
            arrayList.add(this.f);
            this.f = new ArrayList(MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE);
        }
        while (this.i.size() + this.g > this.a && (!arrayList.isEmpty())) {
            List list = (List) arrayList.remove(0);
            this.g -= list.size();
            this.h = list.size() + this.h;
        }
    }

    public final void f() {
        this.p = this.q;
        this.k = 0;
        int i = this.j;
        ArrayList arrayList = this.i;
        if (i < arrayList.size() - 1) {
            this.j++;
            return;
        }
        arrayList.add(new C0445Eg2(this.q));
        this.j = arrayList.size() - 1;
        while (arrayList.size() > this.c) {
            e((C0445Eg2) arrayList.remove(0));
            this.j--;
            int i2 = this.l - 1;
            if (i2 < 0) {
                i2 = 0;
            }
            this.l = i2;
        }
    }

    public final void g(char c) {
        StringBuilder sb;
        int i;
        ArrayList arrayList;
        C0445Eg2 b = b();
        this.p = this.q;
        if (this.k >= this.b) {
            b.d = true;
            return;
        }
        while (true) {
            sb = b.b;
            int length = sb.length();
            i = this.k;
            arrayList = b.c;
            if (length >= i) {
                break;
            }
            sb.append(' ');
            arrayList.add(t);
        }
        if (i < sb.length()) {
            sb.setCharAt(this.k, c);
            arrayList.set(this.k, this.n);
        } else {
            sb.append(c);
            arrayList.add(this.n);
        }
        this.k++;
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x00cf, code lost:
    
        r11 = r13.substring(r12 + 1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x01a6, code lost:
    
        if (defpackage.C6824qR1.c(defpackage.AbstractC1564Pa2.j0(r2, ' ', r2)) != false) goto L95;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x01bb, code lost:
    
        if (defpackage.AbstractC1564Pa2.y(defpackage.AbstractC1564Pa2.i0(r13, "://", r13), ':') != false) goto L95;
     */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0190  */
    /* JADX WARN: Type inference failed for: r3v4, types: [xm, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C0549Fg2 i(long j) {
        int i;
        ArrayList v;
        int K;
        String j0;
        int i2 = -1;
        ArrayList arrayList = this.e;
        ArrayList arrayList2 = new ArrayList(arrayList.size() + 1);
        arrayList2.addAll(arrayList);
        if (!this.f.isEmpty()) {
            arrayList2.add(new ArrayList(this.f));
        }
        ?? obj = new Object();
        obj.a = this.o.a;
        ArrayList arrayList3 = this.i;
        ArrayList arrayList4 = new ArrayList(UK.t(arrayList3, 10));
        Iterator it = arrayList3.iterator();
        int i3 = 0;
        while (it.hasNext()) {
            Object next = it.next();
            int i4 = i3 + 1;
            if (i3 < 0) {
                TK.s();
                throw null;
            }
            C0445Eg2 c0445Eg2 = (C0445Eg2) next;
            if (i3 == this.j && j - this.p < this.d) {
                String sb = c0445Eg2.b.toString();
                if (sb.length() != 0) {
                    int length = sb.length();
                    while (length > 0) {
                        List list = C6824qR1.a;
                        char charAt = sb.charAt(length - 1);
                        if (!Character.isLetterOrDigit(charAt) && !AbstractC1564Pa2.y("_-./+=~:@", charAt)) {
                            break;
                        }
                        length += i2;
                    }
                    String substring = sb.substring(length);
                    if (substring.length() != 0) {
                        String substring2 = sb.substring(0, length);
                        List list2 = C6824qR1.a;
                        int i5 = 2;
                        if (substring.length() >= 2) {
                            int length2 = substring.length() + i2;
                            char c = ':';
                            if (length2 >= 0) {
                                while (true) {
                                    int i6 = length2 - 1;
                                    char charAt2 = substring.charAt(length2);
                                    if (charAt2 == '=' || charAt2 == c || charAt2 == '@') {
                                        break;
                                    }
                                    if (i6 < 0) {
                                        break;
                                    }
                                    length2 = i6;
                                    c = ':';
                                }
                                String str = null;
                                v = AbstractC6140ni.v(new String[]{substring, str});
                                if (!v.isEmpty()) {
                                    Iterator it2 = v.iterator();
                                    while (it2.hasNext()) {
                                        String str2 = (String) it2.next();
                                        if (str2.length() >= i5) {
                                            ArrayList arrayList5 = C6824qR1.o;
                                            if (!(arrayList5 instanceof Collection) || !arrayList5.isEmpty()) {
                                                Iterator it3 = arrayList5.iterator();
                                                while (it3.hasNext()) {
                                                    String str3 = (String) it3.next();
                                                    if (AbstractC2396Xa2.u(str2, str3, false) || AbstractC2396Xa2.u(str3, str2, false)) {
                                                        break;
                                                    }
                                                }
                                            }
                                        }
                                        i5 = 2;
                                    }
                                }
                                K = AbstractC1564Pa2.K(substring, '=', 0, false, 6);
                                if (K > 0 || !C6824qR1.c(substring.substring(0, K))) {
                                    String obj2 = AbstractC1564Pa2.u0(substring2).toString();
                                    j0 = AbstractC1564Pa2.j0(obj2, ' ', obj2);
                                    if (AbstractC2396Xa2.u(j0, "--", false)) {
                                        List d0 = AbstractC1564Pa2.d0("token|password|passwd|pass|api-key|apikey|api_key|secret|auth-token|access-token|key", new char[]{'|'}, 0, 6);
                                        if (!d0.isEmpty()) {
                                            Iterator it4 = d0.iterator();
                                            while (it4.hasNext()) {
                                                if (j0.equalsIgnoreCase("--" + ((String) it4.next()))) {
                                                    break;
                                                }
                                            }
                                        }
                                    }
                                    if (!j0.equalsIgnoreCase("bearer")) {
                                        if (AbstractC2396Xa2.m(obj2, "=", false)) {
                                            String B = AbstractC1564Pa2.B(1, obj2);
                                        }
                                        if (AbstractC1564Pa2.x(substring, "://", false)) {
                                        }
                                    }
                                }
                                i = substring.length();
                                arrayList4.add(h(c0445Eg2, obj, i));
                                i3 = i4;
                                i2 = -1;
                            }
                            length2 = -1;
                            String str4 = null;
                            v = AbstractC6140ni.v(new String[]{substring, str4});
                            if (!v.isEmpty()) {
                            }
                            K = AbstractC1564Pa2.K(substring, '=', 0, false, 6);
                            if (K > 0) {
                            }
                            String obj22 = AbstractC1564Pa2.u0(substring2).toString();
                            j0 = AbstractC1564Pa2.j0(obj22, ' ', obj22);
                            if (AbstractC2396Xa2.u(j0, "--", false)) {
                            }
                            if (!j0.equalsIgnoreCase("bearer")) {
                            }
                            i = substring.length();
                            arrayList4.add(h(c0445Eg2, obj, i));
                            i3 = i4;
                            i2 = -1;
                        }
                    }
                }
            }
            i = 0;
            arrayList4.add(h(c0445Eg2, obj, i));
            i3 = i4;
            i2 = -1;
        }
        int i7 = this.g;
        int i8 = this.j;
        int size = arrayList4.size() - 1;
        int i9 = size >= 0 ? size : 0;
        if (i8 <= i9) {
            i9 = i8;
        }
        return new C0549Fg2(arrayList2, i7, arrayList4, i9, this.h);
    }
}
