package defpackage;

import android.text.Layout;

/* renamed from: Pj2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1600Pj2 {
    public static final Layout.Alignment a;
    public static final Layout.Alignment b;

    static {
        Layout.Alignment[] values = Layout.Alignment.values();
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        Layout.Alignment alignment2 = alignment;
        for (Layout.Alignment alignment3 : values) {
            if (TX2.b(alignment3.name(), "ALIGN_LEFT")) {
                alignment = alignment3;
            } else if (TX2.b(alignment3.name(), "ALIGN_RIGHT")) {
                alignment2 = alignment3;
            }
        }
        a = alignment;
        b = alignment2;
    }
}
