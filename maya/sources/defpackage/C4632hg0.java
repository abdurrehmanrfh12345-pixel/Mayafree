package defpackage;

/* renamed from: hg0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4632hg0 implements InterfaceC5633lg0 {
    public final int a;
    public final int b;

    public C4632hg0(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4632hg0)) {
            return false;
        }
        C4632hg0 c4632hg0 = (C4632hg0) obj;
        return this.a == c4632hg0.a && this.b == c4632hg0.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Done(scanned=");
        sb.append(this.a);
        sb.append(", found=");
        return AbstractC5894mj.m(sb, this.b, ")");
    }
}
