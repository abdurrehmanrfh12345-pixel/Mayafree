package defpackage;

import android.os.Build;

/* renamed from: ox0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6451ox0 {
    public final C5951mx0 a;

    public C6451ox0(C5951mx0 c5951mx0) {
        this.a = c5951mx0;
    }

    public static C6451ox0 a(Object obj) {
        if (obj == null) {
            return null;
        }
        return Build.VERSION.SDK_INT >= 31 ? new C6451ox0(new C5951mx0(obj)) : new C6451ox0(new C5951mx0(obj));
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C6451ox0)) {
            return false;
        }
        return this.a.equals(((C6451ox0) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return this.a.toString();
    }
}
