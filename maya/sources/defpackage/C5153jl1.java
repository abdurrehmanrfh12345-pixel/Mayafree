package defpackage;

/* renamed from: jl1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5153jl1 implements InterfaceC5404kl1 {
    public final int a;
    public final String b;

    public C5153jl1(int i, String str) {
        this.a = i;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5153jl1)) {
            return false;
        }
        C5153jl1 c5153jl1 = (C5153jl1) obj;
        return this.a == c5153jl1.a && TX2.b(this.b, c5153jl1.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (AbstractC8195vw.C(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Failed(why=");
        int i = this.a;
        sb.append(i != 1 ? i != 2 ? i != 3 ? i != 4 ? i != 5 ? "null" : "IO" : "CHANGED" : "UNREADABLE" : "NO_SPACE" : "NOT_WHOLE");
        sb.append(", detail=");
        return AbstractC6454oy.g(sb, this.b, ")");
    }
}
