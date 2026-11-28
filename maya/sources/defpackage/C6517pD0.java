package defpackage;

/* renamed from: pD0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6517pD0 {
    public final EnumC6267oD0 a;
    public final EnumC6267oD0 b;
    public final int c;
    public final int d;

    public C6517pD0(EnumC6267oD0 enumC6267oD0, EnumC6267oD0 enumC6267oD02, int i, int i2) {
        this.a = enumC6267oD0;
        this.b = enumC6267oD02;
        this.c = i;
        this.d = i2;
    }

    public static C6517pD0 a(C6517pD0 c6517pD0, int i) {
        EnumC6267oD0 enumC6267oD0 = c6517pD0.a;
        EnumC6267oD0 enumC6267oD02 = c6517pD0.b;
        int i2 = c6517pD0.c;
        c6517pD0.getClass();
        return new C6517pD0(enumC6267oD0, enumC6267oD02, i2, i);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6517pD0)) {
            return false;
        }
        C6517pD0 c6517pD0 = (C6517pD0) obj;
        return this.a == c6517pD0.a && this.b == c6517pD0.b && this.c == c6517pD0.c && this.d == c6517pD0.d;
    }

    public final int hashCode() {
        EnumC6267oD0 enumC6267oD0 = this.a;
        int hashCode = (enumC6267oD0 == null ? 0 : enumC6267oD0.hashCode()) * 31;
        EnumC6267oD0 enumC6267oD02 = this.b;
        return Integer.hashCode(this.d) + IB0.d(this.c, (hashCode + (enumC6267oD02 != null ? enumC6267oD02.hashCode() : 0)) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("State(habit=");
        sb.append(this.a);
        sb.append(", seen=");
        sb.append(this.b);
        sb.append(", agree=");
        sb.append(this.c);
        sb.append(", against=");
        return AbstractC5894mj.m(sb, this.d, ")");
    }

    public /* synthetic */ C6517pD0(EnumC6267oD0 enumC6267oD0, EnumC6267oD0 enumC6267oD02, int i, int i2, int i3) {
        this((i2 & 1) != 0 ? null : enumC6267oD0, (i2 & 2) != 0 ? null : enumC6267oD02, (i2 & 4) != 0 ? 0 : i, 0);
    }
}
