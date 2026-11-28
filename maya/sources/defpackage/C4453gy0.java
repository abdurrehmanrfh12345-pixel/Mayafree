package defpackage;

/* renamed from: gy0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4453gy0 extends AbstractC6455oy0 {
    public final String a;
    public final boolean b;

    public C4453gy0(String str, boolean z) {
        this.a = str;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4453gy0)) {
            return false;
        }
        C4453gy0 c4453gy0 = (C4453gy0) obj;
        return TX2.b(this.a, c4453gy0.a) && this.b == c4453gy0.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "AlreadyInstalled(label=" + this.a + ", updateOffered=" + this.b + ")";
    }
}
