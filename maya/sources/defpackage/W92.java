package defpackage;

import android.os.Build;
import android.text.StaticLayout;

/* loaded from: classes.dex */
public final class W92 implements InterfaceC2855aa2 {
    @Override // defpackage.InterfaceC2855aa2
    public StaticLayout a(C3106ba2 c3106ba2) {
        StaticLayout.Builder obtain = StaticLayout.Builder.obtain(c3106ba2.a, c3106ba2.b, c3106ba2.c, c3106ba2.d, c3106ba2.e);
        obtain.setTextDirection(c3106ba2.f);
        obtain.setAlignment(c3106ba2.g);
        obtain.setMaxLines(c3106ba2.h);
        obtain.setEllipsize(c3106ba2.i);
        obtain.setEllipsizedWidth(c3106ba2.j);
        obtain.setLineSpacing(c3106ba2.l, c3106ba2.k);
        obtain.setIncludePad(c3106ba2.n);
        obtain.setBreakStrategy(c3106ba2.p);
        obtain.setHyphenationFrequency(c3106ba2.s);
        obtain.setIndents(c3106ba2.t, c3106ba2.u);
        int i = Build.VERSION.SDK_INT;
        X92.a(obtain, c3106ba2.m);
        if (i >= 28) {
            Y92.a(obtain, c3106ba2.o);
        }
        if (i >= 33) {
            Z92.b(obtain, c3106ba2.q, c3106ba2.r);
        }
        return obtain.build();
    }
}
