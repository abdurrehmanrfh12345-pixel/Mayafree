package defpackage;

/* renamed from: fp1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4167fp1 implements InterfaceC4669hp1 {
    public final int a;
    public final String b;

    public C4167fp1(int i, String str) {
        this.a = i;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4167fp1)) {
            return false;
        }
        C4167fp1 c4167fp1 = (C4167fp1) obj;
        return this.a == c4167fp1.a && TX2.b(this.b, c4167fp1.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (AbstractC8195vw.C(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Failed(reason=");
        sb.append(AbstractC1815Rl1.p(this.a));
        sb.append(", detail=");
        return AbstractC6454oy.g(sb, this.b, ")");
    }
}
