package defpackage;

/* renamed from: rJ, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7039rJ {
    public final int a;
    public final long b;

    public /* synthetic */ C7039rJ(int i) {
        this(i, 0L);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7039rJ)) {
            return false;
        }
        C7039rJ c7039rJ = (C7039rJ) obj;
        return this.a == c7039rJ.a && this.b == c7039rJ.b;
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (AbstractC8195vw.C(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Reason(kind=");
        sb.append(AbstractC6454oy.n(this.a));
        sb.append(", resetsAtMs=");
        return AbstractC5894mj.h(this.b, ")", sb);
    }

    public C7039rJ(int i, long j) {
        this.a = i;
        this.b = j;
    }
}
