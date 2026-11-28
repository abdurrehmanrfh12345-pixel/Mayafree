package defpackage;

/* renamed from: yG2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8780yG2 extends AG2 {
    public final String a;
    public final Boolean b;
    public final EnumC0366Dn c;

    public C8780yG2(String str, Boolean bool, EnumC0366Dn enumC0366Dn) {
        this.a = str;
        this.b = bool;
        this.c = enumC0366Dn;
    }

    @Override // defpackage.AG2
    public final String a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8780yG2)) {
            return false;
        }
        C8780yG2 c8780yG2 = (C8780yG2) obj;
        return TX2.b(this.a, c8780yG2.a) && TX2.b(this.b, c8780yG2.b) && this.c == c8780yG2.c;
    }

    public final int hashCode() {
        String str = this.a;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        Boolean bool = this.b;
        return this.c.hashCode() + ((hashCode + (bool != null ? bool.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "NotConfirmed(title=" + this.a + ", inFront=" + this.b + ", background=" + this.c + ")";
    }
}
