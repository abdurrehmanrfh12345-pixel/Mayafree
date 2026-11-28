package defpackage;

import java.util.Collection;
import java.util.Iterator;

/* renamed from: Jd1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0952Jd1 extends WN1 implements UA0 {
    public final /* synthetic */ C1056Kd1 O;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0952Jd1(C1056Kd1 c1056Kd1) {
        super(c1056Kd1);
        this.O = c1056Kd1;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean add(Object obj) {
        return this.O.a(obj);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean addAll(Collection collection) {
        C1056Kd1 c1056Kd1 = this.O;
        int i = c1056Kd1.d;
        for (Object obj : collection) {
            c1056Kd1.b[c1056Kd1.d(obj)] = obj;
        }
        return i != c1056Kd1.d;
    }

    @Override // java.util.Set, java.util.Collection
    public final void clear() {
        this.O.b();
    }

    @Override // java.util.Set, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new C1486Oh0(this.O);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean remove(Object obj) {
        return this.O.j(obj);
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x008b, code lost:
    
        if (((r5 & ((~r5) << 6)) & (-9187201950435737472L)) == 0) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x008d, code lost:
    
        r14 = -1;
     */
    @Override // java.util.Set, java.util.Collection
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean removeAll(Collection collection) {
        int i;
        int i2;
        C1056Kd1 c1056Kd1 = this.O;
        int i3 = c1056Kd1.d;
        Iterator it = collection.iterator();
        while (true) {
            int i4 = 1;
            int i5 = 0;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (next != null) {
                c1056Kd1.getClass();
                i = next.hashCode();
            } else {
                i = 0;
            }
            int i6 = i * (-862048943);
            int i7 = i6 ^ (i6 << 16);
            int i8 = i7 & 127;
            int i9 = c1056Kd1.c;
            int i10 = (i7 >>> 7) & i9;
            while (true) {
                long[] jArr = c1056Kd1.a;
                int i11 = i10 >> 3;
                int i12 = (i10 & 7) << 3;
                int i13 = i5;
                long j = (((-i12) >> 63) & (jArr[i11 + i4] << (64 - i12))) | (jArr[i11] >>> i12);
                long j2 = (i8 * 72340172838076673L) ^ j;
                long j3 = (~j2) & (j2 - 72340172838076673L) & (-9187201950435737472L);
                while (true) {
                    if (j3 == 0) {
                        break;
                    }
                    i2 = ((Long.numberOfTrailingZeros(j3) >> 3) + i10) & i9;
                    if (TX2.b(c1056Kd1.b[i2], next)) {
                        break;
                    }
                    j3 &= j3 - 1;
                }
                i5 = i13 + 8;
                i10 = (i10 + i5) & i9;
                i4 = 1;
            }
            if (i2 >= 0) {
                c1056Kd1.k(i2);
            }
        }
        return i3 != c1056Kd1.d;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean retainAll(Collection collection) {
        C1056Kd1 c1056Kd1 = this.O;
        long[] jArr = c1056Kd1.a;
        int length = jArr.length - 2;
        boolean z = false;
        if (length >= 0) {
            int i = 0;
            boolean z2 = false;
            while (true) {
                long j = jArr[i];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i2 = 8 - ((~(i - length)) >>> 31);
                    for (int i3 = 0; i3 < i2; i3++) {
                        if ((255 & j) < 128) {
                            int i4 = (i << 3) + i3;
                            if (!collection.contains(c1056Kd1.b[i4])) {
                                c1056Kd1.k(i4);
                                z2 = true;
                            }
                        }
                        j >>= 8;
                    }
                    if (i2 != 8) {
                        return z2;
                    }
                }
                if (i == length) {
                    z = z2;
                    break;
                }
                i++;
            }
        }
        return z;
    }
}
