package defpackage;

/* renamed from: nS1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6078nS1 {
    public final EnumC2230Vl0 a;
    public final long b;
    public final int c;
    public final boolean d;

    public C6078nS1(EnumC2230Vl0 enumC2230Vl0, long j, int i, boolean z) {
        this.a = enumC2230Vl0;
        this.b = j;
        this.c = i;
        this.d = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6078nS1)) {
            return false;
        }
        C6078nS1 c6078nS1 = (C6078nS1) obj;
        return this.a == c6078nS1.a && C7891ui1.c(this.b, c6078nS1.b) && this.c == c6078nS1.c && this.d == c6078nS1.d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + AbstractC3637di0.i(this.c, YK1.b(this.b, this.a.hashCode() * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SelectionHandleInfo(handle=");
        sb.append(this.a);
        sb.append(", position=");
        sb.append((Object) C7891ui1.k(this.b));
        sb.append(", anchor=");
        int i = this.c;
        sb.append(i != 1 ? i != 2 ? i != 3 ? "null" : "Right" : "Middle" : "Left");
        sb.append(", visible=");
        sb.append(this.d);
        sb.append(')');
        return sb.toString();
    }
}
