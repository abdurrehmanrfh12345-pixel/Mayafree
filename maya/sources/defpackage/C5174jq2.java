package defpackage;

import java.util.ArrayList;

/* renamed from: jq2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5174jq2 implements InterfaceC1693Qh {
    public final Object a;
    public final ArrayList b = new ArrayList();
    public Object c;

    public C5174jq2(Object obj) {
        this.a = obj;
        this.c = obj;
    }

    @Override // defpackage.InterfaceC1693Qh
    public final void a(int i, Object obj) {
        ((UD0) this.c).x(i, (UD0) obj);
    }

    @Override // defpackage.InterfaceC1693Qh
    public final void b(Object obj) {
        this.b.add(this.c);
        this.c = obj;
    }

    @Override // defpackage.InterfaceC1693Qh
    public final /* bridge */ /* synthetic */ void c(int i, Object obj) {
    }

    @Override // defpackage.InterfaceC1693Qh
    public final void clear() {
        this.b.clear();
        this.c = this.a;
        ((UD0) this.a).O();
    }

    @Override // defpackage.InterfaceC1693Qh
    public final void d() {
        InterfaceC1723Qo1 interfaceC1723Qo1 = ((UD0) this.a).V;
        if (interfaceC1723Qo1 != null) {
            ((C4105fa) interfaceC1723Qo1).s();
        }
    }

    @Override // defpackage.InterfaceC1693Qh
    public final void e(int i, int i2, int i3) {
        ((UD0) this.c).I(i, i2, i3);
    }

    @Override // defpackage.InterfaceC1693Qh
    public final Object f() {
        return this.c;
    }

    @Override // defpackage.InterfaceC1693Qh
    public final void g(int i, int i2) {
        ((UD0) this.c).P(i, i2);
    }

    @Override // defpackage.InterfaceC1693Qh
    public final void h() {
        ArrayList arrayList = this.b;
        if (!arrayList.isEmpty()) {
            this.c = arrayList.remove(arrayList.size() - 1);
        } else {
            BT2.g("empty stack");
            throw null;
        }
    }
}
