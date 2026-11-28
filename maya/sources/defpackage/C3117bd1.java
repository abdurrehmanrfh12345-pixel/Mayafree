package defpackage;

/* renamed from: bd1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3117bd1 {
    public final String a;
    public final String b;
    public final InterfaceC0543Ff0 c;
    public final InterfaceC0543Ff0 d;

    public C3117bd1(String str, String str2, InterfaceC0543Ff0 interfaceC0543Ff0, InterfaceC0543Ff0 interfaceC0543Ff02) {
        this.a = str;
        this.b = str2;
        this.c = interfaceC0543Ff0;
        this.d = interfaceC0543Ff02;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3117bd1)) {
            return false;
        }
        C3117bd1 c3117bd1 = (C3117bd1) obj;
        return TX2.b(this.a, c3117bd1.a) && TX2.b(this.b, c3117bd1.b) && TX2.b(this.c, c3117bd1.c) && TX2.b(this.d, c3117bd1.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + ((this.c.hashCode() + AbstractC2628Zg2.i(this.a.hashCode() * 31, this.b, 31)) * 31);
    }

    public final String toString() {
        return "MusicApp(label=" + this.a + ", pkg=" + this.b + ", searchUri=" + this.c + ", webUri=" + this.d + ")";
    }
}
