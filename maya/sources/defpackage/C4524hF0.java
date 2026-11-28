package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: hF0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4524hF0 implements K61 {
    public final C3771eF0 N;
    public final InterfaceC1153Lb2 O;
    public final InterfaceC4022fF0 P;
    public final HashMap Q = new HashMap();

    public C4524hF0(C3771eF0 c3771eF0, InterfaceC1153Lb2 interfaceC1153Lb2) {
        this.N = c3771eF0;
        this.O = interfaceC1153Lb2;
        this.P = (InterfaceC4022fF0) c3771eF0.b.a();
    }

    @Override // defpackage.PW
    public final float B(float f) {
        return this.O.B(f);
    }

    @Override // defpackage.PW
    public final float B0(float f) {
        return this.O.B0(f);
    }

    @Override // defpackage.K61
    public final J61 D0(int i, int i2, Map map, InterfaceC0543Ff0 interfaceC0543Ff0) {
        return this.O.D0(i, i2, map, interfaceC0543Ff0);
    }

    @Override // defpackage.PW
    public final int J(long j) {
        return this.O.J(j);
    }

    @Override // defpackage.PW
    public final float L(long j) {
        return this.O.L(j);
    }

    @Override // defpackage.PW
    public final int T(float f) {
        return this.O.T(f);
    }

    @Override // defpackage.PW
    public final float a() {
        return this.O.a();
    }

    public final List b(int i, long j) {
        HashMap hashMap = this.Q;
        List list = (List) hashMap.get(Integer.valueOf(i));
        if (list != null) {
            return list;
        }
        InterfaceC4022fF0 interfaceC4022fF0 = this.P;
        Object key = interfaceC4022fF0.getKey(i);
        List c0 = this.O.c0(key, this.N.a(i, key, interfaceC4022fF0.d(i)));
        int size = c0.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i2 = 0; i2 < size; i2++) {
            arrayList.add(((F61) c0.get(i2)).b(j));
        }
        hashMap.put(Integer.valueOf(i), arrayList);
        return arrayList;
    }

    @Override // defpackage.PW
    public final long f0(long j) {
        return this.O.f0(j);
    }

    @Override // defpackage.InterfaceC5459kz0
    public final HD0 getLayoutDirection() {
        return this.O.getLayoutDirection();
    }

    @Override // defpackage.PW
    public final float k0(long j) {
        return this.O.k0(j);
    }

    @Override // defpackage.PW
    public final float n() {
        return this.O.n();
    }

    @Override // defpackage.K61
    public final J61 o(int i, int i2, Map map, InterfaceC0543Ff0 interfaceC0543Ff0) {
        return this.O.o(i, i2, map, interfaceC0543Ff0);
    }

    @Override // defpackage.PW
    public final long r0(float f) {
        return this.O.r0(f);
    }

    @Override // defpackage.InterfaceC5459kz0
    public final boolean u() {
        return this.O.u();
    }

    @Override // defpackage.PW
    public final long x(float f) {
        return this.O.x(f);
    }

    @Override // defpackage.PW
    public final long y(long j) {
        return this.O.y(j);
    }

    @Override // defpackage.PW
    public final float y0(int i) {
        return this.O.y0(i);
    }
}
