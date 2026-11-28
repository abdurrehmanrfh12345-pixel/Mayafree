package defpackage;

/* renamed from: vk0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8148vk0 {
    public final C1860Rw2 a;
    public final float b;
    public final String c;

    public C8148vk0(C1860Rw2 c1860Rw2, float f, String str, AbstractC3579dT2 abstractC3579dT2) {
        this.a = c1860Rw2;
        this.b = f;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8148vk0)) {
            return false;
        }
        C8148vk0 c8148vk0 = (C8148vk0) obj;
        if (!TX2.b(this.a, c8148vk0.a) || Float.compare(this.b, c8148vk0.b) != 0 || !TX2.b(this.c, c8148vk0.c)) {
            return false;
        }
        c8148vk0.getClass();
        return TX2.b(null, null);
    }

    public final int hashCode() {
        C1860Rw2 c1860Rw2 = this.a;
        int g = AbstractC3830eU.g(this.b, (c1860Rw2 == null ? 0 : c1860Rw2.hashCode()) * 31, 31);
        String str = this.c;
        return ((g + (str == null ? 0 : str.hashCode())) * 31) + 0;
    }

    public final String toString() {
        return "TestOutcome(match=" + this.a + ", voicedSeconds=" + this.b + ", problem=" + this.c + ", models=" + ((Object) null) + ")";
    }
}
