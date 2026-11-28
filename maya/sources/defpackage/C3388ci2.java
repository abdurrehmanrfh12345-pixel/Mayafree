package defpackage;

/* renamed from: ci2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3388ci2 extends AbstractC3639di2 {
    public final boolean b;
    public final String c;

    public C3388ci2(boolean z, String str) {
        super("WRONG_BUILD");
        this.b = z;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3388ci2)) {
            return false;
        }
        C3388ci2 c3388ci2 = (C3388ci2) obj;
        return this.b == c3388ci2.b && TX2.b(this.c, c3388ci2.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + (Boolean.hashCode(this.b) * 31);
    }

    public final String toString() {
        return "WrongBuild(playStore=" + this.b + ", version=" + this.c + ")";
    }
}
