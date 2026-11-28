package defpackage;

/* renamed from: iv, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4940iv extends AbstractC3599dY2 {
    public final Object a;
    public final String b;

    public C4940iv(Object obj, String str) {
        this.a = obj;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4940iv)) {
            return false;
        }
        C4940iv c4940iv = (C4940iv) obj;
        return TX2.b(this.a, c4940iv.a) && TX2.b(this.b, c4940iv.b);
    }

    public final int hashCode() {
        Object obj = this.a;
        return this.b.hashCode() + ((obj == null ? 0 : obj.hashCode()) * 31);
    }

    public final String toString() {
        return "PeerAlive(from=" + this.a + ", callId=" + this.b + ")";
    }
}
