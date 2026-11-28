package defpackage;

import android.content.Context;
import java.util.LinkedHashSet;

/* loaded from: classes.dex */
public abstract class EQ {
    public final C3773eF2 a;
    public final Context b;
    public final Object c = new Object();
    public final LinkedHashSet d = new LinkedHashSet();
    public Object e;

    public EQ(Context context, C3773eF2 c3773eF2) {
        this.a = c3773eF2;
        this.b = context.getApplicationContext();
    }

    public abstract Object a();

    public final void b(Object obj) {
        synchronized (this.c) {
            Object obj2 = this.e;
            if (obj2 == null || !obj2.equals(obj)) {
                this.e = obj;
                this.a.d.execute(new D7(19, SK.q0(this.d), this));
            }
        }
    }

    public abstract void c();

    public abstract void d();
}
