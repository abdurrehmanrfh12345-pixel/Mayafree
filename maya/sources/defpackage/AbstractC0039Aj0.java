package defpackage;

import android.content.Context;
import android.os.Build;
import java.util.Collections;
import java.util.Set;

/* renamed from: Aj0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0039Aj0 {
    public final Context a;
    public final String b;
    public final C6527pF2 c;
    public final InterfaceC1365Nd d;
    public final C6374oe e;
    public final int f;
    public final C1779Rc1 g;
    public final C0559Fj0 h;

    public AbstractC0039Aj0(Context context, C6527pF2 c6527pF2, InterfaceC1365Nd interfaceC1365Nd, C9144zj0 c9144zj0) {
        AbstractC8082vT2.l(context, "Null context is not permitted.");
        AbstractC8082vT2.l(c6527pF2, "Api must not be null.");
        AbstractC8082vT2.l(c9144zj0, "Settings must not be null; use Settings.DEFAULT_SETTINGS instead.");
        Context applicationContext = context.getApplicationContext();
        AbstractC8082vT2.l(applicationContext, "The provided context did not have an application context.");
        this.a = applicationContext;
        String attributionTag = Build.VERSION.SDK_INT >= 30 ? context.getAttributionTag() : null;
        this.b = attributionTag;
        this.c = c6527pF2;
        this.d = interfaceC1365Nd;
        this.e = new C6374oe(c6527pF2, interfaceC1365Nd, attributionTag);
        C0559Fj0 f = C0559Fj0.f(applicationContext);
        this.h = f;
        this.f = f.h.getAndIncrement();
        this.g = c9144zj0.a;
        ZH2 zh2 = f.m;
        zh2.sendMessage(zh2.obtainMessage(7, this));
    }

    public final C1476Oe2 a() {
        C1476Oe2 c1476Oe2 = new C1476Oe2(7);
        c1476Oe2.O = null;
        Set emptySet = Collections.emptySet();
        if (((C5890mi) c1476Oe2.P) == null) {
            c1476Oe2.P = new C5890mi();
        }
        ((C5890mi) c1476Oe2.P).addAll(emptySet);
        Context context = this.a;
        c1476Oe2.R = context.getClass().getName();
        c1476Oe2.Q = context.getPackageName();
        return c1476Oe2;
    }

    public final C2966b13 b(int i, C8909yn c8909yn) {
        C5885mg2 c5885mg2 = new C5885mg2();
        C0559Fj0 c0559Fj0 = this.h;
        c0559Fj0.getClass();
        c0559Fj0.e(c5885mg2, c8909yn.P, this);
        BH2 bh2 = new BH2(new OH2(i, c8909yn, c5885mg2, this.g), c0559Fj0.i.get(), this);
        ZH2 zh2 = c0559Fj0.m;
        zh2.sendMessage(zh2.obtainMessage(4, bh2));
        return c5885mg2.a;
    }
}
