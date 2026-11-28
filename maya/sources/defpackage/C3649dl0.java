package defpackage;

/* renamed from: dl0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3649dl0 {
    public final String a;
    public final ZK b;

    public C3649dl0(String str, ZK zk) {
        this.a = str;
        this.b = zk;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3649dl0)) {
            return false;
        }
        C3649dl0 c3649dl0 = (C3649dl0) obj;
        return TX2.b(this.a, c3649dl0.a) && TX2.b(this.b, c3649dl0.b);
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        ZK zk = this.b;
        return hashCode + (zk == null ? 0 : Long.hashCode(zk.a));
    }

    public final String toString() {
        return "GzChoice(label=" + this.a + ", dot=" + this.b + ")";
    }
}
