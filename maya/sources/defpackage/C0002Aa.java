package defpackage;

import android.content.Context;
import android.media.MediaPlayer;
import android.view.View;
import java.lang.reflect.Field;
import java.util.Iterator;
import java.util.List;

/* renamed from: Aa, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0002Aa implements InterfaceC8849yY {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ C0002Aa(int i, Object obj, Object obj2) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // defpackage.InterfaceC8849yY
    public final void a() {
        C1412No2 c1412No2;
        switch (this.a) {
            case 0:
                ((Context) this.b).getApplicationContext().unregisterComponentCallbacks((ComponentCallbacks2C0106Ba) this.c);
                return;
            case 1:
                ((Context) this.b).getApplicationContext().unregisterComponentCallbacks((ComponentCallbacks2C0210Ca) this.c);
                return;
            case 2:
                ((C1995Te1) this.b).U.f((InterfaceC8286wI0) this.c);
                return;
            case 3:
                ((C3696dx0) this.b).a.n((C2945ax0) this.c);
                return;
            case 4:
                ((NF0) this.b).c.add(this.c);
                return;
            case 5:
                Iterator it = ((List) ((J92) this.b).getValue()).iterator();
                while (it.hasNext()) {
                    ((AO) this.c).b().b((C1995Te1) it.next());
                }
                return;
            case 6:
                C0204By1 c0204By1 = (C0204By1) this.b;
                if (TX2.b(c0204By1.t, (String) this.c)) {
                    c0204By1.t = null;
                    return;
                }
                return;
            case 7:
                InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) this.b;
                SB1 sb1 = (SB1) interfaceC1367Nd1.getValue();
                if (sb1 != null) {
                    RB1 rb1 = new RB1(sb1);
                    C7121rd1 c7121rd1 = (C7121rd1) this.c;
                    if (c7121rd1 != null) {
                        c7121rd1.b(rb1);
                    }
                    interfaceC1367Nd1.setValue(null);
                    return;
                }
                return;
            case 8:
                ((C3150bl2) this.b).d.remove((InterfaceC0543Ff0) this.c);
                return;
            case 9:
                ((C1620Po2) this.b).j.remove((C1620Po2) this.c);
                return;
            case 10:
                C1620Po2 c1620Po2 = (C1620Po2) this.b;
                c1620Po2.getClass();
                C0997Jo2 c0997Jo2 = (C0997Jo2) ((C1101Ko2) this.c).b.getValue();
                if (c0997Jo2 == null || (c1412No2 = c0997Jo2.N) == null) {
                    return;
                }
                c1620Po2.i.remove(c1412No2);
                return;
            case 11:
                ((C1620Po2) this.b).i.remove((C1412No2) this.c);
                return;
            case 12:
                AbstractC9070zQ2.b((MediaPlayer[]) this.b, (InterfaceC1367Nd1) this.c);
                return;
            default:
                C6273oE2 c6273oE2 = (C6273oE2) this.b;
                int i = c6273oE2.t - 1;
                c6273oE2.t = i;
                if (i == 0) {
                    Field field = AbstractC3941ev2.a;
                    View view = (View) this.c;
                    AbstractC2372Wu2.u(view, null);
                    AbstractC3941ev2.f(view, null);
                    view.removeOnAttachStateChangeListener(c6273oE2.u);
                    return;
                }
                return;
        }
    }
}
