package defpackage;

/* renamed from: f32, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3976f32 extends AbstractC4478h32 {
    public final String a;
    public final boolean b;

    public C3976f32(String str, boolean z) {
        this.a = str;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3976f32)) {
            return false;
        }
        C3976f32 c3976f32 = (C3976f32) obj;
        return TX2.b(this.a, c3976f32.a) && this.b == c3976f32.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Fail(message=" + this.a + ", permanent=" + this.b + ")";
    }
}
