package defpackage;

/* renamed from: wm, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8405wm {
    public final EnumC7405sm a;
    public final String b;
    public final int c;

    public C8405wm(EnumC7405sm enumC7405sm, String str, int i) {
        this.a = enumC7405sm;
        this.b = str;
        this.c = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8405wm)) {
            return false;
        }
        C8405wm c8405wm = (C8405wm) obj;
        return this.a == c8405wm.a && TX2.b(this.b, c8405wm.b) && this.c == c8405wm.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + AbstractC2628Zg2.i(this.a.hashCode() * 31, this.b, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Hit(cue=");
        sb.append(this.a);
        sb.append(", trigger=");
        sb.append(this.b);
        sb.append(", at=");
        return AbstractC5894mj.m(sb, this.c, ")");
    }
}
