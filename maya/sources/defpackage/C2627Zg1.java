package defpackage;

/* renamed from: Zg1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2627Zg1 extends AbstractC2882ah1 {
    public final String a;
    public final int b;
    public final boolean c;

    public C2627Zg1(String str, int i, boolean z) {
        this.a = str;
        this.b = i;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2627Zg1)) {
            return false;
        }
        C2627Zg1 c2627Zg1 = (C2627Zg1) obj;
        return TX2.b(this.a, c2627Zg1.a) && this.b == c2627Zg1.b && this.c == c2627Zg1.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + IB0.d(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Ok(app=");
        sb.append(this.a);
        sb.append(", chars=");
        sb.append(this.b);
        sb.append(", watched=");
        return YK1.c(sb, this.c, ")");
    }
}
