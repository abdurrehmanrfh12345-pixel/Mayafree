package androidx.emoji2.text;

import android.content.Context;
import androidx.lifecycle.ProcessLifecycleInitializer;
import defpackage.BI0;
import defpackage.C1159Ld0;
import defpackage.C2856ab;
import defpackage.C4526hF2;
import defpackage.C4976j30;
import defpackage.C5227k30;
import defpackage.InterfaceC4449gx0;
import defpackage.InterfaceC9036zI0;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;

/* loaded from: classes.dex */
public class EmojiCompatInitializer implements InterfaceC4449gx0 {
    @Override // defpackage.InterfaceC4449gx0
    public final List a() {
        return Collections.singletonList(ProcessLifecycleInitializer.class);
    }

    @Override // defpackage.InterfaceC4449gx0
    public final /* bridge */ /* synthetic */ Object b(Context context) {
        c(context);
        return Boolean.TRUE;
    }

    public final void c(Context context) {
        Object obj;
        C1159Ld0 c1159Ld0 = new C1159Ld0(new C2856ab(context, 1));
        c1159Ld0.b = 1;
        if (C4976j30.k == null) {
            synchronized (C4976j30.j) {
                try {
                    if (C4976j30.k == null) {
                        C4976j30.k = new C4976j30(c1159Ld0);
                    }
                } finally {
                }
            }
        }
        C4526hF2 y = C4526hF2.y(context);
        y.getClass();
        synchronized (C4526hF2.S) {
            try {
                obj = ((HashMap) y.O).get(ProcessLifecycleInitializer.class);
                if (obj == null) {
                    obj = y.o(ProcessLifecycleInitializer.class, new HashSet());
                }
            } finally {
            }
        }
        BI0 f = ((InterfaceC9036zI0) obj).f();
        f.a(new C5227k30(this, f));
    }
}
