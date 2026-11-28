package defpackage;

/* renamed from: Lk2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1189Lk2 {
    public static final C1189Lk2 c = new C1189Lk2(UO2.e(0), UO2.e(0));
    public final long a;
    public final long b;

    public C1189Lk2(long j, long j2) {
        this.a = j;
        this.b = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1189Lk2)) {
            return false;
        }
        C1189Lk2 c1189Lk2 = (C1189Lk2) obj;
        return C7404sl2.a(this.a, c1189Lk2.a) && C7404sl2.a(this.b, c1189Lk2.b);
    }

    public final int hashCode() {
        C7654tl2[] c7654tl2Arr = C7404sl2.b;
        return Long.hashCode(this.b) + (Long.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "TextIndent(firstLine=" + ((Object) C7404sl2.d(this.a)) + ", restLine=" + ((Object) C7404sl2.d(this.b)) + ')';
    }
}
