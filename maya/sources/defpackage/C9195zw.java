package defpackage;

import java.util.Iterator;
import java.util.Map;

/* renamed from: zw, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C9195zw extends C7371sd1 {
    public XM1 l = new XM1();
    public OJ0 m;
    public final Object n;

    public C9195zw(C2017Tk c2017Tk) {
        this.n = c2017Tk;
    }

    @Override // defpackage.OJ0
    public final Object c() {
        OJ0 oj0 = this.m;
        return oj0 == null ? this.n : oj0.c();
    }

    @Override // defpackage.OJ0
    public final void e() {
        Iterator it = this.l.iterator();
        while (true) {
            TM1 tm1 = (TM1) it;
            if (!tm1.hasNext()) {
                return;
            }
            C5994n71 c5994n71 = (C5994n71) ((Map.Entry) tm1.next()).getValue();
            c5994n71.N.d(c5994n71);
        }
    }

    @Override // defpackage.OJ0
    public final void f() {
        Iterator it = this.l.iterator();
        while (true) {
            TM1 tm1 = (TM1) it;
            if (!tm1.hasNext()) {
                return;
            }
            C5994n71 c5994n71 = (C5994n71) ((Map.Entry) tm1.next()).getValue();
            c5994n71.N.g(c5994n71);
        }
    }
}
