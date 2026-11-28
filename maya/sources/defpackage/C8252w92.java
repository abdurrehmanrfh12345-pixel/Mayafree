package defpackage;

/* renamed from: w92, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8252w92 {
    public final String a;
    public final String b;
    public final String c;
    public final boolean d;

    public C8252w92(String str, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = AbstractC1564Pa2.K(str2, '{', 0, false, 6) < 0;
    }

    public final String toString() {
        return this.a;
    }
}
