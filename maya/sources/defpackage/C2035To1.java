package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* renamed from: To1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2035To1 {
    public final boolean a;
    public float f;
    public int h;
    public long j;
    public float k;
    public long l;
    public final long b = 15000;
    public final long c = 8000;
    public EnumC1931So1 d = EnumC1931So1.N;
    public int e = 1;
    public String g = "";
    public final C3886ei i = new C3886ei();

    public C2035To1(long j, boolean z) {
        this.a = z;
        this.j = j;
    }

    public final EnumC1931So1 a(C1827Ro1 c1827Ro1, long j) {
        EnumC1931So1 enumC1931So1;
        int i;
        Object obj;
        float floatValue;
        if (this.d.a()) {
            return this.d;
        }
        this.h++;
        M80 m80 = M80.Q;
        M80 m802 = c1827Ro1.b;
        boolean z = (m802 == null || m802 == m80) ? false : true;
        C3886ei c3886ei = this.i;
        if (z) {
            c3886ei.h(c1827Ro1);
            while (c3886ei.P > Math.max(3, 4)) {
                c3886ei.o();
            }
        }
        EnumC1931So1 enumC1931So12 = EnumC1931So1.P;
        this.e = (c1827Ro1.a == 0 || m802 == null) ? 1 : m802 == m80 ? 2 : c1827Ro1.a() ? 5 : this.d == enumC1931So12 ? 4 : 3;
        int ordinal = this.d.ordinal();
        EnumC1931So1 enumC1931So13 = EnumC1931So1.S;
        EnumC1931So1 enumC1931So14 = EnumC1931So1.Q;
        if (ordinal == 0 || ordinal == 1) {
            List m0 = SK.m0(3, c3886ei);
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : m0) {
                C1827Ro1 c1827Ro12 = (C1827Ro1) obj2;
                if (c1827Ro12.c) {
                    if (c1827Ro12.b == M80.N) {
                        arrayList.add(obj2);
                    }
                }
            }
            this.f = BU2.h(arrayList.size() / 2, 1.0f);
            if (arrayList.size() >= 2) {
                if (!this.a) {
                    this.d = enumC1931So14;
                    this.e = 6;
                    this.f = 1.0f;
                    return enumC1931So14;
                }
                this.d = enumC1931So12;
                this.e = 4;
                this.f = 0.0f;
                ArrayList arrayList2 = new ArrayList(UK.t(arrayList, 10));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    arrayList2.add(Float.valueOf(((C1827Ro1) it.next()).d));
                }
                if (arrayList2.isEmpty()) {
                    floatValue = 0.0f;
                } else {
                    List j0 = SK.j0(arrayList2);
                    floatValue = ((Number) j0.get(j0.size() / 2)).floatValue();
                }
                this.k = floatValue;
                this.l = j;
                return this.d;
            }
            if (!m0.isEmpty()) {
                Iterator it2 = m0.iterator();
                while (it2.hasNext()) {
                    if (((C1827Ro1) it2.next()).c) {
                        enumC1931So1 = EnumC1931So1.O;
                        break;
                    }
                }
            }
            enumC1931So1 = EnumC1931So1.N;
            this.d = enumC1931So1;
            List m02 = SK.m0(4, c3886ei);
            if (m02.size() >= 4) {
                if (!m02.isEmpty()) {
                    Iterator it3 = m02.iterator();
                    while (it3.hasNext()) {
                        if (((C1827Ro1) it3.next()).c) {
                            break;
                        }
                    }
                }
                if (m02.isEmpty()) {
                    i = 0;
                } else {
                    Iterator it4 = m02.iterator();
                    int i2 = 0;
                    while (it4.hasNext()) {
                        if (((C1827Ro1) it4.next()).a() && (i2 = i2 + 1) < 0) {
                            TK.r();
                            throw null;
                        }
                    }
                    i = i2;
                }
                if (i >= 3) {
                    ListIterator listIterator = m02.listIterator(m02.size());
                    while (true) {
                        if (!listIterator.hasPrevious()) {
                            obj = null;
                            break;
                        }
                        obj = listIterator.previous();
                        if (!AbstractC2396Xa2.p(((C1827Ro1) obj).e)) {
                            break;
                        }
                    }
                    C1827Ro1 c1827Ro13 = (C1827Ro1) obj;
                    String str = c1827Ro13 != null ? c1827Ro13.e : null;
                    if (str == null) {
                        str = "";
                    }
                    this.g = str;
                    EnumC1931So1 enumC1931So15 = EnumC1931So1.R;
                    this.d = enumC1931So15;
                    this.e = 5;
                    return enumC1931So15;
                }
            }
        } else if (ordinal == 2) {
            if (c1827Ro1.c && m802 != null && m802 != m80) {
                float abs = Math.abs(c1827Ro1.d - this.k);
                this.f = BU2.k(abs / 0.2f, 0.0f, 1.0f);
                if (abs >= 0.2f) {
                    this.d = enumC1931So14;
                    this.e = 6;
                    this.f = 1.0f;
                    return enumC1931So14;
                }
            }
            if (j - this.l > this.c) {
                this.d = enumC1931So13;
                return enumC1931So13;
            }
        }
        if (j - this.j <= this.b) {
            return this.d;
        }
        this.d = enumC1931So13;
        return enumC1931So13;
    }

    public final EnumC1931So1 b(long j) {
        if (this.d.a()) {
            return this.d;
        }
        long j2 = j - this.j;
        long j3 = this.b;
        EnumC1931So1 enumC1931So1 = EnumC1931So1.S;
        if (j2 > j3) {
            this.d = enumC1931So1;
            return enumC1931So1;
        }
        EnumC1931So1 enumC1931So12 = this.d;
        if (enumC1931So12 != EnumC1931So1.P || j - this.l <= this.c) {
            return enumC1931So12;
        }
        this.d = enumC1931So1;
        return enumC1931So1;
    }
}
