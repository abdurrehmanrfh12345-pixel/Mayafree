package defpackage;

/* renamed from: ha2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4610ha2 extends AbstractC4861ia2 {
    public final boolean a;
    public final String b;

    public C4610ha2(boolean z, String str) {
        this.a = z;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4610ha2)) {
            return false;
        }
        C4610ha2 c4610ha2 = (C4610ha2) obj;
        return this.a == c4610ha2.a && TX2.b(this.b, c4610ha2.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Boolean.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "Stop(success=" + this.a + ", message=" + this.b + ")";
    }
}
