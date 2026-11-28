package defpackage;

import android.view.DisplayCutout;
import java.util.Objects;

/* renamed from: vY, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8099vY {
    public final DisplayCutout a;

    public C8099vY(DisplayCutout displayCutout) {
        this.a = displayCutout;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C8099vY.class != obj.getClass()) {
            return false;
        }
        return Objects.equals(this.a, ((C8099vY) obj).a);
    }

    public final int hashCode() {
        int hashCode;
        DisplayCutout displayCutout = this.a;
        if (displayCutout == null) {
            return 0;
        }
        hashCode = displayCutout.hashCode();
        return hashCode;
    }

    public final String toString() {
        return "DisplayCutoutCompat{" + this.a + "}";
    }
}
