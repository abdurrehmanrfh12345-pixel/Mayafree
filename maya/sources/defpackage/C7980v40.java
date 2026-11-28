package defpackage;

/* renamed from: v40, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7980v40 extends MO2 {
    public final long h;

    public C7980v40(long j) {
        this.h = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C7980v40) && this.h == ((C7980v40) obj).h;
    }

    public final int hashCode() {
        return Long.hashCode(this.h);
    }

    public final String toString() {
        return AbstractC5894mj.h(this.h, ")", new StringBuilder("Noise(speechMs="));
    }
}
