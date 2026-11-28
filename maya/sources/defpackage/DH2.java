package defpackage;

import android.content.Context;
import android.os.Handler;
import java.util.Set;

/* loaded from: classes.dex */
public final class DH2 extends AbstractBinderC8784yH2 implements InterfaceC0351Dj0, InterfaceC0455Ej0 {
    public static final C6035nH2 i = FH2.a;
    public final Context b;
    public final Handler c;
    public final C6035nH2 d;
    public final Set e;
    public final C6402ol f;
    public RY1 g;
    public C7785uI h;

    public DH2(Context context, Handler handler, C6402ol c6402ol) {
        super("com.google.android.gms.signin.internal.ISignInCallbacks", 0);
        this.b = context;
        this.c = handler;
        this.f = c6402ol;
        this.e = (Set) c6402ol.O;
        this.d = i;
    }

    @Override // defpackage.InterfaceC0351Dj0
    public final void a(int i2) {
        C7785uI c7785uI = this.h;
        C7284sH2 c7284sH2 = (C7284sH2) ((C0559Fj0) c7785uI.S).j.get((C6374oe) c7785uI.P);
        if (c7284sH2 != null) {
            if (c7284sH2.i) {
                c7284sH2.q(new C8313wP(17));
            } else {
                c7284sH2.a(i2);
            }
        }
    }

    @Override // defpackage.InterfaceC0455Ej0
    public final void b(C8313wP c8313wP) {
        this.h.d(c8313wP);
    }

    @Override // defpackage.InterfaceC0351Dj0
    public final void c() {
        this.g.x(this);
    }
}
