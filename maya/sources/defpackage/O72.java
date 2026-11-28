package defpackage;

/* loaded from: classes.dex */
public final class O72 {
    public final String a;
    public final String b;
    public final float c;
    public final float d;
    public final int e;
    public final int f;

    public /* synthetic */ O72(String str, String str2, float f, float f2) {
        this(str, str2, f, f2, 1, 0);
    }

    public final String a() {
        String str = this.a;
        String j0 = AbstractC1564Pa2.j0(str, '/', str);
        return AbstractC1564Pa2.n0(j0, '.', j0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof O72)) {
            return false;
        }
        O72 o72 = (O72) obj;
        return TX2.b(this.a, o72.a) && TX2.b(this.b, o72.b) && Float.compare(this.c, o72.c) == 0 && Float.compare(this.d, o72.d) == 0 && this.e == o72.e && this.f == o72.f;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f) + AbstractC3637di0.i(this.e, AbstractC3830eU.g(this.d, AbstractC3830eU.g(this.c, AbstractC2628Zg2.i(this.a.hashCode() * 31, this.b, 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SpeakerModelSpec(asset=");
        sb.append(this.a);
        sb.append(", cohortAsset=");
        sb.append(this.b);
        sb.append(", logisticA=");
        sb.append(this.c);
        sb.append(", logisticB=");
        sb.append(this.d);
        sb.append(", frontEnd=");
        sb.append(AbstractC8232w42.o(this.e));
        sb.append(", windowFrames=");
        return AbstractC5894mj.m(sb, this.f, ")");
    }

    public O72(String str, String str2, float f, float f2, int i, int i2) {
        this.a = str;
        this.b = str2;
        this.c = f;
        this.d = f2;
        this.e = i;
        this.f = i2;
    }
}
