package defpackage;

import androidx.work.impl.WorkDatabase;
import java.util.LinkedHashSet;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes.dex */
public abstract class AY1 {
    public Object a;
    public Object b;
    public final Object c;

    public AY1(WorkDatabase workDatabase) {
        this.a = workDatabase;
        this.b = new AtomicBoolean(false);
        this.c = new C0021Ae2(new C5776mF1(this, 10));
    }

    public C0747He0 a() {
        WorkDatabase workDatabase = (WorkDatabase) this.a;
        workDatabase.a();
        if (((AtomicBoolean) this.b).compareAndSet(false, true)) {
            return (C0747He0) ((C0021Ae2) this.c).getValue();
        }
        String d = d();
        workDatabase.a();
        workDatabase.b();
        return workDatabase.h().l0().g(d);
    }

    public AbstractC5277kF2 b() {
        AbstractC5277kF2 c = c();
        IQ iq = ((C5777mF2) this.b).j;
        boolean z = (iq.h.isEmpty() ^ true) || iq.d || iq.b || iq.c;
        C5777mF2 c5777mF2 = (C5777mF2) this.b;
        if (c5777mF2.q) {
            if (!(!z)) {
                throw new IllegalArgumentException("Expedited jobs only support network and storage constraints".toString());
            }
            if (c5777mF2.g > 0) {
                throw new IllegalArgumentException("Expedited jobs cannot be delayed".toString());
            }
        }
        UUID randomUUID = UUID.randomUUID();
        this.a = randomUUID;
        String uuid = randomUUID.toString();
        C5777mF2 c5777mF22 = (C5777mF2) this.b;
        this.b = new C5777mF2(uuid, c5777mF22.b, c5777mF22.c, c5777mF22.d, new C9083zU(c5777mF22.e), new C9083zU(c5777mF22.f), c5777mF22.g, c5777mF22.h, c5777mF22.i, new IQ(c5777mF22.j), c5777mF22.k, c5777mF22.l, c5777mF22.m, c5777mF22.n, c5777mF22.o, c5777mF22.p, c5777mF22.q, c5777mF22.r, c5777mF22.s, c5777mF22.u, c5777mF22.v, c5777mF22.w, 524288);
        return c;
    }

    public abstract AbstractC5277kF2 c();

    public abstract String d();

    public void e(C0747He0 c0747He0) {
        if (c0747He0 == ((C0747He0) ((C0021Ae2) this.c).getValue())) {
            ((AtomicBoolean) this.b).set(false);
        }
    }

    public AY1(Class cls) {
        this.a = UUID.randomUUID();
        this.b = new C5777mF2(((UUID) this.a).toString(), 0, cls.getName(), (String) null, (C9083zU) null, (C9083zU) null, 0L, 0L, 0L, (IQ) null, 0, 0, 0L, 0L, 0L, 0L, false, 0, 0, 0L, 0, 0, 8388602);
        String[] strArr = {cls.getName()};
        LinkedHashSet linkedHashSet = new LinkedHashSet(CP0.e(1));
        AbstractC6140ni.I(strArr, linkedHashSet);
        this.c = linkedHashSet;
    }
}
