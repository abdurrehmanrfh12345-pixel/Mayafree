package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;

/* renamed from: iq, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4921iq {
    public int l;
    public int m;
    public long o;
    public final double a = 1.2d;
    public final double b = 0.75d;
    public final HashMap c = new HashMap();
    public final ArrayList d = new ArrayList();
    public final ArrayList e = new ArrayList();
    public final C4671hq f = new C4671hq();
    public long[] g = new long[64];
    public int[] h = new int[64];
    public int[][] i = new int[64];
    public int[][] j = new int[64];
    public boolean[] k = new boolean[64];
    public final HashMap n = new HashMap();

    public final void a() {
        C9204zy0 v = BU2.v(0, this.l);
        ArrayList arrayList = new ArrayList();
        Iterator it = v.iterator();
        while (((C8954yy0) it).P) {
            Object next = ((AbstractC7704ty0) it).next();
            if (this.k[((Number) next).intValue()]) {
                arrayList.add(next);
            }
        }
        ArrayList arrayList2 = new ArrayList(UK.t(arrayList, 10));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            arrayList2.add(Long.valueOf(this.g[((Number) it2.next()).intValue()]));
        }
        ArrayList arrayList3 = new ArrayList(UK.t(arrayList, 10));
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            int intValue = ((Number) it3.next()).intValue();
            arrayList3.add(new C1727Qp1(this.i[intValue], this.j[intValue]));
        }
        HashMap hashMap = this.c;
        String[] strArr = new String[hashMap.size()];
        for (Map.Entry entry : hashMap.entrySet()) {
            strArr[((Number) entry.getValue()).intValue()] = (String) entry.getKey();
        }
        hashMap.clear();
        this.d.clear();
        this.e.clear();
        this.f.b = 0;
        this.l = 0;
        this.m = 0;
        this.n.clear();
        this.o = 0L;
        int size = arrayList2.size();
        for (int i = 0; i < size; i++) {
            C1727Qp1 c1727Qp1 = (C1727Qp1) arrayList3.get(i);
            int[] iArr = (int[]) c1727Qp1.N;
            int[] iArr2 = (int[]) c1727Qp1.O;
            ArrayList arrayList4 = new ArrayList();
            int length = iArr.length;
            for (int i2 = 0; i2 < length; i2++) {
                int i3 = iArr2[i2];
                for (int i4 = 0; i4 < i3; i4++) {
                    arrayList4.add(strArr[iArr[i2]]);
                }
            }
            b(((Number) arrayList2.get(i)).longValue(), arrayList4);
        }
    }

    public final void b(long j, ArrayList arrayList) {
        ArrayList arrayList2;
        ArrayList arrayList3;
        C4671hq c4671hq;
        int i;
        c(j);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = arrayList.iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            arrayList2 = this.e;
            arrayList3 = this.d;
            c4671hq = this.f;
            i = 0;
            if (!hasNext) {
                break;
            }
            String str = (String) it.next();
            HashMap hashMap = this.c;
            Object obj = hashMap.get(str);
            if (obj == null) {
                arrayList3.add(new C4671hq());
                arrayList2.add(new C4671hq());
                c4671hq.a(0);
                obj = Integer.valueOf(hashMap.size());
                hashMap.put(str, obj);
            }
            int intValue = ((Number) obj).intValue();
            Integer valueOf = Integer.valueOf(intValue);
            Integer num = (Integer) linkedHashMap.get(Integer.valueOf(intValue));
            if (num == null) {
                num = 0;
            }
            linkedHashMap.put(valueOf, Integer.valueOf(num.intValue() + 1));
        }
        int i2 = this.l;
        long[] jArr = this.g;
        if (i2 == jArr.length) {
            int length = jArr.length * 2;
            this.g = Arrays.copyOf(jArr, length);
            this.h = Arrays.copyOf(this.h, length);
            this.i = (int[][]) Arrays.copyOf(this.i, length);
            this.j = (int[][]) Arrays.copyOf(this.j, length);
            this.k = Arrays.copyOf(this.k, length);
        }
        int i3 = this.l;
        this.l = i3 + 1;
        this.g[i3] = j;
        this.h[i3] = arrayList.size();
        int[] iArr = new int[linkedHashMap.size()];
        int[] iArr2 = new int[linkedHashMap.size()];
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            int intValue2 = ((Number) entry.getKey()).intValue();
            int intValue3 = ((Number) entry.getValue()).intValue();
            iArr[i] = intValue2;
            iArr2[i] = intValue3;
            i++;
            ((C4671hq) arrayList3.get(intValue2)).a(i3);
            ((C4671hq) arrayList2.get(intValue2)).a(intValue3);
            int[] iArr3 = c4671hq.a;
            iArr3[intValue2] = iArr3[intValue2] + 1;
        }
        this.i[i3] = iArr;
        this.j[i3] = iArr2;
        this.k[i3] = true;
        this.n.put(Long.valueOf(j), Integer.valueOf(i3));
        this.o += arrayList.size();
    }

    public final void c(long j) {
        Integer num = (Integer) this.n.remove(Long.valueOf(j));
        if (num == null) {
            return;
        }
        int intValue = num.intValue();
        this.k[intValue] = false;
        for (int i : this.i[intValue]) {
            this.f.a[i] = r3[i] - 1;
        }
        this.o -= this.h[intValue];
        this.i[intValue] = null;
        this.j[intValue] = null;
        int i2 = this.m + 1;
        this.m = i2;
        if (i2 < 64 || i2 * 4 < this.l) {
            return;
        }
        a();
    }

    public final Map d(ArrayList arrayList) {
        int intValue;
        int i;
        int i2;
        double d;
        HashMap hashMap;
        Iterator it;
        C4671hq c4671hq;
        C4671hq c4671hq2;
        int i3;
        int size = this.n.size();
        if (size == 0) {
            return I30.N;
        }
        int i4 = 1;
        double max = this.o / Math.max(1, size);
        HashMap hashMap2 = new HashMap();
        Iterator it2 = new LinkedHashSet(arrayList).iterator();
        while (it2.hasNext()) {
            Integer num = (Integer) this.c.get((String) it2.next());
            if (num != null && (i = this.f.a[(intValue = num.intValue())]) > 0) {
                double log = Math.log((((size - i) + 0.5d) / (i + 0.5d)) + 1.0d);
                C4671hq c4671hq3 = (C4671hq) this.d.get(intValue);
                C4671hq c4671hq4 = (C4671hq) this.e.get(intValue);
                int i5 = c4671hq3.b;
                int i6 = 0;
                while (i6 < i5) {
                    int i7 = c4671hq3.a[i6];
                    if (this.k[i7]) {
                        double d2 = c4671hq4.a[i6];
                        it = it2;
                        c4671hq = c4671hq4;
                        double d3 = i4;
                        double d4 = this.b;
                        i2 = size;
                        c4671hq2 = c4671hq3;
                        i3 = i5;
                        double d5 = this.a;
                        double d6 = ((((d4 * this.h[i7]) / max) + (d3 - d4)) * d5) + d2;
                        Integer valueOf = Integer.valueOf(i7);
                        d = max;
                        hashMap = hashMap2;
                        Double d7 = (Double) hashMap.get(Integer.valueOf(i7));
                        if (d7 == null) {
                            d7 = Double.valueOf(0.0d);
                        }
                        hashMap.put(valueOf, Double.valueOf((((d5 + d3) * (d2 * log)) / d6) + d7.doubleValue()));
                    } else {
                        i2 = size;
                        d = max;
                        hashMap = hashMap2;
                        it = it2;
                        c4671hq = c4671hq4;
                        c4671hq2 = c4671hq3;
                        i3 = i5;
                    }
                    i6++;
                    it2 = it;
                    hashMap2 = hashMap;
                    c4671hq4 = c4671hq;
                    max = d;
                    size = i2;
                    c4671hq3 = c4671hq2;
                    i5 = i3;
                    i4 = 1;
                }
            }
        }
        HashMap hashMap3 = hashMap2;
        HashMap hashMap4 = new HashMap(hashMap3.size() * 2);
        for (Map.Entry entry : hashMap3.entrySet()) {
            hashMap4.put(Long.valueOf(this.g[((Number) entry.getKey()).intValue()]), Double.valueOf(((Number) entry.getValue()).doubleValue()));
        }
        return hashMap4;
    }
}
