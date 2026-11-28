package defpackage;

/* renamed from: Gi2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0661Gi2 extends VJ2 {
    public final String b;
    public final Integer c;

    public C0661Gi2(String str, Integer num) {
        this.b = str;
        this.c = num;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0661Gi2)) {
            return false;
        }
        C0661Gi2 c0661Gi2 = (C0661Gi2) obj;
        return TX2.b(this.b, c0661Gi2.b) && TX2.b(this.c, c0661Gi2.c);
    }

    public final int hashCode() {
        int hashCode = this.b.hashCode() * 31;
        Integer num = this.c;
        return hashCode + (num == null ? 0 : num.hashCode());
    }

    public final String toString() {
        return "Unclear(lastLine=" + this.b + ", exitCode=" + this.c + ")";
    }
}
