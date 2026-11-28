package defpackage;

import android.graphics.Rect;
import android.graphics.Region;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* renamed from: eP2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC3813eP2 {
    public static final WF1 a = new WF1(0.0f, 0.0f, 10.0f, 10.0f);
    public static C1854Rv0 b;

    public static final boolean a(int i, int i2) {
        return i == i2;
    }

    public static final C6622pd1 b(C8331wT1 c8331wT1) {
        C7581tT1 a2 = c8331wT1.a();
        C6622pd1 a3 = AbstractC8204vy0.a();
        UD0 ud0 = a2.c;
        if (ud0.F() && ud0.E()) {
            WF1 e = a2.e();
            c(new Region(Math.round(e.a), Math.round(e.b), Math.round(e.c), Math.round(e.d)), a2, a3, a2, new Region());
        }
        return a3;
    }

    public static final void c(Region region, C7581tT1 c7581tT1, C6622pd1 c6622pd1, C7581tT1 c7581tT12, Region region2) {
        UD0 ud0;
        InterfaceC8341wW g;
        boolean F = c7581tT12.c.F();
        UD0 ud02 = c7581tT12.c;
        boolean z = (F && ud02.E()) ? false : true;
        boolean isEmpty = region.isEmpty();
        int i = c7581tT1.g;
        int i2 = c7581tT12.g;
        if (!isEmpty || i2 == i) {
            if (!z || c7581tT12.e) {
                C6332oT1 c6332oT1 = c7581tT12.d;
                boolean z2 = c6332oT1.O;
                InterfaceC8341wW interfaceC8341wW = c7581tT12.a;
                if (z2 && (g = AbstractC3352cZ2.g(ud02)) != null) {
                    interfaceC8341wW = g;
                }
                AbstractC0112Bb1 abstractC0112Bb1 = ((AbstractC0112Bb1) interfaceC8341wW).N;
                Object obj = c6332oT1.N.get(AbstractC6082nT1.b);
                if (obj == null) {
                    obj = null;
                }
                boolean z3 = obj != null;
                boolean z4 = abstractC0112Bb1.N.Z;
                WF1 wf1 = WF1.e;
                if (z4) {
                    if (z3) {
                        AbstractC8883yg1 e = AbstractC4793iJ2.e(abstractC0112Bb1, 8);
                        if (e.Z0().Z) {
                            GD0 d = IY2.d(e);
                            C0536Fd1 c0536Fd1 = e.m0;
                            if (c0536Fd1 == null) {
                                c0536Fd1 = new C0536Fd1();
                                c0536Fd1.b = 0.0f;
                                c0536Fd1.c = 0.0f;
                                c0536Fd1.d = 0.0f;
                                c0536Fd1.e = 0.0f;
                                e.m0 = c0536Fd1;
                            }
                            long P0 = e.P0(e.Y0());
                            c0536Fd1.b = -C5716m02.d(P0);
                            c0536Fd1.c = -C5716m02.b(P0);
                            c0536Fd1.d = C5716m02.d(P0) + e.m0();
                            c0536Fd1.e = C5716m02.b(P0) + e.l0();
                            while (true) {
                                if (e == d) {
                                    wf1 = new WF1(c0536Fd1.b, c0536Fd1.c, c0536Fd1.d, c0536Fd1.e);
                                    break;
                                }
                                e.o1(c0536Fd1, false, true);
                                if (c0536Fd1.f()) {
                                    break;
                                } else {
                                    e = e.b0;
                                }
                            }
                        }
                    } else {
                        AbstractC8883yg1 e2 = AbstractC4793iJ2.e(abstractC0112Bb1, 8);
                        wf1 = IY2.d(e2).N(e2, true);
                    }
                }
                int round = Math.round(wf1.a);
                int round2 = Math.round(wf1.b);
                int round3 = Math.round(wf1.c);
                int round4 = Math.round(wf1.d);
                region2.set(round, round2, round3, round4);
                if (i2 == i) {
                    i2 = -1;
                }
                if (!region2.op(region, Region.Op.INTERSECT)) {
                    if (c7581tT12.e) {
                        C7581tT1 j = c7581tT12.j();
                        WF1 e3 = (j == null || (ud0 = j.c) == null || !ud0.F()) ? a : j.e();
                        c6622pd1.i(i2, new C8081vT1(c7581tT12, new Rect(Math.round(e3.a), Math.round(e3.b), Math.round(e3.c), Math.round(e3.d))));
                        return;
                    } else {
                        if (i2 == -1) {
                            c6622pd1.i(i2, new C8081vT1(c7581tT12, region2.getBounds()));
                            return;
                        }
                        return;
                    }
                }
                c6622pd1.i(i2, new C8081vT1(c7581tT12, region2.getBounds()));
                List h = C7581tT1.h(c7581tT12, true, 4);
                for (int size = h.size() - 1; -1 < size; size--) {
                    c(region, c7581tT1, c6622pd1, (C7581tT1) h.get(size), region2);
                }
                if (e(c7581tT12)) {
                    region.op(round, round2, round3, round4, Region.Op.DIFFERENCE);
                }
            }
        }
    }

    public static final C2332Wk2 d(C6332oT1 c6332oT1) {
        InterfaceC0543Ff0 interfaceC0543Ff0;
        ArrayList arrayList = new ArrayList();
        AT1 at1 = AbstractC6082nT1.a;
        I0 i0 = (I0) AbstractC2851aZ2.b(c6332oT1, AbstractC6082nT1.a);
        if (i0 == null || (interfaceC0543Ff0 = (InterfaceC0543Ff0) i0.b) == null || !((Boolean) interfaceC0543Ff0.l(arrayList)).booleanValue()) {
            return null;
        }
        return (C2332Wk2) arrayList.get(0);
    }

    public static final boolean e(C7581tT1 c7581tT1) {
        C6332oT1 c6332oT1 = c7581tT1.d;
        if (!c6332oT1.O) {
            Set keySet = c6332oT1.N.keySet();
            if (!(keySet instanceof Collection) || !keySet.isEmpty()) {
                Iterator it = keySet.iterator();
                while (it.hasNext()) {
                    if (((AT1) it.next()).c) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    public static final AbstractC0530Fc f(C1154Lc c1154Lc, int i) {
        Object obj;
        Iterator<T> it = c1154Lc.getLayoutNodeToHolder().entrySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (((UD0) ((Map.Entry) obj).getKey()).O == i) {
                break;
            }
        }
        Map.Entry entry = (Map.Entry) obj;
        if (entry != null) {
            return (AbstractC0530Fc) entry.getValue();
        }
        return null;
    }

    public static final String g(int i) {
        if (JL1.a(i, 0)) {
            return "android.widget.Button";
        }
        if (JL1.a(i, 1)) {
            return "android.widget.CheckBox";
        }
        if (JL1.a(i, 3)) {
            return "android.widget.RadioButton";
        }
        if (JL1.a(i, 5)) {
            return "android.widget.ImageView";
        }
        if (JL1.a(i, 6)) {
            return "android.widget.Spinner";
        }
        return null;
    }
}
