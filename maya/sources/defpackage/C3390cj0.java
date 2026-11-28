package defpackage;

import java.io.File;
import java.util.Map;

/* renamed from: cj0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3390cj0 {
    public final String a;
    public final String b;
    public final String c;
    public final long d;
    public final Map e;
    public final File f;

    public C3390cj0(String str, String str2, String str3, long j, Map map, File file) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = j;
        this.e = map;
        this.f = file;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3390cj0)) {
            return false;
        }
        C3390cj0 c3390cj0 = (C3390cj0) obj;
        return TX2.b(this.a, c3390cj0.a) && TX2.b(this.b, c3390cj0.b) && TX2.b(this.c, c3390cj0.c) && this.d == c3390cj0.d && TX2.b(this.e, c3390cj0.e) && TX2.b(this.f, c3390cj0.f);
    }

    public final int hashCode() {
        return this.f.hashCode() + ((this.e.hashCode() + YK1.b(this.d, AbstractC2628Zg2.i(AbstractC2628Zg2.i(this.a.hashCode() * 31, this.b, 31), this.c, 31), 31)) * 31);
    }

    public final String toString() {
        return "State(repo=" + this.a + ", branch=" + this.b + ", baseSha=" + this.c + ", clonedAt=" + this.d + ", hashes=" + this.e + ", dir=" + this.f + ")";
    }
}
