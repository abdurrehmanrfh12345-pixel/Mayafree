package defpackage;

import android.content.Context;
import androidx.work.impl.WorkDatabase;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public final class ML1 {
    public final Context a;
    public final String c;
    public Executor g;
    public Executor h;
    public InterfaceC7368sc2 i;
    public boolean j;
    public boolean m;
    public HashSet q;
    public final Class b = WorkDatabase.class;
    public final ArrayList d = new ArrayList();
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();
    public final int k = 1;
    public boolean l = true;
    public final long n = -1;
    public final C0123Be0 o = new C0123Be0(24);
    public final LinkedHashSet p = new LinkedHashSet();

    public ML1(Context context, String str) {
        this.a = context;
        this.c = str;
    }

    public final void a(T91... t91Arr) {
        if (this.q == null) {
            this.q = new HashSet();
        }
        for (T91 t91 : t91Arr) {
            this.q.add(Integer.valueOf(t91.a));
            this.q.add(Integer.valueOf(t91.b));
        }
        this.o.b((T91[]) Arrays.copyOf(t91Arr, t91Arr.length));
    }
}
