package defpackage;

/* renamed from: Wy1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2387Wy1 extends OS2 {
    public final MS2 a;

    public C2387Wy1(MS2 ms2) {
        this.a = ms2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2387Wy1) && TX2.b(this.a, ((C2387Wy1) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Event(event=" + this.a + ")";
    }
}
