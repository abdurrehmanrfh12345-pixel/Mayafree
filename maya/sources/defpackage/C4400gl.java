package defpackage;

import java.util.HashMap;
import java.util.Map;

/* renamed from: gl, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4400gl {
    public final String a;
    public final Integer b;
    public final R30 c;
    public final long d;
    public final long e;
    public final Map f;

    public C4400gl(String str, Integer num, R30 r30, long j, long j2, Map map) {
        this.a = str;
        this.b = num;
        this.c = r30;
        this.d = j;
        this.e = j2;
        this.f = map;
    }

    public final String a(String str) {
        String str2 = (String) this.f.get(str);
        return str2 == null ? "" : str2;
    }

    public final int b(String str) {
        String str2 = (String) this.f.get(str);
        if (str2 == null) {
            return 0;
        }
        return Integer.valueOf(str2).intValue();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, in1] */
    public final C4911in1 c() {
        ?? obj = new Object();
        String str = this.a;
        if (str == null) {
            throw new NullPointerException("Null transportName");
        }
        obj.a = str;
        obj.b = this.b;
        R30 r30 = this.c;
        if (r30 == null) {
            throw new NullPointerException("Null encodedPayload");
        }
        obj.c = r30;
        obj.d = Long.valueOf(this.d);
        obj.e = Long.valueOf(this.e);
        obj.f = new HashMap(this.f);
        return obj;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C4400gl)) {
            return false;
        }
        C4400gl c4400gl = (C4400gl) obj;
        if (this.a.equals(c4400gl.a)) {
            Integer num = c4400gl.b;
            Integer num2 = this.b;
            if (num2 != null ? num2.equals(num) : num == null) {
                if (this.c.equals(c4400gl.c) && this.d == c4400gl.d && this.e == c4400gl.e && this.f.equals(c4400gl.f)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = (this.a.hashCode() ^ 1000003) * 1000003;
        Integer num = this.b;
        int hashCode2 = (((hashCode ^ (num == null ? 0 : num.hashCode())) * 1000003) ^ this.c.hashCode()) * 1000003;
        long j = this.d;
        int i = (hashCode2 ^ ((int) (j ^ (j >>> 32)))) * 1000003;
        long j2 = this.e;
        return ((i ^ ((int) (j2 ^ (j2 >>> 32)))) * 1000003) ^ this.f.hashCode();
    }

    public final String toString() {
        return "EventInternal{transportName=" + this.a + ", code=" + this.b + ", encodedPayload=" + this.c + ", eventMillis=" + this.d + ", uptimeMillis=" + this.e + ", autoMetadata=" + this.f + "}";
    }
}
