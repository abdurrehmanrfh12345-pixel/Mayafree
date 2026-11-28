package defpackage;

import java.util.HashMap;
import java.util.Map;

/* renamed from: Fl, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0566Fl {
    public final C5182js2 a;
    public final Map b;

    public C0566Fl(C5182js2 c5182js2, HashMap hashMap) {
        this.a = c5182js2;
        this.b = hashMap;
    }

    public final long a(EnumC7763uC1 enumC7763uC1, long j, int i) {
        long a = j - this.a.a();
        C0670Gl c0670Gl = (C0670Gl) this.b.get(enumC7763uC1);
        long j2 = c0670Gl.a;
        return Math.min(Math.max((long) (Math.pow(3.0d, i - 1) * j2 * Math.max(1.0d, Math.log(10000.0d) / Math.log((j2 > 1 ? j2 : 2L) * r12))), a), c0670Gl.b);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C0566Fl)) {
            return false;
        }
        C0566Fl c0566Fl = (C0566Fl) obj;
        return this.a.equals(c0566Fl.a) && this.b.equals(c0566Fl.b);
    }

    public final int hashCode() {
        return ((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode();
    }

    public final String toString() {
        return "SchedulerConfig{clock=" + this.a + ", values=" + this.b + "}";
    }
}
