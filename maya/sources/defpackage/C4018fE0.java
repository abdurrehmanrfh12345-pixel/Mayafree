package defpackage;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: fE0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4018fE0 implements InterfaceC1153Lb2 {
    public HD0 N = HD0.O;
    public float O;
    public float P;
    public final /* synthetic */ C5271kE0 Q;

    public C4018fE0(C5271kE0 c5271kE0) {
        this.Q = c5271kE0;
    }

    @Override // defpackage.K61
    public final J61 D0(int i, int i2, Map map, InterfaceC0543Ff0 interfaceC0543Ff0) {
        if ((i & (-16777216)) == 0 && ((-16777216) & i2) == 0) {
            return new C3767eE0(i, i2, map, this, this.Q, interfaceC0543Ff0);
        }
        EX2.e("Size(" + i + " x " + i2 + ") is out of range. Each dimension must be between 0 and 16777215.");
        throw null;
    }

    @Override // defpackage.PW
    public final float a() {
        return this.O;
    }

    @Override // defpackage.InterfaceC1153Lb2
    public final List c0(Object obj, InterfaceC0959Jf0 interfaceC0959Jf0) {
        UD0 ud0;
        C5271kE0 c5271kE0 = this.Q;
        c5271kE0.b();
        UD0 ud02 = c5271kE0.N;
        int i = ud02.k0.c;
        if (!(i == 1 || i == 3 || i == 2 || i == 4)) {
            EX2.e("subcompose can only be used inside the measure or layout blocks");
            throw null;
        }
        HashMap hashMap = c5271kE0.T;
        Object obj2 = hashMap.get(obj);
        Object obj3 = obj2;
        if (obj2 == null) {
            UD0 ud03 = (UD0) c5271kE0.W.remove(obj);
            if (ud03 != null) {
                int i2 = c5271kE0.b0;
                if (i2 <= 0) {
                    EX2.e("Check failed.");
                    throw null;
                }
                c5271kE0.b0 = i2 - 1;
                ud0 = ud03;
            } else {
                UD0 j = c5271kE0.j(obj);
                if (j == null) {
                    int i3 = c5271kE0.Q;
                    UD0 ud04 = new UD0(2, 0, true);
                    ud02.Y = true;
                    ud02.x(i3, ud04);
                    ud02.Y = false;
                    ud0 = ud04;
                } else {
                    ud0 = j;
                }
            }
            hashMap.put(obj, ud0);
            obj3 = ud0;
        }
        UD0 ud05 = (UD0) obj3;
        if (SK.N(c5271kE0.Q, ud02.p()) != ud05) {
            int indexOf = ud02.p().indexOf(ud05);
            int i4 = c5271kE0.Q;
            if (indexOf < i4) {
                throw new IllegalArgumentException(("Key \"" + obj + "\" was already used. If you are using LazyColumn/Row please make sure you provide a unique key for each item.").toString());
            }
            if (i4 != indexOf) {
                ud02.Y = true;
                ud02.I(indexOf, i4, 1);
                ud02.Y = false;
            }
        }
        c5271kE0.Q++;
        c5271kE0.h(ud05, obj, interfaceC0959Jf0);
        return (i == 1 || i == 3) ? ud05.m() : ud05.l();
    }

    @Override // defpackage.InterfaceC5459kz0
    public final HD0 getLayoutDirection() {
        return this.N;
    }

    @Override // defpackage.PW
    public final float n() {
        return this.P;
    }

    @Override // defpackage.InterfaceC5459kz0
    public final boolean u() {
        int i = this.Q.N.k0.c;
        return i == 4 || i == 2;
    }
}
