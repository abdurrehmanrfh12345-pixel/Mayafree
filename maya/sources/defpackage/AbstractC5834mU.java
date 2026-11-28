package defpackage;

import android.view.inputmethod.CursorAnchorInfo;

/* renamed from: mU, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC5834mU {
    public static final CursorAnchorInfo.Builder a(CursorAnchorInfo.Builder builder, C2332Wk2 c2332Wk2, WF1 wf1) {
        if (!wf1.i()) {
            int c = c2332Wk2.b.c(wf1.b);
            float f = wf1.d;
            C2091Uc1 c2091Uc1 = c2332Wk2.b;
            int c2 = c2091Uc1.c(f);
            if (c <= c2) {
                while (true) {
                    builder.addVisibleLineBounds(c2332Wk2.g(c), c2091Uc1.d(c), c2332Wk2.h(c), c2091Uc1.b(c));
                    if (c == c2) {
                        break;
                    }
                    c++;
                }
            }
        }
        return builder;
    }
}
