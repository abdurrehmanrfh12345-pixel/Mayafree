package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import java.io.EOFException;
import java.io.IOException;
import java.lang.reflect.Field;
import java.net.Proxy;
import java.net.Socket;
import java.util.Objects;

/* renamed from: af, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2872af implements N50 {
    public int a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public C2872af(View view) {
        C3123bf c3123bf;
        this.a = -1;
        this.b = view;
        PorterDuff.Mode mode = C3123bf.b;
        synchronized (C3123bf.class) {
            try {
                if (C3123bf.c == null) {
                    C3123bf.b();
                }
                c3123bf = C3123bf.c;
            } catch (Throwable th) {
                throw th;
            }
        }
        this.c = c3123bf;
    }

    @Override // defpackage.N50
    public void a(PJ1 pj1) {
        Proxy.Type type = ((WE1) this.c).b.b.type();
        StringBuilder sb = new StringBuilder();
        sb.append(pj1.b);
        sb.append(' ');
        C1414Np0 c1414Np0 = pj1.a;
        if (c1414Np0.j || type != Proxy.Type.HTTP) {
            String b = c1414Np0.b();
            String d = c1414Np0.d();
            if (d != null) {
                b = b + '?' + d;
            }
            sb.append(b);
        } else {
            sb.append(c1414Np0);
        }
        sb.append(" HTTP/1.1");
        q(pj1.c, sb.toString());
    }

    @Override // defpackage.N50
    public InterfaceC6994r72 b(JK1 jk1) {
        if (!AbstractC0999Jp0.a(jk1)) {
            return l(0L);
        }
        String d = jk1.S.d("Transfer-Encoding");
        if (d == null) {
            d = null;
        }
        if ("chunked".equalsIgnoreCase(d)) {
            C1414Np0 c1414Np0 = jk1.N.a;
            if (this.a == 4) {
                this.a = 5;
                return new C5168jp0(this, c1414Np0);
            }
            throw new IllegalStateException(("state: " + this.a).toString());
        }
        long k = AbstractC1013Js2.k(jk1);
        if (k != -1) {
            return l(k);
        }
        if (this.a == 4) {
            this.a = 5;
            ((WE1) this.c).k();
            return new AbstractC4668hp0(this);
        }
        throw new IllegalStateException(("state: " + this.a).toString());
    }

    @Override // defpackage.N50
    public void c() {
        ((InterfaceC5183jt) this.e).flush();
    }

    @Override // defpackage.N50
    public void cancel() {
        Socket socket = ((WE1) this.c).c;
        if (socket != null) {
            AbstractC1013Js2.e(socket);
        }
    }

    @Override // defpackage.N50
    public void d() {
        ((InterfaceC5183jt) this.e).flush();
    }

    @Override // defpackage.N50
    public InterfaceC4856iZ1 e(PJ1 pj1, long j) {
        SO2 so2 = pj1.d;
        if ("chunked".equalsIgnoreCase(pj1.c.d("Transfer-Encoding"))) {
            if (this.a == 1) {
                this.a = 2;
                return new C4918ip0(this);
            }
            throw new IllegalStateException(("state: " + this.a).toString());
        }
        if (j == -1) {
            throw new IllegalStateException("Cannot stream a request body without chunked encoding or a known content length!");
        }
        if (this.a == 1) {
            this.a = 2;
            return new C6592pW(this);
        }
        throw new IllegalStateException(("state: " + this.a).toString());
    }

    @Override // defpackage.N50
    public long f(JK1 jk1) {
        if (!AbstractC0999Jp0.a(jk1)) {
            return 0L;
        }
        String d = jk1.S.d("Transfer-Encoding");
        if (d == null) {
            d = null;
        }
        if ("chunked".equalsIgnoreCase(d)) {
            return -1L;
        }
        return AbstractC1013Js2.k(jk1);
    }

    @Override // defpackage.N50
    public IK1 g(boolean z) {
        T72 t72 = (T72) this.f;
        int i = this.a;
        if (i != 1 && i != 2 && i != 3) {
            throw new IllegalStateException(("state: " + this.a).toString());
        }
        try {
            String a0 = ((InterfaceC5434kt) t72.O).a0(t72.N);
            t72.N -= a0.length();
            C3874ef e = Q03.e(a0);
            int i2 = e.O;
            IK1 ik1 = new IK1();
            ik1.b = (OD1) e.P;
            ik1.c = i2;
            ik1.d = (String) e.Q;
            ik1.f = t72.c().f();
            if (z && i2 == 100) {
                return null;
            }
            if (i2 == 100) {
                this.a = 3;
                return ik1;
            }
            if (102 > i2 || i2 >= 200) {
                this.a = 4;
                return ik1;
            }
            this.a = 3;
            return ik1;
        } catch (EOFException e2) {
            throw new IOException(AbstractC5894mj.s("unexpected end of stream on ", ((WE1) this.c).b.a.i.f()), e2);
        }
    }

    @Override // defpackage.N50
    public WE1 h() {
        return (WE1) this.c;
    }

    public void i() {
        View view = (View) this.b;
        Drawable background = view.getBackground();
        if (background != null) {
            if (((C8813yP) this.d) != null) {
                if (((C8813yP) this.f) == null) {
                    this.f = new Object();
                }
                C8813yP c8813yP = (C8813yP) this.f;
                c8813yP.c = null;
                c8813yP.b = false;
                c8813yP.d = null;
                c8813yP.a = false;
                Field field = AbstractC3941ev2.a;
                ColorStateList g = AbstractC2372Wu2.g(view);
                if (g != null) {
                    c8813yP.b = true;
                    c8813yP.c = g;
                }
                PorterDuff.Mode h = AbstractC2372Wu2.h(view);
                if (h != null) {
                    c8813yP.a = true;
                    c8813yP.d = h;
                }
                if (c8813yP.b || c8813yP.a) {
                    C3123bf.c(background, c8813yP, view.getDrawableState());
                    return;
                }
            }
            C8813yP c8813yP2 = (C8813yP) this.e;
            if (c8813yP2 != null) {
                C3123bf.c(background, c8813yP2, view.getDrawableState());
                return;
            }
            C8813yP c8813yP3 = (C8813yP) this.d;
            if (c8813yP3 != null) {
                C3123bf.c(background, c8813yP3, view.getDrawableState());
            }
        }
    }

    public C1186Lk j() {
        String str = ((String) this.b) == null ? " mimeType" : "";
        if (((Integer) this.c) == null) {
            str = str.concat(" profile");
        }
        if (this.a == 0) {
            str = AbstractC5894mj.j(str, " inputTimebase");
        }
        if (((Integer) this.d) == null) {
            str = AbstractC5894mj.j(str, " bitrate");
        }
        if (((Integer) this.e) == null) {
            str = AbstractC5894mj.j(str, " sampleRate");
        }
        if (((Integer) this.f) == null) {
            str = AbstractC5894mj.j(str, " channelCount");
        }
        if (!str.isEmpty()) {
            throw new IllegalStateException("Missing required properties:".concat(str));
        }
        String str2 = (String) this.b;
        int intValue = ((Integer) this.c).intValue();
        C1186Lk c1186Lk = new C1186Lk(intValue, this.a, str2, ((Integer) this.d).intValue(), ((Integer) this.e).intValue(), ((Integer) this.f).intValue());
        if (Objects.equals(str2, "audio/mp4a-latm") && intValue == -1) {
            throw new IllegalArgumentException("Encoder mime set to AAC, but no AAC profile was provided.");
        }
        return c1186Lk;
    }

    public void k(AttributeSet attributeSet, int i) {
        ColorStateList h;
        View view = (View) this.b;
        Context context = view.getContext();
        int[] iArr = AbstractC8521xE1.t;
        C0556Fi1 r = C0556Fi1.r(context, attributeSet, iArr, i, 0);
        TypedArray typedArray = (TypedArray) r.P;
        View view2 = (View) this.b;
        AbstractC3941ev2.c(view2, view2.getContext(), iArr, attributeSet, (TypedArray) r.P, i);
        try {
            if (typedArray.hasValue(0)) {
                this.a = typedArray.getResourceId(0, -1);
                C3123bf c3123bf = (C3123bf) this.c;
                Context context2 = view.getContext();
                int i2 = this.a;
                synchronized (c3123bf) {
                    h = c3123bf.a.h(context2, i2);
                }
                if (h != null) {
                    n(h);
                }
            }
            if (typedArray.hasValue(1)) {
                AbstractC2372Wu2.q(view, r.j(1));
            }
            if (typedArray.hasValue(2)) {
                AbstractC2372Wu2.r(view, AbstractC4216g10.b(typedArray.getInt(2, -1), null));
            }
        } finally {
            r.v();
        }
    }

    public C5419kp0 l(long j) {
        if (this.a == 4) {
            this.a = 5;
            return new C5419kp0(this, j);
        }
        throw new IllegalStateException(("state: " + this.a).toString());
    }

    public void m(int i) {
        ColorStateList colorStateList;
        this.a = i;
        C3123bf c3123bf = (C3123bf) this.c;
        if (c3123bf != null) {
            Context context = ((View) this.b).getContext();
            synchronized (c3123bf) {
                colorStateList = c3123bf.a.h(context, i);
            }
        } else {
            colorStateList = null;
        }
        n(colorStateList);
        i();
    }

    public void n(ColorStateList colorStateList) {
        if (colorStateList != null) {
            if (((C8813yP) this.d) == null) {
                this.d = new Object();
            }
            C8813yP c8813yP = (C8813yP) this.d;
            c8813yP.c = colorStateList;
            c8813yP.b = true;
        } else {
            this.d = null;
        }
        i();
    }

    public void o(ColorStateList colorStateList) {
        if (((C8813yP) this.e) == null) {
            this.e = new Object();
        }
        C8813yP c8813yP = (C8813yP) this.e;
        c8813yP.c = colorStateList;
        c8813yP.b = true;
        i();
    }

    public void p(PorterDuff.Mode mode) {
        if (((C8813yP) this.e) == null) {
            this.e = new Object();
        }
        C8813yP c8813yP = (C8813yP) this.e;
        c8813yP.d = mode;
        c8813yP.a = true;
        i();
    }

    public void q(C0675Gm0 c0675Gm0, String str) {
        if (this.a != 0) {
            throw new IllegalStateException(("state: " + this.a).toString());
        }
        InterfaceC5183jt interfaceC5183jt = (InterfaceC5183jt) this.e;
        interfaceC5183jt.j0(str).j0("\r\n");
        int size = c0675Gm0.size();
        for (int i = 0; i < size; i++) {
            interfaceC5183jt.j0(c0675Gm0.e(i)).j0(": ").j0(c0675Gm0.h(i)).j0("\r\n");
        }
        interfaceC5183jt.j0("\r\n");
        this.a = 1;
    }

    public C2872af(C0868Ii1 c0868Ii1, WE1 we1, InterfaceC5434kt interfaceC5434kt, InterfaceC5183jt interfaceC5183jt) {
        this.b = c0868Ii1;
        this.c = we1;
        this.d = interfaceC5434kt;
        this.e = interfaceC5183jt;
        this.f = new T72(interfaceC5434kt);
    }
}
