package defpackage;

/* renamed from: yP1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8815yP1 extends AP1 {
    public final int a;

    public C8815yP1(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C8815yP1) && this.a == ((C8815yP1) obj).a;
    }

    public final int hashCode() {
        return AbstractC8195vw.C(this.a);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Error(why=");
        int i = this.a;
        sb.append(i != 1 ? i != 2 ? i != 3 ? i != 4 ? i != 5 ? "null" : "NOT_FOUND" : "NO_PERMISSION" : "DISPATCH_FAILED" : "UNSUPPORTED" : "NO_SERVICE");
        sb.append(")");
        return sb.toString();
    }
}
