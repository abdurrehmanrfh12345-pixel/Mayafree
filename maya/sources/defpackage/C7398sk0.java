package defpackage;

/* renamed from: sk0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7398sk0 extends AbstractC7648tk0 {
    public final String a;
    public final String b;

    public C7398sk0(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7398sk0)) {
            return false;
        }
        C7398sk0 c7398sk0 = (C7398sk0) obj;
        return TX2.b(this.a, c7398sk0.a) && TX2.b(this.b, c7398sk0.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Ok(name=");
        sb.append(this.a);
        sb.append(", role=");
        return AbstractC6454oy.g(sb, this.b, ")");
    }
}
