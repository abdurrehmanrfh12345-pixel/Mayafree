package defpackage;

/* renamed from: Iu, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0914Iu extends XX2 {
    public final String a;
    public final C0706Gu b;

    public C0914Iu(String str, C0706Gu c0706Gu) {
        this.a = str;
        this.b = c0706Gu;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0914Iu)) {
            return false;
        }
        C0914Iu c0914Iu = (C0914Iu) obj;
        return TX2.b(this.a, c0914Iu.a) && TX2.b(this.b, c0914Iu.b);
    }

    public final int hashCode() {
        String str = this.a;
        return this.b.hashCode() + ((str == null ? 0 : str.hashCode()) * 31);
    }

    public final String toString() {
        return "Forward(number=" + this.a + ", seen=" + this.b + ")";
    }
}
