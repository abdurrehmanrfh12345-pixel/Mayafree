package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: en0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3907en0 {
    public final int a;
    public final C3886ei b;

    public C3907en0(int i) {
        this.a = i;
        this.b = new C3886ei();
    }

    public void a(float f, String str, float f2) {
        int i = 0;
        for (int i2 = 0; i2 < str.length(); i2++) {
            if (!AbstractC5857mZ2.c(str.charAt(i2))) {
                i++;
            }
        }
        if (i < 8 || f2 < 0.7f) {
            return;
        }
        Float valueOf = Float.valueOf(f);
        C3886ei c3886ei = this.b;
        c3886ei.h(valueOf);
        while (c3886ei.d() > this.a) {
            c3886ei.o();
        }
    }

    public synchronized String b(long j, long j2) {
        if (this.b.isEmpty()) {
            return "";
        }
        long j3 = this.a;
        long j4 = j - (j2 * j3);
        long j5 = (2500 * j3) + j;
        StringBuilder sb = new StringBuilder();
        Iterator<E> it = this.b.iterator();
        int i = -1;
        int i2 = -1;
        while (it.hasNext()) {
            C7998v82 c7998v82 = (C7998v82) it.next();
            int length = sb.length();
            sb.append(c7998v82.a);
            long j6 = c7998v82.b;
            if (j4 <= j6 && j6 <= j5) {
                if (i < 0) {
                    i = length;
                }
                i2 = sb.length();
            }
        }
        if (i < 0) {
            return "";
        }
        if (!AbstractC5857mZ2.c(sb.charAt(i))) {
            while (i > 0 && !AbstractC5857mZ2.c(sb.charAt(i - 1))) {
                i--;
            }
        }
        if (!AbstractC5857mZ2.c(sb.charAt(i2 - 1))) {
            while (i2 < sb.length() && !AbstractC5857mZ2.c(sb.charAt(i2))) {
                i2++;
            }
        }
        return AbstractC1564Pa2.s0(sb.substring(i, i2)).toString();
    }

    public ArrayList c(long j) {
        if (j != Long.MIN_VALUE) {
            d(j);
        }
        C3886ei c3886ei = this.b;
        ArrayList arrayList = new ArrayList(UK.t(c3886ei, 10));
        Iterator it = c3886ei.iterator();
        while (it.hasNext()) {
            arrayList.add(((C3657dn0) it.next()).b);
        }
        c3886ei.clear();
        return arrayList;
    }

    public void d(long j) {
        while (true) {
            C3886ei c3886ei = this.b;
            if (!(!c3886ei.isEmpty())) {
                return;
            }
            C3657dn0 c3657dn0 = (C3657dn0) c3886ei.first();
            long j2 = c3657dn0.a;
            byte[] bArr = c3657dn0.b;
            long length = (bArr.length / 2) * 1000000000;
            int i = this.a;
            if ((length / i) + j2 <= j) {
                c3886ei.o();
            } else {
                if (j2 >= j) {
                    return;
                }
                long j3 = ((((j - j2) * i) + 999999999) / 1000000000) * 2;
                if (j3 < bArr.length) {
                    c3886ei.set(0, new C3657dn0(AbstractC6140ni.m(bArr, (int) j3, bArr.length), (((j3 / 2) * 1000000000) / i) + j2));
                    return;
                }
                c3886ei.o();
            }
        }
    }

    public Float e() {
        C3886ei c3886ei = this.b;
        if (c3886ei.d() < 3) {
            return null;
        }
        List j0 = SK.j0(c3886ei);
        return (Float) j0.get(j0.size() / 2);
    }

    public C3907en0(int i, boolean z) {
        switch (i) {
            case 2:
                this.a = 48;
                this.b = new C3886ei();
                return;
            default:
                this.a = 9;
                this.b = new C3886ei();
                return;
        }
    }
}
