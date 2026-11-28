package defpackage;

/* renamed from: kg0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5383kg0 implements InterfaceC5633lg0 {
    public final int a;
    public final int b;

    public C5383kg0(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5383kg0)) {
            return false;
        }
        C5383kg0 c5383kg0 = (C5383kg0) obj;
        return this.a == c5383kg0.a && this.b == c5383kg0.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Running(done=");
        sb.append(this.a);
        sb.append(", total=");
        return AbstractC5894mj.m(sb, this.b, ")");
    }
}
