package defpackage;

/* renamed from: nm0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6157nm0 extends AbstractC7406sm0 {
    public final int a;
    public final String b;

    public C6157nm0(int i, String str) {
        this.a = i;
        this.b = str;
    }

    @Override // defpackage.AbstractC7406sm0
    public final String a() {
        return "refused";
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6157nm0)) {
            return false;
        }
        C6157nm0 c6157nm0 = (C6157nm0) obj;
        return this.a == c6157nm0.a && TX2.b(this.b, c6157nm0.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Refused(code=");
        sb.append(this.a);
        sb.append(", reason=");
        return AbstractC6454oy.g(sb, this.b, ")");
    }
}
