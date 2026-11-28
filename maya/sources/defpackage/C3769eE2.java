package defpackage;

import android.view.DisplayCutout;
import android.view.WindowInsets;
import java.util.Objects;

/* renamed from: eE2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C3769eE2 extends C3519dE2 {
    public C3769eE2(C5523lE2 c5523lE2, WindowInsets windowInsets) {
        super(c5523lE2, windowInsets);
    }

    @Override // defpackage.C5022jE2
    public C5523lE2 a() {
        WindowInsets consumeDisplayCutout;
        consumeDisplayCutout = this.c.consumeDisplayCutout();
        return C5523lE2.c(null, consumeDisplayCutout);
    }

    @Override // defpackage.C5022jE2
    public C8099vY e() {
        DisplayCutout displayCutout;
        displayCutout = this.c.getDisplayCutout();
        if (displayCutout == null) {
            return null;
        }
        return new C8099vY(displayCutout);
    }

    @Override // defpackage.AbstractC3268cE2, defpackage.C5022jE2
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3769eE2)) {
            return false;
        }
        C3769eE2 c3769eE2 = (C3769eE2) obj;
        return Objects.equals(this.c, c3769eE2.c) && Objects.equals(this.g, c3769eE2.g);
    }

    @Override // defpackage.C5022jE2
    public int hashCode() {
        return this.c.hashCode();
    }
}
