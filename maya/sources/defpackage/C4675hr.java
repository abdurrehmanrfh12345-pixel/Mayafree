package defpackage;

import com.getmaya.android.R;

/* renamed from: hr, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4675hr extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ C8970z12 P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C4675hr(C8970z12 c8970z12, int i) {
        super(2);
        this.O = i;
        this.P = c8970z12;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        switch (this.O) {
            case 0:
                TO to = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to.F()) {
                    to.V();
                } else {
                    String h = p13.h(R.string.toolsui_home_share_title, new Object[]{this.P.b()}, to);
                    C1589Ph.a.a();
                    AbstractC2020Tk2.b(h, null, C1589Ph.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to, 0, 0, 131066);
                }
                return C0589Fq2.a;
            case 1:
                TO to2 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to2.F()) {
                    to2.V();
                } else {
                    String str = this.P.a;
                    C6655pl2 z = C1779Rc1.z();
                    C1589Ph.a.a();
                    AbstractC2020Tk2.b(str, null, C1589Ph.c().l, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, z, to2, 0, 0, 65530);
                }
                return C0589Fq2.a;
            default:
                TO to3 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to3.F()) {
                    to3.V();
                } else {
                    String h2 = p13.h(R.string.toolsui_home_manage_title, new Object[]{this.P.b()}, to3);
                    C1589Ph.a.a();
                    AbstractC2020Tk2.b(h2, null, C1589Ph.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to3, 0, 0, 131066);
                }
                return C0589Fq2.a;
        }
    }
}
