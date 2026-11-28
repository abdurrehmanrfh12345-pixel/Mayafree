package defpackage;

import android.graphics.Paint;
import android.graphics.Shader;
import android.text.TextPaint;

/* renamed from: nc, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6116nc extends TextPaint {
    public C8861yb a;
    public C2224Vj2 b;
    public int c;
    public C4601hY1 d;
    public AbstractC1321Ms e;
    public C2840aX f;
    public C5716m02 g;
    public AbstractC3213c10 h;

    public final C8861yb a() {
        C8861yb c8861yb = this.a;
        if (c8861yb != null) {
            return c8861yb;
        }
        C8861yb c8861yb2 = new C8861yb(this);
        this.a = c8861yb2;
        return c8861yb2;
    }

    public final void b(int i) {
        if (AbstractC7348sX2.a(i, this.c)) {
            return;
        }
        a().k(i);
        this.c = i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0036, code lost:
    
        if ((r1 == null ? false : defpackage.C5716m02.a(r1.a, r7)) == false) goto L17;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(AbstractC1321Ms abstractC1321Ms, long j, float f) {
        if (abstractC1321Ms == null) {
            this.f = null;
            this.e = null;
            this.g = null;
            setShader(null);
            return;
        }
        if (abstractC1321Ms instanceof L62) {
            d(AbstractC5797mK2.b(f, ((L62) abstractC1321Ms).a));
            return;
        }
        if (abstractC1321Ms instanceof AbstractC4099fY1) {
            if (TX2.b(this.e, abstractC1321Ms)) {
                C5716m02 c5716m02 = this.g;
            }
            if (j != 9205357640488583168L) {
                this.e = abstractC1321Ms;
                this.g = new C5716m02(j);
                this.f = AbstractC6217o03.e(new C5866mc(abstractC1321Ms, j, 0));
            }
            C8861yb a = a();
            C2840aX c2840aX = this.f;
            a.p(c2840aX != null ? (Shader) c2840aX.getValue() : null);
            AbstractC2827aT2.j(this, f);
        }
    }

    public final void d(long j) {
        if (j != 16) {
            setColor(AbstractC5216k03.j(j));
            this.f = null;
            this.e = null;
            this.g = null;
            setShader(null);
        }
    }

    public final void e(AbstractC3213c10 abstractC3213c10) {
        if (abstractC3213c10 == null || TX2.b(this.h, abstractC3213c10)) {
            return;
        }
        this.h = abstractC3213c10;
        if (abstractC3213c10.equals(C1770Ra0.a)) {
            setStyle(Paint.Style.FILL);
            return;
        }
        if (abstractC3213c10 instanceof C2500Ya2) {
            a().t(1);
            C2500Ya2 c2500Ya2 = (C2500Ya2) abstractC3213c10;
            a().s(c2500Ya2.a);
            ((Paint) a().O).setStrokeMiter(c2500Ya2.b);
            a().r(c2500Ya2.d);
            a().q(c2500Ya2.c);
            a().o(c2500Ya2.e);
        }
    }

    public final void f(C4601hY1 c4601hY1) {
        if (c4601hY1 == null || TX2.b(this.d, c4601hY1)) {
            return;
        }
        this.d = c4601hY1;
        if (c4601hY1.equals(C4601hY1.d)) {
            clearShadowLayer();
            return;
        }
        C4601hY1 c4601hY12 = this.d;
        float f = c4601hY12.c;
        if (f == 0.0f) {
            f = Float.MIN_VALUE;
        }
        setShadowLayer(f, C7891ui1.e(c4601hY12.b), C7891ui1.f(this.d.b), AbstractC5216k03.j(this.d.a));
    }

    public final void g(C2224Vj2 c2224Vj2) {
        if (c2224Vj2 == null || TX2.b(this.b, c2224Vj2)) {
            return;
        }
        this.b = c2224Vj2;
        int i = c2224Vj2.a;
        setUnderlineText((i | 1) == i);
        C2224Vj2 c2224Vj22 = this.b;
        c2224Vj22.getClass();
        int i2 = c2224Vj22.a;
        setStrikeThruText((i2 | 2) == i2);
    }
}
