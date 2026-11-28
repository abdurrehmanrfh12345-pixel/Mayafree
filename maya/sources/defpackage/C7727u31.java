package defpackage;

import com.getmaya.android.R;

/* renamed from: u31, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7727u31 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ C8720y12 P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7727u31(C8720y12 c8720y12, int i) {
        super(2);
        this.O = i;
        this.P = c8720y12;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        switch (this.O) {
            case 0:
                TO to = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to.F()) {
                    to.V();
                } else {
                    String h = p13.h(R.string.toolsui_home_channel_label_title, new Object[]{String.valueOf(this.P.b)}, to);
                    C1589Ph.a.a();
                    AbstractC2020Tk2.b(h, null, C1589Ph.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to, 0, 0, 131066);
                }
                return C0589Fq2.a;
            default:
                TO to2 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to2.F()) {
                    to2.V();
                } else {
                    AbstractC2020Tk2.b(AbstractC4244g8.j("Ch ", this.P.b), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to2, 0, 0, 131070);
                }
                return C0589Fq2.a;
        }
    }
}
