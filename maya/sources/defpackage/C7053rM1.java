package defpackage;

/* renamed from: rM1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7053rM1 {
    public final EnumC6804qM1 a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final float f;
    public final EnumC7033rH1 g;
    public final float h;
    public final boolean i;
    public final String j;

    public C7053rM1(EnumC6804qM1 enumC6804qM1, float f, float f2, float f3, float f4, float f5, EnumC7033rH1 enumC7033rH1, float f6, boolean z, String str) {
        this.a = enumC6804qM1;
        this.b = f;
        this.c = f2;
        this.d = f3;
        this.e = f4;
        this.f = f5;
        this.g = enumC7033rH1;
        this.h = f6;
        this.i = z;
        this.j = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7053rM1)) {
            return false;
        }
        C7053rM1 c7053rM1 = (C7053rM1) obj;
        return this.a == c7053rM1.a && Float.compare(this.b, c7053rM1.b) == 0 && Float.compare(this.c, c7053rM1.c) == 0 && Float.compare(this.d, c7053rM1.d) == 0 && Float.compare(this.e, c7053rM1.e) == 0 && Float.compare(this.f, c7053rM1.f) == 0 && this.g == c7053rM1.g && Float.compare(this.h, c7053rM1.h) == 0 && this.i == c7053rM1.i && TX2.b(this.j, c7053rM1.j);
    }

    public final int hashCode() {
        return this.j.hashCode() + AbstractC2628Zg2.h(AbstractC3830eU.g(this.h, (this.g.hashCode() + AbstractC3830eU.g(this.f, AbstractC3830eU.g(this.e, AbstractC3830eU.g(this.d, AbstractC3830eU.g(this.c, AbstractC3830eU.g(this.b, this.a.hashCode() * 31, 31), 31), 31), 31), 31)) * 31, 31), 31, this.i);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RouteDecision(action=");
        sb.append(this.a);
        sb.append(", pDirect=");
        sb.append(this.b);
        sb.append(", alpha=");
        sb.append(this.c);
        sb.append(", pFinal=");
        sb.append(this.d);
        sb.append(", tauHigh=");
        sb.append(this.e);
        sb.append(", tauLow=");
        sb.append(this.f);
        sb.append(", regime=");
        sb.append(this.g);
        sb.append(", engagement=");
        sb.append(this.h);
        sb.append(", hardOpen=");
        sb.append(this.i);
        sb.append(", reason=");
        return AbstractC6454oy.g(sb, this.j, ")");
    }
}
