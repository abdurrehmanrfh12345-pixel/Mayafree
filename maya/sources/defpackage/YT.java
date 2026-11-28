package defpackage;

/* loaded from: classes.dex */
public final class YT {
    public final long a;
    public final EnumC3097bY1 b;
    public final float c;

    public /* synthetic */ YT(long j, EnumC3097bY1 enumC3097bY1) {
        this(j, enumC3097bY1, 1.0f);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof YT)) {
            return false;
        }
        YT yt = (YT) obj;
        return this.a == yt.a && this.b == yt.b && Float.compare(this.c, yt.c) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.c) + ((this.b.hashCode() + (Long.hashCode(this.a) * 31)) * 31);
    }

    public final String toString() {
        return "Cue(atMs=" + this.a + ", sfx=" + this.b + ", volume=" + this.c + ")";
    }

    public YT(long j, EnumC3097bY1 enumC3097bY1, float f) {
        this.a = j;
        this.b = enumC3097bY1;
        this.c = f;
    }
}
