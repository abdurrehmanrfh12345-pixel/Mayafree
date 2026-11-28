package defpackage;

import android.net.Uri;

/* renamed from: zP1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C9065zP1 extends AP1 {
    public final Uri a;

    public C9065zP1(Uri uri) {
        this.a = uri;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C9065zP1) && TX2.b(this.a, ((C9065zP1) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Ok(uri=" + this.a + ")";
    }
}
