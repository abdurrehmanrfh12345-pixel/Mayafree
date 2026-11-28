package defpackage;

/* renamed from: qB2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6761qB2 extends AbstractC7510tB2 {
    public final String a;
    public final C3855ea0 b;

    public C6761qB2(String str, C3855ea0 c3855ea0) {
        this.a = str;
        this.b = c3855ea0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6761qB2)) {
            return false;
        }
        C6761qB2 c6761qB2 = (C6761qB2) obj;
        return TX2.b(this.a, c6761qB2.a) && TX2.b(this.b, c6761qB2.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Ok(html=" + this.a + ", fetch=" + this.b + ")";
    }
}
