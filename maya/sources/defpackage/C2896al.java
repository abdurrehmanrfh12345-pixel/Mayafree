package defpackage;

import android.content.Context;

/* renamed from: al, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2896al extends KT {
    public final Context a;
    public final C5182js2 b;
    public final C5182js2 c;
    public final String d;

    public C2896al(Context context, C5182js2 c5182js2, C5182js2 c5182js22, String str) {
        if (context == null) {
            throw new NullPointerException("Null applicationContext");
        }
        this.a = context;
        if (c5182js2 == null) {
            throw new NullPointerException("Null wallClock");
        }
        this.b = c5182js2;
        if (c5182js22 == null) {
            throw new NullPointerException("Null monotonicClock");
        }
        this.c = c5182js22;
        if (str == null) {
            throw new NullPointerException("Null backendName");
        }
        this.d = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof KT)) {
            return false;
        }
        KT kt = (KT) obj;
        if (this.a.equals(((C2896al) kt).a)) {
            C2896al c2896al = (C2896al) kt;
            if (this.b.equals(c2896al.b) && this.c.equals(c2896al.c) && this.d.equals(c2896al.d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode()) * 1000003) ^ this.d.hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CreationContext{applicationContext=");
        sb.append(this.a);
        sb.append(", wallClock=");
        sb.append(this.b);
        sb.append(", monotonicClock=");
        sb.append(this.c);
        sb.append(", backendName=");
        return AbstractC6454oy.g(sb, this.d, "}");
    }
}
