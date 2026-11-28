package defpackage;

import java.util.ArrayList;
import java.util.List;

/* renamed from: zd, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C9119zd implements CharSequence {
    public final String N;
    public final List O;
    public final List P;
    public final List Q;

    static {
        C4275gF2 c4275gF2 = AbstractC9057zN1.a;
    }

    public C9119zd(String str, List list, List list2, List list3) {
        this.N = str;
        this.O = list;
        this.P = list2;
        this.Q = list3;
        if (list2 != null) {
            List k0 = SK.k0(list2, new C6108na(7));
            int size = k0.size();
            int i = -1;
            int i2 = 0;
            while (i2 < size) {
                C8869yd c8869yd = (C8869yd) k0.get(i2);
                if (c8869yd.b >= i) {
                    int length = this.N.length();
                    int i3 = c8869yd.c;
                    if (i3 > length) {
                        throw new IllegalArgumentException(("ParagraphStyle range [" + c8869yd.b + ", " + i3 + ") is out of boundary").toString());
                    }
                    i2++;
                    i = i3;
                } else {
                    throw new IllegalArgumentException("ParagraphStyle should not overlap".toString());
                }
            }
        }
    }

    public final List a(int i) {
        List list = this.Q;
        if (list == null) {
            return H30.N;
        }
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            Object obj = list.get(i2);
            C8869yd c8869yd = (C8869yd) obj;
            if ((c8869yd.a instanceof XI0) && AbstractC0014Ad.c(0, i, c8869yd.b, c8869yd.c)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final List b() {
        List list = this.O;
        return list == null ? H30.N : list;
    }

    @Override // java.lang.CharSequence
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public final C9119zd subSequence(int i, int i2) {
        if (i <= i2) {
            String str = this.N;
            return (i == 0 && i2 == str.length()) ? this : new C9119zd(str.substring(i, i2), AbstractC0014Ad.a(this.O, i, i2), AbstractC0014Ad.a(this.P, i, i2), AbstractC0014Ad.a(this.Q, i, i2));
        }
        throw new IllegalArgumentException(("start (" + i + ") should be less or equal to end (" + i2 + ')').toString());
    }

    @Override // java.lang.CharSequence
    public final char charAt(int i) {
        return this.N.charAt(i);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9119zd)) {
            return false;
        }
        C9119zd c9119zd = (C9119zd) obj;
        return TX2.b(this.N, c9119zd.N) && TX2.b(this.O, c9119zd.O) && TX2.b(this.P, c9119zd.P) && TX2.b(this.Q, c9119zd.Q);
    }

    public final int hashCode() {
        int hashCode = this.N.hashCode() * 31;
        List list = this.O;
        int hashCode2 = (hashCode + (list != null ? list.hashCode() : 0)) * 31;
        List list2 = this.P;
        int hashCode3 = (hashCode2 + (list2 != null ? list2.hashCode() : 0)) * 31;
        List list3 = this.Q;
        return hashCode3 + (list3 != null ? list3.hashCode() : 0);
    }

    @Override // java.lang.CharSequence
    public final int length() {
        return this.N.length();
    }

    @Override // java.lang.CharSequence
    public final String toString() {
        return this.N;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [H30] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C9119zd(int i, String str, ArrayList arrayList) {
        this(str, arrayList.isEmpty() ? null : arrayList, null, null);
        arrayList = (i & 2) != 0 ? H30.N : arrayList;
    }
}
