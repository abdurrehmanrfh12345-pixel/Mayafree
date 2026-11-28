package defpackage;

import android.graphics.Outline;

/* renamed from: fo1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4163fo1 {
    public static final C4163fo1 a = new Object();

    public final void a(Outline outline, InterfaceC5424kq1 interfaceC5424kq1) {
        if (!(interfaceC5424kq1 instanceof C0526Fb)) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        outline.setPath(((C0526Fb) interfaceC5424kq1).a);
    }
}
