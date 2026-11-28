package defpackage;

/* renamed from: ji0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5140ji0 extends AbstractC5391ki0 {
    public final String a;
    public final String b;

    public C5140ji0(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5140ji0)) {
            return false;
        }
        C5140ji0 c5140ji0 = (C5140ji0) obj;
        return TX2.b(this.a, c5140ji0.a) && TX2.b(this.b, c5140ji0.b);
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        String str = this.b;
        return hashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Ok(body=");
        sb.append(this.a);
        sb.append(", link=");
        return AbstractC6454oy.g(sb, this.b, ")");
    }
}
